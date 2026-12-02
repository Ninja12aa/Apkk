package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.b;
import android.support.v4.media.session.MediaSessionCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final String f428b;

    /* renamed from: e, reason: collision with root package name */
    private final CharSequence f429e;

    /* renamed from: f, reason: collision with root package name */
    private final CharSequence f430f;

    /* renamed from: g, reason: collision with root package name */
    private final CharSequence f431g;

    /* renamed from: h, reason: collision with root package name */
    private final Bitmap f432h;

    /* renamed from: i, reason: collision with root package name */
    private final Uri f433i;

    /* renamed from: j, reason: collision with root package name */
    private final Bundle f434j;

    /* renamed from: k, reason: collision with root package name */
    private final Uri f435k;

    /* renamed from: l, reason: collision with root package name */
    private Object f436l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return MediaDescriptionCompat.a(android.support.v4.media.a.a(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaDescriptionCompat[] newArray(int i6) {
            return new MediaDescriptionCompat[i6];
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f437a;

        /* renamed from: b, reason: collision with root package name */
        private CharSequence f438b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f439c;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f440d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f441e;

        /* renamed from: f, reason: collision with root package name */
        private Uri f442f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f443g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f444h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f437a, this.f438b, this.f439c, this.f440d, this.f441e, this.f442f, this.f443g, this.f444h);
        }

        public b b(CharSequence charSequence) {
            this.f440d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f443g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f441e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f442f = uri;
            return this;
        }

        public b f(String str) {
            this.f437a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f444h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f439c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f438b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f428b = str;
        this.f429e = charSequence;
        this.f430f = charSequence2;
        this.f431g = charSequence3;
        this.f432h = bitmap;
        this.f433i = uri;
        this.f434j = bundle;
        this.f435k = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        b bVar = new b();
        bVar.f(android.support.v4.media.a.f(obj));
        bVar.i(android.support.v4.media.a.h(obj));
        bVar.h(android.support.v4.media.a.g(obj));
        bVar.b(android.support.v4.media.a.b(obj));
        bVar.d(android.support.v4.media.a.d(obj));
        bVar.e(android.support.v4.media.a.e(obj));
        Bundle c7 = android.support.v4.media.a.c(obj);
        if (c7 != null) {
            MediaSessionCompat.a(c7);
            uri = (Uri) c7.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri != null) {
            if (!c7.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || c7.size() != 2) {
                c7.remove("android.support.v4.media.description.MEDIA_URI");
                c7.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            }
            bVar.c(bundle);
            if (uri == null) {
                bVar.g(uri);
            } else {
                bVar.g(android.support.v4.media.b.a(obj));
            }
            MediaDescriptionCompat a7 = bVar.a();
            a7.f436l = obj;
            return a7;
        }
        bundle = c7;
        bVar.c(bundle);
        if (uri == null) {
        }
        MediaDescriptionCompat a72 = bVar.a();
        a72.f436l = obj;
        return a72;
    }

    public Object d() {
        Object obj = this.f436l;
        if (obj == null) {
            Object b7 = a.C0006a.b();
            a.C0006a.g(b7, this.f428b);
            a.C0006a.i(b7, this.f429e);
            a.C0006a.h(b7, this.f430f);
            a.C0006a.c(b7, this.f431g);
            a.C0006a.e(b7, this.f432h);
            a.C0006a.f(b7, this.f433i);
            a.C0006a.d(b7, this.f434j);
            b.a.a(b7, this.f435k);
            Object a7 = a.C0006a.a(b7);
            this.f436l = a7;
            return a7;
        }
        return obj;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f429e) + ", " + ((Object) this.f430f) + ", " + ((Object) this.f431g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        android.support.v4.media.a.i(d(), parcel, i6);
    }
}
