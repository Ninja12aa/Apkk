package G6;

import Z6.v;

/* loaded from: classes.dex */
public final class l implements v {

    /* renamed from: a, reason: collision with root package name */
    public final Z6.h f2473a;

    public l(Z6.h hVar) {
        this.f2473a = hVar;
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.k.f(permissions, "permissions");
        kotlin.jvm.internal.k.f(grantResults, "grantResults");
        if (i9 != 200) {
            return false;
        }
        int length = grantResults.length;
        Z6.h hVar = this.f2473a;
        if (length != 0) {
            for (int i10 : grantResults) {
                if (i10 == 0) {
                }
            }
            if (hVar == null) {
                return true;
            }
            hVar.b("PERMISSION_GRANTED");
            return true;
        }
        if (hVar == null) {
            return true;
        }
        hVar.b("PERMISSION_NOT_GRANTED");
        return true;
    }
}
