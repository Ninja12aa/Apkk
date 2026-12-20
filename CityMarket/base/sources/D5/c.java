package D5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends a implements e {
    public c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // D5.e
    public final String zzc() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        Parcel parcelL = l(1, parcelObtain);
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // D5.e
    public final boolean zze() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        int i10 = b.f1144a;
        parcelObtain.writeInt(1);
        Parcel parcelL = l(2, parcelObtain);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }
}
