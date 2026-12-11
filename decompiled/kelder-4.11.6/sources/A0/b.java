package A0;

import a1.C0601B;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.G;
import n.z0;

/* loaded from: classes.dex */
public final class b implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22a;

    public /* synthetic */ b(int i5) {
        this.f22a = i5;
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f22a) {
            case 0:
                if (parcel.readParcelable(classLoader) == null) {
                    return c.f23T;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0601B(parcel, classLoader);
            case 2:
                return new G(parcel, classLoader);
            default:
                return new z0(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f22a) {
            case 0:
                return new c[i5];
            case 1:
                return new C0601B[i5];
            case 2:
                return new G[i5];
            default:
                return new z0[i5];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f22a) {
            case 0:
                if (parcel.readParcelable(null) == null) {
                    return c.f23T;
                }
                throw new IllegalStateException("superState must be null");
            case 1:
                return new C0601B(parcel, null);
            case 2:
                return new G(parcel, null);
            default:
                return new z0(parcel, null);
        }
    }
}
