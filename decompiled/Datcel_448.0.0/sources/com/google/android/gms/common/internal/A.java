package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import u3.C1283b;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class A extends AbstractC1390a {
    public static final Parcelable.Creator<A> CREATOR = new X4.I(23);

    /* renamed from: a, reason: collision with root package name */
    public final int f10094a;

    /* renamed from: b, reason: collision with root package name */
    public final IBinder f10095b;

    /* renamed from: c, reason: collision with root package name */
    public final C1283b f10096c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10097d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10098e;

    public A(int i9, IBinder iBinder, C1283b c1283b, boolean z8, boolean z9) {
        this.f10094a = i9;
        this.f10095b = iBinder;
        this.f10096c = c1283b;
        this.f10097d = z8;
        this.f10098e = z9;
    }

    public final boolean equals(Object obj) {
        Object s5;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        if (!this.f10096c.equals(a2.f10096c)) {
            return false;
        }
        Object obj2 = null;
        IBinder iBinder = this.f10095b;
        if (iBinder == null) {
            s5 = null;
        } else {
            int i9 = AbstractBinderC0566a.f10144a;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            s5 = queryLocalInterface instanceof InterfaceC0578m ? (InterfaceC0578m) queryLocalInterface : new S(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        IBinder iBinder2 = a2.f10095b;
        if (iBinder2 != null) {
            int i10 = AbstractBinderC0566a.f10144a;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            obj2 = queryLocalInterface2 instanceof InterfaceC0578m ? (InterfaceC0578m) queryLocalInterface2 : new S(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor");
        }
        return D.j(s5, obj2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f10094a);
        IBinder iBinder = this.f10095b;
        if (iBinder != null) {
            int R9 = p8.a.R(2, parcel);
            parcel.writeStrongBinder(iBinder);
            p8.a.S(R9, parcel);
        }
        p8.a.K(parcel, 3, this.f10096c, i9, false);
        p8.a.Q(parcel, 4, 4);
        parcel.writeInt(this.f10097d ? 1 : 0);
        p8.a.Q(parcel, 5, 4);
        parcel.writeInt(this.f10098e ? 1 : 0);
        p8.a.S(R8, parcel);
    }
}
