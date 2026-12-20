package I5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends C0629a implements p {
    public n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
    }

    @Override // I5.p
    public final void N0(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(10, parcelM3);
    }

    @Override // I5.p
    public final void O(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(4, parcelM3);
    }

    @Override // I5.p
    public final void V0(float f10) {
        Parcel parcelM3 = M3();
        parcelM3.writeFloat(f10);
        T3(12, parcelM3);
    }

    @Override // I5.p
    public final void a() {
        T3(1, M3());
    }

    @Override // I5.p
    public final boolean b() {
        Parcel parcelL = l(7, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.p
    public final boolean d2(p pVar) {
        Parcel parcelM3 = M3();
        u.d(parcelM3, pVar);
        Parcel parcelL = l(8, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.p
    public final boolean g() {
        Parcel parcelL = l(11, M3());
        int i10 = u.f2924a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // I5.p
    public final void z(boolean z10) {
        Parcel parcelM3 = M3();
        int i10 = u.f2924a;
        parcelM3.writeInt(z10 ? 1 : 0);
        T3(6, parcelM3);
    }

    @Override // I5.p
    public final float zzd() {
        Parcel parcelL = l(13, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.p
    public final float zze() {
        Parcel parcelL = l(5, M3());
        float f10 = parcelL.readFloat();
        parcelL.recycle();
        return f10;
    }

    @Override // I5.p
    public final int zzf() {
        Parcel parcelL = l(9, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }

    @Override // I5.p
    public final void zzh() {
        T3(2, M3());
    }
}
