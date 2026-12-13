package J3;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: J3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0100c implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM("platform"),
    /* JADX INFO: Fake field, exist only in values array */
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<EnumC0100c> CREATOR = new H3.b(1);

    /* renamed from: a, reason: collision with root package name */
    public final String f3713a;

    EnumC0100c(String str) {
        this.f3713a = str;
    }

    public static EnumC0100c a(String str) {
        for (EnumC0100c enumC0100c : values()) {
            if (str.equals(enumC0100c.f3713a)) {
                return enumC0100c;
            }
        }
        throw new C0099b(B2.v.k("Attachment ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3713a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3713a);
    }
}
