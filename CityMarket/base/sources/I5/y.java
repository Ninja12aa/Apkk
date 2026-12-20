package I5;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class y extends C0629a implements A {
    public y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // I5.A
    public final void G0(LatLng latLng) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, latLng);
        T3(3, parcelM3);
    }

    @Override // I5.A
    public final void N1(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(7, parcelM3);
    }

    @Override // I5.A
    public final void T0(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(9, parcelM3);
    }

    @Override // I5.A
    public final int a() {
        Parcel parcelL = l(18, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // I5.A
    public final void c(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(19, parcelM3);
    }

    @Override // I5.A
    public final String d() {
        Parcel parcelL = l(2, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.A
    public final void d3(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(15, parcelM3);
    }

    @Override // I5.A
    public final void f() {
        T3(1, M3());
    }

    @Override // I5.A
    public final void k(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(13, parcelM3);
    }

    @Override // I5.A
    public final boolean k3(A a10) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, a10);
        Parcel parcelL = l(17, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.A
    public final void p(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(11, parcelM3);
    }

    @Override // I5.A
    public final void q2(double d10) {
        Parcel parcelM3 = M3();
        parcelM3.writeDouble(d10);
        T3(5, parcelM3);
    }
}
