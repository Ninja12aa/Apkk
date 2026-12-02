package t1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: L, reason: collision with root package name */
    public final D f12985L;

    public o(D d6, String str) {
        super(str);
        this.f12985L = d6;
    }

    @Override // t1.n, java.lang.Throwable
    public final String toString() {
        r rVar;
        D d6 = this.f12985L;
        if (d6 != null) {
            rVar = d6.f12895c;
        } else {
            rVar = null;
        }
        StringBuilder sb = new StringBuilder("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (rVar != null) {
            sb.append("httpResponseCode: ");
            sb.append(rVar.f12987H);
            sb.append(", facebookErrorCode: ");
            sb.append(rVar.f12988L);
            sb.append(", facebookErrorType: ");
            sb.append(rVar.f12990Q);
            sb.append(", message: ");
            sb.append(rVar.a());
            sb.append("}");
        }
        String sb2 = sb.toString();
        G5.i.e("errorStringBuilder.toString()", sb2);
        return sb2;
    }
}
