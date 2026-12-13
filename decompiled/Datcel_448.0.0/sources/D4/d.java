package D4;

import a1.C0355g;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d implements C4.a {

    /* renamed from: a, reason: collision with root package name */
    public final p2.b f1440a;

    /* renamed from: b, reason: collision with root package name */
    public final C0355g f1441b;

    /* renamed from: c, reason: collision with root package name */
    public final C0355g f1442c;

    public d(p2.b bVar) {
        this.f1440a = bVar;
        boolean isEmpty = ((L4.a) bVar.f14914d).f4330a.isEmpty();
        C0355g c0355g = com.google.crypto.tink.internal.s.f10782a;
        if (isEmpty) {
            this.f1441b = c0355g;
            this.f1442c = c0355g;
            return;
        }
        com.google.crypto.tink.internal.i iVar = (com.google.crypto.tink.internal.i) com.google.crypto.tink.internal.j.f10761b.f10763a.get();
        iVar = iVar == null ? com.google.crypto.tink.internal.j.f10762c : iVar;
        com.google.crypto.tink.internal.s.a(bVar);
        iVar.getClass();
        this.f1441b = c0355g;
        this.f1442c = c0355g;
    }

    @Override // C4.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        C0355g c0355g = this.f1441b;
        p2.b bVar = this.f1440a;
        try {
            byte[] bArr3 = ((C4.l) bVar.f14913c).f1103c;
            byte[] n2 = u2.i.n(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((C4.a) ((C4.l) bVar.f14913c).f1102b).a(bArr, bArr2));
            int i9 = ((C4.l) bVar.f14913c).f1106f;
            int length = bArr.length;
            c0355g.getClass();
            return n2;
        } catch (GeneralSecurityException e9) {
            c0355g.getClass();
            throw e9;
        }
    }

    @Override // C4.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        p2.b bVar = this.f1440a;
        C0355g c0355g = this.f1442c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = bVar.s(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] b9 = ((C4.a) ((C4.l) it.next()).f1102b).b(copyOfRange, bArr2);
                    c0355g.getClass();
                    return b9;
                } catch (GeneralSecurityException e9) {
                    e.f1443a.info("ciphertext prefix matches a key, but cannot decrypt: " + e9);
                }
            }
        }
        Iterator it2 = bVar.s(C4.b.f1084a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] b10 = ((C4.a) ((C4.l) it2.next()).f1102b).b(bArr, bArr2);
                c0355g.getClass();
                return b10;
            } catch (GeneralSecurityException unused) {
            }
        }
        c0355g.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
