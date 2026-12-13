package C0;

import v0.C1353P;
import v0.InterfaceC1346I;
import x4.AbstractC1451L;
import x4.C1447H;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class E implements InterfaceC1514i, V0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V0.j f625a;

    public /* synthetic */ E(V0.j jVar) {
        this.f625a = jVar;
    }

    @Override // V0.m
    public x4.i0 a(int i9, C1353P c1353p, int[] iArr) {
        C1447H C8 = AbstractC1451L.C();
        int i10 = 0;
        while (i10 < c1353p.f16804a) {
            int i11 = i9;
            C1353P c1353p2 = c1353p;
            C8.a(new V0.g(i11, c1353p2, i10, this.f625a, iArr[i10]));
            i10++;
            i9 = i11;
            c1353p = c1353p2;
        }
        return C8.f();
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        ((InterfaceC1346I) obj).i(this.f625a);
    }
}
