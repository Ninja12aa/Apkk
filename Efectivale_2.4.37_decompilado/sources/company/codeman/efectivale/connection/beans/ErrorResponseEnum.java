package company.codeman.efectivale.connection.beans;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
