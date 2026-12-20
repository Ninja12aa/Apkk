package od;

import java.io.IOException;
import java.security.PrivateKey;
import wd.h;
import wd.i;

/* loaded from: classes3.dex */
public class c implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private ed.f f32423a;

    public c(ed.f fVar) {
        this.f32423a = fVar;
    }

    public wd.b a() {
        return this.f32423a.a();
    }

    public i b() {
        return this.f32423a.b();
    }

    public int c() {
        return this.f32423a.c();
    }

    public int d() {
        return this.f32423a.d();
    }

    public h e() {
        return this.f32423a.e();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return d() == cVar.d() && c() == cVar.c() && a().equals(cVar.a()) && b().equals(cVar.b()) && g().equals(cVar.g()) && e().equals(cVar.e()) && f().equals(cVar.f());
    }

    public h f() {
        return this.f32423a.f();
    }

    public wd.a g() {
        return this.f32423a.g();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new sc.b(new tc.a(cd.e.f5973m), new cd.c(this.f32423a.d(), this.f32423a.c(), this.f32423a.a(), this.f32423a.b(), this.f32423a.e(), this.f32423a.f(), this.f32423a.g())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return (((((((((((this.f32423a.c() * 37) + this.f32423a.d()) * 37) + this.f32423a.a().hashCode()) * 37) + this.f32423a.b().hashCode()) * 37) + this.f32423a.e().hashCode()) * 37) + this.f32423a.f().hashCode()) * 37) + this.f32423a.g().hashCode();
    }
}
