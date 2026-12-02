package F2;

import V2.h;
import android.os.RemoteException;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f977a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L4.a f978b;

    public /* synthetic */ e(L4.a aVar, int i6) {
        this.f977a = i6;
        this.f978b = aVar;
    }

    @Override // F2.f
    public final int a() {
        switch (this.f977a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // F2.f
    public final void b() {
        switch (this.f977a) {
            case 0:
                C1567k c1567k = (C1567k) this.f978b.f1918b;
                c1567k.getClass();
                try {
                    h hVar = (h) c1567k.f12439M;
                    hVar.r(hVar.o(), 12);
                    return;
                } catch (RemoteException e5) {
                    throw new RuntimeException(e5);
                }
            default:
                C1567k c1567k2 = (C1567k) this.f978b.f1918b;
                c1567k2.getClass();
                try {
                    h hVar2 = (h) c1567k2.f12439M;
                    hVar2.r(hVar2.o(), 3);
                    return;
                } catch (RemoteException e6) {
                    throw new RuntimeException(e6);
                }
        }
    }
}
