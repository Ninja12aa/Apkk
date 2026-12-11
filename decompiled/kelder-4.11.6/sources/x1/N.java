package x1;

import B.v0;
import c5.InterfaceC0765t;

/* loaded from: classes.dex */
public final class N extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public int f12454S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ O f12455T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ v0 f12456U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(O o6, v0 v0Var, I4.f fVar) {
        super(2, fVar);
        this.f12455T = o6;
        this.f12456U = v0Var;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        return new N(this.f12455T, this.f12456U, fVar);
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((N) create((InterfaceC0765t) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        if (c5.AbstractC0767v.c(r5, r11) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (c5.AbstractC0767v.c(r5, r11) == r0) goto L23;
     */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r11.f12454S
            x1.O r2 = r11.f12455T
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto L17
            if (r1 != r3) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L17:
            X2.AbstractC0323t.b(r12)
            goto L68
        L1b:
            X2.AbstractC0323t.b(r12)
            java.lang.Double r12 = r2.f12462f
            if (r12 == 0) goto L68
            double r5 = r12.doubleValue()
            java.lang.Long r12 = r2.f12463g
            r1 = 1000(0x3e8, float:1.401E-42)
            if (r12 != 0) goto L49
            double r7 = (double) r1
            double r7 = r7 / r5
            boolean r12 = java.lang.Double.isNaN(r7)
            if (r12 != 0) goto L41
            long r5 = java.lang.Math.round(r7)
            r11.f12454S = r4
            java.lang.Object r12 = c5.AbstractC0767v.c(r5, r11)
            if (r12 != r0) goto L68
            goto L67
        L41:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot round NaN value."
            r12.<init>(r0)
            throw r12
        L49:
            double r7 = (double) r1
            double r7 = r7 / r5
            int r12 = X2.AbstractC0220b3.a(r7)
            long r5 = (long) r12
            long r7 = java.lang.System.currentTimeMillis()
            java.lang.Long r12 = r2.f12463g
            kotlin.jvm.internal.l.c(r12)
            long r9 = r12.longValue()
            long r7 = r7 - r9
            long r5 = r5 - r7
            r11.f12454S = r3
            java.lang.Object r12 = c5.AbstractC0767v.c(r5, r11)
            if (r12 != r0) goto L68
        L67:
            return r0
        L68:
            J3.c r12 = r2.f12464h
            java.lang.Object r12 = r12.f2167T
            B1.a r12 = (B1.a) r12
            r12.acquireSharedInterruptibly(r4)
            B.v0 r12 = r11.f12456U
            r12.close()
            F4.p r12 = F4.p.f1660a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.N.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
