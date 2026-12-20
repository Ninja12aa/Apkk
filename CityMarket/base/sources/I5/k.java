package I5;

import Q5.C1018f;
import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends C0629a implements m {
    public k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate");
    }

    @Override // I5.m
    public final void A2(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(7, parcelM3);
    }

    @Override // I5.m
    public final void C(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(5, parcelM3);
    }

    @Override // I5.m
    public final void C1(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(11, parcelM3);
    }

    @Override // I5.m
    public final void E1(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(13, parcelM3);
    }

    @Override // I5.m
    public final boolean P(m mVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, mVar);
        Parcel parcelL = l(15, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.m
    public final void Z1(C1018f c1018f) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, c1018f);
        T3(19, parcelM3);
    }

    @Override // I5.m
    public final void b() {
        T3(1, M3());
    }

    @Override // I5.m
    public final void b3(C1018f c1018f) {
        Parcel parcelM3 = M3();
        u.c(parcelM3, c1018f);
        T3(21, parcelM3);
    }

    @Override // I5.m
    public final String d() {
        Parcel parcelL = l(2, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.m
    public final void g3(List list) {
        Parcel parcelM3 = M3();
        parcelM3.writeTypedList(list);
        T3(25, parcelM3);
    }

    @Override // I5.m
    public final void i2(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(17, parcelM3);
    }

    @Override // I5.m
    public final void m(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(9, parcelM3);
    }

    @Override // I5.m
    public final void o(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(23, parcelM3);
    }

    @Override // I5.m
    public final void v0(List list) {
        Parcel parcelM3 = M3();
        parcelM3.writeTypedList(list);
        T3(3, parcelM3);
    }

    @Override // I5.m
    public final int zzh() {
        Parcel parcelL = l(16, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }
}
