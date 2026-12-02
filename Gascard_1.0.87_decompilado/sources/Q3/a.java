package Q3;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3861a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3862b;

    public a(String str, String str2) {
        this.f3861a = str;
        if (str2 != null) {
            this.f3862b = str2;
            return;
        }
        throw new NullPointerException("Null version");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3861a.equals(aVar.f3861a) && this.f3862b.equals(aVar.f3862b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3861a.hashCode() ^ 1000003) * 1000003) ^ this.f3862b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryVersion{libraryName=");
        sb.append(this.f3861a);
        sb.append(", version=");
        return AbstractC0025m0.o(sb, this.f3862b, "}");
    }
}
