package a1;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final D f8255a;

    /* renamed from: b, reason: collision with root package name */
    public final D f8256b;

    public B(D d4, D d7) {
        this.f8255a = d4;
        this.f8256b = d7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && B.class == obj.getClass()) {
            B b9 = (B) obj;
            if (this.f8255a.equals(b9.f8255a) && this.f8256b.equals(b9.f8256b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f8256b.hashCode() + (this.f8255a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        D d4 = this.f8255a;
        sb.append(d4);
        D d7 = this.f8256b;
        if (d4.equals(d7)) {
            str = StringUtils.EMPTY;
        } else {
            str = ", " + d7;
        }
        return B2.v.n(sb, str, "]");
    }
}
