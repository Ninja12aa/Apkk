package nd;

import dd.g;
import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import kd.d;

/* loaded from: classes3.dex */
public class b implements PublicKey, Key {

    /* renamed from: a, reason: collision with root package name */
    private transient g f32056a;

    public b(tc.b bVar) {
        a(bVar);
    }

    private void a(tc.b bVar) {
        this.f32056a = (g) kd.c.a(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            try {
                return xd.a.a(this.f32056a.getEncoded(), ((b) obj).f32056a.getEncoded());
            } catch (IOException unused) {
            }
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.f32056a).getEncoded();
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
            return xd.a.j(this.f32056a.getEncoded());
        } catch (IOException unused) {
            return -1;
        }
    }
}
