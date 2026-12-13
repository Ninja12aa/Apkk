package a0;

import G.f;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0347b implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final Parcelable f8251a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0346a f8250b = new C0346a();
    public static final Parcelable.Creator<AbstractC0347b> CREATOR = new f(4);

    public AbstractC0347b() {
        this.f8251a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i9) {
        parcel.writeParcelable(this.f8251a, i9);
    }

    public AbstractC0347b(Parcelable parcelable) {
        if (parcelable != null) {
            this.f8251a = parcelable == f8250b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC0347b(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f8251a = readParcelable == null ? f8250b : readParcelable;
    }
}
