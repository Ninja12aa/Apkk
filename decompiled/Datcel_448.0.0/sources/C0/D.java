package C0;

import v0.C1370m;
import v0.InterfaceC1346I;
import y0.InterfaceC1514i;
import y0.InterfaceC1515j;

/* loaded from: classes.dex */
public final /* synthetic */ class D implements InterfaceC1515j, InterfaceC1514i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f624a;

    public /* synthetic */ D(L l) {
        this.f624a = l;
    }

    @Override // y0.InterfaceC1515j
    public void b(Object obj, C1370m c1370m) {
        this.f624a.getClass();
        ((InterfaceC1346I) obj).getClass();
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        ((InterfaceC1346I) obj).F(this.f624a.f653M);
    }
}
