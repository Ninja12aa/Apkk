package C0;

/* renamed from: C0.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045d0 extends V {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r6, K4.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof C0.C0043c0
            if (r0 == 0) goto L13
            r0 = r7
            C0.c0 r0 = (C0.C0043c0) r0
            int r1 = r0.f621W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f621W = r1
            goto L18
        L13:
            C0.c0 r0 = new C0.c0
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f619U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f621W
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.io.FileOutputStream r6 = r0.f618T
            java.io.FileOutputStream r0 = r0.f617S
            X2.AbstractC0323t.b(r7)     // Catch: java.lang.Throwable -> L2b
            goto L5d
        L2b:
            r6 = move-exception
            goto L6d
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            X2.AbstractC0323t.b(r7)
            java.util.concurrent.atomic.AtomicBoolean r7 = r5.f589c
            boolean r7 = r7.get()
            if (r7 != 0) goto L73
            java.io.FileOutputStream r7 = new java.io.FileOutputStream
            java.io.File r2 = r5.f587a
            r7.<init>(r2)
            C0.u0 r2 = r5.f588b     // Catch: java.lang.Throwable -> L6b
            C0.D0 r4 = new C0.D0     // Catch: java.lang.Throwable -> L6b
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L6b
            r0.f617S = r7     // Catch: java.lang.Throwable -> L6b
            r0.f618T = r7     // Catch: java.lang.Throwable -> L6b
            r0.f621W = r3     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r6 = r2.writeTo(r6, r4, r0)     // Catch: java.lang.Throwable -> L6b
            if (r6 != r1) goto L5b
            return r1
        L5b:
            r6 = r7
            r0 = r6
        L5d:
            java.io.FileDescriptor r6 = r6.getFD()     // Catch: java.lang.Throwable -> L2b
            r6.sync()     // Catch: java.lang.Throwable -> L2b
            r6 = 0
            X2.O2.a(r0, r6)
            F4.p r6 = F4.p.f1660a
            return r6
        L6b:
            r6 = move-exception
            r0 = r7
        L6d:
            throw r6     // Catch: java.lang.Throwable -> L6e
        L6e:
            r7 = move-exception
            X2.O2.a(r0, r6)
            throw r7
        L73:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This scope has already been closed."
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0045d0.b(java.lang.Object, K4.c):java.lang.Object");
    }
}
