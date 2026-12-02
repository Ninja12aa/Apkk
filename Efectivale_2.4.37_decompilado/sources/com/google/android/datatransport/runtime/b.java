package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.runtime.j;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends j {

    /* renamed from: a, reason: collision with root package name */
    private final k f6753a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6754b;

    /* renamed from: c, reason: collision with root package name */
    private final c1.c f6755c;

    /* renamed from: d, reason: collision with root package name */
    private final Transformer f6756d;

    /* renamed from: e, reason: collision with root package name */
    private final c1.b f6757e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.google.android.datatransport.runtime.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0088b extends j.a {

        /* renamed from: a, reason: collision with root package name */
        private k f6758a;

        /* renamed from: b, reason: collision with root package name */
        private String f6759b;

        /* renamed from: c, reason: collision with root package name */
        private c1.c f6760c;

        /* renamed from: d, reason: collision with root package name */
        private Transformer f6761d;

        /* renamed from: e, reason: collision with root package name */
        private c1.b f6762e;

        @Override // com.google.android.datatransport.runtime.j.a
        public j a() {
            String str = "";
            if (this.f6758a == null) {
                str = " transportContext";
            }
            if (this.f6759b == null) {
                str = str + " transportName";
            }
            if (this.f6760c == null) {
                str = str + " event";
            }
            if (this.f6761d == null) {
                str = str + " transformer";
            }
            if (this.f6762e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new b(this.f6758a, this.f6759b, this.f6760c, this.f6761d, this.f6762e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.j.a
        j.a b(c1.b bVar) {
            if (bVar != null) {
                this.f6762e = bVar;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        @Override // com.google.android.datatransport.runtime.j.a
        j.a c(c1.c cVar) {
            if (cVar != null) {
                this.f6760c = cVar;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        @Override // com.google.android.datatransport.runtime.j.a
        j.a d(Transformer transformer) {
            if (transformer != null) {
                this.f6761d = transformer;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a e(k kVar) {
            if (kVar != null) {
                this.f6758a = kVar;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        @Override // com.google.android.datatransport.runtime.j.a
        public j.a f(String str) {
            if (str != null) {
                this.f6759b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    @Override // com.google.android.datatransport.runtime.j
    public c1.b b() {
        return this.f6757e;
    }

    @Override // com.google.android.datatransport.runtime.j
    c1.c c() {
        return this.f6755c;
    }

    @Override // com.google.android.datatransport.runtime.j
    Transformer e() {
        return this.f6756d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f6753a.equals(jVar.f()) && this.f6754b.equals(jVar.g()) && this.f6755c.equals(jVar.c()) && this.f6756d.equals(jVar.e()) && this.f6757e.equals(jVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.j
    public k f() {
        return this.f6753a;
    }

    @Override // com.google.android.datatransport.runtime.j
    public String g() {
        return this.f6754b;
    }

    public int hashCode() {
        return ((((((((this.f6753a.hashCode() ^ 1000003) * 1000003) ^ this.f6754b.hashCode()) * 1000003) ^ this.f6755c.hashCode()) * 1000003) ^ this.f6756d.hashCode()) * 1000003) ^ this.f6757e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f6753a + ", transportName=" + this.f6754b + ", event=" + this.f6755c + ", transformer=" + this.f6756d + ", encoding=" + this.f6757e + "}";
    }

    private b(k kVar, String str, c1.c cVar, Transformer transformer, c1.b bVar) {
        this.f6753a = kVar;
        this.f6754b = str;
        this.f6755c = cVar;
        this.f6756d = transformer;
        this.f6757e = bVar;
    }
}
