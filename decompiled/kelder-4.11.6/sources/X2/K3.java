package X2;

/* loaded from: classes.dex */
public abstract class K3 {
    public static androidx.concurrent.futures.n a(androidx.concurrent.futures.l lVar) {
        androidx.concurrent.futures.k kVar = new androidx.concurrent.futures.k();
        kVar.f5593c = new androidx.concurrent.futures.p();
        androidx.concurrent.futures.n nVar = new androidx.concurrent.futures.n(kVar);
        kVar.f5592b = nVar;
        kVar.f5591a = lVar.getClass();
        try {
            Object s6 = lVar.s(kVar);
            if (s6 != null) {
                kVar.f5591a = s6;
                return nVar;
            }
        } catch (Exception e6) {
            nVar.f5597T.setException(e6);
        }
        return nVar;
    }
}
