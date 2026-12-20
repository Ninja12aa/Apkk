package p107gc;

import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.net.URI;
import java.security.KeyStore;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public class C2764k3 extends AbstractC2722d3 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Set<C2758j3> f28313o = Collections.unmodifiableSet(new HashSet(Arrays.asList(C2758j3.f28299f, C2758j3.f28300g, C2758j3.f28301h, C2758j3.f28302i)));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2758j3 f28314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final b5 f28315m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final b5 f28316n;

    public C2764k3(C2758j3 c2758j3, b5 b5Var, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var2, b5 b5Var3, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28538e, g10, set, m10, str, uri, b5Var2, b5Var3, list, keyStore);
        if (c2758j3 == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        if (!f28313o.contains(c2758j3)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + c2758j3);
        }
        this.f28314l = c2758j3;
        if (b5Var == null) {
            throw new IllegalArgumentException("The 'x' parameter must not be null");
        }
        this.f28315m = b5Var;
        b5Var.a();
        this.f28316n = null;
    }

    public C2764k3(C2758j3 c2758j3, b5 b5Var, b5 b5Var2, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var3, b5 b5Var4, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28538e, g10, set, m10, str, uri, b5Var3, b5Var4, list, keyStore);
        if (c2758j3 == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        if (!f28313o.contains(c2758j3)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + c2758j3);
        }
        this.f28314l = c2758j3;
        if (b5Var == null) {
            throw new IllegalArgumentException("The 'x' parameter must not be null");
        }
        this.f28315m = b5Var;
        b5Var.a();
        if (b5Var2 == null) {
            throw new IllegalArgumentException("The 'd' parameter must not be null");
        }
        this.f28316n = b5Var2;
        b5Var2.a();
    }

    @Override // p107gc.AbstractC2722d3
    public final boolean d() {
        return this.f28316n != null;
    }

    @Override // p107gc.AbstractC2722d3
    public final N1 e() {
        N1 n1E = super.e();
        n1E.put("crv", this.f28314l.f28303a);
        n1E.put("x", this.f28315m.f27951a);
        b5 b5Var = this.f28316n;
        if (b5Var != null) {
            n1E.put("d", b5Var.f27951a);
        }
        return n1E;
    }
}
