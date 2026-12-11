package b0;

import D.C0079f;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f6315a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6316b;

    /* renamed from: c, reason: collision with root package name */
    public final C0079f f6317c;

    public b(String str, int i5, C0079f c0079f) {
        this.f6315a = str;
        this.f6316b = i5;
        this.f6317c = c0079f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f6315a.equals(bVar.f6315a) && this.f6316b == bVar.f6316b) {
                C0079f c0079f = bVar.f6317c;
                C0079f c0079f2 = this.f6317c;
                if (c0079f2 != null ? c0079f2.equals(c0079f) : c0079f == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f6315a.hashCode() ^ 1000003) * 1000003) ^ this.f6316b) * 1000003;
        C0079f c0079f = this.f6317c;
        return hashCode ^ (c0079f == null ? 0 : c0079f.hashCode());
    }

    public final String toString() {
        return "VideoMimeInfo{mimeType=" + this.f6315a + ", profile=" + this.f6316b + ", compatibleVideoProfile=" + this.f6317c + "}";
    }
}
