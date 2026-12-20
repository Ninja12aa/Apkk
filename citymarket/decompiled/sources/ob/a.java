package ob;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String f32189a = "http://www.w3.org/2001/XMLSchema".intern();

    /* renamed from: b, reason: collision with root package name */
    public static final String f32190b = "http://www.w3.org/TR/REC-xml".intern();

    /* renamed from: c, reason: collision with root package name */
    public static final String f32191c = "http://www.w3.org/XML/XMLSchema/v1.0".intern();

    /* renamed from: d, reason: collision with root package name */
    private static final String[] f32192d = {"namespaces", "namespace-prefixes", "string-interning", "validation", "external-general-entities", "external-parameter-entities"};

    /* renamed from: e, reason: collision with root package name */
    private static final String[] f32193e = {"declaration-handler", "lexical-handler", "dom-node", "xml-string"};

    /* renamed from: f, reason: collision with root package name */
    private static final String[] f32194f = {"validation/schema", "validation/schema-full-checking", "validation/dynamic", "validation/warn-on-duplicate-attdef", "validation/warn-on-undeclared-elemdef", "allow-java-encodings", "continue-after-fatal-error", "nonvalidating/load-dtd-grammar", "nonvalidating/load-external-dtd", "dom/create-entity-ref-nodes", "dom/include-ignorable-whitespace", "validation/default-attribute-values", "validation/validate-content-models", "validation/validate-datatypes", "validation/balance-syntax-trees", "scanner/notify-char-refs", "scanner/notify-builtin-refs", "disallow-doctype-decl", "standard-uri-conformant", "generate-synthetic-annotations", "validate-annotations", "honour-all-schemaLocations", "xinclude", "xinclude/fixup-base-uris", "xinclude/fixup-language", "validation/schema/ignore-xsi-type-until-elemdecl", "validation/id-idref-checking", "validation/identity-constraint-checking", "validation/unparsed-entity-checking", "namespace-growth", "internal/tolerate-duplicates", "internal/strings-interned"};

    /* renamed from: g, reason: collision with root package name */
    private static final String[] f32195g = {"dom/current-element-node", "dom/document-class-name", "internal/symbol-table", "internal/error-handler", "internal/error-reporter", "internal/entity-manager", "internal/entity-resolver", "internal/grammar-pool", "internal/datatype-validator-factory", "internal/document-scanner", "internal/dtd-scanner", "internal/validator", "schema/external-schemaLocation", "schema/external-noNamespaceSchemaLocation", "internal/validation-manager", "input-buffer-size", "security-manager", "locale", "validation/schema/root-type-definition", "validation/schema/root-element-declaration", "internal/validation/schema/dv-factory"};

    /* renamed from: h, reason: collision with root package name */
    private static final Enumeration f32196h = new C0268a(new Object[0]);

    /* renamed from: ob.a$a, reason: collision with other inner class name */
    static class C0268a implements Enumeration {

        /* renamed from: a, reason: collision with root package name */
        private Object[] f32197a;

        /* renamed from: b, reason: collision with root package name */
        private int f32198b;

        public C0268a(Object[] objArr) {
            this.f32197a = objArr;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f32198b < this.f32197a.length;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            int i10 = this.f32198b;
            Object[] objArr = this.f32197a;
            if (i10 >= objArr.length) {
                throw new NoSuchElementException();
            }
            this.f32198b = i10 + 1;
            return objArr[i10];
        }
    }
}
