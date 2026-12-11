package android.support.v4.media;

import U2.x;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new x(16);

    /* renamed from: S, reason: collision with root package name */
    public final String f5288S;

    /* renamed from: T, reason: collision with root package name */
    public final CharSequence f5289T;

    /* renamed from: U, reason: collision with root package name */
    public final CharSequence f5290U;

    /* renamed from: V, reason: collision with root package name */
    public final CharSequence f5291V;

    /* renamed from: W, reason: collision with root package name */
    public final Bitmap f5292W;

    /* renamed from: X, reason: collision with root package name */
    public final Uri f5293X;

    /* renamed from: Y, reason: collision with root package name */
    public final Bundle f5294Y;

    /* renamed from: Z, reason: collision with root package name */
    public final Uri f5295Z;

    /* renamed from: a0, reason: collision with root package name */
    public MediaDescription f5296a0;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f5288S = str;
        this.f5289T = charSequence;
        this.f5290U = charSequence2;
        this.f5291V = charSequence3;
        this.f5292W = bitmap;
        this.f5293X = uri;
        this.f5294Y = bundle;
        this.f5295Z = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f5289T) + ", " + ((Object) this.f5290U) + ", " + ((Object) this.f5291V);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        MediaDescription mediaDescription = this.f5296a0;
        if (mediaDescription == null) {
            MediaDescription.Builder b2 = a.b();
            a.n(b2, this.f5288S);
            a.p(b2, this.f5289T);
            a.o(b2, this.f5290U);
            a.j(b2, this.f5291V);
            a.l(b2, this.f5292W);
            a.m(b2, this.f5293X);
            a.k(b2, this.f5294Y);
            b.b(b2, this.f5295Z);
            mediaDescription = a.a(b2);
            this.f5296a0 = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i5);
    }
}
