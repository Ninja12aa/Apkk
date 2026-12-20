package com.google.android.gms.internal.identity;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V extends a {
    public static final Parcelable.Creator<V> CREATOR = new W();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f17201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBinder f17202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f17203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17204e;

    public V(int i10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, String str) {
        this.f17200a = i10;
        this.f17201b = iBinder;
        this.f17202c = iBinder2;
        this.f17203d = pendingIntent;
        this.f17204e = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f17200a);
        c.e(parcel, 2, this.f17201b);
        c.e(parcel, 3, this.f17202c);
        c.i(parcel, 4, this.f17203d, i10);
        c.j(parcel, 6, this.f17204e);
        c.q(iP, parcel);
    }
}
