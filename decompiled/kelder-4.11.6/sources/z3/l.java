package z3;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements c3.k, c3.g, c3.h {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f12744S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ r f12745T;

    public /* synthetic */ l(r rVar, int i5) {
        this.f12744S = i5;
        this.f12745T = rVar;
    }

    @Override // c3.h
    public void a(e3.o oVar) {
        this.f12745T.getClass();
    }

    @Override // c3.g
    public void onInfoWindowClick(e3.o oVar) {
        switch (this.f12744S) {
            case 1:
                r.b(this.f12745T, oVar);
                break;
            default:
                this.f12745T.getClass();
                break;
        }
    }

    @Override // c3.k
    public boolean onMarkerClick(e3.o oVar) {
        switch (this.f12744S) {
            case 0:
                return r.a(this.f12745T, oVar);
            default:
                return r.c(this.f12745T, oVar);
        }
    }
}
