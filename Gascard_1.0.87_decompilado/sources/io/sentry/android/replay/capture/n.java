package io.sentry.android.replay.capture;

import O2.AbstractC0242i7;
import android.content.res.AssetManager;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.view.FlutterCallbackInformation;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import java.util.Arrays;
import java.util.Date;
import kotlin.jvm.functions.Function2;
import m5.C1404b;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9574H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f9575L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9576M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f9577Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f9578X;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n(p pVar, Function2 function2, long j, ScreenshotRecorderConfig screenshotRecorderConfig) {
        this.f9576M = pVar;
        this.f9577Q = (G5.j) function2;
        this.f9575L = j;
        this.f9578X = screenshotRecorderConfig;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [G5.j, kotlin.jvm.functions.Function2] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9574H) {
            case 0:
                p pVar = (p) this.f9576M;
                ?? r12 = (G5.j) this.f9577Q;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f9578X;
                ReplayCache replayCache = pVar.f9539i;
                SentryOptions sentryOptions = pVar.f9581w;
                long j = this.f9575L;
                if (replayCache != null) {
                    r12.invoke(replayCache, Long.valueOf(j));
                }
                b bVar = pVar.f9540k;
                M5.d dVar = d.f9530v[1];
                bVar.getClass();
                G5.i.f("property", dVar);
                Date date = (Date) bVar.f9523a.get();
                if (date == null) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
                    return;
                }
                if (pVar.f9538h.get()) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
                    return;
                }
                if (screenshotRecorderConfig == null) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "Recorder config is not set, not capturing a segment", new Object[0]);
                    return;
                }
                if (j - date.getTime() >= sentryOptions.getSessionReplay().getSessionSegmentDuration()) {
                    l l4 = d.l(pVar, sentryOptions.getSessionReplay().getSessionSegmentDuration(), date, pVar.f(), pVar.d(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate());
                    if (l4 instanceof j) {
                        j jVar = (j) l4;
                        j.a(jVar, pVar.f9582x);
                        pVar.a(pVar.d() + 1);
                        pVar.k(jVar.f9565a.getTimestamp());
                    }
                }
                if (j - pVar.f9541l.get() >= sentryOptions.getSessionReplay().getSessionDuration()) {
                    sentryOptions.getReplayController().stop();
                    sentryOptions.getLogger().r(SentryLevel.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
                    return;
                }
                return;
            default:
                C1404b c1404b = (C1404b) this.f9576M;
                a5.d dVar2 = (a5.d) this.f9577Q;
                A.j jVar2 = (A.j) this.f9578X;
                String str = (String) dVar2.f5515e.f3251c;
                AssetManager assets = AbstractC0242i7.f2952a.getAssets();
                if (!c1404b.f11757H.get()) {
                    if (jVar2 != null) {
                        Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance, with args: " + Arrays.toString(jVar2.X()));
                        c1404b.f11759M = new W4.c(AbstractC0242i7.f2952a, jVar2.X());
                    } else {
                        Log.i("FLTFireBGExecutor", "Creating background FlutterEngine instance.");
                        c1404b.f11759M = new W4.c(AbstractC0242i7.f2952a, null);
                    }
                    FlutterCallbackInformation lookupCallbackInformation = FlutterCallbackInformation.lookupCallbackInformation(this.f9575L);
                    if (lookupCallbackInformation == null) {
                        Log.e("FLTFireBGExecutor", "Failed to find registered callback");
                        return;
                    }
                    X4.b bVar2 = c1404b.f11759M.f4929c;
                    MethodChannel methodChannel = new MethodChannel(bVar2, "plugins.flutter.io/firebase_messaging_background");
                    c1404b.f11758L = methodChannel;
                    methodChannel.b(c1404b);
                    bVar2.b(new C1567k(assets, str, lookupCallbackInformation, 21));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ n(C1404b c1404b, a5.d dVar, A.j jVar, long j) {
        this.f9576M = c1404b;
        this.f9577Q = dVar;
        this.f9578X = jVar;
        this.f9575L = j;
    }
}
