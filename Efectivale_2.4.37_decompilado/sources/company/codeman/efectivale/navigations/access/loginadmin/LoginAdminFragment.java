package company.codeman.efectivale.navigations.access.loginadmin;

import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.interactors.beans.responses.LoginAdminResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.navigations.home.HomeModel;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LoginAdminFragment extends BaseFragmentMVP<HomeModel, LoginAdminView, x4.a> implements LoginAdminView {

    /* renamed from: b, reason: collision with root package name */
    private ProgressDialog f11218b;

    @BindView
    TextView btnAdminForget;

    @BindView
    Button btnAdminLogin;

    @BindView
    EfectivaleEditText etClientAdmin;

    @BindView
    EfectivaleEditText etConsigneeAdmin;

    @BindView
    EfectivaleEditText etPassAdmin;

    @BindView
    EfectivaleEditText etUserAdmin;

    @BindView
    TextInputLayout tilClientAdmin;

    @BindView
    TextInputLayout tilConsigneeAdmin;

    @BindView
    TextInputLayout tilPassAdmin;

    @BindView
    TextInputLayout tilUserAdmin;

    /* renamed from: e, reason: collision with root package name */
    private TextWatcher f11219e = new a();

    /* renamed from: f, reason: collision with root package name */
    private View.OnClickListener f11220f = new b();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.btn_admin_forget /* 2131361915 */:
                    LoginAdminFragment.this.s();
                    return;
                case R.id.btn_admin_login /* 2131361916 */:
                    if (LoginAdminFragment.this.isValidateForm()) {
                        ((x4.a) LoginAdminFragment.this.getPresenter()).v(LoginAdminFragment.this.etUserAdmin.getText().toString(), LoginAdminFragment.this.etPassAdmin.getText().toString(), LoginAdminFragment.this.etClientAdmin.getText().toString(), LoginAdminFragment.this.etConsigneeAdmin.getText().toString());
                        LoginAdminFragment.this.q();
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidateForm() {
        if (!this.etUserAdmin.getText().toString().isEmpty() && !this.etUserAdmin.getText().toString().trim().isEmpty()) {
            if (!this.etClientAdmin.getText().toString().isEmpty() && !this.etClientAdmin.getText().toString().trim().isEmpty()) {
                if (!this.etConsigneeAdmin.getText().toString().isEmpty() && !this.etConsigneeAdmin.getText().toString().trim().isEmpty()) {
                    if (this.etPassAdmin.getText().toString().isEmpty()) {
                        this.tilPassAdmin.setError(getString(R.string.error_empty_password));
                        return false;
                    }
                    return true;
                }
                this.tilConsigneeAdmin.setError(getString(R.string.error_empty_consigne));
                return false;
            }
            this.tilClientAdmin.setError(getString(R.string.error_empty_cliente));
            return false;
        }
        this.tilUserAdmin.setError(getString(R.string.error_empty_user));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        this.preferencesHelper.a("KEY_REMEMBER_USER");
        this.preferencesHelper.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s() {
        try {
            String string = getString(R.string.link_recover_password);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(string));
            startActivity(intent);
        } catch (ActivityNotFoundException e6) {
            DialogBuilder.a("No tienes una aplicación instalada que pueda abrir este enlace.", "Aceptar", getContext(), true);
            Log.e("LoginAdmin", "Error al abrir link: " + e6.getMessage());
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_login_admin;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.f11218b;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        ((AccessActivity) getActivity()).C(false);
        this.etUserAdmin.addTextChangedListener(this.f11219e);
        this.etClientAdmin.addTextChangedListener(this.f11219e);
        this.etConsigneeAdmin.addTextChangedListener(this.f11219e);
        this.etPassAdmin.addTextChangedListener(this.f11219e);
        this.btnAdminLogin.setOnClickListener(this.f11220f);
        this.btnAdminForget.setOnClickListener(this.f11220f);
    }

    @Override // company.codeman.efectivale.navigations.access.loginadmin.LoginAdminView
    public void onErrorLoginAdmin(String str) {
        DialogBuilder.a(str, getString(R.string.action_acept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.access.loginadmin.LoginAdminView
    public void onSuccessLoginAdmin(LoginAdminResponse loginAdminResponse) {
        if (loginAdminResponse.getCodeResponse() == 0) {
            Log.e("PRUEBAS", "onSuccessLoginAdmin " + loginAdminResponse.getData());
            EfectivaleApplication.d().e().l("KEY_DATA_USER", loginAdminResponse.getData());
            List<Integer> cardTypes = loginAdminResponse.getData().getCardTypes();
            HomeModel.getInstance().setCardTypes(cardTypes);
            if (cardTypes != null && !cardTypes.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator<Integer> it = cardTypes.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(",");
                }
                this.preferencesHelper.n("KEY_CARD_TYPES", sb.toString());
            }
            this.preferencesHelper.a("KEY_LAST_SPINNER_POS");
            getActivity().startActivity(new Intent(getActivity(), (Class<?>) HomeActivity.class));
            getActivity().finish();
            return;
        }
        DialogBuilder.a(loginAdminResponse.getMessage(), getString(R.string.action_acept), getActivity(), false);
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public HomeModel createPresentationModel() {
        return HomeModel.getInstance();
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.f11218b = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!LoginAdminFragment.this.etUserAdmin.getText().toString().isEmpty() || !LoginAdminFragment.this.etUserAdmin.getText().toString().trim().isEmpty()) {
                LoginAdminFragment.this.tilUserAdmin.setError(null);
            }
            if (!LoginAdminFragment.this.etClientAdmin.getText().toString().isEmpty() || !LoginAdminFragment.this.etClientAdmin.getText().toString().trim().isEmpty()) {
                LoginAdminFragment.this.tilClientAdmin.setError(null);
            }
            if (!LoginAdminFragment.this.etConsigneeAdmin.getText().toString().isEmpty() || !LoginAdminFragment.this.etConsigneeAdmin.getText().toString().trim().isEmpty()) {
                LoginAdminFragment.this.tilConsigneeAdmin.setError(null);
            }
            if (!LoginAdminFragment.this.etPassAdmin.getText().toString().isEmpty()) {
                LoginAdminFragment.this.tilPassAdmin.setError(null);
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
