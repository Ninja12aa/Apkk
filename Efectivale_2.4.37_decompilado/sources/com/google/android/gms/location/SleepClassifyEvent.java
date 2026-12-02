package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
/* loaded from: classes.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new m2.e();

    /* renamed from: b, reason: collision with root package name */
    private final int f7795b;

    /* renamed from: e, reason: collision with root package name */
    private final int f7796e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7797f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7798g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7799h;

    /* renamed from: i, reason: collision with root package name */
    private final int f7800i;

    /* renamed from: j, reason: collision with root package name */
    private final int f7801j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f7802k;

    /* renamed from: l, reason: collision with root package name */
    private final int f7803l;

    public SleepClassifyEvent(int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z6, int i13) {
        this.f7795b = i6;
        this.f7796e = i7;
        this.f7797f = i8;
        this.f7798g = i9;
        this.f7799h = i10;
        this.f7800i = i11;
        this.f7801j = i12;
        this.f7802k = z6;
        this.f7803l = i13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        if (this.f7795b == sleepClassifyEvent.f7795b && this.f7796e == sleepClassifyEvent.f7796e) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Integer.valueOf(this.f7795b), Integer.valueOf(this.f7796e));
    }

    public int t0() {
        return this.f7796e;
    }

    public String toString() {
        return this.f7795b + " Conf:" + this.f7796e + " Motion:" + this.f7797f + " Light:" + this.f7798g;
    }

    public int u0() {
        return this.f7798g;
    }

    public int v0() {
        return this.f7797f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.m(parcel, 1, this.f7795b);
        u1.b.m(parcel, 2, t0());
        u1.b.m(parcel, 3, v0());
        u1.b.m(parcel, 4, u0());
        u1.b.m(parcel, 5, this.f7799h);
        u1.b.m(parcel, 6, this.f7800i);
        u1.b.m(parcel, 7, this.f7801j);
        u1.b.c(parcel, 8, this.f7802k);
        u1.b.m(parcel, 9, this.f7803l);
        u1.b.b(parcel, a7);
    }
}
