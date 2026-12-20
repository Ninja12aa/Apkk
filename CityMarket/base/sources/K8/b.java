package K8;

import android.content.Context;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: HmsMessageService.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f4232c;

    public b(c cVar, String str, String str2) {
        this.f4232c = cVar;
        this.f4230a = str;
        this.f4231b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context applicationContext = this.f4232c.getApplicationContext();
        J8.f fVarE = J8.f.e(applicationContext);
        String str = this.f4230a;
        String strH = fVarE.h(str);
        String str2 = this.f4231b;
        if (str2.equals(strH)) {
            return;
        }
        HMSLog.i("HmsMessageService", "receive a new token, refresh the local token");
        J8.f.e(applicationContext).i(str, str2);
    }
}
