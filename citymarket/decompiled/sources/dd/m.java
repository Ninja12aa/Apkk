package dd;

/* loaded from: classes3.dex */
abstract class m {
    static void a(byte[] bArr, uc.a aVar) {
        aVar.update(bArr, 0, bArr.length);
    }

    static void b(short s10, uc.a aVar) {
        aVar.b((byte) (s10 >>> 8));
        aVar.b((byte) s10);
    }

    static void c(int i10, uc.a aVar) {
        aVar.b((byte) (i10 >>> 24));
        aVar.b((byte) (i10 >>> 16));
        aVar.b((byte) (i10 >>> 8));
        aVar.b((byte) i10);
    }
}
