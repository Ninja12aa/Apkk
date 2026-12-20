package u1;

import v1.c;

/* loaded from: classes.dex */
public class k {

    /* renamed from: f, reason: collision with root package name */
    private static final c.a f34403f = c.a.a("ef");

    /* renamed from: g, reason: collision with root package name */
    private static final c.a f34404g = c.a.a("nm", "v");

    /* renamed from: a, reason: collision with root package name */
    private q1.a f34405a;

    /* renamed from: b, reason: collision with root package name */
    private q1.b f34406b;

    /* renamed from: c, reason: collision with root package name */
    private q1.b f34407c;

    /* renamed from: d, reason: collision with root package name */
    private q1.b f34408d;

    /* renamed from: e, reason: collision with root package name */
    private q1.b f34409e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004f, code lost:
    
        if (r0.equals("Opacity") == false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(v1.c cVar, k1.i iVar) {
        cVar.c();
        String str = "";
        while (cVar.f()) {
            int u10 = cVar.u(f34404g);
            if (u10 != 0) {
                char c10 = 1;
                if (u10 != 1) {
                    cVar.v();
                } else {
                    str.hashCode();
                    switch (str.hashCode()) {
                        case 353103893:
                            if (str.equals("Distance")) {
                                c10 = 0;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 397447147:
                            break;
                        case 1041377119:
                            if (str.equals("Direction")) {
                                c10 = 2;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1379387491:
                            if (str.equals("Shadow Color")) {
                                c10 = 3;
                                break;
                            }
                            c10 = 65535;
                            break;
                        case 1383710113:
                            if (str.equals("Softness")) {
                                c10 = 4;
                                break;
                            }
                            c10 = 65535;
                            break;
                        default:
                            c10 = 65535;
                            break;
                    }
                    switch (c10) {
                        case 0:
                            this.f34408d = d.e(cVar, iVar);
                            continue;
                        case 1:
                            this.f34406b = d.f(cVar, iVar, false);
                            continue;
                        case 2:
                            this.f34407c = d.f(cVar, iVar, false);
                            continue;
                        case 3:
                            this.f34405a = d.c(cVar, iVar);
                            continue;
                        case 4:
                            this.f34409e = d.e(cVar, iVar);
                            continue;
                    }
                }
                cVar.w();
            } else {
                str = cVar.k();
            }
        }
        cVar.e();
    }

    j b(v1.c cVar, k1.i iVar) {
        q1.b bVar;
        q1.b bVar2;
        q1.b bVar3;
        q1.b bVar4;
        while (cVar.f()) {
            if (cVar.u(f34403f) != 0) {
                cVar.v();
                cVar.w();
            } else {
                cVar.b();
                while (cVar.f()) {
                    a(cVar, iVar);
                }
                cVar.d();
            }
        }
        q1.a aVar = this.f34405a;
        if (aVar == null || (bVar = this.f34406b) == null || (bVar2 = this.f34407c) == null || (bVar3 = this.f34408d) == null || (bVar4 = this.f34409e) == null) {
            return null;
        }
        return new j(aVar, bVar, bVar2, bVar3, bVar4);
    }
}
