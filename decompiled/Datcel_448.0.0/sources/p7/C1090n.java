package p7;

import f0.C0714d;
import x7.C1502k;
import z7.InterfaceC1572f;

/* renamed from: p7.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1090n implements T7.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15050a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T7.d f15051b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0714d f15052c;

    public /* synthetic */ C1090n(T7.d dVar, C0714d c0714d, int i9) {
        this.f15050a = i9;
        this.f15051b = dVar;
        this.f15052c = c0714d;
    }

    @Override // T7.d
    public final Object E(T7.e eVar, InterfaceC1572f interfaceC1572f) {
        switch (this.f15050a) {
            case 0:
                Object E8 = this.f15051b.E(new C1089m(eVar, this.f15052c, 0), interfaceC1572f);
                if (E8 != A7.a.f168a) {
                    break;
                }
                break;
            case 1:
                Object E9 = this.f15051b.E(new C1089m(eVar, this.f15052c, 1), interfaceC1572f);
                if (E9 != A7.a.f168a) {
                    break;
                }
                break;
            case 2:
                Object E10 = this.f15051b.E(new C1089m(eVar, this.f15052c, 2), interfaceC1572f);
                if (E10 != A7.a.f168a) {
                    break;
                }
                break;
            default:
                Object E11 = this.f15051b.E(new C1089m(eVar, this.f15052c, 3), interfaceC1572f);
                if (E11 != A7.a.f168a) {
                    break;
                }
                break;
        }
        return C1502k.f17666a;
    }
}
