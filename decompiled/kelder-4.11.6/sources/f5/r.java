package f5;

import C0.C0061s;

/* loaded from: classes.dex */
public final class r implements f {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8888S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final Object f8889T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f8890U;

    /* renamed from: V, reason: collision with root package name */
    public final K4.h f8891V;

    public r(kotlin.jvm.internal.s sVar, f fVar, C0061s c0061s) {
        this.f8889T = sVar;
        this.f8890U = fVar;
        this.f8891V = c0061s;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    @Override // f5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, I4.f r9) {
        /*
            r7 = this;
            int r0 = r7.f8888S
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r7.f8889T
            I4.k r0 = (I4.k) r0
            java.lang.Object r1 = r7.f8890U
            K4.h r2 = r7.f8891V
            g5.n r2 = (g5.n) r2
            java.lang.Object r8 = g5.h.b(r0, r8, r1, r2, r9)
            J4.a r9 = J4.a.f2168S
            if (r8 != r9) goto L18
            goto L1a
        L18:
            F4.p r8 = F4.p.f1660a
        L1a:
            return r8
        L1b:
            boolean r0 = r9 instanceof f5.q
            if (r0 == 0) goto L2e
            r0 = r9
            f5.q r0 = (f5.q) r0
            int r1 = r0.f8887W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L2e
            int r1 = r1 - r2
            r0.f8887W = r1
            goto L33
        L2e:
            f5.q r0 = new f5.q
            r0.<init>(r7, r9)
        L33:
            java.lang.Object r9 = r0.f8885U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8887W
            F4.p r3 = F4.p.f1660a
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L5b
            if (r2 == r6) goto L46
            if (r2 == r5) goto L53
            if (r2 != r4) goto L4b
        L46:
            X2.AbstractC0323t.b(r9)
        L49:
            r1 = r3
            goto La4
        L4b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L53:
            java.lang.Object r8 = r0.f8884T
            f5.r r2 = r0.f8883S
            X2.AbstractC0323t.b(r9)
            goto L85
        L5b:
            X2.AbstractC0323t.b(r9)
            java.lang.Object r9 = r7.f8889T
            kotlin.jvm.internal.s r9 = (kotlin.jvm.internal.s) r9
            boolean r9 = r9.f10556S
            if (r9 == 0) goto L73
            r0.f8887W = r6
            java.lang.Object r9 = r7.f8890U
            f5.f r9 = (f5.f) r9
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L49
            goto La4
        L73:
            r0.f8883S = r7
            r0.f8884T = r8
            r0.f8887W = r5
            K4.h r9 = r7.f8891V
            C0.s r9 = (C0.C0061s) r9
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L84
            goto La4
        L84:
            r2 = r7
        L85:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L49
            java.lang.Object r9 = r2.f8889T
            kotlin.jvm.internal.s r9 = (kotlin.jvm.internal.s) r9
            r9.f10556S = r6
            r9 = 0
            r0.f8883S = r9
            r0.f8884T = r9
            r0.f8887W = r4
            java.lang.Object r9 = r2.f8890U
            f5.f r9 = (f5.f) r9
            java.lang.Object r8 = r9.emit(r8, r0)
            if (r8 != r1) goto L49
        La4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.r.emit(java.lang.Object, I4.f):java.lang.Object");
    }

    public r(f fVar, I4.k kVar) {
        this.f8889T = kVar;
        this.f8890U = h5.b.m(kVar);
        this.f8891V = new g5.n(fVar, null);
    }
}
