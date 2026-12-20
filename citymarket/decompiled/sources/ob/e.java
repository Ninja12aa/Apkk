package ob;

import hc.s;
import hc.u;
import hc.x;
import ob.l;
import org.apache.commons.lang.CharUtils;

/* loaded from: classes3.dex */
public class e extends m {
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        if (r6 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bd, code lost:
    
        if (r0 == false) goto L48;
     */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean B() {
        boolean z10;
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char c10 = jVar2.f32315m[jVar2.f32316n];
        if (jVar2.b()) {
            if (s.i(c10)) {
                do {
                    if (c10 == '\n' || c10 == '\r' || c10 == 133 || c10 == 8232) {
                        l.j jVar3 = this.f32326b;
                        jVar3.f32308f++;
                        jVar3.f32309g = 1;
                        if (jVar3.f32316n == jVar3.f32319q - 1) {
                            jVar3.f32315m[0] = c10;
                            z10 = j(1, true);
                            if (!z10) {
                                l.j jVar4 = this.f32326b;
                                jVar4.f32318p = 0;
                                jVar4.f32316n = 0;
                            }
                        } else {
                            z10 = false;
                        }
                        if (c10 == '\r') {
                            l.j jVar5 = this.f32326b;
                            char[] cArr = jVar5.f32315m;
                            int i10 = jVar5.f32316n;
                            int i11 = i10 + 1;
                            jVar5.f32316n = i11;
                            char c11 = cArr[i11];
                            if (c11 != '\n' && c11 != 133) {
                                jVar5.f32316n = i10;
                            }
                        }
                    } else {
                        this.f32326b.f32309g++;
                    }
                    this.f32326b.f32316n++;
                    l.j jVar6 = this.f32326b;
                    if (jVar6.f32316n == jVar6.f32319q) {
                        j(0, true);
                    }
                    l.j jVar7 = this.f32326b;
                    c10 = jVar7.f32315m[jVar7.f32316n];
                } while (s.i(c10));
                return true;
            }
        } else if (u.l(c10)) {
            do {
                l.j jVar8 = this.f32326b;
                if (c10 == '\n') {
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (jVar8.f32316n == jVar8.f32319q - 1) {
                        jVar8.f32315m[0] = c10;
                        boolean j10 = j(1, true);
                        if (!j10) {
                            l.j jVar9 = this.f32326b;
                            jVar9.f32318p = 0;
                            jVar9.f32316n = 0;
                        }
                    }
                } else {
                    jVar8.f32309g++;
                }
                this.f32326b.f32316n++;
                l.j jVar10 = this.f32326b;
                if (jVar10.f32316n == jVar10.f32319q) {
                    j(0, true);
                }
                l.j jVar11 = this.f32326b;
                c10 = jVar11.f32315m[jVar11.f32316n];
            } while (u.l(c10));
            return true;
        }
        return false;
    }

    @Override // ob.m
    public boolean C(String str) {
        l.j jVar;
        int i10;
        l.j jVar2 = this.f32326b;
        if (jVar2.f32316n == jVar2.f32319q) {
            j(0, true);
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            l.j jVar3 = this.f32326b;
            char[] cArr = jVar3.f32315m;
            int i12 = jVar3.f32316n;
            jVar3.f32316n = i12 + 1;
            if (cArr[i12] != str.charAt(i11)) {
                jVar = this.f32326b;
                i10 = jVar.f32316n - (i11 + 1);
            } else {
                if (i11 < length - 1) {
                    l.j jVar4 = this.f32326b;
                    int i13 = jVar4.f32316n;
                    int i14 = jVar4.f32319q;
                    if (i13 == i14) {
                        char[] cArr2 = jVar4.f32315m;
                        int i15 = i11 + 1;
                        System.arraycopy(cArr2, (i14 - i11) - 1, cArr2, 0, i15);
                        if (j(i15, false)) {
                            jVar = this.f32326b;
                            jVar.f32318p -= i15;
                            i10 = jVar.f32316n - i15;
                        }
                    } else {
                        continue;
                    }
                }
            }
            jVar.f32316n = i10;
            return false;
        }
        this.f32326b.f32309g += length;
        return true;
    }

    @Override // ob.m
    public int k() {
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char c10 = jVar2.f32315m[jVar2.f32316n];
        if (!jVar2.b()) {
            return c10;
        }
        if (c10 == '\r' || c10 == 133 || c10 == 8232) {
            return 10;
        }
        return c10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
    
        if (r0 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        if (r1 != 8232) goto L27;
     */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int n() {
        boolean z10;
        l.j jVar;
        int i10;
        l.j jVar2 = this.f32326b;
        if (jVar2.f32316n == jVar2.f32319q) {
            j(0, true);
        }
        l.j jVar3 = this.f32326b;
        char[] cArr = jVar3.f32315m;
        int i11 = jVar3.f32316n;
        jVar3.f32316n = i11 + 1;
        char c10 = cArr[i11];
        if (c10 != '\n') {
            if (c10 != '\r') {
                if (c10 != 133) {
                }
            }
            z10 = jVar3.b();
        } else {
            z10 = false;
        }
        l.j jVar4 = this.f32326b;
        jVar4.f32308f++;
        jVar4.f32309g = 1;
        if (jVar4.f32316n == jVar4.f32319q) {
            jVar4.f32315m[0] = c10;
            j(1, false);
        }
        if (c10 == '\r' && z10 && (i10 = (jVar = this.f32326b).f32316n) < jVar.f32319q) {
            char[] cArr2 = jVar.f32315m;
            jVar.f32316n = i10 + 1;
            char c11 = cArr2[i10];
            if (c11 != '\n' && c11 != 133) {
                jVar.f32316n = i10;
            }
        }
        c10 = '\n';
        this.f32326b.f32309g++;
        return c10;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int o(ic.j jVar) {
        l.j jVar2;
        l.j jVar3;
        int i10;
        int i11;
        char[] cArr;
        l.j jVar4;
        int i12;
        char c10;
        l.j jVar5 = this.f32326b;
        int i13 = jVar5.f32316n;
        int i14 = jVar5.f32319q;
        int i15 = 0;
        if (i13 == i14) {
            j(0, true);
        } else if (i13 == i14 - 1) {
            char[] cArr2 = jVar5.f32315m;
            cArr2[0] = cArr2[i14 - 1];
            j(1, false);
            l.j jVar6 = this.f32326b;
            jVar6.f32316n = 0;
            jVar6.f32318p = 0;
        }
        l.j jVar7 = this.f32326b;
        int i16 = jVar7.f32316n;
        char c11 = jVar7.f32315m[i16];
        boolean b10 = jVar7.b();
        if (c11 == '\n' || ((c11 == '\r' || c11 == 133 || c11 == 8232) && b10)) {
            int i17 = 0;
            do {
                l.j jVar8 = this.f32326b;
                char[] cArr3 = jVar8.f32315m;
                int i18 = jVar8.f32316n;
                int i19 = i18 + 1;
                jVar8.f32316n = i19;
                char c12 = cArr3[i18];
                if (c12 != '\r' || !b10) {
                    if (c12 != '\n' && ((c12 != 133 && c12 != 8232) || !b10)) {
                        jVar8.f32316n = i18;
                        break;
                    }
                    i17++;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i19 == jVar8.f32319q) {
                        jVar8.f32317o += i19 - jVar8.f32318p;
                        jVar8.f32316n = i17;
                        jVar8.f32318p = i17;
                        if (j(i17, false)) {
                            break;
                        }
                        i16 = 0;
                    }
                    jVar2 = this.f32326b;
                } else {
                    int i20 = i17 + 1;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i19 == jVar8.f32319q) {
                        jVar8.f32317o += i19 - jVar8.f32318p;
                        jVar8.f32316n = i20;
                        jVar8.f32318p = i20;
                        if (j(i20, false)) {
                            i17 = i20;
                            break;
                        }
                        i16 = 0;
                    }
                    l.j jVar9 = this.f32326b;
                    char[] cArr4 = jVar9.f32315m;
                    int i21 = jVar9.f32316n;
                    char c13 = cArr4[i21];
                    if (c13 == '\n' || c13 == 133) {
                        jVar9.f32316n = i21 + 1;
                        i16++;
                    } else {
                        i20 = i17 + 2;
                    }
                    i17 = i20;
                    jVar2 = this.f32326b;
                }
            } while (jVar2.f32316n < jVar2.f32319q - 1);
            i15 = i16;
            int i22 = i15;
            while (true) {
                jVar3 = this.f32326b;
                i10 = jVar3.f32316n;
                if (i22 >= i10) {
                    break;
                }
                jVar3.f32315m[i22] = '\n';
                i22++;
            }
            int i23 = i10 - i15;
            if (i10 == jVar3.f32319q - 1) {
                jVar.e(jVar3.f32315m, i15, i23);
                return -1;
            }
            i16 = i15;
            i15 = i17;
        }
        if (b10) {
            do {
                l.j jVar10 = this.f32326b;
                int i24 = jVar10.f32316n;
                if (i24 >= jVar10.f32319q) {
                    break;
                }
                char[] cArr5 = jVar10.f32315m;
                jVar10.f32316n = i24 + 1;
                c10 = cArr5[i24];
                if (!s.a(c10) || c10 == 133) {
                    break;
                }
            } while (c10 != 8232);
            this.f32326b.f32316n--;
            l.j jVar11 = this.f32326b;
            int i25 = jVar11.f32316n - i16;
            jVar11.f32309g += i25 - i15;
            jVar.e(jVar11.f32315m, i16, i25);
            jVar4 = this.f32326b;
            i12 = jVar4.f32316n;
            if (i12 != jVar4.f32319q) {
                return -1;
            }
            char c14 = jVar4.f32315m[i12];
            if ((c14 == '\r' || c14 == 133 || c14 == 8232) && b10) {
                return 10;
            }
            return c14;
        }
        do {
            l.j jVar12 = this.f32326b;
            i11 = jVar12.f32316n;
            if (i11 >= jVar12.f32319q) {
                break;
            }
            cArr = jVar12.f32315m;
            jVar12.f32316n = i11 + 1;
        } while (s.b(cArr[i11]));
        this.f32326b.f32316n--;
        l.j jVar112 = this.f32326b;
        int i252 = jVar112.f32316n - i16;
        jVar112.f32309g += i252 - i15;
        jVar.e(jVar112.f32315m, i16, i252);
        jVar4 = this.f32326b;
        i12 = jVar4.f32316n;
        if (i12 != jVar4.f32319q) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x00e5, code lost:
    
        r15.f32316n = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0174, code lost:
    
        if (r16.f32326b.f32316n != (r12 + r3)) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0176, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022a A[LOOP:6: B:108:0x0087->B:136:0x022a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0114 A[EDGE_INSN: B:137:0x0114->B:118:0x0114 BREAK  A[LOOP:6: B:108:0x0087->B:136:0x022a], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean p(String str, x xVar) {
        l.j jVar;
        int i10;
        int i11;
        int i12;
        l.j jVar2;
        l.j jVar3;
        int i13;
        l.j jVar4;
        int i14;
        int length = str.length();
        ?? r42 = 0;
        char charAt = str.charAt(0);
        boolean b10 = this.f32326b.b();
        boolean z10 = false;
        while (true) {
            l.j jVar5 = this.f32326b;
            if (jVar5.f32316n == jVar5.f32319q) {
                j(r42, true);
            }
            boolean z11 = false;
            while (true) {
                jVar = this.f32326b;
                i10 = jVar.f32316n;
                i11 = jVar.f32319q;
                if (i10 < i11 - length || z11) {
                    break;
                }
                char[] cArr = jVar.f32315m;
                System.arraycopy(cArr, i10, cArr, r42, i11 - i10);
                l.j jVar6 = this.f32326b;
                z11 = j(jVar6.f32319q - jVar6.f32316n, r42);
                l.j jVar7 = this.f32326b;
                jVar7.f32316n = r42;
                jVar7.f32318p = r42;
            }
            if (i10 < i11 - length) {
                char c10 = jVar.f32315m[i10];
                char c11 = CharUtils.CR;
                if (c10 == '\n' || ((c10 == '\r' || c10 == 133 || c10 == 8232) && b10)) {
                    i12 = 0;
                    while (true) {
                        l.j jVar8 = this.f32326b;
                        char[] cArr2 = jVar8.f32315m;
                        int i15 = jVar8.f32316n;
                        int i16 = i15 + 1;
                        jVar8.f32316n = i16;
                        char c12 = cArr2[i15];
                        if (c12 == c11 && b10) {
                            int i17 = i12 + 1;
                            jVar8.f32308f++;
                            jVar8.f32309g = 1;
                            if (i16 == jVar8.f32319q) {
                                jVar8.f32317o += i16 - jVar8.f32318p;
                                jVar8.f32316n = i17;
                                jVar8.f32318p = i17;
                                if (j(i17, r42)) {
                                    i12 = i17;
                                    i10 = 0;
                                    break;
                                }
                                i10 = 0;
                            }
                            l.j jVar9 = this.f32326b;
                            char[] cArr3 = jVar9.f32315m;
                            int i18 = jVar9.f32316n;
                            char c13 = cArr3[i18];
                            if (c13 == '\n' || c13 == 133) {
                                jVar9.f32316n = i18 + 1;
                                i10++;
                            } else {
                                i17 = i12 + 2;
                            }
                            i12 = i17;
                            jVar2 = this.f32326b;
                            if (jVar2.f32316n < jVar2.f32319q - 1) {
                            }
                        } else if (c12 == '\n' || ((c12 == 133 || c12 == 8232) && b10)) {
                            i12++;
                            jVar8.f32308f++;
                            jVar8.f32309g = 1;
                            if (i16 == jVar8.f32319q) {
                                jVar8.f32317o += i16 - jVar8.f32318p;
                                jVar8.f32316n = i12;
                                jVar8.f32318p = i12;
                                jVar8.f32319q = i12;
                                i10 = 0;
                                if (j(i12, r42)) {
                                    break;
                                }
                            }
                            jVar2 = this.f32326b;
                            if (jVar2.f32316n < jVar2.f32319q - 1) {
                                break;
                            }
                            c11 = CharUtils.CR;
                        }
                    }
                    int i19 = i10;
                    while (true) {
                        jVar3 = this.f32326b;
                        i13 = jVar3.f32316n;
                        if (i19 >= i13) {
                            break;
                        }
                        jVar3.f32315m[i19] = '\n';
                        i19++;
                    }
                    int i20 = i13 - i10;
                    if (i13 == jVar3.f32319q - 1) {
                        xVar.i(jVar3.f32315m, i10, i20);
                        return true;
                    }
                } else {
                    i12 = 0;
                }
                if (!b10) {
                    while (true) {
                        l.j jVar10 = this.f32326b;
                        int i21 = jVar10.f32316n;
                        if (i21 >= jVar10.f32319q) {
                            break;
                        }
                        char[] cArr4 = jVar10.f32315m;
                        jVar10.f32316n = i21 + 1;
                        char c14 = cArr4[i21];
                        if (c14 == charAt) {
                            int i22 = 1;
                            while (true) {
                                if (i22 >= length) {
                                    break;
                                }
                                l.j jVar11 = this.f32326b;
                                int i23 = jVar11.f32316n;
                                if (i23 == jVar11.f32319q) {
                                    jVar11.f32316n = i23 - i22;
                                    break;
                                }
                                char[] cArr5 = jVar11.f32315m;
                                jVar11.f32316n = i23 + 1;
                                if (str.charAt(i22) != cArr5[i23]) {
                                    this.f32326b.f32316n--;
                                    break;
                                }
                                i22++;
                            }
                            if (this.f32326b.f32316n == i21 + length) {
                                break;
                            }
                        } else {
                            if (c14 == '\n') {
                                jVar10.f32316n = i21;
                                break;
                            }
                            if (!s.j(c14)) {
                                l.j jVar12 = this.f32326b;
                                int i24 = jVar12.f32316n - 1;
                                jVar12.f32316n = i24;
                                int i25 = i24 - i10;
                                jVar12.f32309g += i25 - i12;
                                xVar.i(jVar12.f32315m, i10, i25);
                                return true;
                            }
                        }
                    }
                } else {
                    while (true) {
                        jVar4 = this.f32326b;
                        i14 = jVar4.f32316n;
                        if (i14 >= jVar4.f32319q) {
                            break;
                        }
                        char[] cArr6 = jVar4.f32315m;
                        jVar4.f32316n = i14 + 1;
                        char c15 = cArr6[i14];
                        if (c15 == charAt) {
                            int i26 = 1;
                            while (true) {
                                if (i26 >= length) {
                                    break;
                                }
                                l.j jVar13 = this.f32326b;
                                int i27 = jVar13.f32316n;
                                if (i27 == jVar13.f32319q) {
                                    jVar13.f32316n = i27 - i26;
                                    break;
                                }
                                char[] cArr7 = jVar13.f32315m;
                                jVar13.f32316n = i27 + 1;
                                if (str.charAt(i26) != cArr7[i27]) {
                                    this.f32326b.f32316n--;
                                    break;
                                }
                                i26++;
                            }
                        } else {
                            if (c15 == '\n' || c15 == '\r' || c15 == 133 || c15 == 8232) {
                                break;
                            }
                            if (!s.k(c15)) {
                                l.j jVar14 = this.f32326b;
                                int i28 = jVar14.f32316n - 1;
                                jVar14.f32316n = i28;
                                int i29 = i28 - i10;
                                jVar14.f32309g += i29 - i12;
                                xVar.i(jVar14.f32315m, i10, i29);
                                return true;
                            }
                        }
                    }
                    jVar4.f32316n = i14;
                    l.j jVar15 = this.f32326b;
                    int i30 = jVar15.f32316n - i10;
                    jVar15.f32309g += i30 - i12;
                    if (z10) {
                        i30 -= length;
                    }
                    xVar.i(jVar15.f32315m, i10, i30);
                    if (z10) {
                        return !z10;
                    }
                    r42 = 0;
                }
            } else {
                xVar.i(jVar.f32315m, i10, i11 - i10);
                l.j jVar16 = this.f32326b;
                int i31 = jVar16.f32309g;
                int i32 = jVar16.f32319q;
                jVar16.f32309g = i31 + i32;
                jVar16.f32317o += jVar16.f32316n - jVar16.f32318p;
                jVar16.f32316n = i32;
                jVar16.f32318p = i32;
                j(r42, true);
                return r42;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int q(int i10, ic.j jVar) {
        l.j jVar2;
        l.j jVar3;
        int i11;
        int i12;
        l.j jVar4;
        int i13;
        char c10;
        l.j jVar5 = this.f32326b;
        int i14 = jVar5.f32316n;
        int i15 = jVar5.f32319q;
        int i16 = 0;
        if (i14 == i15) {
            j(0, true);
        } else if (i14 == i15 - 1) {
            char[] cArr = jVar5.f32315m;
            cArr[0] = cArr[i15 - 1];
            j(1, false);
            l.j jVar6 = this.f32326b;
            jVar6.f32318p = 0;
            jVar6.f32316n = 0;
        }
        l.j jVar7 = this.f32326b;
        int i17 = jVar7.f32316n;
        char c11 = jVar7.f32315m[i17];
        boolean b10 = jVar7.b();
        if (c11 == '\n' || ((c11 == '\r' || c11 == 133 || c11 == 8232) && b10)) {
            int i18 = 0;
            do {
                l.j jVar8 = this.f32326b;
                char[] cArr2 = jVar8.f32315m;
                int i19 = jVar8.f32316n;
                int i20 = i19 + 1;
                jVar8.f32316n = i20;
                char c12 = cArr2[i19];
                if (c12 != '\r' || !b10) {
                    if (c12 != '\n' && ((c12 != 133 && c12 != 8232) || !b10)) {
                        jVar8.f32316n = i19;
                        break;
                    }
                    i18++;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i20 == jVar8.f32319q) {
                        jVar8.f32317o += i20 - jVar8.f32318p;
                        jVar8.f32316n = i18;
                        jVar8.f32318p = i18;
                        if (j(i18, false)) {
                            break;
                        }
                        i17 = 0;
                    }
                    jVar2 = this.f32326b;
                } else {
                    int i21 = i18 + 1;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i20 == jVar8.f32319q) {
                        jVar8.f32317o += i20 - jVar8.f32318p;
                        jVar8.f32316n = i21;
                        jVar8.f32318p = i21;
                        if (j(i21, false)) {
                            i18 = i21;
                            break;
                        }
                        i17 = 0;
                    }
                    l.j jVar9 = this.f32326b;
                    char[] cArr3 = jVar9.f32315m;
                    int i22 = jVar9.f32316n;
                    char c13 = cArr3[i22];
                    if (c13 == '\n' || c13 == 133) {
                        jVar9.f32316n = i22 + 1;
                        i17++;
                    } else {
                        i21 = i18 + 2;
                    }
                    i18 = i21;
                    jVar2 = this.f32326b;
                }
            } while (jVar2.f32316n < jVar2.f32319q - 1);
            i16 = i17;
            int i23 = i16;
            while (true) {
                jVar3 = this.f32326b;
                i11 = jVar3.f32316n;
                if (i23 >= i11) {
                    break;
                }
                jVar3.f32315m[i23] = '\n';
                i23++;
            }
            int i24 = i11 - i16;
            if (i11 == jVar3.f32319q - 1) {
                jVar.e(jVar3.f32315m, i16, i24);
                return -1;
            }
            i12 = -1;
            i17 = i16;
            i16 = i18;
        } else {
            i12 = -1;
        }
        if (b10) {
            do {
                l.j jVar10 = this.f32326b;
                int i25 = jVar10.f32316n;
                if (i25 >= jVar10.f32319q) {
                    break;
                }
                char[] cArr4 = jVar10.f32315m;
                jVar10.f32316n = i25 + 1;
                c10 = cArr4[i25];
                if (c10 == i10 || c10 == '%' || !s.a(c10) || c10 == 133) {
                    break;
                }
            } while (c10 != 8232);
            this.f32326b.f32316n--;
            l.j jVar11 = this.f32326b;
            int i26 = jVar11.f32316n - i17;
            jVar11.f32309g += i26 - i16;
            jVar.e(jVar11.f32315m, i17, i26);
            jVar4 = this.f32326b;
            i13 = jVar4.f32316n;
            if (i13 != jVar4.f32319q) {
                return i12;
            }
            char c14 = jVar4.f32315m[i13];
            return (c14 == i10 && jVar4.f32313k) ? i12 : c14;
        }
        while (true) {
            l.j jVar12 = this.f32326b;
            int i27 = jVar12.f32316n;
            if (i27 >= jVar12.f32319q) {
                break;
            }
            char[] cArr5 = jVar12.f32315m;
            jVar12.f32316n = i27 + 1;
            char c15 = cArr5[i27];
            if ((c15 == i10 && !jVar12.f32313k) || c15 == '%' || (!s.b(c15) && c15 != '\r')) {
                break;
            }
        }
        l.j jVar112 = this.f32326b;
        int i262 = jVar112.f32316n - i17;
        jVar112.f32309g += i262 - i16;
        jVar.e(jVar112.f32315m, i17, i262);
        jVar4 = this.f32326b;
        i13 = jVar4.f32316n;
        if (i13 != jVar4.f32319q) {
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d8 -> B:13:0x0041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0143 -> B:13:0x0041). Please report as a decompilation issue!!! */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String r() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.e.r():java.lang.String");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d8 -> B:13:0x0041). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0143 -> B:13:0x0041). Please report as a decompilation issue!!! */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String s() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ob.e.s():java.lang.String");
    }

    @Override // ob.m
    public String t() {
        l.j jVar = this.f32326b;
        int i10 = 0;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        int i11 = this.f32326b.f32316n;
        while (true) {
            l.j jVar2 = this.f32326b;
            char c10 = jVar2.f32315m[jVar2.f32316n];
            if (!s.f(c10)) {
                if (!s.g(c10)) {
                    break;
                }
                l.j jVar3 = this.f32326b;
                int i12 = jVar3.f32316n + 1;
                jVar3.f32316n = i12;
                if (i12 == jVar3.f32319q) {
                    int i13 = i12 - i11;
                    char[] cArr = jVar3.f32315m;
                    if (i13 == cArr.length) {
                        m(i11, i13);
                    } else {
                        System.arraycopy(cArr, i11, cArr, 0, i13);
                    }
                    if (j(i13, false)) {
                        l.j jVar4 = this.f32326b;
                        jVar4.f32318p--;
                        jVar4.f32316n--;
                        break;
                    }
                    i11 = 0;
                }
                l.j jVar5 = this.f32326b;
                char c11 = jVar5.f32315m[jVar5.f32316n];
                if (!u.e(c11) || !s.f(u.u(c10, c11))) {
                    break;
                }
                l.j jVar6 = this.f32326b;
                int i14 = jVar6.f32316n + 1;
                jVar6.f32316n = i14;
                if (i14 == jVar6.f32319q) {
                    int i15 = i14 - i11;
                    char[] cArr2 = jVar6.f32315m;
                    if (i15 == cArr2.length) {
                        m(i11, i15);
                    } else {
                        System.arraycopy(cArr2, i11, cArr2, 0, i15);
                    }
                    if (j(i15, false)) {
                        break;
                    }
                    i11 = 0;
                } else {
                    continue;
                }
            } else {
                l.j jVar7 = this.f32326b;
                int i16 = jVar7.f32316n + 1;
                jVar7.f32316n = i16;
                if (i16 == jVar7.f32319q) {
                    int i17 = i16 - i11;
                    char[] cArr3 = jVar7.f32315m;
                    if (i17 == cArr3.length) {
                        m(i11, i17);
                    } else {
                        System.arraycopy(cArr3, i11, cArr3, 0, i17);
                    }
                    if (j(i17, false)) {
                        break;
                    }
                    i11 = 0;
                } else {
                    continue;
                }
            }
        }
        this.f32326b.f32316n--;
        i10 = i11;
        l.j jVar8 = this.f32326b;
        int i18 = jVar8.f32316n - i10;
        jVar8.f32309g += i18;
        if (i18 > 0) {
            return this.f32327c.b(jVar8.f32315m, i10, i18);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0127, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ed, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0165, code lost:
    
        r11.f32326b.f32316n--;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c1 A[SYNTHETIC] */
    @Override // ob.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean u(ic.c cVar) {
        l.j jVar;
        String b10;
        char c10;
        boolean z10;
        int i10;
        String str;
        String str2;
        l.j jVar2 = this.f32326b;
        if (jVar2.f32316n == jVar2.f32319q) {
            j(0, true);
        }
        l.j jVar3 = this.f32326b;
        int i11 = jVar3.f32316n;
        char c11 = jVar3.f32315m[i11];
        if (s.e(c11)) {
            l.j jVar4 = this.f32326b;
            int i12 = jVar4.f32316n + 1;
            jVar4.f32316n = i12;
            if (i12 == jVar4.f32319q) {
                jVar4.f32315m[0] = c11;
                if (j(1, false)) {
                    l.j jVar5 = this.f32326b;
                    jVar5.f32309g++;
                    b10 = this.f32327c.b(jVar5.f32315m, 0, 1);
                    cVar.c(null, b10, b10, null);
                    return true;
                }
                i11 = 0;
            }
            int i13 = -1;
            while (true) {
                l.j jVar6 = this.f32326b;
                c10 = jVar6.f32315m[jVar6.f32316n];
                if (!s.f(c10)) {
                    if (c10 == ':') {
                        if (i13 != -1) {
                            break;
                        }
                        i13 = this.f32326b.f32316n;
                    }
                    l.j jVar7 = this.f32326b;
                    int i14 = jVar7.f32316n + 1;
                    jVar7.f32316n = i14;
                    if (i14 == jVar7.f32319q) {
                        int i15 = i14 - i11;
                        char[] cArr = jVar7.f32315m;
                        if (i15 == cArr.length) {
                            m(i11, i15);
                        } else {
                            System.arraycopy(cArr, i11, cArr, 0, i15);
                        }
                        if (i13 != -1) {
                            i13 -= i11;
                        }
                        if (j(i15, false)) {
                            break;
                        }
                        i11 = 0;
                    } else {
                        continue;
                    }
                } else {
                    if (!s.g(c10)) {
                        break;
                    }
                    l.j jVar8 = this.f32326b;
                    int i16 = jVar8.f32316n + 1;
                    jVar8.f32316n = i16;
                    if (i16 == jVar8.f32319q) {
                        int i17 = i16 - i11;
                        char[] cArr2 = jVar8.f32315m;
                        if (i17 == cArr2.length) {
                            m(i11, i17);
                        } else {
                            System.arraycopy(cArr2, i11, cArr2, 0, i17);
                        }
                        if (i13 != -1) {
                            i13 -= i11;
                        }
                        if (j(i17, false)) {
                            l.j jVar9 = this.f32326b;
                            jVar9.f32318p--;
                            jVar9.f32316n--;
                            i11 = 0;
                            break;
                        }
                        i11 = 0;
                    }
                    l.j jVar10 = this.f32326b;
                    char c12 = jVar10.f32315m[jVar10.f32316n];
                    if (!u.e(c12) || !s.f(u.u(c10, c12))) {
                        break;
                    }
                    l.j jVar11 = this.f32326b;
                    int i18 = jVar11.f32316n + 1;
                    jVar11.f32316n = i18;
                    if (i18 == jVar11.f32319q) {
                        int i19 = i18 - i11;
                        char[] cArr3 = jVar11.f32315m;
                        if (i19 == cArr3.length) {
                            m(i11, i19);
                        } else {
                            System.arraycopy(cArr3, i11, cArr3, 0, i19);
                        }
                        if (i13 != -1) {
                            i13 -= i11;
                        }
                        if (j(i19, false)) {
                            break;
                        }
                        i11 = 0;
                    } else {
                        continue;
                    }
                }
                l.j jVar12 = this.f32326b;
                i10 = jVar12.f32316n - i11;
                jVar12.f32309g += i10;
                if (i10 > 0) {
                    return false;
                }
                String b11 = this.f32327c.b(jVar12.f32315m, i11, i10);
                if (i13 != -1) {
                    int i20 = i13 - i11;
                    str2 = this.f32327c.b(this.f32326b.f32315m, i11, i20);
                    int i21 = (i10 - i20) - 1;
                    int i22 = i13 + 1;
                    if (!s.e(this.f32326b.f32315m[i22]) && (!s.g(this.f32326b.f32315m[i22]) || z10)) {
                        this.f32329e.j("http://www.w3.org/TR/1998/REC-xml-19980210", "IllegalQName", null, (short) 2);
                    }
                    str = this.f32327c.b(this.f32326b.f32315m, i22, i21);
                } else {
                    str = b11;
                    str2 = null;
                }
                cVar.c(str2, str, b11, null);
                return true;
            }
            z10 = false;
            l.j jVar122 = this.f32326b;
            i10 = jVar122.f32316n - i11;
            jVar122.f32309g += i10;
            if (i10 > 0) {
            }
        } else {
            if (!s.g(c11)) {
                return false;
            }
            l.j jVar13 = this.f32326b;
            int i23 = jVar13.f32316n + 1;
            jVar13.f32316n = i23;
            if (i23 == jVar13.f32319q) {
                jVar13.f32315m[0] = c11;
                if (j(1, false)) {
                    jVar = this.f32326b;
                    jVar.f32318p--;
                    jVar.f32316n--;
                    return false;
                }
                i11 = 0;
            }
            l.j jVar14 = this.f32326b;
            char c13 = jVar14.f32315m[jVar14.f32316n];
            if (!u.e(c13) || !s.e(u.u(c11, c13))) {
                jVar = this.f32326b;
                jVar.f32316n--;
                return false;
            }
            l.j jVar15 = this.f32326b;
            int i24 = jVar15.f32316n + 1;
            jVar15.f32316n = i24;
            if (i24 == jVar15.f32319q) {
                char[] cArr4 = jVar15.f32315m;
                cArr4[0] = c11;
                cArr4[1] = c13;
                if (j(2, false)) {
                    l.j jVar16 = this.f32326b;
                    jVar16.f32309g += 2;
                    b10 = this.f32327c.b(jVar16.f32315m, 0, 2);
                    cVar.c(null, b10, b10, null);
                    return true;
                }
                i11 = 0;
            }
            int i132 = -1;
            while (true) {
                l.j jVar62 = this.f32326b;
                c10 = jVar62.f32315m[jVar62.f32316n];
                if (!s.f(c10)) {
                }
                l.j jVar1222 = this.f32326b;
                i10 = jVar1222.f32316n - i11;
                jVar1222.f32309g += i10;
                if (i10 > 0) {
                }
            }
            z10 = false;
            l.j jVar12222 = this.f32326b;
            i10 = jVar12222.f32316n - i11;
            jVar12222.f32309g += i10;
            if (i10 > 0) {
            }
        }
    }

    @Override // ob.m
    public boolean z(int i10) {
        l.j jVar;
        l.j jVar2 = this.f32326b;
        if (jVar2.f32316n == jVar2.f32319q) {
            j(0, true);
        }
        l.j jVar3 = this.f32326b;
        char[] cArr = jVar3.f32315m;
        int i11 = jVar3.f32316n;
        char c10 = cArr[i11];
        if (c10 == i10) {
            jVar3.f32316n = i11 + 1;
            if (i10 == 10) {
                jVar3.f32308f++;
                jVar3.f32309g = 1;
            } else {
                jVar3.f32309g++;
            }
            return true;
        }
        if (i10 == 10 && ((c10 == 8232 || c10 == 133) && jVar3.b())) {
            jVar = this.f32326b;
            jVar.f32316n++;
        } else {
            if (i10 != 10 || c10 != '\r' || !this.f32326b.b()) {
                return false;
            }
            l.j jVar4 = this.f32326b;
            if (jVar4.f32316n == jVar4.f32319q) {
                jVar4.f32315m[0] = c10;
                j(1, false);
            }
            jVar = this.f32326b;
            char[] cArr2 = jVar.f32315m;
            int i12 = jVar.f32316n;
            int i13 = i12 + 1;
            jVar.f32316n = i13;
            char c11 = cArr2[i13];
            if (c11 == '\n' || c11 == 133) {
                jVar.f32316n = i12 + 2;
            }
        }
        jVar.f32308f++;
        jVar.f32309g = 1;
        return true;
    }
}
