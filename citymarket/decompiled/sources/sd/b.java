package sd;

import cd.e;
import cd.h;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import kd.d;
import nc.n;

/* loaded from: classes3.dex */
public class b implements PublicKey, Key {

    /* renamed from: a, reason: collision with root package name */
    private transient n f34096a;

    /* renamed from: b, reason: collision with root package name */
    private transient jd.c f34097b;

    public b(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        this.f34096a = h.u(bVar.u().w()).v().u();
        this.f34097b = (jd.c) kd.c.a(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f34096a.x(bVar.f34096a) && xd.a.a(this.f34097b.b(), bVar.f34097b.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.f34097b.a() != null ? d.a(this.f34097b) : new tc.b(new tc.a(e.f5978r, new h(new tc.a(this.f34096a))), this.f34097b.b())).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f34096a.hashCode() + (xd.a.j(this.f34097b.b()) * 37);
    }
}
