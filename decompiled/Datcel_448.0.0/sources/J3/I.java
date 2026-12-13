package J3;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum I implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<I> CREATOR = new H3.b(16);

    /* renamed from: a, reason: collision with root package name */
    public final String f3685a;

    I(String str) {
        this.f3685a = str;
    }

    public static I a(String str) {
        for (I i9 : values()) {
            if (str.equals(i9.f3685a)) {
                return i9;
            }
        }
        throw new H(B2.v.k("Resident key requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3685a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3685a);
    }
}
