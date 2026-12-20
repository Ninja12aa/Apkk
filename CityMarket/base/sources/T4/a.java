package T4;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: BaseProxy.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f7948e;

    public a(IBinder iBinder) {
        this.f7948e = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f7948e;
    }
}
