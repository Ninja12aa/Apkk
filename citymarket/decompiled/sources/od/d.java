package od;

import java.io.IOException;
import java.security.PublicKey;
import org.apache.commons.io.IOUtils;

/* loaded from: classes3.dex */
public class d implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private ed.g f32424a;

    public d(ed.g gVar) {
        this.f32424a = gVar;
    }

    public wd.a a() {
        return this.f32424a.a();
    }

    public int b() {
        return this.f32424a.b();
    }

    public int c() {
        return this.f32424a.c();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f32424a.b() == dVar.b() && this.f32424a.c() == dVar.c() && this.f32424a.a().equals(dVar.a());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new tc.b(new tc.a(cd.e.f5973m), new cd.d(this.f32424a.b(), this.f32424a.c(), this.f32424a.a())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return ((this.f32424a.b() + (this.f32424a.c() * 37)) * 37) + this.f32424a.a().hashCode();
    }

    public String toString() {
        return (("McEliecePublicKey:\n length of the code         : " + this.f32424a.b() + IOUtils.LINE_SEPARATOR_UNIX) + " error correction capability: " + this.f32424a.c() + IOUtils.LINE_SEPARATOR_UNIX) + " generator matrix           : " + this.f32424a.a();
    }
}
