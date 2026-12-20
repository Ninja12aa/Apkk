package I5;

import android.os.IBinder;
import android.os.Parcel;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends C0629a implements j {
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate");
    }

    @Override // I5.j
    public final void R2(List list) {
        Parcel parcelM3 = M3();
        parcelM3.writeList(list);
        T3(5, parcelM3);
    }

    @Override // I5.j
    public final int a() {
        Parcel parcelL = l(20, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // I5.j
    public final void c(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(21, parcelM3);
    }

    @Override // I5.j
    public final String e() {
        Parcel parcelL = l(2, M3());
        String string = parcelL.readString();
        parcelL.recycle();
        return string;
    }

    @Override // I5.j
    public final void g() {
        T3(1, M3());
    }

    @Override // I5.j
    public final void k(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(7, parcelM3);
    }

    @Override // I5.j
    public final void l2(List list) {
        Parcel parcelM3 = M3();
        parcelM3.writeTypedList(list);
        T3(3, parcelM3);
    }

    @Override // I5.j
    public final void o(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(9, parcelM3);
    }

    @Override // I5.j
    public final void p(int i10) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        T3(11, parcelM3);
    }

    @Override // I5.j
    public final void t(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(17, parcelM3);
    }

    @Override // I5.j
    public final void x1(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(13, parcelM3);
    }

    @Override // I5.j
    public final void y2(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(15, parcelM3);
    }

    @Override // I5.j
    public final boolean z3(j jVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, jVar);
        Parcel parcelL = l(19, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }
}
