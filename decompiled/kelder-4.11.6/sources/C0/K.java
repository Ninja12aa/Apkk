package C0;

import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class K extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f541S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T f542T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(T t3, I4.f fVar) {
        super(2, fVar);
        this.f542T = t3;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new K(this.f542T, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((K) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r6 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0046, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r4.h(r5) == r0) goto L22;
     */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r5.f541S
            r2 = 2
            r3 = 1
            C0.T r4 = r5.f542T
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            X2.AbstractC0323t.b(r6)
            goto L47
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            X2.AbstractC0323t.b(r6)     // Catch: java.lang.Throwable -> L1e
            goto L3d
        L1e:
            r6 = move-exception
            goto L4a
        L20:
            X2.AbstractC0323t.b(r6)
            J3.c r6 = r4.f578h
            C0.B0 r6 = r6.z()
            boolean r6 = r6 instanceof C0.C0047e0
            if (r6 == 0) goto L34
            J3.c r6 = r4.f578h
            C0.B0 r6 = r6.z()
            return r6
        L34:
            r5.f541S = r3     // Catch: java.lang.Throwable -> L1e
            java.lang.Object r6 = r4.h(r5)     // Catch: java.lang.Throwable -> L1e
            if (r6 != r0) goto L3d
            goto L46
        L3d:
            r5.f541S = r2
            r6 = 0
            java.lang.Object r6 = C0.T.e(r4, r6, r5)
            if (r6 != r0) goto L47
        L46:
            return r0
        L47:
            C0.B0 r6 = (C0.B0) r6
            return r6
        L4a:
            C0.s0 r0 = new C0.s0
            r1 = -1
            r0.<init>(r1, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.K.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
