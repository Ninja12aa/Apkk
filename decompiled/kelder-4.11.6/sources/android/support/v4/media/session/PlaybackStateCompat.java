package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new b(4);

    /* renamed from: S, reason: collision with root package name */
    public final int f5310S;

    /* renamed from: T, reason: collision with root package name */
    public final long f5311T;

    /* renamed from: U, reason: collision with root package name */
    public final long f5312U;

    /* renamed from: V, reason: collision with root package name */
    public final float f5313V;

    /* renamed from: W, reason: collision with root package name */
    public final long f5314W;

    /* renamed from: X, reason: collision with root package name */
    public final int f5315X;

    /* renamed from: Y, reason: collision with root package name */
    public final CharSequence f5316Y;

    /* renamed from: Z, reason: collision with root package name */
    public final long f5317Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f5318a0;

    /* renamed from: b0, reason: collision with root package name */
    public final long f5319b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Bundle f5320c0;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new d();

        /* renamed from: S, reason: collision with root package name */
        public final String f5321S;

        /* renamed from: T, reason: collision with root package name */
        public final CharSequence f5322T;

        /* renamed from: U, reason: collision with root package name */
        public final int f5323U;

        /* renamed from: V, reason: collision with root package name */
        public final Bundle f5324V;

        public CustomAction(Parcel parcel) {
            this.f5321S = parcel.readString();
            this.f5322T = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5323U = parcel.readInt();
            this.f5324V = parcel.readBundle(c.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f5322T) + ", mIcon=" + this.f5323U + ", mExtras=" + this.f5324V;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i5) {
            parcel.writeString(this.f5321S);
            TextUtils.writeToParcel(this.f5322T, parcel, i5);
            parcel.writeInt(this.f5323U);
            parcel.writeBundle(this.f5324V);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f5310S = parcel.readInt();
        this.f5311T = parcel.readLong();
        this.f5313V = parcel.readFloat();
        this.f5317Z = parcel.readLong();
        this.f5312U = parcel.readLong();
        this.f5314W = parcel.readLong();
        this.f5316Y = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5318a0 = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f5319b0 = parcel.readLong();
        this.f5320c0 = parcel.readBundle(c.class.getClassLoader());
        this.f5315X = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f5310S);
        sb.append(", position=");
        sb.append(this.f5311T);
        sb.append(", buffered position=");
        sb.append(this.f5312U);
        sb.append(", speed=");
        sb.append(this.f5313V);
        sb.append(", updated=");
        sb.append(this.f5317Z);
        sb.append(", actions=");
        sb.append(this.f5314W);
        sb.append(", error code=");
        sb.append(this.f5315X);
        sb.append(", error message=");
        sb.append(this.f5316Y);
        sb.append(", custom actions=");
        sb.append(this.f5318a0);
        sb.append(", active item id=");
        return a.o(sb, this.f5319b0, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f5310S);
        parcel.writeLong(this.f5311T);
        parcel.writeFloat(this.f5313V);
        parcel.writeLong(this.f5317Z);
        parcel.writeLong(this.f5312U);
        parcel.writeLong(this.f5314W);
        TextUtils.writeToParcel(this.f5316Y, parcel, i5);
        parcel.writeTypedList(this.f5318a0);
        parcel.writeLong(this.f5319b0);
        parcel.writeBundle(this.f5320c0);
        parcel.writeInt(this.f5315X);
    }
}
