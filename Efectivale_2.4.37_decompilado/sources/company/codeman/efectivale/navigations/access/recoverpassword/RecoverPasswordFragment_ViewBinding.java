package company.codeman.efectivale.navigations.access.recoverpassword;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RecoverPasswordFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private RecoverPasswordFragment f11253b;

    @UiThread
    public RecoverPasswordFragment_ViewBinding(RecoverPasswordFragment recoverPasswordFragment, View view) {
        this.f11253b = recoverPasswordFragment;
        recoverPasswordFragment.btnRecoverPass = (Button) a.c(view, R.id.btn_recover_pass, "field 'btnRecoverPass'", Button.class);
        recoverPasswordFragment.tilMail = (TextInputLayout) a.c(view, R.id.til_recover_mail, "field 'tilMail'", TextInputLayout.class);
        recoverPasswordFragment.etRecoverPassMail = (EfectivaleEditText) a.c(view, R.id.et_recover_pass_mail, "field 'etRecoverPassMail'", EfectivaleEditText.class);
        recoverPasswordFragment.llErrorRecoverPassMail = (LinearLayout) a.c(view, R.id.ll_error_recover_pass_mail, "field 'llErrorRecoverPassMail'", LinearLayout.class);
        recoverPasswordFragment.layoutStepEmail = (LinearLayout) a.c(view, R.id.layout_step_email, "field 'layoutStepEmail'", LinearLayout.class);
        recoverPasswordFragment.layoutStepCode = a.b(view, R.id.layout_step_code, "field 'layoutStepCode'");
        recoverPasswordFragment.layoutStepPass = a.b(view, R.id.layout_step_new_password, "field 'layoutStepPass'");
        recoverPasswordFragment.tvTitle = (EfectivaleTextView) a.c(view, R.id.tv_title_password_recovery, "field 'tvTitle'", EfectivaleTextView.class);
        recoverPasswordFragment.etPassCode1 = (EditText) a.c(view, R.id.et_pass_code_1, "field 'etPassCode1'", EditText.class);
        recoverPasswordFragment.etPassCode2 = (EditText) a.c(view, R.id.et_pass_code_2, "field 'etPassCode2'", EditText.class);
        recoverPasswordFragment.etPassCode3 = (EditText) a.c(view, R.id.et_pass_code_3, "field 'etPassCode3'", EditText.class);
        recoverPasswordFragment.etPassCode4 = (EditText) a.c(view, R.id.et_pass_code_4, "field 'etPassCode4'", EditText.class);
        recoverPasswordFragment.etPassCode5 = (EditText) a.c(view, R.id.et_pass_code_5, "field 'etPassCode5'", EditText.class);
        recoverPasswordFragment.etPassCode6 = (EditText) a.c(view, R.id.et_pass_code_6, "field 'etPassCode6'", EditText.class);
        recoverPasswordFragment.txtInfoCode = (TextView) a.c(view, R.id.txt_info_code, "field 'txtInfoCode'", TextView.class);
        recoverPasswordFragment.btnPassValidateCode = (EfectivaleButton) a.c(view, R.id.btn_pass_validate_code, "field 'btnPassValidateCode'", EfectivaleButton.class);
        recoverPasswordFragment.etNewPassword = (EditText) a.c(view, R.id.et_new_password, "field 'etNewPassword'", EditText.class);
        recoverPasswordFragment.etConfirmPassword = (EditText) a.c(view, R.id.et_confirm_password, "field 'etConfirmPassword'", EditText.class);
        recoverPasswordFragment.btnResetPassword = (EfectivaleButton) a.c(view, R.id.btn_reset_password, "field 'btnResetPassword'", EfectivaleButton.class);
        recoverPasswordFragment.ivCheckMinChars = (ImageView) a.c(view, R.id.ivCheckMinChars, "field 'ivCheckMinChars'", ImageView.class);
        recoverPasswordFragment.tvMinChars = (TextView) a.c(view, R.id.tvMinChars, "field 'tvMinChars'", TextView.class);
        recoverPasswordFragment.ivCheckUpper = (ImageView) a.c(view, R.id.ivCheckUpper, "field 'ivCheckUpper'", ImageView.class);
        recoverPasswordFragment.tvUpper = (TextView) a.c(view, R.id.tvUpper, "field 'tvUpper'", TextView.class);
        recoverPasswordFragment.ivCheckLower = (ImageView) a.c(view, R.id.ivCheckLower, "field 'ivCheckLower'", ImageView.class);
        recoverPasswordFragment.tvLower = (TextView) a.c(view, R.id.tvLower, "field 'tvLower'", TextView.class);
        recoverPasswordFragment.ivCheckNumber = (ImageView) a.c(view, R.id.ivCheckNumber, "field 'ivCheckNumber'", ImageView.class);
        recoverPasswordFragment.tvNumber = (TextView) a.c(view, R.id.tvNumber, "field 'tvNumber'", TextView.class);
        recoverPasswordFragment.ivCheckSpecial = (ImageView) a.c(view, R.id.ivCheckSpecial, "field 'ivCheckSpecial'", ImageView.class);
        recoverPasswordFragment.tvSpecial = (TextView) a.c(view, R.id.tvSpecial, "field 'tvSpecial'", TextView.class);
        recoverPasswordFragment.ivCheckMatch = (ImageView) a.c(view, R.id.ivCheckMatch, "field 'ivCheckMatch'", ImageView.class);
        recoverPasswordFragment.tvMatch = (TextView) a.c(view, R.id.tvMatch, "field 'tvMatch'", TextView.class);
    }
}
