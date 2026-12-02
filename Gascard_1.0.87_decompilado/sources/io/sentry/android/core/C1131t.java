package io.sentry.android.core;

import android.os.SystemClock;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1131t implements io.sentry.android.core.internal.util.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9409a;

    /* renamed from: b, reason: collision with root package name */
    public float f9410b = 0.0f;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9411c;

    public /* synthetic */ C1131t(int i6, Object obj) {
        this.f9409a = i6;
        this.f9411c = obj;
    }

    @Override // io.sentry.android.core.internal.util.p
    public final void c(long j, long j6, long j7, long j8, boolean z3, boolean z4, float f2) {
        switch (this.f9409a) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                System.nanoTime();
                long j9 = currentTimeMillis * 1000000;
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() + (j6 - System.nanoTime());
                C1134w c1134w = (C1134w) this.f9411c;
                long j10 = elapsedRealtimeNanos - c1134w.f9429a;
                if (j10 >= 0) {
                    if (z4) {
                        c1134w.j.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j10), Long.valueOf(j7), j9));
                    } else if (z3) {
                        c1134w.f9437i.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j10), Long.valueOf(j7), j9));
                    }
                    if (f2 != this.f9410b) {
                        this.f9410b = f2;
                        c1134w.f9436h.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j10), Float.valueOf(f2), j9));
                        return;
                    }
                    return;
                }
                return;
            default:
                long currentTimeMillis2 = System.currentTimeMillis();
                System.nanoTime();
                long j11 = currentTimeMillis2 * 1000000;
                long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() + (j6 - System.nanoTime());
                n0 n0Var = (n0) this.f9411c;
                long j12 = elapsedRealtimeNanos2 - n0Var.f9333h;
                if (j12 >= 0) {
                    if (z4) {
                        n0Var.f9331f.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Long.valueOf(j7), j11));
                    } else if (z3) {
                        n0Var.f9330e.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Long.valueOf(j7), j11));
                    }
                    if (f2 != this.f9410b) {
                        this.f9410b = f2;
                        n0Var.f9332g.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j12), Float.valueOf(f2), j11));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
