package g5;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public String f12241a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12242b;

    /* renamed from: c, reason: collision with root package name */
    public String f12243c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f12242b == oVar.f12242b && this.f12241a.equals(oVar.f12241a)) {
            return this.f12243c.equals(oVar.f12243c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12243c.hashCode() + (((this.f12241a.hashCode() * 31) + (this.f12242b ? 1 : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("http");
        sb.append(this.f12242b ? "s" : StringUtils.EMPTY);
        sb.append("://");
        sb.append(this.f12241a);
        return sb.toString();
    }
}
