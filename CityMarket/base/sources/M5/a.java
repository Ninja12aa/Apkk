package M5;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.2.1 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f4655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f4656f;

    public a(IBinder iBinder, String str) {
        this.f4655e = iBinder;
        this.f4656f = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4655e;
    }
}
