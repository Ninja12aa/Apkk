package io.flutter.plugins.webviewflutter;

/* loaded from: classes.dex */
public final class AndroidWebKitError extends RuntimeException {
    private final String code;
    private final Object details;
    private final String message;

    public /* synthetic */ AndroidWebKitError(String str, String str2, Object obj, int i5, kotlin.jvm.internal.f fVar) {
        this(str, (i5 & 2) != 0 ? null : str2, (i5 & 4) != 0 ? null : obj);
    }

    public final String getCode() {
        return this.code;
    }

    public final Object getDetails() {
        return this.details;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public AndroidWebKitError(String code, String str, Object obj) {
        kotlin.jvm.internal.l.f(code, "code");
        this.code = code;
        this.message = str;
        this.details = obj;
    }
}
