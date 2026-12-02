package k0;

import android.net.Uri;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f11408a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11409b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11410c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11411d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11412e;

    /* renamed from: f, reason: collision with root package name */
    public final int f11413f;

    public g(Uri uri, int i6, int i7, boolean z3, int i8) {
        uri.getClass();
        this.f11408a = uri;
        this.f11409b = i6;
        this.f11410c = i7;
        this.f11411d = z3;
        this.f11412e = null;
        this.f11413f = i8;
    }

    public g(String str, String str2) {
        this.f11408a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f11409b = 0;
        this.f11410c = 400;
        this.f11411d = false;
        this.f11412e = str2;
        this.f11413f = 0;
    }
}
