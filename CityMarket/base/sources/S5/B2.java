package S5;

import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B2 extends com.google.android.gms.internal.measurement.P4 implements C2 {
    public B2() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.P4
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 2) {
            return false;
        }
        X5 x10 = (X5) com.google.android.gms.internal.measurement.Q4.a(parcel, X5.CREATOR);
        com.google.android.gms.internal.measurement.Q4.d(parcel);
        ((Z4) this).W(x10);
        return true;
    }
}
