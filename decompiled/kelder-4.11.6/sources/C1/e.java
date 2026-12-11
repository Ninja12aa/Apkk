package C1;

import E1.k;
import X2.AbstractC0328t4;
import android.content.Context;
import android.content.IntentFilter;
import io.flutter.plugin.common.EventChannel;

/* loaded from: classes.dex */
public final class e implements EventChannel.StreamHandler {

    /* renamed from: S, reason: collision with root package name */
    public EventChannel f779S;

    /* renamed from: T, reason: collision with root package name */
    public Context f780T;

    /* renamed from: U, reason: collision with root package name */
    public k f781U;

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onCancel(Object obj) {
        k kVar;
        Context context = this.f780T;
        if (context == null || (kVar = this.f781U) == null) {
            return;
        }
        context.unregisterReceiver(kVar);
    }

    @Override // io.flutter.plugin.common.EventChannel.StreamHandler
    public final void onListen(Object obj, EventChannel.EventSink eventSink) {
        if (this.f780T == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("android.location.PROVIDERS_CHANGED");
        intentFilter.addAction("android.intent.action.PROVIDER_CHANGED");
        k kVar = new k(eventSink);
        this.f781U = kVar;
        AbstractC0328t4.c(this.f780T, kVar, intentFilter);
    }
}
