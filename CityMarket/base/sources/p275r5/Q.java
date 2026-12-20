package p275r5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q implements InterfaceC3243l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBinder f35502e;

    public Q(IBinder iBinder) {
        this.f35502e = iBinder;
    }

    @Override // p275r5.InterfaceC3243l
    public final void S2(b0 b0Var, C3238g c3238g) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(b0Var);
            parcelObtain.writeInt(1);
            i0.a(c3238g, parcelObtain, 0);
            this.f35502e.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f35502e;
    }
}
