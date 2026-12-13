package io.flutter.plugins.firebase.messaging;

import E2.e;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p2.b;

/* loaded from: classes.dex */
public class FlutterFirebaseMessagingBackgroundService extends a {

    /* renamed from: u, reason: collision with root package name */
    public static final List f12865u = Collections.synchronizedList(new LinkedList());

    /* renamed from: v, reason: collision with root package name */
    public static b f12866v;

    @Override // io.flutter.plugins.firebase.messaging.a, android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (f12866v == null) {
            f12866v = new b(26);
        }
        b bVar = f12866v;
        if (((AtomicBoolean) bVar.f14912b).get()) {
            return;
        }
        long j9 = e.f2049a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L);
        if (j9 != 0) {
            bVar.E(j9, null);
        }
    }
}
