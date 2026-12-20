package p139ic;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import p107gc.C2757j2;
import p107gc.C2841x3;
import p107gc.H2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<C2757j2> f28878d;

    static {
        Set<C2841x3> set = H2.f27732a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2757j2.f28278c);
        linkedHashSet.add(C2757j2.f28279d);
        linkedHashSet.add(C2757j2.f28280e);
        f28878d = Collections.unmodifiableSet(linkedHashSet);
    }

    public c() {
        super(f28878d, H2.f27732a);
    }
}
