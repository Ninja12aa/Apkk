package android.support.v4.media.session;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final int f464b;

    /* renamed from: e, reason: collision with root package name */
    final long f465e;

    /* renamed from: f, reason: collision with root package name */
    final long f466f;

    /* renamed from: g, reason: collision with root package name */
    final float f467g;

    /* renamed from: h, reason: collision with root package name */
    final long f468h;

    /* renamed from: i, reason: collision with root package name */
    final int f469i;

    /* renamed from: j, reason: collision with root package name */
    final CharSequence f470j;

    /* renamed from: k, reason: collision with root package name */
    final long f471k;

    /* renamed from: l, reason: collision with root package name */
    List f472l;

    /* renamed from: m, reason: collision with root package name */
    final long f473m;

    /* renamed from: n, reason: collision with root package name */
    final Bundle f474n;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface Actions {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        private final String f475b;

        /* renamed from: e, reason: collision with root package name */
        private final CharSequence f476e;

        /* renamed from: f, reason: collision with root package name */
        private final int f477f;

        /* renamed from: g, reason: collision with root package name */
        private final Bundle f478g;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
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
            public CustomAction[] newArray(int i6) {
                return new CustomAction[i6];
            }
        }

        CustomAction(Parcel parcel) {
            this.f475b = parcel.readString();
            this.f476e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f477f = parcel.readInt();
            this.f478g = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f476e) + ", mIcon=" + this.f477f + ", mExtras=" + this.f478g;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f475b);
            TextUtils.writeToParcel(this.f476e, parcel, i6);
            parcel.writeInt(this.f477f);
            parcel.writeBundle(this.f478g);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ErrorCode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface MediaKeyAction {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface RepeatMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ShuffleMode {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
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
        public PlaybackStateCompat[] newArray(int i6) {
            return new PlaybackStateCompat[i6];
        }
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f464b = parcel.readInt();
        this.f465e = parcel.readLong();
        this.f467g = parcel.readFloat();
        this.f471k = parcel.readLong();
        this.f466f = parcel.readLong();
        this.f468h = parcel.readLong();
        this.f470j = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f472l = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f473m = parcel.readLong();
        this.f474n = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f469i = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f464b + ", position=" + this.f465e + ", buffered position=" + this.f466f + ", speed=" + this.f467g + ", updated=" + this.f471k + ", actions=" + this.f468h + ", error code=" + this.f469i + ", error message=" + this.f470j + ", custom actions=" + this.f472l + ", active item id=" + this.f473m + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.f464b);
        parcel.writeLong(this.f465e);
        parcel.writeFloat(this.f467g);
        parcel.writeLong(this.f471k);
        parcel.writeLong(this.f466f);
        parcel.writeLong(this.f468h);
        TextUtils.writeToParcel(this.f470j, parcel, i6);
        parcel.writeTypedList(this.f472l);
        parcel.writeLong(this.f473m);
        parcel.writeBundle(this.f474n);
        parcel.writeInt(this.f469i);
    }
}
