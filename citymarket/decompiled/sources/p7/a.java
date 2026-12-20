package p7;

import aa.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
final class a extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final z9.a f32660a;

    /* renamed from: b, reason: collision with root package name */
    private final z9.a f32661b;

    public a(z9.a aVar, z9.a aVar2) {
        k.f(aVar, "onNetworkAvailable");
        k.f(aVar2, "onNetworkUnavailable");
        this.f32660a = aVar;
        this.f32661b = aVar2;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean b10;
        k.f(context, "context");
        k.f(intent, "intent");
        b10 = e.b(context);
        (b10 ? this.f32660a : this.f32661b).b();
    }
}
