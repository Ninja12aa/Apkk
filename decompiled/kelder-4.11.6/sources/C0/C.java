package C0;

import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class C extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f496S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ T f497T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(T t3, I4.f fVar) {
        super(2, fVar);
        this.f497T = t3;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new C(this.f497T, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((C) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if (r9 == r0) goto L23;
     */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r8.f496S
            F4.p r2 = F4.p.f1660a
            C0.T r3 = r8.f497T
            r4 = 1
            r5 = 2
            if (r1 == 0) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r5) goto L14
            X2.AbstractC0323t.b(r9)
            return r2
        L14:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            X2.AbstractC0323t.b(r9)
            goto L36
        L20:
            X2.AbstractC0323t.b(r9)
            r8.f496S = r4
            C0.o r9 = r3.f579i
            java.lang.Object r9 = r9.f701T
            c5.n r9 = (c5.C0760n) r9
            java.lang.Object r9 = r9.T(r8)
            if (r9 != r0) goto L32
            goto L33
        L32:
            r9 = r2
        L33:
            if (r9 != r0) goto L36
            goto L63
        L36:
            C0.f0 r9 = r3.g()
            f5.e r9 = r9.c()
            e5.a r1 = e5.a.f8748T
            boolean r6 = r9 instanceof g5.f
            r7 = 0
            if (r6 == 0) goto L4d
            g5.f r9 = (g5.f) r9
            r6 = 0
            f5.e r9 = g5.h.a(r9, r6, r7, r1, r4)
            goto L55
        L4d:
            f5.d r4 = new f5.d
            I4.l r6 = I4.l.f2130S
            r4.<init>(r9, r6, r7, r1)
            r9 = r4
        L55:
            C0.v r1 = new C0.v
            r4 = 1
            r1.<init>(r4, r3)
            r8.f496S = r5
            java.lang.Object r9 = r9.collect(r1, r8)
            if (r9 != r0) goto L64
        L63:
            return r0
        L64:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
