package N6;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f5071b;

    public q(s sVar) {
        this.f5071b = sVar;
    }

    @Override // N6.j
    public final void a() {
        s sVar = this.f5071b;
        t tVar = sVar.f5072a;
        tVar.f5075b.a("unlinkToDeath", new Object[0]);
        tVar.f5086m.asBinder().unlinkToDeath(tVar.f5083j, 0);
        t tVar2 = sVar.f5072a;
        tVar2.f5086m = null;
        tVar2.f5080g = false;
    }
}
