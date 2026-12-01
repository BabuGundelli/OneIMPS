package olivecrypto.imps.common;

import java.util.EnumSet;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public enum AccType {
    SAVINGS("00"),
    DEFAULT("00"),
    NRE("40"),
    NRO("40"),
    CREDIT("00"),
    PPIWALLET("00"),
    BANKWALLET("00"),
    SOD("00"),
    UOD("00"),
    SEMICLOSEDPPIWALLET("00"),
    SEMICLOSEDBANKWALLET("00"),
    SNRR("00"),
    OVERDRAFT("12"),
    CASHCREDIT("13"),
    LOANACCOUNT("14"),
    CHECKING("20"),
    CURRENT("11"),
    CREDITCARD("30"),
    OPENSYSTEMPPI("31"),
    BANKSEMICLOSEDPPI("32"),
    NONBANKSEMICLOSEDPPI("33");

    private final String code;

    private static final Map<String, AccType> LOOKUP =
            EnumSet.allOf(AccType.class).stream()
                    .collect(Collectors.toUnmodifiableMap(AccType::getCode, accType -> accType, (a, b) -> a));

    AccType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static Optional<AccType> fromCode(String code) {
        return Optional.ofNullable(LOOKUP.get(code));
    }
}
