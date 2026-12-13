package R2;

import android.app.Dialog;
import com.linn.datcel.R;
import l0.AbstractActivityC0918A;

/* loaded from: classes.dex */
public final class h extends Dialog {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f5751a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, AbstractActivityC0918A abstractActivityC0918A) {
        super(abstractActivityC0918A, R.style.com_facebook_auth_dialog);
        this.f5751a = iVar;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f5751a.getClass();
        super.onBackPressed();
    }
}
