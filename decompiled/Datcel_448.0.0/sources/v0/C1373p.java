package v0;

import java.util.Objects;
import y0.AbstractC1527v;

/* renamed from: v0.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1373p {

    /* renamed from: a, reason: collision with root package name */
    public final String f16983a;

    /* renamed from: b, reason: collision with root package name */
    public final String f16984b;

    static {
        AbstractC1527v.F(0);
        AbstractC1527v.F(1);
    }

    public C1373p(String str, String str2) {
        this.f16983a = AbstractC1527v.N(str);
        this.f16984b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1373p.class == obj.getClass()) {
            C1373p c1373p = (C1373p) obj;
            if (Objects.equals(this.f16983a, c1373p.f16983a) && Objects.equals(this.f16984b, c1373p.f16984b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f16984b.hashCode() * 31;
        String str = this.f16983a;
        return hashCode + (str != null ? str.hashCode() : 0);
    }
}
