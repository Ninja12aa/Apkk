package C0;

import v0.C1347J;
import v0.InterfaceC1346I;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements InterfaceC1514i, w4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f618b;

    public /* synthetic */ B(int i9, int i10) {
        this.f617a = i10;
        this.f618b = i9;
    }

    @Override // w4.d
    public Object apply(Object obj) {
        return Integer.valueOf(this.f618b);
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        switch (this.f617a) {
            case 0:
                ((InterfaceC1346I) obj).g(this.f618b);
                break;
            case 1:
                ((InterfaceC1346I) obj).r(this.f618b);
                break;
            default:
                D0.l lVar = (D0.l) obj;
                lVar.getClass();
                int i9 = this.f618b;
                if (i9 == 1) {
                    lVar.f1308v = true;
                }
                lVar.l = i9;
                break;
        }
    }

    public /* synthetic */ B(D0.a aVar, int i9, C1347J c1347j, C1347J c1347j2) {
        this.f617a = 3;
        this.f618b = i9;
    }
}
