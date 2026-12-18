package company.codeman.efectivale.utils.CustomDialogs;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class RecoverNipDialogFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private RecoverNipDialogFragment f11372b;

    @UiThread
    public RecoverNipDialogFragment_ViewBinding(RecoverNipDialogFragment recoverNipDialogFragment, View view) {
        this.f11372b = recoverNipDialogFragment;
        recoverNipDialogFragment.tvTitle = (EfectivaleTextView) a.c(view, R.id.tv_title_recover_nip, "field 'tvTitle'", EfectivaleTextView.class);
        recoverNipDialogFragment.tvText = (EfectivaleTextView) a.c(view, R.id.tv_text_recover_nip, "field 'tvText'", EfectivaleTextView.class);
        recoverNipDialogFragment.rlPassword = (RelativeLayout) a.c(view, R.id.rl_password, "field 'rlPassword'", RelativeLayout.class);
        recoverNipDialogFragment.tilPassword = (TextInputLayout) a.c(view, R.id.til_password, "field 'tilPassword'", TextInputLayout.class);
        recoverNipDialogFragment.etPassword = (EfectivaleEditText) a.c(view, R.id.et_password, "field 'etPassword'", EfectivaleEditText.class);
        recoverNipDialogFragment.tvErrorPassword = (EfectivaleTextView) a.c(view, R.id.tv_error_password, "field 'tvErrorPassword'", EfectivaleTextView.class);
        recoverNipDialogFragment.btnAccept = (EfectivaleButton) a.c(view, R.id.btn_accept, "field 'btnAccept'", EfectivaleButton.class);
        recoverNipDialogFragment.btnCancel = (EfectivaleButton) a.c(view, R.id.btn_cancel, "field 'btnCancel'", EfectivaleButton.class);
        recoverNipDialogFragment.llErrorPassword = (LinearLayout) a.c(view, R.id.ll_error_password, "field 'llErrorPassword'", LinearLayout.class);
    }
}
