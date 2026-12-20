package S5;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A2 extends com.google.android.gms.internal.measurement.O4 implements C2 {
    public A2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // S5.C2
    public final void W(X5 x10) {
        Parcel parcelM3 = M3();
        com.google.android.gms.internal.measurement.Q4.b(parcelM3, x10);
        U3(parcelM3);
    }
}
