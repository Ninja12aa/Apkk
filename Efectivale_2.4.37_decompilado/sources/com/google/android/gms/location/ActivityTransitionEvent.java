package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new m2.k();

    /* renamed from: b, reason: collision with root package name */
    private final int f7709b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7710e;

    /* renamed from: f, reason: collision with root package name */
    private final long f7711f;

    public ActivityTransitionEvent(int i6, int i7, long j6) {
        ActivityTransition.v0(i7);
        this.f7709b = i6;
        this.f7710e = i7;
        this.f7711f = j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        if (this.f7709b == activityTransitionEvent.f7709b && this.f7710e == activityTransitionEvent.f7710e && this.f7711f == activityTransitionEvent.f7711f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7709b), Integer.valueOf(this.f7710e), Long.valueOf(this.f7711f));
    }

    public int t0() {
        return this.f7709b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ActivityType " + this.f7709b);
        sb.append(" ");
        sb.append("TransitionType " + this.f7710e);
        sb.append(" ");
        sb.append("ElapsedRealTimeNanos " + this.f7711f);
        return sb.toString();
    }

    public long u0() {
        return this.f7711f;
    }

    public int v0() {
        return this.f7710e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, t0());
        u1.b.m(parcel, 2, v0());
        u1.b.q(parcel, 3, u0());
        u1.b.b(parcel, a7);
    }
}
