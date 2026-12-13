package h6;

import R2.C;
import V5.m;
import java.util.EnumMap;

/* loaded from: classes.dex */
public final class e extends k {

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f12367j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f12368k = {1, 1, 1, 1, 1, 1};
    public static final int[][] l = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12369h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f12370i;

    public e(int i9) {
        this.f12369h = i9;
        switch (i9) {
            case 1:
                this.f12370i = new int[4];
                break;
            case 2:
                this.f12370i = new int[4];
                break;
            case 3:
                this.f12370i = new e(0);
                break;
            default:
                this.f12370i = new int[4];
                break;
        }
    }

    public static m q(m mVar) {
        String str = mVar.f7088a;
        if (str.charAt(0) != '0') {
            throw V5.e.a();
        }
        m mVar2 = new m(str.substring(1), null, mVar.f7090c, V5.a.f7039B);
        EnumMap enumMap = mVar.f7092e;
        if (enumMap != null) {
            mVar2.a(enumMap);
        }
        return mVar2;
    }

    @Override // h6.h, V5.k
    public m b(C c3, EnumMap enumMap) {
        switch (this.f12369h) {
            case 3:
                return q(((e) this.f12370i).b(c3, enumMap));
            default:
                return super.b(c3, enumMap);
        }
    }

    @Override // h6.k, h6.h
    public m c(int i9, Z5.a aVar, EnumMap enumMap) {
        switch (this.f12369h) {
            case 3:
                return q(((e) this.f12370i).c(i9, aVar, enumMap));
            default:
                return super.c(i9, aVar, enumMap);
        }
    }

    @Override // h6.k
    public boolean h(String str) {
        switch (this.f12369h) {
            case 1:
                char[] cArr = new char[6];
                str.getChars(1, 7, cArr, 0);
                StringBuilder sb = new StringBuilder(12);
                sb.append(str.charAt(0));
                char c3 = cArr[5];
                switch (c3) {
                    case '0':
                    case '1':
                    case '2':
                        sb.append(cArr, 0, 2);
                        sb.append(c3);
                        sb.append("0000");
                        sb.append(cArr, 2, 3);
                        break;
                    case '3':
                        sb.append(cArr, 0, 3);
                        sb.append("00000");
                        sb.append(cArr, 3, 2);
                        break;
                    case '4':
                        sb.append(cArr, 0, 4);
                        sb.append("00000");
                        sb.append(cArr[4]);
                        break;
                    default:
                        sb.append(cArr, 0, 5);
                        sb.append("0000");
                        sb.append(c3);
                        break;
                }
                if (str.length() >= 8) {
                    sb.append(str.charAt(7));
                }
                return k.i(sb.toString());
            default:
                return super.h(str);
        }
    }

    @Override // h6.k
    public int[] k(Z5.a aVar, int i9) {
        switch (this.f12369h) {
            case 1:
                return k.n(aVar, i9, true, f12368k, new int[6]);
            default:
                return super.k(aVar, i9);
        }
    }

    @Override // h6.k
    public final int l(Z5.a aVar, int[] iArr, StringBuilder sb) {
        int[][] iArr2;
        switch (this.f12369h) {
            case 0:
                int[] iArr3 = (int[]) this.f12370i;
                iArr3[0] = 0;
                iArr3[1] = 0;
                iArr3[2] = 0;
                iArr3[3] = 0;
                int i9 = aVar.f8176b;
                int i10 = iArr[1];
                int i11 = 0;
                for (int i12 = 0; i12 < 6 && i10 < i9; i12++) {
                    int j9 = k.j(aVar, iArr3, i10, k.f12387g);
                    sb.append((char) ((j9 % 10) + 48));
                    for (int i13 : iArr3) {
                        i10 += i13;
                    }
                    if (j9 >= 10) {
                        i11 |= 1 << (5 - i12);
                    }
                }
                for (int i14 = 0; i14 < 10; i14++) {
                    if (i11 == f12367j[i14]) {
                        sb.insert(0, (char) (i14 + 48));
                        int i15 = k.n(aVar, i10, true, k.f12385e, new int[5])[1];
                        for (int i16 = 0; i16 < 6 && i15 < i9; i16++) {
                            sb.append((char) (k.j(aVar, iArr3, i15, k.f12386f) + 48));
                            for (int i17 : iArr3) {
                                i15 += i17;
                            }
                        }
                        return i15;
                    }
                }
                throw V5.i.f7080c;
            case 1:
                int[] iArr4 = (int[]) this.f12370i;
                iArr4[0] = 0;
                iArr4[1] = 0;
                iArr4[2] = 0;
                iArr4[3] = 0;
                int i18 = aVar.f8176b;
                int i19 = iArr[1];
                int i20 = 0;
                for (int i21 = 0; i21 < 6 && i19 < i18; i21++) {
                    int j10 = k.j(aVar, iArr4, i19, k.f12387g);
                    sb.append((char) ((j10 % 10) + 48));
                    for (int i22 : iArr4) {
                        i19 += i22;
                    }
                    if (j10 >= 10) {
                        i20 |= 1 << (5 - i21);
                    }
                }
                for (int i23 = 0; i23 <= 1; i23++) {
                    for (int i24 = 0; i24 < 10; i24++) {
                        if (i20 == l[i23][i24]) {
                            sb.insert(0, (char) (i23 + 48));
                            sb.append((char) (i24 + 48));
                            return i19;
                        }
                    }
                }
                throw V5.i.f7080c;
            case 2:
                int[] iArr5 = (int[]) this.f12370i;
                iArr5[0] = 0;
                iArr5[1] = 0;
                iArr5[2] = 0;
                iArr5[3] = 0;
                int i25 = aVar.f8176b;
                int i26 = iArr[1];
                int i27 = 0;
                while (true) {
                    iArr2 = k.f12386f;
                    if (i27 < 4 && i26 < i25) {
                        sb.append((char) (k.j(aVar, iArr5, i26, iArr2) + 48));
                        for (int i28 : iArr5) {
                            i26 += i28;
                        }
                        i27++;
                    }
                }
                int i29 = k.n(aVar, i26, true, k.f12385e, new int[5])[1];
                for (int i30 = 0; i30 < 4 && i29 < i25; i30++) {
                    sb.append((char) (k.j(aVar, iArr5, i29, iArr2) + 48));
                    for (int i31 : iArr5) {
                        i29 += i31;
                    }
                }
                return i29;
            default:
                return ((e) this.f12370i).l(aVar, iArr, sb);
        }
    }

    @Override // h6.k
    public m m(int i9, Z5.a aVar, int[] iArr, EnumMap enumMap) {
        switch (this.f12369h) {
            case 3:
                return q(((e) this.f12370i).m(i9, aVar, iArr, enumMap));
            default:
                return super.m(i9, aVar, iArr, enumMap);
        }
    }

    @Override // h6.k
    public final V5.a p() {
        switch (this.f12369h) {
            case 0:
                return V5.a.f7050u;
            case 1:
                return V5.a.f7040C;
            case 2:
                return V5.a.f7049t;
            default:
                return V5.a.f7039B;
        }
    }
}
