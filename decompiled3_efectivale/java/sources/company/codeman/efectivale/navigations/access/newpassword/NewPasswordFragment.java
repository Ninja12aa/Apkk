package company.codeman.efectivale.navigations.access.newpassword;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.text.InputFilter;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import b5.j;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.ChangePasswordResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.access.AccessModel;
import company.codeman.efectivale.navigations.access.login.LoginFragment;
import company.codeman.efectivale.navigations.access.newpassword.NewPasswordFragment;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import y4.d;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class NewPasswordFragment extends BaseFragmentMVP<AccessModel, NewPasswordView, d> implements NewPasswordView {

    /* renamed from: b, reason: collision with root package name */
    private ProgressDialog f11221b;

    @BindView
    Button btnNewPassContinue;

    @BindView
    EfectivaleEditText etConfirmNewPass;

    @BindView
    EfectivaleEditText etNewPass;

    /* renamed from: j, reason: collision with root package name */
    private boolean f11227j;

    @BindView
    LinearLayout llErrorConfirmPass;

    @BindView
    LinearLayout llErrorNewPass;

    @BindView
    RelativeLayout rlConfirmPassword;

    @BindView
    TextInputLayout tilConfirmPass;

    @BindView
    TextInputLayout tilNewPass;

    @BindView
    EfectivaleTextView tvErrorConfirmNewPass;

    @BindView
    EfectivaleTextView tvErrorNewPass;

    @BindView
    EfectivaleTextView tvTitle;

    /* renamed from: e, reason: collision with root package name */
    private String f11222e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f11223f = "";

    /* renamed from: g, reason: collision with root package name */
    private String f11224g = "";

    /* renamed from: h, reason: collision with root package name */
    private String f11225h = "";

    /* renamed from: i, reason: collision with root package name */
    private int f11226i = 0;

    /* renamed from: k, reason: collision with root package name */
    private View.OnClickListener f11228k = new View.OnClickListener() { // from class: y4.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NewPasswordFragment.this.lambda$new$0(view);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11229l = new DialogBuilder.SimpleAlertAction() { // from class: y4.b
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }
    };

    /* renamed from: m, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11230m = new a();

    /* renamed from: n, reason: collision with root package name */
    private DialogBuilder.SimpleAlertAction f11231n = new DialogBuilder.SimpleAlertAction() { // from class: y4.c
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            NewPasswordFragment.this.x(dialogInterface, i6);
        }
    };

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements DialogBuilder.SimpleAlertAction {
        a() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public void OnAcept(DialogInterface dialogInterface, int i6) {
            if (((AccessModel) ((d) NewPasswordFragment.this.getPresenter()).getPresentationModel()).getEmail() == null) {
                NewPasswordFragment.this.w();
            } else {
                ((d) NewPasswordFragment.this.getPresenter()).w(((AccessModel) ((d) NewPasswordFragment.this.getPresenter()).getPresentationModel()).getEmail(), NewPasswordFragment.this.etNewPass.getText().toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$0(View view) {
        if (validateForm()) {
            if (this.f11227j) {
                ((d) getPresenter()).x(this.f11223f, this.etNewPass.getText().toString(), this.f11224g, this.f11222e);
            } else {
                ((d) getPresenter()).v(this.etNewPass.getText().toString(), this.f11226i, this.f11224g, this.f11222e);
            }
        }
    }

    private void v() {
        startActivity(new Intent(getActivity(), (Class<?>) HomeActivity.class));
        getActivity().finish();
    }

    private boolean validateForm() {
        if (this.f11227j) {
            if (this.etNewPass.getText().toString().isEmpty()) {
                this.tvErrorNewPass.setText(getString(R.string.error_nip_new));
                j.c(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
                return false;
            }
            if (this.etNewPass.getText().toString().length() < 4) {
                this.tvErrorNewPass.setText(getString(R.string.error_invalid_nip));
                j.c(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
                return false;
            }
            j.b(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
            return true;
        }
        if (this.etNewPass.getText().toString().isEmpty()) {
            j.c(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
            return false;
        }
        if (!this.etNewPass.getText().toString().matches("(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z])(?=.*[!&^%$#@()/*]).{8,}")) {
            this.tvErrorNewPass.setText(getString(R.string.error_password_regex));
            j.c(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
            return false;
        }
        j.b(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
        if (this.etConfirmNewPass.getText().toString().isEmpty()) {
            j.c(getActivity(), this.llErrorConfirmPass, this.tilConfirmPass, this.etConfirmNewPass);
            return false;
        }
        if (!this.etConfirmNewPass.getText().toString().matches("(?=.*[A-Z])(?=.*[0-9])(?=.*[a-z])(?=.*[!&^%$#@()/*]).{8,}")) {
            this.tvErrorConfirmNewPass.setText(getString(R.string.error_password_regex));
            j.c(getActivity(), this.llErrorNewPass, this.tilNewPass, this.etNewPass);
            return false;
        }
        j.b(getActivity(), this.llErrorConfirmPass, this.tilConfirmPass, this.etConfirmNewPass);
        if (!this.etNewPass.getText().toString().equals(this.etConfirmNewPass.getText().toString())) {
            DialogBuilder.b(getString(R.string.error_matching_password), getString(R.string.action_acept), getActivity(), false, this.f11229l);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        startActivity(new Intent(getActivity(), (Class<?>) AccessActivity.class));
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(DialogInterface dialogInterface, int i6) {
        ((BaseActivityMVP) getActivity()).replaceNextFragment(new LoginFragment());
    }

    private int y(String str) {
        str.getClass();
        if (!str.equals("recoverPassword")) {
            if (str.equals("passwordNewUser")) {
                this.f11226i = 1;
            }
        } else {
            this.f11226i = 2;
        }
        return this.f11226i;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_new_password;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void hideLoading() {
        ProgressDialog progressDialog = this.f11221b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.f11227j = false;
        this.btnNewPassContinue.setOnClickListener(this.f11228k);
        if (getArguments() != null) {
            ((AccessActivity) getActivity()).z();
            this.f11222e = getArguments().getString("ARG_ID_USER_DEEP_LINK");
            this.f11223f = getArguments().getString("ARG_ID_CARD_DEEP_LINK");
            this.f11224g = getArguments().getString("ARG_ACTIVATION_DEEP_LINK");
            this.f11225h = getArguments().getString("ARG_TYPE_DEEP_LINK");
            Log.e("PRUEBAS", "Data DeepLink  \n idUser " + this.f11222e + " \n idCard " + this.f11223f + " \n activationToken " + this.f11224g + " \n changeType " + this.f11225h);
            u(this.f11225h);
        }
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onErrorChangePassword(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onErrorLogin(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onErrorRecoverNip(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.f11221b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onSuccessChangePassword(ChangePasswordResponse changePasswordResponse) {
        if (changePasswordResponse.getCodeResponse() == 0) {
            DialogBuilder.b(changePasswordResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, this.f11230m);
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(changePasswordResponse.getCodeResponse()), changePasswordResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onSuccessLogin(LoginResponse loginResponse) {
        if (loginResponse.getCodeResponse() == 0) {
            EfectivaleApplication.d().e().l("KEY_DATA_USER", loginResponse.getData());
            v();
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(loginResponse.getCodeResponse()), loginResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void onSuccessRecoverNip(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.b(baseResponse.getMessage(), getString(R.string.action_accept), getActivity(), false, this.f11231n);
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.navigations.access.newpassword.NewPasswordView
    public void showLoading() {
        this.f11221b = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public AccessModel createPresentationModel() {
        return AccessModel.getInstance();
    }

    public void u(String str) {
        y(str);
        str.getClass();
        char c7 = 65535;
        switch (str.hashCode()) {
            case 136947743:
                if (str.equals("recoverPassword")) {
                    c7 = 0;
                    break;
                }
                break;
            case 209453680:
                if (str.equals("passwordNewUser")) {
                    c7 = 1;
                    break;
                }
                break;
            case 447579274:
                if (str.equals("newUserNIP")) {
                    c7 = 2;
                    break;
                }
                break;
        }
        switch (c7) {
            case 0:
                this.tvTitle.setText(getString(R.string.label_set_pass));
                this.tilNewPass.setHint(getString(R.string.label_password));
                this.etNewPass.setInputType(129);
                this.etNewPass.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(20)});
                this.tilConfirmPass.setHint(getString(R.string.label_verify_password));
                this.rlConfirmPassword.setVisibility(0);
                return;
            case 1:
                this.tvTitle.setText(getString(R.string.label_set_pass));
                this.tilNewPass.setHint(getString(R.string.label_password));
                this.etNewPass.setInputType(129);
                this.etNewPass.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(20)});
                this.tilConfirmPass.setHint(getString(R.string.label_verify_password));
                this.rlConfirmPassword.setVisibility(0);
                return;
            case 2:
                this.f11227j = true;
                this.tvTitle.setText(getString(R.string.label_set_nip));
                this.tilNewPass.setHint(getString(R.string.label_set_nip));
                this.etNewPass.setInputType(2);
                this.etNewPass.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
                this.rlConfirmPassword.setVisibility(8);
                return;
            default:
                return;
        }
    }
}
