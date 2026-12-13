package L5;

import B2.v;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f4335a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4336b;

    public a(String str, String str2) {
        this.f4335a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f4336b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f4335a.equals(aVar.f4335a) && this.f4336b.equals(aVar.f4336b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f4335a.hashCode() ^ 1000003) * 1000003) ^ this.f4336b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f4335a);
        sb.append(", version=");
        return v.n(sb, this.f4336b, "}");
    }
}
