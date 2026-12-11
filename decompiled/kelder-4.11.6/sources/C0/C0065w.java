package C0;

import f5.InterfaceC1329e;

/* renamed from: C0.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0065w implements InterfaceC1329e {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f739S = 1;

    /* renamed from: T, reason: collision with root package name */
    public final Object f740T;

    public C0065w(f5.l lVar) {
        this.f740T = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Type inference failed for: r7v8, types: [K4.h, R4.p] */
    @Override // f5.InterfaceC1329e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(f5.f r7, I4.f r8) {
        /*
            r6 = this;
            int r0 = r6.f739S
            switch(r0) {
                case 0: goto L69;
                default: goto L5;
            }
        L5:
            boolean r0 = r8 instanceof f5.C1325a
            if (r0 == 0) goto L18
            r0 = r8
            f5.a r0 = (f5.C1325a) r0
            int r1 = r0.f8832V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f8832V = r1
            goto L1d
        L18:
            f5.a r0 = new f5.a
            r0.<init>(r6, r8)
        L1d:
            java.lang.Object r8 = r0.f8830T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8832V
            F4.p r3 = F4.p.f1660a
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L32
            g5.i r7 = r0.f8829S
            X2.AbstractC0323t.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L5a
        L30:
            r8 = move-exception
            goto L65
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            X2.AbstractC0323t.b(r8)
            g5.i r8 = new g5.i
            I4.k r2 = r0.getContext()
            r8.<init>(r7, r2)
            r0.f8829S = r8     // Catch: java.lang.Throwable -> L63
            r0.f8832V = r4     // Catch: java.lang.Throwable -> L63
            java.lang.Object r7 = r6.f740T     // Catch: java.lang.Throwable -> L63
            K4.h r7 = (K4.h) r7     // Catch: java.lang.Throwable -> L63
            java.lang.Object r7 = r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L63
            if (r7 != r1) goto L55
            goto L56
        L55:
            r7 = r3
        L56:
            if (r7 != r1) goto L59
            goto L5e
        L59:
            r7 = r8
        L5a:
            r7.releaseIntercepted()
            r1 = r3
        L5e:
            return r1
        L5f:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L65
        L63:
            r7 = move-exception
            goto L5f
        L65:
            r7.releaseIntercepted()
            throw r8
        L69:
            C0.v r0 = new C0.v
            r1 = 0
            r0.<init>(r1, r7)
            java.lang.Object r7 = r6.f740T
            f5.l r7 = (f5.l) r7
            java.lang.Object r7 = r7.collect(r0, r8)
            J4.a r8 = J4.a.f2168S
            if (r7 != r8) goto L7c
            goto L7e
        L7c:
            F4.p r7 = F4.p.f1660a
        L7e:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0065w.collect(f5.f, I4.f):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0065w(R4.p pVar) {
        this.f740T = (K4.h) pVar;
    }
}
