package P5;

import I5.C0629a;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends C0629a implements InterfaceC1006a {
    public m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // P5.InterfaceC1006a
    public final A5.b D(LatLngBounds latLngBounds, int i10) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, latLngBounds);
        parcelM3.writeInt(i10);
        return p246p8.a.f(l(10, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b K(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        return p246p8.a.f(l(5, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b L0(LatLng latLng) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, latLng);
        return p246p8.a.f(l(8, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b P2() {
        return p246p8.a.f(l(2, M3()));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b f1() {
        return p246p8.a.f(l(1, M3()));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b j3(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        return p246p8.a.f(l(4, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b k2(int i10, int i11, float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        parcelM3.writeInt(i10);
        parcelM3.writeInt(i11);
        return p246p8.a.f(l(6, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b x2(CameraPosition cameraPosition) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, cameraPosition);
        return p246p8.a.f(l(7, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b x3(LatLng latLng, float f10) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, latLng);
        parcelM3.writeFloat(f10);
        return p246p8.a.f(l(9, parcelM3));
    }

    @Override // P5.InterfaceC1006a
    public final A5.b y3(float f10, float f11) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        parcelM3.writeFloat(f11);
        return p246p8.a.f(l(3, parcelM3));
    }
}
