package C0;

import J5.C0138p;
import S0.C0254d;
import S0.C0274y;
import android.content.Context;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import org.apache.tika.pipes.PipesConfigBase;
import v0.AbstractC1352O;
import v0.C1353P;
import v0.C1354Q;
import v0.C1355S;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1448I;
import x4.C1480p;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: C0.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0007a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f791a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f792b;

    /* renamed from: c, reason: collision with root package name */
    public final S0.j0[] f793c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f794d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f795e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f796f;

    /* renamed from: g, reason: collision with root package name */
    public C0009b0 f797g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f798h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f799i;

    /* renamed from: j, reason: collision with root package name */
    public final u0[] f800j;

    /* renamed from: k, reason: collision with root package name */
    public final V0.t f801k;
    public final m0 l;
    public C0007a0 m;

    /* renamed from: n, reason: collision with root package name */
    public S0.t0 f802n;

    /* renamed from: o, reason: collision with root package name */
    public V0.u f803o;

    /* renamed from: p, reason: collision with root package name */
    public long f804p;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [S0.d] */
    public C0007a0(u0[] u0VarArr, long j9, V0.t tVar, W0.e eVar, m0 m0Var, C0009b0 c0009b0, V0.u uVar) {
        this.f800j = u0VarArr;
        this.f804p = j9;
        this.f801k = tVar;
        this.l = m0Var;
        S0.J j10 = c0009b0.f808a;
        this.f792b = j10.f5898a;
        this.f797g = c0009b0;
        this.f802n = S0.t0.f6165d;
        this.f803o = uVar;
        this.f793c = new S0.j0[u0VarArr.length];
        this.f799i = new boolean[u0VarArr.length];
        m0Var.getClass();
        int i9 = AbstractC0006a.f788d;
        Pair pair = (Pair) j10.f5898a;
        Object obj = pair.first;
        S0.J a2 = j10.a(pair.second);
        l0 l0Var = (l0) ((HashMap) m0Var.f953e).get(obj);
        l0Var.getClass();
        ((HashSet) m0Var.f956h).add(l0Var);
        k0 k0Var = (k0) ((HashMap) m0Var.f954f).get(l0Var);
        if (k0Var != null) {
            k0Var.f933a.f(k0Var.f934b);
        }
        l0Var.f944c.add(a2);
        S0.C b9 = l0Var.f942a.b(a2, eVar, c0009b0.f809b);
        ((IdentityHashMap) m0Var.f952d).put(b9, l0Var);
        m0Var.d();
        long j11 = c0009b0.f811d;
        this.f791a = j11 != -9223372036854775807L ? new C0254d(b9, !c0009b0.f813f, 0L, j11) : b9;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [S0.H, java.lang.Object] */
    public final long a(V0.u uVar, long j9, boolean z8, boolean[] zArr) {
        u0[] u0VarArr;
        S0.j0[] j0VarArr;
        int i9 = 0;
        while (true) {
            boolean z9 = true;
            if (i9 >= uVar.f7019a) {
                break;
            }
            if (z8 || !uVar.a(this.f803o, i9)) {
                z9 = false;
            }
            this.f799i[i9] = z9;
            i9++;
        }
        int i10 = 0;
        while (true) {
            u0VarArr = this.f800j;
            int length = u0VarArr.length;
            j0VarArr = this.f793c;
            if (i10 >= length) {
                break;
            }
            if (u0VarArr[i10].g() == -2) {
                j0VarArr[i10] = null;
            }
            i10++;
        }
        b();
        this.f803o = uVar;
        c();
        long q4 = this.f791a.q(uVar.f7021c, this.f799i, this.f793c, zArr, j9);
        for (int i11 = 0; i11 < u0VarArr.length; i11++) {
            if (u0VarArr[i11].g() == -2 && this.f803o.b(i11)) {
                j0VarArr[i11] = new C0274y();
            }
        }
        this.f796f = false;
        for (int i12 = 0; i12 < j0VarArr.length; i12++) {
            if (j0VarArr[i12] != null) {
                AbstractC1506a.i(uVar.b(i12));
                if (u0VarArr[i12].g() != -2) {
                    this.f796f = true;
                }
            } else {
                AbstractC1506a.i(uVar.f7021c[i12] == null);
            }
        }
        return q4;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i9 = 0;
        while (true) {
            V0.u uVar = this.f803o;
            if (i9 >= uVar.f7019a) {
                return;
            }
            boolean b9 = uVar.b(i9);
            V0.r rVar = this.f803o.f7021c[i9];
            if (b9 && rVar != null) {
                rVar.d();
            }
            i9++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i9 = 0;
        while (true) {
            V0.u uVar = this.f803o;
            if (i9 >= uVar.f7019a) {
                return;
            }
            boolean b9 = uVar.b(i9);
            V0.r rVar = this.f803o.f7021c[i9];
            if (b9 && rVar != null) {
                rVar.e();
            }
            i9++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [S0.l0, java.lang.Object] */
    public final long d() {
        if (!this.f795e) {
            return this.f797g.f809b;
        }
        long s5 = this.f796f ? this.f791a.s() : Long.MIN_VALUE;
        return s5 == Long.MIN_VALUE ? this.f797g.f812e : s5;
    }

    public final long e() {
        return this.f797g.f809b + this.f804p;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [S0.H, java.lang.Object] */
    public final void f(float f9, AbstractC1352O abstractC1352O, boolean z8) {
        this.f795e = true;
        this.f802n = this.f791a.n();
        V0.u j9 = j(f9, abstractC1352O, z8);
        C0009b0 c0009b0 = this.f797g;
        long j10 = c0009b0.f812e;
        long j11 = c0009b0.f809b;
        if (j10 != -9223372036854775807L && j11 >= j10) {
            j11 = Math.max(0L, j10 - 1);
        }
        long a2 = a(j9, j11, false, new boolean[this.f800j.length]);
        long j12 = this.f804p;
        C0009b0 c0009b02 = this.f797g;
        this.f804p = (c0009b02.f809b - a2) + j12;
        this.f797g = c0009b02.b(a2);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [S0.l0, java.lang.Object] */
    public final boolean g() {
        if (this.f795e) {
            return !this.f796f || this.f791a.s() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.f795e) {
            return g() || d() - this.f797g.f809b >= -9223372036854775807L;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [S0.H, java.lang.Object] */
    public final void i() {
        b();
        ?? r02 = this.f791a;
        try {
            boolean z8 = r02 instanceof C0254d;
            m0 m0Var = this.l;
            if (z8) {
                m0Var.h(((C0254d) r02).f6029a);
            } else {
                m0Var.h(r02);
            }
        } catch (RuntimeException e9) {
            AbstractC1506a.n("MediaPeriodHolder", "Period release failed.", e9);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x02f7, code lost:
    
        if (x4.AbstractC1441B.f17481a.c(r8.f6954b, r6.f6954b).c(r8.f6953a, r6.f6953a).e() > 0) goto L145;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V0.u j(float f9, AbstractC1352O abstractC1352O, boolean z8) {
        final V0.j jVar;
        S0.t0[] t0VarArr;
        int[] iArr;
        final boolean z9;
        String str;
        int i9;
        Pair i10;
        String str2;
        Pair i11;
        CaptioningManager captioningManager;
        Locale locale;
        S0.t0[] t0VarArr2;
        boolean z10;
        boolean z11;
        x4.i0 i0Var;
        V0.r bVar;
        W0.d dVar;
        int i12;
        int[] iArr2;
        Object obj;
        V0.q qVar;
        int[][][] iArr3;
        int i13;
        S0.t0[] t0VarArr3;
        int[] iArr4;
        V0.q qVar2;
        C1353P c1353p;
        S0.t0 t0Var;
        Context context;
        int[] iArr5;
        int i14 = 1;
        V0.t tVar = this.f801k;
        u0[] u0VarArr = this.f800j;
        S0.t0 t0Var2 = this.f802n;
        tVar.getClass();
        int[] iArr6 = new int[u0VarArr.length + 1];
        int length = u0VarArr.length + 1;
        C1353P[][] c1353pArr = new C1353P[length][];
        int[][][] iArr7 = new int[u0VarArr.length + 1][][];
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = t0Var2.f6166a;
            c1353pArr[i15] = new C1353P[i16];
            iArr7[i15] = new int[i16][];
        }
        int length2 = u0VarArr.length;
        final int[] iArr8 = new int[length2];
        for (int i17 = 0; i17 < length2; i17++) {
            iArr8[i17] = u0VarArr[i17].o();
        }
        int i18 = 0;
        while (i18 < t0Var2.f6166a) {
            C1353P a2 = t0Var2.a(i18);
            int i19 = a2.f16806c == 5 ? i14 : 0;
            int length3 = u0VarArr.length;
            int i20 = i14;
            int i21 = 0;
            int i22 = 0;
            while (i22 < u0VarArr.length) {
                u0 u0Var = u0VarArr[i22];
                int i23 = i22;
                V0.t tVar2 = tVar;
                int i24 = 0;
                for (int i25 = 0; i25 < a2.f16804a; i25++) {
                    i24 = Math.max(i24, u0Var.e(a2.f16807d[i25]) & 7);
                }
                int i26 = iArr6[i23] == 0 ? i20 : 0;
                if (i24 > i21 || (i24 == i21 && i19 != 0 && i20 == 0 && i26 != 0)) {
                    i20 = i26;
                    i21 = i24;
                    length3 = i23;
                }
                i22 = i23 + 1;
                tVar = tVar2;
            }
            V0.t tVar3 = tVar;
            if (length3 == u0VarArr.length) {
                iArr5 = new int[a2.f16804a];
            } else {
                u0 u0Var2 = u0VarArr[length3];
                int[] iArr9 = new int[a2.f16804a];
                for (int i27 = 0; i27 < a2.f16804a; i27++) {
                    iArr9[i27] = u0Var2.e(a2.f16807d[i27]);
                }
                iArr5 = iArr9;
            }
            int i28 = iArr6[length3];
            c1353pArr[length3][i28] = a2;
            iArr7[length3][i28] = iArr5;
            iArr6[length3] = i28 + 1;
            i18++;
            i14 = i20;
            tVar = tVar3;
        }
        int i29 = i14;
        V0.t tVar4 = tVar;
        int i30 = 0;
        Object obj2 = null;
        S0.t0[] t0VarArr4 = new S0.t0[u0VarArr.length];
        String[] strArr = new String[u0VarArr.length];
        int[] iArr10 = new int[u0VarArr.length];
        for (int i31 = 0; i31 < u0VarArr.length; i31++) {
            int i32 = iArr6[i31];
            t0VarArr4[i31] = new S0.t0((C1353P[]) AbstractC1527v.O(i32, c1353pArr[i31]));
            iArr7[i31] = (int[][]) AbstractC1527v.O(i32, iArr7[i31]);
            strArr[i31] = u0VarArr[i31].getName();
            iArr10[i31] = u0VarArr[i31].g();
        }
        D2.n nVar = new D2.n(iArr10, t0VarArr4, iArr8, iArr7, new S0.t0((C1353P[]) AbstractC1527v.O(iArr6[u0VarArr.length], c1353pArr[u0VarArr.length])));
        int[][][] iArr11 = iArr7;
        final V0.p pVar = (V0.p) tVar4;
        synchronized (pVar.f7007c) {
            pVar.f7011g = Thread.currentThread();
            jVar = pVar.f7010f;
        }
        if (pVar.f7014j == null && (context = pVar.f7008d) != null) {
            pVar.f7014j = Boolean.valueOf(AbstractC1527v.J(context));
        }
        if (jVar.f6971x && Build.VERSION.SDK_INT >= 32 && pVar.f7012h == null) {
            pVar.f7012h = new C0010c(pVar.f7008d, pVar, pVar.f7014j);
        }
        int i33 = nVar.f1414a;
        V0.q[] qVarArr = new V0.q[i33];
        int i34 = 0;
        while (true) {
            t0VarArr = (S0.t0[]) nVar.f1416c;
            iArr = (int[]) nVar.f1415b;
            if (i34 >= nVar.f1414a) {
                z9 = 0;
                break;
            }
            if (2 == iArr[i34] && t0VarArr[i34].f6166a > 0) {
                z9 = i29;
                break;
            }
            i34++;
        }
        Pair i35 = V0.p.i(i29, nVar, iArr11, new V0.m() { // from class: V0.d
            @Override // V0.m
            public final i0 a(int i36, C1353P c1353p2, int[] iArr12) {
                p pVar2 = p.this;
                pVar2.getClass();
                j jVar2 = jVar;
                e eVar = new e(pVar2, jVar2);
                int i37 = iArr8[i36];
                C1447H C8 = AbstractC1451L.C();
                int i38 = 0;
                while (i38 < c1353p2.f16804a) {
                    int i39 = i36;
                    C1353P c1353p3 = c1353p2;
                    C8.a(new f(i39, c1353p3, i38, jVar2, iArr12[i38], z9, eVar, i37));
                    i38++;
                    i36 = i39;
                    c1353p2 = c1353p3;
                }
                return C8.f();
            }
        }, new F0.a(13));
        if (i35 != null) {
            qVarArr[((Integer) i35.second).intValue()] = (V0.q) i35.first;
        }
        if (i35 == null) {
            str = null;
        } else {
            V0.q qVar3 = (V0.q) i35.first;
            str = qVar3.f7015a.f16807d[qVar3.f7016b[0]].f16962d;
        }
        int i36 = jVar.f16844o.f16812a;
        Context context2 = pVar.f7008d;
        if (i36 == 2) {
            i9 = 2;
            i10 = null;
        } else {
            i9 = 2;
            i10 = V0.p.i(2, nVar, iArr11, new R2.u(jVar, str, iArr8, (!jVar.f16838g || context2 == null) ? null : AbstractC1527v.v(context2)), new F0.a(12));
        }
        C1355S c1355s = jVar.f16844o;
        Pair i37 = (i10 != null || c1355s.f16812a == i9) ? null : V0.p.i(4, nVar, iArr11, new E(jVar), new F0.a(11));
        if (i37 != null) {
            qVarArr[((Integer) i37.second).intValue()] = (V0.q) i37.first;
        } else if (i10 != null) {
            qVarArr[((Integer) i10.second).intValue()] = (V0.q) i10.first;
        }
        int i38 = 3;
        if (c1355s.f16812a == 2) {
            i11 = null;
        } else {
            if (!jVar.f16846q || context2 == null || (captioningManager = (CaptioningManager) context2.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                str2 = null;
            } else {
                String str3 = AbstractC1527v.f17731a;
                str2 = locale.toLanguageTag();
            }
            i11 = V0.p.i(3, nVar, iArr11, new C0138p(jVar, str, str2, 2), new F0.a(14));
        }
        if (i11 != null) {
            qVarArr[((Integer) i11.second).intValue()] = (V0.q) i11.first;
        }
        int i39 = 0;
        while (i39 < i33) {
            int i40 = iArr[i39];
            if (i40 != 2) {
                if (i40 == 1) {
                    iArr3 = iArr11;
                    i13 = i39;
                    t0VarArr3 = t0VarArr;
                    iArr4 = iArr;
                    i39 = i13 + 1;
                    iArr11 = iArr3;
                    t0VarArr = t0VarArr3;
                    iArr = iArr4;
                    i38 = 3;
                } else if (i40 != i38 && i40 != 4) {
                    S0.t0 t0Var3 = t0VarArr[i39];
                    int[][] iArr12 = iArr11[i39];
                    if (c1355s.f16812a == 2) {
                        iArr3 = iArr11;
                        i13 = i39;
                        t0VarArr3 = t0VarArr;
                        iArr4 = iArr;
                    } else {
                        int i41 = 0;
                        int i42 = 0;
                        iArr3 = iArr11;
                        C1353P c1353p2 = null;
                        V0.h hVar = null;
                        while (i41 < t0Var3.f6166a) {
                            C1353P a4 = t0Var3.a(i41);
                            int[] iArr13 = iArr12[i41];
                            int i43 = i39;
                            S0.t0[] t0VarArr5 = t0VarArr;
                            V0.h hVar2 = hVar;
                            int i44 = i42;
                            C1353P c1353p3 = c1353p2;
                            int i45 = 0;
                            while (i45 < a4.f16804a) {
                                int[] iArr14 = iArr;
                                if (u0.p(iArr13[i45], jVar.f6972y)) {
                                    c1353p = a4;
                                    V0.h hVar3 = new V0.h(a4.f16807d[i45], iArr13[i45]);
                                    if (hVar2 != null) {
                                        t0Var = t0Var3;
                                    } else {
                                        t0Var = t0Var3;
                                    }
                                    hVar2 = hVar3;
                                    i44 = i45;
                                    c1353p3 = c1353p;
                                } else {
                                    c1353p = a4;
                                    t0Var = t0Var3;
                                }
                                i45++;
                                iArr = iArr14;
                                a4 = c1353p;
                                t0Var3 = t0Var;
                            }
                            i41++;
                            c1353p2 = c1353p3;
                            i42 = i44;
                            t0VarArr = t0VarArr5;
                            hVar = hVar2;
                            i39 = i43;
                        }
                        i13 = i39;
                        t0VarArr3 = t0VarArr;
                        iArr4 = iArr;
                        if (c1353p2 != null) {
                            qVar2 = new V0.q(c1353p2, new int[]{i42});
                            qVarArr[i13] = qVar2;
                            i39 = i13 + 1;
                            iArr11 = iArr3;
                            t0VarArr = t0VarArr3;
                            iArr = iArr4;
                            i38 = 3;
                        }
                    }
                    qVar2 = null;
                    qVarArr[i13] = qVar2;
                    i39 = i13 + 1;
                    iArr11 = iArr3;
                    t0VarArr = t0VarArr3;
                    iArr = iArr4;
                    i38 = 3;
                }
            }
            iArr3 = iArr11;
            i13 = i39;
            t0VarArr3 = t0VarArr;
            iArr4 = iArr;
            i39 = i13 + 1;
            iArr11 = iArr3;
            t0VarArr = t0VarArr3;
            iArr = iArr4;
            i38 = 3;
        }
        int[][][] iArr15 = iArr11;
        int i46 = nVar.f1414a;
        HashMap hashMap = new HashMap();
        int i47 = 0;
        while (true) {
            t0VarArr2 = (S0.t0[]) nVar.f1416c;
            if (i47 >= i46) {
                break;
            }
            V0.p.c(t0VarArr2[i47], jVar, hashMap);
            i47++;
        }
        V0.p.c((S0.t0) nVar.f1419f, jVar, hashMap);
        for (int i48 = 0; i48 < i46; i48++) {
            C1354Q c1354q = (C1354Q) hashMap.get(Integer.valueOf(((int[]) nVar.f1415b)[i48]));
            if (c1354q != null) {
                AbstractC1451L abstractC1451L = c1354q.f16810b;
                if (!abstractC1451L.isEmpty()) {
                    S0.t0 t0Var4 = t0VarArr2[i48];
                    C1353P c1353p4 = c1354q.f16809a;
                    if (t0Var4.b(c1353p4) != -1) {
                        qVar = new V0.q(c1353p4, D3.c.a0(abstractC1451L));
                        qVarArr[i48] = qVar;
                    }
                }
                qVar = null;
                qVarArr[i48] = qVar;
            }
        }
        int i49 = nVar.f1414a;
        for (int i50 = 0; i50 < i49; i50++) {
            S0.t0 t0Var5 = ((S0.t0[]) nVar.f1416c)[i50];
            Map map = (Map) jVar.f6965A.get(i50);
            if (map != null && map.containsKey(t0Var5)) {
                Map map2 = (Map) jVar.f6965A.get(i50);
                if (map2 != null && map2.get(t0Var5) != null) {
                    throw new ClassCastException();
                }
                qVarArr[i50] = null;
            }
        }
        for (int i51 = 0; i51 < i33; i51++) {
            int i52 = ((int[]) nVar.f1415b)[i51];
            if (jVar.f6966B.get(i51) || jVar.f16848s.contains(Integer.valueOf(i52))) {
                qVarArr[i51] = null;
            }
        }
        i4.e eVar = pVar.f7009e;
        W0.d dVar2 = pVar.f7018b;
        AbstractC1506a.j(dVar2);
        eVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i53 = 0;
        while (i53 < qVarArr.length) {
            V0.q qVar4 = qVarArr[i53];
            if (qVar4 == null || qVar4.f7016b.length <= 1) {
                obj = obj2;
                arrayList.add(obj);
            } else {
                C1447H C8 = AbstractC1451L.C();
                C8.a(new V0.a(0L, 0L));
                arrayList.add(C8);
                obj = obj2;
            }
            i53++;
            obj2 = obj;
        }
        int length4 = qVarArr.length;
        long[][] jArr = new long[length4][];
        int i54 = 0;
        while (i54 < qVarArr.length) {
            V0.q qVar5 = qVarArr[i54];
            if (qVar5 == null) {
                jArr[i54] = new long[i30];
            } else {
                int[] iArr16 = qVar5.f7016b;
                jArr[i54] = new long[iArr16.length];
                for (int i55 = 0; i55 < iArr16.length; i55++) {
                    long j9 = qVar5.f7015a.f16807d[iArr16[i55]].f16968j;
                    long[] jArr2 = jArr[i54];
                    if (j9 == -1) {
                        j9 = 0;
                    }
                    jArr2[i55] = j9;
                }
                Arrays.sort(jArr[i54]);
            }
            i54++;
            i30 = 0;
        }
        int[] iArr17 = new int[length4];
        long[] jArr3 = new long[length4];
        for (int i56 = 0; i56 < length4; i56++) {
            long[] jArr4 = jArr[i56];
            jArr3[i56] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        V0.b.v(arrayList, jArr3);
        AbstractC1484t.d(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(x4.g0.f17550a);
        x4.e0 e0Var = new x4.e0();
        x4.f0 f0Var = new x4.f0(treeMap);
        f0Var.f17548f = e0Var;
        int i57 = 0;
        while (i57 < length4) {
            long[] jArr5 = jArr[i57];
            if (jArr5.length <= 1) {
                dVar = dVar2;
                i12 = length4;
                iArr2 = iArr17;
            } else {
                int length5 = jArr5.length;
                double[] dArr = new double[length5];
                dVar = dVar2;
                int i58 = 0;
                while (true) {
                    long[] jArr6 = jArr[i57];
                    i12 = length4;
                    double d4 = 0.0d;
                    if (i58 >= jArr6.length) {
                        break;
                    }
                    int[] iArr18 = iArr17;
                    long j10 = jArr6[i58];
                    if (j10 != -1) {
                        d4 = Math.log(j10);
                    }
                    dArr[i58] = d4;
                    i58++;
                    length4 = i12;
                    iArr17 = iArr18;
                }
                iArr2 = iArr17;
                int i59 = length5 - 1;
                double d7 = dArr[i59] - dArr[0];
                int i60 = 0;
                while (i60 < i59) {
                    double d9 = dArr[i60];
                    i60++;
                    Double valueOf = Double.valueOf(d7 == 0.0d ? 1.0d : (((d9 + dArr[i60]) * 0.5d) - dArr[0]) / d7);
                    double d10 = d7;
                    Integer valueOf2 = Integer.valueOf(i57);
                    Collection collection = (Collection) f0Var.f17574d.get(valueOf);
                    if (collection == null) {
                        Collection e9 = f0Var.e();
                        if (!e9.add(valueOf2)) {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                        f0Var.f17575e++;
                        f0Var.f17574d.put(valueOf, e9);
                    } else if (collection.add(valueOf2)) {
                        f0Var.f17575e++;
                        d7 = d10;
                    }
                    d7 = d10;
                }
            }
            i57++;
            length4 = i12;
            dVar2 = dVar;
            iArr17 = iArr2;
        }
        W0.d dVar3 = dVar2;
        int[] iArr19 = iArr17;
        Collection collection2 = f0Var.f17591b;
        if (collection2 == null) {
            collection2 = new C1480p(0, f0Var);
            f0Var.f17591b = collection2;
        }
        AbstractC1451L D8 = AbstractC1451L.D(collection2);
        for (int i61 = 0; i61 < D8.size(); i61++) {
            int intValue = ((Integer) D8.get(i61)).intValue();
            int i62 = iArr19[intValue] + 1;
            iArr19[intValue] = i62;
            jArr3[intValue] = jArr[intValue][i62];
            V0.b.v(arrayList, jArr3);
        }
        for (int i63 = 0; i63 < qVarArr.length; i63++) {
            if (arrayList.get(i63) != null) {
                jArr3[i63] = jArr3[i63] * 2;
            }
        }
        V0.b.v(arrayList, jArr3);
        C1447H C9 = AbstractC1451L.C();
        for (int i64 = 0; i64 < arrayList.size(); i64++) {
            C1447H c1447h = (C1447H) arrayList.get(i64);
            C9.a(c1447h == null ? x4.i0.f17552e : c1447h.f());
        }
        x4.i0 f10 = C9.f();
        V0.r[] rVarArr = new V0.r[qVarArr.length];
        for (int i65 = 0; i65 < qVarArr.length; i65++) {
            V0.q qVar6 = qVarArr[i65];
            if (qVar6 != null) {
                int[] iArr20 = qVar6.f7016b;
                if (iArr20.length != 0) {
                    if (iArr20.length == 1) {
                        bVar = new V0.s(qVar6.f7015a, new int[]{iArr20[0]});
                    } else {
                        long j11 = 25000;
                        bVar = new V0.b(qVar6.f7015a, iArr20, dVar3, PipesConfigBase.DEFAULT_MAX_FILES_PROCESSED_PER_PROCESS, j11, j11, (AbstractC1451L) f10.get(i65));
                    }
                    rVarArr[i65] = bVar;
                }
            }
        }
        v0[] v0VarArr = new v0[i33];
        for (int i66 = 0; i66 < i33; i66++) {
            v0VarArr[i66] = (jVar.f6966B.get(i66) || jVar.f16848s.contains(Integer.valueOf(((int[]) nVar.f1415b)[i66])) || (((int[]) nVar.f1415b)[i66] != -2 && rVarArr[i66] == null)) ? null : v0.f1025c;
        }
        if (jVar.f16844o.f16812a != 0) {
            int i67 = 0;
            int i68 = -1;
            int i69 = 0;
            while (true) {
                if (i69 < nVar.f1414a) {
                    int i70 = ((int[]) nVar.f1415b)[i69];
                    V0.r rVar = rVarArr[i69];
                    int i71 = 1;
                    if (i70 != 1 && rVar != null) {
                        break;
                    }
                    if (i70 == 1 && rVar != null && rVar.length() == 1) {
                        i71 = 1;
                        if (V0.p.h(jVar, iArr15[i69][((S0.t0[]) nVar.f1416c)[i69].b(rVar.h())][rVar.f(0)], rVar.j())) {
                            i67++;
                            i68 = i69;
                        }
                    }
                    i69 += i71;
                } else if (i67 == 1) {
                    int i72 = jVar.f16844o.f16813b ? 1 : 2;
                    v0 v0Var = v0VarArr[i68];
                    v0VarArr[i68] = new v0(i72, v0Var != null && v0Var.f1027b);
                }
            }
        }
        Pair create = Pair.create(v0VarArr, rVarArr);
        V0.r[] rVarArr2 = (V0.r[]) create.second;
        List[] listArr = new List[rVarArr2.length];
        for (int i73 = 0; i73 < rVarArr2.length; i73++) {
            V0.r rVar2 = rVarArr2[i73];
            if (rVar2 != null) {
                i0Var = AbstractC1451L.H(rVar2);
            } else {
                C1448I c1448i = AbstractC1451L.f17499b;
                i0Var = x4.i0.f17552e;
            }
            listArr[i73] = i0Var;
        }
        C1447H c1447h2 = new C1447H(4);
        for (int i74 = 0; i74 < nVar.f1414a; i74++) {
            S0.t0[] t0VarArr6 = (S0.t0[]) nVar.f1416c;
            S0.t0 t0Var6 = t0VarArr6[i74];
            List list = listArr[i74];
            int i75 = 0;
            while (i75 < t0Var6.f6166a) {
                C1353P a6 = t0Var6.a(i75);
                int i76 = t0VarArr6[i74].a(i75).f16804a;
                int[] iArr21 = new int[i76];
                int i77 = 0;
                int i78 = 0;
                while (i77 < i76) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) nVar.f1418e)[i74][i75][i77] & 7) == 4) {
                        iArr21[i78] = i77;
                        i78++;
                    }
                    i77++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr21, i78);
                int i79 = 16;
                S0.t0[] t0VarArr7 = t0VarArr6;
                String str4 = null;
                int i80 = 0;
                boolean z12 = false;
                int i81 = 0;
                while (i80 < copyOf.length) {
                    String str5 = t0VarArr7[i74].a(i75).f16807d[copyOf[i80]].f16970n;
                    int i82 = i81 + 1;
                    if (i81 == 0) {
                        str4 = str5;
                    } else {
                        z12 = (!Objects.equals(str4, str5)) | z12;
                    }
                    i79 = Math.min(i79, ((int[][][]) nVar.f1418e)[i74][i75][i80] & 24);
                    i80++;
                    i81 = i82;
                }
                if (z12) {
                    i79 = Math.min(i79, ((int[]) nVar.f1417d)[i74]);
                }
                boolean z13 = i79 != 0;
                int i83 = a6.f16804a;
                int[] iArr22 = new int[i83];
                boolean[] zArr = new boolean[i83];
                for (int i84 = 0; i84 < a6.f16804a; i84++) {
                    iArr22[i84] = ((int[][][]) nVar.f1418e)[i74][i75][i84] & 7;
                    int i85 = 0;
                    while (true) {
                        if (i85 >= list.size()) {
                            z11 = false;
                            break;
                        }
                        V0.r rVar3 = (V0.r) list.get(i85);
                        if (rVar3.h().equals(a6) && rVar3.u(i84) != -1) {
                            z11 = true;
                            break;
                        }
                        i85++;
                    }
                    zArr[i84] = z11;
                }
                c1447h2.a(new v0.V(a6, z13, iArr22, zArr));
                i75++;
                listArr = listArr3;
                t0VarArr6 = t0VarArr7;
            }
        }
        int i86 = 0;
        while (true) {
            S0.t0 t0Var7 = (S0.t0) nVar.f1419f;
            if (i86 >= t0Var7.f6166a) {
                break;
            }
            C1353P a9 = t0Var7.a(i86);
            int[] iArr23 = new int[a9.f16804a];
            Arrays.fill(iArr23, 0);
            c1447h2.a(new v0.V(a9, false, iArr23, new boolean[a9.f16804a]));
            i86++;
        }
        V0.u uVar = new V0.u((v0[]) create.first, (V0.r[]) create.second, new v0.W(c1447h2.f()), nVar);
        for (int i87 = 0; i87 < uVar.f7019a; i87++) {
            if (uVar.b(i87)) {
                if (uVar.f7021c[i87] == null && this.f800j[i87].g() != -2) {
                    z10 = false;
                    AbstractC1506a.i(z10);
                }
                z10 = true;
                AbstractC1506a.i(z10);
            } else {
                AbstractC1506a.i(uVar.f7021c[i87] == null);
            }
        }
        for (V0.r rVar4 : uVar.f7021c) {
            if (rVar4 != null) {
                rVar4.n(f9);
                rVar4.a(z8);
            }
        }
        return uVar;
    }

    public final void k() {
        Object obj = this.f791a;
        if (obj instanceof C0254d) {
            long j9 = this.f797g.f811d;
            if (j9 == -9223372036854775807L) {
                j9 = Long.MIN_VALUE;
            }
            C0254d c0254d = (C0254d) obj;
            c0254d.f6033e = 0L;
            c0254d.f6034f = j9;
        }
    }
}
