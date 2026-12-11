package V;

import B.AbstractC0020i;

/* renamed from: V.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0189e {

    /* renamed from: a, reason: collision with root package name */
    public final C0196l f3338a;

    /* renamed from: b, reason: collision with root package name */
    public final C0185a f3339b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3340c;

    public C0189e(C0196l c0196l, C0185a c0185a, int i5) {
        this.f3338a = c0196l;
        this.f3339b = c0185a;
        this.f3340c = i5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0189e) {
            C0189e c0189e = (C0189e) obj;
            if (this.f3338a.equals(c0189e.f3338a) && this.f3339b.equals(c0189e.f3339b) && this.f3340c == c0189e.f3340c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f3338a.hashCode() ^ 1000003) * 1000003) ^ this.f3339b.hashCode()) * 1000003) ^ this.f3340c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSpec{videoSpec=");
        sb.append(this.f3338a);
        sb.append(", audioSpec=");
        sb.append(this.f3339b);
        sb.append(", outputFormat=");
        return AbstractC0020i.k(sb, this.f3340c, "}");
    }
}
