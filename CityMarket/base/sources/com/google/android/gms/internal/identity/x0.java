package com.google.android.gms.internal.identity;

import android.location.Location;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p259q5.C3220u;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 extends BinderC1530f implements IInterface {
    public x0() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.identity.BinderC1530f
    public final boolean l(int i10, Parcel parcel) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) u.a(parcel, Status.CREATOR);
        Location location = (Location) u.a(parcel, Location.CREATOR);
        u.c(parcel);
        C3220u.a(status, location, ((H) this).f17179e);
        return true;
    }
}
