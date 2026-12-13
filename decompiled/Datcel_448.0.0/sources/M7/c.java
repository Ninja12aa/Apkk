package M7;

import kotlin.jvm.internal.k;

/* loaded from: classes.dex */
public final class c extends a {
    static {
        new c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        char c3 = this.f4404a;
        char c9 = this.f4405b;
        if (k.h(c3, c9) > 0) {
            c cVar = (c) obj;
            if (k.h(cVar.f4404a, cVar.f4405b) > 0) {
                return true;
            }
        }
        c cVar2 = (c) obj;
        return c3 == cVar2.f4404a && c9 == cVar2.f4405b;
    }

    public final int hashCode() {
        char c3 = this.f4404a;
        char c9 = this.f4405b;
        if (k.h(c3, c9) > 0) {
            return -1;
        }
        return (c3 * 31) + c9;
    }

    public final String toString() {
        return this.f4404a + ".." + this.f4405b;
    }
}
