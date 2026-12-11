package N0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2519a;

    /* renamed from: b, reason: collision with root package name */
    public long f2520b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f2521c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f2522d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f2523e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f2524f = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2525g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e f2526h;

    public d(e eVar, boolean z2) {
        this.f2526h = eVar;
        this.f2519a = z2;
    }

    public final void a() {
        if (this.f2525g) {
            return;
        }
        long j = this.f2522d;
        e eVar = this.f2526h;
        if (j < 0) {
            long j6 = this.f2520b;
            if (j6 >= 0 && this.f2521c >= j6) {
                long j7 = this.f2523e;
                if (j7 < 0) {
                    eVar.f2529U.post(new A3.a(9, this));
                    this.f2525g = true;
                    return;
                }
                this.f2522d = j7;
            }
        }
        long j8 = this.f2522d;
        if (j8 < 0 || j8 > this.f2524f) {
            return;
        }
        eVar.f2529U.post(new A3.a(9, this));
        this.f2525g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[Catch: all -> 0x0016, TryCatch #0 {all -> 0x0016, blocks: (B:3:0x0001, B:10:0x0013, B:11:0x0018), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean b(long r5, long r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f2520b     // Catch: java.lang.Throwable -> L16
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L10
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto Le
            goto L10
        Le:
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            if (r0 == 0) goto L18
            r4.f2523e = r7     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r5 = move-exception
            goto L1f
        L18:
            r4.f2521c = r5     // Catch: java.lang.Throwable -> L16
            r4.a()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r4)
            return r0
        L1f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: N0.d.b(long, long):boolean");
    }
}
