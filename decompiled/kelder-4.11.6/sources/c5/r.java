package c5;

/* loaded from: classes.dex */
public abstract class r extends I4.a implements I4.h {

    /* renamed from: T, reason: collision with root package name */
    public static final C0763q f6634T = new C0763q(I4.g.f2129S, new Z4.i(1));

    public r() {
        super(I4.g.f2129S);
    }

    @Override // I4.a, I4.k
    public final I4.i f(I4.j key) {
        I4.i iVar;
        kotlin.jvm.internal.l.f(key, "key");
        if (!(key instanceof C0763q)) {
            if (I4.g.f2129S == key) {
                return this;
            }
            return null;
        }
        C0763q c0763q = (C0763q) key;
        I4.j jVar = this.f2122S;
        if ((jVar == c0763q || c0763q.f6633T == jVar) && (iVar = (I4.i) c0763q.f6632S.invoke(this)) != null) {
            return iVar;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[RETURN] */
    @Override // I4.a, I4.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I4.k p(I4.j r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r0 = r4 instanceof c5.C0763q
            I4.l r1 = I4.l.f2130S
            if (r0 == 0) goto L22
            c5.q r4 = (c5.C0763q) r4
            I4.j r0 = r3.f2122S
            if (r0 == r4) goto L17
            I4.j r2 = r4.f6633T
            if (r2 != r0) goto L16
            goto L17
        L16:
            return r3
        L17:
            R4.l r4 = r4.f6632S
            java.lang.Object r4 = r4.invoke(r3)
            I4.i r4 = (I4.i) r4
            if (r4 == 0) goto L27
            goto L26
        L22:
            I4.g r0 = I4.g.f2129S
            if (r0 != r4) goto L27
        L26:
            return r1
        L27:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: c5.r.p(I4.j):I4.k");
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0767v.g(this);
    }

    public abstract void w(I4.k kVar, Runnable runnable);

    public boolean x(I4.k kVar) {
        return !(this instanceof m0);
    }

    public r y(int i5) {
        h5.b.a(i5);
        return new h5.h(this, i5);
    }
}
