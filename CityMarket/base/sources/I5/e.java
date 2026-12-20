package I5;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends C0629a implements g {
    public e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // I5.g
    public final void B(String str) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        T3(5, parcelM3);
    }

    @Override // I5.g
    public final void B0(A5.b bVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, bVar);
        T3(18, parcelM3);
    }

    @Override // I5.g
    public final void Q(float f10, float f11) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        parcelM3.writeFloat(f11);
        T3(24, parcelM3);
    }

    @Override // I5.g
    public final void V(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(14, parcelM3);
    }

    @Override // I5.g
    public final void V1(float f10, float f11) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        parcelM3.writeFloat(f11);
        T3(19, parcelM3);
    }

    @Override // I5.g
    public final boolean a0(g gVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, gVar);
        Parcel parcelL = l(16, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.g
    public final String d() {
        Parcel parcelL = l(8, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.g
    public final String e() {
        Parcel parcelL = l(2, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.g
    public final void f() {
        T3(12, M3());
    }

    @Override // I5.g
    public final void g() {
        T3(1, M3());
    }

    @Override // I5.g
    public final int h() {
        Parcel parcelL = l(17, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // I5.g
    public final LatLng i() {
        Parcel parcelL = l(4, M3());
        LatLng latLng = (LatLng) u.a(parcelL, LatLng.CREATOR);
        parcelL.recycle();
        return latLng;
    }

    @Override // I5.g
    public final String j() {
        Parcel parcelL = l(6, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.g
    public final void j1(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(20, parcelM3);
    }

    @Override // I5.g
    public final void k(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(22, parcelM3);
    }

    @Override // I5.g
    public final void m(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(27, parcelM3);
    }

    @Override // I5.g
    public final void n() {
        T3(11, M3());
    }

    @Override // I5.g
    public final void o2(String str) {
        Parcel parcelM3 = M3();
        parcelM3.writeString(str);
        T3(7, parcelM3);
    }

    @Override // I5.g
    public final void p0(LatLng latLng) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, latLng);
        T3(3, parcelM3);
    }

    @Override // I5.g
    public final void t(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(9, parcelM3);
    }

    @Override // I5.g
    public final void v3(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(25, parcelM3);
    }

    @Override // I5.g
    public final boolean w() {
        Parcel parcelL = l(13, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }
}
