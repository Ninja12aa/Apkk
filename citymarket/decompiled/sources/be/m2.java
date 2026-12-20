package be;

import java.io.InputStream;

/* loaded from: classes3.dex */
public class m2 implements ae.o {

    /* renamed from: a, reason: collision with root package name */
    private final c3 f5569a;

    /* renamed from: b, reason: collision with root package name */
    private final de.d f5570b;

    /* renamed from: c, reason: collision with root package name */
    private final l3 f5571c;

    /* renamed from: d, reason: collision with root package name */
    private final ee.i f5572d;

    public m2(de.d dVar, ce.b bVar, fe.z zVar) {
        this(dVar, bVar, zVar, new ee.i());
    }

    private Object b(Class cls, ee.m mVar, w wVar) {
        return new u3(wVar).d(mVar, cls);
    }

    private Object c(Class cls, ee.m mVar, b3 b3Var) {
        return b(cls, mVar, new i3(this.f5570b, this.f5571c, b3Var));
    }

    @Override // ae.o
    public Object a(Class cls, InputStream inputStream, boolean z10) {
        return d(cls, ee.r.b(inputStream), z10);
    }

    public Object d(Class cls, ee.m mVar, boolean z10) {
        try {
            return c(cls, mVar, this.f5569a.c(z10));
        } finally {
            this.f5569a.a();
        }
    }

    public m2(de.d dVar, ce.b bVar, fe.z zVar, ee.i iVar) {
        this.f5571c = new l3(bVar, zVar, iVar);
        this.f5569a = new c3();
        this.f5570b = dVar;
        this.f5572d = iVar;
    }

    public m2(de.d dVar, fe.z zVar) {
        this(dVar, new ce.d(), zVar);
    }

    public m2(fe.z zVar) {
        this(new de.e(), zVar);
    }
}
