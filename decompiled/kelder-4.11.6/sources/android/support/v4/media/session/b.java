package android.support.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;

/* loaded from: classes.dex */
public final class b implements Parcelable.Creator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5325a;

    public /* synthetic */ b(int i5) {
        this.f5325a = i5;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(final Parcel parcel) {
        switch (this.f5325a) {
            case 0:
                MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper = new MediaSessionCompat$ResultReceiverWrapper();
                mediaSessionCompat$ResultReceiverWrapper.f5302S = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return mediaSessionCompat$ResultReceiverWrapper;
            case 1:
                return new Parcelable(parcel) { // from class: android.support.v4.media.session.MediaSessionCompat$QueueItem
                    public static final Parcelable.Creator<MediaSessionCompat$QueueItem> CREATOR = new b(1);

                    /* renamed from: S, reason: collision with root package name */
                    public final MediaDescriptionCompat f5300S;

                    /* renamed from: T, reason: collision with root package name */
                    public final long f5301T;

                    {
                        this.f5300S = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
                        this.f5301T = parcel.readLong();
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final String toString() {
                        StringBuilder sb = new StringBuilder("MediaSession.QueueItem {Description=");
                        sb.append(this.f5300S);
                        sb.append(", Id=");
                        return a.o(sb, this.f5301T, " }");
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i5) {
                        this.f5300S.writeToParcel(parcel2, i5);
                        parcel2.writeLong(this.f5301T);
                    }
                };
            case 2:
                final Parcelable readParcelable = parcel.readParcelable(null);
                return new Parcelable(readParcelable) { // from class: android.support.v4.media.session.MediaSessionCompat$Token
                    public static final Parcelable.Creator<MediaSessionCompat$Token> CREATOR = new b(2);

                    /* renamed from: S, reason: collision with root package name */
                    public final Object f5303S = new Object();

                    /* renamed from: T, reason: collision with root package name */
                    public final Parcelable f5304T;

                    {
                        this.f5304T = readParcelable;
                    }

                    @Override // android.os.Parcelable
                    public final int describeContents() {
                        return 0;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof MediaSessionCompat$Token)) {
                            return false;
                        }
                        MediaSessionCompat$Token mediaSessionCompat$Token = (MediaSessionCompat$Token) obj;
                        Parcelable parcelable = this.f5304T;
                        if (parcelable == null) {
                            return mediaSessionCompat$Token.f5304T == null;
                        }
                        Parcelable parcelable2 = mediaSessionCompat$Token.f5304T;
                        if (parcelable2 == null) {
                            return false;
                        }
                        return parcelable.equals(parcelable2);
                    }

                    public final int hashCode() {
                        Parcelable parcelable = this.f5304T;
                        if (parcelable == null) {
                            return 0;
                        }
                        return parcelable.hashCode();
                    }

                    @Override // android.os.Parcelable
                    public final void writeToParcel(Parcel parcel2, int i5) {
                        parcel2.writeParcelable(this.f5304T, i5);
                    }
                };
            case 3:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.f5305S = parcel.readInt();
                parcelableVolumeInfo.f5307U = parcel.readInt();
                parcelableVolumeInfo.f5308V = parcel.readInt();
                parcelableVolumeInfo.f5309W = parcel.readInt();
                parcelableVolumeInfo.f5306T = parcel.readInt();
                return parcelableVolumeInfo;
            default:
                return new PlaybackStateCompat(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i5) {
        switch (this.f5325a) {
            case 0:
                return new MediaSessionCompat$ResultReceiverWrapper[i5];
            case 1:
                return new MediaSessionCompat$QueueItem[i5];
            case 2:
                return new MediaSessionCompat$Token[i5];
            case 3:
                return new ParcelableVolumeInfo[i5];
            default:
                return new PlaybackStateCompat[i5];
        }
    }
}
