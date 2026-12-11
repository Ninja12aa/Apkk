package S0;

import X2.S2;

/* loaded from: classes.dex */
public final class i extends S2 {

    /* renamed from: a, reason: collision with root package name */
    public final b f3030a;

    public i(b latestEvent) {
        kotlin.jvm.internal.l.f(latestEvent, "latestEvent");
        this.f3030a = latestEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i.class == obj.getClass() && kotlin.jvm.internal.l.a(this.f3030a, ((i) obj).f3030a);
    }

    public final int hashCode() {
        return this.f3030a.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f3030a + ", direction=-1)";
    }
}
