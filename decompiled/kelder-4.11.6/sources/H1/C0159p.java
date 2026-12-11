package H1;

/* renamed from: H1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0159p extends q {
    public static final long serialVersionUID = 1;

    /* renamed from: T, reason: collision with root package name */
    public final int f1971T;

    /* renamed from: U, reason: collision with root package name */
    public final String f1972U;

    public C0159p(String str, int i5, String str2) {
        super(str);
        this.f1971T = i5;
        this.f1972U = str2;
    }

    @Override // H1.q, java.lang.Throwable
    public final String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f1971T + ", message: " + getMessage() + ", url: " + this.f1972U + "}";
        kotlin.jvm.internal.l.e(str, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return str;
    }
}
