package ee;

import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes3.dex */
class b0 implements g {

    /* renamed from: a, reason: collision with root package name */
    private XmlPullParser f27409a;

    /* renamed from: b, reason: collision with root package name */
    private f f27410b;

    private static class b extends h {
        private b() {
        }

        @Override // ee.h, ee.f
        public boolean Q0() {
            return true;
        }
    }

    private static class c extends ee.d {

        /* renamed from: a, reason: collision with root package name */
        private final XmlPullParser f27411a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27412b;

        /* renamed from: c, reason: collision with root package name */
        private final String f27413c;

        /* renamed from: d, reason: collision with root package name */
        private final String f27414d;

        /* renamed from: e, reason: collision with root package name */
        private final String f27415e;

        public c(XmlPullParser xmlPullParser, int i10) {
            this.f27412b = xmlPullParser.getAttributeNamespace(i10);
            this.f27413c = xmlPullParser.getAttributePrefix(i10);
            this.f27415e = xmlPullParser.getAttributeValue(i10);
            this.f27414d = xmlPullParser.getAttributeName(i10);
            this.f27411a = xmlPullParser;
        }

        @Override // ee.a
        public Object a() {
            return this.f27411a;
        }

        @Override // ee.a
        public String b() {
            return this.f27412b;
        }

        @Override // ee.a
        public boolean c() {
            return false;
        }

        @Override // ee.a
        public String g() {
            return this.f27413c;
        }

        @Override // ee.a
        public String getName() {
            return this.f27414d;
        }

        @Override // ee.a
        public String getValue() {
            return this.f27415e;
        }
    }

    private static class d extends ee.e {

        /* renamed from: a, reason: collision with root package name */
        private final XmlPullParser f27416a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27417b;

        /* renamed from: c, reason: collision with root package name */
        private final String f27418c;

        /* renamed from: d, reason: collision with root package name */
        private final String f27419d;

        /* renamed from: e, reason: collision with root package name */
        private final int f27420e;

        public d(XmlPullParser xmlPullParser) {
            this.f27417b = xmlPullParser.getNamespace();
            this.f27420e = xmlPullParser.getLineNumber();
            this.f27418c = xmlPullParser.getPrefix();
            this.f27419d = xmlPullParser.getName();
            this.f27416a = xmlPullParser;
        }

        @Override // ee.e, ee.f
        public int X() {
            return this.f27420e;
        }

        @Override // ee.f
        public String getName() {
            return this.f27419d;
        }
    }

    private static class e extends h {

        /* renamed from: a, reason: collision with root package name */
        private final XmlPullParser f27421a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27422b;

        public e(XmlPullParser xmlPullParser) {
            this.f27422b = xmlPullParser.getText();
            this.f27421a = xmlPullParser;
        }

        @Override // ee.h, ee.f
        public String getValue() {
            return this.f27422b;
        }

        @Override // ee.h, ee.f
        public boolean j() {
            return true;
        }
    }

    public b0(XmlPullParser xmlPullParser) {
        this.f27409a = xmlPullParser;
    }

    private c a(int i10) {
        return new c(this.f27409a, i10);
    }

    private d b(d dVar) {
        int attributeCount = this.f27409a.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            c a10 = a(i10);
            if (!a10.c()) {
                dVar.add(a10);
            }
        }
        return dVar;
    }

    private b c() {
        return new b();
    }

    private f d() {
        int next = this.f27409a.next();
        if (next != 1) {
            return next == 2 ? e() : next == 4 ? f() : next == 3 ? c() : d();
        }
        return null;
    }

    private d e() {
        d dVar = new d(this.f27409a);
        return dVar.isEmpty() ? b(dVar) : dVar;
    }

    private e f() {
        return new e(this.f27409a);
    }

    @Override // ee.g
    public f next() {
        f fVar = this.f27410b;
        if (fVar == null) {
            return d();
        }
        this.f27410b = null;
        return fVar;
    }

    @Override // ee.g
    public f peek() {
        if (this.f27410b == null) {
            this.f27410b = next();
        }
        return this.f27410b;
    }
}
