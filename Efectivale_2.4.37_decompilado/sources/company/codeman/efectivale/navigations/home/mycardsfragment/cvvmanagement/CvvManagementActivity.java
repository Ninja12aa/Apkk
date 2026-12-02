package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.app.ProgressDialog;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CvvManagementActivity extends BaseActivityMVP<VerCvvViewModel, VerCvvView, VerCvvPresenter> implements VerCvvView {
    private VerCvvFragment VerCvvFragment;
    private DataCards dataCards;

    @BindView
    ImageView ivReturnView;
    private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.a
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CvvManagementActivity.this.lambda$new$0(view);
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
        VerCvvFragment verCvvFragment = new VerCvvFragment();
        this.VerCvvFragment = verCvvFragment;
        return verCvvFragment;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getLayout() {
        return R.layout.activity_base_back_container_toolbar;
    }

    public void hideKeyboard() {
        InputMethodManager inputMethodManager;
        View currentFocus = getCurrentFocus();
        if (currentFocus != null && (inputMethodManager = (InputMethodManager) getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.q, android.app.Activity
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onSesionExpirada(String str) {
        new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.INVALID_SESSION, str);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onValidateNipSuccess(VerCvvResponse verCvvResponse) {
        this.VerCvvFragment.onValidateNipSuccess(verCvvResponse);
        Log.e("PRUEBAS", "VerCvv onValidateNipSuccess Response Activity" + verCvvResponse);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerCvvError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerCvvSuccess(VerCvvApiResponse verCvvApiResponse) {
        this.VerCvvFragment.onVerCvvSuccess(verCvvApiResponse);
        Log.i("PRUEBAS", "VerCvv Response Activity" + verCvvApiResponse);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerifyCodError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerifyCodSuccess(VerCvvResponse verCvvResponse) {
        if (Integer.parseInt(verCvvResponse.getData().getCodigo()) != 2) {
            Log.i("PRUEBAS", "VerifyCod Response Activity" + verCvvResponse);
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendVerCvv(String str, int i6, int i7, int i8) {
        ((VerCvvPresenter) getPresenter()).verCvv(str, i6, i7, i8);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), this, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public VerCvvViewModel createPresentationModel() {
        VerCvvViewModel verCvvViewModel = VerCvvViewModel.getInstance();
        DataCards dataCards = verCvvViewModel.getDataCards();
        this.dataCards = dataCards;
        if (dataCards == null) {
            if (getIntent().getExtras() != null) {
                this.dataCards = (DataCards) getIntent().getExtras().getParcelable("ARG_DATA_CARD_MANAGEMENT");
            }
            if (this.dataCards == null) {
                this.dataCards = (DataCards) getIntent().getParcelableExtra("ARG_DATA_CARD_MANAGEMENT");
            }
            verCvvViewModel.setDataCards(this.dataCards);
        }
        return verCvvViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendVerCvv(String str, int i6, int i7, int i8, String str2) {
        ((VerCvvPresenter) getPresenter()).verCvv(str, i6, i7, i8, str2);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onValidateNipError(String str) {
    }
}
