package t;

import android.util.Log;
import com.linn.datcel.R;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class g implements androidx.lifecycle.C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16087b;

    public /* synthetic */ g(o oVar, int i9) {
        this.f16086a = i9;
        this.f16087b = oVar;
    }

    @Override // androidx.lifecycle.C
    public final void n(Object obj) {
        switch (this.f16086a) {
            case 0:
                r rVar = (r) obj;
                if (rVar != null) {
                    o oVar = this.f16087b;
                    oVar.h0(rVar);
                    v vVar = oVar.f16095l0;
                    if (vVar.f16113p == null) {
                        vVar.f16113p = new androidx.lifecycle.B();
                    }
                    v.h(vVar.f16113p, null);
                    break;
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    o oVar2 = this.f16087b;
                    if (oVar2.d0()) {
                        oVar2.i0(oVar2.u(R.string.fingerprint_not_recognized));
                    }
                    v vVar2 = oVar2.f16095l0;
                    if (vVar2.l) {
                        Executor executor = vVar2.f16101b;
                        if (executor == null) {
                            executor = new Q.b(4);
                        }
                        executor.execute(new f(oVar2, 0));
                    } else {
                        Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
                    }
                    v vVar3 = oVar2.f16095l0;
                    if (vVar3.f16116s == null) {
                        vVar3.f16116s = new androidx.lifecycle.B();
                    }
                    v.h(vVar3.f16116s, Boolean.FALSE);
                    break;
                }
                break;
        }
    }
}
