package f5;

import C0.C0062t;
import C0.C0065w;

/* loaded from: classes.dex */
public final class j implements InterfaceC1329e {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C0065w f8857S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ C0062t f8858T;

    public j(C0065w c0065w, C0062t c0062t) {
        this.f8857S = c0065w;
        this.f8858T = c0062t;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // f5.InterfaceC1329e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(f5.f r9, I4.f r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof f5.i
            if (r0 == 0) goto L13
            r0 = r10
            f5.i r0 = (f5.i) r0
            int r1 = r0.f8853T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8853T = r1
            goto L18
        L13:
            f5.i r0 = new f5.i
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f8852S
            J4.a r1 = J4.a.f2168S
            int r2 = r0.f8853T
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            if (r2 == r5) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r9 = r0.f8855V
            g5.i r9 = (g5.i) r9
            X2.AbstractC0323t.b(r10)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L32:
            r10 = move-exception
            goto L86
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            java.lang.Object r9 = r0.f8855V
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            X2.AbstractC0323t.b(r10)
            goto La0
        L44:
            f5.f r9 = r0.f8856W
            java.lang.Object r2 = r0.f8855V
            f5.j r2 = (f5.j) r2
            X2.AbstractC0323t.b(r10)     // Catch: java.lang.Throwable -> L4e
            goto L63
        L4e:
            r9 = move-exception
            goto L8c
        L50:
            X2.AbstractC0323t.b(r10)
            C0.w r10 = r8.f8857S     // Catch: java.lang.Throwable -> L8a
            r0.f8855V = r8     // Catch: java.lang.Throwable -> L8a
            r0.f8856W = r9     // Catch: java.lang.Throwable -> L8a
            r0.f8853T = r5     // Catch: java.lang.Throwable -> L8a
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L8a
            if (r10 != r1) goto L62
            goto L9f
        L62:
            r2 = r8
        L63:
            g5.i r10 = new g5.i
            I4.k r4 = r0.getContext()
            r10.<init>(r9, r4)
            C0.t r9 = r2.f8858T     // Catch: java.lang.Throwable -> L82
            r0.f8855V = r10     // Catch: java.lang.Throwable -> L82
            r0.f8856W = r6     // Catch: java.lang.Throwable -> L82
            r0.f8853T = r3     // Catch: java.lang.Throwable -> L82
            java.lang.Object r9 = r9.invoke(r10, r6, r0)     // Catch: java.lang.Throwable -> L82
            if (r9 != r1) goto L7b
            goto L9f
        L7b:
            r9 = r10
        L7c:
            r9.releaseIntercepted()
            F4.p r9 = F4.p.f1660a
            return r9
        L82:
            r9 = move-exception
            r7 = r10
            r10 = r9
            r9 = r7
        L86:
            r9.releaseIntercepted()
            throw r10
        L8a:
            r9 = move-exception
            r2 = r8
        L8c:
            f5.E r10 = new f5.E
            r10.<init>(r9)
            C0.t r2 = r2.f8858T
            r0.f8855V = r9
            r0.f8856W = r6
            r0.f8853T = r4
            java.lang.Object r10 = f5.C.a(r10, r2, r9, r0)
            if (r10 != r1) goto La0
        L9f:
            return r1
        La0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.j.collect(f5.f, I4.f):java.lang.Object");
    }
}
