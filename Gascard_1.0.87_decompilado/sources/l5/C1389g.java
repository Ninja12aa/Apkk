package l5;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1389g {

    /* renamed from: a, reason: collision with root package name */
    public String f11568a;

    /* renamed from: b, reason: collision with root package name */
    public C1388f f11569b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f11570c;

    /* renamed from: d, reason: collision with root package name */
    public Map f11571d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1389g.class == obj.getClass()) {
            C1389g c1389g = (C1389g) obj;
            if (this.f11568a.equals(c1389g.f11568a) && this.f11569b.equals(c1389g.f11569b) && Objects.equals(this.f11570c, c1389g.f11570c) && this.f11571d.equals(c1389g.f11571d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f11568a, this.f11569b, this.f11570c, this.f11571d);
    }
}
