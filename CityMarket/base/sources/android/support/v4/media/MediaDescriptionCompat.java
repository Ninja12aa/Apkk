package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f10843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f10844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f10845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bitmap f10846e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f10847f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f10848g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Uri f10849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaDescription f10850i;

    public static class a implements Parcelable.Creator<MediaDescriptionCompat> {
        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f10851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public CharSequence f10852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f10853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f10854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bitmap f10855e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Uri f10856f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Bundle f10857g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Uri f10858h;
    }

    public MediaDescriptionCompat(Parcel parcel) {
        this.f10842a = parcel.readString();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f10843b = (CharSequence) creator.createFromParcel(parcel);
        this.f10844c = (CharSequence) creator.createFromParcel(parcel);
        this.f10845d = (CharSequence) creator.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.f10846e = (Bitmap) parcel.readParcelable(classLoader);
        this.f10847f = (Uri) parcel.readParcelable(classLoader);
        this.f10848g = parcel.readBundle(classLoader);
        this.f10849h = (Uri) parcel.readParcelable(classLoader);
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f10842a = str;
        this.f10843b = charSequence;
        this.f10844c = charSequence2;
        this.f10845d = charSequence3;
        this.f10846e = bitmap;
        this.f10847f = uri;
        this.f10848g = bundle;
        this.f10849h = uri2;
    }

    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        MediaDescription mediaDescription = (MediaDescription) obj;
        bVar.f10851a = mediaDescription.getMediaId();
        bVar.f10852b = mediaDescription.getTitle();
        bVar.f10853c = mediaDescription.getSubtitle();
        bVar.f10854d = mediaDescription.getDescription();
        bVar.f10855e = mediaDescription.getIconBitmap();
        bVar.f10856f = mediaDescription.getIconUri();
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            MediaSessionCompat.a(extras);
            uri = (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri == null) {
            bundle = extras;
        } else if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
            extras.remove("android.support.v4.media.description.MEDIA_URI");
            extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            bundle = extras;
        }
        bVar.f10857g = bundle;
        if (uri != null) {
            bVar.f10858h = uri;
        } else {
            bVar.f10858h = mediaDescription.getMediaUri();
        }
        MediaDescriptionCompat mediaDescriptionCompat = new MediaDescriptionCompat(bVar.f10851a, bVar.f10852b, bVar.f10853c, bVar.f10854d, bVar.f10855e, bVar.f10856f, bVar.f10857g, bVar.f10858h);
        mediaDescriptionCompat.f10850i = mediaDescription;
        return mediaDescriptionCompat;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f10843b) + ", " + ((Object) this.f10844c) + ", " + ((Object) this.f10845d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        MediaDescription mediaDescriptionBuild = this.f10850i;
        if (mediaDescriptionBuild == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f10842a);
            builder.setTitle(this.f10843b);
            builder.setSubtitle(this.f10844c);
            builder.setDescription(this.f10845d);
            builder.setIconBitmap(this.f10846e);
            builder.setIconUri(this.f10847f);
            builder.setExtras(this.f10848g);
            builder.setMediaUri(this.f10849h);
            mediaDescriptionBuild = builder.build();
            this.f10850i = mediaDescriptionBuild;
        }
        mediaDescriptionBuild.writeToParcel(parcel, i10);
    }
}
