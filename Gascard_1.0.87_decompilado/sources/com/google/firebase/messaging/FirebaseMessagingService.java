package com.google.firebase.messaging;

import D2.a;
import O2.AbstractC0291n6;
import O2.AbstractC0329r5;
import O3.AbstractServiceC0419g;
import Q3.c;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import q2.C1567k;
import r2.C1635b;
import r2.m;
import r2.o;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class FirebaseMessagingService extends AbstractServiceC0419g {

    /* renamed from: Z, reason: collision with root package name */
    public static final ArrayDeque f7098Z = new ArrayDeque(10);

    /* renamed from: Y, reason: collision with root package name */
    public C1635b f7099Y;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a4  */
    @Override // O3.AbstractServiceC0419g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Intent intent) {
        C1635b c1635b;
        Integer num;
        int i6;
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                c(intent.getStringExtra("token"));
                return;
            }
            Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
            return;
        }
        String stringExtra = intent.getStringExtra("google.message_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            ArrayDeque arrayDeque = f7098Z;
            if (arrayDeque.contains(stringExtra)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Received duplicate message: " + stringExtra);
                }
                if (this.f7099Y == null) {
                    this.f7099Y = new C1635b(getApplicationContext());
                }
                c1635b = this.f7099Y;
                if (c1635b.f12495c.n() < 233700000) {
                    Bundle bundle = new Bundle();
                    String stringExtra2 = intent.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent.getStringExtra("message_id");
                    }
                    bundle.putString("google.message_id", stringExtra2);
                    if (intent.hasExtra("google.product_id")) {
                        num = Integer.valueOf(intent.getIntExtra("google.product_id", 0));
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        bundle.putInt("google.product_id", num.intValue());
                    }
                    o b6 = o.b(c1635b.f12494b);
                    synchronized (b6) {
                        i6 = b6.f12531a;
                        b6.f12531a = i6 + 1;
                    }
                    b6.c(new m(i6, 3, bundle, 0));
                    return;
                }
                AbstractC0291n6.d(new IOException("SERVICE_NOT_AVAILABLE"));
                return;
            }
            if (arrayDeque.size() >= 10) {
                arrayDeque.remove();
            }
            arrayDeque.add(stringExtra);
        }
        String stringExtra3 = intent.getStringExtra("message_type");
        if (stringExtra3 == null) {
            stringExtra3 = "gcm";
        }
        char c6 = 65535;
        switch (stringExtra3.hashCode()) {
            case -2062414158:
                if (stringExtra3.equals("deleted_messages")) {
                    c6 = 0;
                    break;
                }
                break;
            case 102161:
                if (stringExtra3.equals("gcm")) {
                    c6 = 1;
                    break;
                }
                break;
            case 814694033:
                if (stringExtra3.equals("send_error")) {
                    c6 = 2;
                    break;
                }
                break;
            case 814800675:
                if (stringExtra3.equals("send_event")) {
                    c6 = 3;
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                break;
            case 1:
                AbstractC0329r5.b(intent);
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                extras.remove("androidx.content.wakelockid");
                if (c.z(extras)) {
                    c cVar = new c(extras);
                    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new a("Firebase-Messaging-Network-Io"));
                    try {
                        if (!new C1567k(this, cVar, newSingleThreadExecutor).A()) {
                            newSingleThreadExecutor.shutdown();
                            if (AbstractC0329r5.d(intent)) {
                                AbstractC0329r5.c("_nf", intent.getExtras());
                                break;
                            }
                        } else {
                            break;
                        }
                    } finally {
                        newSingleThreadExecutor.shutdown();
                    }
                }
                break;
            case 2:
                if (intent.getStringExtra("google.message_id") == null) {
                    intent.getStringExtra("message_id");
                }
                String stringExtra4 = intent.getStringExtra("error");
                new Exception(stringExtra4);
                if (stringExtra4 != null) {
                    stringExtra4.toLowerCase(Locale.US).getClass();
                    break;
                }
                break;
            case 3:
                intent.getStringExtra("google.message_id");
                break;
            default:
                Log.w("FirebaseMessaging", "Received message with unknown type: ".concat(stringExtra3));
                break;
        }
        if (this.f7099Y == null) {
        }
        c1635b = this.f7099Y;
        if (c1635b.f12495c.n() < 233700000) {
        }
    }

    public void c(String str) {
    }
}
