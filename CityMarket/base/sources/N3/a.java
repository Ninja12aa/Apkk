package N3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p304t2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4980c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f4978a = i10;
        this.f4979b = obj;
        this.f4980c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p304t2.a
    public final void a(Throwable th) {
        Object obj = this.f4979b;
        ?? r10 = this.f4980c;
        switch (this.f4978a) {
            case 0:
                if (th != null) {
                    f3.d.a aVar = p083f3.d.f27256h;
                    p098g3.b bVar = new p098g3.b(th, null, 2, null);
                    aVar.getClass();
                    f3.d.a.b(bVar);
                }
                ((f) obj).c((p304t2.a) r10);
                break;
            default:
                int i10 = Z3.a.f10177s;
                ((Z3.a) obj).i(r10);
                break;
        }
    }
}
