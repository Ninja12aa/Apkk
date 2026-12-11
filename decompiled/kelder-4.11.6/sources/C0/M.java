package C0;

/* loaded from: classes.dex */
public final class M extends K4.h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public Object f546S;

    /* renamed from: T, reason: collision with root package name */
    public int f547T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ T f548U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ I4.k f549V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ K4.h f550W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public M(T t3, I4.k kVar, R4.p pVar, I4.f fVar) {
        super(1, fVar);
        this.f548U = t3;
        this.f549V = kVar;
        this.f550W = (K4.h) pVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K4.h, R4.p] */
    @Override // K4.a
    public final I4.f create(I4.f fVar) {
        return new M(this.f548U, this.f549V, this.f550W, fVar);
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        return ((M) create((I4.f) obj)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0034, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r6v0, types: [K4.h, R4.p] */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r8.f547T
            C0.T r2 = r8.f548U
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2b
            if (r1 == r5) goto L27
            if (r1 == r4) goto L1f
            if (r1 != r3) goto L17
            java.lang.Object r0 = r8.f546S
            X2.AbstractC0323t.b(r9)
            return r0
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.f546S
            C0.e r1 = (C0.C0046e) r1
            X2.AbstractC0323t.b(r9)
            goto L4f
        L27:
            X2.AbstractC0323t.b(r9)
            goto L37
        L2b:
            X2.AbstractC0323t.b(r9)
            r8.f547T = r5
            java.lang.Object r9 = C0.T.f(r2, r5, r8)
            if (r9 != r0) goto L37
            goto L6f
        L37:
            r1 = r9
            C0.e r1 = (C0.C0046e) r1
            C0.L r9 = new C0.L
            K4.h r6 = r8.f550W
            r7 = 0
            r9.<init>(r6, r1, r7)
            r8.f546S = r1
            r8.f547T = r4
            I4.k r4 = r8.f549V
            java.lang.Object r9 = c5.AbstractC0767v.s(r4, r9, r8)
            if (r9 != r0) goto L4f
            goto L6f
        L4f:
            java.lang.Object r4 = r1.f622b
            if (r4 == 0) goto L58
            int r4 = r4.hashCode()
            goto L59
        L58:
            r4 = 0
        L59:
            int r6 = r1.f623c
            if (r4 != r6) goto L71
            java.lang.Object r1 = r1.f622b
            boolean r1 = kotlin.jvm.internal.l.a(r1, r9)
            if (r1 != 0) goto L70
            r8.f546S = r9
            r8.f547T = r3
            java.lang.Object r1 = r2.j(r9, r5, r8)
            if (r1 != r0) goto L70
        L6f:
            return r0
        L70:
            return r9
        L71:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.M.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
