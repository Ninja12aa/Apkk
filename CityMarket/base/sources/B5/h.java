package B5;

import H5.o;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends H5.a implements IInterface {
    public h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final A5.b T3(A5.c cVar, String str, int i10) {
        Parcel parcelM3 = M3();
        o.b(parcelM3, cVar);
        parcelM3.writeString(str);
        parcelM3.writeInt(i10);
        return p246p8.a.f(l(2, parcelM3));
    }

    public final A5.b U3(A5.c cVar, String str, int i10) {
        Parcel parcelM3 = M3();
        o.b(parcelM3, cVar);
        parcelM3.writeString(str);
        parcelM3.writeInt(i10);
        return p246p8.a.f(l(4, parcelM3));
    }

    public final A5.b V3(A5.c cVar, String str, int i10, A5.c cVar2) {
        Parcel parcelM3 = M3();
        o.b(parcelM3, cVar);
        parcelM3.writeString(str);
        parcelM3.writeInt(i10);
        o.b(parcelM3, cVar2);
        return p246p8.a.f(l(8, parcelM3));
    }
}
