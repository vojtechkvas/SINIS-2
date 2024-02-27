package cz.cvut.fit.kvasvojt.sinis.membership.domain.enums;

import lombok.Getter;

@Getter
public enum RoleTypeEnum {

    MEMBER("MEMBER"),
    MULTI_MEDIA("MULTI_MEDIA"),
    CHAIR_MAN("CHAIR_MAN"),
    NET_ADMIN("NET_ADMIN"),
    GYM_ADMIN("GYM_ADMIN"),
    HEAD_OF_NET_ADMINS("HEAD_OF_NET_ADMINS"),
    HEAD_OF_GYM_ADMINS("HEAD_OF_GYM_ADMINS"),
    GOD_ADMIN("GOD_ADMIN"),
    ACCOUNTANT("ACCOUNTANT"),
    REGISTRAR("REGISTRAR");

    private final String value;

    RoleTypeEnum(String value) {
        if (value.startsWith("ROLE_")) {
            System.out.println("remove ROLE_");
            value = value.substring(5);
        }
        this.value = value;
    }


    public String getRole() {
        return "ROLE_" + value;
    }
}
