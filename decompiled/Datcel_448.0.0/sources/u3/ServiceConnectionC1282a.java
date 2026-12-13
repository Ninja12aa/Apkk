package u3;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.gms.common.internal.D;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: u3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC1282a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public boolean f16528a = false;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue f16529b = new LinkedBlockingQueue();

    public final IBinder a() {
        D.f("BlockingServiceConnection.getService() called on main thread");
        if (this.f16528a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f16528a = true;
        return (IBinder) this.f16529b.take();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f16529b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
