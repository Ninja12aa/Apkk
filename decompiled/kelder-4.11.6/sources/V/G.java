package V;

import android.os.Build;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class G implements AutoCloseable {

    /* renamed from: S, reason: collision with root package name */
    public final AtomicBoolean f3279S;

    /* renamed from: T, reason: collision with root package name */
    public final E f3280T;

    /* renamed from: U, reason: collision with root package name */
    public final long f3281U;

    /* renamed from: V, reason: collision with root package name */
    public final C0198n f3282V;

    /* renamed from: W, reason: collision with root package name */
    public final J3.c f3283W;

    public G(E e6, long j, C0198n c0198n, boolean z2) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f3279S = atomicBoolean;
        J3.c cVar = Build.VERSION.SDK_INT >= 30 ? new J3.c(15, new F.d()) : new J3.c(15, new I3.a(3));
        this.f3283W = cVar;
        this.f3280T = e6;
        this.f3281U = j;
        this.f3282V = c0198n;
        if (z2) {
            atomicBoolean.set(true);
        } else {
            ((F.e) cVar.f2167T).b("stop");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r11, java.lang.RuntimeException r12) {
        /*
            r10 = this;
            J3.c r0 = r10.f3283W
            java.lang.Object r0 = r0.f2167T
            F.e r0 = (F.e) r0
            r0.close()
            java.util.concurrent.atomic.AtomicBoolean r0 = r10.f3279S
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            if (r0 == 0) goto L14
            goto La6
        L14:
            V.E r2 = r10.f3280T
            java.lang.String r0 = "stop() called on a recording that is no longer active: "
            java.lang.Object r8 = r2.f3257g
            monitor-enter(r8)
            V.i r1 = r2.f3262m     // Catch: java.lang.Throwable -> L40
            boolean r1 = V.E.o(r10, r1)     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L44
            V.i r1 = r2.f3261l     // Catch: java.lang.Throwable -> L40
            boolean r1 = V.E.o(r10, r1)     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L44
            java.lang.String r11 = "Recorder"
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L40
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L40
            V.n r0 = r10.f3282V     // Catch: java.lang.Throwable -> L40
            r12.append(r0)     // Catch: java.lang.Throwable -> L40
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> L40
            B5.a.b(r11, r12)     // Catch: java.lang.Throwable -> L40
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L40
            return
        L40:
            r0 = move-exception
            r11 = r0
            goto Laf
        L44:
            V.D r0 = r2.f3259i     // Catch: java.lang.Throwable -> L40
            int r0 = r0.ordinal()     // Catch: java.lang.Throwable -> L40
            r9 = 0
            switch(r0) {
                case 0: goto La7;
                case 1: goto L79;
                case 2: goto L79;
                case 3: goto La7;
                case 4: goto L5b;
                case 5: goto L5b;
                case 6: goto L51;
                case 7: goto L51;
                default: goto L4e;
            }     // Catch: java.lang.Throwable -> L40
        L4e:
            r6 = r11
            r7 = r12
            goto L8c
        L51:
            V.i r0 = r2.f3261l     // Catch: java.lang.Throwable -> L40
            boolean r0 = V.E.o(r10, r0)     // Catch: java.lang.Throwable -> L40
            v0.e.g(r0, r9)     // Catch: java.lang.Throwable -> L40
            goto L4e
        L5b:
            V.D r0 = V.D.f3209Y     // Catch: java.lang.Throwable -> L40
            r2.C(r0)     // Catch: java.lang.Throwable -> L40
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch: java.lang.Throwable -> L40
            long r3 = java.lang.System.nanoTime()     // Catch: java.lang.Throwable -> L40
            long r4 = r0.toMicros(r3)     // Catch: java.lang.Throwable -> L40
            V.i r3 = r2.f3261l     // Catch: java.lang.Throwable -> L40
            G.k r0 = r2.f3253d     // Catch: java.lang.Throwable -> L40
            V.v r1 = new V.v     // Catch: java.lang.Throwable -> L40
            r6 = r11
            r7 = r12
            r1.<init>()     // Catch: java.lang.Throwable -> L40
            r0.execute(r1)     // Catch: java.lang.Throwable -> L40
            goto L8c
        L79:
            r6 = r11
            r7 = r12
            V.i r11 = r2.f3262m     // Catch: java.lang.Throwable -> L40
            boolean r11 = V.E.o(r10, r11)     // Catch: java.lang.Throwable -> L40
            v0.e.g(r11, r9)     // Catch: java.lang.Throwable -> L40
            V.i r11 = r2.f3262m     // Catch: java.lang.Throwable -> L40
            r2.f3262m = r9     // Catch: java.lang.Throwable -> L40
            r2.x()     // Catch: java.lang.Throwable -> L40
            r9 = r11
        L8c:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L40
            if (r9 == 0) goto La6
            r11 = 10
            if (r6 != r11) goto L9a
            java.lang.String r11 = "Recorder"
            java.lang.String r12 = "Recording was stopped due to recording being garbage collected before any valid data has been produced."
            B5.a.c(r11, r12)
        L9a:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.String r12 = "Recording was stopped before any data could be produced."
            r11.<init>(r12, r7)
            r11 = 8
            r2.j(r9, r11)
        La6:
            return
        La7:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L40
            java.lang.String r12 = "Calling stop() while idling or initializing is invalid."
            r11.<init>(r12)     // Catch: java.lang.Throwable -> L40
            throw r11     // Catch: java.lang.Throwable -> L40
        Laf:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L40
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: V.G.a(int, java.lang.RuntimeException):void");
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        a(0, null);
    }

    public final void finalize() {
        try {
            ((F.e) this.f3283W.f2167T).a();
            a(10, new RuntimeException("Recording stopped due to being garbage collected."));
        } finally {
            super.finalize();
        }
    }
}
