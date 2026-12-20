package p087f7;

import V6.l;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import p055d7.A;
import p055d7.n;

/* JADX INFO: compiled from: WrappedMac.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f27297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A<i> f27298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n.a f27299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n.a f27300d;

    private j(i iVar, A<i> a10, n.a aVar, n.a aVar2) {
        this.f27297a = iVar;
        this.f27298b = a10;
        this.f27299c = aVar;
        this.f27300d = aVar2;
    }

    public /* synthetic */ j(i iVar, A a10, n.a aVar, n.a aVar2, int i10) {
        this(iVar, a10, aVar, aVar2);
    }

    @Override // V6.l
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Iterator<i> it = this.f27298b.a(bArr).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            n.a aVar = this.f27300d;
            if (!zHasNext) {
                aVar.getClass();
                throw new GeneralSecurityException("invalid MAC");
            }
            try {
                it.next().f27295a.a(bArr, bArr2);
                int length = bArr2.length;
                aVar.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
    }

    @Override // V6.l
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        n.a aVar = this.f27299c;
        i iVar = this.f27297a;
        try {
            byte[] bArrB = iVar.f27295a.b(bArr);
            int i10 = iVar.f27296b;
            int length = bArr.length;
            aVar.getClass();
            return bArrB;
        } catch (GeneralSecurityException e10) {
            aVar.getClass();
            throw e10;
        }
    }
}
