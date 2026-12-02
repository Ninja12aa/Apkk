package L5;

import G5.i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends a {
    static {
        new a((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            char c6 = this.f1935H;
            char c7 = this.f1936L;
            if (i.g(c6, c7) > 0) {
                c cVar = (c) obj;
                if (i.g(cVar.f1935H, cVar.f1936L) > 0) {
                    return true;
                }
            }
            c cVar2 = (c) obj;
            if (c6 == cVar2.f1935H && c7 == cVar2.f1936L) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        char c6 = this.f1935H;
        char c7 = this.f1936L;
        if (i.g(c6, c7) > 0) {
            return -1;
        }
        return (c6 * 31) + c7;
    }

    public final String toString() {
        return this.f1935H + ".." + this.f1936L;
    }
}
