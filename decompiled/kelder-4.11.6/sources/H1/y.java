package H1;

/* loaded from: classes.dex */
public final class y extends q {
    private static final long serialVersionUID = 1;

    /* renamed from: T, reason: collision with root package name */
    public final t f2005T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(t requestError, String str) {
        super(str);
        kotlin.jvm.internal.l.f(requestError, "requestError");
        this.f2005T = requestError;
    }

    @Override // H1.q, java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder("{FacebookServiceException: httpResponseCode: ");
        t tVar = this.f2005T;
        sb.append(tVar.f1976S);
        sb.append(", facebookErrorCode: ");
        sb.append(tVar.f1977T);
        sb.append(", facebookErrorType: ");
        sb.append(tVar.f1979V);
        sb.append(", message: ");
        sb.append(tVar.a());
        sb.append("}");
        String sb2 = sb.toString();
        kotlin.jvm.internal.l.e(sb2, "StringBuilder()\n        …(\"}\")\n        .toString()");
        return sb2;
    }
}
