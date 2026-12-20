package com.medallia.digital.mobilesdk;

import androidx.work.e;
import androidx.work.n;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
class n4 {

    /* renamed from: b, reason: collision with root package name */
    protected static final String f23949b = "mediaData";

    /* renamed from: c, reason: collision with root package name */
    protected static final String f23950c = "mediaCaptureConfig";

    /* renamed from: d, reason: collision with root package name */
    protected static final String f23951d = "isPreviewsApp";

    /* renamed from: e, reason: collision with root package name */
    public static final int f23952e = 15;

    /* renamed from: f, reason: collision with root package name */
    private static final String f23953f = "MEDALLIA_NOTIFICATIONS_WORK";

    /* renamed from: g, reason: collision with root package name */
    private static final String f23954g = "MEDALLIA_NOTIFICATIONS_BACKGROUND_WORK";

    /* renamed from: h, reason: collision with root package name */
    private static n4 f23955h;

    /* renamed from: a, reason: collision with root package name */
    private androidx.work.n f23956a;

    n4() {
    }

    protected static n4 d() {
        if (f23955h == null) {
            f23955h = new n4();
        }
        return f23955h;
    }

    void a() {
        if (this.f23956a != null) {
            androidx.work.v.g(g4.c().d()).b(this.f23956a.a());
        }
    }

    void b() {
        androidx.work.v.g(g4.c().d()).a(f23953f);
    }

    protected void c() {
        z3.e("executeRetryMechanism worker");
        androidx.work.v.g(g4.c().b()).c((androidx.work.n) new n.a(RetryMechanismWorker.class).b());
    }

    void e() {
        long j10;
        if (this.f23956a == null) {
            try {
                j10 = t0.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getAndroidBackoffDelay().longValue();
            } catch (Exception unused) {
                z3.b("using default value for repeatInterval");
                j10 = 0;
            }
            if (j10 < 15) {
                j10 = 15;
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (j10 > timeUnit.toMinutes(18000000L)) {
                z3.b("repeatInterval exceeds maximum value, using MAX_BACKOFF_MILLIS");
                j10 = timeUnit.toMinutes(18000000L);
            }
            this.f23956a = (androidx.work.n) ((n.a) ((n.a) new n.a(CheckBackgroundWorker.class).e(androidx.work.a.LINEAR, j10, TimeUnit.MINUTES)).a(f23954g)).b();
            androidx.work.v.g(g4.c().d()).c(this.f23956a);
        }
    }

    void a(long j10) {
        androidx.work.v.g(g4.c().d()).c((androidx.work.n) ((n.a) ((n.a) new n.a(LocalNotificationWorker.class).a(f23953f)).g(j10, TimeUnit.SECONDS)).b());
    }

    protected void a(c5 c5Var, z4 z4Var, Boolean bool) {
        z3.e("executeSubmitMediaFeedback worker");
        e.a aVar = new e.a();
        if (c5Var != null) {
            aVar.h(f23949b, c5Var.toJsonString());
        }
        if (z4Var != null) {
            aVar.h(f23950c, z4Var.i());
        }
        aVar.e(f23951d, bool.booleanValue());
        androidx.work.v.g(g4.c().b()).c((androidx.work.n) ((n.a) new n.a(SubmitMediaFeedbackWorker.class).h(aVar.a())).b());
    }
}
