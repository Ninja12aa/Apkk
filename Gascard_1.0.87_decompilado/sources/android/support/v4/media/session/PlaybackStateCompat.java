package android.support.v4.media.session;

import X2.u;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new u(26);

    /* renamed from: H, reason: collision with root package name */
    public final int f5542H;

    /* renamed from: L, reason: collision with root package name */
    public final long f5543L;

    /* renamed from: M, reason: collision with root package name */
    public final long f5544M;

    /* renamed from: Q, reason: collision with root package name */
    public final float f5545Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f5546X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f5547Y;

    /* renamed from: Z, reason: collision with root package name */
    public final CharSequence f5548Z;

    /* renamed from: a0, reason: collision with root package name */
    public final long f5549a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f5550b0;

    /* renamed from: c0, reason: collision with root package name */
    public final long f5551c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Bundle f5552d0;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Object();

        /* renamed from: H, reason: collision with root package name */
        public final String f5553H;

        /* renamed from: L, reason: collision with root package name */
        public final CharSequence f5554L;

        /* renamed from: M, reason: collision with root package name */
        public final int f5555M;

        /* renamed from: Q, reason: collision with root package name */
        public final Bundle f5556Q;

        public CustomAction(Parcel parcel) {
            this.f5553H = parcel.readString();
            this.f5554L = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5555M = parcel.readInt();
            this.f5556Q = parcel.readBundle(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f5554L) + ", mIcon=" + this.f5555M + ", mExtras=" + this.f5556Q;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f5553H);
            TextUtils.writeToParcel(this.f5554L, parcel, i6);
            parcel.writeInt(this.f5555M);
            parcel.writeBundle(this.f5556Q);
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f5542H = parcel.readInt();
        this.f5543L = parcel.readLong();
        this.f5545Q = parcel.readFloat();
        this.f5549a0 = parcel.readLong();
        this.f5544M = parcel.readLong();
        this.f5546X = parcel.readLong();
        this.f5548Z = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5550b0 = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f5551c0 = parcel.readLong();
        this.f5552d0 = parcel.readBundle(a.class.getClassLoader());
        this.f5547Y = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "PlaybackState {state=" + this.f5542H + ", position=" + this.f5543L + ", buffered position=" + this.f5544M + ", speed=" + this.f5545Q + ", updated=" + this.f5549a0 + ", actions=" + this.f5546X + ", error code=" + this.f5547Y + ", error message=" + this.f5548Z + ", custom actions=" + this.f5550b0 + ", active item id=" + this.f5551c0 + "}";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f5542H);
        parcel.writeLong(this.f5543L);
        parcel.writeFloat(this.f5545Q);
        parcel.writeLong(this.f5549a0);
        parcel.writeLong(this.f5544M);
        parcel.writeLong(this.f5546X);
        TextUtils.writeToParcel(this.f5548Z, parcel, i6);
        parcel.writeTypedList(this.f5550b0);
        parcel.writeLong(this.f5551c0);
        parcel.writeBundle(this.f5552d0);
        parcel.writeInt(this.f5547Y);
    }
}
