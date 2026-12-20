package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f10901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f10902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f10903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f10905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f10906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f10907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f10908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Bundle f10909k;

    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final CharSequence f10911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10912c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f10913d;

        public static class a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public final CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final CustomAction[] newArray(int i10) {
                return new CustomAction[i10];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f10910a = parcel.readString();
            this.f10911b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f10912c = parcel.readInt();
            this.f10913d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        public CustomAction(String str, CharSequence charSequence, int i10, Bundle bundle) {
            this.f10910a = str;
            this.f10911b = charSequence;
            this.f10912c = i10;
            this.f10913d = bundle;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final String toString() {
            return "Action:mName='" + ((Object) this.f10911b) + ", mIcon=" + this.f10912c + ", mExtras=" + this.f10913d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f10910a);
            TextUtils.writeToParcel(this.f10911b, parcel, i10);
            parcel.writeInt(this.f10912c);
            parcel.writeBundle(this.f10913d);
        }
    }

    public static class a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final PlaybackStateCompat[] newArray(int i10) {
            return new PlaybackStateCompat[i10];
        }
    }

    public PlaybackStateCompat(int i10, long j10, long j11, float f10, long j12, int i11, CharSequence charSequence, long j13, List<CustomAction> list, long j14, Bundle bundle) {
        this.f10899a = i10;
        this.f10900b = j10;
        this.f10901c = j11;
        this.f10902d = f10;
        this.f10903e = j12;
        this.f10904f = i11;
        this.f10905g = charSequence;
        this.f10906h = j13;
        this.f10907i = new ArrayList(list);
        this.f10908j = j14;
        this.f10909k = bundle;
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f10899a = parcel.readInt();
        this.f10900b = parcel.readLong();
        this.f10902d = parcel.readFloat();
        this.f10906h = parcel.readLong();
        this.f10901c = parcel.readLong();
        this.f10903e = parcel.readLong();
        this.f10905g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f10907i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f10908j = parcel.readLong();
        this.f10909k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f10904f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PlaybackState {state=");
        sb2.append(this.f10899a);
        sb2.append(", position=");
        sb2.append(this.f10900b);
        sb2.append(", buffered position=");
        sb2.append(this.f10901c);
        sb2.append(", speed=");
        sb2.append(this.f10902d);
        sb2.append(", updated=");
        sb2.append(this.f10906h);
        sb2.append(", actions=");
        sb2.append(this.f10903e);
        sb2.append(", error code=");
        sb2.append(this.f10904f);
        sb2.append(", error message=");
        sb2.append(this.f10905g);
        sb2.append(", custom actions=");
        sb2.append(this.f10907i);
        sb2.append(", active item id=");
        return c.l(sb2, this.f10908j, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f10899a);
        parcel.writeLong(this.f10900b);
        parcel.writeFloat(this.f10902d);
        parcel.writeLong(this.f10906h);
        parcel.writeLong(this.f10901c);
        parcel.writeLong(this.f10903e);
        TextUtils.writeToParcel(this.f10905g, parcel, i10);
        parcel.writeTypedList(this.f10907i);
        parcel.writeLong(this.f10908j);
        parcel.writeBundle(this.f10909k);
        parcel.writeInt(this.f10904f);
    }
}
