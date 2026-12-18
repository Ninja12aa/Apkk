package e2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads_identifier.zzf;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d extends a implements zzf {
    /* JADX INFO: Access modifiers changed from: package-private */
    public d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean r(boolean z6) {
        Parcel O = O();
        c.a(O, true);
        Parcel D0 = D0(2, O);
        boolean b7 = c.b(D0);
        D0.recycle();
        return b7;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String zzc() {
        Parcel D0 = D0(1, O());
        String readString = D0.readString();
        D0.recycle();
        return readString;
    }
}
