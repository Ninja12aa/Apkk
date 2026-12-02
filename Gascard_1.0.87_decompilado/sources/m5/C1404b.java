package m5;

import O2.AbstractC0242i7;
import O2.AbstractC0252j7;
import O3.w;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.messaging.FlutterFirebaseMessagingBackgroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404b implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f11757H = new AtomicBoolean(false);

    /* renamed from: L, reason: collision with root package name */
    public MethodChannel f11758L;

    /* renamed from: M, reason: collision with root package name */
    public W4.c f11759M;

    public final void a(Intent intent, CountDownLatch countDownLatch) {
        C1403a c1403a;
        if (this.f11759M == null) {
            Log.i("FLTFireBGExecutor", "A background message could not be handled in Dart as no onBackgroundMessage handler has been registered.");
            return;
        }
        if (countDownLatch != null) {
            c1403a = new C1403a(countDownLatch);
        } else {
            c1403a = null;
        }
        byte[] byteArrayExtra = intent.getByteArrayExtra("notification");
        if (byteArrayExtra != null) {
            Parcel obtain = Parcel.obtain();
            try {
                obtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
                obtain.setDataPosition(0);
                HashMap b6 = AbstractC0252j7.b(w.CREATOR.createFromParcel(obtain));
                MethodChannel methodChannel = this.f11758L;
                HashMap hashMap = new HashMap();
                hashMap.put("userCallbackHandle", Long.valueOf(AbstractC0242i7.f2952a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("user_callback_handle", 0L)));
                hashMap.put("message", b6);
                methodChannel.a("MessagingBackground#onMessage", hashMap, c1403a);
                return;
            } finally {
                obtain.recycle();
            }
        }
        Log.e("FLTFireBGExecutor", "RemoteMessage byte array not found in Intent.");
    }

    public final void b(long j, A.j jVar) {
        if (this.f11759M != null) {
            Log.e("FLTFireBGExecutor", "Background isolate already started.");
            return;
        }
        a5.d dVar = (a5.d) C1567k.B().f12438L;
        Handler handler = new Handler(Looper.getMainLooper());
        handler.post(new io.sentry.android.replay.capture.m(this, dVar, handler, jVar, j, 1));
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (methodCall.f7810a.equals("MessagingBackground#initialized")) {
            this.f11757H.set(true);
            List list = FlutterFirebaseMessagingBackgroundService.f7996a0;
            Log.i("FLTFireMsgService", "FlutterFirebaseMessagingBackgroundService started!");
            List list2 = FlutterFirebaseMessagingBackgroundService.f7996a0;
            synchronized (list2) {
                try {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        FlutterFirebaseMessagingBackgroundService.f7997b0.a((Intent) it.next(), null);
                    }
                    FlutterFirebaseMessagingBackgroundService.f7996a0.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            ((io.flutter.plugin.common.a) result).a(Boolean.TRUE);
            return;
        }
        ((io.flutter.plugin.common.a) result).b();
    }
}
