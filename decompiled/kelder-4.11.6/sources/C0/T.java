package C0;

import X2.AbstractC0269j4;
import X2.AbstractC0317s;
import c5.AbstractC0767v;
import c5.C0760n;
import c5.C0764s;
import c5.C0770y;
import c5.InterfaceC0765t;
import f5.InterfaceC1329e;
import java.util.List;

/* loaded from: classes.dex */
public final class T implements InterfaceC0053j {

    /* renamed from: a, reason: collision with root package name */
    public final Y f571a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0044d f572b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0765t f573c;

    /* renamed from: f, reason: collision with root package name */
    public int f576f;

    /* renamed from: g, reason: collision with root package name */
    public C0770y f577g;

    /* renamed from: i, reason: collision with root package name */
    public final C0058o f579i;
    public final F4.l j;

    /* renamed from: k, reason: collision with root package name */
    public final F4.l f580k;

    /* renamed from: l, reason: collision with root package name */
    public final C0058o f581l;

    /* renamed from: d, reason: collision with root package name */
    public final C0065w f574d = new C0065w(new C0066x(this, null));

    /* renamed from: e, reason: collision with root package name */
    public final k5.d f575e = new k5.d();

    /* renamed from: h, reason: collision with root package name */
    public final J3.c f578h = new J3.c(13);

    public T(Y y6, List list, InterfaceC0044d interfaceC0044d, InterfaceC0765t interfaceC0765t) {
        this.f571a = y6;
        this.f572b = interfaceC0044d;
        this.f573c = interfaceC0765t;
        C0058o c0058o = new C0058o();
        c0058o.f703V = this;
        c0058o.f700S = new k5.d();
        C0760n c0760n = new C0760n(true);
        c0760n.E(null);
        c0058o.f701T = c0760n;
        c0058o.f702U = G4.k.t(list);
        this.f579i = c0058o;
        this.j = AbstractC0317s.b(new C0059p(this, 1));
        this.f580k = AbstractC0317s.b(new C0059p(this, 0));
        O o6 = new O(0, this);
        P p6 = new P(this, null);
        C0058o c0058o2 = new C0058o();
        c0058o2.f700S = interfaceC0765t;
        c0058o2.f701T = p6;
        c0058o2.f702U = AbstractC0269j4.a(Integer.MAX_VALUE, null, 6);
        c0058o2.f703V = new J3.c(12);
        c5.U u3 = (c5.U) interfaceC0765t.d().f(C0764s.f6636T);
        if (u3 != null) {
            u3.u(new p0(1, o6, c0058o2));
        }
        this.f581l = c0058o2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053 A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:12:0x004b, B:14:0x0053, B:16:0x0057, B:17:0x005a), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(C0.T r4, K4.c r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof C0.C0067y
            if (r0 == 0) goto L16
            r0 = r5
            C0.y r0 = (C0.C0067y) r0
            int r1 = r0.f757W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f757W = r1
            goto L1b
        L16:
            C0.y r0 = new C0.y
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f755U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f757W
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            k5.d r4 = r0.f754T
            C0.T r0 = r0.f753S
            X2.AbstractC0323t.b(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            X2.AbstractC0323t.b(r5)
            r0.f753S = r4
            k5.d r5 = r4.f575e
            r0.f754T = r5
            r0.f757W = r3
            java.lang.Object r0 = r5.d(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = 0
            int r1 = r4.f576f     // Catch: java.lang.Throwable -> L5d
            int r1 = r1 + (-1)
            r4.f576f = r1     // Catch: java.lang.Throwable -> L5d
            if (r1 != 0) goto L5f
            c5.y r1 = r4.f577g     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L5a
            r1.c(r0)     // Catch: java.lang.Throwable -> L5d
        L5a:
            r4.f577g = r0     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r4 = move-exception
            goto L65
        L5f:
            r5.f(r0)
            F4.p r4 = F4.p.f1660a
            return r4
        L65:
            r5.f(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.b(C0.T, K4.c):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|(7:55|(1:(1:(1:59)(2:61|62))(3:63|64|65))(1:66)|60|17|(1:19)(1:23)|20|21)(5:8|9|10|(3:12|13|14)(3:30|(1:32)(1:53)|(2:34|(2:36|(1:38))(2:45|46))(2:47|(2:49|50)(2:51|52)))|24)|39|40|41))|68|6|(0)(0)|39|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0079, code lost:
    
        if (r9 == r1) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00bd, code lost:
    
        if (r9 != r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c0, code lost:
    
        r9 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
    /* JADX WARN: Type inference failed for: r2v3, types: [K4.h, R4.p] */
    /* JADX WARN: Type inference failed for: r2v9, types: [K4.h, R4.p] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(C0.T r9, C0.g0 r10, K4.c r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.c(C0.T, C0.g0, K4.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052 A[Catch: all -> 0x0060, TRY_LEAVE, TryCatch #0 {all -> 0x0060, blocks: (B:12:0x004b, B:14:0x0052), top: B:11:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(C0.T r4, K4.c r5) {
        /*
            r4.getClass()
            boolean r0 = r5 instanceof C0.B
            if (r0 == 0) goto L16
            r0 = r5
            C0.B r0 = (C0.B) r0
            int r1 = r0.f494W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f494W = r1
            goto L1b
        L16:
            C0.B r0 = new C0.B
            r0.<init>(r4, r5)
        L1b:
            java.lang.Object r5 = r0.f492U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f494W
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            k5.d r4 = r0.f491T
            C0.T r0 = r0.f490S
            X2.AbstractC0323t.b(r5)
            r5 = r4
            r4 = r0
            goto L4a
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            X2.AbstractC0323t.b(r5)
            r0.f490S = r4
            k5.d r5 = r4.f575e
            r0.f491T = r5
            r0.f494W = r3
            java.lang.Object r0 = r5.d(r0)
            if (r0 != r1) goto L4a
            return r1
        L4a:
            r0 = 0
            int r1 = r4.f576f     // Catch: java.lang.Throwable -> L60
            int r1 = r1 + r3
            r4.f576f = r1     // Catch: java.lang.Throwable -> L60
            if (r1 != r3) goto L62
            c5.t r1 = r4.f573c     // Catch: java.lang.Throwable -> L60
            C0.C r2 = new C0.C     // Catch: java.lang.Throwable -> L60
            r2.<init>(r4, r0)     // Catch: java.lang.Throwable -> L60
            c5.y r1 = c5.AbstractC0767v.k(r1, r2)     // Catch: java.lang.Throwable -> L60
            r4.f577g = r1     // Catch: java.lang.Throwable -> L60
            goto L62
        L60:
            r4 = move-exception
            goto L68
        L62:
            r5.f(r0)
            F4.p r4 = F4.p.f1660a
            return r4
        L68:
            r5.f(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.d(C0.T, K4.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(C0.T r8, boolean r9, I4.f r10) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.e(C0.T, boolean, I4.f):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|72|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0062, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:32:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:32:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2 A[Catch: c -> 0x0062, TryCatch #0 {c -> 0x0062, blocks: (B:36:0x005d, B:37:0x0101, B:40:0x006b, B:41:0x00e3, B:56:0x0088, B:58:0x00a2, B:59:0x00a8, B:65:0x0091, B:68:0x00d0), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(C0.T r9, boolean r10, K4.c r11) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.f(C0.T, boolean, K4.c):java.lang.Object");
    }

    @Override // C0.InterfaceC0053j
    public final Object a(R4.p pVar, I4.f fVar) {
        F0 f02 = (F0) fVar.getContext().f(E0.f511S);
        if (f02 != null) {
            f02.b(this);
        }
        return AbstractC0767v.s(new F0(f02, this), new N(this, pVar, null), fVar);
    }

    public final InterfaceC0049f0 g() {
        return (InterfaceC0049f0) this.f580k.getValue();
    }

    @Override // C0.InterfaceC0053j
    public final InterfaceC1329e getData() {
        return this.f574d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0063, code lost:
    
        if (r4.w(r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(K4.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof C0.D
            if (r0 == 0) goto L13
            r0 = r6
            C0.D r0 = (C0.D) r0
            int r1 = r0.f503W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f503W = r1
            goto L18
        L13:
            C0.D r0 = new C0.D
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f501U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f503W
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            int r1 = r0.f500T
            C0.T r0 = r0.f499S
            X2.AbstractC0323t.b(r6)     // Catch: java.lang.Throwable -> L2e
            goto L66
        L2e:
            r6 = move-exception
            goto L6f
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L38:
            C0.T r2 = r0.f499S
            X2.AbstractC0323t.b(r6)
            goto L51
        L3e:
            X2.AbstractC0323t.b(r6)
            C0.f0 r6 = r5.g()
            r0.f499S = r5
            r0.f503W = r4
            java.lang.Object r6 = r6.a(r0)
            if (r6 != r1) goto L50
            goto L65
        L50:
            r2 = r5
        L51:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            C0.o r4 = r2.f579i     // Catch: java.lang.Throwable -> L6d
            r0.f499S = r2     // Catch: java.lang.Throwable -> L6d
            r0.f500T = r6     // Catch: java.lang.Throwable -> L6d
            r0.f503W = r3     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r6 = r4.w(r0)     // Catch: java.lang.Throwable -> L6d
            if (r6 != r1) goto L66
        L65:
            return r1
        L66:
            F4.p r6 = F4.p.f1660a
            return r6
        L69:
            r1 = r6
            r6 = r0
            r0 = r2
            goto L6f
        L6d:
            r0 = move-exception
            goto L69
        L6f:
            J3.c r0 = r0.f578h
            C0.s0 r2 = new C0.s0
            r2.<init>(r1, r6)
            r0.H(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.h(K4.c):java.lang.Object");
    }

    public final Object i(K4.c cVar) {
        return ((C0041b0) this.j.getValue()).a(new C0062t(3, (I4.f) null), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.Object r11, boolean r12, K4.c r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof C0.Q
            if (r0 == 0) goto L13
            r0 = r13
            C0.Q r0 = (C0.Q) r0
            int r1 = r0.f563V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f563V = r1
            goto L18
        L13:
            C0.Q r0 = new C0.Q
            r0.<init>(r10, r13)
        L18:
            java.lang.Object r13 = r0.f561T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f563V
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.jvm.internal.t r11 = r0.f560S
            X2.AbstractC0323t.b(r13)
            goto L56
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            X2.AbstractC0323t.b(r13)
            kotlin.jvm.internal.t r5 = new kotlin.jvm.internal.t
            r5.<init>()
            F4.l r13 = r10.j
            java.lang.Object r13 = r13.getValue()
            C0.b0 r13 = (C0.C0041b0) r13
            C0.S r4 = new C0.S
            r9 = 0
            r6 = r10
            r7 = r11
            r8 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r0.f560S = r5
            r0.f563V = r3
            java.lang.Object r11 = r13.b(r4, r0)
            if (r11 != r1) goto L55
            return r1
        L55:
            r11 = r5
        L56:
            int r11 = r11.f10557S
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.T.j(java.lang.Object, boolean, K4.c):java.lang.Object");
    }
}
