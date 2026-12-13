package C0;

import g3.InterfaceC0754b;
import v0.C1347J;
import v0.InterfaceC1346I;
import y0.InterfaceC1514i;

/* loaded from: classes.dex */
public final /* synthetic */ class F implements InterfaceC1514i, InterfaceC0754b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f626a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f627b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f628c;

    public /* synthetic */ F(int i9, C1347J c1347j, C1347J c1347j2) {
        this.f626a = i9;
        this.f627b = c1347j;
        this.f628c = c1347j2;
    }

    @Override // g3.InterfaceC0754b
    public Object c() {
        ((e3.i) this.f627b).f11562d.a((Y2.i) this.f628c, this.f626a + 1, false);
        return null;
    }

    @Override // y0.InterfaceC1514i
    public void invoke(Object obj) {
        InterfaceC1346I interfaceC1346I = (InterfaceC1346I) obj;
        interfaceC1346I.getClass();
        interfaceC1346I.k(this.f626a, (C1347J) this.f627b, (C1347J) this.f628c);
    }

    public /* synthetic */ F(e3.i iVar, Y2.i iVar2, int i9) {
        this.f627b = iVar;
        this.f628c = iVar2;
        this.f626a = i9;
    }
}
