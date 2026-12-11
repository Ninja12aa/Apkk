package c5;

/* renamed from: c5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0753g implements R4.q {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f6607S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f6608T;

    public /* synthetic */ C0753g(int i5, Object obj) {
        this.f6607S = i5;
        this.f6608T = obj;
    }

    @Override // R4.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj;
        switch (this.f6607S) {
            case 0:
                ((d5.c) this.f6608T).invoke(th);
                break;
            default:
                ((k5.h) this.f6608T).b();
                break;
        }
        return F4.p.f1660a;
    }
}
