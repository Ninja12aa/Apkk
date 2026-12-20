package R;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0.b.a f6427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p301t.a f6428b;

    public h(h0.b.a aVar, p301t.a aVar2) {
        this.f6427a = aVar;
        this.f6428b = aVar2;
    }

    @Override // R.c
    public final void onFailure(Throwable th) {
        this.f6427a.c(th);
    }

    @Override // R.c
    public final void onSuccess(Object obj) {
        h0.b.a aVar = this.f6427a;
        try {
            aVar.a(this.f6428b.apply(obj));
        } catch (Throwable th) {
            aVar.c(th);
        }
    }
}
