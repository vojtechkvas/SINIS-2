package cz.cvut.fit.kvasvojt.sinis.membership.domain.enums;

public enum RoleTypeEnum {
    NET_ADMIN("NET_ADMIN"),
    GYM_ADMIN("GYM_ADMIN"),
    GOD_ADMIN("GOD_ADMIN");


    private final String value;

    RoleTypeEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
