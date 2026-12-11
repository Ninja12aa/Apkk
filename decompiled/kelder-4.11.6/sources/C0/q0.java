package C0;

import java.io.File;

/* loaded from: classes.dex */
public final class q0 extends K4.h implements R4.p {

    /* renamed from: S, reason: collision with root package name */
    public o0 f713S;

    /* renamed from: T, reason: collision with root package name */
    public int f714T;

    /* renamed from: U, reason: collision with root package name */
    public /* synthetic */ Object f715U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ File f716V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(File file, I4.f fVar) {
        super(2, fVar);
        this.f716V = file;
    }

    @Override // K4.a
    public final I4.f create(Object obj, I4.f fVar) {
        q0 q0Var = new q0(this.f716V, fVar);
        q0Var.f715U = obj;
        return q0Var;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        return ((q0) create((e5.r) obj, (I4.f) obj2)).invokeSuspend(F4.p.f1660a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x009c, code lost:
    
        if (X2.AbstractC0293n4.a(r4, r9, r8) == r1) goto L27;
     */
    /* JADX WARN: Type inference failed for: r5v3, types: [C0.o0] */
    @Override // K4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            J4.a r1 = J4.a.f2168S
            int r2 = r8.f714T
            r3 = 2
            if (r2 == 0) goto L23
            if (r2 == r0) goto L19
            if (r2 != r3) goto L11
            X2.AbstractC0323t.b(r9)
            goto L9f
        L11:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L19:
            C0.o0 r2 = r8.f713S
            java.lang.Object r4 = r8.f715U
            e5.r r4 = (e5.r) r4
            X2.AbstractC0323t.b(r9)
            goto L8c
        L23:
            X2.AbstractC0323t.b(r9)
            java.lang.Object r9 = r8.f715U
            r4 = r9
            e5.r r4 = (e5.r) r4
            C0.p0 r9 = new C0.p0
            java.io.File r2 = r8.f716V
            r5 = 0
            r9.<init>(r5, r2, r4)
            java.lang.Object r5 = C0.r0.f718b
            java.io.File r2 = r2.getParentFile()
            kotlin.jvm.internal.l.c(r2)
            java.io.File r2 = r2.getCanonicalFile()
            java.lang.String r2 = r2.getPath()
            java.lang.Object r5 = C0.r0.f718b
            monitor-enter(r5)
            java.util.LinkedHashMap r6 = C0.r0.f719c     // Catch: java.lang.Throwable -> L5d
            java.lang.String r7 = "key"
            kotlin.jvm.internal.l.e(r2, r7)     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r7 = r6.get(r2)     // Catch: java.lang.Throwable -> L5d
            if (r7 != 0) goto L5f
            C0.r0 r7 = new C0.r0     // Catch: java.lang.Throwable -> L5d
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L5d
            r6.put(r2, r7)     // Catch: java.lang.Throwable -> L5d
            goto L5f
        L5d:
            r9 = move-exception
            goto La2
        L5f:
            C0.r0 r7 = (C0.r0) r7     // Catch: java.lang.Throwable -> L5d
            java.util.concurrent.CopyOnWriteArrayList r6 = r7.f720a     // Catch: java.lang.Throwable -> L5d
            r6.add(r9)     // Catch: java.lang.Throwable -> L5d
            java.util.concurrent.CopyOnWriteArrayList r6 = r7.f720a     // Catch: java.lang.Throwable -> L5d
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L5d
            if (r6 != r0) goto L71
            r7.startWatching()     // Catch: java.lang.Throwable -> L5d
        L71:
            monitor-exit(r5)
            C0.o0 r5 = new C0.o0
            r5.<init>()
            F4.p r9 = F4.p.f1660a
            r8.f715U = r4
            r8.f713S = r5
            r8.f714T = r0
            r2 = r4
            e5.q r2 = (e5.q) r2
            e5.c r2 = r2.f8800V
            java.lang.Object r9 = r2.e(r8, r9)
            if (r9 != r1) goto L8b
            goto L9e
        L8b:
            r2 = r5
        L8c:
            C0.X r9 = new C0.X
            r9.<init>(r0, r2)
            r0 = 0
            r8.f715U = r0
            r8.f713S = r0
            r8.f714T = r3
            java.lang.Object r9 = X2.AbstractC0293n4.a(r4, r9, r8)
            if (r9 != r1) goto L9f
        L9e:
            return r1
        L9f:
            F4.p r9 = F4.p.f1660a
            return r9
        La2:
            monitor-exit(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
