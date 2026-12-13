package G;

import N1.Q;
import a0.AbstractC0347b;
import android.os.Parcel;
import android.os.Parcelable;
import c4.C0520a;
import j4.C0862b;
import l4.C0975A;
import q.Z0;

/* loaded from: classes.dex */
public final class f implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2289a;

    public /* synthetic */ f(int i9) {
        this.f2289a = i9;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f2289a) {
            case 0:
                return new g(parcel, classLoader);
            case 1:
                return new Q(parcel, classLoader);
            case 2:
                return new T3.c(parcel, classLoader);
            case 3:
                return new U3.b(parcel, classLoader);
            case 4:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC0347b.f8250b;
                }
                throw new IllegalStateException("superState must be null");
            case 5:
                return new C0520a(parcel, classLoader);
            case 6:
                return new C0862b(parcel, classLoader);
            case 7:
                return new C0975A(parcel, classLoader);
            default:
                return new Z0(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i9) {
        switch (this.f2289a) {
            case 0:
                return new g[i9];
            case 1:
                return new Q[i9];
            case 2:
                return new T3.c[i9];
            case 3:
                return new U3.b[i9];
            case 4:
                return new AbstractC0347b[i9];
            case 5:
                return new C0520a[i9];
            case 6:
                return new C0862b[i9];
            case 7:
                return new C0975A[i9];
            default:
                return new Z0[i9];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f2289a) {
            case 0:
                return new g(parcel, null);
            case 1:
                return new Q(parcel, null);
            case 2:
                return new T3.c(parcel, null);
            case 3:
                return new U3.b(parcel, null);
            case 4:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC0347b.f8250b;
                }
                throw new IllegalStateException("superState must be null");
            case 5:
                return new C0520a(parcel, null);
            case 6:
                return new C0862b(parcel, null);
            case 7:
                return new C0975A(parcel, null);
            default:
                return new Z0(parcel, null);
        }
    }
}
