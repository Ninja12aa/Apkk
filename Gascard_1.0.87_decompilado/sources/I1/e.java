package I1;

import G5.i;
import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f1465a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    public IBinder f1466b;

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        i.f("name", componentName);
        this.f1465a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        i.f("name", componentName);
        i.f("serviceBinder", iBinder);
        this.f1466b = iBinder;
        this.f1465a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        i.f("name", componentName);
    }
}
