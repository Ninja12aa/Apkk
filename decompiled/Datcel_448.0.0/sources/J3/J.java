package J3;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public enum J implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PRESENT("present"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORTED("supported"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED("not-supported");

    public static final Parcelable.Creator<J> CREATOR = new H3.b(17);

    /* renamed from: a, reason: collision with root package name */
    public final String f3687a;

    J(String str) {
        this.f3687a = str;
    }

    public static J a(String str) {
        for (J j9 : values()) {
            if (str.equals(j9.f3687a)) {
                return j9;
            }
        }
        throw new K(B2.v.k("TokenBindingStatus ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3687a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3687a);
    }
}
