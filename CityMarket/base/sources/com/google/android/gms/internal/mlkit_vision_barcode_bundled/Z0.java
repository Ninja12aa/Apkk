package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Z0 f19215d = new Z0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2273i2 f19216a = new C2273i2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19218c;

    private Z0() {
    }

    private Z0(boolean z10) {
        d();
        d();
    }

    public static int a(Y0 y10, Object obj) {
        int iE;
        int iA;
        zzhf zzhfVarZzd = y10.zzd();
        int iA2 = P0.a(y10.zza() << 3);
        if (zzhfVarZzd == zzhf.zzj) {
            Charset charset = C2312q1.f19299a;
            if (((N1) obj) instanceof AbstractC2325t0) {
                throw null;
            }
            iA2 += iA2;
        }
        zzhg zzhgVar = zzhg.INT;
        int iB = 4;
        switch (zzhfVarZzd.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 1:
                ((Float) obj).getClass();
                return iA2 + iB;
            case 2:
                iB = P0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 3:
                iB = P0.b(((Long) obj).longValue());
                return iA2 + iB;
            case 4:
                iB = P0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 5:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 6:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 7:
                ((Boolean) obj).getClass();
                iB = 1;
                return iA2 + iB;
            case 8:
                if (obj instanceof H0) {
                    iE = ((H0) obj).e();
                    iA = P0.a(iE);
                    iB = iA + iE;
                } else {
                    iB = P0.w((String) obj);
                }
                return iA2 + iB;
            case 9:
                iB = ((N1) obj).c();
                return iA2 + iB;
            case 10:
                if (obj instanceof C2341w1) {
                    iE = ((C2341w1) obj).a();
                    iA = P0.a(iE);
                } else {
                    iE = ((N1) obj).c();
                    iA = P0.a(iE);
                }
                iB = iA + iE;
                return iA2 + iB;
            case 11:
                if (obj instanceof H0) {
                    iE = ((H0) obj).e();
                    iA = P0.a(iE);
                } else {
                    iE = ((byte[]) obj).length;
                    iA = P0.a(iE);
                }
                iB = iA + iE;
                return iA2 + iB;
            case 12:
                iB = P0.a(((Integer) obj).intValue());
                return iA2 + iB;
            case 13:
                iB = obj instanceof InterfaceC2282k1 ? P0.b(((InterfaceC2282k1) obj).zza()) : P0.b(((Integer) obj).intValue());
                return iA2 + iB;
            case 14:
                ((Integer) obj).getClass();
                return iA2 + iB;
            case 15:
                ((Long) obj).getClass();
                iB = 8;
                return iA2 + iB;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iB = P0.a((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iA2 + iB;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iB = P0.b((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iA2 + iB;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static boolean h(Map.Entry entry) {
        if (((Y0) entry.getKey()).zze() != zzhg.MESSAGE) {
            return true;
        }
        Object value = entry.getValue();
        if (value instanceof O1) {
            return ((O1) value).o();
        }
        if (value instanceof C2341w1) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    public static final int i(Map.Entry entry) {
        int i10;
        int iA;
        int iT;
        Y0 y10 = (Y0) entry.getKey();
        Object value = entry.getValue();
        if (y10.zze() != zzhg.MESSAGE) {
            return a(y10, value);
        }
        if (value instanceof C2341w1) {
            int iZza = ((Y0) entry.getKey()).zza();
            int iA2 = P0.a(8);
            i10 = iA2 + iA2;
            iA = P0.a(iZza) + P0.a(16);
            int iA3 = P0.a(24);
            int iA4 = ((C2341w1) value).a();
            iT = androidx.camera.camera2.pipe.internal.j.t(iA4, iA4, iA3);
        } else {
            int iZza2 = ((Y0) entry.getKey()).zza();
            int iA5 = P0.a(8);
            i10 = iA5 + iA5;
            iA = P0.a(iZza2) + P0.a(16);
            int iA6 = P0.a(24);
            int iC = ((N1) value).c();
            iT = androidx.camera.camera2.pipe.internal.j.t(iC, iC, iA6);
        }
        return i10 + iA + iT;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Z0 clone() {
        Z0 z10 = new Z0();
        C2273i2 c2273i2 = this.f19216a;
        int i10 = c2273i2.f19286b;
        for (int i11 = 0; i11 < i10; i11++) {
            C2278j2 c2278j2E = c2273i2.e(i11);
            z10.e((Y0) c2278j2E.f19255a, c2278j2E.f19256b);
        }
        for (Map.Entry entry : c2273i2.c()) {
            z10.e((Y0) entry.getKey(), entry.getValue());
        }
        z10.f19218c = this.f19218c;
        return z10;
    }

    public final Iterator c() {
        C2273i2 c2273i2 = this.f19216a;
        if (c2273i2.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.f19218c ? new C2336v1(((C2298n2) c2273i2.entrySet()).iterator()) : ((C2298n2) c2273i2.entrySet()).iterator();
    }

    public final void d() {
        if (this.f19217b) {
            return;
        }
        C2273i2 c2273i2 = this.f19216a;
        int i10 = c2273i2.f19286b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = c2273i2.e(i11).f19256b;
            if (obj instanceof AbstractC2272i1) {
                ((AbstractC2272i1) obj).h();
            }
        }
        c2273i2.a();
        this.f19217b = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2282k1) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0048, code lost:
    
        if (r0 != false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2341w1) == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0 r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r0 = r3.zzd()
            java.nio.charset.Charset r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2312q1.f19299a
            r4.getClass()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf.zza
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r1 = com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg.INT
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L46;
                case 1: goto L43;
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3a;
                case 5: goto L37;
                case 6: goto L2e;
                case 7: goto L25;
                case 8: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L57
        L1c:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.N1
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2341w1
            if (r0 == 0) goto L57
            goto L4a
        L25:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.InterfaceC2282k1
            if (r0 == 0) goto L57
            goto L4a
        L2e:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
            if (r0 != 0) goto L4a
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L57
            goto L4a
        L37:
            boolean r0 = r4 instanceof java.lang.String
            goto L48
        L3a:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L48
        L3d:
            boolean r0 = r4 instanceof java.lang.Double
            goto L48
        L40:
            boolean r0 = r4 instanceof java.lang.Float
            goto L48
        L43:
            boolean r0 = r4 instanceof java.lang.Long
            goto L48
        L46:
            boolean r0 = r4 instanceof java.lang.Integer
        L48:
            if (r0 == 0) goto L57
        L4a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.mlkit_vision_barcode_bundled.C2341w1
            if (r0 == 0) goto L51
            r0 = 1
            r2.f19218c = r0
        L51:
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.i2 r0 = r2.f19216a
            r0.put(r3, r4)
            return
        L57:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhf r3 = r3.zzd()
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhg r3 = r3.zza()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_vision_barcode_bundled.Z0.e(com.google.android.gms.internal.mlkit_vision_barcode_bundled.Y0, java.lang.Object):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Z0) {
            return this.f19216a.equals(((Z0) obj).f19216a);
        }
        return false;
    }

    public final boolean f() {
        C2273i2 c2273i2 = this.f19216a;
        int i10 = c2273i2.f19286b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (!h(c2273i2.e(i11))) {
                return false;
            }
        }
        Iterator it = c2273i2.c().iterator();
        while (it.hasNext()) {
            if (!h((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void g(Map.Entry entry) {
        Y0 y10 = (Y0) entry.getKey();
        Object value = entry.getValue();
        boolean z10 = value instanceof C2341w1;
        y10.getClass();
        zzhg zzhgVarZze = y10.zze();
        zzhg zzhgVar = zzhg.MESSAGE;
        C2273i2 c2273i2 = this.f19216a;
        if (zzhgVarZze != zzhgVar) {
            if (z10) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            if (value instanceof S1) {
                ((S1) value).zzc();
                throw null;
            }
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                int length = bArr.length;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                value = bArr2;
            }
            c2273i2.put(y10, value);
            return;
        }
        Object obj = c2273i2.get(y10);
        if (obj instanceof C2341w1) {
            throw null;
        }
        if (obj != null) {
            if (z10) {
                throw null;
            }
            if (!(obj instanceof S1)) {
                c2273i2.put(y10, y10.p(((N1) obj).r(), (N1) value).g());
                return;
            }
            y10.zzc();
            throw null;
        }
        if (value instanceof S1) {
            ((S1) value).zzc();
            throw null;
        }
        if (value instanceof byte[]) {
            byte[] bArr3 = (byte[]) value;
            int length2 = bArr3.length;
            byte[] bArr4 = new byte[length2];
            System.arraycopy(bArr3, 0, bArr4, 0, length2);
            value = bArr4;
        }
        c2273i2.put(y10, value);
        if (z10) {
            this.f19218c = true;
        }
    }

    public final int hashCode() {
        return this.f19216a.hashCode();
    }
}
