package P6;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f5924a;

    public /* synthetic */ e(f fVar, d dVar) {
        this.f5924a = fVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f fVar = this.f5924a;
        fVar.f5927b.a("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        fVar.a().post(new C1012b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        f fVar = this.f5924a;
        fVar.f5927b.a("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        fVar.a().post(new c(this));
    }
}
