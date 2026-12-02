package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import j$.util.DesugarCollections;
import java.util.List;
import m2.m;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new m();

    /* renamed from: b, reason: collision with root package name */
    private final List f7717b;

    /* renamed from: e, reason: collision with root package name */
    private Bundle f7718e;

    public ActivityTransitionResult(List list) {
        this.f7718e = null;
        t1.e.n(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i6 = 1; i6 < list.size(); i6++) {
                t1.e.a(((ActivityTransitionEvent) list.get(i6)).u0() >= ((ActivityTransitionEvent) list.get(i6 + (-1))).u0());
            }
        }
        this.f7717b = DesugarCollections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.f7717b.equals(((ActivityTransitionResult) obj).f7717b);
        }
        return false;
    }

    public int hashCode() {
        return this.f7717b.hashCode();
    }

    public List t0() {
        return this.f7717b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, t0(), false);
        u1.b.e(parcel, 2, this.f7718e, false);
        u1.b.b(parcel, a7);
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.f7718e = bundle;
    }
}
