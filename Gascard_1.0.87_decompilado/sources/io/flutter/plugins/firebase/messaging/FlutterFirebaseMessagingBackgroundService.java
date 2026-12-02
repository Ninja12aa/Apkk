package io.flutter.plugins.firebase.messaging;

import O2.AbstractC0242i7;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import m5.C1404b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FlutterFirebaseMessagingBackgroundService extends a {

    /* renamed from: a0, reason: collision with root package name */
    public static final List f7996a0 = Collections.synchronizedList(new LinkedList());

    /* renamed from: b0, reason: collision with root package name */
    public static C1404b f7997b0;

    @Override // io.flutter.plugins.firebase.messaging.a, android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (f7997b0 == null) {
            f7997b0 = new C1404b();
        }
        C1404b c1404b = f7997b0;
        if (!c1404b.f11757H.get()) {
            long j = AbstractC0242i7.f2952a.getSharedPreferences("io.flutter.firebase.messaging.callback", 0).getLong("callback_handle", 0L);
            if (j != 0) {
                c1404b.b(j, null);
            }
        }
    }
}
