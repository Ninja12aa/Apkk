package r2;

import java.io.Serializable;
import java.util.HashMap;

/* renamed from: r2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1202p implements Serializable {
    private static final long serialVersionUID = 20160629001L;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f15706a;

    public C1202p(HashMap proxyEvents) {
        kotlin.jvm.internal.k.f(proxyEvents, "proxyEvents");
        this.f15706a = proxyEvents;
    }

    private final Object readResolve() {
        return new C1203q(this.f15706a);
    }
}
