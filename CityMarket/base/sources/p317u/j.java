package p317u;

import android.util.Log;
import androidx.lifecycle.A;
import androidx.lifecycle.z;
import com.citymarket.nuevaapp.R;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements A<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36399a;

    public j(e eVar) {
        this.f36399a = eVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f36399a;
            if (eVar.i()) {
                eVar.n(eVar.getString(R.string.fingerprint_not_recognized));
            }
            s sVar = eVar.f36387b;
            if (sVar.f36443l) {
                Executor bVar = sVar.f36433b;
                if (bVar == null) {
                    bVar = new s.b();
                }
                bVar.execute(new f(eVar));
            } else {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            }
            s sVar2 = eVar.f36387b;
            if (sVar2.f36450s == null) {
                sVar2.f36450s = new z<>();
            }
            s.j(sVar2.f36450s, Boolean.FALSE);
        }
    }
}
