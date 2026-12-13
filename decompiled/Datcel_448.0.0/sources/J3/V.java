package J3;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum V implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_REQUIRED("required"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_PREFERRED("preferred"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<V> CREATOR = new H3.b(20);

    /* renamed from: a, reason: collision with root package name */
    public final String f3700a;

    V(String str) {
        this.f3700a = str;
    }

    public static V a(String str) {
        for (V v9 : values()) {
            if (str.equals(v9.f3700a)) {
                return v9;
            }
        }
        throw new U(B2.v.k("User verification requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3700a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3700a);
    }
}
