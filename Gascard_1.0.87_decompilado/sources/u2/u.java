package u2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final C1803b f13567a;

    /* renamed from: b, reason: collision with root package name */
    public final s2.d f13568b;

    public /* synthetic */ u(C1803b c1803b, s2.d dVar) {
        this.f13567a = c1803b;
        this.f13568b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof u)) {
            u uVar = (u) obj;
            if (v2.v.k(this.f13567a, uVar.f13567a) && v2.v.k(this.f13568b, uVar.f13568b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f13567a, this.f13568b});
    }

    public final String toString() {
        io.sentry.util.q qVar = new io.sentry.util.q(this);
        qVar.n("key", this.f13567a);
        qVar.n("feature", this.f13568b);
        return qVar.toString();
    }
}
