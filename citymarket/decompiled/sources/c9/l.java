package c9;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class l {

    /* renamed from: c, reason: collision with root package name */
    private static final Map f5820c = Collections.emptyMap();

    /* renamed from: d, reason: collision with root package name */
    private static final Set f5821d = Collections.unmodifiableSet(EnumSet.noneOf(a.class));

    /* renamed from: a, reason: collision with root package name */
    private final n f5822a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f5823b;

    public enum a {
        RECORD_EVENTS
    }

    protected l(n nVar, EnumSet enumSet) {
        this.f5822a = (n) b9.b.b(nVar, "context");
        Set unmodifiableSet = enumSet == null ? f5821d : Collections.unmodifiableSet(EnumSet.copyOf(enumSet));
        this.f5823b = unmodifiableSet;
        b9.b.a(!nVar.c().d() || unmodifiableSet.contains(a.RECORD_EVENTS), "Span is sampled, but does not have RECORD_EVENTS set.");
    }

    public final void a(String str) {
        b9.b.b(str, "description");
        b(str, f5820c);
    }

    public abstract void b(String str, Map map);

    public abstract void c(k kVar);

    public final void d() {
        e(j.f5816a);
    }

    public abstract void e(j jVar);

    public final n f() {
        return this.f5822a;
    }

    public abstract void g(String str, c9.a aVar);
}
