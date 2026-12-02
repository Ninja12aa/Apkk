package R4;

import g5.InterfaceC1022p;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements InterfaceC1022p {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3991H = 1;

    /* renamed from: L, reason: collision with root package name */
    public boolean f3992L;

    /* renamed from: M, reason: collision with root package name */
    public Object f3993M;

    public /* synthetic */ t() {
    }

    @Override // g5.InterfaceC1022p
    public final boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        A.h hVar;
        switch (this.f3991H) {
            case 0:
                io.sentry.internal.debugmeta.b bVar = (io.sentry.internal.debugmeta.b) this.f3993M;
                G5.i.f("permissions", strArr);
                G5.i.f("grantResults", iArr);
                if (this.f3992L || i6 != 1926) {
                    return false;
                }
                this.f3992L = true;
                if (iArr.length == 0 || iArr[0] != 0) {
                    bVar.M("MOBILE_SCANNER_CAMERA_PERMISSION_DENIED");
                } else {
                    bVar.M(null);
                }
                return true;
            default:
                int i7 = 0;
                if (!this.f3992L || i6 != 240 || (hVar = (A.h) this.f3993M) == null) {
                    return false;
                }
                this.f3992L = false;
                if (iArr.length > 0 && iArr[0] == 0) {
                    i7 = 1;
                }
                HashMap hashMap = (HashMap) hVar.f19L;
                b3.j jVar = (b3.j) hVar.f20M;
                hashMap.put("authorizationStatus", Integer.valueOf(i7));
                jVar.b(hashMap);
                return true;
        }
    }

    public t(io.sentry.internal.debugmeta.b bVar) {
        this.f3993M = bVar;
    }
}
