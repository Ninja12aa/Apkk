package ud;

import java.io.IOException;
import java.security.PublicKey;
import ld.t;
import nc.n;

/* loaded from: classes3.dex */
public class b implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private transient n f34553a;

    /* renamed from: b, reason: collision with root package name */
    private transient t f34554b;

    public b(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        t tVar = (t) kd.c.a(bVar);
        this.f34554b = tVar;
        this.f34553a = e.a(tVar.a());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f34553a.x(bVar.f34553a) && xd.a.a(this.f34554b.e(), bVar.f34554b.e());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.d.a(this.f34554b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f34553a.hashCode() + (xd.a.j(this.f34554b.e()) * 37);
    }
}
