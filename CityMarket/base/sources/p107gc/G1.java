package p107gc;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G1 extends J {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final URI f27719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC2722d3 f27720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final URI f27721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b5 f27722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b5 f27723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<Q4> f27724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f27725n;

    public G1(M m10, B1 b10, String str, Set<String> set, URI uri, AbstractC2722d3 abstractC2722d3, URI uri2, b5 b5Var, b5 b5Var2, List<Q4> list, String str2, Map<String, Object> map, b5 b5Var3) {
        super(m10, b10, str, set, map, b5Var3);
        this.f27719h = uri;
        this.f27720i = abstractC2722d3;
        this.f27721j = uri2;
        this.f27722k = b5Var;
        this.f27723l = b5Var2;
        this.f27724m = list != null ? Collections.unmodifiableList(new ArrayList(list)) : null;
        this.f27725n = str2;
    }

    @Override // p107gc.J
    public N1 b() {
        N1 n1B = super.b();
        URI uri = this.f27719h;
        if (uri != null) {
            n1B.put("jku", uri.toString());
        }
        AbstractC2722d3 abstractC2722d3 = this.f27720i;
        if (abstractC2722d3 != null) {
            n1B.put("jwk", abstractC2722d3.e());
        }
        URI uri2 = this.f27721j;
        if (uri2 != null) {
            n1B.put("x5u", uri2.toString());
        }
        b5 b5Var = this.f27722k;
        if (b5Var != null) {
            n1B.put("x5t", b5Var.f27951a);
        }
        b5 b5Var2 = this.f27723l;
        if (b5Var2 != null) {
            n1B.put("x5t#S256", b5Var2.f27951a);
        }
        List<Q4> list = this.f27724m;
        if (list != null && !list.isEmpty()) {
            n1B.put("x5c", list);
        }
        String str = this.f27725n;
        if (str != null) {
            n1B.put("kid", str);
        }
        return n1B;
    }
}
