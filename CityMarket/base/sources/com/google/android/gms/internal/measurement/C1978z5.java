package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1978z5 extends p291s5.a {
    public static final Parcelable.Creator<C1978z5> CREATOR = new A5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f18526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18527e;

    public C1978z5(long j10, long j11, boolean z10, Bundle bundle, String str) {
        this.f18523a = j10;
        this.f18524b = j11;
        this.f18525c = z10;
        this.f18526d = bundle;
        this.f18527e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 8);
        parcel.writeLong(this.f18523a);
        p291s5.c.o(parcel, 2, 8);
        parcel.writeLong(this.f18524b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f18525c ? 1 : 0);
        p291s5.c.a(parcel, 7, this.f18526d);
        p291s5.c.j(parcel, 8, this.f18527e);
        p291s5.c.q(iP, parcel);
    }
}
