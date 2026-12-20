package I5;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class B extends C0629a implements D {
    public B(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
    }

    @Override // I5.D
    public final void E3(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(15, parcelM3);
    }

    @Override // I5.D
    public final void F0(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(17, parcelM3);
    }

    @Override // I5.D
    public final void G3(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(13, parcelM3);
    }

    @Override // I5.D
    public final void N(LatLngBounds latLngBounds) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, latLngBounds);
        T3(9, parcelM3);
    }

    @Override // I5.D
    public final boolean R1(D d10) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, d10);
        Parcel parcelL = l(19, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.D
    public final void W1(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(5, parcelM3);
    }

    @Override // I5.D
    public final void Z2(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(11, parcelM3);
    }

    @Override // I5.D
    public final int a() {
        Parcel parcelL = l(20, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // I5.D
    public final void c(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(22, parcelM3);
    }

    @Override // I5.D
    public final void c2(LatLng latLng) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, latLng);
        T3(3, parcelM3);
    }

    @Override // I5.D
    public final LatLngBounds d() {
        Parcel parcelL = l(10, M3());
        LatLngBounds latLngBounds = (LatLngBounds) u.a(parcelL, LatLngBounds.CREATOR);
        parcelL.recycle();
        return latLngBounds;
    }

    @Override // I5.D
    public final LatLng e() {
        Parcel parcelL = l(4, M3());
        LatLng latLng = (LatLng) u.a(parcelL, LatLng.CREATOR);
        parcelL.recycle();
        return latLng;
    }

    @Override // I5.D
    public final void f() {
        T3(1, M3());
    }

    @Override // I5.D
    public final float h() {
        Parcel parcelL = l(7, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.D
    public final String j() {
        Parcel parcelL = l(2, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.D
    public final void p1(A5.b bVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, bVar);
        T3(21, parcelM3);
    }

    @Override // I5.D
    public final boolean q() {
        Parcel parcelL = l(16, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.D
    public final void u2(float f10, float f11) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        parcelM3.writeFloat(f11);
        T3(6, parcelM3);
    }

    @Override // I5.D
    public final boolean x() {
        Parcel parcelL = l(23, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.D
    public final float zzd() {
        Parcel parcelL = l(12, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.D
    public final float zze() {
        Parcel parcelL = l(8, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.D
    public final float zzf() {
        Parcel parcelL = l(18, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.D
    public final float zzh() {
        Parcel parcelL = l(14, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }
}
