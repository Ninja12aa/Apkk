package j3;

import N2.u;
import O2.AbstractC0401y7;
import e3.AbstractC0924c;
import e3.m;
import e3.p;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import l3.h;
import l3.i;
import l3.r;
import o3.C1498a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f implements e3.d {

    /* renamed from: a, reason: collision with root package name */
    public final m f11370a;

    /* renamed from: b, reason: collision with root package name */
    public final u f11371b;

    /* renamed from: c, reason: collision with root package name */
    public final u f11372c;

    public f(m mVar) {
        this.f11370a = mVar;
        boolean isEmpty = ((C1498a) mVar.f7336L).f12189a.isEmpty();
        u uVar = r.f11530a;
        if (!isEmpty) {
            h hVar = (h) i.f11509b.f11511a.get();
            hVar = hVar == null ? i.f11510c : hVar;
            r.a(mVar);
            hVar.getClass();
            this.f11371b = uVar;
            this.f11372c = uVar;
            return;
        }
        this.f11371b = uVar;
        this.f11372c = uVar;
    }

    @Override // e3.d
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] copyOf;
        u uVar = this.f11371b;
        p pVar = (p) this.f11370a.f7338Q;
        try {
            byte[] bArr3 = pVar.f7342c;
            if (bArr3 == null) {
                copyOf = null;
            } else {
                copyOf = Arrays.copyOf(bArr3, bArr3.length);
            }
            byte[] a6 = AbstractC0401y7.a(copyOf, ((e3.d) pVar.f7341b).a(bArr, bArr2));
            int i6 = pVar.f7345f;
            uVar.getClass();
            return a6;
        } catch (GeneralSecurityException e5) {
            uVar.getClass();
            throw e5;
        }
    }

    @Override // e3.d
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        m mVar = this.f11370a;
        u uVar = this.f11372c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = mVar.M(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] b6 = ((e3.d) ((p) it.next()).f7341b).b(copyOfRange, bArr2);
                    uVar.getClass();
                    return b6;
                } catch (GeneralSecurityException e5) {
                    g.f11373a.info("ciphertext prefix matches a key, but cannot decrypt: " + e5);
                }
            }
        }
        Iterator it2 = mVar.M(AbstractC0924c.f7321a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] b7 = ((e3.d) ((p) it2.next()).f7341b).b(bArr, bArr2);
                uVar.getClass();
                return b7;
            } catch (GeneralSecurityException unused) {
            }
        }
        uVar.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
