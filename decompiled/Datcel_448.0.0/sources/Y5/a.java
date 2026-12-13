package Y5;

import A0.n;
import B2.x;
import D0.j;
import E.f;
import E2.e;
import V5.i;
import V5.o;
import Z5.b;
import b6.C0446a;
import b6.C0448c;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f8027g = {3808, 476, 2107, 1799};

    /* renamed from: a, reason: collision with root package name */
    public final b f8028a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8029b;

    /* renamed from: c, reason: collision with root package name */
    public int f8030c;

    /* renamed from: d, reason: collision with root package name */
    public int f8031d;

    /* renamed from: e, reason: collision with root package name */
    public int f8032e;

    /* renamed from: f, reason: collision with root package name */
    public int f8033f;

    public a(b bVar) {
        this.f8028a = bVar;
    }

    public static o[] b(o[] oVarArr, int i9, int i10) {
        float f9 = i10 / (i9 * 2.0f);
        o oVar = oVarArr[0];
        float f10 = oVar.f7104a;
        o oVar2 = oVarArr[2];
        float f11 = oVar2.f7104a;
        float f12 = f10 - f11;
        float f13 = oVar.f7105b;
        float f14 = oVar2.f7105b;
        float f15 = f13 - f14;
        float f16 = (f10 + f11) / 2.0f;
        float f17 = (f13 + f14) / 2.0f;
        float f18 = f12 * f9;
        float f19 = f15 * f9;
        o oVar3 = new o(f16 + f18, f17 + f19);
        o oVar4 = new o(f16 - f18, f17 - f19);
        o oVar5 = oVarArr[1];
        float f20 = oVar5.f7104a;
        o oVar6 = oVarArr[3];
        float f21 = oVar6.f7104a;
        float f22 = f20 - f21;
        float f23 = oVar5.f7105b;
        float f24 = oVar6.f7105b;
        float f25 = f23 - f24;
        float f26 = (f20 + f21) / 2.0f;
        float f27 = (f23 + f24) / 2.0f;
        float f28 = f22 * f9;
        float f29 = f9 * f25;
        return new o[]{oVar3, new o(f26 + f28, f27 + f29), oVar4, new o(f26 - f28, f27 - f29)};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final n a(boolean z8) {
        o c3;
        o oVar;
        o oVar2;
        o oVar3;
        char c9;
        o c10;
        o c11;
        o oVar4;
        o oVar5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j9;
        int i18;
        j jVar;
        j jVar2;
        boolean z9;
        j jVar3;
        b bVar = this.f8028a;
        int i19 = -1;
        int i20 = 2;
        int i21 = 1;
        int i22 = 0;
        try {
            o[] b9 = new f(bVar).b();
            oVar2 = b9[0];
            oVar3 = b9[1];
            oVar = b9[2];
            c3 = b9[3];
        } catch (i unused) {
            int i23 = bVar.f8177a / 2;
            int i24 = bVar.f8178b / 2;
            int i25 = i23 + 7;
            int i26 = i24 - 7;
            o c12 = e(new j(i25, i26, 4), false, 1, -1).c();
            int i27 = i24 + 7;
            o c13 = e(new j(i25, i27, 4), false, 1, 1).c();
            int i28 = i23 - 7;
            o c14 = e(new j(i28, i27, 4), false, -1, 1).c();
            c3 = e(new j(i28, i26, 4), false, -1, -1).c();
            oVar = c14;
            oVar2 = c12;
            oVar3 = c13;
        }
        int H8 = e.H((((oVar2.f7104a + c3.f7104a) + oVar3.f7104a) + oVar.f7104a) / 4.0f);
        int H9 = e.H((((oVar2.f7105b + c3.f7105b) + oVar3.f7105b) + oVar.f7105b) / 4.0f);
        char c15 = 15;
        try {
            o[] b10 = new f(bVar, 15, H8, H9).b();
            oVar5 = b10[0];
            oVar4 = b10[1];
            c10 = b10[2];
            c11 = b10[3];
            c9 = 3;
        } catch (i unused2) {
            int i29 = H8 + 7;
            int i30 = H9 - 7;
            o c16 = e(new j(i29, i30, 4), false, 1, -1).c();
            int i31 = H9 + 7;
            c9 = 3;
            o c17 = e(new j(i29, i31, 4), false, 1, 1).c();
            int i32 = H8 - 7;
            c10 = e(new j(i32, i31, 4), false, -1, 1).c();
            c11 = e(new j(i32, i30, 4), false, -1, -1).c();
            oVar4 = c17;
            oVar5 = c16;
        }
        j jVar4 = new j(e.H((((oVar5.f7104a + c11.f7104a) + oVar4.f7104a) + c10.f7104a) / 4.0f), e.H((((oVar5.f7105b + c11.f7105b) + oVar4.f7105b) + c10.f7105b) / 4.0f), 4);
        this.f8032e = 1;
        boolean z10 = true;
        j jVar5 = jVar4;
        j jVar6 = jVar5;
        j jVar7 = jVar6;
        while (true) {
            int i33 = this.f8032e;
            i9 = jVar7.f1283c;
            i10 = i22;
            i11 = jVar7.f1282b;
            char c18 = c15;
            i12 = jVar4.f1283c;
            i13 = jVar4.f1282b;
            if (i33 >= 9) {
                i14 = i20;
                i15 = i21;
                break;
            }
            j e9 = e(jVar4, z10, i21, i19);
            j e10 = e(jVar5, z10, i21, i21);
            j e11 = e(jVar6, z10, i19, i21);
            j e12 = e(jVar7, z10, i19, i19);
            if (this.f8032e > i20) {
                int i34 = e12.f1282b;
                i15 = i21;
                int i35 = e9.f1282b;
                int i36 = i34 - i35;
                i14 = i20;
                int i37 = e12.f1283c;
                int i38 = e9.f1283c;
                int i39 = i37 - i38;
                float sqrt = ((float) Math.sqrt((i39 * i39) + (i36 * i36))) * this.f8032e;
                int i40 = i11 - i13;
                int i41 = i9 - i12;
                double sqrt2 = sqrt / (((float) Math.sqrt((i41 * i41) + (i40 * i40))) * (this.f8032e + 2));
                if (sqrt2 < 0.75d || sqrt2 > 1.25d) {
                    break;
                }
                jVar = e9;
                j jVar8 = new j(i35 - 3, i38 + 3, 4);
                jVar2 = e12;
                j jVar9 = new j(e10.f1282b - 3, e10.f1283c - 3, 4);
                z9 = z10;
                j jVar10 = new j(e11.f1282b + 3, e11.f1283c - 3, 4);
                jVar3 = e10;
                j jVar11 = new j(i34 + 3, i37 + 3, 4);
                int c19 = c(jVar11, jVar8);
                if (c19 == 0 || c(jVar8, jVar9) != c19 || c(jVar9, jVar10) != c19 || c(jVar10, jVar11) != c19) {
                    break;
                }
            } else {
                i14 = i20;
                i15 = i21;
                jVar = e9;
                jVar2 = e12;
                z9 = z10;
                jVar3 = e10;
            }
            z10 = !z9;
            this.f8032e++;
            jVar6 = e11;
            i22 = i10;
            c15 = c18;
            i21 = i15;
            jVar5 = jVar3;
            i20 = i14;
            jVar4 = jVar;
            jVar7 = jVar2;
            i19 = -1;
        }
        int i42 = this.f8032e;
        if (i42 != 5 && i42 != 7) {
            throw i.f7080c;
        }
        this.f8029b = i42 == 5 ? i15 : i10;
        int i43 = i42 * 2;
        o[] b11 = b(new o[]{new o(i13 + 0.5f, i12 - 0.5f), new o(jVar5.f1282b + 0.5f, jVar5.f1283c + 0.5f), new o(jVar6.f1282b - 0.5f, jVar6.f1283c + 0.5f), new o(i11 - 0.5f, i9 - 0.5f)}, i43 - 3, i43);
        if (z8) {
            o oVar6 = b11[i10];
            b11[i10] = b11[i14];
            b11[i14] = oVar6;
        }
        if (!g(b11[i10]) || !g(b11[i15]) || !g(b11[i14]) || !g(b11[c9])) {
            throw i.f7080c;
        }
        int i44 = this.f8032e * 2;
        int[] iArr = {h(b11[i10], b11[i15], i44), h(b11[i15], b11[i14], i44), h(b11[i14], b11[c9], i44), h(b11[c9], b11[i10], i44)};
        int i45 = i10;
        int i46 = i45;
        while (i45 < 4) {
            int i47 = iArr[i45];
            i46 = (i46 << 3) + ((i47 >> (i44 - 2)) << 1) + (i47 & 1);
            i45++;
        }
        int i48 = ((i46 & 1) << 11) + (i46 >> 1);
        for (int i49 = i10; i49 < 4; i49++) {
            int i50 = i14;
            if (Integer.bitCount(f8027g[i49] ^ i48) <= i50) {
                this.f8033f = i49;
                long j10 = 0;
                int i51 = i10;
                while (true) {
                    i16 = 10;
                    if (i51 >= 4) {
                        break;
                    }
                    int i52 = iArr[(this.f8033f + i51) % 4];
                    if (this.f8029b) {
                        j9 = j10 << 7;
                        i18 = (i52 >> 1) & 127;
                    } else {
                        j9 = j10 << 10;
                        i18 = ((i52 >> 2) & 992) + ((i52 >> 1) & 31);
                    }
                    j10 = j9 + i18;
                    i51++;
                }
                if (this.f8029b) {
                    i16 = 7;
                    i17 = 2;
                } else {
                    i17 = 4;
                }
                int i53 = i16 - i17;
                int[] iArr2 = new int[i16];
                for (int i54 = i16 - 1; i54 >= 0; i54--) {
                    iArr2[i54] = ((int) j10) & 15;
                    j10 >>= 4;
                }
                try {
                    new Y6.f(C0446a.f9461k, 6).q(iArr2, i53);
                    int i55 = i10;
                    int i56 = i55;
                    while (i55 < i17) {
                        i56 = (i56 << 4) + iArr2[i55];
                        i55++;
                    }
                    if (this.f8029b) {
                        this.f8030c = (i56 >> 6) + 1;
                        this.f8031d = (i56 & 63) + 1;
                    } else {
                        this.f8030c = (i56 >> 11) + 1;
                        this.f8031d = (i56 & 2047) + 1;
                    }
                    int i57 = this.f8033f;
                    o oVar7 = b11[i57 % 4];
                    o oVar8 = b11[(i57 + 1) % 4];
                    o oVar9 = b11[(i57 + 2) % 4];
                    o oVar10 = b11[(i57 + 3) % 4];
                    int d4 = d();
                    float f9 = d4 / 2.0f;
                    float f10 = this.f8032e;
                    float f11 = f9 - f10;
                    float f12 = f9 + f10;
                    return new n(x.t(bVar, d4, d4, Z5.e.a(f11, f11, f12, f11, f12, f12, f11, f12, oVar7.f7104a, oVar7.f7105b, oVar8.f7104a, oVar8.f7105b, oVar9.f7104a, oVar9.f7105b, oVar10.f7104a, oVar10.f7105b)), b(b11, this.f8032e * 2, d()), this.f8029b, this.f8031d, this.f8030c);
                } catch (C0448c unused3) {
                    throw i.f7080c;
                }
            }
            i14 = i50;
        }
        throw i.f7080c;
    }

    public final int c(j jVar, j jVar2) {
        int i9 = jVar.f1282b;
        int i10 = i9 - jVar2.f1282b;
        int i11 = jVar.f1283c;
        int i12 = i11 - jVar2.f1283c;
        float sqrt = (float) Math.sqrt((i12 * i12) + (i10 * i10));
        float f9 = (r1 - i9) / sqrt;
        float f10 = (r13 - i11) / sqrt;
        float f11 = i9;
        float f12 = i11;
        b bVar = this.f8028a;
        boolean b9 = bVar.b(i9, i11);
        int ceil = (int) Math.ceil(sqrt);
        int i13 = 0;
        for (int i14 = 0; i14 < ceil; i14++) {
            f11 += f9;
            f12 += f10;
            if (bVar.b(e.H(f11), e.H(f12)) != b9) {
                i13++;
            }
        }
        float f13 = i13 / sqrt;
        if (f13 <= 0.1f || f13 >= 0.9f) {
            return (f13 <= 0.1f) == b9 ? 1 : -1;
        }
        return 0;
    }

    public final int d() {
        if (this.f8029b) {
            return (this.f8030c * 4) + 11;
        }
        int i9 = this.f8030c;
        if (i9 <= 4) {
            return (i9 * 4) + 15;
        }
        return ((((i9 - 4) / 8) + 1) * 2) + (i9 * 4) + 15;
    }

    public final j e(j jVar, boolean z8, int i9, int i10) {
        b bVar;
        int i11 = jVar.f1282b + i9;
        int i12 = jVar.f1283c;
        while (true) {
            i12 += i10;
            boolean f9 = f(i11, i12);
            bVar = this.f8028a;
            if (!f9 || bVar.b(i11, i12) != z8) {
                break;
            }
            i11 += i9;
        }
        int i13 = i11 - i9;
        int i14 = i12 - i10;
        while (f(i13, i14) && bVar.b(i13, i14) == z8) {
            i13 += i9;
        }
        int i15 = i13 - i9;
        while (f(i15, i14) && bVar.b(i15, i14) == z8) {
            i14 += i10;
        }
        return new j(i15, i14 - i10, 4);
    }

    public final boolean f(int i9, int i10) {
        if (i9 < 0) {
            return false;
        }
        b bVar = this.f8028a;
        return i9 < bVar.f8177a && i10 > 0 && i10 < bVar.f8178b;
    }

    public final boolean g(o oVar) {
        return f(e.H(oVar.f7104a), e.H(oVar.f7105b));
    }

    public final int h(o oVar, o oVar2, int i9) {
        float f9 = oVar.f7104a - oVar2.f7104a;
        float f10 = oVar.f7105b;
        float f11 = oVar2.f7105b;
        float f12 = f10 - f11;
        float sqrt = (float) Math.sqrt((f12 * f12) + (f9 * f9));
        float f13 = sqrt / i9;
        float f14 = oVar2.f7104a;
        float f15 = oVar.f7104a;
        float f16 = ((f14 - f15) * f13) / sqrt;
        float f17 = ((f11 - f10) * f13) / sqrt;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            float f18 = i11;
            if (this.f8028a.b(e.H((f18 * f16) + f15), e.H((f18 * f17) + f10))) {
                i10 |= 1 << ((i9 - i11) - 1);
            }
        }
        return i10;
    }
}
