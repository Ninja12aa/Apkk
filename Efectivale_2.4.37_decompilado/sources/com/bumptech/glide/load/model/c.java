package com.bumptech.glide.load.model;

import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Headers f6417b;

    /* renamed from: c, reason: collision with root package name */
    private final URL f6418c;

    /* renamed from: d, reason: collision with root package name */
    private final String f6419d;

    /* renamed from: e, reason: collision with root package name */
    private String f6420e;

    /* renamed from: f, reason: collision with root package name */
    private URL f6421f;

    /* renamed from: g, reason: collision with root package name */
    private volatile byte[] f6422g;

    /* renamed from: h, reason: collision with root package name */
    private int f6423h;

    public c(URL url) {
        this(url, Headers.f6404b);
    }

    private byte[] d() {
        if (this.f6422g == null) {
            this.f6422g = c().getBytes(Key.f5986a);
        }
        return this.f6422g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f6420e)) {
            String str = this.f6419d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) a1.j.e(this.f6418c)).toString();
            }
            this.f6420e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f6420e;
    }

    private URL g() {
        if (this.f6421f == null) {
            this.f6421f = new URL(f());
        }
        return this.f6421f;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f6419d;
        if (str != null) {
            return str;
        }
        return ((URL) a1.j.e(this.f6418c)).toString();
    }

    public Map e() {
        return this.f6417b.a();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (c().equals(cVar.c()) && this.f6417b.equals(cVar.f6417b)) {
                return true;
            }
        }
        return false;
    }

    public URL h() {
        return g();
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f6423h == 0) {
            int hashCode = c().hashCode();
            this.f6423h = hashCode;
            this.f6423h = (hashCode * 31) + this.f6417b.hashCode();
        }
        return this.f6423h;
    }

    public String toString() {
        return c();
    }

    public c(String str) {
        this(str, Headers.f6404b);
    }

    public c(URL url, Headers headers) {
        this.f6418c = (URL) a1.j.e(url);
        this.f6419d = null;
        this.f6417b = (Headers) a1.j.e(headers);
    }

    public c(String str, Headers headers) {
        this.f6418c = null;
        this.f6419d = a1.j.c(str);
        this.f6417b = (Headers) a1.j.e(headers);
    }
}
