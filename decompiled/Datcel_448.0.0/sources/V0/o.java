package V0;

import C0.u0;
import java.util.Objects;
import v0.C1353P;
import v0.C1372o;
import x4.AbstractC1441B;
import x4.h0;
import x4.i0;
import x4.p0;

/* loaded from: classes.dex */
public final class o extends n {

    /* renamed from: A, reason: collision with root package name */
    public final int f6988A;

    /* renamed from: B, reason: collision with root package name */
    public final int f6989B;

    /* renamed from: C, reason: collision with root package name */
    public final boolean f6990C;

    /* renamed from: D, reason: collision with root package name */
    public final int f6991D;

    /* renamed from: E, reason: collision with root package name */
    public final boolean f6992E;

    /* renamed from: F, reason: collision with root package name */
    public final int f6993F;

    /* renamed from: G, reason: collision with root package name */
    public final boolean f6994G;

    /* renamed from: H, reason: collision with root package name */
    public final boolean f6995H;

    /* renamed from: I, reason: collision with root package name */
    public final int f6996I;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6997e;

    /* renamed from: f, reason: collision with root package name */
    public final j f6998f;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f6999t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f7000u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f7001v;

    /* renamed from: w, reason: collision with root package name */
    public final int f7002w;

    /* renamed from: x, reason: collision with root package name */
    public final int f7003x;

    /* renamed from: y, reason: collision with root package name */
    public final int f7004y;

    /* renamed from: z, reason: collision with root package name */
    public final int f7005z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x010d A[EDGE_INSN: B:136:0x010d->B:77:0x010d BREAK  A[LOOP:1: B:69:0x00f3->B:134:0x010b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o(int i9, C1353P c1353p, int i10, j jVar, int i11, String str, int i12, boolean z8) {
        super(i9, c1353p, i10);
        boolean z9;
        boolean z10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        i0 i0Var;
        C1372o c1372o;
        String str2;
        boolean z11;
        boolean z12;
        int i18;
        C1372o c1372o2;
        int i19;
        int i20;
        float f9;
        int i21;
        C1372o c1372o3;
        int i22;
        int i23;
        int i24;
        int i25 = 4;
        int i26 = 2;
        this.f6998f = jVar;
        int i27 = jVar.f6968u ? 24 : 16;
        this.f6992E = false;
        if (z8 && (((i22 = (c1372o3 = this.f6987d).f16977u) == -1 || i22 <= jVar.f16832a) && ((i23 = c1372o3.f16978v) == -1 || i23 <= jVar.f16833b))) {
            float f10 = c1372o3.f16981y;
            if ((f10 == -1.0f || f10 <= jVar.f16834c) && ((i24 = c1372o3.f16968j) == -1 || i24 <= jVar.f16835d)) {
                z9 = true;
                this.f6997e = z9;
                if (z8 && (((i19 = (c1372o2 = this.f6987d).f16977u) == -1 || i19 >= 0) && ((i20 = c1372o2.f16978v) == -1 || i20 >= 0))) {
                    f9 = c1372o2.f16981y;
                    if ((f9 != -1.0f || f9 >= 0) && ((i21 = c1372o2.f16968j) == -1 || i21 >= 0)) {
                        z10 = true;
                        this.f6999t = z10;
                        this.f7000u = u0.p(i11, false);
                        C1372o c1372o4 = this.f6987d;
                        float f11 = c1372o4.f16981y;
                        this.f7001v = f11 == -1.0f && f11 >= 10.0f;
                        this.f7002w = c1372o4.f16968j;
                        int i28 = c1372o4.f16977u;
                        this.f7003x = (i28 != -1 || (i18 = c1372o4.f16978v) == -1) ? -1 : i28 * i18;
                        i13 = 0;
                        while (true) {
                            i0 i0Var2 = jVar.f16841j;
                            i14 = i0Var2.f17554d;
                            i15 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                            if (i13 < i14) {
                                i16 = 0;
                                i13 = Integer.MAX_VALUE;
                                break;
                            } else {
                                i16 = p.d(this.f6987d, (String) i0Var2.get(i13), false);
                                if (i16 > 0) {
                                    break;
                                } else {
                                    i13++;
                                }
                            }
                        }
                        this.f7005z = i13;
                        this.f6988A = i16;
                        int i29 = this.f6987d.f16964f;
                        h0 h0Var = p.f7006k;
                        this.f6989B = (i29 == 0 && i29 == 0) ? Integer.MAX_VALUE : Integer.bitCount(0);
                        int i30 = this.f6987d.f16964f;
                        this.f6990C = (i30 == 0 && (i30 & 1) == 0) ? false : true;
                        this.f6991D = p.d(this.f6987d, str, p.g(str) != null);
                        i17 = 0;
                        while (true) {
                            i0Var = jVar.f16840i;
                            if (i17 < i0Var.f17554d) {
                                String str3 = this.f6987d.f16970n;
                                if (str3 != null && str3.equals(i0Var.get(i17))) {
                                    i15 = i17;
                                    break;
                                }
                                i17++;
                            } else {
                                break;
                            }
                        }
                        this.f7004y = i15;
                        this.f6994G = (i11 & 384) != 128;
                        this.f6995H = (i11 & 64) != 64;
                        c1372o = this.f6987d;
                        str2 = c1372o.f16970n;
                        if (str2 != null) {
                            switch (str2.hashCode()) {
                                case -1851077871:
                                    if (str2.equals("video/dolby-vision")) {
                                        z12 = false;
                                        break;
                                    }
                                    z12 = -1;
                                    break;
                                case -1662735862:
                                    if (str2.equals("video/av01")) {
                                        z12 = true;
                                        break;
                                    }
                                    z12 = -1;
                                    break;
                                case -1662541442:
                                    if (str2.equals("video/hevc")) {
                                        z12 = 2;
                                        break;
                                    }
                                    z12 = -1;
                                    break;
                                case 1331836730:
                                    if (str2.equals("video/avc")) {
                                        z12 = 3;
                                        break;
                                    }
                                    z12 = -1;
                                    break;
                                case 1599127257:
                                    if (str2.equals("video/x-vnd.on2.vp9")) {
                                        z12 = 4;
                                        break;
                                    }
                                    z12 = -1;
                                    break;
                                default:
                                    z12 = -1;
                                    break;
                            }
                            switch (z12) {
                                case false:
                                    i25 = 5;
                                    break;
                                case true:
                                    i25 = 3;
                                    break;
                                case true:
                                    i25 = 1;
                                    break;
                                case true:
                                    i25 = 2;
                                    break;
                            }
                            this.f6996I = i25;
                            if ((c1372o.f16964f & 16384) == 0) {
                                j jVar2 = this.f6998f;
                                if (u0.p(i11, jVar2.f6972y) && ((z11 = this.f6997e) || jVar2.f6967t)) {
                                    if (!u0.p(i11, false) || !this.f6999t || !z11 || c1372o.f16968j == -1 || (i27 & i11) == 0) {
                                        i26 = 1;
                                    }
                                    this.f6993F = i26;
                                }
                            }
                            i26 = 0;
                            this.f6993F = i26;
                        }
                        i25 = 0;
                        this.f6996I = i25;
                        if ((c1372o.f16964f & 16384) == 0) {
                        }
                        i26 = 0;
                        this.f6993F = i26;
                    }
                }
                z10 = false;
                this.f6999t = z10;
                this.f7000u = u0.p(i11, false);
                C1372o c1372o42 = this.f6987d;
                float f112 = c1372o42.f16981y;
                this.f7001v = f112 == -1.0f && f112 >= 10.0f;
                this.f7002w = c1372o42.f16968j;
                int i282 = c1372o42.f16977u;
                this.f7003x = (i282 != -1 || (i18 = c1372o42.f16978v) == -1) ? -1 : i282 * i18;
                i13 = 0;
                while (true) {
                    i0 i0Var22 = jVar.f16841j;
                    i14 = i0Var22.f17554d;
                    i15 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                    if (i13 < i14) {
                    }
                    i13++;
                }
                this.f7005z = i13;
                this.f6988A = i16;
                int i292 = this.f6987d.f16964f;
                h0 h0Var2 = p.f7006k;
                this.f6989B = (i292 == 0 && i292 == 0) ? Integer.MAX_VALUE : Integer.bitCount(0);
                int i302 = this.f6987d.f16964f;
                this.f6990C = (i302 == 0 && (i302 & 1) == 0) ? false : true;
                this.f6991D = p.d(this.f6987d, str, p.g(str) != null);
                i17 = 0;
                while (true) {
                    i0Var = jVar.f16840i;
                    if (i17 < i0Var.f17554d) {
                    }
                    i17++;
                }
                this.f7004y = i15;
                this.f6994G = (i11 & 384) != 128;
                this.f6995H = (i11 & 64) != 64;
                c1372o = this.f6987d;
                str2 = c1372o.f16970n;
                if (str2 != null) {
                }
                i25 = 0;
                this.f6996I = i25;
                if ((c1372o.f16964f & 16384) == 0) {
                }
                i26 = 0;
                this.f6993F = i26;
            }
        }
        z9 = false;
        this.f6997e = z9;
        if (z8) {
            f9 = c1372o2.f16981y;
            if (f9 != -1.0f) {
            }
            z10 = true;
            this.f6999t = z10;
            this.f7000u = u0.p(i11, false);
            C1372o c1372o422 = this.f6987d;
            float f1122 = c1372o422.f16981y;
            this.f7001v = f1122 == -1.0f && f1122 >= 10.0f;
            this.f7002w = c1372o422.f16968j;
            int i2822 = c1372o422.f16977u;
            this.f7003x = (i2822 != -1 || (i18 = c1372o422.f16978v) == -1) ? -1 : i2822 * i18;
            i13 = 0;
            while (true) {
                i0 i0Var222 = jVar.f16841j;
                i14 = i0Var222.f17554d;
                i15 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                if (i13 < i14) {
                }
                i13++;
            }
            this.f7005z = i13;
            this.f6988A = i16;
            int i2922 = this.f6987d.f16964f;
            h0 h0Var22 = p.f7006k;
            this.f6989B = (i2922 == 0 && i2922 == 0) ? Integer.MAX_VALUE : Integer.bitCount(0);
            int i3022 = this.f6987d.f16964f;
            this.f6990C = (i3022 == 0 && (i3022 & 1) == 0) ? false : true;
            this.f6991D = p.d(this.f6987d, str, p.g(str) != null);
            i17 = 0;
            while (true) {
                i0Var = jVar.f16840i;
                if (i17 < i0Var.f17554d) {
                }
                i17++;
            }
            this.f7004y = i15;
            this.f6994G = (i11 & 384) != 128;
            this.f6995H = (i11 & 64) != 64;
            c1372o = this.f6987d;
            str2 = c1372o.f16970n;
            if (str2 != null) {
            }
            i25 = 0;
            this.f6996I = i25;
            if ((c1372o.f16964f & 16384) == 0) {
            }
            i26 = 0;
            this.f6993F = i26;
        }
        z10 = false;
        this.f6999t = z10;
        this.f7000u = u0.p(i11, false);
        C1372o c1372o4222 = this.f6987d;
        float f11222 = c1372o4222.f16981y;
        this.f7001v = f11222 == -1.0f && f11222 >= 10.0f;
        this.f7002w = c1372o4222.f16968j;
        int i28222 = c1372o4222.f16977u;
        this.f7003x = (i28222 != -1 || (i18 = c1372o4222.f16978v) == -1) ? -1 : i28222 * i18;
        i13 = 0;
        while (true) {
            i0 i0Var2222 = jVar.f16841j;
            i14 = i0Var2222.f17554d;
            i15 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            if (i13 < i14) {
            }
            i13++;
        }
        this.f7005z = i13;
        this.f6988A = i16;
        int i29222 = this.f6987d.f16964f;
        h0 h0Var222 = p.f7006k;
        this.f6989B = (i29222 == 0 && i29222 == 0) ? Integer.MAX_VALUE : Integer.bitCount(0);
        int i30222 = this.f6987d.f16964f;
        this.f6990C = (i30222 == 0 && (i30222 & 1) == 0) ? false : true;
        this.f6991D = p.d(this.f6987d, str, p.g(str) != null);
        i17 = 0;
        while (true) {
            i0Var = jVar.f16840i;
            if (i17 < i0Var.f17554d) {
            }
            i17++;
        }
        this.f7004y = i15;
        this.f6994G = (i11 & 384) != 128;
        this.f6995H = (i11 & 64) != 64;
        c1372o = this.f6987d;
        str2 = c1372o.f16970n;
        if (str2 != null) {
        }
        i25 = 0;
        this.f6996I = i25;
        if ((c1372o.f16964f & 16384) == 0) {
        }
        i26 = 0;
        this.f6993F = i26;
    }

    public static int c(o oVar, o oVar2) {
        AbstractC1441B c3 = AbstractC1441B.f17481a.c(oVar.f7000u, oVar2.f7000u);
        Integer valueOf = Integer.valueOf(oVar.f7005z);
        Integer valueOf2 = Integer.valueOf(oVar2.f7005z);
        p0 p0Var = p0.f17589a;
        AbstractC1441B b9 = c3.b(valueOf, valueOf2, p0Var).a(oVar.f6988A, oVar2.f6988A).a(oVar.f6989B, oVar2.f6989B).c(oVar.f6990C, oVar2.f6990C).a(oVar.f6991D, oVar2.f6991D).c(oVar.f7001v, oVar2.f7001v).c(oVar.f6997e, oVar2.f6997e).c(oVar.f6999t, oVar2.f6999t).b(Integer.valueOf(oVar.f7004y), Integer.valueOf(oVar2.f7004y), p0Var);
        boolean z8 = oVar2.f6994G;
        boolean z9 = oVar.f6994G;
        AbstractC1441B c9 = b9.c(z9, z8);
        boolean z10 = oVar2.f6995H;
        boolean z11 = oVar.f6995H;
        AbstractC1441B c10 = c9.c(z11, z10);
        if (z9 && z11) {
            c10 = c10.a(oVar.f6996I, oVar2.f6996I);
        }
        return c10.e();
    }

    @Override // V0.n
    public final int a() {
        return this.f6993F;
    }

    @Override // V0.n
    public final boolean b(n nVar) {
        o oVar = (o) nVar;
        if (!this.f6992E && !Objects.equals(this.f6987d.f16970n, oVar.f6987d.f16970n)) {
            return false;
        }
        this.f6998f.getClass();
        return this.f6994G == oVar.f6994G && this.f6995H == oVar.f6995H;
    }
}
