package m6;

import D6.i;
import N1.g0;
import V5.o;
import androidx.lifecycle.G;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import l5.g;
import l6.AbstractC0981a;
import l6.C0982b;
import n6.C1009a;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final G f14270a = new G(21);

    /* JADX WARN: Multi-variable type inference failed */
    public static b a(d dVar) {
        int i9;
        b bVar;
        int[] iArr;
        int i10;
        g0 g0Var;
        o oVar;
        o oVar2;
        o oVar3;
        o oVar4;
        g0 g0Var2 = null;
        if (dVar == null) {
            return null;
        }
        g0 A8 = dVar.A();
        int i11 = -1;
        g0[] g0VarArr = (g0[]) dVar.f14179c;
        boolean z8 = dVar.f14268d;
        b bVar2 = (b) dVar.f14178b;
        if (A8 == null) {
            iArr = null;
            bVar = 0;
        } else {
            o oVar5 = z8 ? bVar2.f14257b : bVar2.f14259d;
            o oVar6 = z8 ? bVar2.f14258c : bVar2.f14260e;
            int n2 = dVar.n((int) oVar5.f7105b);
            int n5 = dVar.n((int) oVar6.f7105b);
            int i12 = -1;
            int i13 = 0;
            int i14 = 1;
            while (true) {
                i9 = A8.f4580f;
                if (n2 >= n5) {
                    break;
                }
                g0 g0Var3 = g0VarArr[n2];
                if (g0Var3 != null) {
                    g0Var3.c();
                    int i15 = g0Var3.f4580f;
                    g0Var = g0Var2;
                    int i16 = i15 - i12;
                    if (i16 == 0) {
                        i13++;
                    } else if (i16 == 1) {
                        i14 = Math.max(i14, i13);
                        i12 = g0Var3.f4580f;
                        i13 = 1;
                    } else if (i15 >= i9) {
                        g0VarArr[n2] = g0Var;
                    } else {
                        i13 = 1;
                        i12 = i15;
                    }
                } else {
                    g0Var = g0Var2;
                }
                n2++;
                g0Var2 = g0Var;
            }
            bVar = g0Var2;
            iArr = new int[i9];
            for (g0 g0Var4 : g0VarArr) {
                if (g0Var4 != null && (i10 = g0Var4.f4580f) < i9) {
                    iArr[i10] = iArr[i10] + 1;
                }
            }
        }
        if (iArr == null) {
            return bVar;
        }
        for (int i17 : iArr) {
            i11 = Math.max(i11, i17);
        }
        int i18 = 0;
        for (int i19 : iArr) {
            i18 += i11 - i19;
            if (i19 > 0) {
                break;
            }
        }
        for (int i20 = 0; i18 > 0 && g0VarArr[i20] == null; i20++) {
            i18--;
        }
        int i21 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i22 = iArr[length];
            i21 += i11 - i22;
            if (i22 > 0) {
                break;
            }
        }
        for (int length2 = g0VarArr.length - 1; i21 > 0 && g0VarArr[length2] == null; length2--) {
            i21--;
        }
        o oVar7 = bVar2.f14257b;
        o oVar8 = bVar2.f14259d;
        if (i18 > 0) {
            o oVar9 = z8 ? oVar7 : oVar8;
            o oVar10 = new o(oVar9.f7104a, ((int) oVar9.f7105b) - i18 >= 0 ? r6 : 0);
            if (z8) {
                oVar2 = oVar8;
                oVar = oVar10;
            } else {
                oVar = oVar7;
                oVar2 = oVar10;
            }
        } else {
            oVar = oVar7;
            oVar2 = oVar8;
        }
        o oVar11 = bVar2.f14258c;
        o oVar12 = bVar2.f14260e;
        if (i21 > 0) {
            o oVar13 = z8 ? oVar11 : oVar12;
            int i23 = ((int) oVar13.f7105b) + i21;
            int i24 = bVar2.f14256a.f8178b;
            if (i23 >= i24) {
                i23 = i24 - 1;
            }
            o oVar14 = new o(oVar13.f7104a, i23);
            if (z8) {
                oVar4 = oVar12;
                oVar3 = oVar14;
            } else {
                oVar3 = oVar11;
                oVar4 = oVar14;
            }
        } else {
            oVar3 = oVar11;
            oVar4 = oVar12;
        }
        return new b(bVar2.f14256a, oVar, oVar3, oVar2, oVar4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0430, code lost:
    
        throw V5.e.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:276:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04af A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i b(int[] iArr, int i9, int[] iArr2) {
        int[] iArr3;
        C1009a c1009a;
        int i10;
        int i11;
        int i12;
        int i13;
        C1009a c1009a2;
        int i14;
        g gVar;
        g gVar2;
        g gVar3;
        int i15;
        int i16;
        int i17 = 2;
        int i18 = 1;
        if (iArr.length == 0) {
            throw V5.e.a();
        }
        int i19 = 1 << (i9 + 1);
        if (iArr2.length > (i19 / 2) + 3 || i19 < 0 || i19 > 512) {
            throw V5.b.a();
        }
        G g2 = f14270a;
        g2.getClass();
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        int length = iArr.length;
        int i20 = 0;
        if (length <= 1 || iArr[0] != 0) {
            iArr3 = iArr;
        } else {
            int i21 = 1;
            while (i21 < length && iArr[i21] == 0) {
                i21++;
            }
            if (i21 == length) {
                iArr3 = new int[]{0};
            } else {
                int i22 = length - i21;
                int[] iArr4 = new int[i22];
                System.arraycopy(iArr, i21, iArr4, 0, i22);
                iArr3 = iArr4;
            }
        }
        int[] iArr5 = new int[i19];
        int i23 = i19;
        boolean z8 = false;
        while (true) {
            c1009a = (C1009a) g2.f9048b;
            if (i23 <= 0) {
                break;
            }
            int i24 = c1009a.f14380a[i23];
            if (i24 == 0) {
                i16 = iArr3[iArr3.length - 1];
                i15 = i17;
            } else if (i24 == 1) {
                int i25 = 0;
                for (int i26 : iArr3) {
                    i25 = c1009a.a(i25, i26);
                }
                i15 = i17;
                i16 = i25;
            } else {
                int i27 = iArr3[0];
                int length2 = iArr3.length;
                int i28 = 1;
                while (i28 < length2) {
                    i27 = c1009a.a(c1009a.c(i24, i27), iArr3[i28]);
                    i28++;
                    i17 = i17;
                }
                i15 = i17;
                i16 = i27;
            }
            iArr5[i19 - i23] = i16;
            if (i16 != 0) {
                z8 = true;
            }
            i23--;
            i17 = i15;
            z8 = z8;
        }
        int i29 = i17;
        int i30 = -1;
        if (z8) {
            g gVar4 = c1009a.f14383d;
            for (int i31 : iArr2) {
                gVar4 = gVar4.s(new g(c1009a, new int[]{(929 - c1009a.f14380a[(iArr.length - 1) - i31]) % 929, 1}));
            }
            g gVar5 = new g(c1009a, iArr5);
            if (i19 < 0) {
                throw new IllegalArgumentException();
            }
            int[] iArr6 = new int[i19 + 1];
            iArr6[0] = 1;
            g gVar6 = new g(c1009a, iArr6);
            if (gVar6.l() >= gVar5.l()) {
                gVar6 = gVar5;
                gVar5 = gVar6;
            }
            g gVar7 = c1009a.f14382c;
            g gVar8 = c1009a.f14383d;
            g gVar9 = gVar6;
            g gVar10 = gVar5;
            g gVar11 = gVar9;
            g gVar12 = gVar7;
            while (gVar11.l() >= i19 / 2) {
                if (gVar11.o()) {
                    throw V5.b.a();
                }
                int b9 = c1009a.b(gVar11.i(gVar11.l()));
                g gVar13 = gVar7;
                while (gVar10.l() >= gVar11.l() && !gVar10.o()) {
                    int l = gVar10.l() - gVar11.l();
                    int c3 = c1009a.c(gVar10.i(gVar10.l()), b9);
                    if (l < 0) {
                        throw new IllegalArgumentException();
                    }
                    if (c3 == 0) {
                        i14 = i18;
                        gVar = gVar7;
                    } else {
                        int[] iArr7 = new int[l + 1];
                        iArr7[i20] = c3;
                        i14 = i18;
                        gVar = new g(c1009a, iArr7);
                    }
                    gVar13 = gVar13.a(gVar);
                    if (l < 0) {
                        throw new IllegalArgumentException();
                    }
                    C1009a c1009a3 = (C1009a) gVar11.f14178b;
                    if (c3 == 0) {
                        gVar3 = c1009a3.f14382c;
                        gVar2 = gVar7;
                    } else {
                        int[] iArr8 = (int[]) gVar11.f14179c;
                        int length3 = iArr8.length;
                        int[] iArr9 = new int[l + length3];
                        int i32 = 0;
                        while (i32 < length3) {
                            iArr9[i32] = c1009a3.c(iArr8[i32], c3);
                            i32++;
                            gVar7 = gVar7;
                        }
                        gVar2 = gVar7;
                        gVar3 = new g(c1009a3, iArr9);
                    }
                    gVar10 = gVar10.x(gVar3);
                    gVar7 = gVar2;
                    i18 = i14;
                    i20 = 0;
                }
                g gVar14 = gVar7;
                int i33 = i18;
                g x8 = gVar13.s(gVar8).x(gVar12);
                int[] iArr10 = (int[]) x8.f14179c;
                int length4 = iArr10.length;
                int[] iArr11 = new int[length4];
                int i34 = 0;
                while (true) {
                    c1009a2 = (C1009a) x8.f14178b;
                    if (i34 < length4) {
                        int i35 = iArr10[i34];
                        c1009a2.getClass();
                        iArr11[i34] = (929 - i35) % 929;
                        i34++;
                    }
                }
                g gVar15 = new g(c1009a2, iArr11);
                g gVar16 = gVar10;
                gVar10 = gVar11;
                gVar11 = gVar16;
                gVar12 = gVar8;
                i18 = i33;
                i20 = 0;
                gVar8 = gVar15;
                gVar7 = gVar14;
            }
            int i36 = i18;
            int i37 = i20;
            int i38 = gVar8.i(i37);
            if (i38 == 0) {
                throw V5.b.a();
            }
            int b10 = c1009a.b(i38);
            g[] gVarArr = {gVar8.r(b10), gVar11.r(b10)};
            g gVar17 = gVarArr[i37];
            g gVar18 = gVarArr[i36];
            int l8 = gVar17.l();
            int[] iArr12 = new int[l8];
            int i39 = 0;
            for (int i40 = i36; i40 < 929 && i39 < l8; i40++) {
                if (gVar17.e(i40) == 0) {
                    iArr12[i39] = c1009a.b(i40);
                    i39++;
                }
            }
            if (i39 != l8) {
                throw V5.b.a();
            }
            int l9 = gVar17.l();
            int[] iArr13 = new int[l9];
            for (int i41 = i36; i41 <= l9; i41++) {
                iArr13[l9 - i41] = c1009a.c(i41, gVar17.i(i41));
            }
            if (l9 == 0) {
                throw new IllegalArgumentException();
            }
            if (l9 > i36 && iArr13[0] == 0) {
                int i42 = i36;
                while (i42 < l9 && iArr13[i42] == 0) {
                    i42 += i36;
                }
                if (i42 == l9) {
                    iArr13 = new int[]{0};
                } else {
                    int i43 = l9 - i42;
                    int[] iArr14 = new int[i43];
                    System.arraycopy(iArr13, i42, iArr14, 0, i43);
                    iArr13 = iArr14;
                }
            }
            int[] iArr15 = new int[l8];
            int i44 = 0;
            while (i44 < l8) {
                int b11 = c1009a.b(iArr12[i44]);
                int e9 = (929 - gVar18.e(b11)) % 929;
                if (b11 == 0) {
                    i12 = 1;
                    i13 = iArr13[iArr13.length - 1];
                } else {
                    i12 = 1;
                    if (b11 == 1) {
                        int i45 = 0;
                        for (int i46 : iArr13) {
                            i45 = c1009a.a(i45, i46);
                        }
                        i13 = i45;
                    } else {
                        int i47 = iArr13[0];
                        int length5 = iArr13.length;
                        for (int i48 = 1; i48 < length5; i48++) {
                            i47 = c1009a.a(c1009a.c(b11, i47), iArr13[i48]);
                        }
                        i13 = i47;
                    }
                }
                iArr15[i44] = c1009a.c(e9, c1009a.b(i13));
                i44 += i12;
            }
            for (int i49 = 0; i49 < l8; i49++) {
                int length6 = iArr.length - 1;
                int i50 = iArr12[i49];
                if (i50 == 0) {
                    throw new IllegalArgumentException();
                }
                int i51 = length6 - c1009a.f14381b[i50];
                if (i51 < 0) {
                    throw V5.b.a();
                }
                iArr[i51] = ((iArr[i51] + 929) - iArr15[i49]) % 929;
            }
        }
        if (iArr.length < 4) {
            throw V5.e.a();
        }
        int i52 = iArr[0];
        if (i52 > iArr.length) {
            throw V5.e.a();
        }
        if (i52 == 0) {
            if (i19 >= iArr.length) {
                throw V5.e.a();
            }
            iArr[0] = iArr.length - i19;
        }
        String valueOf = String.valueOf(i9);
        char[] cArr = c.f14265a;
        StringBuilder sb = new StringBuilder(iArr.length << 1);
        Charset charset = StandardCharsets.ISO_8859_1;
        int i53 = iArr[1];
        C0982b c0982b = new C0982b();
        int i54 = i29;
        char c9 = 0;
        while (true) {
            int i55 = iArr[c9];
            if (i54 >= i55) {
                if (sb.length() == 0) {
                    throw V5.e.a();
                }
                i iVar = new i(null, sb.toString(), null, valueOf);
                iVar.f1559t = c0982b;
                return iVar;
            }
            if (i53 != 913) {
                switch (i53) {
                    case 900:
                        c9 = 0;
                        i10 = c.c(iArr, i54, sb);
                        break;
                    case 901:
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        int i56 = 928;
                        if (i53 != 901) {
                            if (i53 == 924) {
                                long j9 = 0;
                                int i57 = 0;
                                boolean z9 = false;
                                while (i54 < iArr[0] && !z9) {
                                    int i58 = i54 + 1;
                                    int i59 = iArr[i54];
                                    if (i59 < 900) {
                                        i57++;
                                        j9 = (j9 * 900) + i59;
                                    } else {
                                        if (i59 != 928) {
                                            switch (i59) {
                                                default:
                                                    switch (i59) {
                                                    }
                                                case 900:
                                                case 901:
                                                case 902:
                                                    z9 = true;
                                                    break;
                                            }
                                            if (i57 % 5 == 0 && i57 > 0) {
                                                for (int i60 = 0; i60 < 6; i60++) {
                                                    byteArrayOutputStream.write((byte) (j9 >> ((5 - i60) * 8)));
                                                }
                                                j9 = 0;
                                                i57 = 0;
                                            }
                                        }
                                        z9 = true;
                                        if (i57 % 5 == 0) {
                                        }
                                    }
                                    i54 = i58;
                                    if (i57 % 5 == 0) {
                                    }
                                }
                            }
                            c9 = 0;
                        } else {
                            int[] iArr16 = new int[6];
                            int i61 = iArr[i54];
                            int i62 = i54 + 1;
                            long j10 = 0;
                            boolean z10 = false;
                            int i63 = 0;
                            c9 = 0;
                            while (true) {
                                i11 = iArr[0];
                                if (i62 < i11 && !z10) {
                                    int i64 = i63 + 1;
                                    iArr16[i63] = i61;
                                    j10 = (j10 * 900) + i61;
                                    int i65 = i62 + 1;
                                    i61 = iArr[i62];
                                    if (i61 != i56) {
                                        switch (i61) {
                                            default:
                                                switch (i61) {
                                                    case 922:
                                                    case 923:
                                                    case 924:
                                                        break;
                                                    default:
                                                        if (i64 % 5 != 0 || i64 <= 0) {
                                                            i62 = i65;
                                                            i63 = i64;
                                                            i61 = i61;
                                                            i56 = 928;
                                                            break;
                                                        } else {
                                                            int i66 = 0;
                                                            while (i66 < 6) {
                                                                byteArrayOutputStream.write((byte) (j10 >> ((5 - i66) * 8)));
                                                                i66++;
                                                                i61 = i61;
                                                                i56 = 928;
                                                            }
                                                            i62 = i65;
                                                            j10 = 0;
                                                            i63 = 0;
                                                            break;
                                                        }
                                                }
                                            case 900:
                                            case 901:
                                            case 902:
                                                i63 = i64;
                                                i61 = i61;
                                                z10 = true;
                                                i56 = 928;
                                                break;
                                        }
                                    }
                                    i63 = i64;
                                    i61 = i61;
                                    z10 = true;
                                    i56 = 928;
                                }
                            }
                            if (i62 == i11 && i61 < 900) {
                                iArr16[i63] = i61;
                                i63++;
                            }
                            for (int i67 = 0; i67 < i63; i67++) {
                                byteArrayOutputStream.write((byte) iArr16[i67]);
                            }
                            i54 = i62;
                        }
                        sb.append(new String(byteArrayOutputStream.toByteArray(), charset));
                        i10 = i54;
                        break;
                    case 902:
                        i10 = c.b(iArr, i54, sb);
                        c9 = 0;
                        break;
                    default:
                        switch (i53) {
                            case 922:
                            case 923:
                                throw V5.e.a();
                            case 924:
                                break;
                            case 925:
                                i10 = i54 + 1;
                                c9 = 0;
                                break;
                            case 926:
                                i10 = i54 + 2;
                                c9 = 0;
                                break;
                            case 927:
                                i10 = i54 + 1;
                                int i68 = iArr[i54];
                                HashMap hashMap = Z5.c.f8181c;
                                if (i68 >= 0 && i68 < 900) {
                                    charset = Charset.forName(((Z5.c) Z5.c.f8181c.get(Integer.valueOf(i68))).name());
                                    i29 = 2;
                                    c9 = 0;
                                    break;
                                }
                                break;
                            case 928:
                                if (i54 + 2 > i55) {
                                    throw V5.e.a();
                                }
                                int i69 = i29;
                                int[] iArr17 = new int[i69];
                                int i70 = 0;
                                while (i70 < i69) {
                                    iArr17[i70] = iArr[i54];
                                    i70++;
                                    i54++;
                                }
                                boolean z11 = true;
                                Integer.parseInt(c.a(iArr17, i69));
                                i10 = c.c(iArr, i54, new StringBuilder());
                                int i71 = iArr[i10] == 923 ? i10 + 1 : i30;
                                while (i10 < iArr[0]) {
                                    int i72 = iArr[i10];
                                    if (i72 == 922) {
                                        boolean z12 = z11;
                                        i10 += z12 ? 1 : 0;
                                        c0982b.f14201a = z12;
                                    } else {
                                        if (i72 != 923) {
                                            throw V5.e.a();
                                        }
                                        switch (iArr[i10 + 1]) {
                                            case 0:
                                                i10 = c.c(iArr, i10 + 2, new StringBuilder());
                                                break;
                                            case 1:
                                                StringBuilder sb2 = new StringBuilder();
                                                i10 = c.b(iArr, i10 + 2, sb2);
                                                Integer.parseInt(sb2.toString());
                                                break;
                                            case 2:
                                                StringBuilder sb3 = new StringBuilder();
                                                i10 = c.b(iArr, i10 + 2, sb3);
                                                Long.parseLong(sb3.toString());
                                                break;
                                            case 3:
                                                i10 = c.c(iArr, i10 + 2, new StringBuilder());
                                                break;
                                            case 4:
                                                i10 = c.c(iArr, i10 + 2, new StringBuilder());
                                                break;
                                            case 5:
                                                StringBuilder sb4 = new StringBuilder();
                                                i10 = c.b(iArr, i10 + 2, sb4);
                                                Long.parseLong(sb4.toString());
                                                break;
                                            case 6:
                                                StringBuilder sb5 = new StringBuilder();
                                                i10 = c.b(iArr, i10 + 2, sb5);
                                                Integer.parseInt(sb5.toString());
                                                break;
                                            default:
                                                throw V5.e.a();
                                        }
                                    }
                                    z11 = true;
                                }
                                int i73 = i30;
                                if (i71 != i73) {
                                    int i74 = i10 - i71;
                                    if (c0982b.f14201a) {
                                        i74 += i73;
                                    }
                                    Arrays.copyOfRange(iArr, i71, i74 + i71);
                                }
                                i29 = 2;
                                c9 = 0;
                                break;
                            default:
                                i10 = c.c(iArr, i54 - 1, sb);
                                c9 = 0;
                                break;
                        }
                }
            } else {
                c9 = 0;
                i10 = i54 + 1;
                sb.append((char) iArr[i54]);
            }
            if (i10 >= iArr.length) {
                throw V5.e.a();
            }
            i54 = i10 + 1;
            i53 = iArr[i10];
            i30 = -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c A[EDGE_INSN: B:31:0x005c->B:32:0x005c BREAK  A[LOOP:2: B:19:0x0043->B:27:0x0043], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g0 c(Z5.b bVar, int i9, int i10, boolean z8, int i11, int i12, int i13, int i14) {
        int i15;
        g0 g0Var;
        int i16;
        g0 g0Var2;
        int i17 = i9;
        int i18 = z8 ? -1 : 1;
        boolean z9 = z8;
        int i19 = i11;
        int i20 = 0;
        loop0: while (true) {
            if (i20 >= 2) {
                break;
            }
            while (true) {
                if (!z9) {
                    if (i19 >= i10) {
                        break;
                    }
                    if (z9 != bVar.b(i19, i12)) {
                        break;
                    }
                } else {
                    if (i19 < i17) {
                        break;
                    }
                    if (z9 != bVar.b(i19, i12)) {
                        if (Math.abs(i11 - i19) > 2) {
                            i19 = i11;
                            break loop0;
                        }
                        i19 += i18;
                    }
                }
            }
            i18 = -i18;
            z9 = !z9;
            i20++;
        }
        int[] iArr = new int[8];
        int i21 = z8 ? 1 : -1;
        boolean z10 = z8;
        int i22 = 0;
        int i23 = i19;
        while (true) {
            if (z8) {
                if (i23 >= i10) {
                    break;
                }
                if (i22 < 8) {
                    break;
                }
                if (bVar.b(i23, i12) == z10) {
                    iArr[i22] = iArr[i22] + 1;
                    i23 += i21;
                } else {
                    i22++;
                    z10 = !z10;
                }
            } else {
                if (i23 < i17) {
                    break;
                }
                if (i22 < 8) {
                }
            }
        }
        if (i22 != 8) {
            if (z8) {
                i17 = i10;
            }
            if (i23 != i17 || i22 != 7) {
                iArr = null;
            }
        }
        if (iArr != null) {
            int K8 = E2.e.K(iArr);
            if (z8) {
                i15 = i19 + K8;
            } else {
                for (int i24 = 0; i24 < iArr.length / 2; i24++) {
                    int i25 = iArr[i24];
                    iArr[i24] = iArr[(iArr.length - 1) - i24];
                    iArr[(iArr.length - 1) - i24] = i25;
                }
                int i26 = i19;
                i19 -= K8;
                i15 = i26;
            }
            if (i13 - 2 <= K8 && K8 <= i14 + 2) {
                float[][] fArr = e.f14269a;
                float K9 = E2.e.K(iArr);
                int[] iArr2 = new int[8];
                int i27 = 0;
                int i28 = 0;
                for (int i29 = 0; i29 < 17; i29++) {
                    float f9 = ((i29 * K9) / 17.0f) + (K9 / 34.0f);
                    int i30 = iArr[i28] + i27;
                    if (i30 <= f9) {
                        i28++;
                        i27 = i30;
                    }
                    iArr2[i28] = iArr2[i28] + 1;
                }
                long j9 = 0;
                for (int i31 = 0; i31 < 8; i31++) {
                    for (int i32 = 0; i32 < iArr2[i31]; i32++) {
                        j9 = (j9 << 1) | (i31 % 2 == 0 ? 1 : 0);
                    }
                }
                int i33 = (int) j9;
                int[] iArr3 = AbstractC0981a.f14199b;
                int i34 = 262143;
                int binarySearch = Arrays.binarySearch(iArr3, i33 & 262143);
                int[] iArr4 = AbstractC0981a.f14200c;
                if ((binarySearch < 0 ? -1 : (iArr4[binarySearch] - 1) % 929) == -1) {
                    i33 = -1;
                }
                if (i33 == -1) {
                    int K10 = E2.e.K(iArr);
                    float[] fArr2 = new float[8];
                    if (K10 > 1) {
                        for (int i35 = 0; i35 < 8; i35++) {
                            fArr2[i35] = iArr[i35] / K10;
                        }
                    }
                    float f10 = Float.MAX_VALUE;
                    i33 = -1;
                    int i36 = 0;
                    while (true) {
                        float[][] fArr3 = e.f14269a;
                        if (i36 >= fArr3.length) {
                            break;
                        }
                        float[] fArr4 = fArr3[i36];
                        float f11 = 0.0f;
                        int i37 = i34;
                        for (int i38 = 0; i38 < 8; i38++) {
                            float f12 = fArr4[i38] - fArr2[i38];
                            f11 = (f12 * f12) + f11;
                            if (f11 >= f10) {
                                break;
                            }
                        }
                        if (f11 < f10) {
                            i33 = iArr3[i36];
                            f10 = f11;
                        }
                        i36++;
                        i34 = i37;
                    }
                }
                int binarySearch2 = Arrays.binarySearch(iArr3, i33 & i34);
                int i39 = binarySearch2 < 0 ? -1 : (iArr4[binarySearch2] - 1) % 929;
                if (i39 == -1) {
                    return null;
                }
                int[] iArr5 = new int[8];
                int i40 = 0;
                int i41 = 7;
                while (true) {
                    int i42 = i33 & 1;
                    if (i42 != i40) {
                        i41--;
                        if (i41 < 0) {
                            return new g0(i19, i15, ((((iArr5[0] - iArr5[2]) + iArr5[4]) - iArr5[6]) + 9) % 9, i39, 2);
                        }
                        g0 g0Var3 = g0Var;
                        i16 = i39;
                        g0Var2 = g0Var3;
                        i40 = i42;
                    } else {
                        g0 g0Var4 = g0Var;
                        i16 = i39;
                        g0Var2 = g0Var4;
                    }
                    iArr5[i41] = iArr5[i41] + 1;
                    i33 >>= 1;
                    int i43 = i16;
                    g0Var = g0Var2;
                    i39 = i43;
                }
            }
        }
        return null;
    }

    public static d d(Z5.b bVar, b bVar2, o oVar, boolean z8, int i9, int i10) {
        boolean z9 = z8;
        d dVar = new d(bVar2, z8);
        int i11 = 0;
        while (i11 < 2) {
            int i12 = i11 == 0 ? 1 : -1;
            int i13 = (int) oVar.f7104a;
            int i14 = (int) oVar.f7105b;
            while (i14 <= bVar2.f14264i && i14 >= bVar2.f14263h) {
                g0 c3 = c(bVar, 0, bVar.f8177a, z9, i13, i14, i9, i10);
                if (c3 != null) {
                    ((g0[]) dVar.f14179c)[dVar.n(i14)] = c3;
                    i13 = z8 ? c3.f4576b : c3.f4577c;
                }
                i14 += i12;
                z9 = z8;
            }
            i11++;
            z9 = z8;
        }
        return dVar;
    }
}
