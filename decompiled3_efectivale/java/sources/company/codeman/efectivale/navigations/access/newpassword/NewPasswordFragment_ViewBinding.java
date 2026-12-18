package company.codeman.efectivale.navigations.access.newpassword;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class NewPasswordFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private NewPasswordFragment f11233b;

    @UiThread
    public NewPasswordFragment_ViewBinding(NewPasswordFragment newPasswordFragment, View view) {
        this.f11233b = newPasswordFragment;
        newPasswordFragment.tilNewPass = (TextInputLayout) a.c(view, R.id.til_new_pass, "field 'tilNewPass'", TextInputLayout.class);
        newPasswordFragment.etNewPass = (EfectivaleEditText) a.c(view, R.id.et_new_pass, "field 'etNewPass'", EfectivaleEditText.class);
        newPasswordFragment.llErrorNewPass = (LinearLayout) a.c(view, R.id.ll_error_new_pass, "field 'llErrorNewPass'", LinearLayout.class);
        newPasswordFragment.tilConfirmPass = (TextInputLayout) a.c(view, R.id.til_confirm_new_pass, "field 'tilConfirmPass'", TextInputLayout.class);
        newPasswordFragment.etConfirmNewPass = (EfectivaleEditText) a.c(view, R.id.et_confirm_new_pass, "field 'etConfirmNewPass'", EfectivaleEditText.class);
        newPasswordFragment.llErrorConfirmPass = (LinearLayout) a.c(view, R.id.ll_error_confirm_new_pass, "field 'llErrorConfirmPass'", LinearLayout.class);
        newPasswordFragment.tvErrorNewPass = (EfectivaleTextView) a.c(view, R.id.tv_error_new_pass, "field 'tvErrorNewPass'", EfectivaleTextView.class);
        newPasswordFragment.tvErrorConfirmNewPass = (EfectivaleTextView) a.c(view, R.id.tv_error_confirm_new_pass, "field 'tvErrorConfirmNewPass'", EfectivaleTextView.class);
        newPasswordFragment.btnNewPassContinue = (Button) a.c(view, R.id.btn_new_pass_continue, "field 'btnNewPassContinue'", Button.class);
        newPasswordFragment.rlConfirmPassword = (RelativeLayout) a.c(view, R.id.rl_confim_password, "field 'rlConfirmPassword'", RelativeLayout.class);
        newPasswordFragment.tvTitle = (EfectivaleTextView) a.c(view, R.id.tv_title_deeplink, "field 'tvTitle'", EfectivaleTextView.class);
    }
}
