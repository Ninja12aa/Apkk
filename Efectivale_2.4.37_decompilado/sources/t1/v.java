package t1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.common.zzs;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class v extends h2.a implements zzag {
    /* JADX INFO: Access modifiers changed from: package-private */
    public v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final zzq L(zzo zzoVar) {
        Parcel D0 = D0();
        h2.c.c(D0, zzoVar);
        Parcel O = O(6, D0);
        zzq zzqVar = (zzq) h2.c.a(O, zzq.CREATOR);
        O.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final zzq V(zzo zzoVar) {
        Parcel D0 = D0();
        h2.c.c(D0, zzoVar);
        Parcel O = O(8, D0);
        zzq zzqVar = (zzq) h2.c.a(O, zzq.CREATOR);
        O.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean l(zzs zzsVar, IObjectWrapper iObjectWrapper) {
        Parcel D0 = D0();
        h2.c.c(D0, zzsVar);
        h2.c.d(D0, iObjectWrapper);
        Parcel O = O(5, D0);
        boolean e6 = h2.c.e(O);
        O.recycle();
        return e6;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean zzi() {
        Parcel O = O(7, D0());
        boolean e6 = h2.c.e(O);
        O.recycle();
        return e6;
    }
}
