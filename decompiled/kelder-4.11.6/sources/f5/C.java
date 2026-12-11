package f5;

/* loaded from: classes.dex */
public abstract class C {

    /* renamed from: a, reason: collision with root package name */
    public static final H0.o f8825a = new H0.o("NONE", 1);

    /* renamed from: b, reason: collision with root package name */
    public static final H0.o f8826b = new H0.o("PENDING", 1);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(f5.E r4, C0.C0062t r5, java.lang.Throwable r6, K4.c r7) {
        /*
            boolean r0 = r7 instanceof f5.h
            if (r0 == 0) goto L13
            r0 = r7
            f5.h r0 = (f5.h) r0
            int r1 = r0.f8851U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8851U = r1
            goto L18
        L13:
            f5.h r0 = new f5.h
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f8850T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8851U
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Throwable r6 = r0.f8849S
            X2.AbstractC0323t.b(r7)     // Catch: java.lang.Throwable -> L29
            goto L41
        L29:
            r4 = move-exception
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            X2.AbstractC0323t.b(r7)
            r0.f8849S = r6     // Catch: java.lang.Throwable -> L29
            r0.f8851U = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r5.invoke(r4, r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L41
            return r1
        L41:
            F4.p r4 = F4.p.f1660a
            return r4
        L44:
            if (r6 == 0) goto L4b
            if (r6 == r4) goto L4b
            X2.r.a(r4, r6)
        L4b:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C.a(f5.E, C0.t, java.lang.Throwable, K4.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable b(f5.InterfaceC1329e r4, f5.f r5, K4.c r6) {
        /*
            boolean r0 = r6 instanceof f5.n
            if (r0 == 0) goto L13
            r0 = r6
            f5.n r0 = (f5.n) r0
            int r1 = r0.f8875U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8875U = r1
            goto L18
        L13:
            f5.n r0 = new f5.n
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f8874T
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8875U
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.u r4 = r0.f8873S
            X2.AbstractC0323t.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L4b
        L29:
            r5 = move-exception
            goto L4f
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            X2.AbstractC0323t.b(r6)
            kotlin.jvm.internal.u r6 = new kotlin.jvm.internal.u
            r6.<init>()
            f5.p r2 = new f5.p     // Catch: java.lang.Throwable -> L4d
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4d
            r0.f8873S = r6     // Catch: java.lang.Throwable -> L4d
            r0.f8875U = r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r4 = r4.collect(r2, r0)     // Catch: java.lang.Throwable -> L4d
            if (r4 != r1) goto L4b
            return r1
        L4b:
            r4 = 0
            return r4
        L4d:
            r5 = move-exception
            r4 = r6
        L4f:
            java.lang.Object r4 = r4.f10558S
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L5b
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L7d
        L5b:
            I4.k r6 = r0.getContext()
            c5.s r0 = c5.C0764s.f6636T
            I4.i r6 = r6.f(r0)
            c5.U r6 = (c5.U) r6
            if (r6 == 0) goto L7e
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L70
            goto L7e
        L70:
            java.util.concurrent.CancellationException r6 = r6.n()
            if (r6 == 0) goto L7e
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L7d
            goto L7e
        L7d:
            throw r5
        L7e:
            if (r4 != 0) goto L81
            return r5
        L81:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L89
            X2.r.a(r4, r5)
            throw r4
        L89:
            X2.r.a(r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C.b(f5.e, f5.f, K4.c):java.io.Serializable");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        if (r2.emit(r11, r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x002f, B:14:0x005e, B:20:0x0072, B:22:0x007a, B:24:0x0080, B:26:0x0086, B:28:0x0097, B:29:0x009f, B:30:0x00a0, B:31:0x00a7, B:39:0x0049, B:42:0x0054), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r9v4, types: [e5.s] */
    /* JADX WARN: Type inference failed for: r9v6, types: [e5.s] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0094 -> B:13:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(f5.f r8, e5.q r9, boolean r10, K4.c r11) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C.c(f5.f, e5.q, boolean, K4.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(f5.InterfaceC1329e r6, K4.c r7) {
        /*
            boolean r0 = r7 instanceof f5.v
            if (r0 == 0) goto L13
            r0 = r7
            f5.v r0 = (f5.v) r0
            int r1 = r0.f8906V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8906V = r1
            goto L18
        L13:
            f5.v r0 = new f5.v
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f8905U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8906V
            H0.o r3 = g5.h.f9848a
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            f5.u r6 = r0.f8904T
            kotlin.jvm.internal.u r1 = r0.f8903S
            X2.AbstractC0323t.b(r7)     // Catch: g5.a -> L2d
            goto L65
        L2d:
            r7 = move-exception
            goto L5a
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            X2.AbstractC0323t.b(r7)
            kotlin.jvm.internal.u r7 = new kotlin.jvm.internal.u
            r7.<init>()
            r7.f10558S = r3
            f5.u r2 = new f5.u
            r5 = 0
            r2.<init>(r7, r5)
            r0.f8903S = r7     // Catch: g5.a -> L56
            r0.f8904T = r2     // Catch: g5.a -> L56
            r0.f8906V = r4     // Catch: g5.a -> L56
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: g5.a -> L56
            if (r6 != r1) goto L54
            return r1
        L54:
            r1 = r7
            goto L65
        L56:
            r6 = move-exception
            r1 = r7
            r7 = r6
            r6 = r2
        L5a:
            f5.f r2 = r7.f9834S
            if (r2 != r6) goto L72
            I4.k r6 = r0.getContext()
            c5.AbstractC0767v.d(r6)
        L65:
            java.lang.Object r6 = r1.f10558S
            if (r6 == r3) goto L6a
            return r6
        L6a:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L72:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C.d(f5.e, K4.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(f5.InterfaceC1329e r5, I4.f r6) {
        /*
            boolean r0 = r6 instanceof f5.w
            if (r0 == 0) goto L13
            r0 = r6
            f5.w r0 = (f5.w) r0
            int r1 = r0.f8910V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8910V = r1
            goto L18
        L13:
            f5.w r0 = new f5.w
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f8909U
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8910V
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            f5.u r5 = r0.f8908T
            kotlin.jvm.internal.u r1 = r0.f8907S
            X2.AbstractC0323t.b(r6)     // Catch: g5.a -> L2b
            goto L61
        L2b:
            r6 = move-exception
            goto L56
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            X2.AbstractC0323t.b(r6)
            kotlin.jvm.internal.u r6 = new kotlin.jvm.internal.u
            r6.<init>()
            f5.u r2 = new f5.u
            r4 = 1
            r2.<init>(r6, r4)
            r0.f8907S = r6     // Catch: g5.a -> L52
            r0.f8908T = r2     // Catch: g5.a -> L52
            r0.f8910V = r3     // Catch: g5.a -> L52
            java.lang.Object r5 = r5.collect(r2, r0)     // Catch: g5.a -> L52
            if (r5 != r1) goto L50
            return r1
        L50:
            r1 = r6
            goto L61
        L52:
            r5 = move-exception
            r1 = r6
            r6 = r5
            r5 = r2
        L56:
            f5.f r2 = r6.f9834S
            if (r2 != r5) goto L64
            I4.k r5 = r0.getContext()
            c5.AbstractC0767v.d(r5)
        L61:
            java.lang.Object r5 = r1.f10558S
            return r5
        L64:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.C.e(f5.e, I4.f):java.lang.Object");
    }

    public static final InterfaceC1329e f(z zVar, I4.k kVar, int i5, e5.a aVar) {
        return ((((i5 < 0 || i5 >= 2) && i5 != -2) || aVar != e5.a.f8748T) && !((i5 == 0 || i5 == -3) && aVar == e5.a.f8747S)) ? new C1328d(zVar, kVar, i5, aVar) : zVar;
    }
}
