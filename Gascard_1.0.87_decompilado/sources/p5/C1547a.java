package p5;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: p5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1547a {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f12366a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1547a.class == obj.getClass()) {
            return this.f12366a.equals(((C1547a) obj).f12366a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f12366a);
    }
}
