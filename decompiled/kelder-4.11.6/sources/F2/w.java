package F2;

import X2.AbstractC0359z;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class w extends G2.a {
    public static final Parcelable.Creator<w> CREATOR = new e3.H(11);

    /* renamed from: S, reason: collision with root package name */
    public final int f1620S;

    /* renamed from: T, reason: collision with root package name */
    public final IBinder f1621T;

    /* renamed from: U, reason: collision with root package name */
    public final C2.b f1622U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f1623V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f1624W;

    public w(int i5, IBinder iBinder, C2.b bVar, boolean z2, boolean z6) {
        this.f1620S = i5;
        this.f1621T = iBinder;
        this.f1622U = bVar;
        this.f1623V = z2;
        this.f1624W = z6;
    }

    public final boolean equals(Object obj) {
        Object q2;
        if (obj == null) {
            return false;
        }
        if (this != obj) {
            if (!(obj instanceof w)) {
                return false;
            }
            w wVar = (w) obj;
            if (!this.f1622U.equals(wVar.f1622U)) {
                return false;
            }
            Object obj2 = null;
            IBinder iBinder = this.f1621T;
            if (iBinder == null) {
                q2 = null;
            } else {
                int i5 = AbstractBinderC0125a.f1531d;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                q2 = queryLocalInterface instanceof InterfaceC0134j ? (InterfaceC0134j) queryLocalInterface : new Q(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = wVar.f1621T;
            if (iBinder2 != null) {
                int i6 = AbstractBinderC0125a.f1531d;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                obj2 = queryLocalInterface2 instanceof InterfaceC0134j ? (InterfaceC0134j) queryLocalInterface2 : new Q(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (!C.l(q2, obj2)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1620S);
        AbstractC0359z.e(parcel, 2, this.f1621T);
        AbstractC0359z.g(parcel, 3, this.f1622U, i5);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f1623V ? 1 : 0);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f1624W ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
