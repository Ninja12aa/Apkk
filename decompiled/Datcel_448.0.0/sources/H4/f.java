package H4;

import C4.l;
import a1.C0355g;
import com.google.crypto.tink.internal.i;
import com.google.crypto.tink.internal.j;
import com.google.crypto.tink.internal.s;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class f implements C4.c {

    /* renamed from: a, reason: collision with root package name */
    public final p2.b f2853a;

    /* renamed from: b, reason: collision with root package name */
    public final C0355g f2854b;

    /* renamed from: c, reason: collision with root package name */
    public final C0355g f2855c;

    public f(p2.b bVar) {
        this.f2853a = bVar;
        boolean isEmpty = ((L4.a) bVar.f14914d).f4330a.isEmpty();
        C0355g c0355g = s.f10782a;
        if (isEmpty) {
            this.f2854b = c0355g;
            this.f2855c = c0355g;
            return;
        }
        i iVar = (i) j.f10761b.f10763a.get();
        iVar = iVar == null ? j.f10762c : iVar;
        s.a(bVar);
        iVar.getClass();
        this.f2854b = c0355g;
        this.f2855c = c0355g;
    }

    @Override // C4.c
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        C0355g c0355g = this.f2854b;
        p2.b bVar = this.f2853a;
        try {
            byte[] bArr3 = ((l) bVar.f14913c).f1103c;
            byte[] n2 = u2.i.n(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((C4.c) ((l) bVar.f14913c).f1102b).a(bArr, bArr2));
            int i9 = ((l) bVar.f14913c).f1106f;
            c0355g.getClass();
            return n2;
        } catch (GeneralSecurityException e9) {
            c0355g.getClass();
            throw e9;
        }
    }

    @Override // C4.c
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        p2.b bVar = this.f2853a;
        C0355g c0355g = this.f2855c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = bVar.s(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] b9 = ((C4.c) ((l) it.next()).f1102b).b(copyOfRange, bArr2);
                    c0355g.getClass();
                    return b9;
                } catch (GeneralSecurityException e9) {
                    g.f2856a.info("ciphertext prefix matches a key, but cannot decrypt: " + e9);
                }
            }
        }
        Iterator it2 = bVar.s(C4.b.f1084a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] b10 = ((C4.c) ((l) it2.next()).f1102b).b(bArr, bArr2);
                c0355g.getClass();
                return b10;
            } catch (GeneralSecurityException unused) {
            }
        }
        c0355g.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
