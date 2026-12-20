package p107gc;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class I2 extends AbstractC2700a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Set<C2800q3> f27747c;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2800q3.f28394i);
        linkedHashSet.add(C2800q3.f28395j);
        linkedHashSet.add(C2800q3.f28396k);
        linkedHashSet.add(C2800q3.f28397l);
        f27747c = Collections.unmodifiableSet(linkedHashSet);
    }

    public I2(C2800q3 c2800q3) throws C2827v1 {
        super(new HashSet(Collections.singletonList(c2800q3)));
        if (f27747c.contains(c2800q3)) {
            return;
        }
        throw new C2827v1("Unsupported EC DSA algorithm: " + c2800q3);
    }
}
