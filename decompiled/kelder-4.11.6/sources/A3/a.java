package A3;

import E2.n;
import E2.z;
import H0.l;
import g3.C1357d0;
import g3.N1;
import g3.ServiceConnectionC1388n1;
import java.util.Objects;
import k3.C1502o;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f30S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f31T;

    public /* synthetic */ a(int i5, Object obj) {
        this.f30S = i5;
        this.f31T = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        B5.a.d("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f31T     // Catch: java.lang.Throwable -> L4f
            G.k r2 = (G.k) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayDeque r2 = r2.f1684S     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f31T     // Catch: java.lang.Throwable -> L20
            G.k r0 = (G.k) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f1687V     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L44
        L20:
            r0 = move-exception
            goto L69
        L22:
            long r6 = r0.f1688W     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f1688W = r6     // Catch: java.lang.Throwable -> L20
            r0.f1687V = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f31T     // Catch: java.lang.Throwable -> L20
            G.k r4 = (G.k) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f1684S     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L45
            java.lang.Object r0 = r10.f31T     // Catch: java.lang.Throwable -> L20
            G.k r0 = (G.k) r0     // Catch: java.lang.Throwable -> L20
            r0.f1687V = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
            goto L18
        L44:
            return
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4f
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L4f java.lang.RuntimeException -> L51
            goto L2
        L4f:
            r0 = move-exception
            goto L6b
        L51:
            r2 = move-exception
            java.lang.String r3 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4f
            r5.append(r4)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L4f
            B5.a.d(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            goto L2
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L4f
        L6b:
            if (r1 == 0) goto L74
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L74:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.a.a():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x031b, code lost:
    
        if (r4.n0() >= 242600) goto L103;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: A3.a.run():void");
    }

    public a(n nVar) {
        this.f30S = 2;
        Objects.requireNonNull(nVar);
        this.f31T = nVar;
    }

    public a(z zVar) {
        this.f30S = 4;
        Objects.requireNonNull(zVar);
        this.f31T = zVar;
    }

    public a(C1357d0 c1357d0, boolean z2) {
        this.f30S = 15;
        this.f31T = c1357d0;
    }

    public a(ServiceConnectionC1388n1 serviceConnectionC1388n1) {
        this.f30S = 16;
        Objects.requireNonNull(serviceConnectionC1388n1);
        this.f31T = serviceConnectionC1388n1;
    }

    public a(N1 n12, l lVar) {
        this.f30S = 19;
        Objects.requireNonNull(n12);
        this.f31T = n12;
    }

    public a(C1502o c1502o) {
        this.f30S = 23;
        Objects.requireNonNull(c1502o);
        this.f31T = c1502o;
    }

    public a(i1.n nVar, int i5) {
        this.f30S = 27;
        this.f31T = nVar;
    }
}
