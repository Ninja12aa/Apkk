package t1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u extends n {

    /* renamed from: L, reason: collision with root package name */
    public final r f13014L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(r rVar, String str) {
        super(str);
        G5.i.f("requestError", rVar);
        this.f13014L = rVar;
    }

    @Override // t1.n, java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder("{FacebookServiceException: httpResponseCode: ");
        r rVar = this.f13014L;
        sb.append(rVar.f12987H);
        sb.append(", facebookErrorCode: ");
        sb.append(rVar.f12988L);
        sb.append(", facebookErrorType: ");
        sb.append(rVar.f12990Q);
        sb.append(", message: ");
        sb.append(rVar.a());
        sb.append("}");
        String sb2 = sb.toString();
        G5.i.e("StringBuilder()\n        …(\"}\")\n        .toString()", sb2);
        return sb2;
    }
}
