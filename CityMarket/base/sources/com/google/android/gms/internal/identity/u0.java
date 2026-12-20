package com.google.android.gms.internal.identity;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 extends BinderC1530f implements IInterface {
    public u0() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        int i11 = 13;
        if (i10 == 1) {
            int i12 = parcel.readInt();
            parcel.createStringArray();
            u.c(parcel);
            F f10 = (F) this;
            if (i12 == 0 || (i12 >= 1000 && i12 < 1006)) {
                i11 = i12;
            }
            C3220u.a(new Status(i11), null, f10.f17176e);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            parcel.createStringArray();
            u.c(parcel);
            F f11 = (F) this;
            if (i13 == 0 || (i13 >= 1000 && i13 < 1006)) {
                i11 = i13;
            }
            C3220u.a(new Status(i11), null, f11.f17176e);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            u.c(parcel);
            F f12 = (F) this;
            if (i14 == 0 || (i14 >= 1000 && i14 < 1006)) {
                i11 = i14;
            }
            C3220u.a(new Status(i11), null, f12.f17176e);
        }
        return true;
    }
}
