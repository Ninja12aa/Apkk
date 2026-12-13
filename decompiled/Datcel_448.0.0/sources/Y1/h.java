package Y1;

import B2.v;
import java.math.BigInteger;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import x7.C1499h;

/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public static final h f7832f;

    /* renamed from: a, reason: collision with root package name */
    public final int f7833a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7834b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7835c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7836d;

    /* renamed from: e, reason: collision with root package name */
    public final C1499h f7837e = AbstractC1032b.D(new g(this, 0));

    static {
        new h(0, 0, 0, StringUtils.EMPTY);
        f7832f = new h(0, 1, 0, StringUtils.EMPTY);
        new h(1, 0, 0, StringUtils.EMPTY);
    }

    public h(int i9, int i10, int i11, String str) {
        this.f7833a = i9;
        this.f7834b = i10;
        this.f7835c = i11;
        this.f7836d = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h other = (h) obj;
        k.f(other, "other");
        Object value = this.f7837e.getValue();
        k.e(value, "<get-bigInteger>(...)");
        Object value2 = other.f7837e.getValue();
        k.e(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f7833a == hVar.f7833a && this.f7834b == hVar.f7834b && this.f7835c == hVar.f7835c;
    }

    public final int hashCode() {
        return ((((527 + this.f7833a) * 31) + this.f7834b) * 31) + this.f7835c;
    }

    public final String toString() {
        String str = this.f7836d;
        String h9 = !P7.h.J(str) ? U4.e.h("-", str) : StringUtils.EMPTY;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7833a);
        sb.append('.');
        sb.append(this.f7834b);
        sb.append('.');
        return v.m(sb, this.f7835c, h9);
    }
}
