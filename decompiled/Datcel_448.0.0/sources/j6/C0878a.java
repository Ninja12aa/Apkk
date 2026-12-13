package j6;

import i6.C0816b;
import i6.C0817c;

/* renamed from: j6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0878a {

    /* renamed from: a, reason: collision with root package name */
    public final C0816b f13406a;

    /* renamed from: b, reason: collision with root package name */
    public final C0816b f13407b;

    /* renamed from: c, reason: collision with root package name */
    public final C0817c f13408c;

    public C0878a(C0816b c0816b, C0816b c0816b2, C0817c c0817c) {
        this.f13406a = c0816b;
        this.f13407b = c0816b2;
        this.f13408c = c0817c;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0878a) {
            C0878a c0878a = (C0878a) obj;
            if (this.f13406a.equals(c0878a.f13406a)) {
                C0816b c0816b = this.f13407b;
                C0816b c0816b2 = c0878a.f13407b;
                if ((c0816b == null ? c0816b2 == null : c0816b.equals(c0816b2)) && this.f13408c.equals(c0878a.f13408c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f13406a.hashCode();
        C0816b c0816b = this.f13407b;
        return (hashCode ^ (c0816b == null ? 0 : c0816b.hashCode())) ^ this.f13408c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[ ");
        sb.append(this.f13406a);
        sb.append(" , ");
        sb.append(this.f13407b);
        sb.append(" : ");
        C0817c c0817c = this.f13408c;
        sb.append(c0817c == null ? "null" : Integer.valueOf(c0817c.f12585a));
        sb.append(" ]");
        return sb.toString();
    }
}
