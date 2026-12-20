package E5;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.0 */
/* JADX INFO: loaded from: classes.dex */
public class e implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f1665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1666f;

    public e(IBinder iBinder, String str) {
        this.f1665e = iBinder;
        this.f1666f = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f1665e;
    }
}
