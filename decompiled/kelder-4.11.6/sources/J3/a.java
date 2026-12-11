package J3;

/* loaded from: classes.dex */
public abstract class a {
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0082 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0085 -> B:13:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.util.List r6, C0.C0056m r7, K4.c r8) {
        /*
            boolean r0 = r8 instanceof C0.C0050g
            if (r0 == 0) goto L13
            r0 = r8
            C0.g r0 = (C0.C0050g) r0
            int r1 = r0.f631V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f631V = r1
            goto L18
        L13:
            C0.g r0 = new C0.g
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f630U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f631V
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L32
            java.util.Iterator r6 = r0.f629T
            java.io.Serializable r7 = r0.f628S
            kotlin.jvm.internal.u r7 = (kotlin.jvm.internal.u) r7
            X2.AbstractC0323t.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L65
        L30:
            r8 = move-exception
            goto L7e
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            java.io.Serializable r6 = r0.f628S
            java.util.List r6 = (java.util.List) r6
            X2.AbstractC0323t.b(r8)
            goto L5c
        L42:
            X2.AbstractC0323t.b(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            C0.i r2 = new C0.i
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f628S = r8
            r0.f631V = r4
            java.lang.Object r6 = r7.a(r2, r0)
            if (r6 != r1) goto L5b
            goto L93
        L5b:
            r6 = r8
        L5c:
            kotlin.jvm.internal.u r7 = new kotlin.jvm.internal.u
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L65:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r6.next()
            R4.l r8 = (R4.l) r8
            r0.f628S = r7     // Catch: java.lang.Throwable -> L30
            r0.f629T = r6     // Catch: java.lang.Throwable -> L30
            r0.f631V = r3     // Catch: java.lang.Throwable -> L30
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L30
            if (r8 != r1) goto L65
            goto L93
        L7e:
            java.lang.Object r2 = r7.f10558S
            if (r2 != 0) goto L85
            r7.f10558S = r8
            goto L65
        L85:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            X2.r.a(r2, r8)
            goto L65
        L8b:
            java.lang.Object r6 = r7.f10558S
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L94
            F4.p r1 = F4.p.f1660a
        L93:
            return r1
        L94:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: J3.a.a(java.util.List, C0.m, K4.c):java.lang.Object");
    }
}
