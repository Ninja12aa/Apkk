package r3;

import B.AbstractC0020i;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: r3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractRunnableC1699c extends F implements Runnable {

    /* renamed from: d0, reason: collision with root package name */
    public static final /* synthetic */ int f11653d0 = 0;

    /* renamed from: a0, reason: collision with root package name */
    public ListenableFuture f11654a0;

    /* renamed from: b0, reason: collision with root package name */
    public Class f11655b0;

    /* renamed from: c0, reason: collision with root package name */
    public Object f11656c0;

    public AbstractRunnableC1699c(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.f11654a0 = listenableFuture;
        this.f11655b0 = cls;
        this.f11656c0 = obj;
    }

    @Override // r3.r
    public final void c() {
        ListenableFuture listenableFuture = this.f11654a0;
        if ((listenableFuture != null) & (this.f11687S instanceof C1701e)) {
            listenableFuture.cancel(p());
        }
        this.f11654a0 = null;
        this.f11655b0 = null;
        this.f11656c0 = null;
    }

    @Override // r3.r
    public final String k() {
        String str;
        ListenableFuture listenableFuture = this.f11654a0;
        Class cls = this.f11655b0;
        Object obj = this.f11656c0;
        String k6 = super.k();
        if (listenableFuture != null) {
            str = "inputFuture=[" + listenableFuture + "], ";
        } else {
            str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (cls == null || obj == null) {
            if (k6 != null) {
                return AbstractC0020i.i(str, k6);
            }
            return null;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + obj + "]";
    }

    public abstract Object q(Object obj, Throwable th);

    public abstract void r(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r8 = this;
            com.google.common.util.concurrent.ListenableFuture r0 = r8.f11654a0
            java.lang.Class r1 = r8.f11655b0
            java.lang.Object r2 = r8.f11656c0
            r3 = 0
            r4 = 1
            if (r0 != 0) goto Lc
            r5 = r4
            goto Ld
        Lc:
            r5 = r3
        Ld:
            if (r1 != 0) goto L11
            r6 = r4
            goto L12
        L11:
            r6 = r3
        L12:
            r5 = r5 | r6
            if (r2 != 0) goto L16
            r3 = r4
        L16:
            r3 = r3 | r5
            if (r3 != 0) goto La4
            java.lang.Object r3 = r8.f11687S
            boolean r3 = r3 instanceof r3.C1701e
            if (r3 == 0) goto L21
            goto La4
        L21:
            r3 = 0
            r8.f11654a0 = r3
            boolean r4 = r0 instanceof s3.AbstractC1733a     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            if (r4 == 0) goto L34
            r4 = r0
            s3.a r4 = (s3.AbstractC1733a) r4     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            java.lang.Throwable r4 = r4.a()     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L35
        L30:
            r4 = move-exception
            goto L3c
        L32:
            r4 = move-exception
            goto L3e
        L34:
            r4 = r3
        L35:
            if (r4 != 0) goto L3c
            java.lang.Object r5 = r3.K.b(r0)     // Catch: java.lang.Throwable -> L30 java.util.concurrent.ExecutionException -> L32
            goto L6e
        L3c:
            r5 = r3
            goto L6e
        L3e:
            java.lang.Throwable r5 = r4.getCause()
            if (r5 != 0) goto L6c
            java.lang.NullPointerException r5 = new java.lang.NullPointerException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Future type "
            r6.<init>(r7)
            java.lang.Class r7 = r0.getClass()
            r6.append(r7)
            java.lang.String r7 = " threw "
            r6.append(r7)
            java.lang.Class r4 = r4.getClass()
            r6.append(r4)
            java.lang.String r4 = " without a cause"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r5.<init>(r4)
        L6c:
            r4 = r5
            goto L3c
        L6e:
            if (r4 != 0) goto L74
            r8.m(r5)
            return
        L74:
            boolean r1 = r1.isInstance(r4)
            if (r1 != 0) goto L7e
            r8.o(r0)
            return
        L7e:
            java.lang.Object r0 = r8.q(r2, r4)     // Catch: java.lang.Throwable -> L8a
            r8.f11655b0 = r3
            r8.f11656c0 = r3
            r8.r(r0)
            return
        L8a:
            r0 = move-exception
            boolean r1 = r0 instanceof java.lang.InterruptedException     // Catch: java.lang.Throwable -> L9e
            if (r1 == 0) goto L96
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L9e
            r1.interrupt()     // Catch: java.lang.Throwable -> L9e
        L96:
            r8.n(r0)     // Catch: java.lang.Throwable -> L9e
            r8.f11655b0 = r3
            r8.f11656c0 = r3
            return
        L9e:
            r0 = move-exception
            r8.f11655b0 = r3
            r8.f11656c0 = r3
            throw r0
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r3.AbstractRunnableC1699c.run():void");
    }
}
