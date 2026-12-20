package p275r5;

import A5.c;
import H5.a;
import H5.o;
import android.os.IBinder;
import android.os.Parcel;
import p227o5.A;
import p227o5.C;
import p227o5.E;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S extends a implements U {
    public S(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // p275r5.U
    public final C A1(A a10) {
        Parcel parcelM3 = M3();
        int i10 = o.f2822a;
        parcelM3.writeInt(1);
        a10.writeToParcel(parcelM3, 0);
        Parcel parcelL = l(6, parcelM3);
        C c10 = (C) o.a(parcelL, C.CREATOR);
        parcelL.recycle();
        return c10;
    }

    @Override // p275r5.U
    public final C D2(A a10) {
        Parcel parcelM3 = M3();
        int i10 = o.f2822a;
        parcelM3.writeInt(1);
        a10.writeToParcel(parcelM3, 0);
        Parcel parcelL = l(8, parcelM3);
        C c10 = (C) o.a(parcelL, C.CREATOR);
        parcelL.recycle();
        return c10;
    }

    @Override // p275r5.U
    public final boolean h() {
        Parcel parcelL = l(7, M3());
        int i10 = o.f2822a;
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }

    @Override // p275r5.U
    public final boolean z1(E e10, c cVar) {
        Parcel parcelM3 = M3();
        int i10 = o.f2822a;
        parcelM3.writeInt(1);
        e10.writeToParcel(parcelM3, 0);
        o.b(parcelM3, cVar);
        Parcel parcelL = l(5, parcelM3);
        boolean z10 = parcelL.readInt() != 0;
        parcelL.recycle();
        return z10;
    }
}
