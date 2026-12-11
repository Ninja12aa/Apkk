package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new b(3);

    /* renamed from: S, reason: collision with root package name */
    public int f5305S;

    /* renamed from: T, reason: collision with root package name */
    public int f5306T;

    /* renamed from: U, reason: collision with root package name */
    public int f5307U;

    /* renamed from: V, reason: collision with root package name */
    public int f5308V;

    /* renamed from: W, reason: collision with root package name */
    public int f5309W;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5305S);
        parcel.writeInt(this.f5307U);
        parcel.writeInt(this.f5308V);
        parcel.writeInt(this.f5309W);
        parcel.writeInt(this.f5306T);
    }
}
