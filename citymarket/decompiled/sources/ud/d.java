package ud;

import java.io.IOException;
import java.security.PublicKey;
import ld.z;
import nc.n;

/* loaded from: classes3.dex */
public class d implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private transient z f34558a;

    /* renamed from: b, reason: collision with root package name */
    private transient n f34559b;

    public d(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        z zVar = (z) kd.c.a(bVar);
        this.f34558a = zVar;
        this.f34559b = e.a(zVar.a());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            try {
                if (this.f34559b.x(dVar.f34559b)) {
                    if (xd.a.a(this.f34558a.getEncoded(), dVar.f34558a.getEncoded())) {
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.d.a(this.f34558a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        try {
            return this.f34559b.hashCode() + (xd.a.j(this.f34558a.getEncoded()) * 37);
        } catch (IOException unused) {
            return this.f34559b.hashCode();
        }
    }
}
