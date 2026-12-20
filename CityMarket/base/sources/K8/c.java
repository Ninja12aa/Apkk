package K8;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.support.api.client.Status;
import com.huawei.hms.support.api.entity.push.PushNaming;
import com.huawei.hms.support.hianalytics.HiAnalyticsClient;
import com.huawei.hms.support.log.HMSLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HmsMessageService.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Messenger f4233a = new Messenger(new g(new a(this, null)));

    /* JADX INFO: compiled from: HmsMessageService.java */
    public class a implements g.a {
        private a() {
        }

        public /* synthetic */ a(c cVar, b bVar) {
            this();
        }

        @Override // K8.g.a
        public final void a(Message message) {
            if (message == null) {
                HMSLog.e("HmsMessageService", "receive message is null");
                return;
            }
            HMSLog.i("HmsMessageService", "handle message start...");
            Bundle data = Message.obtain(message).getData();
            if (data != null) {
                Intent intent = new Intent();
                intent.putExtras(data);
                intent.putExtra("inputType", data.getInt("inputType", -1));
                c.this.g(intent);
            }
        }
    }

    public final void a(int i10, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "null";
        }
        HiAnalyticsClient.reportExit(getApplicationContext(), str, str2, Status.SUCCESS.getStatusCode(), i10, 61300301);
    }

    public final void b(Intent intent, String str) {
        ErrorEnum errorEnum = ErrorEnum.SUCCESS;
        int intExtra = intent.getIntExtra("error", errorEnum.getInternalCode());
        a(intExtra, PushNaming.GETTOKEN_ASYNC_RSP, str);
        String stringExtra = intent.getStringExtra("subjectId");
        String stringExtra2 = intent.getStringExtra("message_proxy_type");
        HMSLog.i("HmsMessageService", "doOnNewToken:transactionId = " + str + " , internalCode = " + intExtra + ",subjectId:" + stringExtra + ",proxyType:" + stringExtra2);
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(stringExtra)) {
            bundle.putString("subject_id", stringExtra);
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            bundle.putString("proxy_type", stringExtra2);
        }
        int i10 = 0;
        if (intExtra != errorEnum.getInternalCode()) {
            HMSLog.i("HmsMessageService", "Apply token failed, subId: " + stringExtra);
            synchronized (this) {
                try {
                    Context applicationContext = getApplicationContext();
                    boolean zIsEmpty = TextUtils.isEmpty(J8.f.e(applicationContext).b(applicationContext.getPackageName()));
                    if (bundle.isEmpty() && !zIsEmpty) {
                        HMSLog.i("HmsMessageService", "onTokenError to host app.");
                        new K8.a(intExtra);
                        J8.f.e(applicationContext).c(applicationContext.getPackageName());
                    }
                    if (TextUtils.isEmpty(stringExtra)) {
                        String strB = J8.f.e(applicationContext).b("subjectId");
                        String[] strArrSplit = TextUtils.isEmpty(strB) ? new String[0] : strB.split(",");
                        if (strArrSplit != null && strArrSplit.length != 0) {
                            while (i10 < strArrSplit.length) {
                                new Bundle().putString("subject_id", strArrSplit[i10]);
                                HMSLog.i("HmsMessageService", "onTokenError to sub app, subjectId:" + strArrSplit[i10]);
                                new K8.a(intExtra);
                                i10++;
                            }
                            J8.f.e(applicationContext).c("subjectId");
                        }
                        HMSLog.i("HmsMessageService", "onTokenError to host app with bundle.");
                        new K8.a(intExtra);
                        return;
                    }
                    HMSLog.i("HmsMessageService", "onTokenError to sub app, subjectId:" + stringExtra);
                    new K8.a(intExtra);
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        HMSLog.i("HmsMessageService", "Apply token OnNewToken, subId: " + stringExtra);
        synchronized (this) {
            try {
                String stringExtra3 = intent.getStringExtra("device_token");
                if (!TextUtils.isEmpty(stringExtra3)) {
                    p326u8.a.a(new b(this, stringExtra, stringExtra3));
                }
                Context applicationContext2 = getApplicationContext();
                boolean zIsEmpty2 = TextUtils.isEmpty(J8.f.e(applicationContext2).b(applicationContext2.getPackageName()));
                if (bundle.isEmpty() && !zIsEmpty2) {
                    HMSLog.i("HmsMessageService", "onNewToken to host app.");
                    j(stringExtra3);
                    J8.f.e(applicationContext2).c(applicationContext2.getPackageName());
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    String strB2 = J8.f.e(applicationContext2).b("subjectId");
                    String[] strArrSplit2 = TextUtils.isEmpty(strB2) ? new String[0] : strB2.split(",");
                    if (strArrSplit2 != null && strArrSplit2.length != 0) {
                        while (i10 < strArrSplit2.length) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("subject_id", strArrSplit2[i10]);
                            HMSLog.i("HmsMessageService", "onNewToken to sub app, subjectId:" + strArrSplit2[i10]);
                            i(bundle2, stringExtra3);
                            String str2 = strArrSplit2[i10];
                            if (!TextUtils.isEmpty(stringExtra3)) {
                                p326u8.a.a(new b(this, str2, stringExtra3));
                            }
                            i10++;
                        }
                        J8.f.e(applicationContext2).c("subjectId");
                    }
                    HMSLog.i("HmsMessageService", "onNewToken to host app with bundle.");
                    bundle.putString("belongId", intent.getStringExtra("belongId"));
                    i(bundle, stringExtra3);
                    return;
                }
                HMSLog.i("HmsMessageService", "onNewToken to sub app, subjectId:" + stringExtra);
                i(bundle, stringExtra3);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(int i10, String str, String str2) {
        HMSLog.i("HmsMessageService", "onSendError, message id:" + str2 + " error:" + i10 + ", transactionId: " + str);
        a(i10, PushNaming.UPSEND_MSG_ASYNC_RSP, str);
        new e(i10);
    }

    public final void d(Intent intent) {
        HMSLog.i("HmsMessageService", "parse batch response.");
        String stringExtra = intent.getStringExtra("batchMsgbody");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(stringExtra);
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String strOptString = jSONObject.optString("transactionId");
                String strOptString2 = jSONObject.optString("msgId");
                int iOptInt = jSONObject.optInt("ret", ErrorEnum.ERROR_UNKNOWN.getInternalCode());
                if (ErrorEnum.SUCCESS.getInternalCode() == iOptInt) {
                    e(strOptString, strOptString2);
                } else {
                    c(iOptInt, strOptString, strOptString2);
                }
            }
        } catch (JSONException unused) {
            HMSLog.w("HmsMessageService", "parse batch response failed.");
        }
    }

    public final void e(String str, String str2) {
        HMSLog.i("HmsMessageService", "onMessageSent, message id:" + str2 + ", transactionId: " + str);
        a(ErrorEnum.SUCCESS.getInternalCode(), PushNaming.UPSEND_MSG_ASYNC_RSP, str);
    }

    public final void f(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("message_id", intent.getStringExtra("message_id"));
        bundle.putByteArray("message_body", intent.getByteArrayExtra("message_body"));
        bundle.putString("device_token", intent.getStringExtra("device_token"));
        if (intent.getIntExtra("inputType", -1) == 1) {
            bundle.putInt("inputType", 1);
        }
        h(new d(bundle));
    }

    public final void g(Intent intent) {
        if (intent == null) {
            HMSLog.e("HmsMessageService", "receive message is null");
            return;
        }
        try {
            String stringExtra = intent.getStringExtra("message_id");
            String stringExtra2 = intent.getStringExtra("message_type");
            String stringExtra3 = intent.getStringExtra(CommonCode.MapKey.TRANSACTION_ID);
            if ("new_token".equals(stringExtra2)) {
                HMSLog.i("HmsMessageService", "onNewToken");
                b(intent, stringExtra3);
            } else if ("received_message".equals(stringExtra2)) {
                HMSLog.i("HmsMessageService", "onMessageReceived, message id:" + stringExtra);
                a(ErrorEnum.SUCCESS.getInternalCode(), PushNaming.RECEIVE_MSG_RSP, stringExtra);
                f(intent);
            } else if ("sent_message".equals(stringExtra2)) {
                e(stringExtra3, stringExtra);
            } else if ("send_error".equals(stringExtra2)) {
                c(intent.getIntExtra("error", ErrorEnum.ERROR_UNKNOWN.getInternalCode()), stringExtra3, stringExtra);
            } else if ("delivery".equals(stringExtra2)) {
                int intExtra = intent.getIntExtra("error", ErrorEnum.ERROR_APP_SERVER_NOT_ONLINE.getInternalCode());
                HMSLog.i("HmsMessageService", "onMessageDelivery, message id:" + stringExtra + ", status:" + intExtra + ", transactionId: " + stringExtra3);
                a(intExtra, PushNaming.UPSEND_RECEIPT, stringExtra3);
                new e(intExtra);
            } else if ("server_deleted_message".equals(stringExtra2)) {
                HMSLog.i("HmsMessageService", "delete message, message id:" + stringExtra);
            } else if ("batchSent".equals(stringExtra2)) {
                d(intent);
            } else {
                HMSLog.e("HmsMessageService", "Receive unknown message: " + stringExtra2);
            }
        } catch (RuntimeException e10) {
            HMSLog.e("HmsMessageService", "handle intent RuntimeException: " + e10.getMessage());
        } catch (Exception e11) {
            p246p8.a.k(e11, new StringBuilder("handle intent exception: "), "HmsMessageService");
        }
    }

    public void h(d dVar) {
    }

    public void i(Bundle bundle, String str) {
    }

    public void j(String str) {
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        HMSLog.i("HmsMessageService", "start to bind");
        return this.f4233a.getBinder();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        HMSLog.i("HmsMessageService", "start to destroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        HMSLog.i("HmsMessageService", "start to command , startId = " + i11);
        g(intent);
        return 2;
    }
}
