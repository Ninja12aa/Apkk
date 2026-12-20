package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.a;
import android.support.v4.media.d;
import android.support.v4.media.session.MediaSessionCompat;

/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f828a;

    /* renamed from: b, reason: collision with root package name */
    private final CharSequence f829b;

    /* renamed from: c, reason: collision with root package name */
    private final CharSequence f830c;

    /* renamed from: d, reason: collision with root package name */
    private final CharSequence f831d;

    /* renamed from: e, reason: collision with root package name */
    private final Bitmap f832e;

    /* renamed from: f, reason: collision with root package name */
    private final Uri f833f;

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f834g;

    /* renamed from: h, reason: collision with root package name */
    private final Uri f835h;

    /* renamed from: i, reason: collision with root package name */
    private Object f836i;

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
        public MediaDescriptionCompat[] newArray(int i10) {
            return new MediaDescriptionCompat[i10];
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private String f837a;

        /* renamed from: b, reason: collision with root package name */
        private CharSequence f838b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f839c;

        /* renamed from: d, reason: collision with root package name */
        private CharSequence f840d;

        /* renamed from: e, reason: collision with root package name */
        private Bitmap f841e;

        /* renamed from: f, reason: collision with root package name */
        private Uri f842f;

        /* renamed from: g, reason: collision with root package name */
        private Bundle f843g;

        /* renamed from: h, reason: collision with root package name */
        private Uri f844h;

        public MediaDescriptionCompat a() {
            return new MediaDescriptionCompat(this.f837a, this.f838b, this.f839c, this.f840d, this.f841e, this.f842f, this.f843g, this.f844h);
        }

        public b b(CharSequence charSequence) {
            this.f840d = charSequence;
            return this;
        }

        public b c(Bundle bundle) {
            this.f843g = bundle;
            return this;
        }

        public b d(Bitmap bitmap) {
            this.f841e = bitmap;
            return this;
        }

        public b e(Uri uri) {
            this.f842f = uri;
            return this;
        }

        public b f(String str) {
            this.f837a = str;
            return this;
        }

        public b g(Uri uri) {
            this.f844h = uri;
            return this;
        }

        public b h(CharSequence charSequence) {
            this.f839c = charSequence;
            return this;
        }

        public b i(CharSequence charSequence) {
            this.f838b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f828a = str;
        this.f829b = charSequence;
        this.f830c = charSequence2;
        this.f831d = charSequence3;
        this.f832e = bitmap;
        this.f833f = uri;
        this.f834g = bundle;
        this.f835h = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat a(Object obj) {
        Uri uri;
        Bundle bundle = null;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        b bVar = new b();
        bVar.f(android.support.v4.media.a.f(obj));
        bVar.i(android.support.v4.media.a.h(obj));
        bVar.h(android.support.v4.media.a.g(obj));
        bVar.b(android.support.v4.media.a.b(obj));
        bVar.d(android.support.v4.media.a.d(obj));
        bVar.e(android.support.v4.media.a.e(obj));
        Bundle c10 = android.support.v4.media.a.c(obj);
        if (c10 != null) {
            MediaSessionCompat.a(c10);
            uri = (Uri) c10.getParcelable("android.support.v4.media.description.MEDIA_URI");
        } else {
            uri = null;
        }
        if (uri != null) {
            if (!c10.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || c10.size() != 2) {
                c10.remove("android.support.v4.media.description.MEDIA_URI");
                c10.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            }
            bVar.c(bundle);
            if (uri == null) {
                bVar.g(uri);
            } else if (i10 >= 23) {
                bVar.g(d.a(obj));
            }
            MediaDescriptionCompat a10 = bVar.a();
            a10.f836i = obj;
            return a10;
        }
        bundle = c10;
        bVar.c(bundle);
        if (uri == null) {
        }
        MediaDescriptionCompat a102 = bVar.a();
        a102.f836i = obj;
        return a102;
    }

    public Object b() {
        Object obj = this.f836i;
        if (obj != null) {
            return obj;
        }
        int i10 = Build.VERSION.SDK_INT;
        Object b10 = a.C0007a.b();
        a.C0007a.g(b10, this.f828a);
        a.C0007a.i(b10, this.f829b);
        a.C0007a.h(b10, this.f830c);
        a.C0007a.c(b10, this.f831d);
        a.C0007a.e(b10, this.f832e);
        a.C0007a.f(b10, this.f833f);
        Bundle bundle = this.f834g;
        if (i10 < 23 && this.f835h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f835h);
        }
        a.C0007a.d(b10, bundle);
        if (i10 >= 23) {
            d.a.a(b10, this.f835h);
        }
        Object a10 = a.C0007a.a(b10);
        this.f836i = a10;
        return a10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f829b) + ", " + ((Object) this.f830c) + ", " + ((Object) this.f831d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        android.support.v4.media.a.i(b(), parcel, i10);
    }
}
