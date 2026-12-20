package sd;

import cd.e;
import cd.h;
import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import nc.n;
import nc.v;
import nc.w0;

/* loaded from: classes3.dex */
public class a implements PrivateKey, Key {

    /* renamed from: a, reason: collision with root package name */
    private transient n f34093a;

    /* renamed from: b, reason: collision with root package name */
    private transient jd.b f34094b;

    /* renamed from: c, reason: collision with root package name */
    private transient v f34095c;

    public a(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f34095c = bVar.u();
        this.f34093a = h.u(bVar.w().w()).v().u();
        this.f34094b = (jd.b) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f34093a.x(aVar.f34093a) && xd.a.a(this.f34094b.b(), aVar.f34094b.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.f34094b.a() != null ? kd.b.a(this.f34094b, this.f34095c) : new sc.b(new tc.a(e.f5978r, new h(new tc.a(this.f34093a))), new w0(this.f34094b.b()), this.f34095c)).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f34093a.hashCode() + (xd.a.j(this.f34094b.b()) * 37);
    }
}
