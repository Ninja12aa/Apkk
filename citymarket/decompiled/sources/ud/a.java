package ud;

import cd.j;
import java.io.IOException;
import java.security.PrivateKey;
import ld.s;
import nc.n;
import nc.v;

/* loaded from: classes3.dex */
public class a implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private transient n f34550a;

    /* renamed from: b, reason: collision with root package name */
    private transient s f34551b;

    /* renamed from: c, reason: collision with root package name */
    private transient v f34552c;

    public a(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f34552c = bVar.u();
        this.f34550a = j.v(bVar.w().w()).x().u();
        this.f34551b = (s) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f34550a.x(aVar.f34550a) && xd.a.a(this.f34551b.c(), aVar.f34551b.c());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.b.a(this.f34551b, this.f34552c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f34550a.hashCode() + (xd.a.j(this.f34551b.c()) * 37);
    }
}
