package company.codeman.efectivale.navigations.access.recoverpassword;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.Patterns;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.RecoverPasswordResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordFragment;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RecoverPasswordFragment extends BaseFragmentMVP<RecoverPasswordModel, RecoverPasswordView, z4.e> implements RecoverPasswordView {

    /* renamed from: b, reason: collision with root package name */
    private ProgressDialog f11237b;

    @BindView
    EfectivaleButton btnPassValidateCode;

    @BindView
    Button btnRecoverPass;

    @BindView
    EfectivaleButton btnResetPassword;

    @BindView
    EditText etConfirmPassword;

    @BindView
    EditText etNewPassword;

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
    EfectivaleEditText etRecoverPassMail;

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
    View layoutStepCode;

    @BindView
    LinearLayout layoutStepEmail;

    @BindView
    View layoutStepPass;

    @BindView
    LinearLayout llErrorRecoverPassMail;

    @BindView
    TextInputLayout tilMail;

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
    EfectivaleTextView tvTitle;

    @BindView
    TextView tvUpper;

    @BindView
    TextView txtInfoCode;

    /* renamed from: e, reason: collision with root package name */
    private List f11238e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private String f11239f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f11240g = "";

    /* renamed from: h, reason: collision with root package name */
    private View.OnClickListener f11241h = new d();

    /* renamed from: i, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11242i = new DialogBuilder.SimpleAlertAction() { // from class: z4.b
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            RecoverPasswordFragment.this.w(dialogInterface, i6);
        }
    };

    /* renamed from: j, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11243j = new DialogBuilder.SimpleAlertAction() { // from class: z4.c
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            RecoverPasswordFragment.this.x(dialogInterface, i6);
        }
    };

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String str = RecoverPasswordFragment.this.etPassCode1.getText().toString() + RecoverPasswordFragment.this.etPassCode2.getText().toString() + RecoverPasswordFragment.this.etPassCode3.getText().toString() + RecoverPasswordFragment.this.etPassCode4.getText().toString() + RecoverPasswordFragment.this.etPassCode5.getText().toString() + RecoverPasswordFragment.this.etPassCode6.getText().toString();
            if (str.length() == 6) {
                RecoverPasswordFragment.this.y(str);
            } else {
                DialogBuilder.h("Por favor, ingresa el código completo.");
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RecoverPasswordFragment.this.validateForm()) {
                RecoverPasswordFragment recoverPasswordFragment = RecoverPasswordFragment.this;
                recoverPasswordFragment.f11239f = recoverPasswordFragment.etRecoverPassMail.getText().toString().trim();
                ((z4.e) RecoverPasswordFragment.this.getPresenter()).v(RecoverPasswordFragment.this.etRecoverPassMail.getText().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class f implements View.OnKeyListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f11250b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ EditText f11251e;

        f(EditText editText, EditText editText2) {
            this.f11250b = editText;
            this.f11251e = editText2;
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i6, KeyEvent keyEvent) {
            EditText editText;
            if (keyEvent.getAction() == 0 && i6 == 67 && this.f11250b.getText().length() == 0 && (editText = this.f11251e) != null) {
                editText.requestFocus();
                return true;
            }
            return false;
        }
    }

    private void A() {
        Vibrator vibrator = (Vibrator) getContext().getSystemService("vibrator");
        if (vibrator != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createOneShot(500L, -1));
            } else {
                vibrator.vibrate(500L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$initView$0(View view) {
        ((z4.e) getPresenter()).w(this.f11239f, this.f11240g, this.etNewPassword.getText().toString());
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
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: z4.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return RecoverPasswordFragment.o(editText, view, motionEvent);
            }
        });
    }

    private void setupTextWatcher() {
        this.etNewPassword.addTextChangedListener(new b());
        this.etConfirmPassword.addTextChangedListener(new c());
    }

    private void u() {
        this.etPassCode1.setText("");
        this.etPassCode2.setText("");
        this.etPassCode3.setText("");
        this.etPassCode4.setText("");
        this.etPassCode5.setText("");
        this.etPassCode6.setText("");
        this.etPassCode1.requestFocus();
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

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateForm() {
        if (Patterns.EMAIL_ADDRESS.matcher(this.etRecoverPassMail.getText().toString()).matches() && !this.etRecoverPassMail.getText().toString().isEmpty()) {
            h.b(getActivity(), this.llErrorRecoverPassMail, this.tilMail, this.etRecoverPassMail);
            return true;
        }
        h.c(getActivity(), this.llErrorRecoverPassMail, this.tilMail, this.etRecoverPassMail);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(DialogInterface dialogInterface, int i6) {
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(DialogInterface dialogInterface, int i6) {
        ((BaseActivityMVP) getActivity()).replaceNextFragment(new LoginFragment());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void y(String str) {
        try {
            this.f11240g = str;
            ((z4.e) getPresenter()).x(this.f11239f, str);
        } catch (Exception unused) {
            Log.e("error sendValidationRequest", "Error al cifrar datos");
        }
    }

    private void z(EditText editText, EditText editText2, EditText editText3) {
        editText.addTextChangedListener(new e(editText2));
        editText.setOnKeyListener(new f(editText, editText3));
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_recover_password;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void hideLoading() {
        ProgressDialog progressDialog = this.f11237b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        ((AccessActivity) getActivity()).C(false);
        this.btnRecoverPass.setOnClickListener(this.f11241h);
        z(this.etPassCode1, this.etPassCode2, null);
        z(this.etPassCode2, this.etPassCode3, this.etPassCode1);
        z(this.etPassCode3, this.etPassCode4, this.etPassCode2);
        z(this.etPassCode4, this.etPassCode5, this.etPassCode3);
        z(this.etPassCode5, this.etPassCode6, this.etPassCode4);
        z(this.etPassCode6, null, this.etPassCode5);
        setupTextWatcher();
        setupPasswordVisibility(this.etNewPassword);
        setupPasswordVisibility(this.etConfirmPassword);
        this.btnPassValidateCode.setOnClickListener(new a());
        this.btnResetPassword.setOnClickListener(new View.OnClickListener() { // from class: z4.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                RecoverPasswordFragment.this.lambda$initView$0(view2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.f11237b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onRecoverPasswordError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onRecoverPasswordSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        String str;
        if (recoverPasswordResponse.getCodeResponse() == 0) {
            String str2 = this.f11239f;
            if (str2 != null && !str2.isEmpty() && this.f11239f.contains("@")) {
                String substring = this.f11239f.substring(0, 1);
                StringBuilder sb = new StringBuilder();
                sb.append(substring);
                sb.append("***");
                String str3 = this.f11239f;
                sb.append(str3.substring(str3.indexOf("@")));
                str = sb.toString();
            } else {
                str = "tu correo";
            }
            DialogBuilder.a(getString(R.string.label_recover_password), getString(R.string.action_accept), getActivity(), false);
            this.layoutStepEmail.setVisibility(8);
            this.layoutStepCode.setVisibility(0);
            this.tvTitle.setText(R.string.title_recover_password_code);
            this.txtInfoCode.setText("Ingresa el código de verificación que enviamos al correo " + str + ". Revisa tu bandeja de entrada o la carpeta de spam.");
            this.etPassCode1.requestFocus();
            h.d(this.etPassCode1);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(recoverPasswordResponse.getCodeResponse()), recoverPasswordResponse.getMessage());
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onRestorePasswordError(String str) {
        if (str == null) {
            str = "Ocurrió un error de conexión.";
        }
        DialogBuilder.a(str, "Aceptar", getContext(), true);
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onRestorePasswordSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        String str;
        if (recoverPasswordResponse != null && recoverPasswordResponse.getCodeResponse() == 0) {
            DialogBuilder.b(recoverPasswordResponse.getMessage(), "Aceptar", getContext(), false, this.f11243j);
            return;
        }
        if (recoverPasswordResponse != null) {
            str = recoverPasswordResponse.getMessage();
        } else {
            str = "Error al actualizar.";
        }
        DialogBuilder.a(str, "Aceptar", getContext(), true);
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onValidateReccoveryCodeError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void onValidateReccoveryCodeSuccess(RecoverPasswordResponse recoverPasswordResponse) {
        if (recoverPasswordResponse == null) {
            DialogBuilder.a("Error de comunicación. Intenta de nuevo.", getString(R.string.action_accept), getActivity(), false);
            return;
        }
        if (recoverPasswordResponse.getCodeResponse() == 0) {
            this.tvTitle.setText(R.string.title_create_new_password);
            this.layoutStepCode.setVisibility(8);
            this.layoutStepPass.setVisibility(0);
            u();
            return;
        }
        if (recoverPasswordResponse.getCodeResponse() == 4) {
            DialogBuilder.b(recoverPasswordResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, this.f11243j);
            return;
        }
        DialogBuilder.a(recoverPasswordResponse.getMessage(), getString(R.string.action_accept), getActivity(), false);
        u();
        A();
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.navigations.access.recoverpassword.RecoverPasswordView
    public void showLoading() {
        this.f11237b = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public RecoverPasswordModel createPresentationModel() {
        return new RecoverPasswordModel();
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
        this.btnResetPassword.setEnabled(z8);
        EfectivaleButton efectivaleButton = this.btnResetPassword;
        if (z8) {
            f6 = 1.0f;
        } else {
            f6 = 0.5f;
        }
        efectivaleButton.setAlpha(f6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            RecoverPasswordFragment.this.validateRules(charSequence.toString());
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
        c() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
            RecoverPasswordFragment recoverPasswordFragment = RecoverPasswordFragment.this;
            recoverPasswordFragment.validateRules(recoverPasswordFragment.etNewPassword.getText().toString());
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
    public class e implements TextWatcher {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f11248b;

        e(EditText editText) {
            this.f11248b = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            EditText editText;
            if (editable.length() == 1 && (editText = this.f11248b) != null) {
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
