package U2;

import X2.AbstractC0359z;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class q extends G2.a {
    public static final Parcelable.Creator<q> CREATOR = new H(29);

    /* renamed from: S, reason: collision with root package name */
    public final int f3171S;

    /* renamed from: T, reason: collision with root package name */
    public final p f3172T;

    /* renamed from: U, reason: collision with root package name */
    public final b3.r f3173U;

    /* renamed from: V, reason: collision with root package name */
    public final b3.o f3174V;

    /* renamed from: W, reason: collision with root package name */
    public final PendingIntent f3175W;

    /* renamed from: X, reason: collision with root package name */
    public final C f3176X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f3177Y;

    public q(int i5, p pVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        b3.r rVar;
        b3.o oVar;
        this.f3171S = i5;
        this.f3172T = pVar;
        C c6 = null;
        if (iBinder != null) {
            int i6 = b3.q.f6385d;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            rVar = queryLocalInterface instanceof b3.r ? (b3.r) queryLocalInterface : new b3.p(iBinder, "com.google.android.gms.location.ILocationListener", 2);
        } else {
            rVar = null;
        }
        this.f3173U = rVar;
        this.f3175W = pendingIntent;
        if (iBinder2 != null) {
            int i7 = k.f3152e;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            oVar = queryLocalInterface2 instanceof b3.o ? (b3.o) queryLocalInterface2 : new b3.n(iBinder2, "com.google.android.gms.location.ILocationCallback", 2);
        } else {
            oVar = null;
        }
        this.f3174V = oVar;
        if (iBinder3 != null) {
            IInterface queryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            c6 = queryLocalInterface3 instanceof C ? (C) queryLocalInterface3 : new A(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", 2);
        }
        this.f3176X = c6;
        this.f3177Y = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f3171S);
        AbstractC0359z.g(parcel, 2, this.f3172T, i5);
        IInterface iInterface = this.f3173U;
        AbstractC0359z.e(parcel, 3, iInterface == null ? null : ((R2.a) iInterface).f2990d);
        AbstractC0359z.g(parcel, 4, this.f3175W, i5);
        b3.o oVar = this.f3174V;
        AbstractC0359z.e(parcel, 5, oVar == null ? null : oVar.asBinder());
        C c6 = this.f3176X;
        AbstractC0359z.e(parcel, 6, c6 != null ? c6.asBinder() : null);
        AbstractC0359z.h(parcel, 8, this.f3177Y);
        AbstractC0359z.m(parcel, l6);
    }
}
