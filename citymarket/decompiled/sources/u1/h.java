package u1;

import org.apache.commons.lang.CharUtils;
import v1.c;

/* loaded from: classes.dex */
abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final c.a f34391a = c.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x00c2, code lost:
    
        if (r2.equals("gf") == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static r1.c a(v1.c cVar, k1.i iVar) {
        r1.c cVar2;
        String str;
        cVar.c();
        char c10 = 2;
        int i10 = 2;
        while (true) {
            cVar2 = null;
            if (!cVar.f()) {
                str = null;
                break;
            }
            int u10 = cVar.u(f34391a);
            if (u10 == 0) {
                str = cVar.k();
                break;
            }
            if (u10 != 1) {
                cVar.v();
                cVar.w();
            } else {
                i10 = cVar.i();
            }
        }
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case 3239:
                if (str.equals("el")) {
                    c10 = 0;
                    break;
                }
                c10 = 65535;
                break;
            case 3270:
                if (str.equals("fl")) {
                    c10 = 1;
                    break;
                }
                c10 = 65535;
                break;
            case 3295:
                break;
            case 3307:
                if (str.equals("gr")) {
                    c10 = 3;
                    break;
                }
                c10 = 65535;
                break;
            case 3308:
                if (str.equals("gs")) {
                    c10 = 4;
                    break;
                }
                c10 = 65535;
                break;
            case 3488:
                if (str.equals("mm")) {
                    c10 = 5;
                    break;
                }
                c10 = 65535;
                break;
            case 3633:
                if (str.equals("rc")) {
                    c10 = 6;
                    break;
                }
                c10 = 65535;
                break;
            case 3634:
                if (str.equals("rd")) {
                    c10 = 7;
                    break;
                }
                c10 = 65535;
                break;
            case 3646:
                if (str.equals("rp")) {
                    c10 = '\b';
                    break;
                }
                c10 = 65535;
                break;
            case 3669:
                if (str.equals("sh")) {
                    c10 = '\t';
                    break;
                }
                c10 = 65535;
                break;
            case 3679:
                if (str.equals("sr")) {
                    c10 = '\n';
                    break;
                }
                c10 = 65535;
                break;
            case 3681:
                if (str.equals("st")) {
                    c10 = 11;
                    break;
                }
                c10 = 65535;
                break;
            case 3705:
                if (str.equals("tm")) {
                    c10 = '\f';
                    break;
                }
                c10 = 65535;
                break;
            case 3710:
                if (str.equals("tr")) {
                    c10 = CharUtils.CR;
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
                cVar2 = f.a(cVar, iVar, i10);
                break;
            case 1:
                cVar2 = i0.a(cVar, iVar);
                break;
            case 2:
                cVar2 = p.a(cVar, iVar);
                break;
            case 3:
                cVar2 = j0.a(cVar, iVar);
                break;
            case 4:
                cVar2 = q.a(cVar, iVar);
                break;
            case 5:
                cVar2 = y.a(cVar);
                iVar.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                cVar2 = d0.a(cVar, iVar);
                break;
            case 7:
                cVar2 = f0.a(cVar, iVar);
                break;
            case '\b':
                cVar2 = e0.a(cVar, iVar);
                break;
            case '\t':
                cVar2 = k0.a(cVar, iVar);
                break;
            case '\n':
                cVar2 = c0.a(cVar, iVar, i10);
                break;
            case 11:
                cVar2 = l0.a(cVar, iVar);
                break;
            case '\f':
                cVar2 = m0.a(cVar, iVar);
                break;
            case '\r':
                cVar2 = c.g(cVar, iVar);
                break;
            default:
                w1.f.c("Unknown shape type " + str);
                break;
        }
        while (cVar.f()) {
            cVar.w();
        }
        cVar.e();
        return cVar2;
    }
}
