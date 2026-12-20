package K8;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: RemoteService.java */
/* JADX INFO: loaded from: classes3.dex */
public class n implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f4280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f4281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f4282c;

    public n(o oVar, Bundle bundle, Context context) {
        this.f4282c = oVar;
        this.f4280a = bundle;
        this.f4281b = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        HMSLog.i("RemoteService", "remote service onConnected");
        Messenger messenger = new Messenger(iBinder);
        o oVar = this.f4282c;
        oVar.f4284b = messenger;
        Message messageObtain = Message.obtain();
        messageObtain.setData(this.f4280a);
        try {
            oVar.f4284b.send(messageObtain);
        } catch (RemoteException unused) {
            HMSLog.i("RemoteService", "remote service message send failed");
        }
        HMSLog.i("RemoteService", "remote service unbindservice");
        this.f4281b.unbindService(oVar.f4283a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        HMSLog.i("RemoteService", "remote service onDisconnected");
        this.f4282c.f4284b = null;
    }
}
