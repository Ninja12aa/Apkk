package android.support.v4.media;

import X4.I;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new I(17);

    /* renamed from: a, reason: collision with root package name */
    public final int f8518a;

    /* renamed from: b, reason: collision with root package name */
    public final float f8519b;

    public RatingCompat(float f9, int i9) {
        this.f8518a = i9;
        this.f8519b = f9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f8518a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f8518a);
        sb.append(" rating=");
        float f9 = this.f8519b;
        sb.append(f9 < 0.0f ? "unrated" : String.valueOf(f9));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f8518a);
        parcel.writeFloat(this.f8519b);
    }
}
