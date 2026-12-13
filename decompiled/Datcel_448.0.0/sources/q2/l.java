package q2;

/* loaded from: classes.dex */
public final class l extends m {
    public static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    public final int f15550a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15551b;

    public l(String str, int i9, String str2) {
        super(str);
        this.f15550a = i9;
        this.f15551b = str2;
    }

    @Override // q2.m, java.lang.Throwable
    public final String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f15550a + ", message: " + getMessage() + ", url: " + this.f15551b + "}";
        kotlin.jvm.internal.k.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
