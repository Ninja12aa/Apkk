package p107gc;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: gc.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2799q2 extends AbstractC2700a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<C2800q3> f28387c;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2800q3.f28391f);
        linkedHashSet.add(C2800q3.f28392g);
        linkedHashSet.add(C2800q3.f28393h);
        linkedHashSet.add(C2800q3.f28398m);
        linkedHashSet.add(C2800q3.f28399n);
        linkedHashSet.add(C2800q3.f28400o);
        f28387c = Collections.unmodifiableSet(linkedHashSet);
    }

    public AbstractC2799q2() {
        super(f28387c);
    }
}
