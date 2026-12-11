package A0;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class c implements Parcelable {

    /* renamed from: S, reason: collision with root package name */
    public final Parcelable f24S;

    /* renamed from: T, reason: collision with root package name */
    public static final a f23T = new a();
    public static final Parcelable.Creator<c> CREATOR = new b(0);

    public c() {
        this.f24S = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(this.f24S, i5);
    }

    public c(Parcelable parcelable) {
        if (parcelable != null) {
            this.f24S = parcelable == f23T ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public c(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f24S = readParcelable == null ? f23T : readParcelable;
    }
}
