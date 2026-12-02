package io.sentry.android.replay.capture;

import O2.AbstractC0242i7;
import a5.RunnableC0677a;
import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import m5.C1404b;
import u.C1750j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9568H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ long f9569L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Object f9570M;

    /* renamed from: Q, reason: collision with root package name */
    public final /* synthetic */ Object f9571Q;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f9572X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f9573Y;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m(p pVar, long j, SentryId sentryId, ScreenshotRecorderConfig screenshotRecorderConfig, Function1 function1) {
        this.f9568H = 0;
        this.f9570M = pVar;
        this.f9569L = j;
        this.f9571Q = sentryId;
        this.f9572X = screenshotRecorderConfig;
        this.f9573Y = (G5.j) function1;
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.jvm.functions.Function1, G5.j] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9568H) {
            case 0:
                p pVar = (p) this.f9570M;
                SentryId sentryId = (SentryId) this.f9571Q;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f9572X;
                ?? r11 = (G5.j) this.f9573Y;
                b bVar = pVar.f9540k;
                M5.d dVar = d.f9530v[1];
                bVar.getClass();
                G5.i.f("property", dVar);
                Date date = (Date) bVar.f9523a.get();
                if (date != null) {
                    r11.invoke(d.l(pVar, this.f9569L - date.getTime(), date, sentryId, pVar.d(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate()));
                    return;
                }
                return;
            case 1:
                C1404b c1404b = (C1404b) this.f9570M;
                a5.d dVar2 = (a5.d) this.f9571Q;
                Handler handler = (Handler) this.f9572X;
                A.j jVar = (A.j) this.f9573Y;
                dVar2.e(AbstractC0242i7.f2952a);
                Context context = AbstractC0242i7.f2952a;
                n nVar = new n(c1404b, dVar2, jVar, this.f9569L);
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    if (dVar2.f5513c != null) {
                        if (dVar2.f5512b) {
                            handler.post(nVar);
                            return;
                        } else {
                            dVar2.f5517g.execute(new RunnableC0677a(dVar2, context, handler, nVar, 0));
                            return;
                        }
                    }
                    throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
                }
                throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
            default:
                C1750j c1750j = (C1750j) this.f9570M;
                ((CameraCaptureSession.CaptureCallback) c1750j.f13258b).onCaptureBufferLost((CameraCaptureSession) this.f9571Q, (CaptureRequest) this.f9572X, (Surface) this.f9573Y, this.f9569L);
                return;
        }
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, long j, int i6) {
        this.f9568H = i6;
        this.f9570M = obj;
        this.f9571Q = obj2;
        this.f9572X = obj3;
        this.f9573Y = obj4;
        this.f9569L = j;
    }
}
