package com.google.android.gms.internal.location;

import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class s0 extends i implements zzq {
    public s0() {
        super("com.google.android.gms.location.internal.ILocationStatusCallback");
    }

    @Override // com.google.android.gms.internal.location.i
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            Status status = (Status) m.a(parcel, Status.CREATOR);
            Location location = (Location) m.a(parcel, Location.CREATOR);
            m.b(parcel);
            p(status, location);
            return true;
        }
        return false;
    }
}
