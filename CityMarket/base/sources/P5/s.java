package P5;

import I5.C0629a;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class s extends C0629a implements InterfaceC1010e {
    public s(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // P5.InterfaceC1010e
    public final boolean D3() {
        Parcel parcelL = l(9, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean E0() {
        Parcel parcelL = l(14, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean K0() {
        Parcel parcelL = l(13, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean h3() {
        Parcel parcelL = l(12, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean isCompassEnabled() {
        Parcel parcelL = l(10, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean isMapToolbarEnabled() {
        Parcel parcelL = l(19, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean isMyLocationButtonEnabled() {
        Parcel parcelL = l(11, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final boolean n0() {
        Parcel parcelL = l(15, M3());
        int i10 = I5.u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // P5.InterfaceC1010e
    public final void setCompassEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(2, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setMapToolbarEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(18, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setMyLocationButtonEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(3, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setRotateGesturesEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(7, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setScrollGesturesEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(4, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setTiltGesturesEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(6, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setZoomControlsEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(1, parcelM3);
    }

    @Override // P5.InterfaceC1010e
    public final void setZoomGesturesEnabled(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = I5.u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(5, parcelM3);
    }
}
