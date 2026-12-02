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
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new m2.f();

    /* renamed from: b, reason: collision with root package name */
    private final long f7804b;

    /* renamed from: e, reason: collision with root package name */
    private final long f7805e;

    /* renamed from: f, reason: collision with root package name */
    private final int f7806f;

    /* renamed from: g, reason: collision with root package name */
    private final int f7807g;

    /* renamed from: h, reason: collision with root package name */
    private final int f7808h;

    public SleepSegmentEvent(long j6, long j7, int i6, int i7, int i8) {
        boolean z6;
        if (j6 <= j7) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.b(z6, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f7804b = j6;
        this.f7805e = j7;
        this.f7806f = i6;
        this.f7807g = i7;
        this.f7808h = i8;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f7804b == sleepSegmentEvent.u0() && this.f7805e == sleepSegmentEvent.t0() && this.f7806f == sleepSegmentEvent.v0() && this.f7807g == sleepSegmentEvent.f7807g && this.f7808h == sleepSegmentEvent.f7808h) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return t1.d.b(Long.valueOf(this.f7804b), Long.valueOf(this.f7805e), Integer.valueOf(this.f7806f));
    }

    public long t0() {
        return this.f7805e;
    }

    public String toString() {
        return "startMillis=" + this.f7804b + ", endMillis=" + this.f7805e + ", status=" + this.f7806f;
    }

    public long u0() {
        return this.f7804b;
    }

    public int v0() {
        return this.f7806f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        t1.e.m(parcel);
        int a7 = u1.b.a(parcel);
        u1.b.q(parcel, 1, u0());
        u1.b.q(parcel, 2, t0());
        u1.b.m(parcel, 3, v0());
        u1.b.m(parcel, 4, this.f7807g);
        u1.b.m(parcel, 5, this.f7808h);
        u1.b.b(parcel, a7);
    }
}
