package p150j7;

import V6.p;
import java.security.GeneralSecurityException;
import p102g7.c;
import p118h7.b;

/* JADX INFO: compiled from: PrfAesCmac.java */
/* JADX INFO: loaded from: classes.dex */
public final class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30624a;

    /* JADX INFO: compiled from: PrfAesCmac.java */
    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f30625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f30626b;

        private a(c cVar, c cVar2) {
            this.f30625a = cVar;
            this.f30626b = cVar2;
        }

        public /* synthetic */ a(p118h7.a aVar, b bVar) {
            this((c) aVar, (c) bVar);
        }

        @Override // p102g7.c
        public final byte[] a(int i10, byte[] bArr) {
            return bArr.length <= 64 ? this.f30625a.a(i10, bArr) : this.f30626b.a(i10, bArr);
        }
    }

    private m(p102g7.a aVar) {
        this.f30624a = b(aVar);
    }

    public m(byte[] bArr) {
        this(p102g7.a.d(p102g7.b.b(bArr.length), p166k7.b.a(bArr, p.f8546a)));
    }

    public static c b(p102g7.a aVar) {
        p118h7.a aVarB = p118h7.a.b(aVar);
        try {
            return new a(aVarB, b.b(aVar));
        } catch (GeneralSecurityException unused) {
            return aVarB;
        }
    }

    @Override // p102g7.c
    public final byte[] a(int i10, byte[] bArr) {
        return this.f30624a.a(i10, bArr);
    }
}
