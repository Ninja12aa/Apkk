package p278r8;

import J8.h;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.common.ApiException;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import p246p8.b;

/* JADX INFO: compiled from: AutoInitRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35670a;

    public a(Context context) {
        this.f35670a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f35670a;
        try {
            int internalCode = ErrorEnum.SUCCESS.getInternalCode();
            String strB = null;
            try {
                b bVarA = b.a(context);
                Util.getAppId(context);
                strB = bVarA.b(null);
                HMSLog.i("AutoInit", "Push init succeed");
                if (TextUtils.isEmpty(strB)) {
                    return;
                }
            } catch (ApiException e10) {
                internalCode = e10.getStatusCode();
                HMSLog.e("AutoInit", "new Push init failed");
            }
            try {
                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                if (bundle == null || bundle.getString("com.huawei.hms.client.service.name:push") == null) {
                    HMSLog.i("AutoInit", "push kit sdk not exists");
                } else {
                    Intent intent = new Intent("com.huawei.push.action.MESSAGING_EVENT");
                    intent.setPackage(context.getPackageName());
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("message_type", "new_token");
                    bundle2.putString("device_token", strB);
                    bundle2.putInt("error", internalCode);
                    if (!new h().a(context, intent, bundle2)) {
                        HMSLog.e("AutoInit", "start service failed");
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                HMSLog.i("AutoInit", "push kit sdk not exists");
            }
        } catch (Exception e11) {
            HMSLog.e("AutoInit", "Push init failed", e11);
        }
    }
}
