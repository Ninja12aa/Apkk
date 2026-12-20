package N6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f5072a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        t tVar = this.f5072a;
        tVar.f5075b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        tVar.a().post(new p(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        t tVar = this.f5072a;
        tVar.f5075b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        tVar.a().post(new q(this));
    }
}
