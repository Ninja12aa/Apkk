package I5;

import Q5.C1031t;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class v extends C0629a implements x {
    public v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // I5.x
    public final A5.b J2(String str) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        return p246p8.a.f(l(2, parcelM3));
    }

    @Override // I5.x
    public final A5.b S3(C1031t c1031t) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, c1031t);
        return p246p8.a.f(l(8, parcelM3));
    }

    @Override // I5.x
    public final A5.b X(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        return p246p8.a.f(l(5, parcelM3));
    }

    @Override // I5.x
    public final A5.b z0(Bitmap bitmap) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, bitmap);
        return p246p8.a.f(l(6, parcelM3));
    }

    @Override // I5.x
    public final A5.b zzd() {
        return p246p8.a.f(l(4, M3()));
    }
}
