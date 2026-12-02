package t1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m extends n {

    /* renamed from: L, reason: collision with root package name */
    public final int f12982L;

    /* renamed from: M, reason: collision with root package name */
    public final String f12983M;

    public m(String str, int i6, String str2) {
        super(str);
        this.f12982L = i6;
        this.f12983M = str2;
    }

    @Override // t1.n, java.lang.Throwable
    public final String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f12982L + ", message: " + getMessage() + ", url: " + this.f12983M + "}";
        G5.i.e("StringBuilder()\n        …(\"}\")\n        .toString()", str);
        return str;
    }
}
