package android.support.v4.media.session;

import U4.e;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a(4);

    /* renamed from: a, reason: collision with root package name */
    public final int f8530a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8531b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8532c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8533d;

    /* renamed from: e, reason: collision with root package name */
    public final long f8534e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8535f;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f8536t;

    /* renamed from: u, reason: collision with root package name */
    public final long f8537u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f8538v;

    /* renamed from: w, reason: collision with root package name */
    public final long f8539w;

    /* renamed from: x, reason: collision with root package name */
    public final Bundle f8540x;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new c();

        /* renamed from: a, reason: collision with root package name */
        public final String f8541a;

        /* renamed from: b, reason: collision with root package name */
        public final CharSequence f8542b;

        /* renamed from: c, reason: collision with root package name */
        public final int f8543c;

        /* renamed from: d, reason: collision with root package name */
        public final Bundle f8544d;

        public CustomAction(Parcel parcel) {
            this.f8541a = parcel.readString();
            this.f8542b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f8543c = parcel.readInt();
            this.f8544d = parcel.readBundle(b.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f8542b) + ", mIcon=" + this.f8543c + ", mExtras=" + this.f8544d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            parcel.writeString(this.f8541a);
            TextUtils.writeToParcel(this.f8542b, parcel, i9);
            parcel.writeInt(this.f8543c);
            parcel.writeBundle(this.f8544d);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f8530a = parcel.readInt();
        this.f8531b = parcel.readLong();
        this.f8533d = parcel.readFloat();
        this.f8537u = parcel.readLong();
        this.f8532c = parcel.readLong();
        this.f8534e = parcel.readLong();
        this.f8536t = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f8538v = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f8539w = parcel.readLong();
        this.f8540x = parcel.readBundle(b.class.getClassLoader());
        this.f8535f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackState {state=");
        sb.append(this.f8530a);
        sb.append(", position=");
        sb.append(this.f8531b);
        sb.append(", buffered position=");
        sb.append(this.f8532c);
        sb.append(", speed=");
        sb.append(this.f8533d);
        sb.append(", updated=");
        sb.append(this.f8537u);
        sb.append(", actions=");
        sb.append(this.f8534e);
        sb.append(", error code=");
        sb.append(this.f8535f);
        sb.append(", error message=");
        sb.append(this.f8536t);
        sb.append(", custom actions=");
        sb.append(this.f8538v);
        sb.append(", active item id=");
        return e.j(sb, this.f8539w, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        parcel.writeInt(this.f8530a);
        parcel.writeLong(this.f8531b);
        parcel.writeFloat(this.f8533d);
        parcel.writeLong(this.f8537u);
        parcel.writeLong(this.f8532c);
        parcel.writeLong(this.f8534e);
        TextUtils.writeToParcel(this.f8536t, parcel, i9);
        parcel.writeTypedList(this.f8538v);
        parcel.writeLong(this.f8539w);
        parcel.writeBundle(this.f8540x);
        parcel.writeInt(this.f8535f);
    }
}
