package company.codeman.efectivale.navigations.access.register;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RegisterFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private RegisterFragment f11277b;

    @UiThread
    public RegisterFragment_ViewBinding(RegisterFragment registerFragment, View view) {
        this.f11277b = registerFragment;
        registerFragment.containerForm = (LinearLayout) n0.a.c(view, R.id.containerForm, "field 'containerForm'", LinearLayout.class);
        registerFragment.etNombre = (EditText) n0.a.c(view, R.id.etNombre, "field 'etNombre'", EditText.class);
        registerFragment.llRegNombre = (LinearLayout) n0.a.c(view, R.id.ll_reg_nombre, "field 'llRegNombre'", LinearLayout.class);
        registerFragment.etApellidos = (EditText) n0.a.c(view, R.id.etApellidos, "field 'etApellidos'", EditText.class);
        registerFragment.llRegApellido = (LinearLayout) n0.a.c(view, R.id.ll_reg_apellido, "field 'llRegApellido'", LinearLayout.class);
        registerFragment.etCodigoPostal = (EditText) n0.a.c(view, R.id.etCodigoPostal, "field 'etCodigoPostal'", EditText.class);
        registerFragment.llRegCp = (LinearLayout) n0.a.c(view, R.id.ll_reg_cp, "field 'llRegCp'", LinearLayout.class);
        registerFragment.etColonia = (EditText) n0.a.c(view, R.id.etColonia, "field 'etColonia'", EditText.class);
        registerFragment.llRegColonia = (LinearLayout) n0.a.c(view, R.id.ll_reg_colonia, "field 'llRegColonia'", LinearLayout.class);
        registerFragment.etCorreo = (EditText) n0.a.c(view, R.id.etCorreo, "field 'etCorreo'", EditText.class);
        registerFragment.llRegEmail = (LinearLayout) n0.a.c(view, R.id.ll_reg_email, "field 'llRegEmail'", LinearLayout.class);
        registerFragment.etTelefono = (EditText) n0.a.c(view, R.id.etTelefono, "field 'etTelefono'", EditText.class);
        registerFragment.llRegTelefono = (LinearLayout) n0.a.c(view, R.id.ll_reg_telefono, "field 'llRegTelefono'", LinearLayout.class);
        registerFragment.cbTerminos = (CheckBox) n0.a.c(view, R.id.cbTerminos, "field 'cbTerminos'", CheckBox.class);
        registerFragment.btnRegistrar = (Button) n0.a.c(view, R.id.btnRegistrar, "field 'btnRegistrar'", Button.class);
        registerFragment.llRegisterContinue = (LinearLayout) n0.a.c(view, R.id.ll_register_continue, "field 'llRegisterContinue'", LinearLayout.class);
        registerFragment.txtRegisterContinue = (EfectivaleTextView) n0.a.c(view, R.id.txt_register_continue, "field 'txtRegisterContinue'", EfectivaleTextView.class);
        registerFragment.txtAlertContinueRegister = (EfectivaleTextView) n0.a.c(view, R.id.txt_alert_continue_register, "field 'txtAlertContinueRegister'", EfectivaleTextView.class);
        registerFragment.layoutRegisterStepCode = n0.a.b(view, R.id.layout_register_step_code, "field 'layoutRegisterStepCode'");
        registerFragment.txtImportantMsg = (EfectivaleTextView) n0.a.c(view, R.id.txt_important_msg, "field 'txtImportantMsg'", EfectivaleTextView.class);
        registerFragment.txtInfoCode = (TextView) n0.a.c(view, R.id.txt_info_code, "field 'txtInfoCode'", TextView.class);
        registerFragment.btnRegisterPassValidateCode = (EfectivaleButton) n0.a.c(view, R.id.btn_register_pass_validate_code, "field 'btnRegisterPassValidateCode'", EfectivaleButton.class);
        registerFragment.etPassCode1 = (EditText) n0.a.c(view, R.id.et_pass_code_1, "field 'etPassCode1'", EditText.class);
        registerFragment.etPassCode2 = (EditText) n0.a.c(view, R.id.et_pass_code_2, "field 'etPassCode2'", EditText.class);
        registerFragment.etPassCode3 = (EditText) n0.a.c(view, R.id.et_pass_code_3, "field 'etPassCode3'", EditText.class);
        registerFragment.etPassCode4 = (EditText) n0.a.c(view, R.id.et_pass_code_4, "field 'etPassCode4'", EditText.class);
        registerFragment.etPassCode5 = (EditText) n0.a.c(view, R.id.et_pass_code_5, "field 'etPassCode5'", EditText.class);
        registerFragment.etPassCode6 = (EditText) n0.a.c(view, R.id.et_pass_code_6, "field 'etPassCode6'", EditText.class);
        registerFragment.layoutRegisterStepPassword = n0.a.b(view, R.id.layout_register_step_password, "field 'layoutRegisterStepPassword'");
        registerFragment.etNewPassword = (EditText) n0.a.c(view, R.id.et_reg_new_password, "field 'etNewPassword'", EditText.class);
        registerFragment.etConfirmPassword = (EditText) n0.a.c(view, R.id.et_reg_confirm_password, "field 'etConfirmPassword'", EditText.class);
        registerFragment.btnRegisterPassword = (EfectivaleButton) n0.a.c(view, R.id.btn_register_password, "field 'btnRegisterPassword'", EfectivaleButton.class);
        registerFragment.ivCheckMinChars = (ImageView) n0.a.c(view, R.id.ivCheckMinChars, "field 'ivCheckMinChars'", ImageView.class);
        registerFragment.tvMinChars = (TextView) n0.a.c(view, R.id.tvMinChars, "field 'tvMinChars'", TextView.class);
        registerFragment.ivCheckUpper = (ImageView) n0.a.c(view, R.id.ivCheckUpper, "field 'ivCheckUpper'", ImageView.class);
        registerFragment.tvUpper = (TextView) n0.a.c(view, R.id.tvUpper, "field 'tvUpper'", TextView.class);
        registerFragment.ivCheckLower = (ImageView) n0.a.c(view, R.id.ivCheckLower, "field 'ivCheckLower'", ImageView.class);
        registerFragment.tvLower = (TextView) n0.a.c(view, R.id.tvLower, "field 'tvLower'", TextView.class);
        registerFragment.ivCheckNumber = (ImageView) n0.a.c(view, R.id.ivCheckNumber, "field 'ivCheckNumber'", ImageView.class);
        registerFragment.tvNumber = (TextView) n0.a.c(view, R.id.tvNumber, "field 'tvNumber'", TextView.class);
        registerFragment.ivCheckSpecial = (ImageView) n0.a.c(view, R.id.ivCheckSpecial, "field 'ivCheckSpecial'", ImageView.class);
        registerFragment.tvSpecial = (TextView) n0.a.c(view, R.id.tvSpecial, "field 'tvSpecial'", TextView.class);
        registerFragment.ivCheckMatch = (ImageView) n0.a.c(view, R.id.ivCheckMatch, "field 'ivCheckMatch'", ImageView.class);
        registerFragment.tvMatch = (TextView) n0.a.c(view, R.id.tvMatch, "field 'tvMatch'", TextView.class);
    }
}
