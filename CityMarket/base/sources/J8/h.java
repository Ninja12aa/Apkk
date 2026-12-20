package J8;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Messenger;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f3843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Messenger f3844b = null;

    public final boolean a(Context context, Intent intent, Bundle bundle) {
        Context applicationContext = context.getApplicationContext();
        this.f3843a = new g(this, bundle, applicationContext);
        HMSLog.i("RemoteService", "remote service bind service start");
        return applicationContext.bindService(intent, this.f3843a, 1);
    }
}
