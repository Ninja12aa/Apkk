package p275r5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p227o5.C3125b;
import p291s5.a;
import p291s5.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N extends a {
    public static final Parcelable.Creator<N> CREATOR = new O();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBinder f35495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3125b f35496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35498e;

    public N(int i10, IBinder iBinder, C3125b c3125b, boolean z10, boolean z11) {
        this.f35494a = i10;
        this.f35495b = iBinder;
        this.f35496c = c3125b;
        this.f35497d = z10;
        this.f35498e = z11;
    }

    public final boolean equals(Object obj) {
        Object p0Var;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N)) {
            return false;
        }
        N n10 = (N) obj;
        if (this.f35496c.equals(n10.f35496c)) {
            Object p0Var2 = null;
            IBinder iBinder = this.f35495b;
            if (iBinder == null) {
                p0Var = null;
            } else {
                int i10 = InterfaceC3242k.a.f35604e;
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                p0Var = iInterfaceQueryLocalInterface instanceof InterfaceC3242k ? (InterfaceC3242k) iInterfaceQueryLocalInterface : new p0(iBinder);
            }
            IBinder iBinder2 = n10.f35495b;
            if (iBinder2 != null) {
                int i11 = InterfaceC3242k.a.f35604e;
                IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                p0Var2 = iInterfaceQueryLocalInterface2 instanceof InterfaceC3242k ? (InterfaceC3242k) iInterfaceQueryLocalInterface2 : new p0(iBinder2);
            }
            if (C3246o.a(p0Var, p0Var2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = c.p(20293, parcel);
        c.o(parcel, 1, 4);
        parcel.writeInt(this.f35494a);
        c.e(parcel, 2, this.f35495b);
        c.i(parcel, 3, this.f35496c, i10);
        c.o(parcel, 4, 4);
        parcel.writeInt(this.f35497d ? 1 : 0);
        c.o(parcel, 5, 4);
        parcel.writeInt(this.f35498e ? 1 : 0);
        c.q(iP, parcel);
    }
}
