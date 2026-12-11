package C;

import B.AbstractC0020i;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final M.g f406a;

    /* renamed from: b, reason: collision with root package name */
    public final M.g f407b;

    /* renamed from: c, reason: collision with root package name */
    public final int f408c;

    /* renamed from: d, reason: collision with root package name */
    public final int f409d;

    public c(M.g gVar, M.g gVar2, int i5, int i6) {
        this.f406a = gVar;
        this.f407b = gVar2;
        this.f408c = i5;
        this.f409d = i6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f406a.equals(cVar.f406a) && this.f407b.equals(cVar.f407b) && this.f408c == cVar.f408c && this.f409d == cVar.f409d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f406a.hashCode() ^ 1000003) * 1000003) ^ this.f407b.hashCode()) * 1000003) ^ this.f408c) * 1000003) ^ this.f409d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("In{edge=");
        sb.append(this.f406a);
        sb.append(", postviewEdge=");
        sb.append(this.f407b);
        sb.append(", inputFormat=");
        sb.append(this.f408c);
        sb.append(", outputFormat=");
        return AbstractC0020i.k(sb, this.f409d, "}");
    }
}
