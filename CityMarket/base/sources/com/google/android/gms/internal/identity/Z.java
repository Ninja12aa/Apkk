package com.google.android.gms.internal.identity;

import N5.A;
import N5.B;
import N5.C;
import N5.D;
import N5.E;
import N5.z;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class Z extends a {
    public static final Parcelable.Creator<Z> CREATOR = new a0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f17207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E f17208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final B f17209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PendingIntent f17210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t0 f17211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f17212g;

    public Z(int i10, X x10, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        E c10;
        B zVar;
        this.f17206a = i10;
        this.f17207b = x10;
        t0 r0Var = null;
        if (iBinder != null) {
            int i11 = D.f5013e;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            c10 = iInterfaceQueryLocalInterface instanceof E ? (E) iInterfaceQueryLocalInterface : new C(iBinder);
        } else {
            c10 = null;
        }
        this.f17208c = c10;
        this.f17210e = pendingIntent;
        if (iBinder2 != null) {
            int i12 = A.f5012e;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            zVar = iInterfaceQueryLocalInterface2 instanceof B ? (B) iInterfaceQueryLocalInterface2 : new z(iBinder2);
        } else {
            zVar = null;
        }
        this.f17209d = zVar;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            r0Var = iInterfaceQueryLocalInterface3 instanceof t0 ? (t0) iInterfaceQueryLocalInterface3 : new r0(iBinder3);
        }
        this.f17211f = r0Var;
        this.f17212g = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f17206a);
        c.i(parcel, 2, this.f17207b, i10);
        E e10 = this.f17208c;
        c.e(parcel, 3, e10 == null ? null : e10.asBinder());
        c.i(parcel, 4, this.f17210e, i10);
        B b10 = this.f17209d;
        c.e(parcel, 5, b10 == null ? null : b10.asBinder());
        t0 t0Var = this.f17211f;
        c.e(parcel, 6, t0Var != null ? t0Var.asBinder() : null);
        c.j(parcel, 8, this.f17212g);
        c.q(iP, parcel);
    }
}
