package android.support.v4.media;

import X2.u;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new u(21);

    /* renamed from: H, reason: collision with root package name */
    public final int f5531H;

    /* renamed from: L, reason: collision with root package name */
    public final float f5532L;

    public RatingCompat(float f2, int i6) {
        this.f5531H = i6;
        this.f5532L = f2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f5531H;
    }

    public final String toString() {
        String valueOf;
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f5531H);
        sb.append(" rating=");
        float f2 = this.f5532L;
        if (f2 < 0.0f) {
            valueOf = "unrated";
        } else {
            valueOf = String.valueOf(f2);
        }
        sb.append(valueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f5531H);
        parcel.writeFloat(this.f5532L);
    }
}
