package G5;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f2412e;

    public a(IBinder iBinder, String str) {
        this.f2412e = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f2412e;
    }
}
