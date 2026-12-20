package J8;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: GetTokenTask.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f3834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f3835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f3836c;

    public d(e eVar, String str, String str2) {
        this.f3836c = eVar;
        this.f3834a = str;
        this.f3835b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f3836c;
        f fVarE = f.e(eVar.f3837g);
        String str = this.f3834a;
        String strH = fVarE.h(str);
        String str2 = this.f3835b;
        if (strH.equals(str2)) {
            return;
        }
        HMSLog.i("HmsInstanceId", "receive a new token, refresh the local token");
        f.e(eVar.f3837g).i(str, str2);
    }
}
