package v2;

import O2.AbstractC0332r8;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s extends AbstractC1868a {
    public static final Parcelable.Creator<s> CREATOR = new C1483f(19);

    /* renamed from: H, reason: collision with root package name */
    public final int f13817H;

    /* renamed from: L, reason: collision with root package name */
    public final IBinder f13818L;

    /* renamed from: M, reason: collision with root package name */
    public final s2.b f13819M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f13820Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f13821X;

    public s(int i6, IBinder iBinder, s2.b bVar, boolean z3, boolean z4) {
        this.f13817H = i6;
        this.f13818L = iBinder;
        this.f13819M = bVar;
        this.f13820Q = z3;
        this.f13821X = z4;
    }

    public final boolean equals(Object obj) {
        Object aVar;
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof s) {
                    s sVar = (s) obj;
                    if (this.f13819M.equals(sVar.f13819M)) {
                        Object obj2 = null;
                        IBinder iBinder = this.f13818L;
                        if (iBinder == null) {
                            aVar = null;
                        } else {
                            int i6 = AbstractBinderC1839a.f13734f;
                            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface instanceof InterfaceC1845g) {
                                aVar = (InterfaceC1845g) queryLocalInterface;
                            } else {
                                aVar = new H2.a(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        IBinder iBinder2 = sVar.f13818L;
                        if (iBinder2 != null) {
                            int i7 = AbstractBinderC1839a.f13734f;
                            IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                            if (queryLocalInterface2 instanceof InterfaceC1845g) {
                                obj2 = (InterfaceC1845g) queryLocalInterface2;
                            } else {
                                obj2 = new H2.a(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 2);
                            }
                        }
                        if (v.k(aVar, obj2)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13817H);
        AbstractC0332r8.d(parcel, 2, this.f13818L);
        AbstractC0332r8.f(parcel, 3, this.f13819M, i6);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f13820Q ? 1 : 0);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f13821X ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
