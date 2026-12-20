package qd;

import java.io.IOException;
import java.security.PublicKey;
import kd.d;

/* loaded from: classes3.dex */
public class b implements PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private transient gd.b f33161a;

    public b(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        this.f33161a = (gd.b) kd.c.a(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f33161a.b() == bVar.f33161a.b() && xd.a.a(this.f33161a.a(), bVar.f33161a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return gd.c.a(this.f33161a.b());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f33161a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return this.f33161a.b() + (xd.a.j(this.f33161a.a()) * 37);
    }
}
