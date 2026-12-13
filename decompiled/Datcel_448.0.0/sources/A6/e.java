package A6;

import androidx.lifecycle.G;

/* loaded from: classes.dex */
public final class e implements Z6.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f138a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f139b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f138a = i9;
        this.f139b = obj;
    }

    @Override // Z6.i
    public final void a() {
        switch (this.f138a) {
            case 0:
                ((c) this.f139b).f135u = null;
                break;
            case 1:
                ((C6.f) this.f139b).f1187a = null;
                break;
            default:
                l5.g gVar = (l5.g) ((Y6.f) this.f139b).f8065b;
                gVar.f14178b = null;
                gVar.q();
                break;
        }
    }

    @Override // Z6.i
    public final void b(Object obj, Z6.h hVar) {
        switch (this.f138a) {
            case 0:
                ((c) this.f139b).f135u = hVar;
                break;
            case 1:
                ((C6.f) this.f139b).f1187a = hVar;
                break;
            default:
                G g2 = new G(hVar, 27);
                l5.g gVar = (l5.g) ((Y6.f) this.f139b).f8065b;
                gVar.f14178b = g2;
                gVar.q();
                break;
        }
    }
}
