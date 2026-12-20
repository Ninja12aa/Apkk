package p275r5;

import A5.b;
import H5.a;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends a implements s0 {
    public q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // p275r5.s0
    public final b zzd() {
        return p246p8.a.f(l(1, M3()));
    }

    @Override // p275r5.s0
    public final int zze() {
        Parcel parcelL = l(2, M3());
        int i10 = parcelL.readInt();
        parcelL.recycle();
        return i10;
    }
}
