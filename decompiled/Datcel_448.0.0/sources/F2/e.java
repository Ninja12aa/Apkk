package F2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class e implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f2243a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    public IBinder f2244b;

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName name) {
        k.f(name, "name");
        this.f2243a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder serviceBinder) {
        k.f(name, "name");
        k.f(serviceBinder, "serviceBinder");
        this.f2244b = serviceBinder;
        this.f2243a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        k.f(name, "name");
    }
}
