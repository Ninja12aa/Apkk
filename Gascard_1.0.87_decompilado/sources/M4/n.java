package M4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ e f2169H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f2170L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ p f2171M;

    public n(p pVar, e eVar, io.flutter.plugin.common.a aVar) {
        this.f2171M = pVar;
        this.f2169H = eVar;
        this.f2170L = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (p.f2179Y) {
            p.a(this.f2171M, this.f2169H);
        }
        this.f2170L.a(null);
    }
}
