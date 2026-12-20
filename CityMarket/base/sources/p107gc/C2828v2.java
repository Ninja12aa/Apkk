package p107gc;

import com.usdk_nimbusds.jose.crypto.impl.a;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import net.jcip.annotations.ThreadSafe;

/* JADX INFO: renamed from: gc.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class C2828v2 extends a implements C2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Set<C2758j3> f28438e;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(C2758j3.f28295b);
        linkedHashSet.add(C2758j3.f28297d);
        linkedHashSet.add(C2758j3.f28298e);
        f28438e = Collections.unmodifiableSet(linkedHashSet);
    }

    public C2828v2(V2 v10) throws C2827v1 {
        super(v10.f28041l);
        v10.j();
    }

    @Override // com.usdk_nimbusds.jose.crypto.impl.a
    public final Set<C2758j3> b() {
        return f28438e;
    }
}
