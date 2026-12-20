package d9;

import d9.c;
import java.util.Map;

/* loaded from: classes3.dex */
final class a extends c.AbstractC0191c {

    /* renamed from: a, reason: collision with root package name */
    private final Map f26199a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f26200b;

    a(Map map, Map map2) {
        if (map == null) {
            throw new NullPointerException("Null numbersOfLatencySampledSpans");
        }
        this.f26199a = map;
        if (map2 == null) {
            throw new NullPointerException("Null numbersOfErrorSampledSpans");
        }
        this.f26200b = map2;
    }

    @Override // d9.c.AbstractC0191c
    public Map b() {
        return this.f26200b;
    }

    @Override // d9.c.AbstractC0191c
    public Map c() {
        return this.f26199a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c.AbstractC0191c)) {
            return false;
        }
        c.AbstractC0191c abstractC0191c = (c.AbstractC0191c) obj;
        return this.f26199a.equals(abstractC0191c.c()) && this.f26200b.equals(abstractC0191c.b());
    }

    public int hashCode() {
        return ((this.f26199a.hashCode() ^ 1000003) * 1000003) ^ this.f26200b.hashCode();
    }

    public String toString() {
        return "PerSpanNameSummary{numbersOfLatencySampledSpans=" + this.f26199a + ", numbersOfErrorSampledSpans=" + this.f26200b + "}";
    }
}
