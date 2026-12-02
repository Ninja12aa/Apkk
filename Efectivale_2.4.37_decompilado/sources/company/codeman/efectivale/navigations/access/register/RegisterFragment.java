package company.codeman.efectivale.navigations.access.register;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.util.Log;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.ActivateAccountResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.RegisterUserResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.AccessModel;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RegisterFragment extends BaseFragmentMVP<AccessModel, RegisterView, company.codeman.efectivale.navigations.access.register.d> implements RegisterView {

    /* renamed from: b, reason: collision with root package name */
    private ProgressDialog f11254b;

    @BindView
    EfectivaleButton btnRegisterPassValidateCode;

    @BindView
    EfectivaleButton btnRegisterPassword;

    @BindView
    Button btnRegistrar;

    @BindView
    CheckBox cbTerminos;

    @BindView
    LinearLayout containerForm;

    @BindView
    EditText etApellidos;

    @BindView
    EditText etCodigoPostal;

    @BindView
    EditText etColonia;

    @BindView
    EditText etConfirmPassword;

    @BindView
    EditText etCorreo;

    @BindView
    EditText etNewPassword;

    @BindView
    EditText etNombre;

    @BindView
    EditText etPassCode1;

    @BindView
    EditText etPassCode2;

    @BindView
    EditText etPassCode3;

    @BindView
    EditText etPassCode4;

    @BindView
    EditText etPassCode5;

    @BindView
    EditText etPassCode6;

    @BindView
    EditText etTelefono;

    @BindView
    ImageView ivCheckLower;

    @BindView
    ImageView ivCheckMatch;

    @BindView
    ImageView ivCheckMinChars;

    @BindView
    ImageView ivCheckNumber;

    @BindView
    ImageView ivCheckSpecial;

    @BindView
    ImageView ivCheckUpper;

    @BindView
    View layoutRegisterStepCode;

    @BindView
    View layoutRegisterStepPassword;

    @BindView
    LinearLayout llRegApellido;

    @BindView
    LinearLayout llRegColonia;

    @BindView
    LinearLayout llRegCp;

    @BindView
    LinearLayout llRegEmail;

    @BindView
    LinearLayout llRegNombre;

    @BindView
    LinearLayout llRegTelefono;

    @BindView
    LinearLayout llRegisterContinue;

    @BindView
    TextView tvLower;

    @BindView
    TextView tvMatch;

    @BindView
    TextView tvMinChars;

    @BindView
    TextView tvNumber;

    @BindView
    TextView tvSpecial;

    @BindView
    TextView tvUpper;

    @BindView
    EfectivaleTextView txtAlertContinueRegister;

    @BindView
    EfectivaleTextView txtImportantMsg;

    @BindView
    TextView txtInfoCode;

    @BindView
    EfectivaleTextView txtRegisterContinue;

    /* renamed from: e, reason: collision with root package name */
    private String f11255e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f11256f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f11257g = "";

    /* renamed from: h, reason: collision with root package name */
    private String f11258h = "";

    /* renamed from: i, reason: collision with root package name */
    private String f11259i = "";

    /* renamed from: j, reason: collision with root package name */
    private int f11260j = 0;

    /* renamed from: k, reason: collision with root package name */
    private boolean f11261k = true;

    /* renamed from: l, reason: collision with root package name */
    private int f11262l = 0;

    /* renamed from: m, reason: collision with root package name */
    private boolean f11263m = false;

    /* renamed from: n, reason: collision with root package name */
    private View.OnClickListener f11264n = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.access.register.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RegisterFragment.this.lambda$new$0(view);
        }
    };

    /* renamed from: o, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11265o = new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.access.register.b
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            RegisterFragment.this.D(dialogInterface, i6);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d implements View.OnKeyListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f11270b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ EditText f11271e;

        d(EditText editText, EditText editText2) {
            this.f11270b = editText;
            this.f11271e = editText2;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            EditText editText;
            if (keyEvent.getAction() == 0 && i6 == 67 && this.f11270b.getText().length() == 0 && (editText = this.f11271e) != null) {
                editText.requestFocus();
                return true;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends CountDownTimer {
        e(long j6, long j7) {
            super(j6, j7);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RegisterFragment.this.f11261k = true;
            RegisterFragment.this.E();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j6) {
            String valueOf = String.valueOf(j6 / 1000);
            RegisterFragment.this.txtImportantMsg.setText("IMPORTANTE: Para completar tu registro, necesitas validar el código enviado a tu correo electrónico. Podrás reenviar en " + valueOf + "s");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f extends ClickableSpan {
        f() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (!RegisterFragment.this.f11261k) {
                return;
            }
            if (RegisterFragment.this.f11262l >= 2) {
                Toast.makeText(RegisterFragment.this.getContext(), "Límite de reenvíos alcanzado. Verifica tu correo e inicia el proceso de nuevo.", 1).show();
                return;
            }
            RegisterFragment.this.f11262l++;
            ((company.codeman.efectivale.navigations.access.register.d) RegisterFragment.this.getPresenter()).v(RegisterFragment.this.f11257g, RegisterFragment.this.f11255e, RegisterFragment.this.f11256f);
            RegisterFragment.this.B();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            if (RegisterFragment.this.f11261k) {
                textPaint.setColor(Color.parseColor("#B22234"));
                textPaint.setUnderlineText(true);
            } else {
                textPaint.setColor(-7829368);
                textPaint.setUnderlineText(false);
            }
            textPaint.setFakeBoldText(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class g extends ClickableSpan {
        g() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            RegisterFragment.this.f11263m = true;
            RegisterFragment.this.H();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#B22234"));
            textPaint.setUnderlineText(true);
            textPaint.setFakeBoldText(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h extends ClickableSpan {
        h() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            RegisterFragment.this.f11263m = false;
            RegisterFragment.this.I();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(Color.parseColor("#B22234"));
            textPaint.setUnderlineText(true);
            textPaint.setFakeBoldText(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        this.f11261k = false;
        this.txtImportantMsg.invalidate();
        new e(120000L, 1000L).start();
    }

    private boolean C() {
        if (this.f11263m) {
            String trim = this.etCorreo.getText().toString().trim();
            if (!TextUtils.isEmpty(trim) && Patterns.EMAIL_ADDRESS.matcher(trim).matches()) {
                return true;
            }
            this.etCorreo.setError("Ingresa un correo electrónico válido");
            this.etCorreo.requestFocus();
            return false;
        }
        if (TextUtils.isEmpty(this.etNombre.getText().toString().trim())) {
            this.etNombre.setError("Ingresa tu nombre");
            this.etNombre.requestFocus();
            return false;
        }
        if (TextUtils.isEmpty(this.etApellidos.getText().toString().trim())) {
            this.etApellidos.setError("Ingresa tus apellidos");
            this.etApellidos.requestFocus();
            return false;
        }
        String trim2 = this.etCodigoPostal.getText().toString().trim();
        if (!TextUtils.isEmpty(trim2) && trim2.length() >= 5) {
            if (TextUtils.isEmpty(this.etColonia.getText().toString().trim())) {
                this.etColonia.setError("Ingresa tu colonia");
                this.etColonia.requestFocus();
                return false;
            }
            String trim3 = this.etCorreo.getText().toString().trim();
            if (!TextUtils.isEmpty(trim3) && Patterns.EMAIL_ADDRESS.matcher(trim3).matches()) {
                String trim4 = this.etTelefono.getText().toString().trim();
                if (!TextUtils.isEmpty(trim4) && trim4.length() >= 10) {
                    if (this.cbTerminos.isChecked()) {
                        return true;
                    }
                    Toast.makeText(getContext(), "Debes aceptar los Términos y Condiciones para continuar", 1).show();
                    return false;
                }
                this.etTelefono.setError("Ingresa un número de teléfono a 10 dígitos");
                this.etTelefono.requestFocus();
                return false;
            }
            this.etCorreo.setError("Ingresa un correo electrónico válido");
            this.etCorreo.requestFocus();
            return false;
        }
        this.etCodigoPostal.setError("Ingresa un código postal válido de 5 dígitos");
        this.etCodigoPostal.requestFocus();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(DialogInterface dialogInterface, int i6) {
        ((BaseActivityMVP) getActivity()).replaceNextFragment(new LoginFragment());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void F(String str) {
        try {
            this.f11259i = str;
            ((company.codeman.efectivale.navigations.access.register.d) getPresenter()).y(this.f11257g, this.f11259i, this.f11258h);
        } catch (Exception unused) {
            Log.e("error sendValidationRequest", "Error al cifrar datos");
        }
    }

    private void G(EditText editText, EditText editText2, EditText editText3) {
        editText.addTextChangedListener(new c(editText2));
        editText.setOnKeyListener(new d(editText, editText3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$0(View view) {
        switch (view.getId()) {
            case R.id.btnRegistrar /* 2131361905 */:
                if (C()) {
                    this.f11257g = this.etCorreo.getText().toString();
                    this.f11255e = this.etNombre.getText().toString();
                    this.f11256f = this.etApellidos.getText().toString();
                    ((company.codeman.efectivale.navigations.access.register.d) getPresenter()).w(this.etNombre.getText().toString(), this.etApellidos.getText().toString(), this.etCodigoPostal.getText().toString(), this.etColonia.getText().toString(), this.etCorreo.getText().toString(), this.etTelefono.getText().toString());
                    return;
                }
                return;
            case R.id.btn_register_pass_validate_code /* 2131361949 */:
                String str = this.etPassCode1.getText().toString() + this.etPassCode2.getText().toString() + this.etPassCode3.getText().toString() + this.etPassCode4.getText().toString() + this.etPassCode5.getText().toString() + this.etPassCode6.getText().toString();
                if (str.length() == 6) {
                    F(str);
                    return;
                } else {
                    DialogBuilder.h("Por favor, ingresa el código completo.");
                    return;
                }
            case R.id.btn_register_password /* 2131361950 */:
                ((company.codeman.efectivale.navigations.access.register.d) getPresenter()).x(this.f11257g, this.f11259i, this.f11260j, this.f11258h, this.etNewPassword.getText().toString());
                return;
            default:
                return;
        }
    }

    public static /* synthetic */ boolean o(EditText editText, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 || editText.getCompoundDrawables()[2] == null || motionEvent.getRawX() < editText.getRight() - editText.getCompoundDrawables()[2].getBounds().width()) {
            return false;
        }
        if (editText.getInputType() == 145) {
            editText.setInputType(129);
            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_gray, 0);
        } else {
            editText.setInputType(145);
            editText.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_eye_blue, 0);
        }
        editText.setSelection(editText.getText().length());
        return true;
    }

    private void setupPasswordVisibility(final EditText editText) {
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: company.codeman.efectivale.navigations.access.register.c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RegisterFragment.o(editText, view, motionEvent);
            }
        });
    }

    private void setupTextWatcher() {
        this.etNewPassword.addTextChangedListener(new a());
        this.etConfirmPassword.addTextChangedListener(new b());
    }

    private void updateRuleUI(ImageView imageView, TextView textView, boolean z6) {
        if (z6) {
            imageView.setImageResource(R.drawable.ic_check_green);
            textView.setTextColor(ContextCompat.c(getContext(), R.color.grass));
        } else {
            imageView.setImageResource(R.drawable.ic_check_empty);
            textView.setTextColor(ContextCompat.c(getContext(), R.color.color_gray_transparent));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public AccessModel createPresentationModel() {
        return AccessModel.getInstance();
    }

    public void E() {
        String string = getString(R.string.label_note_important_register);
        SpannableString spannableString = new SpannableString(string);
        int indexOf = string.indexOf("Pulsa aquí");
        spannableString.setSpan(new f(), indexOf, indexOf + 10, 33);
        this.txtImportantMsg.setText(spannableString);
        this.txtImportantMsg.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void H() {
        this.llRegNombre.setVisibility(8);
        this.llRegApellido.setVisibility(8);
        this.llRegCp.setVisibility(8);
        this.llRegColonia.setVisibility(8);
        this.llRegTelefono.setVisibility(8);
        this.cbTerminos.setVisibility(8);
        this.txtAlertContinueRegister.setVisibility(0);
        SpannableString spannableString = new SpannableString("Si no has registrado tu correo o deseas capturar datos nuevos, Pulsa aquí para iniciar un registro desde cero");
        spannableString.setSpan(new h(), 63, 73, 33);
        this.txtRegisterContinue.setText(spannableString);
        this.txtRegisterContinue.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void I() {
        this.llRegNombre.setVisibility(0);
        this.llRegApellido.setVisibility(0);
        this.llRegCp.setVisibility(0);
        this.llRegColonia.setVisibility(0);
        this.llRegTelefono.setVisibility(0);
        this.cbTerminos.setVisibility(0);
        this.llRegisterContinue.setVisibility(0);
        this.txtAlertContinueRegister.setVisibility(8);
        z();
    }

    public void J() {
        this.containerForm.setVisibility(8);
        this.btnRegistrar.setVisibility(8);
        this.cbTerminos.setVisibility(8);
        this.layoutRegisterStepCode.setVisibility(8);
        this.llRegisterContinue.setVisibility(8);
        this.layoutRegisterStepPassword.setVisibility(0);
    }

    public void K() {
        ((AccessActivity) getActivity()).C(true);
        this.containerForm.setVisibility(8);
        this.btnRegistrar.setVisibility(8);
        this.cbTerminos.setVisibility(8);
        this.llRegisterContinue.setVisibility(8);
        this.layoutRegisterStepCode.setVisibility(0);
        String obj = this.etCorreo.getText().toString();
        String str = "Ingresa el código de verificación que enviamos al correo " + obj + ". Revisa tu bandeja de entrada o la carpeta de spam.";
        SpannableString spannableString = new SpannableString(str);
        int indexOf = str.indexOf(obj);
        int length = obj.length() + indexOf;
        if (indexOf != -1) {
            spannableString.setSpan(new StyleSpan(1), indexOf, length, 33);
        }
        this.txtInfoCode.setText(spannableString);
        E();
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_register;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void hideLoading() {
        ProgressDialog progressDialog = this.f11254b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        ((AccessActivity) getActivity()).C(false);
        this.cbTerminos.setText(Html.fromHtml(String.format(getString(R.string.format_terms_conditions), getString(R.string.link_affiliates_gasoline), getString(R.string.link_client_gasoline), getString(R.string.link_client_pantry), getString(R.string.link_client_food))));
        this.cbTerminos.setMovementMethod(LinkMovementMethod.getInstance());
        G(this.etPassCode1, this.etPassCode2, null);
        G(this.etPassCode2, this.etPassCode3, this.etPassCode1);
        G(this.etPassCode3, this.etPassCode4, this.etPassCode2);
        G(this.etPassCode4, this.etPassCode5, this.etPassCode3);
        G(this.etPassCode5, this.etPassCode6, this.etPassCode4);
        G(this.etPassCode6, null, this.etPassCode5);
        setupTextWatcher();
        setupPasswordVisibility(this.etNewPassword);
        setupPasswordVisibility(this.etConfirmPassword);
        this.btnRegistrar.setOnClickListener(this.f11264n);
        this.btnRegisterPassValidateCode.setOnClickListener(this.f11264n);
        this.btnRegisterPassword.setOnClickListener(this.f11264n);
        z();
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, io.appflate.droidmvp.DroidMVPFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onErrorActivateAccount(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onErrorRegisterPasswordUser(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onErrorRegisterUser(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onErrorRegisterUserResendMail(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onErrorRegisterValidateCode(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.f11254b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onSuccessActivateAccount(ActivateAccountResponse activateAccountResponse) {
        if (activateAccountResponse.getCodeResponse() == 0) {
            DialogBuilder.a(activateAccountResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(activateAccountResponse.getCodeResponse()), activateAccountResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onSuccessRegisterPasswordUser(RegisterUserResponse registerUserResponse) {
        Log.i("testRegister", "response msg: " + registerUserResponse.getMessage());
        if (registerUserResponse.getCodeResponse() != 0 && registerUserResponse.getCodeResponse() != 3) {
            onErrorRegisterPasswordUser(registerUserResponse.getMessage());
        } else {
            DialogBuilder.b(registerUserResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, this.f11265o);
        }
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onSuccessRegisterUser(RegisterUserResponse registerUserResponse) {
        Log.i("testRegister", "response msg: " + registerUserResponse.getMessage());
        if (registerUserResponse.getCodeResponse() != 0 && registerUserResponse.getCodeResponse() != 5) {
            String message = registerUserResponse.getMessage();
            if (registerUserResponse.getCodeResponse() == 6) {
                message = "El correo aún no ha sido registrado, Verificalo o captura los datos en el formulario anterior para continuar.";
            }
            onErrorRegisterUser(message);
            return;
        }
        if (registerUserResponse.getCodeResponse() == 5) {
            this.f11255e = registerUserResponse.getName();
            this.f11256f = registerUserResponse.getLastName();
            DialogBuilder.a(registerUserResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
        }
        this.f11260j = registerUserResponse.getIdUser();
        this.f11258h = registerUserResponse.getActivationToken();
        K();
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onSuccessRegisterUserResendMail(RegisterUserResponse registerUserResponse) {
        Log.i("testRegister", "response msg: " + registerUserResponse.getMessage());
        if (registerUserResponse.getCodeResponse() == 0) {
            DialogBuilder.a(registerUserResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
        } else {
            onErrorRegisterUserResendMail(registerUserResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void onSuccessRegisterValidateCode(RegisterUserResponse registerUserResponse) {
        Log.i("testRegister", "response msg: " + registerUserResponse.getMessage());
        if (registerUserResponse.getCodeResponse() == 0) {
            J();
        } else if (registerUserResponse.getCodeResponse() == 4) {
            DialogBuilder.b(registerUserResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, this.f11265o);
        } else {
            onErrorRegisterValidateCode(registerUserResponse.getMessage());
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.navigations.access.register.RegisterView
    public void showLoading() {
        this.f11254b = DialogBuilder.e(getString(R.string.loading_wait_moment), getContext(), false);
    }

    public void validateRules(String str) {
        boolean z6;
        boolean z7;
        float f6;
        boolean z8 = false;
        if (str.length() >= 10) {
            z6 = true;
        } else {
            z6 = false;
        }
        updateRuleUI(this.ivCheckMinChars, this.tvMinChars, z6);
        boolean matches = str.matches(".*[A-Z].*");
        updateRuleUI(this.ivCheckUpper, this.tvUpper, matches);
        boolean matches2 = str.matches(".*[a-z].*");
        updateRuleUI(this.ivCheckLower, this.tvLower, matches2);
        boolean matches3 = str.matches(".*[0-9].*");
        updateRuleUI(this.ivCheckNumber, this.tvNumber, matches3);
        boolean matches4 = str.matches(".*[!&^%$#@()*/].*");
        updateRuleUI(this.ivCheckSpecial, this.tvSpecial, matches4);
        String obj = this.etConfirmPassword.getText().toString();
        if (!str.isEmpty() && str.equals(obj)) {
            z7 = true;
        } else {
            z7 = false;
        }
        updateRuleUI(this.ivCheckMatch, this.tvMatch, z7);
        if (z6 && matches && matches2 && matches3 && matches4 && z7) {
            z8 = true;
        }
        this.btnRegisterPassword.setEnabled(z8);
        EfectivaleButton efectivaleButton = this.btnRegisterPassword;
        if (z8) {
            f6 = 1.0f;
        } else {
            f6 = 0.5f;
        }
        efectivaleButton.setAlpha(f6);
    }

    public void z() {
        SpannableString spannableString = new SpannableString("¿Tienes un registro pendiente? Pulsa aquí. Solo necesitarás el correo electrónico que registraste para continuar.");
        spannableString.setSpan(new g(), 31, 41, 33);
        this.txtRegisterContinue.setText(spannableString);
        this.txtRegisterContinue.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            RegisterFragment.this.validateRules(charSequence.toString());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            RegisterFragment registerFragment = RegisterFragment.this;
            registerFragment.validateRules(registerFragment.etNewPassword.getText().toString());
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements TextWatcher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f11268b;

        c(EditText editText) {
            this.f11268b = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditText editText;
            if (editable.length() == 1 && (editText = this.f11268b) != null) {
                editText.requestFocus();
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
