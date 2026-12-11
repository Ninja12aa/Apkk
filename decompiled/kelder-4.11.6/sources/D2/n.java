package D2;

/* loaded from: classes.dex */
public final class n extends UnsupportedOperationException {

    /* renamed from: S, reason: collision with root package name */
    public final C2.d f1209S;

    public n(C2.d dVar) {
        this.f1209S = dVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f1209S));
    }
}
