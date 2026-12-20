package com.onesignal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* loaded from: classes3.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Class f25024a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f25025b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f25026c;

    public c0(Context context) {
        aa.k.f(context, "context");
        this.f25026c = context;
        this.f25024a = NotificationOpenedReceiver.class;
        this.f25025b = NotificationOpenedReceiverAndroid22AndOlder.class;
    }

    private final Intent c() {
        Intent intent = new Intent(this.f25026c, (Class<?>) this.f25025b);
        intent.addFlags(403177472);
        return intent;
    }

    private final Intent d() {
        return new Intent(this.f25026c, (Class<?>) this.f25024a);
    }

    public final PendingIntent a(int i10, Intent intent) {
        aa.k.f(intent, "oneSignalIntent");
        return PendingIntent.getActivity(this.f25026c, i10, intent, 201326592);
    }

    public final Intent b(int i10) {
        Intent addFlags = (Build.VERSION.SDK_INT >= 23 ? d() : c()).putExtra("androidNotificationId", i10).addFlags(603979776);
        aa.k.e(addFlags, "intent\n            .putE…Y_CLEAR_TOP\n            )");
        return addFlags;
    }
}
