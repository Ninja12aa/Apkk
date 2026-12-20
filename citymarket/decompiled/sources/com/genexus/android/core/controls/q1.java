package com.genexus.android.core.controls;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.google.android.gms.auth.api.phone.SmsRetriever;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class q1 extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static final a f6962c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Activity f6963a;

    /* renamed from: b, reason: collision with root package name */
    private b f6964b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        private final boolean a(String str, String str2) {
            return Pattern.compile(str2).matcher(str).find();
        }

        public final String b(String str) {
            int X;
            CharSequence G0;
            aa.k.f(str, "message");
            if ((!a(str, "[a-zA-Z0-9.]+\\n\\n@[a-zA-Z0-9.]+\\s#[a-zA-Z0-9]+") && !a(str, "\\s#[a-zA-Z0-9]+$")) || (X = ha.r.X(str, "#", 0, false, 6, null)) <= 0) {
                return null;
            }
            String substring = str.substring(X + 1);
            aa.k.e(substring, "this as java.lang.String).substring(startIndex)");
            G0 = ha.r.G0(substring);
            return G0.toString();
        }
    }

    public interface b {
        void a();

        void b(Intent intent);
    }

    public q1(Activity activity) {
        this.f6963a = activity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(q1 q1Var, Task task) {
        aa.k.f(q1Var, "this$0");
        aa.k.f(task, "result");
        if (task.isSuccessful()) {
            return;
        }
        q1Var.d();
    }

    public final void b(b bVar) {
        aa.k.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Activity activity = this.f6963a;
        if (activity == null) {
            u3.g0.f34465j.i("SmsRetriever", "Client not started as Activity is null");
            return;
        }
        this.f6964b = bVar;
        y3.n.b(activity, this, new IntentFilter(SmsRetriever.SMS_RETRIEVED_ACTION), SmsRetriever.SEND_PERMISSION, null, 2);
        SmsRetriever.getClient(this.f6963a).startSmsUserConsent(null).addOnCompleteListener(new OnCompleteListener() { // from class: com.genexus.android.core.controls.p1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                q1.c(q1.this, task);
            }
        });
    }

    public final void d() {
        Activity activity = this.f6963a;
        if (activity != null) {
            activity.unregisterReceiver(this);
        }
        this.f6964b = null;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        b bVar;
        aa.k.f(context, "context");
        aa.k.f(intent, "intent");
        Bundle extras = intent.getExtras();
        if (!aa.k.a(intent.getAction(), SmsRetriever.SMS_RETRIEVED_ACTION) || extras == null) {
            return;
        }
        Status status = (Status) y3.f1.f(extras, "com.google.android.gms.auth.api.phone.EXTRA_STATUS", Status.class);
        int statusCode = status.getStatusCode();
        if (statusCode == 0) {
            Intent intent2 = (Intent) y3.f1.f(extras, SmsRetriever.EXTRA_CONSENT_INTENT, Intent.class);
            if (intent2 == null || (bVar = this.f6964b) == null) {
                return;
            }
            bVar.b(intent2);
            return;
        }
        if (statusCode == 15) {
            u3.g0.f34465j.v("SmsRetriever", "Waited 5 minutes for OTC to arrive but it didn't");
            b bVar2 = this.f6964b;
            if (bVar2 != null) {
                bVar2.a();
                return;
            }
            return;
        }
        u3.g0.f34465j.h("SmsRetriever", status.getStatusCode() + " - " + status.getStatusMessage());
    }
}
