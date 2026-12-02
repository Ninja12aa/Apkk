package company.codeman.efectivale.navigations.access.login;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.q;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import com.onesignal.OSSubscriptionObserver;
import com.onesignal.OSSubscriptionStateChanges;
import com.onesignal.OneSignal;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.CheckCredentialsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.loginadmin.LoginAdminFragment;
import company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordFragment;
import company.codeman.efectivale.navigations.access.register.RegisterFragment;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.ui.CustomWebView;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LoginFragment extends BaseFragmentMVP<LoginModel, LoginView, company.codeman.efectivale.navigations.access.login.c> implements LoginView {

    /* renamed from: b, reason: collision with root package name */
    private ViewGroup.LayoutParams f11196b;

    @BindView
    EfectivaleTextView btnBaseUrl;

    @BindView
    TextView btnForget;

    @BindView
    TextView btnIAmAdmin;

    @BindView
    Button btnLogin;

    @BindView
    Button btnRegister;

    @BindView
    EfectivaleButton btnTerminosContinuarApp;

    @BindView
    Switch btn_bio;

    @BindView
    Button btn_huella;

    @BindView
    Button btn_huella_;

    @BindView
    View dividing_line;

    /* renamed from: e, reason: collision with root package name */
    private ViewGroup.LayoutParams f11197e;

    @BindView
    EfectivaleEditText etEnterMail;

    @BindView
    EfectivaleEditText etEnterPass;

    /* renamed from: f, reason: collision with root package name */
    private ViewGroup.LayoutParams f11198f;

    /* renamed from: g, reason: collision with root package name */
    private ViewGroup.LayoutParams f11199g;

    /* renamed from: h, reason: collision with root package name */
    private ProgressDialog f11200h;

    /* renamed from: i, reason: collision with root package name */
    private Executor f11201i;

    /* renamed from: j, reason: collision with root package name */
    private BiometricPrompt f11202j;

    /* renamed from: k, reason: collision with root package name */
    private BiometricPrompt.d f11203k;

    /* renamed from: l, reason: collision with root package name */
    private BiometricManager f11204l;

    @BindView
    LinearLayout llErrorEmail;

    @BindView
    LinearLayout llErrorPassword;

    @BindView
    RelativeLayout ll_login_data;

    /* renamed from: m, reason: collision with root package name */
    private Boolean f11205m;

    @BindView
    EfectivaleTextView msgTerminosPlataforma;

    @BindView
    CustomWebView pdfViewTerminos;

    @BindView
    LinearLayout quick_options_huella;

    @BindView
    RadioButton rdRadioAcepto;

    @BindView
    RadioButton rdRadioNoAcepto;

    @BindView
    RelativeLayout rlInicioSesion;

    @BindView
    RelativeLayout rlTerminosApp;

    @BindView
    TextInputLayout tilEmail;

    @BindView
    TextInputLayout tilPassword;

    @BindView
    TextView tv_login;

    /* renamed from: n, reason: collision with root package name */
    private DialogBuilder.AlertAction f11206n = new b();

    /* renamed from: o, reason: collision with root package name */
    private View.OnClickListener f11207o = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.access.login.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LoginFragment.this.lambda$new$0(view);
        }
    };

    /* renamed from: p, reason: collision with root package name */
    private TextWatcher f11208p = new c();

    /* renamed from: q, reason: collision with root package name */
    private OSSubscriptionObserver f11209q = new OSSubscriptionObserver() { // from class: company.codeman.efectivale.navigations.access.login.b
        @Override // com.onesignal.OSSubscriptionObserver
        public final void onOSSubscriptionChanged(OSSubscriptionStateChanges oSSubscriptionStateChanges) {
            LoginFragment.this.B(oSSubscriptionStateChanges);
        }
    };

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends BiometricPrompt.a {
        a() {
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void a(int i6, CharSequence charSequence) {
            super.a(i6, charSequence);
            Toast.makeText(((BaseFragmentMVP) LoginFragment.this).context, "Error en autenticación ", 0).show();
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void b() {
            super.b();
            Toast.makeText(((BaseFragmentMVP) LoginFragment.this).context, "Falla en Autenticación", 0).show();
        }

        @Override // androidx.biometric.BiometricPrompt.a
        public void c(BiometricPrompt.b bVar) {
            super.c(bVar);
            String obj = LoginFragment.this.etEnterMail.getText().toString();
            String obj2 = LoginFragment.this.etEnterPass.getText().toString();
            Toast.makeText(((BaseFragmentMVP) LoginFragment.this).context, "Autenticación Exitosa", 0).show();
            ((company.codeman.efectivale.navigations.access.login.c) LoginFragment.this.getPresenter()).w(obj, obj2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements DialogBuilder.AlertAction {
        b() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            ((company.codeman.efectivale.navigations.access.login.c) LoginFragment.this.getPresenter()).w(LoginFragment.this.etEnterMail.getText().toString(), LoginFragment.this.etEnterPass.getText().toString());
            LoginFragment.this.E();
            LoginFragment.this.C();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((company.codeman.efectivale.navigations.access.login.c) LoginFragment.this.getPresenter()).w(LoginFragment.this.etEnterMail.getText().toString(), LoginFragment.this.etEnterPass.getText().toString());
            LoginFragment.this.F();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
            LoginFragment.this.C();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            LoginFragment.this.f11202j.a(LoginFragment.this.f11203k);
        }
    }

    private void A() {
        boolean z6;
        if (this.btn_huella.getVisibility() == 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        C();
        this.btn_bio.setChecked(false);
        this.btn_bio.setEnabled(false);
        if (z6) {
            D();
        } else {
            this.etEnterPass.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(OSSubscriptionStateChanges oSSubscriptionStateChanges) {
        if (!oSSubscriptionStateChanges.getFrom().isSubscribed() && oSSubscriptionStateChanges.getTo().isSubscribed()) {
            this.preferencesHelper.n("KEY_NOTIFICATION_ID", oSSubscriptionStateChanges.getTo().getUserId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        this.preferencesHelper.b();
        this.preferencesHelper.a("KEY_REMEMBER_USER");
        this.preferencesHelper.a("KEY_MEMORIA_BTNBIO");
        this.etEnterMail.setVisibility(0);
        this.etEnterPass.setVisibility(0);
        this.btn_huella.setEnabled(false);
        this.btn_bio.setEnabled(true);
    }

    private void D() {
        this.etEnterPass.setText("");
        this.ll_login_data.setLayoutParams(this.f11196b);
        this.btnLogin.setLayoutParams(this.f11197e);
        this.ll_login_data.setVisibility(0);
        this.btnLogin.setVisibility(0);
        this.btnForget.setVisibility(0);
        this.btnRegister.setVisibility(0);
        this.btn_huella.setVisibility(4);
        this.btn_huella_.setVisibility(4);
        this.quick_options_huella.setVisibility(4);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, R.id.btn_login);
        layoutParams.setMargins(0, 35, 0, 0);
        this.btnRegister.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, R.id.btn_forget);
        layoutParams2.setMargins(0, 85, 0, 0);
        this.btnLogin.setLayoutParams(layoutParams2);
        this.quick_options_huella.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        this.btn_huella.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, R.id.ll_login_data);
        layoutParams3.setMargins(0, 85, 0, 0);
        this.btnForget.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, 5);
        layoutParams4.addRule(3, R.id.btn_forget);
        layoutParams4.setMargins(0, 10, 0, 0);
        this.dividing_line.setLayoutParams(layoutParams4);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, R.id.btn_login);
        layoutParams5.setMargins(0, 80, 0, 0);
        this.btnRegister.setLayoutParams(layoutParams5);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(3, R.id.btn_register);
        layoutParams6.setMargins(0, 70, 0, 0);
        this.btnIAmAdmin.setLayoutParams(layoutParams6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        this.preferencesHelper.n("KEY_REMEMBER_USER", this.etEnterMail.getText().toString());
        this.preferencesHelper.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        this.preferencesHelper.n("KEY_REMEMBER_USER", this.etEnterMail.getText().toString());
        this.preferencesHelper.m(this.etEnterPass.getText().toString());
    }

    private void G() {
        if (this.preferencesHelper.c("KEY_REMEMBER_USER") && this.preferencesHelper.h() && this.preferencesHelper.d("KEY_MEMORIA_BTNBIO")) {
            this.etEnterMail.setText(this.preferencesHelper.g("KEY_REMEMBER_USER"));
            this.etEnterPass.setText(this.preferencesHelper.f());
            this.etEnterMail.setVisibility(0);
            this.etEnterPass.setVisibility(0);
            this.btn_huella.setEnabled(true);
            this.btn_bio.setChecked(true);
            this.btn_bio.setEnabled(true);
            this.ll_login_data.setVisibility(4);
            this.btnLogin.setVisibility(4);
            this.btnForget.setVisibility(4);
            this.btnRegister.setVisibility(4);
            this.btn_huella.setVisibility(0);
            this.btn_huella_.setVisibility(0);
            this.quick_options_huella.setVisibility(0);
            this.ll_login_data.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
            this.btnLogin.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
            this.btnForget.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
            layoutParams.addRule(3, R.id.btn_bio);
            layoutParams.setMargins(0, 35, 0, 0);
            this.btnRegister.setLayoutParams(layoutParams);
            this.quick_options_huella.setLayoutParams(this.f11198f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(3, R.id.quick_options_huella);
            layoutParams2.setMargins(0, 70, 0, 0);
            this.btn_huella.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(260, 150);
            layoutParams3.addRule(3, R.id.tv_login);
            layoutParams3.addRule(13, 1);
            layoutParams3.setMargins(0, 120, 0, 0);
            this.quick_options_huella.setLayoutParams(layoutParams3);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams4.addRule(3, R.id.btn_huella);
            layoutParams4.setMargins(0, 70, 0, 0);
            this.btnIAmAdmin.setLayoutParams(layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, 5);
            layoutParams5.addRule(3, R.id.tv_login);
            layoutParams5.setMargins(0, 10, 0, 0);
            this.dividing_line.setLayoutParams(layoutParams5);
            if (this.preferencesHelper.c("KEY_NAME_INICIO")) {
                this.tv_login.setText("Bienvenido " + this.preferencesHelper.g("KEY_NAME_INICIO"));
            }
            new Handler().postDelayed(new d(), 500L);
        }
        if (!this.preferencesHelper.c("KEY_REMEMBER_USER") && !this.preferencesHelper.h()) {
            return;
        }
        this.etEnterMail.setText(this.preferencesHelper.g("KEY_REMEMBER_USER"));
        this.etEnterMail.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$0(View view) {
        switch (view.getId()) {
            case R.id.btn_add_base_url /* 2131361913 */:
                DialogBuilder.c(getFragmentManager());
                return;
            case R.id.btn_bio /* 2131361919 */:
                if (!this.etEnterMail.getText().toString().isEmpty() && !this.etEnterPass.getText().toString().isEmpty()) {
                    Toast.makeText(this.context, "Al desactivar su ingreso por huella, deberá volver a ingresar su usuario y contraseña.", 1).show();
                    C();
                    this.btn_bio.setEnabled(false);
                } else {
                    Toast.makeText(this.context, "Por favor ingrese usuario y contraseña para habilitar el acceso por huella.", 1).show();
                    this.btn_bio.setEnabled(false);
                    this.btn_bio.setChecked(false);
                }
                if (this.btn_bio.isChecked()) {
                    this.f11202j.a(this.f11203k);
                    return;
                } else {
                    D();
                    return;
                }
            case R.id.btn_forget /* 2131361937 */:
                ((BaseActivityMVP) getActivity()).startNextFragment(new RecoverPasswordFragment());
                return;
            case R.id.btn_huella /* 2131361938 */:
                if (!this.etEnterMail.getText().toString().isEmpty() && !this.etEnterPass.getText().toString().isEmpty()) {
                    if (this.btn_bio.isChecked()) {
                        this.f11202j.a(this.f11203k);
                        return;
                    }
                    return;
                }
                Toast.makeText(this.context, "Por favor ingrese usuario y contraseña para habilitar el acceso por huella.", 1).show();
                return;
            case R.id.btn_i_am_admin /* 2131361940 */:
                ((BaseActivityMVP) getActivity()).startNextFragment(new LoginAdminFragment());
                return;
            case R.id.btn_login /* 2131361941 */:
                if (validateForm()) {
                    if (this.btn_bio.isChecked()) {
                        ((company.codeman.efectivale.navigations.access.login.c) getPresenter()).w(this.etEnterMail.getText().toString(), this.etEnterPass.getText().toString());
                        return;
                    } else if (this.f11205m.booleanValue()) {
                        DialogBuilder.g(getString(R.string.title_data_biometric), getString(R.string.action_yes), getString(R.string.action_no), getActivity(), false, this.f11206n);
                        this.preferencesHelper.k("KEY_MEMORIA_BTNBIO", true);
                        return;
                    } else {
                        ((company.codeman.efectivale.navigations.access.login.c) getPresenter()).w(this.etEnterMail.getText().toString(), this.etEnterPass.getText().toString());
                        return;
                    }
                }
                Toast.makeText(this.context, "No ha ingresado sus credenciales correctamente.", 1).show();
                return;
            case R.id.btn_register /* 2131361948 */:
                ((BaseActivityMVP) getActivity()).startNextFragment(new RegisterFragment());
                return;
            case R.id.btn_terminos_continuar_app /* 2131361959 */:
                if (this.rdRadioNoAcepto.isChecked()) {
                    this.rlTerminosApp.setVisibility(8);
                    this.rlInicioSesion.setVisibility(0);
                    this.msgTerminosPlataforma.setVisibility(0);
                    return;
                }
                ((company.codeman.efectivale.navigations.access.login.c) getPresenter()).v(this.etEnterMail.getText().toString(), this.etEnterPass.getText().toString(), 100);
                return;
            default:
                return;
        }
    }

    private boolean validateForm() {
        if (!this.etEnterMail.getText().toString().isEmpty() && Patterns.EMAIL_ADDRESS.matcher(this.etEnterMail.getText().toString()).matches()) {
            if (this.etEnterPass.getText().toString().isEmpty()) {
                h.c(getActivity(), this.llErrorPassword, this.tilPassword, this.etEnterPass);
                return false;
            }
            return true;
        }
        h.c(getActivity(), this.llErrorEmail, this.tilEmail, this.etEnterMail);
        return false;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_login;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.f11200h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        ((AccessActivity) getActivity()).hideSoftKeyboard();
        ((AccessActivity) getActivity()).z();
        ((BaseActivityMVP) getActivity()).getSupportActionBar().s(false);
        OneSignal.addSubscriptionObserver(this.f11209q);
        this.btnLogin.setOnClickListener(this.f11207o);
        this.btnRegister.setOnClickListener(this.f11207o);
        this.btnForget.setOnClickListener(this.f11207o);
        this.btnBaseUrl.setOnClickListener(this.f11207o);
        this.btn_bio.setOnClickListener(this.f11207o);
        this.btn_huella.setOnClickListener(this.f11207o);
        this.etEnterMail.addTextChangedListener(this.f11208p);
        this.etEnterPass.addTextChangedListener(this.f11208p);
        this.btnIAmAdmin.setOnClickListener(this.f11207o);
        this.btnTerminosContinuarApp.setOnClickListener(this.f11207o);
        this.btn_huella.setVisibility(4);
        this.btn_huella_.setVisibility(4);
        this.f11196b = this.ll_login_data.getLayoutParams();
        this.f11197e = this.btnLogin.getLayoutParams();
        this.f11198f = this.quick_options_huella.getLayoutParams();
        this.f11199g = this.btn_huella.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, R.id.btn_login);
        layoutParams.setMargins(0, 35, 0, 0);
        this.btnRegister.setLayoutParams(layoutParams);
        this.quick_options_huella.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        this.btn_huella.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(3, R.id.btn_login);
        layoutParams2.setMargins(0, 80, 0, 0);
        this.btnRegister.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(3, R.id.btn_register);
        layoutParams3.setMargins(0, 70, 0, 0);
        this.btnIAmAdmin.setLayoutParams(layoutParams3);
        if (this.preferencesHelper.d("KEY_MEMORIA_BTNBIO") && this.f11205m.booleanValue()) {
            G();
        } else {
            C();
            this.btn_bio.setEnabled(false);
        }
    }

    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onAcceptTerminosError(String str) {
        DialogBuilder.a(str, getString(R.string.action_acept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onAcceptTerminosSuccess(CheckCredentialsResponse checkCredentialsResponse) {
        if (checkCredentialsResponse.getCodeResponse() != 10) {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(checkCredentialsResponse.getCodeResponse()), checkCredentialsResponse.getMessage());
        } else {
            ((company.codeman.efectivale.navigations.access.login.c) getPresenter()).x(this.etEnterMail.getText().toString(), this.etEnterPass.getText().toString());
        }
    }

    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onCheckCredentialsError(String str) {
        DialogBuilder.a(str, getString(R.string.action_acept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onCheckCredentialsSuccess(CheckCredentialsResponse checkCredentialsResponse) {
        if (checkCredentialsResponse.getCodeResponse() != 0) {
            if (checkCredentialsResponse.getCodeResponse() == 3 && this.preferencesHelper.h()) {
                A();
            }
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(checkCredentialsResponse.getCodeResponse()), checkCredentialsResponse.getMessage());
            return;
        }
        if (checkCredentialsResponse.isMuestraTerminos()) {
            this.pdfViewTerminos.setWebViewClient(new WebViewClient());
            this.pdfViewTerminos.getSettings().setJavaScriptEnabled(true);
            this.pdfViewTerminos.loadUrl("file:///android_asset/terminos_plataforma_app.html");
            this.rlTerminosApp.setVisibility(0);
            this.rdRadioAcepto.setChecked(true);
            this.rlInicioSesion.setVisibility(8);
            return;
        }
        ((company.codeman.efectivale.navigations.access.login.c) getPresenter()).x(this.etEnterMail.getText().toString(), this.etEnterPass.getText().toString());
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, io.appflate.droidmvp.DroidMVPFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        q activity = getActivity();
        this.context = activity;
        this.f11201i = ContextCompat.f(activity);
        this.f11202j = new BiometricPrompt(getActivity(), this.f11201i, new a());
        this.f11203k = new BiometricPrompt.d.a().e("Autenticación Biometrica").d("Ingrese usando su huella dactilar").c("Cancelar").b(255).a();
        BiometricManager g6 = BiometricManager.g(this.context);
        this.f11204l = g6;
        if (g6.a(255) == 0) {
            this.f11205m = Boolean.TRUE;
        } else {
            this.f11205m = Boolean.FALSE;
        }
    }

    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onErrorLogin(String str) {
        DialogBuilder.a(str, getString(R.string.action_acept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.f11200h;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.access.login.LoginView
    public void onSuccessLogin(LoginResponse loginResponse) {
        if (loginResponse.getCodeResponse() == 0) {
            EfectivaleApplication.d().e().l("KEY_DATA_USER", loginResponse.getData());
            getActivity().startActivity(new Intent(getActivity(), (Class<?>) HomeActivity.class));
            getActivity().finish();
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(loginResponse.getCodeResponse()), loginResponse.getMessage());
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.f11200h = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public LoginModel createPresentationModel() {
        return new LoginModel();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (Patterns.EMAIL_ADDRESS.matcher(LoginFragment.this.etEnterMail.getText().toString()).matches()) {
                q activity = LoginFragment.this.getActivity();
                LoginFragment loginFragment = LoginFragment.this;
                h.b(activity, loginFragment.llErrorEmail, loginFragment.tilEmail, loginFragment.etEnterMail);
            }
            if (!LoginFragment.this.etEnterPass.getText().toString().isEmpty()) {
                q activity2 = LoginFragment.this.getActivity();
                LoginFragment loginFragment2 = LoginFragment.this;
                h.b(activity2, loginFragment2.llErrorPassword, loginFragment2.tilPassword, loginFragment2.etEnterPass);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }
}
