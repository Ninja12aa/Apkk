package v0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;
import u7.AbstractC1330t;
import y0.AbstractC1527v;

/* renamed from: v0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1368k implements Parcelable {
    public static final Parcelable.Creator<C1368k> CREATOR = new C1367j(1);

    /* renamed from: a, reason: collision with root package name */
    public int f16896a;

    /* renamed from: b, reason: collision with root package name */
    public final UUID f16897b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16898c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16899d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f16900e;

    public C1368k(UUID uuid, String str, String str2, byte[] bArr) {
        uuid.getClass();
        this.f16897b = uuid;
        this.f16898c = str;
        str2.getClass();
        this.f16899d = AbstractC1341D.n(str2);
        this.f16900e = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1368k)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        C1368k c1368k = (C1368k) obj;
        return Objects.equals(this.f16898c, c1368k.f16898c) && Objects.equals(this.f16899d, c1368k.f16899d) && Objects.equals(this.f16897b, c1368k.f16897b) && Arrays.equals(this.f16900e, c1368k.f16900e);
    }

    public final int hashCode() {
        if (this.f16896a == 0) {
            int hashCode = this.f16897b.hashCode() * 31;
            String str = this.f16898c;
            this.f16896a = Arrays.hashCode(this.f16900e) + AbstractC1330t.a((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f16899d);
        }
        return this.f16896a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        UUID uuid = this.f16897b;
        parcel.writeLong(uuid.getMostSignificantBits());
        parcel.writeLong(uuid.getLeastSignificantBits());
        parcel.writeString(this.f16898c);
        parcel.writeString(this.f16899d);
        parcel.writeByteArray(this.f16900e);
    }

    public C1368k(Parcel parcel) {
        this.f16897b = new UUID(parcel.readLong(), parcel.readLong());
        this.f16898c = parcel.readString();
        String readString = parcel.readString();
        String str = AbstractC1527v.f17731a;
        this.f16899d = readString;
        this.f16900e = parcel.createByteArray();
    }
}
