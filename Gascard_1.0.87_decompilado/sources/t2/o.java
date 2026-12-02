package t2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o extends UnsupportedOperationException {

    /* renamed from: H, reason: collision with root package name */
    public final s2.d f13034H;

    public o(s2.d dVar) {
        this.f13034H = dVar;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.f13034H));
    }
}
