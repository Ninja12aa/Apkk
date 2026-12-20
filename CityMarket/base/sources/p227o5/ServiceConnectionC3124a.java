package p227o5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.NonNull;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p275r5.C3247p;

/* JADX INFO: renamed from: o5.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public class ServiceConnectionC3124a implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33884a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedBlockingQueue f33885b = new LinkedBlockingQueue();

    @NonNull
    public final IBinder a(@NonNull TimeUnit timeUnit) throws TimeoutException {
        C3247p.g("BlockingServiceConnection.getServiceWithTimeout() called on main thread");
        if (this.f33884a) {
            throw new IllegalStateException("Cannot call get on this connection more than once");
        }
        this.f33884a = true;
        IBinder iBinder = (IBinder) this.f33885b.poll(10000L, timeUnit);
        if (iBinder != null) {
            return iBinder;
        }
        throw new TimeoutException("Timed out waiting for the service connection");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName componentName, @NonNull IBinder iBinder) {
        this.f33885b.add(iBinder);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName componentName) {
    }
}
