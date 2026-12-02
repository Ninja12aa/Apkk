package R;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3879a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3880b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3881c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3882d;

    public a(String str, String str2, String str3, String str4) {
        this.f3879a = str;
        this.f3880b = str2;
        this.f3881c = str3;
        this.f3882d = str4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3879a.equals(aVar.f3879a) && this.f3880b.equals(aVar.f3880b) && this.f3881c.equals(aVar.f3881c) && this.f3882d.equals(aVar.f3882d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f3879a.hashCode() ^ 1000003) * 1000003) ^ this.f3880b.hashCode()) * 1000003) ^ this.f3881c.hashCode()) * 1000003) ^ this.f3882d.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb.append(this.f3879a);
        sb.append(", eglVersion=");
        sb.append(this.f3880b);
        sb.append(", glExtensions=");
        sb.append(this.f3881c);
        sb.append(", eglExtensions=");
        return AbstractC0025m0.o(sb, this.f3882d, "}");
    }
}
