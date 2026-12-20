package od;

import java.io.IOException;
import java.security.PrivateKey;
import wd.h;
import wd.i;

/* loaded from: classes3.dex */
public class a implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private ed.b f32421a;

    public a(ed.b bVar) {
        this.f32421a = bVar;
    }

    public wd.b a() {
        return this.f32421a.b();
    }

    public i b() {
        return this.f32421a.c();
    }

    public wd.a c() {
        return this.f32421a.d();
    }

    public int d() {
        return this.f32421a.e();
    }

    public int e() {
        return this.f32421a.f();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return e() == aVar.e() && d() == aVar.d() && a().equals(aVar.a()) && b().equals(aVar.b()) && f().equals(aVar.f()) && c().equals(aVar.c());
    }

    public h f() {
        return this.f32421a.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new sc.b(new tc.a(cd.e.f5974n), new cd.a(e(), d(), a(), b(), f(), g.a(this.f32421a.a()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((this.f32421a.e() * 37) + this.f32421a.f()) * 37) + this.f32421a.b().hashCode()) * 37) + this.f32421a.c().hashCode()) * 37) + this.f32421a.g().hashCode()) * 37) + this.f32421a.d().hashCode();
    }
}
