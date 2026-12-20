package pd;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import nc.v;

/* loaded from: classes3.dex */
public class a implements Key, PrivateKey {

    /* renamed from: a, reason: collision with root package name */
    private transient fd.a f32838a;

    /* renamed from: b, reason: collision with root package name */
    private transient v f32839b;

    public a(sc.b bVar) {
        a(bVar);
    }

    private void a(sc.b bVar) {
        this.f32839b = bVar.u();
        this.f32838a = (fd.a) kd.a.b(bVar);
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return xd.a.c(this.f32838a.a(), ((a) obj).f32838a.a());
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "NH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return kd.b.a(this.f32838a, this.f32839b).getEncoded();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return xd.a.n(this.f32838a.a());
    }
}
