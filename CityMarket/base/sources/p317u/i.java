package p317u;

import androidx.lifecycle.A;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements A<CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36398a;

    public i(e eVar) {
        this.f36398a = eVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(CharSequence charSequence) {
        CharSequence charSequence2 = charSequence;
        if (charSequence2 != null) {
            e eVar = this.f36398a;
            if (eVar.i()) {
                eVar.n(charSequence2);
            }
            eVar.f36387b.f(null);
        }
    }
}
