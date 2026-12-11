package C0;

/* loaded from: classes.dex */
public final class S extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public kotlin.jvm.internal.t f564S;

    /* renamed from: T, reason: collision with root package name */
    public int f565T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f566U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.t f567V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ T f568W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f569X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ boolean f570Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(kotlin.jvm.internal.t tVar, T t3, Object obj, boolean z2, I4.f fVar) {
        super(2, fVar);
        this.f567V = tVar;
        this.f568W = t3;
        this.f569X = obj;
        this.f570Y = z2;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        S s6 = new S(this.f567V, this.f568W, this.f569X, this.f570Y, fVar);
        s6.f566U = obj;
        return s6;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((S) create((C0045d0) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
    
        if (r6.b(r3, r7) == r0) goto L16;
     */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r7.f565T
            kotlin.jvm.internal.t r2 = r7.f567V
            java.lang.Object r3 = r7.f569X
            C0.T r4 = r7.f568W
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L28
            if (r1 == r6) goto L1e
            if (r1 != r5) goto L16
            X2.AbstractC0323t.b(r8)
            goto L59
        L16:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1e:
            kotlin.jvm.internal.t r1 = r7.f564S
            java.lang.Object r6 = r7.f566U
            C0.d0 r6 = (C0.C0045d0) r6
            X2.AbstractC0323t.b(r8)
            goto L43
        L28:
            X2.AbstractC0323t.b(r8)
            java.lang.Object r8 = r7.f566U
            C0.d0 r8 = (C0.C0045d0) r8
            C0.f0 r1 = r4.g()
            r7.f566U = r8
            r7.f564S = r2
            r7.f565T = r6
            java.lang.Object r1 = r1.d(r7)
            if (r1 != r0) goto L40
            goto L58
        L40:
            r6 = r8
            r8 = r1
            r1 = r2
        L43:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.f10557S = r8
            r8 = 0
            r7.f566U = r8
            r7.f564S = r8
            r7.f565T = r5
            java.lang.Object r8 = r6.b(r3, r7)
            if (r8 != r0) goto L59
        L58:
            return r0
        L59:
            boolean r8 = r7.f570Y
            if (r8 == 0) goto L71
            J3.c r8 = r4.f578h
            C0.e r0 = new C0.e
            if (r3 == 0) goto L68
            int r1 = r3.hashCode()
            goto L69
        L68:
            r1 = 0
        L69:
            int r2 = r2.f10557S
            r0.<init>(r3, r1, r2)
            r8.H(r0)
        L71:
            F4.p r8 = F4.p.f1660a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.S.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
