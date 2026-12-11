package E2;

import B.C0009c0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final C0120a f1377a;

    /* renamed from: b, reason: collision with root package name */
    public final C2.d f1378b;

    public /* synthetic */ o(C0120a c0120a, C2.d dVar) {
        this.f1377a = c0120a;
        this.f1378b = dVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (F2.C.l(this.f1377a, oVar.f1377a) && F2.C.l(this.f1378b, oVar.f1378b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1377a, this.f1378b});
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(this.f1377a, Constants.KEY);
        c0009c0.l(this.f1378b, "feature");
        return c0009c0.toString();
    }
}
