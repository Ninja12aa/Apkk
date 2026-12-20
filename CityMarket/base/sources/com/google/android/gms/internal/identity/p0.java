package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p243p5.o;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends a implements o {
    public static final Parcelable.Creator<p0> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Status f17254a;

    static {
        new p0(Status.f17118e);
        CREATOR = new q0();
    }

    public p0(Status status) {
        this.f17254a = status;
    }

    @Override // p243p5.o
    public final Status q() {
        return this.f17254a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.i(parcel, 1, this.f17254a, i10);
        c.q(iP, parcel);
    }
}
