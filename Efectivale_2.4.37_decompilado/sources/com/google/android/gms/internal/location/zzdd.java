package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes.dex */
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new x();

    /* renamed from: b, reason: collision with root package name */
    LocationRequest f7683b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdd(LocationRequest locationRequest, List list, boolean z6, boolean z7, String str, boolean z8, boolean z9, String str2, long j6) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ClientIdentity clientIdentity = (ClientIdentity) it.next();
                    a2.q.a(workSource, clientIdentity.f7396b, clientIdentity.f7397e);
                }
            }
            aVar.h(workSource);
        }
        if (z6) {
            aVar.b(1);
        }
        if (z7) {
            aVar.g(2);
        }
        if (str != null) {
            aVar.f(str);
        } else if (str2 != null) {
            aVar.f(str2);
        }
        if (z8) {
            aVar.e(true);
        }
        if (z9) {
            aVar.d(true);
        }
        if (j6 != Long.MAX_VALUE) {
            aVar.c(j6);
        }
        this.f7683b = aVar.a();
    }

    public static zzdd t0(String str, LocationRequest locationRequest) {
        return new zzdd(locationRequest, null, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdd) {
            return t1.d.a(this.f7683b, ((zzdd) obj).f7683b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7683b.hashCode();
    }

    public final String toString() {
        return this.f7683b.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 1, this.f7683b, i6, false);
        u1.b.b(parcel, a7);
    }
}
