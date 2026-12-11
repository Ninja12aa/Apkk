package V1;

import android.app.Dialog;
import androidx.fragment.app.M;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class g extends Dialog {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ h f3438S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, M m6) {
        super(m6, R.style.com_facebook_auth_dialog);
        this.f3438S = hVar;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f3438S.getClass();
        super.onBackPressed();
    }
}
