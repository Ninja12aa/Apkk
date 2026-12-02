package company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.SearchCardResponse;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardRefundBalanceFragment extends BaseFragmentMVP<AdministratorCardsModel, AdministratorCardsView, AdministratorCardsPresenter> implements AdministratorCardsView {
    private int actionType;

    @BindView
    EfectivaleButton btnAcceptAmountBalance;

    @BindView
    EfectivaleButton btnAcceptAmountRefund;

    @BindView
    EfectivaleButton btnCancelAmountBalance;

    @BindView
    EfectivaleButton btnCancelAmountRefund;
    private GetCards card;
    private DecimalFormat decimalFormat;

    @BindView
    EfectivaleEditText etAmountAssgimentBalance;

    @BindView
    EfectivaleEditText etAmountAssigmentRefund;

    @BindView
    ImageView imgCardRefund;

    @BindView
    ImageView ivCardStatusRefund;

    @BindView
    EfectivaleTextView lblCardNumberRefund;

    @BindView
    EfectivaleTextView lblCardStatus;

    @BindView
    LinearLayout llCardManageBalance;

    @BindView
    LinearLayout llCardManageRefund;

    @BindView
    LinearLayout llErrorAssigmentBalance;

    @BindView
    LinearLayout llErrorAssigmentRefund;
    private ProgressDialog progressDialog;

    @BindView
    RelativeLayout rlCardOptionsBalance;

    @BindView
    RelativeLayout rlCardOptionsRefund;

    @BindView
    TextInputLayout tilAmountAssigmentBalance;

    @BindView
    TextInputLayout tilAmountAssigmentRefund;

    @BindView
    EfectivaleTextView tvCardBalanceRefund;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvClientNameRefund;

    @BindView
    EfectivaleTextView tvPlatesNumber;
    private DialogBuilder.AlertAction assignAmountAlertAction = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.CardRefundBalanceFragment.1
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((AdministratorCardsPresenter) CardRefundBalanceFragment.this.getPresenter()).assignAmount(0, CardRefundBalanceFragment.this.card.getIdCard(), CardRefundBalanceFragment.this.card.getStatus(), "", Double.parseDouble(CardRefundBalanceFragment.this.etAmountAssgimentBalance.getText().toString().replace("$", "").trim()), true, CardRefundBalanceFragment.this.card.getCardType(), CardRefundBalanceFragment.this.card.getCardNumber());
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
        }
    };
    private DialogBuilder.AlertAction refundAmountAlertAction = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.CardRefundBalanceFragment.2
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((AdministratorCardsPresenter) CardRefundBalanceFragment.this.getPresenter()).refundAmount(CardRefundBalanceFragment.this.card.getCardType(), CardRefundBalanceFragment.this.card.getIdCard(), Double.parseDouble(CardRefundBalanceFragment.this.etAmountAssigmentRefund.getText().toString().replace("$", "").trim()));
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
        }
    };
    private View.OnClickListener clickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.c
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CardRefundBalanceFragment.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        switch (view.getId()) {
            case R.id.btn_accept_amount_balance /* 2131361908 */:
                if (validateForm()) {
                    DialogBuilder.g(String.format(getString(R.string.assign_amount_question_format), String.format("$%s", this.decimalFormat.format(Double.parseDouble(this.etAmountAssgimentBalance.getText().toString().replace("$", "").trim())))), getString(R.string.action_accept), getString(R.string.action_cancel), getActivity(), false, this.assignAmountAlertAction);
                    return;
                }
                return;
            case R.id.btn_accept_amount_refund /* 2131361909 */:
                if (validateForm()) {
                    DialogBuilder.g(String.format(getString(R.string.refund_amount_question_format), String.format("$%s", this.decimalFormat.format(Double.parseDouble(this.etAmountAssigmentRefund.getText().toString().replace("$", "").trim())))), getString(R.string.action_accept), getString(R.string.action_cancel), getActivity(), false, this.refundAmountAlertAction);
                    return;
                }
                return;
            case R.id.btn_cancel_amount_balance /* 2131361926 */:
                getActivity().onBackPressed();
                return;
            case R.id.btn_cancel_amount_refund /* 2131361927 */:
                getActivity().onBackPressed();
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAssignAmountSuccess$1(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRefundAmountSuccess$2(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
        getActivity().onBackPressed();
    }

    private void setCardImage(int i6) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 7) {
                    if (i6 != 8) {
                        return;
                    }
                    this.imgCardRefund.setImageResource(2131231044);
                    return;
                }
                this.imgCardRefund.setImageResource(2131231036);
                return;
            }
            this.imgCardRefund.setImageResource(2131231055);
            return;
        }
        this.imgCardRefund.setImageResource(2131231041);
    }

    private void setCardStatus(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.lblCardStatus.setText("INACTIVA");
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.ivCardStatusRefund.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            return;
        }
        this.lblCardStatus.setText("ACTIVA");
        this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
        this.ivCardStatusRefund.setImageDrawable(this.context.getResources().getDrawable(2131231006));
    }

    private void setCardStatusTagPlus(int i6, int i7) {
        if (i7 == 4) {
            this.lblCardStatus.setText("BLOQUEADO");
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.ivCardStatusRefund.setImageDrawable(this.context.getResources().getDrawable(2131231011));
        } else if (i6 == 1) {
            this.lblCardStatus.setText("ACTIVO");
            this.ivCardStatusRefund.setImageDrawable(this.context.getResources().getDrawable(2131231006));
        } else if (i6 == 2) {
            this.lblCardStatus.setText("INACTIVO");
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.ivCardStatusRefund.setImageDrawable(this.context.getResources().getDrawable(2131231011));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean validateForm() {
        int i6 = this.actionType;
        if (i6 != 1) {
            if (i6 != 2) {
                return true;
            }
            Double valueOf = Double.valueOf(0.0d);
            if (((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getAccountBalance() != null) {
                valueOf = ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getAccountBalance();
            }
            String obj = this.etAmountAssgimentBalance.getText().toString();
            if (!this.etAmountAssgimentBalance.getText().toString().isEmpty() && Float.parseFloat(obj) > 0.0f && Double.parseDouble(obj) <= valueOf.doubleValue()) {
                h.b(getActivity(), this.llErrorAssigmentBalance, this.tilAmountAssigmentBalance, this.etAmountAssgimentBalance);
                return true;
            }
            h.c(getActivity(), this.llErrorAssigmentBalance, this.tilAmountAssigmentBalance, this.etAmountAssgimentBalance);
            return false;
        }
        String obj2 = this.etAmountAssigmentRefund.getText().toString();
        if (!this.etAmountAssigmentRefund.getText().toString().isEmpty() && Float.parseFloat(obj2) > 0.0f && Double.parseDouble(obj2) <= this.card.getBalance()) {
            h.b(getActivity(), this.llErrorAssigmentRefund, this.tilAmountAssigmentRefund, this.etAmountAssigmentRefund);
            return true;
        }
        h.c(getActivity(), this.llErrorAssigmentRefund, this.tilAmountAssigmentRefund, this.etAmountAssigmentRefund);
        return false;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_refund_balance;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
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
        this.decimalFormat = new DecimalFormat("###,###,##0.00");
        if (getArguments() != null) {
            GetCards getCards = (GetCards) getArguments().getParcelable("ARG_ITEM");
            this.card = getCards;
            this.tvClientNameRefund.setText(getCards.getName());
            this.tvCardBalanceRefund.setText(String.format(getString(R.string.format_card_balance), Float.valueOf(this.card.getBalance())));
            this.tvPlatesNumber.setText(this.card.getPlacas());
            setCardImage(this.card.getCardType());
            setCardStatus(this.card.getStatus());
            if (this.card.getCardType() == 8) {
                this.tvCardNumber.setText("Número de efectitag");
                setCardStatusTagPlus(this.card.getStatus(), this.card.getStatusBlock());
                this.lblCardNumberRefund.setText(this.card.getMaskCardTag());
            } else {
                this.tvCardNumber.setText("Número de tarjeta");
                this.lblCardNumberRefund.setText(this.card.getIdCard() + "");
            }
            this.actionType = getArguments().getInt("actionType");
            int i6 = getArguments().getInt("actionType");
            if (i6 != 1) {
                if (i6 == 2) {
                    this.rlCardOptionsRefund.setVisibility(8);
                    this.rlCardOptionsBalance.setVisibility(0);
                    this.llCardManageRefund.setVisibility(4);
                    this.llCardManageBalance.setVisibility(0);
                }
            } else {
                this.rlCardOptionsRefund.setVisibility(0);
                this.rlCardOptionsBalance.setVisibility(8);
                this.llCardManageRefund.setVisibility(0);
                this.llCardManageBalance.setVisibility(4);
            }
        }
        this.btnAcceptAmountBalance.setOnClickListener(this.clickListener);
        this.btnAcceptAmountRefund.setOnClickListener(this.clickListener);
        this.btnCancelAmountBalance.setOnClickListener(this.clickListener);
        this.btnCancelAmountRefund.setOnClickListener(this.clickListener);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().assignAmount(Double.valueOf(Double.parseDouble(this.etAmountAssgimentBalance.getText().toString().replace("$", "").trim())));
            DialogBuilder.b(getString(R.string.dialog_asing_balance_success), getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.b
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i6) {
                    CardRefundBalanceFragment.this.lambda$onAssignAmountSuccess$1(dialogInterface, i6);
                }
            });
            getActivity().setResult(-1);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().refundAmount(Double.valueOf(Double.parseDouble(this.etAmountAssigmentRefund.getText().toString().replace("$", "").trim())));
            DialogBuilder.b(getString(R.string.dialog_refund_amount_success), getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.a
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i6) {
                    CardRefundBalanceFragment.this.lambda$onRefundAmountSuccess$2(dialogInterface, i6);
                }
            });
            getActivity().setResult(-1);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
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
    public AdministratorCardsModel createPresentationModel() {
        return AdministratorCardsModel.getInstance();
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onErrorGetCards(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetParametersError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetParametersSuccess(GetParametersResponse getParametersResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onResetNipError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onResetNipSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSearchCardError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSearchCardSuccess(SearchCardResponse searchCardResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSuccessGetCards(GetCardsResponse getCardsResponse) {
    }
}
