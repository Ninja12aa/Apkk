package fc;

import hc.q;
import wb.x;

/* loaded from: classes3.dex */
public class j extends f {

    /* renamed from: y, reason: collision with root package name */
    protected wb.k f27959y;

    public j() {
        this(null, null, null);
    }

    @Override // fc.f, fc.d, hc.l
    protected void l(String str) {
        if (str.startsWith("http://apache.org/xml/features/")) {
            int length = str.length() - 31;
            if (length == 17 && str.endsWith("validation/schema")) {
                return;
            }
            if (length == 31 && str.endsWith("validation/schema-full-checking")) {
                return;
            }
            if (length == 34 && str.endsWith("validation/schema/normalized-value")) {
                return;
            }
            if (length == 33 && str.endsWith("validation/schema/element-default")) {
                return;
            }
        }
        super.l(str);
    }

    @Override // fc.f, fc.d, hc.l
    protected void m(String str) {
        if (str.startsWith("http://apache.org/xml/properties/")) {
            int length = str.length() - 33;
            if (length == 30 && str.endsWith("schema/external-schemaLocation")) {
                return;
            }
            if (length == 41 && str.endsWith("schema/external-noNamespaceSchemaLocation")) {
                return;
            }
        }
        if (str.startsWith("http://java.sun.com/xml/jaxp/properties/") && str.length() - 40 == 12 && str.endsWith("schemaSource")) {
            return;
        }
        super.m(str);
    }

    @Override // fc.f
    protected void t() {
        super.t();
        if (e("http://apache.org/xml/features/validation/schema")) {
            if (this.f27959y == null) {
                wb.k kVar = new wb.k();
                this.f27959y = kVar;
                this.f28779b.put("http://apache.org/xml/properties/internal/validator/schema", kVar);
                n(this.f27959y);
                if (this.f27938o.e("http://www.w3.org/TR/xml-schema-1") == null) {
                    this.f27938o.g("http://www.w3.org/TR/xml-schema-1", new x());
                }
            }
            wb.k kVar2 = this.f27959y;
            this.f27935l = kVar2;
            this.f27945v.i(kVar2);
            this.f27959y.i(this.f27932i);
            this.f27959y.B(this.f27945v);
        }
    }

    public j(q qVar, jc.d dVar, kc.b bVar) {
        super(qVar, dVar, bVar);
        k(new String[]{"http://apache.org/xml/features/validation/schema/normalized-value", "http://apache.org/xml/features/validation/schema/element-default", "http://apache.org/xml/features/validation/schema/augment-psvi", "http://apache.org/xml/features/generate-synthetic-annotations", "http://apache.org/xml/features/validate-annotations", "http://apache.org/xml/features/honour-all-schemaLocations", "http://apache.org/xml/features/namespace-growth", "http://apache.org/xml/features/internal/tolerate-duplicates", "http://apache.org/xml/features/validation/schema", "http://apache.org/xml/features/validation/schema-full-checking", "http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl", "http://apache.org/xml/features/validation/id-idref-checking", "http://apache.org/xml/features/validation/identity-constraint-checking", "http://apache.org/xml/features/validation/unparsed-entity-checking"});
        f("http://apache.org/xml/features/validation/schema/element-default", true);
        f("http://apache.org/xml/features/validation/schema/normalized-value", true);
        f("http://apache.org/xml/features/validation/schema/augment-psvi", true);
        f("http://apache.org/xml/features/generate-synthetic-annotations", false);
        f("http://apache.org/xml/features/validate-annotations", false);
        f("http://apache.org/xml/features/honour-all-schemaLocations", false);
        f("http://apache.org/xml/features/namespace-growth", false);
        f("http://apache.org/xml/features/internal/tolerate-duplicates", false);
        f("http://apache.org/xml/features/validation/schema/ignore-xsi-type-until-elemdecl", false);
        f("http://apache.org/xml/features/validation/id-idref-checking", true);
        f("http://apache.org/xml/features/validation/identity-constraint-checking", true);
        f("http://apache.org/xml/features/validation/unparsed-entity-checking", true);
        g(new String[]{"http://apache.org/xml/properties/schema/external-schemaLocation", "http://apache.org/xml/properties/schema/external-noNamespaceSchemaLocation", "http://apache.org/xml/properties/validation/schema/root-type-definition", "http://apache.org/xml/properties/validation/schema/root-element-declaration", "http://apache.org/xml/properties/internal/validation/schema/dv-factory"});
    }
}
