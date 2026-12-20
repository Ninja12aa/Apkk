package be;

/* loaded from: classes3.dex */
class n3 {

    /* renamed from: a, reason: collision with root package name */
    private m3 f5584a = new m3();

    /* renamed from: b, reason: collision with root package name */
    private m3 f5585b = new m3();

    /* renamed from: c, reason: collision with root package name */
    private m3 f5586c = new m3();

    /* renamed from: d, reason: collision with root package name */
    private ce.b f5587d;

    /* renamed from: e, reason: collision with root package name */
    private int f5588e;

    public n3(ce.b bVar) {
        this.f5587d = bVar;
    }

    private void b() {
        while (true) {
            int i10 = this.f5588e;
            m3 m3Var = this.f5584a;
            if (i10 >= m3Var.f5575c) {
                break;
            }
            char[] cArr = m3Var.f5574b;
            this.f5588e = i10 + 1;
            char c10 = cArr[i10];
            if (c10 == '}') {
                e();
                break;
            }
            this.f5585b.a(c10);
        }
        if (this.f5585b.g() > 0) {
            this.f5586c.c("${");
            this.f5586c.b(this.f5585b);
        }
    }

    private void c() {
        while (true) {
            int i10 = this.f5588e;
            m3 m3Var = this.f5584a;
            int i11 = m3Var.f5575c;
            if (i10 >= i11) {
                return;
            }
            char[] cArr = m3Var.f5574b;
            int i12 = i10 + 1;
            this.f5588e = i12;
            char c10 = cArr[i10];
            if (c10 == '$' && i12 < i11) {
                this.f5588e = i10 + 2;
                if (cArr[i12] == '{') {
                    b();
                } else {
                    this.f5588e = i10 + 1;
                }
            }
            this.f5586c.a(c10);
        }
    }

    private void e() {
        if (this.f5585b.g() > 0) {
            f(this.f5585b);
        }
        this.f5585b.e();
    }

    private void f(m3 m3Var) {
        g(m3Var.toString());
    }

    private void g(String str) {
        m3 m3Var;
        String a10 = this.f5587d.a(str);
        if (a10 == null) {
            this.f5586c.c("${");
            this.f5586c.c(str);
            m3Var = this.f5586c;
            a10 = "}";
        } else {
            m3Var = this.f5586c;
        }
        m3Var.c(a10);
    }

    public void a() {
        this.f5585b.e();
        this.f5586c.e();
        this.f5584a.e();
        this.f5588e = 0;
    }

    public String d(String str) {
        if (str.indexOf(36) < 0) {
            return str;
        }
        try {
            this.f5584a.c(str);
            c();
            return this.f5586c.toString();
        } finally {
            a();
        }
    }
}
