package nd;

import dd.g;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import nc.v;

/* loaded from: classes3.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a, reason: collision with root package name */
    private transient g f32054a;

    /* renamed from: b, reason: collision with root package name */
    private transient v f32055b;

    public a(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f32055b = bVar.u();
        this.f32054a = (g) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        try {
            return xd.a.a(this.f32054a.getEncoded(), ((a) obj).f32054a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to perform equals");
        }
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "LMS";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.b.a(this.f32054a, this.f32055b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        try {
            return xd.a.j(this.f32054a.getEncoded());
        } catch (IOException unused) {
            throw new IllegalStateException("unable to calculate hashCode");
        }
    }
}
