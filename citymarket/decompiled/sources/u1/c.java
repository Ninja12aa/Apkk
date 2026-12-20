package u1;

import android.graphics.PointF;
import v1.c;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34380a = c.a.a("a", "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* renamed from: b, reason: collision with root package name */
    private static final c.a f34381b = c.a.a("k");

    private static boolean a(q1.e eVar) {
        return eVar == null || (eVar.c() && ((PointF) ((x1.a) eVar.b().get(0)).f35842b).equals(0.0f, 0.0f));
    }

    private static boolean b(q1.m mVar) {
        return mVar == null || (!(mVar instanceof q1.i) && mVar.c() && ((PointF) ((x1.a) mVar.b().get(0)).f35842b).equals(0.0f, 0.0f));
    }

    private static boolean c(q1.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((x1.a) bVar.b().get(0)).f35842b).floatValue() == 0.0f);
    }

    private static boolean d(q1.g gVar) {
        return gVar == null || (gVar.c() && ((x1.d) ((x1.a) gVar.b().get(0)).f35842b).a(1.0f, 1.0f));
    }

    private static boolean e(q1.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((x1.a) bVar.b().get(0)).f35842b).floatValue() == 0.0f);
    }

    private static boolean f(q1.b bVar) {
        return bVar == null || (bVar.c() && ((Float) ((x1.a) bVar.b().get(0)).f35842b).floatValue() == 0.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static q1.l g(v1.c cVar, k1.i iVar) {
        q1.b f10;
        boolean z10 = false;
        boolean z11 = cVar.p() == c.b.BEGIN_OBJECT;
        if (z11) {
            cVar.c();
        }
        q1.b bVar = null;
        q1.e eVar = null;
        q1.m mVar = null;
        q1.g gVar = null;
        q1.b bVar2 = null;
        q1.b bVar3 = null;
        q1.d dVar = null;
        q1.b bVar4 = null;
        q1.b bVar5 = null;
        while (cVar.f()) {
            switch (cVar.u(f34380a)) {
                case 0:
                    cVar.c();
                    while (cVar.f()) {
                        if (cVar.u(f34381b) != 0) {
                            cVar.v();
                            cVar.w();
                        } else {
                            eVar = a.a(cVar, iVar);
                        }
                    }
                    cVar.e();
                    z10 = false;
                    break;
                case 1:
                    mVar = a.b(cVar, iVar);
                    z10 = false;
                    break;
                case 2:
                    gVar = d.j(cVar, iVar);
                    z10 = false;
                    break;
                case 3:
                    iVar.a("Lottie doesn't support 3D layers.");
                    f10 = d.f(cVar, iVar, z10);
                    if (!f10.b().isEmpty()) {
                        f10.b().add(new x1.a(iVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(iVar.f())));
                    } else if (((x1.a) f10.b().get(0)).f35842b == null) {
                        f10.b().set(0, new x1.a(iVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(iVar.f())));
                        bVar = f10;
                        z10 = false;
                        break;
                    }
                    bVar = f10;
                    z10 = false;
                case 4:
                    f10 = d.f(cVar, iVar, z10);
                    if (!f10.b().isEmpty()) {
                    }
                    bVar = f10;
                    z10 = false;
                    break;
                case 5:
                    dVar = d.h(cVar, iVar);
                    break;
                case 6:
                    bVar4 = d.f(cVar, iVar, z10);
                    break;
                case 7:
                    bVar5 = d.f(cVar, iVar, z10);
                    break;
                case 8:
                    bVar2 = d.f(cVar, iVar, z10);
                    break;
                case 9:
                    bVar3 = d.f(cVar, iVar, z10);
                    break;
                default:
                    cVar.v();
                    cVar.w();
                    break;
            }
        }
        if (z11) {
            cVar.e();
        }
        q1.e eVar2 = a(eVar) ? null : eVar;
        q1.m mVar2 = b(mVar) ? null : mVar;
        q1.b bVar6 = c(bVar) ? null : bVar;
        if (d(gVar)) {
            gVar = null;
        }
        return new q1.l(eVar2, mVar2, gVar, bVar6, dVar, bVar4, bVar5, f(bVar2) ? null : bVar2, e(bVar3) ? null : bVar3);
    }
}
