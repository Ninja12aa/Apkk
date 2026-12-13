package N1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0158t implements Parcelable {
    public static final Parcelable.Creator<C0158t> CREATOR = new J3.Y(24);

    /* renamed from: a, reason: collision with root package name */
    public int f4671a;

    /* renamed from: b, reason: collision with root package name */
    public int f4672b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4673c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f4671a);
        parcel.writeInt(this.f4672b);
        parcel.writeInt(this.f4673c ? 1 : 0);
    }
}
