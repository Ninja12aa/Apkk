package pd;

import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import kd.d;

/* loaded from: classes3.dex */
public class b implements Key, PublicKey {

    /* renamed from: a, reason: collision with root package name */
    private transient fd.b f32840a;

    public b(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        this.f32840a = (fd.b) kd.c.a(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof b)) {
            return false;
        }
        return xd.a.a(this.f32840a.a(), ((b) obj).f32840a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f32840a).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return xd.a.j(this.f32840a.a());
    }
}
