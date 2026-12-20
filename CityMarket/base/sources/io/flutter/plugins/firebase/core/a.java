package io.flutter.plugins.firebase.core;

import W5.C1246k;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Binder;
import android.util.Log;
import com.google.firebase.messaging.x;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1246k f29001d;

    public /* synthetic */ a(Object obj, boolean z10, C1246k c1246k, int i10) {
        this.f28998a = i10;
        this.f28999b = obj;
        this.f29000c = z10;
        this.f29001d = c1246k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28998a) {
            case 0:
                FlutterFirebaseCorePlugin.setAutomaticResourceManagementEnabled$lambda$0((String) this.f28999b, this.f29000c, this.f29001d);
                return;
            case 1:
                FlutterFirebaseCorePlugin.setAutomaticDataCollectionEnabled$lambda$0((String) this.f28999b, this.f29000c, this.f29001d);
                return;
            default:
                Context context = (Context) this.f28999b;
                C1246k c1246k = this.f29001d;
                try {
                    if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                        SharedPreferences.Editor editorEdit = x.a(context).edit();
                        editorEdit.putBoolean("proxy_notification_initialized", true);
                        editorEdit.apply();
                        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
                        if (this.f29000c) {
                            notificationManager.setNotificationDelegate("com.google.android.gms");
                        } else if ("com.google.android.gms".equals(notificationManager.getNotificationDelegate())) {
                            notificationManager.setNotificationDelegate(null);
                        }
                    } else {
                        Log.e("FirebaseMessaging", "error configuring notification delegate for package " + context.getPackageName());
                    }
                    return;
                } finally {
                    c1246k.d(null);
                }
        }
    }
}
