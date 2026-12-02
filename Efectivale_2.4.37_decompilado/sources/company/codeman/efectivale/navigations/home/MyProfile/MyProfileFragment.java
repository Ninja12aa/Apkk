package company.codeman.efectivale.navigations.home.MyProfile;

import android.app.ProgressDialog;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.base.User;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordActivity;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.utils.CustomDialogs.ChangeNipPassDialogFragment;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class MyProfileFragment extends BaseFragmentMVP<MyProfileModel, MyProfileView, MyProfilePresenter> implements ChangeNipPassDialogFragment.OnChangeListener, MyProfileView {

    @BindView
    EfectivaleButton btnBillingInformation;

    @BindView
    Button btnChangePass;
    private ChangeNipPassDialogFragment dialog;

    @BindView
    EfectivaleEditText etAdminAddress;

    @BindView
    EfectivaleEditText etAdminClient;

    @BindView
    EfectivaleEditText etAdminConsginee;

    @BindView
    EfectivaleEditText etAdminLastName;

    @BindView
    EfectivaleEditText etAdminName;

    @BindView
    EfectivaleEditText etColony;

    @BindView
    EfectivaleEditText etJob;

    @BindView
    EfectivaleEditText etLastName;

    @BindView
    EfectivaleEditText etName;

    @BindView
    EfectivaleEditText etNumberEmploye;
    private boolean isUserFinal;

    @BindView
    LinearLayout llAdminUser;

    @BindView
    LinearLayout llFinalUser;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.MyProfile.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MyProfileFragment.this.lambda$new$0(view);
        }
    };
    private ProgressDialog progressDialog;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_billing_information) {
            if (id != R.id.btn_change_pass) {
                return;
            }
            this.context.startActivity(new Intent(this.context, (Class<?>) ChangePasswordActivity.class));
            return;
        }
        DialogBuilder.d(getFragmentManager());
    }

    private void setAdminDataVisible(User user) {
        this.etAdminName.setText(user.getName());
        this.etAdminLastName.setText(user.getLastName());
        this.etAdminClient.setVisibility(8);
        this.etAdminConsginee.setVisibility(8);
        this.etAdminAddress.setVisibility(8);
        this.btnChangePass.setVisibility(8);
    }

    private void setChangePasswordDialog() {
        ChangeNipPassDialogFragment E = ChangeNipPassDialogFragment.E(false, getString(R.string.label_change_password), getString(R.string.label_actual_password), getString(R.string.label_new_password), getString(R.string.label_confirm_password), getString(R.string.action_change), false);
        this.dialog = E;
        E.F(this);
        this.dialog.C(getFragmentManager(), "DIALOG_CHANGE");
    }

    private void setFinalUserDataVisible(User user) {
        this.llFinalUser.setVisibility(0);
        this.llAdminUser.setVisibility(8);
        this.etName.setText(user.getName());
        this.etLastName.setText(user.getLastName());
        this.etJob.setText(user.getJob());
        this.etColony.setText(user.getSuburb());
        this.etNumberEmploye.setText(user.getEmployeeNumber());
        if (EfectivaleApplication.d().c().getBillData() != null) {
            this.btnBillingInformation.setVisibility(0);
        }
    }

    private void setUserData(User user) {
        if (EfectivaleApplication.d().c().getUser().getUserType() == 1) {
            this.isUserFinal = false;
            setAdminDataVisible(user);
        } else if (EfectivaleApplication.d().c().getUser().getUserType() == 2) {
            this.isUserFinal = true;
            setFinalUserDataVisible(user);
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_my_profile;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return getString(R.string.label_profile);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (EfectivaleApplication.d().c() != null) {
            setUserData(EfectivaleApplication.d().c().getUser());
        }
        this.btnChangePass.setOnClickListener(this.onClickListener);
        this.btnBillingInformation.setOnClickListener(this.onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.utils.CustomDialogs.ChangeNipPassDialogFragment.OnChangeListener
    public void onChange(String str, String str2) {
        ((MyProfilePresenter) getPresenter()).setNewPassword(str, str2, this.isUserFinal);
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.MyProfileView
    public void onErrorChangePassword(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.MyProfileView
    public void onSuccessChangePassword(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.a(getString(R.string.label_password_change_successful), getString(R.string.action_accept), getActivity(), false);
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public MyProfileModel createPresentationModel() {
        return new MyProfileModel();
    }
}
