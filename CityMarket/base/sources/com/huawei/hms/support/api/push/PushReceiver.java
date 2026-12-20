package com.huawei.hms.support.api.push;

import I8.AbstractC0635c;
import K8.m;
import K8.n;
import K8.o;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class PushReceiver extends BroadcastReceiver {

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f22966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Intent f22967b;

        private b(Context context, Intent intent) {
            this.f22966a = context;
            this.f22967b = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
            Intent intent2 = this.f22967b;
            intent.setPackage(intent2.getPackage());
            try {
                JSONObject jSONObjectA = PushReceiver.a(intent2);
                String strB = L8.a.b(jSONObjectA, "moduleName", "");
                int iA = L8.a.a(jSONObjectA, "msgType", 0);
                int iA2 = L8.a.a(jSONObjectA, "status", 0);
                if (ErrorEnum.SUCCESS.getInternalCode() != iA2) {
                    iA2 = ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode();
                }
                Bundle bundle = new Bundle();
                if ("Push".equals(strB) && iA == 1) {
                    bundle.putString("message_type", "delivery");
                    bundle.putString("message_id", L8.a.b(jSONObjectA, "msgId", ""));
                    bundle.putInt("error", iA2);
                    bundle.putString(CommonCode.MapKey.TRANSACTION_ID, L8.a.b(jSONObjectA, "transactionId", ""));
                } else {
                    if (intent2.getExtras() != null) {
                        bundle.putAll(intent2.getExtras());
                    }
                    bundle.putString("message_type", "received_message");
                    bundle.putString("message_id", intent2.getStringExtra("msgIdStr"));
                    bundle.putByteArray("message_body", intent2.getByteArrayExtra("msg_data"));
                    bundle.putString("device_token", AbstractC0635c.g(intent2.getByteArrayExtra("device_token")));
                    bundle.putInt("inputType", 1);
                    bundle.putString("message_proxy_type", intent2.getStringExtra("message_proxy_type"));
                }
                o oVar = new o();
                Context applicationContext = this.f22966a.getApplicationContext();
                oVar.f4283a = new n(oVar, bundle, applicationContext);
                HMSLog.i("RemoteService", "remote service bind service start");
                if (applicationContext.bindService(intent, oVar.f4283a, 1)) {
                    HMSLog.i("PushReceiver", "receive " + intent2.getAction() + " and start service success");
                    return;
                }
                HMSLog.e("PushReceiver", "receive " + intent2.getAction() + " and start service failed");
            } catch (RuntimeException unused) {
                HMSLog.e("PushReceiver", "handle push message occur exception.");
            }
        }
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f22968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Intent f22969b;

        private c(Context context, Intent intent) {
            this.f22968a = context;
            this.f22969b = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.f22968a;
            Intent intent = this.f22969b;
            try {
                byte[] byteArrayExtra = intent.getByteArrayExtra("device_token");
                if (byteArrayExtra != null && byteArrayExtra.length != 0) {
                    HMSLog.i("PushReceiver", "receive a push token: " + context.getPackageName());
                    Intent intent2 = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                    intent2.setPackage(intent.getPackage());
                    Bundle bundle = new Bundle();
                    bundle.putString("message_type", "new_token");
                    bundle.putString("device_token", AbstractC0635c.g(byteArrayExtra));
                    bundle.putString(CommonCode.MapKey.TRANSACTION_ID, intent.getStringExtra(CommonCode.MapKey.TRANSACTION_ID));
                    bundle.putString("subjectId", intent.getStringExtra("subjectId"));
                    bundle.putInt("error", intent.getIntExtra("error", ErrorEnum.SUCCESS.getInternalCode()));
                    bundle.putString("belongId", intent.getStringExtra("belongId"));
                    o oVar = new o();
                    Context applicationContext = context.getApplicationContext();
                    oVar.f4283a = new n(oVar, bundle, applicationContext);
                    HMSLog.i("RemoteService", "remote service bind service start");
                    if (applicationContext.bindService(intent2, oVar.f4283a, 1)) {
                        return;
                    }
                    HMSLog.e("PushReceiver", "receive " + intent.getAction() + " and start service failed");
                    return;
                }
                HMSLog.i("PushReceiver", "get a deviceToken, but it is null or empty");
            } catch (RejectedExecutionException unused) {
                HMSLog.e("PushReceiver", "execute task error");
            } catch (Exception unused2) {
                HMSLog.e("PushReceiver", "handle push token error");
            }
        }
    }

    public static JSONObject a(Intent intent) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(AbstractC0635c.g(intent.getByteArrayExtra("msg_data")));
        } catch (JSONException unused) {
            HMSLog.w("PushReceiver", "JSONException:parse message body failed.");
            jSONObject = null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject != null ? jSONObject.optJSONObject("msgContent") : null;
        String strB = L8.a.b(jSONObjectOptJSONObject, "data", null);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("psContent") : null;
        if (jSONObjectOptJSONObject == null || (TextUtils.isEmpty(strB) && jSONObjectOptJSONObject2 == null)) {
            return jSONObject;
        }
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            return new JSONObject(strB);
        } catch (JSONException unused2) {
            return null;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        if (intent == null || context == null) {
            return;
        }
        HMSLog.i("PushReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
        try {
            intent.getStringExtra("TestIntent");
            String action = intent.getAction();
            if (ResourceLoaderUtil.getmContext() == null) {
                ResourceLoaderUtil.setmContext(context.getApplicationContext());
            }
            if ("com.huawei.android.push.intent.REGISTRATION".equals(action)) {
                try {
                    if (!intent.hasExtra("device_token")) {
                        HMSLog.i("PushReceiver", "This message dose not sent by hwpush.");
                        return;
                    }
                    synchronized (m.f4278a) {
                        threadPoolExecutor = m.f4279b;
                    }
                    threadPoolExecutor.execute(new c(context, intent));
                    return;
                } catch (RuntimeException unused) {
                    HMSLog.e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
                    return;
                } catch (Exception unused2) {
                    HMSLog.e("PushReceiver", "handlePushTokenEvent execute task error");
                    return;
                }
            }
            if (!"com.huawei.android.push.intent.RECEIVE".equals(action)) {
                HMSLog.i("PushReceiver", "message can't be recognised.");
                return;
            }
            try {
                if (!intent.hasExtra("msg_data")) {
                    HMSLog.i("PushReceiver", "This push message dose not sent by hwpush.");
                    return;
                }
                synchronized (m.f4278a) {
                    threadPoolExecutor2 = m.f4279b;
                }
                threadPoolExecutor2.execute(new b(context, intent));
            } catch (RuntimeException unused3) {
                HMSLog.e("PushReceiver", "handlePushMessageEvent execute task runtime exception.");
            } catch (Exception unused4) {
                HMSLog.e("PushReceiver", "handlePushMessageEvent execute task error");
            }
        } catch (Exception unused5) {
            HMSLog.e("PushReceiver", "intent has some error");
        }
    }
}
