package company.codeman.efectivale.navigations.home.cardmanagement;

import android.app.ProgressDialog;
import android.content.DialogInterface;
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
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.BlockCardResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementActivity extends BaseActivityMVP<CardManagementModel, CardManagementView, CardManagementPresenter> implements CardManagementView {
    private CardManagementFragment cardManagementFragment;
    private DataCards dataCards;

    @BindView
    ImageView ivReturnView;
    private ProgressDialog progressDialog;
    private int statusBlock;
    private DialogBuilder.SimpleAlertAction closeFragment = new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.b
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            CardManagementActivity.this.lambda$new$1(dialogInterface, i6);
        }
    };
    private DialogBuilder.SimpleAlertAction closeActivity = new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.c
        @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
        public final void OnAcept(DialogInterface dialogInterface, int i6) {
            CardManagementActivity.this.lambda$new$2(dialogInterface, i6);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initActivity$0(View view) {
        getOnBackPressedDispatcher().e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(DialogInterface dialogInterface, int i6) {
        onBackPressed();
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD", true);
        finish();
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected int getGradient() {
        return 0;
    }

    @Override // company.codeman.efectivale.base.BaseActivityMVP
    protected Fragment getInitialFragment() {
        CardManagementFragment cardManagementFragment = new CardManagementFragment();
        this.cardManagementFragment = cardManagementFragment;
        return cardManagementFragment;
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
        this.ivReturnView.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CardManagementActivity.this.lambda$initActivity$0(view);
            }
        });
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onBlockCardError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onBlockCardSuccess(BlockCardResponse blockCardResponse) {
        if (blockCardResponse.getCodeResponse() == 0) {
            DialogBuilder.b(blockCardResponse.getMessage(), getString(R.string.action_accept), this, false, this.closeActivity);
            this.cardManagementFragment.blockCard(this.statusBlock, this.dataCards.getCardType());
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(blockCardResponse.getCodeResponse()), blockCardResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onChangeNipError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onChangeNipSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.a(getString(R.string.label_request_balance_succes), getString(R.string.action_accept), this, false);
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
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

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRecoverNipError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRecoverNipSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.a(baseResponse.getMessage(), getString(R.string.action_accept), this, false);
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRequestAmountError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRequestAmountSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.b(getString(R.string.label_request_balance_succes), getString(R.string.action_accept), this, false, this.closeFragment);
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRequestCancellationError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onRequestCancellationSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.b(getString(R.string.label_request_balance_succes), getString(R.string.action_accept), this, false, this.closeActivity);
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onSetNipError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onSetNipSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.a(getString(R.string.label_request_balance_succes), getString(R.string.action_accept), this, false);
        } else {
            new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onUnasignCardError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), this, false);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementView
    public void onUnasignCardSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.b(getString(R.string.label_unasign_card_success), getString(R.string.action_accept), this, false, this.closeActivity);
            EfectivaleApplication.d().e().k("KEY_UNASSIGN_CARD", true);
            this.preferencesHelper.k("KEY_UNASSIGN_CARD", true);
            return;
        }
        new company.codeman.efectivale.utils.a(this, ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
    }

    @Override // io.appflate.droidmvp.DroidMVPActivity
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendCardBlockRequest(int i6) {
        this.statusBlock = i6;
        ((CardManagementPresenter) getPresenter()).blockCard(this.dataCards.getIdCard(), i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendChangeNipRequest(String str, String str2) {
        ((CardManagementPresenter) getPresenter()).changeNip(this.dataCards.getIdCard(), str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendRecoverNipRequest(String str) {
        ((CardManagementPresenter) getPresenter()).recoverNip(this.dataCards.getIdCard(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendRequestAmountRequest(double d6, String str) {
        ((CardManagementPresenter) getPresenter()).requestAmount(this.dataCards.getIdCard(), d6, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendRequestCancellationRequest(String str, int i6) {
        ((CardManagementPresenter) getPresenter()).requestCancellation(this.dataCards.getIdCard(), str, i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void sendRequestUnasignCard() {
        ((CardManagementPresenter) getPresenter()).unasignCard(this.dataCards.getIdCard());
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), this, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPActivity
    @NonNull
    public CardManagementModel createPresentationModel() {
        CardManagementModel cardManagementModel = CardManagementModel.getInstance();
        DataCards dataCards = (DataCards) getIntent().getParcelableExtra("ARG_DATA_CARD_MANAGEMENT");
        this.dataCards = dataCards;
        cardManagementModel.setDataCards(dataCards);
        return cardManagementModel;
    }
}
