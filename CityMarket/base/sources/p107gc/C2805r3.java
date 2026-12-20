package p107gc;

import com.usdk_nimbusds.jose.jwk.KeyOperation;
import java.net.URI;
import java.security.KeyStore;
import java.util.List;
import java.util.Set;
import net.jcip.annotations.Immutable;

/* JADX INFO: renamed from: gc.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class C2805r3 extends AbstractC2722d3 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b5 f28412l;

    public C2805r3(b5 b5Var, G4 g10, Set<KeyOperation> set, M m10, String str, URI uri, b5 b5Var2, b5 b5Var3, List<Q4> list, KeyStore keyStore) {
        super(C2848y4.f28537d, g10, set, m10, str, uri, b5Var2, b5Var3, list, keyStore);
        if (b5Var == null) {
            throw new IllegalArgumentException("The key value must not be null");
        }
        this.f28412l = b5Var;
    }

    @Override // p107gc.AbstractC2722d3
    public final boolean d() {
        return true;
    }

    @Override // p107gc.AbstractC2722d3
    public final N1 e() {
        N1 n1E = super.e();
        n1E.put("k", this.f28412l.f27951a);
        return n1E;
    }
}
