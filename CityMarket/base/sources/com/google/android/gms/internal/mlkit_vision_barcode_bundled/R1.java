package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R1 implements InterfaceC2263g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N1 f19180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2322s2 f19181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0 f19183d;

    private R1(AbstractC2322s2 abstractC2322s2, V0 v10, N1 n10) {
        this.f19181b = abstractC2322s2;
        this.f19182c = n10 instanceof AbstractC2257f1;
        this.f19183d = v10;
        this.f19180a = n10;
    }

    public static R1 i(C2332u2 c2332u2, W0 w10, N1 n10) {
        return new R1(c2332u2, w10, n10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final boolean a(Object obj) {
        return ((AbstractC2257f1) obj).zzb.f();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void b(Object obj) {
        this.f19181b.a(obj);
        this.f19183d.a(obj);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc A[EDGE_INSN: B:52:0x00bc->B:35:0x00bc BREAK  A[LOOP:1: B:18:0x006d->B:26:0x0098], SYNTHETIC] */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void c(Object obj, byte[] bArr, int i10, int i11, C2340w0 c2340w0) throws C2321s1 {
        AbstractC2272i1 abstractC2272i1 = (AbstractC2272i1) obj;
        C2327t2 c2327t2C = abstractC2272i1.zzc;
        if (c2327t2C == C2327t2.f19323f) {
            c2327t2C = C2327t2.c();
            abstractC2272i1.zzc = c2327t2C;
        }
        C2327t2 c2327t2 = c2327t2C;
        Z0 z0T = ((AbstractC2257f1) obj).t();
        int i12 = i10;
        C2267h1 c2267h1A = null;
        while (i12 < i11) {
            int iJ = C2345x0.j(bArr, i12, c2340w0);
            int i13 = c2340w0.f19345a;
            N1 n10 = this.f19180a;
            int i14 = 2;
            U0 u10 = c2340w0.f19348d;
            if (i13 == 11) {
                int i15 = 0;
                H0 h10 = null;
                while (iJ < i11) {
                    iJ = C2345x0.j(bArr, iJ, c2340w0);
                    int i16 = c2340w0.f19345a;
                    int i17 = i16 >>> 3;
                    int i18 = i16 & 7;
                    if (i17 == i14) {
                        if (i18 != 0) {
                            if (i16 == 12) {
                                break;
                                break;
                            }
                            iJ = C2345x0.p(i16, bArr, iJ, i11, c2340w0);
                        } else {
                            iJ = C2345x0.j(bArr, iJ, c2340w0);
                            i15 = c2340w0.f19345a;
                            c2267h1A = u10.a(i15, n10);
                        }
                    } else if (i17 != 3) {
                        if (i16 == 12) {
                            break;
                            break;
                        }
                        iJ = C2345x0.p(i16, bArr, iJ, i11, c2340w0);
                    } else if (c2267h1A == null) {
                        if (i18 != 2) {
                            if (i16 == 12) {
                                break;
                            } else {
                                iJ = C2345x0.p(i16, bArr, iJ, i11, c2340w0);
                            }
                        } else {
                            iJ = C2345x0.a(bArr, iJ, c2340w0);
                            h10 = (H0) c2340w0.f19347c;
                        }
                    } else {
                        iJ = C2345x0.e(V1.f19195c.a(c2267h1A.f19248a.getClass()), bArr, iJ, i11, c2340w0);
                        z0T.e(c2267h1A.f19249b, c2340w0.f19347c);
                    }
                    i14 = 2;
                }
                if (h10 != null) {
                    c2327t2.d((i15 << 3) | 2, h10);
                }
                i12 = iJ;
            } else if ((i13 & 7) == 2) {
                C2267h1 c2267h1A2 = u10.a(i13 >>> 3, n10);
                if (c2267h1A2 != null) {
                    i12 = C2345x0.e(V1.f19195c.a(c2267h1A2.f19248a.getClass()), bArr, iJ, i11, c2340w0);
                    z0T.e(c2267h1A2.f19249b, c2340w0.f19347c);
                } else {
                    i12 = C2345x0.i(i13, bArr, iJ, i11, c2327t2, c2340w0);
                }
                c2267h1A = c2267h1A2;
            } else {
                i12 = C2345x0.p(i13, bArr, iJ, i11, c2340w0);
            }
        }
        if (i12 != i11) {
            throw new C2321s1("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void d(Object obj, F2 f10) {
        Iterator itC = ((AbstractC2257f1) obj).zzb.c();
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Y0 y10 = (Y0) entry.getKey();
            if (y10.zze() != zzhg.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof C2331u1) {
                ((Q0) f10).s(y10.zza(), ((C2341w1) ((C2331u1) entry).f19337a.getValue()).b());
            } else {
                ((Q0) f10).s(y10.zza(), entry.getValue());
            }
        }
        C2327t2 c2327t2 = ((AbstractC2272i1) obj).zzc;
        for (int i10 = 0; i10 < c2327t2.f19324a; i10++) {
            ((Q0) f10).s(c2327t2.f19325b[i10] >>> 3, c2327t2.f19326c[i10]);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final int e(AbstractC2272i1 abstractC2272i1) {
        int iHashCode = abstractC2272i1.zzc.hashCode();
        if (!this.f19182c) {
            return iHashCode;
        }
        return ((AbstractC2257f1) abstractC2272i1).zzb.f19216a.hashCode() + (iHashCode * 53);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final void f(Object obj, Object obj2) {
        C2268h2.t(obj, obj2);
        if (this.f19182c) {
            C2268h2.s(obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final int g(AbstractC2272i1 abstractC2272i1) {
        C2327t2 c2327t2 = abstractC2272i1.zzc;
        int iE = c2327t2.f19327d;
        if (iE == -1) {
            iE = 0;
            for (int i10 = 0; i10 < c2327t2.f19324a; i10++) {
                int i11 = c2327t2.f19325b[i10] >>> 3;
                H0 h10 = (H0) c2327t2.f19326c[i10];
                int iA = P0.a(8);
                int iA2 = P0.a(i11) + P0.a(16);
                int iA3 = P0.a(24);
                int iE2 = h10.e();
                iE = p246p8.a.e(iA + iA, iA2, androidx.camera.camera2.pipe.internal.j.t(iE2, iE2, iA3), iE);
            }
            c2327t2.f19327d = iE;
        }
        if (!this.f19182c) {
            return iE;
        }
        C2273i2 c2273i2 = ((AbstractC2257f1) abstractC2272i1).zzb.f19216a;
        int i12 = c2273i2.f19286b;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            i13 += Z0.i(c2273i2.e(i14));
        }
        Iterator it = c2273i2.c().iterator();
        while (it.hasNext()) {
            i13 += Z0.i((Map.Entry) it.next());
        }
        return iE + i13;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final boolean h(AbstractC2272i1 abstractC2272i1, Object obj) {
        if (!abstractC2272i1.zzc.equals(((AbstractC2272i1) obj).zzc)) {
            return false;
        }
        if (this.f19182c) {
            return ((AbstractC2257f1) abstractC2272i1).zzb.equals(((AbstractC2257f1) obj).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2263g2
    public final Object zze() {
        N1 n10 = this.f19180a;
        return n10 instanceof AbstractC2272i1 ? (AbstractC2272i1) ((AbstractC2272i1) n10).q(4, null) : n10.s().e();
    }
}
