package company.codeman.efectivale.navigations.access.login;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.CustomWebView;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LoginFragment_ViewBinding implements Unbinder {

    /* renamed from: b, reason: collision with root package name */
    private LoginFragment f11214b;

    @UiThread
    public LoginFragment_ViewBinding(LoginFragment loginFragment, View view) {
        this.f11214b = loginFragment;
        loginFragment.btn_bio = (Switch) n0.a.c(view, R.id.btn_bio, "field 'btn_bio'", Switch.class);
        loginFragment.btn_huella = (Button) n0.a.c(view, R.id.btn_huella, "field 'btn_huella'", Button.class);
        loginFragment.btn_huella_ = (Button) n0.a.c(view, R.id.btn_huella_, "field 'btn_huella_'", Button.class);
        loginFragment.ll_login_data = (RelativeLayout) n0.a.c(view, R.id.ll_login_data, "field 'll_login_data'", RelativeLayout.class);
        loginFragment.quick_options_huella = (LinearLayout) n0.a.c(view, R.id.quick_options_huella, "field 'quick_options_huella'", LinearLayout.class);
        loginFragment.tv_login = (TextView) n0.a.c(view, R.id.tv_login, "field 'tv_login'", TextView.class);
        loginFragment.dividing_line = n0.a.b(view, R.id.dividing_line, "field 'dividing_line'");
        loginFragment.btnRegister = (Button) n0.a.c(view, R.id.btn_register, "field 'btnRegister'", Button.class);
        loginFragment.btnLogin = (Button) n0.a.c(view, R.id.btn_login, "field 'btnLogin'", Button.class);
        loginFragment.btnForget = (TextView) n0.a.c(view, R.id.btn_forget, "field 'btnForget'", TextView.class);
        loginFragment.tilEmail = (TextInputLayout) n0.a.c(view, R.id.til_email_login, "field 'tilEmail'", TextInputLayout.class);
        loginFragment.etEnterMail = (EfectivaleEditText) n0.a.c(view, R.id.et_enter_email_login, "field 'etEnterMail'", EfectivaleEditText.class);
        loginFragment.llErrorEmail = (LinearLayout) n0.a.c(view, R.id.ll_error_email_login, "field 'llErrorEmail'", LinearLayout.class);
        loginFragment.tilPassword = (TextInputLayout) n0.a.c(view, R.id.til_password_login, "field 'tilPassword'", TextInputLayout.class);
        loginFragment.etEnterPass = (EfectivaleEditText) n0.a.c(view, R.id.et_enter_password_login, "field 'etEnterPass'", EfectivaleEditText.class);
        loginFragment.llErrorPassword = (LinearLayout) n0.a.c(view, R.id.ll_error_password_login, "field 'llErrorPassword'", LinearLayout.class);
        loginFragment.btnIAmAdmin = (TextView) n0.a.c(view, R.id.btn_i_am_admin, "field 'btnIAmAdmin'", TextView.class);
        loginFragment.btnBaseUrl = (EfectivaleTextView) n0.a.c(view, R.id.btn_add_base_url, "field 'btnBaseUrl'", EfectivaleTextView.class);
        loginFragment.pdfViewTerminos = (CustomWebView) n0.a.c(view, R.id.webView_Terminos_App, "field 'pdfViewTerminos'", CustomWebView.class);
        loginFragment.rlInicioSesion = (RelativeLayout) n0.a.c(view, R.id.rl_inicio_sesion, "field 'rlInicioSesion'", RelativeLayout.class);
        loginFragment.rlTerminosApp = (RelativeLayout) n0.a.c(view, R.id.rl_terminos_app, "field 'rlTerminosApp'", RelativeLayout.class);
        loginFragment.btnTerminosContinuarApp = (EfectivaleButton) n0.a.c(view, R.id.btn_terminos_continuar_app, "field 'btnTerminosContinuarApp'", EfectivaleButton.class);
        loginFragment.rdRadioNoAcepto = (RadioButton) n0.a.c(view, R.id.radioNoAcepto, "field 'rdRadioNoAcepto'", RadioButton.class);
        loginFragment.rdRadioAcepto = (RadioButton) n0.a.c(view, R.id.radioAcepto, "field 'rdRadioAcepto'", RadioButton.class);
        loginFragment.msgTerminosPlataforma = (EfectivaleTextView) n0.a.c(view, R.id.msg_terminos_plataforma, "field 'msgTerminosPlataforma'", EfectivaleTextView.class);
    }
}
