package u1;

import com.google.android.gms.location.LocationRequest;
import r1.h;

/* loaded from: classes.dex */
abstract class x {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r0.equals("s") == false) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static r1.h a(v1.c cVar, k1.i iVar) {
        char c10;
        cVar.c();
        h.a aVar = null;
        q1.h hVar = null;
        q1.d dVar = null;
        boolean z10 = false;
        while (cVar.f()) {
            String j10 = cVar.j();
            j10.hashCode();
            char c11 = 3;
            switch (j10.hashCode()) {
                case 111:
                    if (j10.equals("o")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3588:
                    if (j10.equals("pt")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 104433:
                    if (j10.equals("inv")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 3357091:
                    if (j10.equals("mode")) {
                        c10 = 3;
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
                    dVar = d.h(cVar, iVar);
                    break;
                case 1:
                    hVar = d.k(cVar, iVar);
                    break;
                case 2:
                    z10 = cVar.g();
                    break;
                case 3:
                    String k10 = cVar.k();
                    k10.hashCode();
                    switch (k10.hashCode()) {
                        case 97:
                            if (k10.equals("a")) {
                                c11 = 0;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case LocationRequest.PRIORITY_NO_POWER /* 105 */:
                            if (k10.equals("i")) {
                                c11 = 1;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 110:
                            if (k10.equals("n")) {
                                c11 = 2;
                                break;
                            }
                            c11 = 65535;
                            break;
                        case 115:
                            break;
                        default:
                            c11 = 65535;
                            break;
                    }
                    switch (c11) {
                        case 0:
                            break;
                        case 1:
                            iVar.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = h.a.MASK_MODE_INTERSECT;
                            continue;
                        case 2:
                            aVar = h.a.MASK_MODE_NONE;
                            continue;
                        case 3:
                            aVar = h.a.MASK_MODE_SUBTRACT;
                            continue;
                        default:
                            w1.f.c("Unknown mask mode " + j10 + ". Defaulting to Add.");
                            break;
                    }
                    aVar = h.a.MASK_MODE_ADD;
                    break;
                default:
                    cVar.w();
                    break;
            }
        }
        cVar.e();
        return new r1.h(aVar, hVar, dVar, z10);
    }
}
