package cz.cvut.fit.kvasvojt.sinis.election.domain.enums;

import lombok.Getter;

@Getter
public enum ValidVotersTypeEnum {

    MEMBER("MEMBER"),
    MULTI_MEDIA("MULTI_MEDIA"),
    CHAIR_MAN("CHAIR_MAN"),
    NET_ADMIN("NET_ADMIN"),
    GYM_ADMIN("GYM_ADMIN"),
    HEAD_OF_NET_ADMINS("HEAD_OF_NET_ADMINS"),
    HEAD_OF_GYM_ADMINS("HEAD_OF_GYM_ADMINS"),
    GOD_ADMIN("GOD_ADMIN"),
    REGISTRAR("REGISTRAR");

    private final String value;

    ValidVotersTypeEnum(String value) {
        this.value = value;
    }

}
