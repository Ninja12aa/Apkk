package R;

import android.net.Uri;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f5652a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5653b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5654c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5655d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5656e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5657f;

    public i(Uri uri, int i9, int i10, boolean z8, int i11) {
        uri.getClass();
        this.f5652a = uri;
        this.f5653b = i9;
        this.f5654c = i10;
        this.f5655d = z8;
        this.f5656e = null;
        this.f5657f = i11;
    }

    public i(String str, String str2) {
        this.f5652a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.f5653b = 0;
        this.f5654c = 400;
        this.f5655d = false;
        this.f5656e = str2;
        this.f5657f = 0;
    }
}
