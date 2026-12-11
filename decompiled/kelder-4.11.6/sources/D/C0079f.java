package D;

import B.AbstractC0020i;

/* renamed from: D.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0079f {

    /* renamed from: a, reason: collision with root package name */
    public final int f1090a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1091b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1092c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1093d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1094e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1095f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1096g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1097h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1098i;
    public final int j;

    public C0079f(int i5, String str, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f1090a = i5;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f1091b = str;
        this.f1092c = i6;
        this.f1093d = i7;
        this.f1094e = i8;
        this.f1095f = i9;
        this.f1096g = i10;
        this.f1097h = i11;
        this.f1098i = i12;
        this.j = i13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0079f) {
            C0079f c0079f = (C0079f) obj;
            if (this.f1090a == c0079f.f1090a && this.f1091b.equals(c0079f.f1091b) && this.f1092c == c0079f.f1092c && this.f1093d == c0079f.f1093d && this.f1094e == c0079f.f1094e && this.f1095f == c0079f.f1095f && this.f1096g == c0079f.f1096g && this.f1097h == c0079f.f1097h && this.f1098i == c0079f.f1098i && this.j == c0079f.j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.f1090a ^ 1000003) * 1000003) ^ this.f1091b.hashCode()) * 1000003) ^ this.f1092c) * 1000003) ^ this.f1093d) * 1000003) ^ this.f1094e) * 1000003) ^ this.f1095f) * 1000003) ^ this.f1096g) * 1000003) ^ this.f1097h) * 1000003) ^ this.f1098i) * 1000003) ^ this.j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoProfileProxy{codec=");
        sb.append(this.f1090a);
        sb.append(", mediaType=");
        sb.append(this.f1091b);
        sb.append(", bitrate=");
        sb.append(this.f1092c);
        sb.append(", frameRate=");
        sb.append(this.f1093d);
        sb.append(", width=");
        sb.append(this.f1094e);
        sb.append(", height=");
        sb.append(this.f1095f);
        sb.append(", profile=");
        sb.append(this.f1096g);
        sb.append(", bitDepth=");
        sb.append(this.f1097h);
        sb.append(", chromaSubsampling=");
        sb.append(this.f1098i);
        sb.append(", hdrFormat=");
        return AbstractC0020i.k(sb, this.j, "}");
    }
}
