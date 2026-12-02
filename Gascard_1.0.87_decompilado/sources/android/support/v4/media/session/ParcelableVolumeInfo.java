package android.support.v4.media.session;

import X2.u;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new u(25);

    /* renamed from: H, reason: collision with root package name */
    public int f5537H;

    /* renamed from: L, reason: collision with root package name */
    public int f5538L;

    /* renamed from: M, reason: collision with root package name */
    public int f5539M;

    /* renamed from: Q, reason: collision with root package name */
    public int f5540Q;

    /* renamed from: X, reason: collision with root package name */
    public int f5541X;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f5537H);
        parcel.writeInt(this.f5539M);
        parcel.writeInt(this.f5540Q);
        parcel.writeInt(this.f5541X);
        parcel.writeInt(this.f5538L);
    }
}
