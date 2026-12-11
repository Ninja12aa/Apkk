package D;

import B.AbstractC0020i;

/* renamed from: D.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0075d {

    /* renamed from: a, reason: collision with root package name */
    public final int f1071a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1072b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1073c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1074d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1075e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1076f;

    public C0075d(int i5, String str, int i6, int i7, int i8, int i9) {
        this.f1071a = i5;
        if (str == null) {
            throw new NullPointerException("Null mediaType");
        }
        this.f1072b = str;
        this.f1073c = i6;
        this.f1074d = i7;
        this.f1075e = i8;
        this.f1076f = i9;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0075d) {
            C0075d c0075d = (C0075d) obj;
            if (this.f1071a == c0075d.f1071a && this.f1072b.equals(c0075d.f1072b) && this.f1073c == c0075d.f1073c && this.f1074d == c0075d.f1074d && this.f1075e == c0075d.f1075e && this.f1076f == c0075d.f1076f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.f1071a ^ 1000003) * 1000003) ^ this.f1072b.hashCode()) * 1000003) ^ this.f1073c) * 1000003) ^ this.f1074d) * 1000003) ^ this.f1075e) * 1000003) ^ this.f1076f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioProfileProxy{codec=");
        sb.append(this.f1071a);
        sb.append(", mediaType=");
        sb.append(this.f1072b);
        sb.append(", bitrate=");
        sb.append(this.f1073c);
        sb.append(", sampleRate=");
        sb.append(this.f1074d);
        sb.append(", channels=");
        sb.append(this.f1075e);
        sb.append(", profile=");
        return AbstractC0020i.k(sb, this.f1076f, "}");
    }
}
