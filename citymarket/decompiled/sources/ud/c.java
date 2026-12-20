package ud;

import cd.i;
import java.io.IOException;
import java.security.PrivateKey;
import ld.y;
import nc.n;
import nc.v;

/* loaded from: classes3.dex */
public class c implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private transient y f34555a;

    /* renamed from: b, reason: collision with root package name */
    private transient n f34556b;

    /* renamed from: c, reason: collision with root package name */
    private transient v f34557c;

    public c(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f34557c = bVar.u();
        this.f34556b = i.v(bVar.w().w()).w().u();
        this.f34555a = (y) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f34556b.x(cVar.f34556b) && xd.a.a(this.f34555a.c(), cVar.f34555a.c());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.b.a(this.f34555a, this.f34557c).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f34556b.hashCode() + (xd.a.j(this.f34555a.c()) * 37);
    }
}
