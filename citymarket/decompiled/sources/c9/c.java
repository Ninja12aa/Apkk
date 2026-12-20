package c9;

import c9.j;

/* loaded from: classes3.dex */
final class c extends j {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f5797b;

    /* renamed from: c, reason: collision with root package name */
    private final p f5798c;

    static final class b extends j.a {

        /* renamed from: a, reason: collision with root package name */
        private Boolean f5799a;

        /* renamed from: b, reason: collision with root package name */
        private p f5800b;

        b() {
        }

        @Override // c9.j.a
        public j a() {
            String str = "";
            if (this.f5799a == null) {
                str = " sampleToLocalSpanStore";
            }
            if (str.isEmpty()) {
                return new c(this.f5799a.booleanValue(), this.f5800b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c9.j.a
        public j.a b(p pVar) {
            this.f5800b = pVar;
            return this;
        }

        public j.a c(boolean z10) {
            this.f5799a = Boolean.valueOf(z10);
            return this;
        }
    }

    private c(boolean z10, p pVar) {
        this.f5797b = z10;
        this.f5798c = pVar;
    }

    @Override // c9.j
    public boolean b() {
        return this.f5797b;
    }

    @Override // c9.j
    public p c() {
        return this.f5798c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f5797b == jVar.b()) {
            p pVar = this.f5798c;
            p c10 = jVar.c();
            if (pVar == null) {
                if (c10 == null) {
                    return true;
                }
            } else if (pVar.equals(c10)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = ((this.f5797b ? 1231 : 1237) ^ 1000003) * 1000003;
        p pVar = this.f5798c;
        return i10 ^ (pVar == null ? 0 : pVar.hashCode());
    }

    public String toString() {
        return "EndSpanOptions{sampleToLocalSpanStore=" + this.f5797b + ", status=" + this.f5798c + "}";
    }
}
