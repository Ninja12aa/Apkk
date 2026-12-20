package B0;

/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f315b;

    public b(c cVar, m mVar, int i10) {
        this.f314a = mVar;
        this.f315b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f314a.a(this.f315b);
    }
}
