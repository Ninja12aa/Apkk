package E5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends e implements g {
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    @Override // E5.g
    public final void q0(c cVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f1666f);
        int i10 = f.f1667a;
        parcelObtain.writeStrongBinder(cVar);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.f1665e.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
