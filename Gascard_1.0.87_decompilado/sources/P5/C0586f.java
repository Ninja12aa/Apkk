package P5;

import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: P5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0586f implements F5.n {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3789H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f3790L;

    public /* synthetic */ C0586f(int i6, Object obj) {
        this.f3789H = i6;
        this.f3790L = obj;
    }

    @Override // F5.n
    public final Object a(Object obj, Object obj2, Object obj3) {
        switch (this.f3789H) {
            case 0:
                ((I.g) this.f3790L).invoke((Throwable) obj);
                break;
            case 1:
                X5.c cVar = (X5.c) this.f3790L;
                X5.c.f5209g.set(cVar, null);
                cVar.e(null);
                break;
            default:
                ((X5.g) this.f3790L).b();
                break;
        }
        return C1686n.f12852a;
    }

    public /* synthetic */ C0586f(X5.c cVar, X5.b bVar) {
        this.f3789H = 1;
        this.f3790L = cVar;
    }
}
