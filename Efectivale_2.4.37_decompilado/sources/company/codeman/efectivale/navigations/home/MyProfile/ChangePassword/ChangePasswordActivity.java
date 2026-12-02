package company.codeman.efectivale.navigations.home.MyProfile.ChangePassword;

import android.app.ProgressDialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangePasswordActivity extends BaseActivityMVP<ChangePasswordModel, ChangePasswordView, ChangePasswordPresenter> implements ChangePasswordView {
    private ChangePasswordFragment ChangePasswordFragment;

    @BindView
    ImageView ivReturnView;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChangePasswordActivity.this.lambda$new$0(view);
        }
    };
    private ProgressDialog progressDialog;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        if (view.getId() != R.id.back_arrow) {
            return;
        }
        onBackPressed();
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        ChangePasswordFragment changePasswordFragment = new ChangePasswordFragment();
        this.ChangePasswordFragment = changePasswordFragment;
        return changePasswordFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseActivityMVP
    public void initActivity(Bundle bundle) {
        super.initActivity(bundle);
        this.ivReturnView.setOnClickListener(this.onClickListener);
    }

    @Override // androidx.appcompat.app.b, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        onBackPressed();
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordView
    public void onErrorChangePassword(String str) {
        this.ChangePasswordFragment.onErrorChangePassword(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.q, android.app.Activity
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.MyProfile.ChangePassword.ChangePasswordView
    public void onSuccessChangePassword(BaseResponse baseResponse) {
        this.ChangePasswordFragment.onSuccessChangePassword(baseResponse);
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), this, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public ChangePasswordModel createPresentationModel() {
        return new ChangePasswordModel();
    }
}
