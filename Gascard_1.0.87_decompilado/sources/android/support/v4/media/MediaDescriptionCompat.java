package android.support.v4.media;

import X2.u;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new u(19);

    /* renamed from: H, reason: collision with root package name */
    public final String f5521H;

    /* renamed from: L, reason: collision with root package name */
    public final CharSequence f5522L;

    /* renamed from: M, reason: collision with root package name */
    public final CharSequence f5523M;

    /* renamed from: Q, reason: collision with root package name */
    public final CharSequence f5524Q;

    /* renamed from: X, reason: collision with root package name */
    public final Bitmap f5525X;

    /* renamed from: Y, reason: collision with root package name */
    public final Uri f5526Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Bundle f5527Z;

    /* renamed from: a0, reason: collision with root package name */
    public final Uri f5528a0;

    /* renamed from: b0, reason: collision with root package name */
    public MediaDescription f5529b0;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f5521H = str;
        this.f5522L = charSequence;
        this.f5523M = charSequence2;
        this.f5524Q = charSequence3;
        this.f5525X = bitmap;
        this.f5526Y = uri;
        this.f5527Z = bundle;
        this.f5528a0 = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f5522L) + ", " + ((Object) this.f5523M) + ", " + ((Object) this.f5524Q);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        MediaDescription mediaDescription = this.f5529b0;
        if (mediaDescription == null) {
            MediaDescription.Builder builder = new MediaDescription.Builder();
            builder.setMediaId(this.f5521H);
            builder.setTitle(this.f5522L);
            builder.setSubtitle(this.f5523M);
            builder.setDescription(this.f5524Q);
            builder.setIconBitmap(this.f5525X);
            builder.setIconUri(this.f5526Y);
            builder.setExtras(this.f5527Z);
            builder.setMediaUri(this.f5528a0);
            mediaDescription = builder.build();
            this.f5529b0 = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i6);
    }
}
