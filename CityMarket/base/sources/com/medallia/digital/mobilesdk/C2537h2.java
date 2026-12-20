package com.medallia.digital.mobilesdk;

import androidx.work.BackoffPolicy;
import java.util.Collections;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2537h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final String f24799b = "mediaData";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final String f24800c = "mediaCaptureConfig";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final String f24801d = "isPreviewsApp";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f24802e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f24803f = "MEDALLIA_NOTIFICATIONS_WORK";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f24804g = "MEDALLIA_NOTIFICATIONS_BACKGROUND_WORK";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static C2537h2 f24805h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.work.m f24806a;

    public static C2537h2 d() {
        if (f24805h == null) {
            f24805h = new C2537h2();
        }
        return f24805h;
    }

    public void a() {
        if (this.f24806a != null) {
            N1.C cB = N1.C.b(S1.c().d());
            UUID uuid = this.f24806a.f16171a;
            cB.getClass();
            cB.f4884d.a(new W1.b(cB, uuid));
        }
    }

    public void a(long j10) {
        androidx.work.m.a aVar = new androidx.work.m.a(LocalNotificationWorker.class);
        Intrinsics.checkNotNullParameter(f24803f, "tag");
        aVar.f16177d.add(f24803f);
        androidx.work.m mVarA = aVar.d(j10, TimeUnit.SECONDS).a();
        N1.C cB = N1.C.b(S1.c().d());
        cB.getClass();
        cB.a(Collections.singletonList(mVarA));
    }

    public void a(C2622w2 c2622w2, C2607t2 c2607t2, Boolean bool) throws Throwable {
        J1.e("executeSubmitMediaFeedback worker");
        androidx.work.d.a aVar = new androidx.work.d.a();
        if (c2622w2 != null) {
            aVar.c(f24799b, c2622w2.toJsonString());
        }
        if (c2607t2 != null) {
            aVar.c(f24800c, c2607t2.i());
        }
        bool.getClass();
        aVar.f16082a.put(f24801d, bool);
        androidx.work.d inputData = aVar.a();
        androidx.work.m.a aVar2 = new androidx.work.m.a(SubmitMediaFeedbackWorker.class);
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        aVar2.f16176c.f8453e = inputData;
        androidx.work.m mVarA = aVar2.a();
        N1.C cB = N1.C.b(S1.c().b());
        cB.getClass();
        cB.a(Collections.singletonList(mVarA));
    }

    public void b() {
        N1.C cB = N1.C.b(S1.c().d());
        cB.getClass();
        cB.f4884d.a(new W1.c(cB, f24803f));
    }

    public void c() {
        J1.e("executeRetryMechanism worker");
        androidx.work.m mVarA = new androidx.work.m.a(RetryMechanismWorker.class).a();
        N1.C cB = N1.C.b(S1.c().b());
        cB.getClass();
        cB.a(Collections.singletonList(mVarA));
    }

    public void e() {
        long minutes;
        if (this.f24806a == null) {
            try {
                minutes = V.c().a().getSdkConfiguration().getMedalliaDigitalBrain().getAndroidBackoffDelay().longValue();
            } catch (Exception unused) {
                J1.b("using default value for repeatInterval");
                minutes = 0;
            }
            if (minutes < 15) {
                minutes = 15;
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (minutes > timeUnit.toMinutes(18000000L)) {
                J1.b("repeatInterval exceeds maximum value, using MAX_BACKOFF_MILLIS");
                minutes = timeUnit.toMinutes(18000000L);
            }
            androidx.work.m.a aVar = new androidx.work.m.a(CheckBackgroundWorker.class);
            BackoffPolicy backoffPolicy = BackoffPolicy.LINEAR;
            TimeUnit timeUnit2 = TimeUnit.MINUTES;
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(timeUnit2, "timeUnit");
            aVar.f16174a = true;
            V1.r rVar = aVar.f16176c;
            rVar.f8460l = backoffPolicy;
            long millis = timeUnit2.toMillis(minutes);
            String str = V1.r.f8448u;
            if (millis > 18000000) {
                androidx.work.l.e().h(str, "Backoff delay duration exceeds maximum value");
            }
            if (millis < 10000) {
                androidx.work.l.e().h(str, "Backoff delay duration less than minimum value");
            }
            rVar.f8461m = p174kotlin.ranges.b.d(millis, 10000L, 18000000L);
            Intrinsics.checkNotNullParameter(f24804g, "tag");
            aVar.f16177d.add(f24804g);
            this.f24806a = aVar.a();
            N1.C cB = N1.C.b(S1.c().d());
            androidx.work.m mVar = this.f24806a;
            cB.getClass();
            cB.a(Collections.singletonList(mVar));
        }
    }
}
