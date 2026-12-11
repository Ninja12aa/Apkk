package C0;

/* loaded from: classes.dex */
public final class I extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public Object f531S;

    /* renamed from: T, reason: collision with root package name */
    public int f532T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ boolean f533U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f534V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ int f535W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(T t3, int i5, I4.f fVar) {
        super(2, fVar);
        this.f534V = t3;
        this.f535W = i5;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        I i5 = new I(this.f534V, this.f535W, fVar);
        i5.f533U = ((Boolean) obj).booleanValue();
        return i5;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((I) create(bool, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x002f, code lost:
    
        if (r7 == r0) goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0055  */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            J4.a r0 = J4.a.f2168S
            int r1 = r6.f532T
            C0.T r2 = r6.f534V
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            java.lang.Object r0 = r6.f531S
            X2.AbstractC0323t.b(r7)
            goto L45
        L14:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1c:
            boolean r1 = r6.f533U
            X2.AbstractC0323t.b(r7)
            goto L32
        L22:
            X2.AbstractC0323t.b(r7)
            boolean r1 = r6.f533U
            r6.f533U = r1
            r6.f532T = r4
            java.lang.Object r7 = r2.i(r6)
            if (r7 != r0) goto L32
            goto L42
        L32:
            if (r1 == 0) goto L4c
            C0.f0 r1 = r2.g()
            r6.f531S = r7
            r6.f532T = r3
            java.lang.Object r1 = r1.a(r6)
            if (r1 != r0) goto L43
        L42:
            return r0
        L43:
            r0 = r7
            r7 = r1
        L45:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto L51
        L4c:
            int r0 = r6.f535W
            r5 = r0
            r0 = r7
            r7 = r5
        L51:
            C0.e r1 = new C0.e
            if (r0 == 0) goto L5a
            int r2 = r0.hashCode()
            goto L5b
        L5a:
            r2 = 0
        L5b:
            r1.<init>(r0, r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.I.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
