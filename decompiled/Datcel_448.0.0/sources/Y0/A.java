package Y0;

import C0.C0025s;
import C0.L;
import S0.J;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7648a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0.h f7649b;

    public /* synthetic */ A(E0.h hVar, int i9, long j9) {
        this.f7648a = 3;
        this.f7649b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        E0.h hVar = this.f7649b;
        int i9 = this.f7648a;
        hVar.getClass();
        switch (i9) {
            case 0:
                String str = AbstractC1527v.f17731a;
                D0.f fVar = hVar.f1924b.f636a.f687s;
                fVar.M(fVar.L(), 1016, new C0025s(26));
                break;
            case 1:
                String str2 = AbstractC1527v.f17731a;
                D0.f fVar2 = hVar.f1924b.f636a.f687s;
                fVar2.M(fVar2.L(), 1030, new C0025s(7));
                break;
            case 2:
                String str3 = AbstractC1527v.f17731a;
                D0.f fVar3 = hVar.f1924b.f636a.f687s;
                fVar3.M(fVar3.L(), 1019, new C0025s(15));
                break;
            case 3:
                String str4 = AbstractC1527v.f17731a;
                D0.f fVar4 = hVar.f1924b.f636a.f687s;
                fVar4.M(fVar4.I((J) fVar4.f1259d.f10780e), 1018, new D0.c(4));
                break;
            case 4:
                String str5 = AbstractC1527v.f17731a;
                D0.f fVar5 = hVar.f1924b.f636a.f687s;
                fVar5.M(fVar5.I((J) fVar5.f1259d.f10780e), 1021, new D0.c(5));
                break;
            default:
                String str6 = AbstractC1527v.f17731a;
                L l = hVar.f1924b.f636a;
                l.getClass();
                D0.f fVar6 = l.f687s;
                fVar6.M(fVar6.L(), 1015, new D0.c(13));
                break;
        }
    }

    public /* synthetic */ A(E0.h hVar, long j9, int i9) {
        this.f7648a = 4;
        this.f7649b = hVar;
    }

    public /* synthetic */ A(E0.h hVar, Object obj, int i9) {
        this.f7648a = i9;
        this.f7649b = hVar;
    }

    public /* synthetic */ A(E0.h hVar, String str, long j9, long j10) {
        this.f7648a = 0;
        this.f7649b = hVar;
    }
}
