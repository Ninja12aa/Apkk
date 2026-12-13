package android.support.v4.media;

import X4.I;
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
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new I(15);

    /* renamed from: a, reason: collision with root package name */
    public final String f8508a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f8509b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f8510c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f8511d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f8512e;

    /* renamed from: f, reason: collision with root package name */
    public final Uri f8513f;

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f8514t;

    /* renamed from: u, reason: collision with root package name */
    public final Uri f8515u;

    /* renamed from: v, reason: collision with root package name */
    public MediaDescription f8516v;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f8508a = str;
        this.f8509b = charSequence;
        this.f8510c = charSequence2;
        this.f8511d = charSequence3;
        this.f8512e = bitmap;
        this.f8513f = uri;
        this.f8514t = bundle;
        this.f8515u = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f8509b) + ", " + ((Object) this.f8510c) + ", " + ((Object) this.f8511d);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        MediaDescription mediaDescription = this.f8516v;
        if (mediaDescription == null) {
            MediaDescription.Builder b9 = a.b();
            a.n(b9, this.f8508a);
            a.p(b9, this.f8509b);
            a.o(b9, this.f8510c);
            a.j(b9, this.f8511d);
            a.l(b9, this.f8512e);
            a.m(b9, this.f8513f);
            a.k(b9, this.f8514t);
            b.b(b9, this.f8515u);
            mediaDescription = a.a(b9);
            this.f8516v = mediaDescription;
        }
        mediaDescription.writeToParcel(parcel, i9);
    }
}
