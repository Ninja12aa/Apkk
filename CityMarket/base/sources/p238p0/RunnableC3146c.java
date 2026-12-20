package p238p0;

/* JADX INFO: renamed from: p0.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC3146c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3149f.a f34237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34238b;

    public RunnableC3146c(C3149f.a aVar, Object obj) {
        this.f34237a = aVar;
        this.f34238b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f34237a.f34250a = this.f34238b;
    }
}
