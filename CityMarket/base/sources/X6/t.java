package X6;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import p055d7.A;

/* JADX INFO: compiled from: WrappedAead.java */
/* JADX INFO: loaded from: classes.dex */
public class t implements V6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f9580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A<s> f9581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d7.n.a f9582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d7.n.a f9583d;

    private t(s sVar, A<s> a10, d7.n.a aVar, d7.n.a aVar2) {
        this.f9580a = sVar;
        this.f9581b = a10;
        this.f9582c = aVar;
        this.f9583d = aVar2;
    }

    public /* synthetic */ t(s sVar, A a10, d7.n.a aVar, d7.n.a aVar2, int i10) {
        this(sVar, a10, aVar, aVar2);
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        d7.n.a aVar = this.f9582c;
        try {
            byte[] bArrA = this.f9580a.f9579a.a(bArr, bArr2);
            int length = bArr.length;
            aVar.getClass();
            return bArrA;
        } catch (GeneralSecurityException e10) {
            aVar.getClass();
            throw e10;
        }
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator<s> it = this.f9581b.a(bArr).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            d7.n.a aVar = this.f9583d;
            if (!zHasNext) {
                aVar.getClass();
                throw new GeneralSecurityException("decryption failed");
            }
            try {
                byte[] bArrB = it.next().f9579a.b(bArr, bArr2);
                aVar.getClass();
                return bArrB;
            } catch (GeneralSecurityException unused) {
            }
        }
    }
}
