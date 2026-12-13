package j3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: j3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858a implements InterfaceC0860c {

    /* renamed from: a, reason: collision with root package name */
    public IBinder f13381a;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f13381a;
    }

    public final Bundle g(Bundle bundle) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            this.f13381a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            return obtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(obtain2) : null;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }
}
