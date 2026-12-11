package f5;

/* renamed from: f5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1327c extends C1328d {

    /* renamed from: X, reason: collision with root package name */
    public final K4.h f8837X;

    /* JADX WARN: Multi-variable type inference failed */
    public C1327c(R4.p pVar, I4.k kVar, int i5, e5.a aVar) {
        super(pVar, kVar, i5, aVar);
        this.f8837X = (K4.h) pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // f5.C1328d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(e5.r r5, I4.f r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof f5.C1326b
            if (r0 == 0) goto L13
            r0 = r6
            f5.b r0 = (f5.C1326b) r0
            int r1 = r0.f8836V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8836V = r1
            goto L1a
        L13:
            f5.b r0 = new f5.b
            K4.c r6 = (K4.c) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.f8834T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8836V
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            e5.r r5 = r0.f8833S
            X2.AbstractC0323t.b(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            X2.AbstractC0323t.b(r6)
            r0.f8833S = r5
            r0.f8836V = r3
            java.lang.Object r6 = super.c(r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            e5.q r5 = (e5.q) r5
            e5.c r5 = r5.f8800V
            boolean r5 = r5.s()
            if (r5 == 0) goto L4e
            F4.p r5 = F4.p.f1660a
            return r5
        L4e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C1327c.c(e5.r, I4.f):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [K4.h, R4.p] */
    @Override // f5.C1328d
    public final C1328d d(I4.k kVar, int i5, e5.a aVar) {
        return new C1327c(this.f8837X, kVar, i5, aVar);
    }
}
