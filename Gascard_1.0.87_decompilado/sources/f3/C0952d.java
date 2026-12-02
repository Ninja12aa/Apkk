package f3;

import O2.AbstractC0401y7;
import e3.AbstractC0924c;
import e3.InterfaceC0922a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import o3.C1498a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0952d implements InterfaceC0922a {

    /* renamed from: a, reason: collision with root package name */
    public final e3.m f7420a;

    /* renamed from: b, reason: collision with root package name */
    public final N2.u f7421b;

    /* renamed from: c, reason: collision with root package name */
    public final N2.u f7422c;

    public C0952d(e3.m mVar) {
        this.f7420a = mVar;
        boolean isEmpty = ((C1498a) mVar.f7336L).f12189a.isEmpty();
        N2.u uVar = l3.r.f11530a;
        if (!isEmpty) {
            l3.h hVar = (l3.h) l3.i.f11509b.f11511a.get();
            hVar = hVar == null ? l3.i.f11510c : hVar;
            l3.r.a(mVar);
            hVar.getClass();
            this.f7421b = uVar;
            this.f7422c = uVar;
            return;
        }
        this.f7421b = uVar;
        this.f7422c = uVar;
    }

    @Override // e3.InterfaceC0922a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] copyOf;
        N2.u uVar = this.f7421b;
        e3.p pVar = (e3.p) this.f7420a.f7338Q;
        try {
            byte[] bArr3 = pVar.f7342c;
            if (bArr3 == null) {
                copyOf = null;
            } else {
                copyOf = Arrays.copyOf(bArr3, bArr3.length);
            }
            byte[] a6 = AbstractC0401y7.a(copyOf, ((InterfaceC0922a) pVar.f7341b).a(bArr, bArr2));
            int i6 = pVar.f7345f;
            int length = bArr.length;
            uVar.getClass();
            return a6;
        } catch (GeneralSecurityException e5) {
            uVar.getClass();
            throw e5;
        }
    }

    @Override // e3.InterfaceC0922a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        e3.m mVar = this.f7420a;
        N2.u uVar = this.f7422c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = mVar.M(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] b6 = ((InterfaceC0922a) ((e3.p) it.next()).f7341b).b(copyOfRange, bArr2);
                    uVar.getClass();
                    return b6;
                } catch (GeneralSecurityException e5) {
                    C0953e.f7423a.info("ciphertext prefix matches a key, but cannot decrypt: " + e5);
                }
            }
        }
        Iterator it2 = mVar.M(AbstractC0924c.f7321a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] b7 = ((InterfaceC0922a) ((e3.p) it2.next()).f7341b).b(bArr, bArr2);
                uVar.getClass();
                return b7;
            } catch (GeneralSecurityException unused) {
            }
        }
        uVar.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}
