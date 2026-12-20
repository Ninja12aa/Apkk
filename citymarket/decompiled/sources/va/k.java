package va;

import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final ab.h f35050a;

    public k() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public final ab.h a() {
        return this.f35050a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(int i10, long j10, TimeUnit timeUnit) {
        this(new ab.h(za.e.f36980h, i10, j10, timeUnit));
        aa.k.f(timeUnit, "timeUnit");
    }

    public k(ab.h hVar) {
        aa.k.f(hVar, "delegate");
        this.f35050a = hVar;
    }
}
