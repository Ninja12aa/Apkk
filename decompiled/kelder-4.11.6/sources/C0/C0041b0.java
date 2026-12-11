package C0;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: C0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0041b0 implements InterfaceC0040b {

    /* renamed from: a, reason: collision with root package name */
    public final File f611a;

    /* renamed from: b, reason: collision with root package name */
    public final u0 f612b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC0049f0 f613c;

    /* renamed from: d, reason: collision with root package name */
    public final X f614d;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f615e;

    /* renamed from: f, reason: collision with root package name */
    public final k5.d f616f;

    public C0041b0(File file, u0 serializer, InterfaceC0049f0 coordinator, X x6) {
        kotlin.jvm.internal.l.f(serializer, "serializer");
        kotlin.jvm.internal.l.f(coordinator, "coordinator");
        this.f611a = file;
        this.f612b = serializer;
        this.f613c = coordinator;
        this.f614d = x6;
        this.f615e = new AtomicBoolean(false);
        this.f616f = new k5.d();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|40|41|(1:43)(1:44))(2:53|54))|14|15|16|(2:(1:19)|20)(1:22)))|56|6|7|(0)(0)|14|15|16|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a A[Catch: all -> 0x007b, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:22:0x007a, B:28:0x008b, B:31:0x0088, B:27:0x0083), top: B:7:0x0020, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [C0.b0] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [C0.Z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [C0.b0] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [C0.t] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(C0.C0062t r8, K4.c r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof C0.Z
            if (r0 == 0) goto L13
            r0 = r9
            C0.Z r0 = (C0.Z) r0
            int r1 = r0.f603X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f603X = r1
            goto L18
        L13:
            C0.Z r0 = new C0.Z
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f601V
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f603X
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L30
            boolean r8 = r0.f600U
            C0.V r1 = r0.f599T
            C0.b0 r0 = r0.f598S
            X2.AbstractC0323t.b(r9)     // Catch: java.lang.Throwable -> L2e
            goto L6a
        L2e:
            r9 = move-exception
            goto L83
        L30:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L38:
            X2.AbstractC0323t.b(r9)
            java.util.concurrent.atomic.AtomicBoolean r9 = r7.f615e
            boolean r9 = r9.get()
            if (r9 != 0) goto L99
            k5.d r9 = r7.f616f
            boolean r9 = r9.e()
            C0.V r2 = new C0.V     // Catch: java.lang.Throwable -> L8c
            java.io.File r5 = r7.f611a     // Catch: java.lang.Throwable -> L8c
            C0.u0 r6 = r7.f612b     // Catch: java.lang.Throwable -> L8c
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L8c
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r9)     // Catch: java.lang.Throwable -> L7d
            r0.f598S = r7     // Catch: java.lang.Throwable -> L7d
            r0.f599T = r2     // Catch: java.lang.Throwable -> L7d
            r0.f600U = r9     // Catch: java.lang.Throwable -> L7d
            r0.f603X = r4     // Catch: java.lang.Throwable -> L7d
            java.lang.Object r8 = r8.invoke(r2, r5, r0)     // Catch: java.lang.Throwable -> L7d
            if (r8 != r1) goto L65
            return r1
        L65:
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L6a:
            r1.close()     // Catch: java.lang.Throwable -> L6f
            r1 = r3
            goto L70
        L6f:
            r1 = move-exception
        L70:
            if (r1 != 0) goto L7a
            if (r8 == 0) goto L79
            k5.d r8 = r0.f616f
            r8.f(r3)
        L79:
            return r9
        L7a:
            throw r1     // Catch: java.lang.Throwable -> L7b
        L7b:
            r9 = move-exception
            goto L91
        L7d:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L83:
            r1.close()     // Catch: java.lang.Throwable -> L87
            goto L8b
        L87:
            r1 = move-exception
            X2.r.a(r9, r1)     // Catch: java.lang.Throwable -> L7b
        L8b:
            throw r9     // Catch: java.lang.Throwable -> L7b
        L8c:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
        L91:
            if (r8 == 0) goto L98
            k5.d r8 = r0.f616f
            r8.f(r3)
        L98:
            throw r9
        L99:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "StorageConnection has already been disposed."
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0041b0.a(C0.t, K4.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00e2 A[Catch: all -> 0x011d, IOException -> 0x011f, TRY_ENTER, TryCatch #2 {IOException -> 0x011f, blocks: (B:19:0x00e2, B:21:0x00e8, B:23:0x00f0, B:26:0x00fc, B:27:0x011c, B:29:0x00f5, B:32:0x012a, B:38:0x0137, B:41:0x0134), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a A[Catch: all -> 0x011d, IOException -> 0x011f, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x011f, blocks: (B:19:0x00e2, B:21:0x00e8, B:23:0x00f0, B:26:0x00fc, B:27:0x011c, B:29:0x00f5, B:32:0x012a, B:38:0x0137, B:41:0x0134), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(C0.S r12, K4.c r13) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.C0041b0.b(C0.S, K4.c):java.lang.Object");
    }

    @Override // C0.InterfaceC0040b
    public final void close() {
        this.f615e.set(true);
        this.f614d.invoke();
    }
}
