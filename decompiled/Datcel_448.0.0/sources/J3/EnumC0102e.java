package J3;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: J3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0102e implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    NONE("none"),
    /* JADX INFO: Fake field, exist only in values array */
    INDIRECT("indirect"),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECT("direct");

    public static final Parcelable.Creator<EnumC0102e> CREATOR = new H3.b(22);

    /* renamed from: a, reason: collision with root package name */
    public final String f3716a;

    EnumC0102e(String str) {
        this.f3716a = str;
    }

    public static EnumC0102e a(String str) {
        for (EnumC0102e enumC0102e : values()) {
            if (str.equals(enumC0102e.f3716a)) {
                return enumC0102e;
            }
        }
        throw new C0101d(B2.v.k("Attestation conveyance preference ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f3716a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeString(this.f3716a);
    }
}
