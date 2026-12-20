package fc;

import hc.q;

/* loaded from: classes3.dex */
public class h extends b {
    private static final String[] B = {"http://apache.org/xml/features/scanner/notify-builtin-refs"};
    private static final String[] C = {"http://apache.org/xml/properties/internal/symbol-table", "http://apache.org/xml/properties/internal/grammar-pool"};

    public h() {
        this(null, null);
    }

    public h(q qVar, jc.d dVar) {
        super((kc.m) g.a("org.apache.xerces.xni.parser.XMLParserConfiguration", "org.apache.xerces.parsers.XIncludeAwareParserConfiguration"));
        this.f27982a.k(B);
        this.f27982a.f("http://apache.org/xml/features/scanner/notify-builtin-refs", true);
        this.f27982a.g(C);
        if (qVar != null) {
            this.f27982a.b("http://apache.org/xml/properties/internal/symbol-table", qVar);
        }
        if (dVar != null) {
            this.f27982a.b("http://apache.org/xml/properties/internal/grammar-pool", dVar);
        }
    }
}
