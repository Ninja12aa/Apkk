package ob;

import hc.u;
import hc.x;
import java.io.EOFException;
import java.util.Locale;
import ob.l;

/* loaded from: classes3.dex */
public class m implements ic.h {

    /* renamed from: f, reason: collision with root package name */
    private static final EOFException f32324f = new a();

    /* renamed from: a, reason: collision with root package name */
    private l f32325a = null;

    /* renamed from: b, reason: collision with root package name */
    protected l.j f32326b = null;

    /* renamed from: c, reason: collision with root package name */
    protected hc.q f32327c = null;

    /* renamed from: d, reason: collision with root package name */
    protected int f32328d = 2048;

    /* renamed from: e, reason: collision with root package name */
    protected n f32329e;

    static class a extends EOFException {
        a() {
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r6 == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A() {
        boolean z10;
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char c10 = jVar2.f32315m[jVar2.f32316n];
        if (!u.l(c10)) {
            return false;
        }
        boolean b10 = this.f32326b.b();
        do {
            if (c10 == '\n' || (b10 && c10 == '\r')) {
                l.j jVar3 = this.f32326b;
                jVar3.f32308f++;
                jVar3.f32309g = 1;
                if (jVar3.f32316n == jVar3.f32319q - 1) {
                    jVar3.f32315m[0] = c10;
                    z10 = j(1, true);
                    if (!z10) {
                        l.j jVar4 = this.f32326b;
                        jVar4.f32316n = 0;
                        jVar4.f32318p = 0;
                    }
                } else {
                    z10 = false;
                }
                if (c10 == '\r' && b10) {
                    l.j jVar5 = this.f32326b;
                    char[] cArr = jVar5.f32315m;
                    int i10 = jVar5.f32316n;
                    int i11 = i10 + 1;
                    jVar5.f32316n = i11;
                    if (cArr[i11] != '\n') {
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
        } while (u.l(c10));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r6 == false) goto L26;
     */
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
        if (!u.l(c10)) {
            return false;
        }
        boolean b10 = this.f32326b.b();
        do {
            if (c10 == '\n' || (b10 && c10 == '\r')) {
                l.j jVar3 = this.f32326b;
                jVar3.f32308f++;
                jVar3.f32309g = 1;
                if (jVar3.f32316n == jVar3.f32319q - 1) {
                    jVar3.f32315m[0] = c10;
                    z10 = j(1, true);
                    if (!z10) {
                        l.j jVar4 = this.f32326b;
                        jVar4.f32316n = 0;
                        jVar4.f32318p = 0;
                    }
                } else {
                    z10 = false;
                }
                if (c10 == '\r' && b10) {
                    l.j jVar5 = this.f32326b;
                    char[] cArr = jVar5.f32315m;
                    int i10 = jVar5.f32316n;
                    int i11 = i10 + 1;
                    jVar5.f32316n = i11;
                    if (cArr[i11] != '\n') {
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
        } while (u.l(c10));
        return true;
    }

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

    @Override // ic.h
    public final String a() {
        ic.i iVar;
        l.j jVar = this.f32326b;
        if (jVar == null || (iVar = jVar.f32307e) == null) {
            return null;
        }
        return iVar.a();
    }

    @Override // ic.h
    public final int b() {
        l.j jVar = this.f32326b;
        if (jVar != null) {
            return jVar.b() ? this.f32326b.f32309g : this.f32326b.g();
        }
        return -1;
    }

    @Override // ic.h
    public final String c() {
        l.j jVar = this.f32326b;
        if (jVar == null) {
            return null;
        }
        ic.i iVar = jVar.f32307e;
        return (iVar == null || iVar.c() == null) ? this.f32326b.k() : this.f32326b.f32307e.c();
    }

    @Override // ic.h
    public final String d() {
        ic.i iVar;
        l.j jVar = this.f32326b;
        if (jVar == null || (iVar = jVar.f32307e) == null) {
            return null;
        }
        return iVar.e();
    }

    @Override // ic.h
    public final String e() {
        l.j jVar = this.f32326b;
        if (jVar == null) {
            return null;
        }
        ic.i iVar = jVar.f32307e;
        return (iVar == null || iVar.e() == null) ? this.f32326b.i() : this.f32326b.f32307e.e();
    }

    @Override // ic.h
    public final int f() {
        l.j jVar = this.f32326b;
        if (jVar != null) {
            return jVar.b() ? this.f32326b.f32308f : this.f32326b.j();
        }
        return -1;
    }

    @Override // ic.h
    public final int g() {
        l.j jVar = this.f32326b;
        if (jVar == null) {
            return -1;
        }
        if (!jVar.b()) {
            return this.f32326b.f();
        }
        l.j jVar2 = this.f32326b;
        return jVar2.f32317o + (jVar2.f32316n - jVar2.f32318p);
    }

    @Override // ic.h
    public final String h() {
        l.j jVar = this.f32326b;
        if (jVar != null) {
            return jVar.b() ? this.f32326b.f32310h : this.f32326b.h();
        }
        return null;
    }

    public final boolean i() {
        return this.f32326b.b();
    }

    final boolean j(int i10, boolean z10) {
        l.j jVar = this.f32326b;
        jVar.f32317o += jVar.f32316n - jVar.f32318p;
        char[] cArr = jVar.f32315m;
        int length = cArr.length - i10;
        if (!jVar.f32320r && length > 64) {
            length = 64;
        }
        int read = jVar.f32306d.read(cArr, i10, length);
        if (read != -1) {
            if (read == 0) {
                return false;
            }
            l.j jVar2 = this.f32326b;
            jVar2.f32319q = read + i10;
            jVar2.f32316n = i10;
            jVar2.f32318p = i10;
            return false;
        }
        l.j jVar3 = this.f32326b;
        jVar3.f32319q = i10;
        jVar3.f32316n = i10;
        jVar3.f32318p = i10;
        if (z10) {
            this.f32325a.s();
            l.j jVar4 = this.f32326b;
            if (jVar4 == null) {
                throw f32324f;
            }
            if (jVar4.f32316n == jVar4.f32319q) {
                j(0, true);
            }
        }
        return true;
    }

    public int k() {
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char c10 = jVar2.f32315m[jVar2.f32316n];
        if (jVar2.b() && c10 == '\r') {
            return 10;
        }
        return c10;
    }

    public final void l(hc.q qVar, l lVar, n nVar) {
        this.f32326b = null;
        this.f32327c = qVar;
        this.f32325a = lVar;
        this.f32329e = nVar;
    }

    final void m(int i10, int i11) {
        char[] cArr = this.f32326b.f32315m;
        char[] cArr2 = new char[cArr.length << 1];
        System.arraycopy(cArr, i10, cArr2, 0, i11);
        this.f32326b.f32315m = cArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r0 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int n() {
        boolean z10;
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char[] cArr = jVar2.f32315m;
        int i10 = jVar2.f32316n;
        jVar2.f32316n = i10 + 1;
        char c10 = cArr[i10];
        if (c10 != '\n') {
            if (c10 == '\r') {
                z10 = jVar2.b();
            }
            this.f32326b.f32309g++;
            return c10;
        }
        z10 = false;
        l.j jVar3 = this.f32326b;
        jVar3.f32308f++;
        jVar3.f32309g = 1;
        if (jVar3.f32316n == jVar3.f32319q) {
            jVar3.f32315m[0] = c10;
            j(1, false);
        }
        if (c10 == '\r' && z10) {
            l.j jVar4 = this.f32326b;
            int i11 = jVar4.f32316n;
            if (i11 < jVar4.f32319q) {
                char[] cArr2 = jVar4.f32315m;
                jVar4.f32316n = i11 + 1;
                if (cArr2[i11] != '\n') {
                    jVar4.f32316n = i11;
                }
            }
            c10 = '\n';
        }
        this.f32326b.f32309g++;
        return c10;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ad A[EDGE_INSN: B:53:0x00ad->B:54:0x00ad BREAK  A[LOOP:1: B:28:0x003a->B:55:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[LOOP:1: B:28:0x003a->B:55:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int o(ic.j jVar) {
        l.j jVar2;
        l.j jVar3;
        int i10;
        l.j jVar4 = this.f32326b;
        int i11 = jVar4.f32316n;
        int i12 = jVar4.f32319q;
        int i13 = 0;
        if (i11 == i12) {
            j(0, true);
        } else if (i11 == i12 - 1) {
            char[] cArr = jVar4.f32315m;
            cArr[0] = cArr[i12 - 1];
            j(1, false);
            l.j jVar5 = this.f32326b;
            jVar5.f32316n = 0;
            jVar5.f32318p = 0;
        }
        l.j jVar6 = this.f32326b;
        int i14 = jVar6.f32316n;
        char c10 = jVar6.f32315m[i14];
        boolean b10 = jVar6.b();
        if (c10 == '\n' || (c10 == '\r' && b10)) {
            int i15 = 0;
            while (true) {
                l.j jVar7 = this.f32326b;
                char[] cArr2 = jVar7.f32315m;
                int i16 = jVar7.f32316n;
                int i17 = i16 + 1;
                jVar7.f32316n = i17;
                char c11 = cArr2[i16];
                if (c11 != '\r' || !b10) {
                    if (c11 != '\n') {
                        jVar7.f32316n = i16;
                        break;
                    }
                    i15++;
                    jVar7.f32308f++;
                    jVar7.f32309g = 1;
                    if (i17 == jVar7.f32319q) {
                        jVar7.f32317o += i17 - jVar7.f32318p;
                        jVar7.f32316n = i15;
                        jVar7.f32318p = i15;
                        if (j(i15, false)) {
                            break;
                        }
                        i14 = 0;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                        break;
                    }
                } else {
                    int i18 = i15 + 1;
                    jVar7.f32308f++;
                    jVar7.f32309g = 1;
                    if (i17 == jVar7.f32319q) {
                        jVar7.f32317o += i17 - jVar7.f32318p;
                        jVar7.f32316n = i18;
                        jVar7.f32318p = i18;
                        if (j(i18, false)) {
                            i15 = i18;
                            break;
                        }
                        i14 = 0;
                    }
                    l.j jVar8 = this.f32326b;
                    char[] cArr3 = jVar8.f32315m;
                    int i19 = jVar8.f32316n;
                    if (cArr3[i19] == '\n') {
                        jVar8.f32316n = i19 + 1;
                        i14++;
                        i15 = i18;
                    } else {
                        i15 += 2;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                    }
                }
            }
            i13 = i14;
            int i20 = i13;
            while (true) {
                jVar3 = this.f32326b;
                i10 = jVar3.f32316n;
                if (i20 >= i10) {
                    break;
                }
                jVar3.f32315m[i20] = '\n';
                i20++;
            }
            int i21 = i10 - i13;
            if (i10 == jVar3.f32319q - 1) {
                jVar.e(jVar3.f32315m, i13, i21);
                return -1;
            }
            i14 = i13;
            i13 = i15;
        }
        while (true) {
            l.j jVar9 = this.f32326b;
            int i22 = jVar9.f32316n;
            if (i22 >= jVar9.f32319q) {
                break;
            }
            char[] cArr4 = jVar9.f32315m;
            jVar9.f32316n = i22 + 1;
            if (!u.b(cArr4[i22])) {
                this.f32326b.f32316n--;
                break;
            }
        }
        l.j jVar10 = this.f32326b;
        int i23 = jVar10.f32316n - i14;
        jVar10.f32309g += i23 - i13;
        jVar.e(jVar10.f32315m, i14, i23);
        l.j jVar11 = this.f32326b;
        int i24 = jVar11.f32316n;
        if (i24 == jVar11.f32319q) {
            return -1;
        }
        char c12 = jVar11.f32315m[i24];
        if (c12 == '\r' && b10) {
            return 10;
        }
        return c12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0183, code lost:
    
        r12.f32316n = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ae, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f7 A[EDGE_INSN: B:90:0x00f7->B:76:0x00f7 BREAK  A[LOOP:3: B:65:0x007e->B:91:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[LOOP:3: B:65:0x007e->B:91:?, LOOP_END, SYNTHETIC] */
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
        boolean z10;
        int length = str.length();
        char charAt = str.charAt(0);
        boolean b10 = this.f32326b.b();
        l.j jVar4 = this.f32326b;
        if (jVar4.f32316n == jVar4.f32319q) {
            j(0, true);
        }
        boolean z11 = false;
        while (true) {
            jVar = this.f32326b;
            i10 = jVar.f32316n;
            i11 = jVar.f32319q;
            if (i10 <= i11 - length || z11) {
                break;
            }
            char[] cArr = jVar.f32315m;
            System.arraycopy(cArr, i10, cArr, 0, i11 - i10);
            l.j jVar5 = this.f32326b;
            z11 = j(jVar5.f32319q - jVar5.f32316n, false);
            l.j jVar6 = this.f32326b;
            jVar6.f32316n = 0;
            jVar6.f32318p = 0;
        }
        if (i10 > i11 - length) {
            xVar.i(jVar.f32315m, i10, i11 - i10);
            l.j jVar7 = this.f32326b;
            int i14 = jVar7.f32309g;
            int i15 = jVar7.f32319q;
            jVar7.f32309g = i14 + i15;
            jVar7.f32317o += jVar7.f32316n - jVar7.f32318p;
            jVar7.f32316n = i15;
            jVar7.f32318p = i15;
            j(0, true);
            return false;
        }
        char c10 = jVar.f32315m[i10];
        if (c10 == '\n' || (c10 == '\r' && b10)) {
            i12 = 0;
            while (true) {
                l.j jVar8 = this.f32326b;
                char[] cArr2 = jVar8.f32315m;
                int i16 = jVar8.f32316n;
                int i17 = i16 + 1;
                jVar8.f32316n = i17;
                char c11 = cArr2[i16];
                if (c11 != '\r' || !b10) {
                    if (c11 != '\n') {
                        jVar8.f32316n = i16;
                        break;
                    }
                    i12++;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i17 == jVar8.f32319q) {
                        jVar8.f32317o += i17 - jVar8.f32318p;
                        jVar8.f32316n = i12;
                        jVar8.f32318p = i12;
                        jVar8.f32319q = i12;
                        if (j(i12, false)) {
                            break;
                        }
                        i10 = 0;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                        break;
                    }
                } else {
                    int i18 = i12 + 1;
                    jVar8.f32308f++;
                    jVar8.f32309g = 1;
                    if (i17 == jVar8.f32319q) {
                        jVar8.f32317o += i17 - jVar8.f32318p;
                        jVar8.f32316n = i18;
                        jVar8.f32318p = i18;
                        if (j(i18, false)) {
                            i12 = i18;
                            break;
                        }
                        i10 = 0;
                    }
                    l.j jVar9 = this.f32326b;
                    char[] cArr3 = jVar9.f32315m;
                    int i19 = jVar9.f32316n;
                    if (cArr3[i19] == '\n') {
                        jVar9.f32316n = i19 + 1;
                        i10++;
                        i12 = i18;
                    } else {
                        i12 += 2;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                    }
                }
            }
            int i20 = i10;
            while (true) {
                jVar3 = this.f32326b;
                i13 = jVar3.f32316n;
                if (i20 >= i13) {
                    break;
                }
                jVar3.f32315m[i20] = '\n';
                i20++;
            }
            int i21 = i13 - i10;
            if (i13 == jVar3.f32319q - 1) {
                xVar.i(jVar3.f32315m, i10, i21);
                return true;
            }
        } else {
            i12 = 0;
        }
        loop1: while (true) {
            l.j jVar10 = this.f32326b;
            int i22 = jVar10.f32316n;
            if (i22 >= jVar10.f32319q) {
                break;
            }
            char[] cArr4 = jVar10.f32315m;
            jVar10.f32316n = i22 + 1;
            char c12 = cArr4[i22];
            if (c12 == charAt) {
                int i23 = 1;
                while (true) {
                    if (i23 >= length) {
                        break;
                    }
                    l.j jVar11 = this.f32326b;
                    int i24 = jVar11.f32316n;
                    if (i24 == jVar11.f32319q) {
                        jVar11.f32316n = i24 - i23;
                        break loop1;
                    }
                    char[] cArr5 = jVar11.f32315m;
                    jVar11.f32316n = i24 + 1;
                    if (str.charAt(i23) != cArr5[i24]) {
                        this.f32326b.f32316n--;
                        break;
                    }
                    i23++;
                }
                if (this.f32326b.f32316n == i22 + length) {
                    z10 = true;
                    break;
                }
            } else {
                if (c12 == '\n' || (b10 && c12 == '\r')) {
                    break;
                }
                if (u.d(c12)) {
                    l.j jVar12 = this.f32326b;
                    int i25 = jVar12.f32316n - 1;
                    jVar12.f32316n = i25;
                    int i26 = i25 - i10;
                    jVar12.f32309g += i26 - i12;
                    xVar.i(jVar12.f32315m, i10, i26);
                    return true;
                }
            }
        }
        z10 = false;
        l.j jVar13 = this.f32326b;
        int i27 = jVar13.f32316n - i10;
        jVar13.f32309g += i27 - i12;
        if (z10) {
            i27 -= length;
        }
        xVar.i(jVar13.f32315m, i10, i27);
        return !z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x00ad A[EDGE_INSN: B:70:0x00ad->B:71:0x00ad BREAK  A[LOOP:1: B:45:0x003a->B:72:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[LOOP:1: B:45:0x003a->B:72:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int q(int i10, ic.j jVar) {
        l.j jVar2;
        l.j jVar3;
        int i11;
        l.j jVar4 = this.f32326b;
        int i12 = jVar4.f32316n;
        int i13 = jVar4.f32319q;
        int i14 = 0;
        if (i12 == i13) {
            j(0, true);
        } else if (i12 == i13 - 1) {
            char[] cArr = jVar4.f32315m;
            cArr[0] = cArr[i13 - 1];
            j(1, false);
            l.j jVar5 = this.f32326b;
            jVar5.f32316n = 0;
            jVar5.f32318p = 0;
        }
        l.j jVar6 = this.f32326b;
        int i15 = jVar6.f32316n;
        char c10 = jVar6.f32315m[i15];
        boolean b10 = jVar6.b();
        if (c10 == '\n' || (c10 == '\r' && b10)) {
            int i16 = 0;
            while (true) {
                l.j jVar7 = this.f32326b;
                char[] cArr2 = jVar7.f32315m;
                int i17 = jVar7.f32316n;
                int i18 = i17 + 1;
                jVar7.f32316n = i18;
                char c11 = cArr2[i17];
                if (c11 != '\r' || !b10) {
                    if (c11 != '\n') {
                        jVar7.f32316n = i17;
                        break;
                    }
                    i16++;
                    jVar7.f32308f++;
                    jVar7.f32309g = 1;
                    if (i18 == jVar7.f32319q) {
                        jVar7.f32317o += i18 - jVar7.f32318p;
                        jVar7.f32316n = i16;
                        jVar7.f32318p = i16;
                        if (j(i16, false)) {
                            break;
                        }
                        i15 = 0;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                        break;
                    }
                } else {
                    int i19 = i16 + 1;
                    jVar7.f32308f++;
                    jVar7.f32309g = 1;
                    if (i18 == jVar7.f32319q) {
                        jVar7.f32317o += i18 - jVar7.f32318p;
                        jVar7.f32316n = i19;
                        jVar7.f32318p = i19;
                        if (j(i19, false)) {
                            i16 = i19;
                            break;
                        }
                        i15 = 0;
                    }
                    l.j jVar8 = this.f32326b;
                    char[] cArr3 = jVar8.f32315m;
                    int i20 = jVar8.f32316n;
                    if (cArr3[i20] == '\n') {
                        jVar8.f32316n = i20 + 1;
                        i15++;
                        i16 = i19;
                    } else {
                        i16 += 2;
                    }
                    jVar2 = this.f32326b;
                    if (jVar2.f32316n < jVar2.f32319q - 1) {
                    }
                }
            }
            i14 = i15;
            int i21 = i14;
            while (true) {
                jVar3 = this.f32326b;
                i11 = jVar3.f32316n;
                if (i21 >= i11) {
                    break;
                }
                jVar3.f32315m[i21] = '\n';
                i21++;
            }
            int i22 = i11 - i14;
            if (i11 == jVar3.f32319q - 1) {
                jVar.e(jVar3.f32315m, i14, i22);
                return -1;
            }
            i15 = i14;
            i14 = i16;
        }
        while (true) {
            l.j jVar9 = this.f32326b;
            int i23 = jVar9.f32316n;
            if (i23 >= jVar9.f32319q) {
                break;
            }
            char[] cArr4 = jVar9.f32315m;
            jVar9.f32316n = i23 + 1;
            char c12 = cArr4[i23];
            if ((c12 != i10 || (jVar9.f32313k && !b10)) && c12 != '%' && (u.b(c12) || (c12 == '\r' && !b10))) {
            }
        }
        l.j jVar10 = this.f32326b;
        int i24 = jVar10.f32316n - i15;
        jVar10.f32309g += i24 - i14;
        jVar.e(jVar10.f32315m, i15, i24);
        l.j jVar11 = this.f32326b;
        int i25 = jVar11.f32316n;
        if (i25 == jVar11.f32319q) {
            return -1;
        }
        char c13 = jVar11.f32315m[i25];
        if (c13 == i10 && jVar11.f32313k) {
            return -1;
        }
        return c13;
    }

    public String r() {
        l.j jVar = this.f32326b;
        int i10 = 0;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        int i11 = jVar2.f32316n;
        if (u.h(jVar2.f32315m[i11])) {
            l.j jVar3 = this.f32326b;
            int i12 = jVar3.f32316n + 1;
            jVar3.f32316n = i12;
            if (i12 == jVar3.f32319q) {
                char[] cArr = jVar3.f32315m;
                cArr[0] = cArr[i11];
                if (j(1, false)) {
                    l.j jVar4 = this.f32326b;
                    jVar4.f32309g++;
                    return this.f32327c.b(jVar4.f32315m, 0, 1);
                }
                i11 = 0;
            }
            while (true) {
                l.j jVar5 = this.f32326b;
                if (!u.g(jVar5.f32315m[jVar5.f32316n])) {
                    break;
                }
                l.j jVar6 = this.f32326b;
                int i13 = jVar6.f32316n + 1;
                jVar6.f32316n = i13;
                if (i13 == jVar6.f32319q) {
                    int i14 = i13 - i11;
                    char[] cArr2 = jVar6.f32315m;
                    if (i14 == cArr2.length) {
                        m(i11, i14);
                    } else {
                        System.arraycopy(cArr2, i11, cArr2, 0, i14);
                    }
                    if (j(i14, false)) {
                        break;
                    }
                    i11 = 0;
                }
            }
        }
        i10 = i11;
        l.j jVar7 = this.f32326b;
        int i15 = jVar7.f32316n - i10;
        jVar7.f32309g += i15;
        if (i15 > 0) {
            return this.f32327c.b(jVar7.f32315m, i10, i15);
        }
        return null;
    }

    public String s() {
        l.j jVar = this.f32326b;
        int i10 = 0;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        int i11 = jVar2.f32316n;
        if (u.j(jVar2.f32315m[i11])) {
            l.j jVar3 = this.f32326b;
            int i12 = jVar3.f32316n + 1;
            jVar3.f32316n = i12;
            if (i12 == jVar3.f32319q) {
                char[] cArr = jVar3.f32315m;
                cArr[0] = cArr[i11];
                if (j(1, false)) {
                    l.j jVar4 = this.f32326b;
                    jVar4.f32309g++;
                    return this.f32327c.b(jVar4.f32315m, 0, 1);
                }
                i11 = 0;
            }
            while (true) {
                l.j jVar5 = this.f32326b;
                if (!u.i(jVar5.f32315m[jVar5.f32316n])) {
                    break;
                }
                l.j jVar6 = this.f32326b;
                int i13 = jVar6.f32316n + 1;
                jVar6.f32316n = i13;
                if (i13 == jVar6.f32319q) {
                    int i14 = i13 - i11;
                    char[] cArr2 = jVar6.f32315m;
                    if (i14 == cArr2.length) {
                        m(i11, i14);
                    } else {
                        System.arraycopy(cArr2, i11, cArr2, 0, i14);
                    }
                    if (j(i14, false)) {
                        break;
                    }
                    i11 = 0;
                }
            }
        }
        i10 = i11;
        l.j jVar7 = this.f32326b;
        int i15 = jVar7.f32316n - i10;
        jVar7.f32309g += i15;
        if (i15 > 0) {
            return this.f32327c.b(jVar7.f32315m, i10, i15);
        }
        return null;
    }

    public String t() {
        l.j jVar = this.f32326b;
        int i10 = 0;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        int i11 = this.f32326b.f32316n;
        while (true) {
            l.j jVar2 = this.f32326b;
            if (!u.i(jVar2.f32315m[jVar2.f32316n])) {
                i10 = i11;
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
                    break;
                }
                i11 = 0;
            }
        }
        l.j jVar4 = this.f32326b;
        int i14 = jVar4.f32316n - i10;
        jVar4.f32309g += i14;
        if (i14 > 0) {
            return this.f32327c.b(jVar4.f32315m, i10, i14);
        }
        return null;
    }

    public boolean u(ic.c cVar) {
        String str;
        String str2;
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        int i10 = jVar2.f32316n;
        if (u.h(jVar2.f32315m[i10])) {
            l.j jVar3 = this.f32326b;
            int i11 = jVar3.f32316n + 1;
            jVar3.f32316n = i11;
            if (i11 == jVar3.f32319q) {
                char[] cArr = jVar3.f32315m;
                cArr[0] = cArr[i10];
                if (j(1, false)) {
                    l.j jVar4 = this.f32326b;
                    jVar4.f32309g++;
                    String b10 = this.f32327c.b(jVar4.f32315m, 0, 1);
                    cVar.c(null, b10, b10, null);
                    return true;
                }
                i10 = 0;
            }
            int i12 = -1;
            while (true) {
                l.j jVar5 = this.f32326b;
                if (!u.i(jVar5.f32315m[jVar5.f32316n])) {
                    break;
                }
                l.j jVar6 = this.f32326b;
                char[] cArr2 = jVar6.f32315m;
                int i13 = jVar6.f32316n;
                if (cArr2[i13] == ':') {
                    if (i12 != -1) {
                        break;
                    }
                    i12 = i13;
                }
                int i14 = i13 + 1;
                jVar6.f32316n = i14;
                if (i14 == jVar6.f32319q) {
                    int i15 = i14 - i10;
                    if (i15 == cArr2.length) {
                        m(i10, i15);
                    } else {
                        System.arraycopy(cArr2, i10, cArr2, 0, i15);
                    }
                    if (i12 != -1) {
                        i12 -= i10;
                    }
                    if (j(i15, false)) {
                        i10 = 0;
                        break;
                    }
                    i10 = 0;
                }
            }
            l.j jVar7 = this.f32326b;
            int i16 = jVar7.f32316n - i10;
            jVar7.f32309g += i16;
            if (i16 > 0) {
                String b11 = this.f32327c.b(jVar7.f32315m, i10, i16);
                if (i12 != -1) {
                    int i17 = i12 - i10;
                    str2 = this.f32327c.b(this.f32326b.f32315m, i10, i17);
                    int i18 = (i16 - i17) - 1;
                    int i19 = i12 + 1;
                    if (!u.h(this.f32326b.f32315m[i19])) {
                        this.f32329e.j("http://www.w3.org/TR/1998/REC-xml-19980210", "IllegalQName", null, (short) 2);
                    }
                    str = this.f32327c.b(this.f32326b.f32315m, i19, i18);
                } else {
                    str = b11;
                    str2 = null;
                }
                cVar.c(str2, str, b11, null);
                return true;
            }
        }
        return false;
    }

    public final void v(int i10) {
        this.f32328d = i10;
    }

    public final void w(l.j jVar) {
        this.f32326b = jVar;
    }

    public final void x(String str) {
        l.j jVar;
        sb.d dVar;
        l.j jVar2;
        sb.d dVar2;
        l.j jVar3 = this.f32326b;
        if (jVar3.f32305c != null) {
            String str2 = jVar3.f32310h;
            if (str2 == null || !str2.equals(str)) {
                String str3 = this.f32326b.f32310h;
                if (str3 != null && str3.startsWith("UTF-16")) {
                    String upperCase = str.toUpperCase(Locale.ENGLISH);
                    if (upperCase.equals("UTF-16")) {
                        return;
                    }
                    if (upperCase.equals("ISO-10646-UCS-4")) {
                        if (this.f32326b.f32310h.equals("UTF-16BE")) {
                            jVar2 = this.f32326b;
                            dVar2 = new sb.d(this.f32326b.f32305c, (short) 8);
                        } else {
                            jVar2 = this.f32326b;
                            dVar2 = new sb.d(this.f32326b.f32305c, (short) 4);
                        }
                        jVar2.f32306d = dVar2;
                        return;
                    }
                    if (upperCase.equals("ISO-10646-UCS-2")) {
                        if (this.f32326b.f32310h.equals("UTF-16BE")) {
                            jVar = this.f32326b;
                            dVar = new sb.d(this.f32326b.f32305c, (short) 2);
                        } else {
                            jVar = this.f32326b;
                            dVar = new sb.d(this.f32326b.f32305c, (short) 1);
                        }
                        jVar.f32306d = dVar;
                        return;
                    }
                }
                l.j jVar4 = this.f32326b;
                jVar4.n(jVar4.f32305c, str, null);
                this.f32326b.f32310h = str;
            }
        }
    }

    public final void y(String str) {
        this.f32326b.f32312j = str;
    }

    public boolean z(int i10) {
        l.j jVar = this.f32326b;
        if (jVar.f32316n == jVar.f32319q) {
            j(0, true);
        }
        l.j jVar2 = this.f32326b;
        char[] cArr = jVar2.f32315m;
        int i11 = jVar2.f32316n;
        char c10 = cArr[i11];
        if (c10 == i10) {
            jVar2.f32316n = i11 + 1;
            if (i10 == 10) {
                jVar2.f32308f++;
                jVar2.f32309g = 1;
            } else {
                jVar2.f32309g++;
            }
            return true;
        }
        if (i10 != 10 || c10 != '\r' || !jVar2.b()) {
            return false;
        }
        l.j jVar3 = this.f32326b;
        if (jVar3.f32316n == jVar3.f32319q) {
            jVar3.f32315m[0] = c10;
            j(1, false);
        }
        l.j jVar4 = this.f32326b;
        int i12 = jVar4.f32316n;
        int i13 = i12 + 1;
        jVar4.f32316n = i13;
        if (jVar4.f32315m[i13] == '\n') {
            jVar4.f32316n = i12 + 2;
        }
        jVar4.f32308f++;
        jVar4.f32309g = 1;
        return true;
    }
}
