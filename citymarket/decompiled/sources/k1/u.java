package k1;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private final int f29999a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30000b;

    /* renamed from: c, reason: collision with root package name */
    private final String f30001c;

    /* renamed from: d, reason: collision with root package name */
    private final String f30002d;

    /* renamed from: e, reason: collision with root package name */
    private final String f30003e;

    /* renamed from: f, reason: collision with root package name */
    private Bitmap f30004f;

    public u(int i10, int i11, String str, String str2, String str3) {
        this.f29999a = i10;
        this.f30000b = i11;
        this.f30001c = str;
        this.f30002d = str2;
        this.f30003e = str3;
    }

    public Bitmap a() {
        return this.f30004f;
    }

    public String b() {
        return this.f30002d;
    }

    public int c() {
        return this.f30000b;
    }

    public String d() {
        return this.f30001c;
    }

    public int e() {
        return this.f29999a;
    }

    public void f(Bitmap bitmap) {
        this.f30004f = bitmap;
    }
}
