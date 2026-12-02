package io.sentry.flutter;

import G5.i;
import android.util.Log;
import io.sentry.Sentry;
import io.sentry.android.core.Z;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9903H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ c f9904L;

    public /* synthetic */ b(c cVar, int i6) {
        this.f9903H = i6;
        this.f9904L = cVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, G5.o] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9903H) {
            case 0:
                c cVar = this.f9904L;
                try {
                    String sentryId = cVar.f9906L.getReplayId().toString();
                    i.e("toString(...)", sentryId);
                    ?? obj = new Object();
                    Sentry.configureScope(new Z(12, (Object) obj));
                    cVar.f9905H.replayStarted(sentryId, obj.f1130H);
                    return;
                } catch (Exception e5) {
                    Log.w("Sentry", "Failed to start replay recorder", e5);
                    return;
                }
            case 1:
                try {
                    this.f9904L.f9905H.replayPaused();
                    return;
                } catch (Exception e6) {
                    Log.w("Sentry", "Failed to pause replay recorder", e6);
                    return;
                }
            case 2:
                try {
                    this.f9904L.f9905H.replayStopped();
                    return;
                } catch (Exception e7) {
                    Log.w("Sentry", "Failed to stop replay recorder", e7);
                    return;
                }
            case 3:
                try {
                    this.f9904L.f9905H.replayResumed();
                    return;
                } catch (Exception e8) {
                    Log.w("Sentry", "Failed to resume replay recorder", e8);
                    return;
                }
            default:
                try {
                    this.f9904L.f9905H.replayReset();
                    return;
                } catch (Exception e9) {
                    Log.w("Sentry", "Failed to reset replay recorder", e9);
                    return;
                }
        }
    }
}
