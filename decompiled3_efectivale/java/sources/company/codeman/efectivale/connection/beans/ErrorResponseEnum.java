package company.codeman.efectivale.connection.beans;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public enum ErrorResponseEnum {
    INVALID_SESSION(1),
    LINK_EXPIRE(5),
    NOT_FOUND(100);

    public static final int SESSION_EXPIRED = 401;
    private int value;

    ErrorResponseEnum(int i6) {
        this.value = i6;
    }

    public static ErrorResponseEnum getErrorType(int i6) {
        if (i6 == 401) {
            return INVALID_SESSION;
        }
        for (ErrorResponseEnum errorResponseEnum : values()) {
            if (errorResponseEnum.value == i6) {
                return errorResponseEnum;
            }
        }
        return NOT_FOUND;
    }
}
