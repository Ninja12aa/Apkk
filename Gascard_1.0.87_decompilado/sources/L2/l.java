package L2;

import O2.AbstractC0332r8;
import W2.F;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends AbstractC1868a {
    public static final Parcelable.Creator<l> CREATOR = new F(11);

    /* renamed from: H, reason: collision with root package name */
    public final int f1896H;

    /* renamed from: L, reason: collision with root package name */
    public final k f1897L;

    /* renamed from: M, reason: collision with root package name */
    public final T2.n f1898M;

    /* renamed from: Q, reason: collision with root package name */
    public final T2.k f1899Q;

    /* renamed from: X, reason: collision with root package name */
    public final PendingIntent f1900X;

    /* renamed from: Y, reason: collision with root package name */
    public final v f1901Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f1902Z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [H2.a] */
    /* JADX WARN: Type inference failed for: r6v2, types: [H2.a] */
    /* JADX WARN: Type inference failed for: r8v4, types: [H2.a] */
    public l(int i6, k kVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        T2.n nVar;
        T2.k kVar2;
        this.f1896H = i6;
        this.f1897L = kVar;
        v vVar = null;
        if (iBinder != null) {
            int i7 = T2.m.f4259f;
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            if (queryLocalInterface instanceof T2.n) {
                nVar = (T2.n) queryLocalInterface;
            } else {
                nVar = new H2.a(iBinder, "com.google.android.gms.location.ILocationListener", 3);
            }
        } else {
            nVar = null;
        }
        this.f1898M = nVar;
        this.f1900X = pendingIntent;
        if (iBinder2 != null) {
            int i8 = g.f1879g;
            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            if (queryLocalInterface2 instanceof T2.k) {
                kVar2 = (T2.k) queryLocalInterface2;
            } else {
                kVar2 = new H2.a(iBinder2, "com.google.android.gms.location.ILocationCallback", 3);
            }
        } else {
            kVar2 = null;
        }
        this.f1899Q = kVar2;
        if (iBinder3 != null) {
            IInterface queryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface3 instanceof v) {
                vVar = (v) queryLocalInterface3;
            } else {
                vVar = new H2.a(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", 3);
            }
        }
        this.f1901Y = vVar;
        this.f1902Z = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        IBinder iBinder;
        IBinder asBinder;
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f1896H);
        AbstractC0332r8.f(parcel, 2, this.f1897L, i6);
        IBinder iBinder2 = null;
        IInterface iInterface = this.f1898M;
        if (iInterface == null) {
            iBinder = null;
        } else {
            iBinder = ((H2.a) iInterface).f1415f;
        }
        AbstractC0332r8.d(parcel, 3, iBinder);
        AbstractC0332r8.f(parcel, 4, this.f1900X, i6);
        T2.k kVar = this.f1899Q;
        if (kVar == null) {
            asBinder = null;
        } else {
            asBinder = kVar.asBinder();
        }
        AbstractC0332r8.d(parcel, 5, asBinder);
        v vVar = this.f1901Y;
        if (vVar != null) {
            iBinder2 = vVar.asBinder();
        }
        AbstractC0332r8.d(parcel, 6, iBinder2);
        AbstractC0332r8.g(parcel, 8, this.f1902Z);
        AbstractC0332r8.m(parcel, l4);
    }
}
