package J4;

import N4.r0;
import a1.C0355g;
import com.google.crypto.tink.internal.s;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class o implements C4.j {

    /* renamed from: a, reason: collision with root package name */
    public final p2.b f3819a;

    /* renamed from: b, reason: collision with root package name */
    public final C0355g f3820b;

    /* renamed from: c, reason: collision with root package name */
    public final C0355g f3821c;

    public o(p2.b bVar) {
        this.f3819a = bVar;
        boolean isEmpty = ((L4.a) bVar.f14914d).f4330a.isEmpty();
        C0355g c0355g = s.f10782a;
        if (isEmpty) {
            this.f3820b = c0355g;
            this.f3821c = c0355g;
            return;
        }
        com.google.crypto.tink.internal.i iVar = (com.google.crypto.tink.internal.i) com.google.crypto.tink.internal.j.f10761b.f10763a.get();
        iVar = iVar == null ? com.google.crypto.tink.internal.j.f10762c : iVar;
        s.a(bVar);
        iVar.getClass();
        this.f3820b = c0355g;
        this.f3821c = c0355g;
    }

    @Override // C4.j
    public final void a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        C0355g c0355g = this.f3821c;
        if (length <= 5) {
            c0355g.getClass();
            throw new GeneralSecurityException("tag too short");
        }
        byte[] copyOf = Arrays.copyOf(bArr, 5);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        p2.b bVar = this.f3819a;
        for (C4.l lVar : bVar.s(copyOf)) {
            try {
                ((C4.j) lVar.f1102b).a(copyOfRange, lVar.f1105e.equals(r0.LEGACY) ? u2.i.n(bArr2, p.f3823b) : bArr2);
                c0355g.getClass();
                return;
            } catch (GeneralSecurityException e9) {
                p.f3822a.info("tag prefix matches a key, but cannot verify: " + e9);
            }
        }
        Iterator it = bVar.s(C4.b.f1084a).iterator();
        while (it.hasNext()) {
            try {
                ((C4.j) ((C4.l) it.next()).f1102b).a(bArr, bArr2);
                c0355g.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        c0355g.getClass();
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // C4.j
    public final byte[] b(byte[] bArr) {
        C0355g c0355g = this.f3820b;
        p2.b bVar = this.f3819a;
        if (((C4.l) bVar.f14913c).f1105e.equals(r0.LEGACY)) {
            bArr = u2.i.n(bArr, p.f3823b);
        }
        try {
            byte[] bArr2 = ((C4.l) bVar.f14913c).f1103c;
            byte[] n2 = u2.i.n(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((C4.j) ((C4.l) bVar.f14913c).f1102b).b(bArr));
            int i9 = ((C4.l) bVar.f14913c).f1106f;
            c0355g.getClass();
            return n2;
        } catch (GeneralSecurityException e9) {
            c0355g.getClass();
            throw e9;
        }
    }
}
