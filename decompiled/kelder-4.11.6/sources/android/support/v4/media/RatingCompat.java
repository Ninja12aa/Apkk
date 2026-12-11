package android.support.v4.media;

import U2.x;
import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class RatingCompat implements Parcelable {
    public static final Parcelable.Creator<RatingCompat> CREATOR = new x(18);

    /* renamed from: S, reason: collision with root package name */
    public final int f5298S;

    /* renamed from: T, reason: collision with root package name */
    public final float f5299T;

    public RatingCompat(float f6, int i5) {
        this.f5298S = i5;
        this.f5299T = f6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return this.f5298S;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rating:style=");
        sb.append(this.f5298S);
        sb.append(" rating=");
        float f6 = this.f5299T;
        sb.append(f6 < 0.0f ? "unrated" : String.valueOf(f6));
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5298S);
        parcel.writeFloat(this.f5299T);
    }
}
