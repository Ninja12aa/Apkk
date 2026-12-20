package od;

import java.io.IOException;
import java.security.PublicKey;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class b implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private ed.c f32422a;

    public b(ed.c cVar) {
        this.f32422a = cVar;
    }

    public wd.a a() {
        return this.f32422a.b();
    }

    public int b() {
        return this.f32422a.c();
    }

    public int c() {
        return this.f32422a.d();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f32422a.c() == bVar.b() && this.f32422a.d() == bVar.c() && this.f32422a.b().equals(bVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece-CCA2";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new tc.b(new tc.a(cd.e.f5974n), new cd.b(this.f32422a.c(), this.f32422a.d(), this.f32422a.b(), g.a(this.f32422a.a()))).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f32422a.c() + (this.f32422a.d() * 37)) * 37) + this.f32422a.b().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f32422a.c() + IOUtils.LINE_SEPARATOR_UNIX) + " error correction capability: " + this.f32422a.d() + IOUtils.LINE_SEPARATOR_UNIX) + " generator matrix           : " + this.f32422a.b().toString();
    }
}
