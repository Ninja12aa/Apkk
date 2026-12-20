package p018b2;

import android.content.Context;
import android.content.IntentFilter;
import io.flutter.plugin.common.EventChannel;
import p050d2.l;
import p270r0.a;

/* JADX INFO: compiled from: LocationServiceHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements EventChannel.StreamHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public EventChannel f16190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f16191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f16192c;

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        l lVar;
        Context context = this.f16191b;
        if (context == null || (lVar = this.f16192c) == null) {
            return;
        }
        context.unregisterReceiver(lVar);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        if (this.f16191b == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        l lVar = new l(eventSink);
        this.f16192c = lVar;
        a.d(this.f16191b, lVar, intentFilter, null);
    }
}
