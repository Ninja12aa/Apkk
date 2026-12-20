package N6;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t f5068b;

    public n(t tVar) {
        this.f5068b = tVar;
    }

    @Override // N6.j
    public final void a() {
        t tVar = this.f5068b;
        if (tVar.f5086m != null) {
            tVar.f5075b.a("Unbind from service.", new Object[0]);
            tVar.f5074a.unbindService(tVar.f5085l);
            tVar.f5080g = false;
            tVar.f5086m = null;
            tVar.f5085l = null;
        }
        tVar.b();
    }
}
