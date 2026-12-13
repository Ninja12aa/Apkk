package h6;

import V5.l;
import V5.m;
import V5.n;
import V5.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import org.apache.tika.pipes.PipesConfigBase;

/* loaded from: classes.dex */
public abstract class k extends h {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f12384d = {1, 1, 1};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f12385e = {1, 1, 1, 1, 1};

    /* renamed from: f, reason: collision with root package name */
    public static final int[][] f12386f;

    /* renamed from: g, reason: collision with root package name */
    public static final int[][] f12387g;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f12388a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public final j f12389b = new j(0);

    /* renamed from: c, reason: collision with root package name */
    public final j f12390c = new j(1);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f12386f = iArr;
        int[][] iArr2 = new int[20][];
        f12387g = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i9 = 10; i9 < 20; i9++) {
            int[] iArr3 = f12386f[i9 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i10 = 0; i10 < iArr3.length; i10++) {
                iArr4[i10] = iArr3[(iArr3.length - i10) - 1];
            }
            f12387g[i9] = iArr4;
        }
    }

    public static boolean i(String str) {
        int length = str.length();
        if (length != 0) {
            int i9 = length - 1;
            int digit = Character.digit(str.charAt(i9), 10);
            CharSequence subSequence = str.subSequence(0, i9);
            int length2 = subSequence.length();
            int i10 = 0;
            for (int i11 = length2 - 1; i11 >= 0; i11 -= 2) {
                int charAt = subSequence.charAt(i11) - '0';
                if (charAt < 0 || charAt > 9) {
                    throw V5.e.a();
                }
                i10 += charAt;
            }
            int i12 = i10 * 3;
            for (int i13 = length2 - 2; i13 >= 0; i13 -= 2) {
                int charAt2 = subSequence.charAt(i13) - '0';
                if (charAt2 < 0 || charAt2 > 9) {
                    throw V5.e.a();
                }
                i12 += charAt2;
            }
            if ((1000 - i12) % 10 == digit) {
                return true;
            }
        }
        return false;
    }

    public static int j(Z5.a aVar, int[] iArr, int i9, int[][] iArr2) {
        h.f(i9, aVar, iArr);
        int length = iArr2.length;
        float f9 = 0.48f;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            float e9 = h.e(iArr, iArr2[i11], 0.7f);
            if (e9 < f9) {
                i10 = i11;
                f9 = e9;
            }
        }
        if (i10 >= 0) {
            return i10;
        }
        throw V5.i.f7080c;
    }

    public static int[] n(Z5.a aVar, int i9, boolean z8, int[] iArr, int[] iArr2) {
        int i10 = aVar.f8176b;
        int f9 = z8 ? aVar.f(i9) : aVar.e(i9);
        int length = iArr.length;
        boolean z9 = z8;
        int i11 = 0;
        int i12 = f9;
        while (f9 < i10) {
            if (aVar.d(f9) != z9) {
                iArr2[i11] = iArr2[i11] + 1;
            } else {
                if (i11 != length - 1) {
                    i11++;
                } else {
                    if (h.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i12, f9};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i13 = i11 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i13);
                    iArr2[i13] = 0;
                    iArr2[i11] = 0;
                    i11--;
                }
                iArr2[i11] = 1;
                z9 = !z9;
            }
            f9++;
        }
        throw V5.i.f7080c;
    }

    public static int[] o(Z5.a aVar) {
        int[] iArr = new int[3];
        int[] iArr2 = null;
        boolean z8 = false;
        int i9 = 0;
        while (!z8) {
            Arrays.fill(iArr, 0, 3, 0);
            iArr2 = n(aVar, i9, false, f12384d, iArr);
            int i10 = iArr2[0];
            int i11 = iArr2[1];
            int i12 = i10 - (i11 - i10);
            if (i12 >= 0) {
                z8 = aVar.h(i12, i10);
            }
            i9 = i11;
        }
        return iArr2;
    }

    @Override // h6.h
    public m c(int i9, Z5.a aVar, EnumMap enumMap) {
        return m(i9, aVar, o(aVar), enumMap);
    }

    public boolean h(String str) {
        return i(str);
    }

    public int[] k(Z5.a aVar, int i9) {
        return n(aVar, i9, false, f12384d, new int[3]);
    }

    public abstract int l(Z5.a aVar, int[] iArr, StringBuilder sb);

    public m m(int i9, Z5.a aVar, int[] iArr, EnumMap enumMap) {
        int i10;
        if (enumMap != null && enumMap.get(V5.c.f7065v) != null) {
            throw new ClassCastException();
        }
        StringBuilder sb = this.f12388a;
        sb.setLength(0);
        int[] k2 = k(aVar, l(aVar, iArr, sb));
        int i11 = k2[1];
        int i12 = (i11 - k2[0]) + i11;
        if (i12 >= aVar.f8176b || !aVar.h(i11, i12)) {
            throw V5.i.f7080c;
        }
        String sb2 = sb.toString();
        if (sb2.length() < 8) {
            throw V5.e.a();
        }
        if (!h(sb2)) {
            throw V5.b.a();
        }
        V5.a p9 = p();
        float f9 = i9;
        String str = null;
        m mVar = new m(sb2, null, new o[]{new o((iArr[1] + iArr[0]) / 2.0f, f9), new o((k2[1] + k2[0]) / 2.0f, f9)}, p9);
        try {
            m b9 = this.f12389b.b(i9, k2[1], aVar);
            mVar.b(n.f7099t, b9.f7088a);
            mVar.a(b9.f7092e);
            o[] oVarArr = b9.f7090c;
            o[] oVarArr2 = mVar.f7090c;
            if (oVarArr2 == null) {
                mVar.f7090c = oVarArr;
            } else if (oVarArr != null && oVarArr.length > 0) {
                o[] oVarArr3 = new o[oVarArr2.length + oVarArr.length];
                System.arraycopy(oVarArr2, 0, oVarArr3, 0, oVarArr2.length);
                System.arraycopy(oVarArr, 0, oVarArr3, oVarArr2.length, oVarArr.length);
                mVar.f7090c = oVarArr3;
            }
            i10 = b9.f7088a.length();
        } catch (l unused) {
            i10 = 0;
        }
        int[] iArr2 = enumMap == null ? null : (int[]) enumMap.get(V5.c.f7066w);
        if (iArr2 != null) {
            for (int i13 : iArr2) {
                if (i10 != i13) {
                }
            }
            throw V5.i.f7080c;
        }
        if (p9 == V5.a.f7050u || p9 == V5.a.f7039B) {
            j jVar = this.f12390c;
            synchronized (jVar) {
                if (((ArrayList) jVar.f12382a).isEmpty()) {
                    jVar.a("US/CA", new int[]{0, 19});
                    jVar.a("US", new int[]{30, 39});
                    jVar.a("US/CA", new int[]{60, 139});
                    jVar.a("FR", new int[]{300, 379});
                    jVar.a("BG", new int[]{380});
                    jVar.a("SI", new int[]{383});
                    jVar.a("HR", new int[]{385});
                    jVar.a("BA", new int[]{387});
                    jVar.a("DE", new int[]{400, 440});
                    jVar.a("JP", new int[]{450, 459});
                    jVar.a("RU", new int[]{460, 469});
                    jVar.a("TW", new int[]{471});
                    jVar.a("EE", new int[]{474});
                    jVar.a("LV", new int[]{475});
                    jVar.a("AZ", new int[]{476});
                    jVar.a("LT", new int[]{477});
                    jVar.a("UZ", new int[]{478});
                    jVar.a("LK", new int[]{479});
                    jVar.a("PH", new int[]{480});
                    jVar.a("BY", new int[]{481});
                    jVar.a("UA", new int[]{482});
                    jVar.a("MD", new int[]{484});
                    jVar.a("AM", new int[]{485});
                    jVar.a("GE", new int[]{486});
                    jVar.a("KZ", new int[]{487});
                    jVar.a("HK", new int[]{489});
                    jVar.a("JP", new int[]{490, 499});
                    jVar.a("GB", new int[]{500, 509});
                    jVar.a("GR", new int[]{520});
                    jVar.a("LB", new int[]{528});
                    jVar.a("CY", new int[]{529});
                    jVar.a("MK", new int[]{531});
                    jVar.a("MT", new int[]{535});
                    jVar.a("IE", new int[]{539});
                    jVar.a("BE/LU", new int[]{540, 549});
                    jVar.a("PT", new int[]{560});
                    jVar.a("IS", new int[]{569});
                    jVar.a("DK", new int[]{570, 579});
                    jVar.a("PL", new int[]{590});
                    jVar.a("RO", new int[]{594});
                    jVar.a("HU", new int[]{599});
                    jVar.a("ZA", new int[]{PipesConfigBase.DEFAULT_STALE_FETCHER_TIMEOUT_SECONDS, 601});
                    jVar.a("GH", new int[]{603});
                    jVar.a("BH", new int[]{608});
                    jVar.a("MU", new int[]{609});
                    jVar.a("MA", new int[]{611});
                    jVar.a("DZ", new int[]{613});
                    jVar.a("KE", new int[]{616});
                    jVar.a("CI", new int[]{618});
                    jVar.a("TN", new int[]{619});
                    jVar.a("SY", new int[]{621});
                    jVar.a("EG", new int[]{622});
                    jVar.a("LY", new int[]{624});
                    jVar.a("JO", new int[]{625});
                    jVar.a("IR", new int[]{626});
                    jVar.a("KW", new int[]{627});
                    jVar.a("SA", new int[]{628});
                    jVar.a("AE", new int[]{629});
                    jVar.a("FI", new int[]{640, 649});
                    jVar.a("CN", new int[]{690, 695});
                    jVar.a("NO", new int[]{700, 709});
                    jVar.a("IL", new int[]{729});
                    jVar.a("SE", new int[]{730, 739});
                    jVar.a("GT", new int[]{740});
                    jVar.a("SV", new int[]{741});
                    jVar.a("HN", new int[]{742});
                    jVar.a("NI", new int[]{743});
                    jVar.a("CR", new int[]{744});
                    jVar.a("PA", new int[]{745});
                    jVar.a("DO", new int[]{746});
                    jVar.a("MX", new int[]{750});
                    jVar.a("CA", new int[]{754, 755});
                    jVar.a("VE", new int[]{759});
                    jVar.a("CH", new int[]{760, 769});
                    jVar.a("CO", new int[]{770});
                    jVar.a("UY", new int[]{773});
                    jVar.a("PE", new int[]{775});
                    jVar.a("BO", new int[]{777});
                    jVar.a("AR", new int[]{779});
                    jVar.a("CL", new int[]{780});
                    jVar.a("PY", new int[]{784});
                    jVar.a("PE", new int[]{785});
                    jVar.a("EC", new int[]{786});
                    jVar.a("BR", new int[]{789, 790});
                    jVar.a("IT", new int[]{800, 839});
                    jVar.a("ES", new int[]{840, 849});
                    jVar.a("CU", new int[]{850});
                    jVar.a("SK", new int[]{858});
                    jVar.a("CZ", new int[]{859});
                    jVar.a("YU", new int[]{860});
                    jVar.a("MN", new int[]{865});
                    jVar.a("KP", new int[]{867});
                    jVar.a("TR", new int[]{868, 869});
                    jVar.a("NL", new int[]{870, 879});
                    jVar.a("KR", new int[]{880});
                    jVar.a("TH", new int[]{885});
                    jVar.a("SG", new int[]{888});
                    jVar.a("IN", new int[]{890});
                    jVar.a("VN", new int[]{893});
                    jVar.a("PK", new int[]{896});
                    jVar.a("ID", new int[]{899});
                    jVar.a("AT", new int[]{900, 919});
                    jVar.a("AU", new int[]{930, 939});
                    jVar.a("AZ", new int[]{940, 949});
                    jVar.a("MY", new int[]{955});
                    jVar.a("MO", new int[]{958});
                }
            }
            int parseInt = Integer.parseInt(sb2.substring(0, 3));
            int size = ((ArrayList) jVar.f12382a).size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    break;
                }
                int[] iArr3 = (int[]) ((ArrayList) jVar.f12382a).get(i14);
                int i15 = iArr3[0];
                if (parseInt < i15) {
                    break;
                }
                if (iArr3.length != 1) {
                    i15 = iArr3[1];
                }
                if (parseInt <= i15) {
                    str = (String) ((ArrayList) jVar.f12383b).get(i14);
                    break;
                }
                i14++;
            }
            if (str != null) {
                mVar.b(n.f7098f, str);
            }
        }
        return mVar;
    }

    public abstract V5.a p();
}
