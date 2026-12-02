package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class ActivityTransitionRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionRequest> CREATOR = new m2.l();

    /* renamed from: h, reason: collision with root package name */
    public static final Comparator f7712h = new d();

    /* renamed from: b, reason: collision with root package name */
    private final List f7713b;

    /* renamed from: e, reason: collision with root package name */
    private final String f7714e;

    /* renamed from: f, reason: collision with root package name */
    private final List f7715f;

    /* renamed from: g, reason: collision with root package name */
    private String f7716g;

    public ActivityTransitionRequest(List list, String str, List list2, String str2) {
        boolean z6;
        List unmodifiableList;
        t1.e.n(list, "transitions can't be null");
        if (list.size() > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "transitions can't be empty.");
        t1.e.m(list);
        TreeSet treeSet = new TreeSet(f7712h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActivityTransition activityTransition = (ActivityTransition) it.next();
            t1.e.b(treeSet.add(activityTransition), String.format("Found duplicated transition: %s.", activityTransition));
        }
        this.f7713b = DesugarCollections.unmodifiableList(list);
        this.f7714e = str;
        if (list2 == null) {
            unmodifiableList = Collections.EMPTY_LIST;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list2);
        }
        this.f7715f = unmodifiableList;
        this.f7716g = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ActivityTransitionRequest activityTransitionRequest = (ActivityTransitionRequest) obj;
            if (t1.d.a(this.f7713b, activityTransitionRequest.f7713b) && t1.d.a(this.f7714e, activityTransitionRequest.f7714e) && t1.d.a(this.f7716g, activityTransitionRequest.f7716g) && t1.d.a(this.f7715f, activityTransitionRequest.f7715f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int i7;
        int hashCode = this.f7713b.hashCode() * 31;
        String str = this.f7714e;
        int i8 = 0;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        int i9 = (hashCode + i6) * 31;
        List list = this.f7715f;
        if (list != null) {
            i7 = list.hashCode();
        } else {
            i7 = 0;
        }
        int i10 = (i9 + i7) * 31;
        String str2 = this.f7716g;
        if (str2 != null) {
            i8 = str2.hashCode();
        }
        return i10 + i8;
    }

    public String toString() {
        return "ActivityTransitionRequest [mTransitions=" + String.valueOf(this.f7713b) + ", mTag='" + this.f7714e + "', mClients=" + String.valueOf(this.f7715f) + ", mAttributionTag=" + this.f7716g + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 1, this.f7713b, false);
        u1.b.v(parcel, 2, this.f7714e, false);
        u1.b.z(parcel, 3, this.f7715f, false);
        u1.b.v(parcel, 4, this.f7716g, false);
        u1.b.b(parcel, a7);
    }
}
