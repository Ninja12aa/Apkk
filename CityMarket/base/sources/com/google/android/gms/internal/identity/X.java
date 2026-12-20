package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.location.LocationRequest;
import java.util.Iterator;
import java.util.List;
import p275r5.C3235d;
import p275r5.C3246o;
import p291s5.a;
import p291s5.c;
import p370x5.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class X extends a {
    public static final Parcelable.Creator<X> CREATOR = new Y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocationRequest f17205a;

    public X(LocationRequest locationRequest, List list, boolean z10, boolean z11, boolean z12, boolean z13, String str, long j10) {
        WorkSource workSource;
        LocationRequest.a aVar = new LocationRequest.a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C3235d c3235d = (C3235d) it.next();
                    h.a(workSource, c3235d.f35549a, c3235d.f35550b);
                }
            }
            aVar.f19413m = workSource;
        }
        if (z10) {
            aVar.b(1);
        }
        if (z11) {
            aVar.f19411k = 2;
        }
        if (z12) {
            aVar.f19412l = true;
        }
        if (z13) {
            aVar.f19408h = true;
        }
        if (j10 != Long.MAX_VALUE) {
            aVar.d(j10);
        }
        this.f17205a = aVar.a();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof X) {
            return C3246o.a(this.f17205a, ((X) obj).f17205a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f17205a.hashCode();
    }

    public final String toString() {
        return this.f17205a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 1, this.f17205a, i10);
        c.q(iP, parcel);
    }
}
