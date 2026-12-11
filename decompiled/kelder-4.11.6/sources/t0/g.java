package t0;

import android.net.Uri;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f11802a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11803b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11804c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11805d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11806e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11807f;

    public g(Uri uri, int i5, int i6, boolean z2, String str, int i7) {
        uri.getClass();
        this.f11802a = uri;
        this.f11803b = i5;
        this.f11804c = i6;
        this.f11805d = z2;
        this.f11806e = str;
        this.f11807f = i7;
    }

    public g(String str, String str2) {
        this.f11802a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f11803b = 0;
        this.f11804c = 400;
        this.f11805d = false;
        this.f11806e = str2;
        this.f11807f = 0;
    }
}
