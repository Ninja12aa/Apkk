package O;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f2767a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2768b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2769c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2770d;

    public a(String str, String str2, String str3, String str4) {
        this.f2767a = str;
        this.f2768b = str2;
        this.f2769c = str3;
        this.f2770d = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2767a.equals(aVar.f2767a) && this.f2768b.equals(aVar.f2768b) && this.f2769c.equals(aVar.f2769c) && this.f2770d.equals(aVar.f2770d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f2767a.hashCode() ^ 1000003) * 1000003) ^ this.f2768b.hashCode()) * 1000003) ^ this.f2769c.hashCode()) * 1000003) ^ this.f2770d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb.append(this.f2767a);
        sb.append(", eglVersion=");
        sb.append(this.f2768b);
        sb.append(", glExtensions=");
        sb.append(this.f2769c);
        sb.append(", eglExtensions=");
        return AbstractC0020i.m(sb, this.f2770d, "}");
    }
}
