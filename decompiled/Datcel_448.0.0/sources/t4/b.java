package t4;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public final class b implements d, IInterface {

    /* renamed from: a, reason: collision with root package name */
    public final IBinder f16303a;

    public b(IBinder iBinder) {
        this.f16303a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f16303a;
    }
}
