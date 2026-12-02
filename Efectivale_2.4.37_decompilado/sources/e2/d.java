package e2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads_identifier.zzf;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
