package C0;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class J extends K4.h implements R4.l {

    /* renamed from: S, reason: collision with root package name */
    public Serializable f536S;

    /* renamed from: T, reason: collision with root package name */
    public int f537T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.u f538U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ T f539V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.t f540W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(kotlin.jvm.internal.u uVar, T t3, kotlin.jvm.internal.t tVar, I4.f fVar) {
        super(1, fVar);
        this.f538U = uVar;
        this.f539V = t3;
        this.f540W = tVar;
    }

    @Override // K4.a
    public final I4.f create(I4.f fVar) {
        return new J(this.f538U, this.f539V, this.f540W, fVar);
    }

    @Override // R4.l
    public final Object invoke(Object obj) {
        return ((J) create((I4.f) obj)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r9 != r0) goto L30;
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
            int r1 = r8.f537T
            kotlin.jvm.internal.t r2 = r8.f540W
            kotlin.jvm.internal.u r3 = r8.f538U
            r4 = 3
            r5 = 2
            C0.T r6 = r8.f539V
            r7 = 1
            if (r1 == 0) goto L36
            if (r1 == r7) goto L2e
            if (r1 == r5) goto L26
            if (r1 != r4) goto L1e
            java.io.Serializable r0 = r8.f536S
            r2 = r0
            kotlin.jvm.internal.t r2 = (kotlin.jvm.internal.t) r2
            X2.AbstractC0323t.b(r9)
            goto L6d
        L1e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L26:
            java.io.Serializable r1 = r8.f536S
            kotlin.jvm.internal.t r1 = (kotlin.jvm.internal.t) r1
            X2.AbstractC0323t.b(r9)     // Catch: C0.C0042c -> L60
            goto L57
        L2e:
            java.io.Serializable r1 = r8.f536S
            kotlin.jvm.internal.u r1 = (kotlin.jvm.internal.u) r1
            X2.AbstractC0323t.b(r9)     // Catch: C0.C0042c -> L60
            goto L45
        L36:
            X2.AbstractC0323t.b(r9)
            r8.f536S = r3     // Catch: C0.C0042c -> L60
            r8.f537T = r7     // Catch: C0.C0042c -> L60
            java.lang.Object r9 = r6.i(r8)     // Catch: C0.C0042c -> L60
            if (r9 != r0) goto L44
            goto L6c
        L44:
            r1 = r3
        L45:
            r1.f10558S = r9     // Catch: C0.C0042c -> L60
            C0.f0 r9 = r6.g()     // Catch: C0.C0042c -> L60
            r8.f536S = r2     // Catch: C0.C0042c -> L60
            r8.f537T = r5     // Catch: C0.C0042c -> L60
            java.lang.Object r9 = r9.a(r8)     // Catch: C0.C0042c -> L60
            if (r9 != r0) goto L56
            goto L6c
        L56:
            r1 = r2
        L57:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: C0.C0042c -> L60
            int r9 = r9.intValue()     // Catch: C0.C0042c -> L60
            r1.f10557S = r9     // Catch: C0.C0042c -> L60
            goto L75
        L60:
            java.lang.Object r9 = r3.f10558S
            r8.f536S = r2
            r8.f537T = r4
            java.lang.Object r9 = r6.j(r9, r7, r8)
            if (r9 != r0) goto L6d
        L6c:
            return r0
        L6d:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r2.f10557S = r9
        L75:
            F4.p r9 = F4.p.f1660a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.J.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
