package com.huawei.hms.support.api.push.service;

import K8.h;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.google.android.gms.internal.mlkit_common.z8;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.HMSPackageManager;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.ResourceLoaderUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class HmsMsgService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22970a = 0;

    public static class a extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f22971a;

        public a(Context context) {
            this.f22971a = context;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String string;
            Bundle data = message.getData();
            Context context = this.f22971a;
            if (Objects.equals(context.getApplicationContext().getPackageManager().getNameForUid(message.sendingUid), HMSPackageManager.getInstance(context).getHMSPackageName()) && data != null) {
                PackageManagerHelper.PackageStates hMSPackageStates = HMSPackageManager.getInstance(context).getHMSPackageStates();
                PackageManagerHelper.PackageStates packageStates = PackageManagerHelper.PackageStates.ENABLED;
                if (hMSPackageStates == packageStates) {
                    if (HMSPackageManager.getInstance(context).getHMSPackageStates() != packageStates) {
                        HMSLog.i("HmsMsgService", "service not start by hms");
                    } else {
                        HMSLog.i("HmsMsgService", "chose push type");
                        String string2 = null;
                        try {
                            string = data.getString("push_action");
                        } catch (Exception e10) {
                            HMSLog.i(BundleUtil.TAG, "getString exception" + e10.getMessage());
                            string = null;
                        }
                        if (Objects.equals(string, "com.huawei.push.msg.NOTIFY_MSG")) {
                            if (ResourceLoaderUtil.getmContext() == null) {
                                ResourceLoaderUtil.setmContext(context.getApplicationContext());
                            }
                            HMSLog.i("HmsMsgService", "invokeSelfShow");
                            int i10 = HmsMsgService.f22970a;
                            if (h.a(context)) {
                                Intent intent = new Intent();
                                intent.setAction("com.huawei.push.msg.NOTIFY_MSG");
                                intent.putExtra("selfshow_info", z8.d(data, "selfshow_info"));
                                intent.putExtra("selfshow_token", z8.d(data, "selfshow_token"));
                                intent.setPackage(z8.g(data, "push_package"));
                                B8.h.d(context, intent);
                                HMSLog.i("HmsMsgService", "invokeSelfShow done");
                            } else {
                                HMSLog.i("HmsMsgService", context.getPackageName() + " disable display notification.");
                            }
                        } else {
                            try {
                                string2 = data.getString("push_action");
                            } catch (Exception e11) {
                                HMSLog.i(BundleUtil.TAG, "getString exception" + e11.getMessage());
                            }
                            if (Objects.equals(string2, "com.huawei.push.msg.PASSBY_MSG")) {
                                HMSLog.i("HmsMsgService", "sendBroadcastToHms");
                                int i11 = HmsMsgService.f22970a;
                                try {
                                    Intent intent2 = new Intent();
                                    intent2.setAction("com.huawei.android.push.intent.RECEIVE");
                                    intent2.putExtra("msg_data", z8.d(data, "msg_data"));
                                    intent2.putExtra("device_token", z8.d(data, "device_token"));
                                    intent2.putExtra("msgIdStr", z8.g(data, "msgIdStr"));
                                    intent2.setFlags(32);
                                    intent2.setPackage(z8.g(data, "push_package"));
                                    context.sendBroadcast(intent2, context.getPackageName() + ".permission.PROCESS_PUSH_MSG");
                                    HMSLog.i("HmsMsgService", "send broadcast passby done");
                                } catch (SecurityException unused) {
                                    HMSLog.i("HmsMsgService", "send broadcast SecurityException");
                                } catch (Exception unused2) {
                                    HMSLog.i("HmsMsgService", "send broadcast Exception");
                                }
                            }
                        }
                    }
                }
            }
            super.handleMessage(message);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        HMSLog.i("HmsMsgService", "onBind");
        return new Messenger(new a(this)).getBinder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i10, int i11) {
        HMSLog.i("HmsMsgService", "Enter onStartCommand.");
        return 2;
    }
}
