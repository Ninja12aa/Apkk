package v0;

import android.os.Parcel;
import android.os.Parcelable;
import y0.AbstractC1527v;

/* renamed from: v0.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1348K implements Comparable, Parcelable {
    public static final Parcelable.Creator<C1348K> CREATOR = new C1367j(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f16777a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16778b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16779c;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
        AbstractC1527v.F(2);
    }

    public C1348K() {
        this.f16777a = -1;
        this.f16778b = -1;
        this.f16779c = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1348K c1348k = (C1348K) obj;
        int i9 = this.f16777a - c1348k.f16777a;
        if (i9 != 0) {
            return i9;
        }
        int i10 = this.f16778b - c1348k.f16778b;
        return i10 == 0 ? this.f16779c - c1348k.f16779c : i10;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1348K.class == obj.getClass()) {
            C1348K c1348k = (C1348K) obj;
            if (this.f16777a == c1348k.f16777a && this.f16778b == c1348k.f16778b && this.f16779c == c1348k.f16779c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f16777a * 31) + this.f16778b) * 31) + this.f16779c;
    }

    public final String toString() {
        return this.f16777a + "." + this.f16778b + "." + this.f16779c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f16777a);
        parcel.writeInt(this.f16778b);
        parcel.writeInt(this.f16779c);
    }

    public C1348K(Parcel parcel) {
        this.f16777a = parcel.readInt();
        this.f16778b = parcel.readInt();
        this.f16779c = parcel.readInt();
    }
}
