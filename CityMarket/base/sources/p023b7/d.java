package p023b7;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import p055d7.A;
import p055d7.n;

/* JADX INFO: compiled from: WrappedDeterministicAead.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements V6.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f16295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A<c> f16296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n.a f16297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n.a f16298d;

    public d(c cVar, A<c> a10, n.a aVar, n.a aVar2) {
        this.f16295a = cVar;
        this.f16296b = a10;
        this.f16297c = aVar;
        this.f16298d = aVar2;
    }

    @Override // V6.d
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        n.a aVar = this.f16297c;
        c cVar = this.f16295a;
        try {
            byte[] bArrA = cVar.f16293a.a(bArr, bArr2);
            int i10 = cVar.f16294b;
            int length = bArr.length;
            aVar.getClass();
            return bArrA;
        } catch (GeneralSecurityException e10) {
            aVar.getClass();
            throw e10;
        }
    }

    @Override // V6.d
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator<c> it = this.f16296b.a(bArr).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            n.a aVar = this.f16298d;
            if (!zHasNext) {
                aVar.getClass();
                throw new GeneralSecurityException("decryption failed");
            }
            try {
                byte[] bArrB = it.next().f16293a.b(bArr, bArr2);
                aVar.getClass();
                return bArrB;
            } catch (GeneralSecurityException unused) {
            }
        }
    }
}
