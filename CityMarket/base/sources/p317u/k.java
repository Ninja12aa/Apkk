package p317u;

import androidx.lifecycle.A;
import com.citymarket.nuevaapp.R;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements A<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36400a;

    public k(e eVar) {
        this.f36400a = eVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f36400a;
            if (eVar.h()) {
                eVar.j();
            } else {
                CharSequence charSequenceE = eVar.f36387b.e();
                if (charSequenceE == null) {
                    charSequenceE = eVar.getString(R.string.default_error_msg);
                }
                eVar.k(13, charSequenceE);
                eVar.e(2);
            }
            eVar.f36387b.i(false);
        }
    }
}
