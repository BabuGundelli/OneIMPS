package olivecrypto.imps.bulkpayment.config;
import org.jpos.q2.Q2;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
public class Switch
{
    private static final Logger log = LoggerFactory.getLogger(Switch.class);

    private final String baseDir;
    

    private Q2 q2;

    public Switch(String baseDir)
    {
        this.baseDir = baseDir;
        
    }

    
    public void start() throws Exception
    {
     
        try
        {
            q2 = new Q2(baseDir);
            q2.start();
            log.info("Started Q2 Service");
        }
        catch (Exception e)
        {
            log.error("Could not start Q2 service", e);
            throw e;
        }
    }

    public void stop() throws Exception
    {
        try
        {
            if (q2 != null)
            {
                q2.shutdown(true);
                log.info("Shutdown Q2 Service");
            }
        }
        catch (Exception ignored)
        {
        }
        finally
        {
            q2 = null;
        }
    }
}