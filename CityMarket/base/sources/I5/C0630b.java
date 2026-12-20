package I5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: I5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0630b extends C0629a implements InterfaceC0632d {
    public C0630b(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate");
    }

    @Override // I5.InterfaceC0632d
    public final boolean zzd() {
        Parcel parcelL = l(1, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }
}
