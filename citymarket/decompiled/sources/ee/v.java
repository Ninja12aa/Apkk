package ee;

/* loaded from: classes3.dex */
class v {

    /* renamed from: b, reason: collision with root package name */
    private final g f27450b;

    /* renamed from: a, reason: collision with root package name */
    private final StringBuilder f27449a = new StringBuilder();

    /* renamed from: c, reason: collision with root package name */
    private final p f27451c = new p();

    public v(g gVar) {
        this.f27450b = gVar;
    }

    private void a(m mVar) {
        f peek = this.f27450b.peek();
        if (peek.j()) {
            this.f27449a.append(peek.getValue());
        }
    }

    private String b(m mVar) {
        if (this.f27449a.length() <= 0) {
            return null;
        }
        String sb2 = this.f27449a.toString();
        this.f27449a.setLength(0);
        return sb2;
    }

    private m e(m mVar, f fVar) {
        l lVar = new l(mVar, this, fVar);
        if (this.f27449a.length() > 0) {
            this.f27449a.setLength(0);
        }
        return fVar.r0() ? (m) this.f27451c.l(lVar) : lVar;
    }

    private String f(m mVar) {
        while (true) {
            f peek = this.f27450b.peek();
            if (this.f27451c.m() != mVar || !peek.j()) {
                break;
            }
            a(mVar);
            this.f27450b.next();
        }
        return b(mVar);
    }

    public m c(m mVar) {
        if (!this.f27451c.o(mVar)) {
            return null;
        }
        while (true) {
            f next = this.f27450b.next();
            if (next == null) {
                return null;
            }
            if (next.Q0()) {
                if (this.f27451c.pop() == mVar) {
                    return null;
                }
            } else if (next.r0()) {
                return e(mVar, next);
            }
        }
    }

    public m d() {
        if (!this.f27451c.isEmpty()) {
            return null;
        }
        m c10 = c(null);
        if (c10 != null) {
            return c10;
        }
        throw new s("Document has no root element");
    }

    public String g(m mVar) {
        if (!this.f27451c.o(mVar)) {
            return null;
        }
        if (this.f27449a.length() <= 0 && this.f27450b.peek().Q0()) {
            if (this.f27451c.m() == mVar) {
                return null;
            }
            this.f27451c.pop();
            this.f27450b.next();
        }
        return f(mVar);
    }

    public void h(m mVar) {
        while (c(mVar) != null) {
        }
    }
}
