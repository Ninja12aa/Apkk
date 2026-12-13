package f6;

import R2.C;
import V5.c;
import V5.e;
import V5.i;
import V5.k;
import V5.m;
import V5.n;
import V5.o;
import Y6.f;
import Z5.b;
import g6.AbstractC0772a;
import java.text.DecimalFormat;
import java.util.EnumMap;

/* renamed from: f6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0724a implements k {

    /* renamed from: b, reason: collision with root package name */
    public static final o[] f12006b = new o[0];

    /* renamed from: a, reason: collision with root package name */
    public final f f12007a = new f(13);

    @Override // V5.k
    public final m b(C c3, EnumMap enumMap) {
        byte[] bArr;
        byte[] bArr2;
        String valueOf;
        int i9;
        int i10 = 5;
        if (enumMap == null || !enumMap.containsKey(c.f7057a)) {
            throw i.f7080c;
        }
        b j9 = c3.j();
        int i11 = j9.f8177a;
        int i12 = j9.f8178b;
        int i13 = i12;
        int i14 = -1;
        int i15 = -1;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = 0;
            while (true) {
                int i18 = j9.f8179c;
                if (i17 < i18) {
                    int i19 = j9.f8180d[(i18 * i16) + i17];
                    if (i19 != 0) {
                        if (i16 < i13) {
                            i13 = i16;
                        }
                        if (i16 > i15) {
                            i15 = i16;
                        }
                        int i20 = i17 << 5;
                        if (i20 < i11) {
                            int i21 = 0;
                            while ((i19 << (31 - i21)) == 0) {
                                i21++;
                            }
                            i9 = i10;
                            int i22 = i20 + i21;
                            if (i22 < i11) {
                                i11 = i22;
                            }
                        } else {
                            i9 = i10;
                        }
                        if (i20 + 31 > i14) {
                            int i23 = 31;
                            while ((i19 >>> i23) == 0) {
                                i23--;
                            }
                            int i24 = i20 + i23;
                            if (i24 > i14) {
                                i14 = i24;
                            }
                        }
                    } else {
                        i9 = i10;
                    }
                    i17++;
                    i10 = i9;
                }
            }
        }
        int i25 = i10;
        int[] iArr = (i14 < i11 || i15 < i13) ? null : new int[]{i11, i13, (i14 - i11) + 1, (i15 - i13) + 1};
        if (iArr == null) {
            throw i.f7080c;
        }
        int i26 = iArr[0];
        int i27 = iArr[1];
        int i28 = iArr[2];
        int i29 = iArr[3];
        int[] iArr2 = new int[33];
        for (int i30 = 0; i30 < 33; i30++) {
            int i31 = (((i29 / 2) + (i30 * i29)) / 33) + i27;
            for (int i32 = 0; i32 < 30; i32++) {
                if (j9.b((((((i30 & 1) * i28) / 2) + ((i28 / 2) + (i32 * i28))) / 30) + i26, i31)) {
                    int i33 = (i32 / 32) + i30;
                    iArr2[i33] = iArr2[i33] | (1 << (i32 & 31));
                }
            }
        }
        f fVar = this.f12007a;
        fVar.getClass();
        byte[] bArr3 = new byte[144];
        for (int i34 = 0; i34 < 33; i34++) {
            int[] iArr3 = AbstractC0772a.f12286a[i34];
            for (int i35 = 0; i35 < 30; i35++) {
                int i36 = iArr3[i35];
                if (i36 >= 0 && ((iArr2[(i35 / 32) + i34] >>> (i35 & 31)) & 1) != 0) {
                    int i37 = i36 / 6;
                    bArr3[i37] = (byte) (((byte) (1 << (5 - (i36 % 6)))) | bArr3[i37]);
                }
            }
        }
        fVar.p(bArr3, 0, 10, 10, 0);
        int i38 = bArr3[0] & 15;
        if (i38 == 2 || i38 == 3 || i38 == 4) {
            fVar.p(bArr3, 20, 84, 40, 1);
            fVar.p(bArr3, 20, 84, 40, 2);
            bArr = bArr3;
            bArr2 = new byte[94];
        } else {
            if (i38 != i25) {
                throw e.a();
            }
            fVar.p(bArr3, 20, 68, 56, 1);
            fVar.p(bArr3, 20, 68, 56, 2);
            bArr2 = new byte[78];
            bArr = bArr3;
        }
        System.arraycopy(bArr, 0, bArr2, 0, 10);
        System.arraycopy(bArr, 20, bArr2, 10, bArr2.length - 10);
        StringBuilder sb = new StringBuilder(144);
        if (i38 == 2 || i38 == 3) {
            if (i38 == 2) {
                valueOf = new DecimalFormat("0000000000".substring(0, AbstractC0772a.a(bArr2, new byte[]{39, 40, 41, 42, 31, 32}))).format(AbstractC0772a.a(bArr2, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2}));
            } else {
                String[] strArr = AbstractC0772a.f12287b;
                valueOf = String.valueOf(new char[]{strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{39, 40, 41, 42, 31, 32})), strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{33, 34, 35, 36, 25, 26})), strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{27, 28, 29, 30, 19, 20})), strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{21, 22, 23, 24, 13, 14})), strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(AbstractC0772a.a(bArr2, new byte[]{9, 10, 11, 12, 1, 2}))});
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String format = decimalFormat.format(AbstractC0772a.a(bArr2, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38}));
            String format2 = decimalFormat.format(AbstractC0772a.a(bArr2, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52}));
            sb.append(AbstractC0772a.b(bArr2, 10, 84));
            if (sb.toString().startsWith("[)>\u001e01\u001d")) {
                sb.insert(9, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
            } else {
                sb.insert(0, valueOf + (char) 29 + format + (char) 29 + format2 + (char) 29);
            }
        } else if (i38 == 4) {
            sb.append(AbstractC0772a.b(bArr2, 1, 93));
        } else if (i38 == 5) {
            sb.append(AbstractC0772a.b(bArr2, 1, 77));
        }
        String sb2 = sb.toString();
        String valueOf2 = String.valueOf(i38);
        m mVar = new m(sb2, bArr2, f12006b, V5.a.f7052w);
        if (valueOf2 != null) {
            mVar.b(n.f7095c, valueOf2);
        }
        return mVar;
    }

    @Override // V5.k
    public final void a() {
    }
}
