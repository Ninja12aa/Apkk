package P6;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f5923b;

    public c(e eVar) {
        this.f5923b = eVar;
    }

    @Override // P6.v
    public final void b() {
        e eVar = this.f5923b;
        f fVar = eVar.f5924a;
        fVar.f5927b.a("unlinkToDeath", new Object[0]);
        fVar.f5939n.asBinder().unlinkToDeath(fVar.f5936k, 0);
        f fVar2 = eVar.f5924a;
        fVar2.f5939n = null;
        fVar2.f5932g = false;
    }
}
