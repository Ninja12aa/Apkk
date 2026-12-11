package H1;

/* loaded from: classes.dex */
public final class r extends q {

    /* renamed from: T, reason: collision with root package name */
    public final I f1974T;

    public r(I i5, String str) {
        super(str);
        this.f1974T = i5;
    }

    @Override // H1.q, java.lang.Throwable
    public final String toString() {
        I i5 = this.f1974T;
        t tVar = i5 != null ? i5.f1856c : null;
        StringBuilder sb = new StringBuilder("{FacebookGraphResponseException: ");
        String message = getMessage();
        if (message != null) {
            sb.append(message);
            sb.append(" ");
        }
        if (tVar != null) {
            sb.append("httpResponseCode: ");
            sb.append(tVar.f1976S);
            sb.append(", facebookErrorCode: ");
            sb.append(tVar.f1977T);
            sb.append(", facebookErrorType: ");
            sb.append(tVar.f1979V);
            sb.append(", message: ");
            sb.append(tVar.a());
            sb.append("}");
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "errorStringBuilder.toString()");
        return sb2;
    }
}
