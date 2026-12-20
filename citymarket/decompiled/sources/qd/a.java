package qd;

import java.io.IOException;
import java.security.PrivateKey;
import nc.v;

/* loaded from: classes3.dex */
public class a implements PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private transient gd.a f33159a;

    /* renamed from: b, reason: collision with root package name */
    private transient v f33160b;

    public a(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f33160b = bVar.u();
        this.f33159a = (gd.a) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f33159a.b() == aVar.f33159a.b() && xd.a.a(this.f33159a.a(), aVar.f33159a.a());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return gd.c.a(this.f33159a.b());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.b.a(this.f33159a, this.f33160b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return this.f33159a.b() + (xd.a.j(this.f33159a.a()) * 37);
    }
}
