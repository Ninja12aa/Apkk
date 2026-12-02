package m3;

import N2.u;
import O2.AbstractC0401y7;
import e3.AbstractC0924c;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import o3.C1498a;
import q3.X0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q implements e3.o {

    /* renamed from: a, reason: collision with root package name */
    public final e3.m f11749a;

    /* renamed from: b, reason: collision with root package name */
    public final u f11750b;

    /* renamed from: c, reason: collision with root package name */
    public final u f11751c;

    public q(e3.m mVar) {
        this.f11749a = mVar;
        boolean isEmpty = ((C1498a) mVar.f7336L).f12189a.isEmpty();
        u uVar = l3.r.f11530a;
        if (!isEmpty) {
            l3.h hVar = (l3.h) l3.i.f11509b.f11511a.get();
            hVar = hVar == null ? l3.i.f11510c : hVar;
            l3.r.a(mVar);
            hVar.getClass();
            this.f11750b = uVar;
            this.f11751c = uVar;
            return;
        }
        this.f11750b = uVar;
        this.f11751c = uVar;
    }

    @Override // e3.o
    public final void a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int length = bArr.length;
        u uVar = this.f11751c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            e3.m mVar = this.f11749a;
            for (e3.p pVar : mVar.M(copyOf)) {
                if (pVar.f7344e.equals(X0.LEGACY)) {
                    bArr3 = AbstractC0401y7.a(bArr2, r.f11753b);
                } else {
                    bArr3 = bArr2;
                }
                try {
                    ((e3.o) pVar.f7341b).a(copyOfRange, bArr3);
                    uVar.getClass();
                    return;
                } catch (GeneralSecurityException e5) {
                    r.f11752a.info("tag prefix matches a key, but cannot verify: " + e5);
                }
            }
            Iterator it = mVar.M(AbstractC0924c.f7321a).iterator();
            while (it.hasNext()) {
                try {
                    ((e3.o) ((e3.p) it.next()).f7341b).a(bArr, bArr2);
                    uVar.getClass();
                    return;
                } catch (GeneralSecurityException unused) {
                }
            }
            uVar.getClass();
            throw new GeneralSecurityException("invalid MAC");
        }
        uVar.getClass();
        throw new GeneralSecurityException("tag too short");
    }

    @Override // e3.o
    public final byte[] b(byte[] bArr) {
        byte[] copyOf;
        u uVar = this.f11750b;
        e3.p pVar = (e3.p) this.f11749a.f7338Q;
        if (pVar.f7344e.equals(X0.LEGACY)) {
            bArr = AbstractC0401y7.a(bArr, r.f11753b);
        }
        try {
            byte[] bArr2 = pVar.f7342c;
            if (bArr2 == null) {
                copyOf = null;
            } else {
                copyOf = Arrays.copyOf(bArr2, bArr2.length);
            }
            byte[] a6 = AbstractC0401y7.a(copyOf, ((e3.o) pVar.f7341b).b(bArr));
            int i6 = pVar.f7345f;
            uVar.getClass();
            return a6;
        } catch (GeneralSecurityException e5) {
            uVar.getClass();
            throw e5;
        }
    }
}
