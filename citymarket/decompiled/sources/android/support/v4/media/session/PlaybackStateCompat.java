package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f864a;

    /* renamed from: b, reason: collision with root package name */
    final long f865b;

    /* renamed from: c, reason: collision with root package name */
    final long f866c;

    /* renamed from: d, reason: collision with root package name */
    final float f867d;

    /* renamed from: e, reason: collision with root package name */
    final long f868e;

    /* renamed from: f, reason: collision with root package name */
    final int f869f;

    /* renamed from: g, reason: collision with root package name */
    final CharSequence f870g;

    /* renamed from: h, reason: collision with root package name */
    final long f871h;

    /* renamed from: i, reason: collision with root package name */
    List f872i;

    /* renamed from: j, reason: collision with root package name */
    final long f873j;

    /* renamed from: k, reason: collision with root package name */
    final Bundle f874k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final String f875a;

        /* renamed from: b, reason: collision with root package name */
        private final CharSequence f876b;

        /* renamed from: c, reason: collision with root package name */
        private final int f877c;

        /* renamed from: d, reason: collision with root package name */
        private final Bundle f878d;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        CustomAction(Parcel parcel) {
            this.f875a = parcel.readString();
            this.f876b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f877c = parcel.readInt();
            this.f878d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f876b) + ", mIcon=" + this.f877c + ", mExtras=" + this.f878d;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f875a);
            TextUtils.writeToParcel(this.f876b, parcel, i10);
            parcel.writeInt(this.f877c);
            parcel.writeBundle(this.f878d);
        }
    }

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f864a = parcel.readInt();
        this.f865b = parcel.readLong();
        this.f867d = parcel.readFloat();
        this.f871h = parcel.readLong();
        this.f866c = parcel.readLong();
        this.f868e = parcel.readLong();
        this.f870g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f872i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f873j = parcel.readLong();
        this.f874k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f869f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f864a + ", position=" + this.f865b + ", buffered position=" + this.f866c + ", speed=" + this.f867d + ", updated=" + this.f871h + ", actions=" + this.f868e + ", error code=" + this.f869f + ", error message=" + this.f870g + ", custom actions=" + this.f872i + ", active item id=" + this.f873j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f864a);
        parcel.writeLong(this.f865b);
        parcel.writeFloat(this.f867d);
        parcel.writeLong(this.f871h);
        parcel.writeLong(this.f866c);
        parcel.writeLong(this.f868e);
        TextUtils.writeToParcel(this.f870g, parcel, i10);
        parcel.writeTypedList(this.f872i);
        parcel.writeLong(this.f873j);
        parcel.writeBundle(this.f874k);
        parcel.writeInt(this.f869f);
    }
}
