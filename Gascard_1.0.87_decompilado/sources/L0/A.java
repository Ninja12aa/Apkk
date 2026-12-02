package L0;

import android.os.Parcel;
import android.os.Parcelable;
import n.C0;
import r0.AbstractC1632b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class A implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1744a;

    public /* synthetic */ A(int i6) {
        this.f1744a = i6;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f1744a) {
            case 0:
                return new B(parcel, null);
            case 1:
                return new C0(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC1632b.f12484L;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i6) {
        switch (this.f1744a) {
            case 0:
                return new B[i6];
            case 1:
                return new C0[i6];
            default:
                return new AbstractC1632b[i6];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f1744a) {
            case 0:
                return new B(parcel, classLoader);
            case 1:
                return new C0(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC1632b.f12484L;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
