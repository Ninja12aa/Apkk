package company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing;

import android.app.ProgressDialog;
import android.content.DialogInterface;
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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsBalanceFragment extends BaseFragmentMVP<AdministratorCardsModel, AdministratorCardsView, AdministratorCardsPresenter> implements AdministratorCardsView {

    @BindView
    EfectivaleButton btnAccept;

    @BindView
    EfectivaleButton btnCancel;
    private GetCards card;

    @BindView
    EfectivaleEditText etAssignment;

    @BindView
    ImageView imgCard;

    @BindView
    EfectivaleTextView lblCardNumber;

    @BindView
    LinearLayout llErrorAssignment;
    private ProgressDialog progressDialog;

    @BindView
    RelativeLayout rlAmount;

    @BindView
    RelativeLayout rlAssignment;

    @BindView
    TextInputLayout tilAssignment;

    @BindView
    EfectivaleTextView tvAmountDate;

    @BindView
    EfectivaleTextView tvCardBalance;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvReason;

    @BindView
    EfectivaleTextView tvRequest;

    @BindView
    EfectivaleTextView tvTitleManage;

    @BindView
    EfectivaleTextView tvUserName;
    private boolean isRequestBalance = false;
    private boolean isBalanceCanceled = false;
    private View.OnClickListener clickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.b
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AdministratorCardsBalanceFragment.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$new$0(View view) {
        int id = view.getId();
        if (id != R.id.btn_accept_amount) {
            if (id == R.id.btn_cancel_amount) {
                this.isBalanceCanceled = true;
                if (this.isRequestBalance) {
                    ((AdministratorCardsPresenter) getPresenter()).assignAmount(this.card.getRequestAmount().getIdRequestAmount(), this.card.getIdCard(), 2, "", 0.0d, this.isRequestBalance, this.card.getCardType(), this.card.getCardNumber());
                    return;
                } else {
                    getActivity().onBackPressed();
                    return;
                }
            }
            return;
        }
        if (validateForm()) {
            String trim = this.etAssignment.getText().toString().replace("$", "").trim();
            if (this.card.getRequestAmount() == null) {
                ((AdministratorCardsPresenter) getPresenter()).assignAmount(0, this.card.getIdCard(), 1, "", Double.parseDouble(trim), this.isRequestBalance, this.card.getCardType(), this.card.getCardNumber());
            } else {
                ((AdministratorCardsPresenter) getPresenter()).assignAmount(this.card.getRequestAmount().getIdRequestAmount(), this.card.getIdCard(), 1, "", Double.parseDouble(trim), this.isRequestBalance, this.card.getCardType(), this.card.getCardNumber());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAssignAmountSuccess$1(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
        getActivity().setResult(-1);
        getActivity().onBackPressed();
    }

    private void setCardImage(int i6) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 5) {
                        if (i6 != 7) {
                            if (i6 != 8) {
                                return;
                            }
                            this.imgCard.setImageResource(2131231042);
                            return;
                        }
                        this.imgCard.setImageResource(2131231034);
                        return;
                    }
                    this.imgCard.setImageResource(2131231051);
                    return;
                }
                this.imgCard.setImageResource(2131231060);
                return;
            }
            this.imgCard.setImageResource(2131231055);
            return;
        }
        this.imgCard.setImageResource(2131231041);
    }

    private boolean validateForm() {
        String trim = this.etAssignment.getText().toString().replace("$", "").trim();
        if (!this.etAssignment.getText().toString().isEmpty() && Float.parseFloat(trim) > 0.0f) {
            h.b(getActivity(), this.llErrorAssignment, this.tilAssignment, this.etAssignment);
            return true;
        }
        h.c(getActivity(), this.llErrorAssignment, this.tilAssignment, this.etAssignment);
        return false;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_administrator_balance;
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
        if (getArguments() != null) {
            GetCards getCards = (GetCards) getArguments().getSerializable("ARG_ITEM");
            this.card = getCards;
            this.tvUserName.setText(getCards.getName());
            this.tvCardBalance.setText(String.format(getString(R.string.format_card_balance), Float.valueOf(this.card.getBalance())));
            setCardImage(this.card.getCardType());
            if (this.card.getCardType() == 8) {
                this.tvCardNumber.setText("Número de efectitag");
                this.lblCardNumber.setText(this.card.getMaskCardTag());
            } else {
                this.lblCardNumber.setText(this.card.getCardNumber() + "");
                this.tvCardNumber.setText("Número de tarjeta");
            }
            if (this.card.getRequestAmount() != null) {
                this.rlAmount.setVisibility(0);
                this.isRequestBalance = true;
                String format = String.format(getString(R.string.format_card_balance), Float.valueOf(this.card.getRequestAmount().getAmount()));
                this.tvReason.setText(this.card.getRequestAmount().getComment());
                this.tvRequest.setText(format);
                this.etAssignment.setText(format);
                this.btnCancel.setText(getText(R.string.action_reject));
                if (this.card.getRequestAmount().getDate() != null) {
                    this.tvAmountDate.setText(b5.a.c(this.card.getRequestAmount().getDate()));
                }
            }
        }
        this.tvTitleManage.setText(getString(R.string.label_balance_management));
        this.btnAccept.setOnClickListener(this.clickListener);
        this.btnCancel.setOnClickListener(this.clickListener);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountSuccess(BaseResponse baseResponse) {
        String string;
        if (baseResponse.getCodeResponse() == 0) {
            if (this.isBalanceCanceled) {
                string = getString(R.string.dialog_deny_balance);
                this.isBalanceCanceled = false;
            } else {
                string = getString(R.string.dialog_asing_balance_success);
            }
            DialogBuilder.b(string, getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing.c
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i6) {
                    AdministratorCardsBalanceFragment.this.lambda$onAssignAmountSuccess$1(dialogInterface, i6);
                }
            });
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
    public void onRefundAmountError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountSuccess(BaseResponse baseResponse) {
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
