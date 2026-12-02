package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.onesignal.OneSignalDbContract;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class FirebaseMessagingService extends h {

    /* renamed from: i, reason: collision with root package name */
    private static final Queue f10973i = new ArrayDeque(10);

    private boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue queue = f10973i;
        if (queue.contains(str)) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                String valueOf = String.valueOf(str);
                if (valueOf.length() != 0) {
                    "Received duplicate message: ".concat(valueOf);
                    return true;
                }
                return true;
            }
            return true;
        }
        if (queue.size() >= 10) {
            queue.remove();
        }
        queue.add(str);
        return false;
    }

    private void k(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (i0.t(extras)) {
            i0 i0Var = new i0(extras);
            ExecutorService c7 = o.c();
            try {
                if (new d(this, i0Var, c7).a()) {
                    return;
                }
                c7.shutdown();
                if (g0.A(intent)) {
                    g0.t(intent);
                }
            } finally {
                c7.shutdown();
            }
        }
        o(new RemoteMessage(extras));
    }

    private String l(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        if (stringExtra == null) {
            return intent.getStringExtra(OneSignalDbContract.InAppMessageTable.COLUMN_NAME_MESSAGE_ID);
        }
        return stringExtra;
    }

    private void m(Intent intent) {
        if (!j(intent.getStringExtra("google.message_id"))) {
            s(intent);
        }
    }

    private void s(Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra.hashCode()) {
            case -2062414158:
                if (stringExtra.equals("deleted_messages")) {
                    n();
                    return;
                }
                break;
            case 102161:
                if (stringExtra.equals("gcm")) {
                    g0.v(intent);
                    k(intent);
                    return;
                }
                break;
            case 814694033:
                if (stringExtra.equals("send_error")) {
                    r(l(intent), new q0(intent.getStringExtra("error")));
                    return;
                }
                break;
            case 814800675:
                if (stringExtra.equals("send_event")) {
                    p(intent.getStringExtra("google.message_id"));
                    return;
                }
                break;
        }
        if (stringExtra.length() != 0) {
            str = "Received message with unknown type: ".concat(stringExtra);
        } else {
            str = new String("Received message with unknown type: ");
        }
        Log.w("FirebaseMessaging", str);
    }

    @Override // com.google.firebase.messaging.h
    protected Intent c(Intent intent) {
        return r0.b().c();
    }

    @Override // com.google.firebase.messaging.h
    public void d(Intent intent) {
        String action = intent.getAction();
        if (!"com.google.android.c2dm.intent.RECEIVE".equals(action) && !"com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
                q(intent.getStringExtra("token"));
                return;
            }
            String valueOf = String.valueOf(intent.getAction());
            if (valueOf.length() != 0) {
                "Unknown intent action: ".concat(valueOf);
                return;
            }
            return;
        }
        m(intent);
    }

    public void n() {
    }

    public void o(RemoteMessage remoteMessage) {
    }

    public void p(String str) {
    }

    public void q(String str) {
    }

    public void r(String str, Exception exc) {
    }
}
