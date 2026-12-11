package a1;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: a1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0613l implements Parcelable {
    public static final Parcelable.Creator<C0613l> CREATOR = new U2.x(12);

    /* renamed from: S, reason: collision with root package name */
    public int f5215S;

    /* renamed from: T, reason: collision with root package name */
    public int f5216T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f5217U;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5215S);
        parcel.writeInt(this.f5216T);
        parcel.writeInt(this.f5217U ? 1 : 0);
    }
}
