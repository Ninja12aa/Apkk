package Y1;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f5281a;

    public c(String str) {
        if (str != null) {
            this.f5281a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        return this.f5281a.equals(((c) obj).f5281a);
    }

    public final int hashCode() {
        return this.f5281a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC0025m0.o(new StringBuilder("Encoding{name=\""), this.f5281a, "\"}");
    }
}
