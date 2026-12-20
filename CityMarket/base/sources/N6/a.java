package N6;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: com.google.android.play:review@@2.0.1 */
/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f5058e;

    public a(IBinder iBinder, String str) {
        this.f5058e = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5058e;
    }
}
