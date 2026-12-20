package N3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements p304t2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4984a;

    public /* synthetic */ c(int i10) {
        this.f4984a = i10;
    }

    @Override // p304t2.a
    public final void a(Throwable th) {
        switch (this.f4984a) {
            case 0:
                if (th != null) {
                    f3.d.a aVar = p083f3.d.f27256h;
                    p098g3.b bVar = new p098g3.b(th, null, 2, null);
                    aVar.getClass();
                    f3.d.a.b(bVar);
                }
                break;
            default:
                if (th != null) {
                    f3.d.a aVar2 = p083f3.d.f27256h;
                    p098g3.b bVar2 = new p098g3.b(th, null, 2, null);
                    aVar2.getClass();
                    f3.d.a.b(bVar2);
                }
                break;
        }
    }
}
