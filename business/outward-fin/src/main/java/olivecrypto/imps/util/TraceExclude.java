package olivecrypto.imps.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

@Component
public class TraceExclude {

    @Value("${logging.json.enable:true}")
    private boolean enableLogging;

    @Value("${logging.trace.enable:false}")
    private boolean excludeTrace;

    private final Gson normalGson = new Gson();

    private final Gson gsonWithoutTrace = new GsonBuilder().addSerializationExclusionStrategy(new ExclusionStrategy() {
                @Override
                public boolean shouldSkipField(FieldAttributes f) {
                    return "reqTrace".equals(f.getName())|| "serviceProvider".equals(f.getName());
                }
                @Override
                public boolean shouldSkipClass(Class<?> clazz) {
                    return false;
                }
            }).create();
    public String toJson(Object obj) {
        if (!enableLogging || obj == null) {
            return "";
        }
		return excludeTrace ? gsonWithoutTrace.toJson(obj) : normalGson.toJson(obj);
    }
}
