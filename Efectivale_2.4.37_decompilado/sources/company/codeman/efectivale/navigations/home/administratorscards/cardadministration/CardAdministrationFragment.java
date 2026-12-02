package company.codeman.efectivale.navigations.home.administratorscards.cardadministration;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseActivityMVP;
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
import company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance.CardRefundBalanceFragment;
import company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment;
import company.codeman.efectivale.navigations.home.administratorscards.lasttransactions.LastTransactionsFragment;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardAdministrationFragment extends BaseFragmentMVP<AdministratorCardsModel, AdministratorCardsView, AdministratorCardsPresenter> implements AdministratorCardsView {

    @BindView
    RelativeLayout btnAssignBalance;

    @BindView
    RelativeLayout btnCardBlock;

    @BindView
    RelativeLayout btnCardChangeParameters;

    @BindView
    RelativeLayout btnCardRestoreNip;

    @BindView
    RelativeLayout btnLastTransactions;

    @BindView
    RelativeLayout btnRefundBalance;

    @BindView
    ImageView imgCard;

    @BindView
    ImageView ivStatusCardAdministration;

    @BindView
    EfectivaleTextView lblCardNumberAdministration;

    @BindView
    EfectivaleTextView lblCardStatus;
    private ProgressDialog progressDialog;
    private int statusBlock;

    @BindView
    EfectivaleTextView tvCardBalanceAdministration;

    @BindView
    EfectivaleTextView tvCardBlockAdministration;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvClientNameAdministration;

    @BindView
    EfectivaleTextView tvPlatesNumber;
    private DialogBuilder.AlertAction blockCard = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationFragment.1
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            GetCards itemSelected = ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).getPresentationModel().getItemSelected();
            ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).changeCardStatus(itemSelected.getCardType(), itemSelected.getIdCard(), CardAdministrationFragment.this.statusBlock, ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).getPresentationModel().getItemSelected().getCliente(), ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).getPresentationModel().getItemSelected().getConsignatario());
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
        }
    };
    private DialogBuilder.AlertAction resetNip = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationFragment.2
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
        }
    };
    private final View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationFragment.3
        @Override // android.view.View.OnClickListener
        @SuppressLint({"ResourceAsColor"})
        public void onClick(View view) {
            boolean z6;
            boolean z7;
            GetCards itemSelected = ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).getPresentationModel().getItemSelected();
            if (itemSelected == null) {
                Log.e("CardAdmin", "Intento de clic sin tarjeta seleccionada");
                return;
            }
            int id = view.getId();
            if (itemSelected.getCardType() == 8) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (itemSelected.getStatusSuspe() == 5) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (z6 && z7 && id != R.id.rl_card_transactions) {
                DialogBuilder.a("Efectitag suspendido por falta de pago, no puede continuar con la acción", "Aceptar", CardAdministrationFragment.this.getContext(), false);
                return;
            }
            if (id == R.id.rl_assign_balance) {
                CardAdministrationFragment.this.navigateToRefundBalance(itemSelected, 2);
                return;
            }
            if (id == R.id.rl_refund_balance) {
                CardAdministrationFragment.this.navigateToRefundBalance(itemSelected, 1);
                return;
            }
            if (id == R.id.rl_card_block) {
                CardAdministrationFragment.this.handleCardBlock(itemSelected, z6);
                return;
            }
            if (id == R.id.rl_card_restore_nip) {
                DialogBuilder.g(CardAdministrationFragment.this.getString(R.string.dialog_reset_nip), CardAdministrationFragment.this.getString(R.string.action_accept), CardAdministrationFragment.this.getString(R.string.action_cancel), CardAdministrationFragment.this.getActivity(), false, CardAdministrationFragment.this.resetNip);
                return;
            }
            if (id == R.id.rl_card_change_parameters) {
                ((AdministratorCardsPresenter) CardAdministrationFragment.this.getPresenter()).getParameters(String.valueOf(itemSelected.getCardType()), String.valueOf(itemSelected.getIdCard()));
                return;
            }
            if (id == R.id.rl_card_transactions) {
                LastTransactionsFragment lastTransactionsFragment = new LastTransactionsFragment();
                Bundle bundle = new Bundle();
                bundle.putParcelable("ARG_ITEM", itemSelected);
                lastTransactionsFragment.setArguments(bundle);
                ((BaseActivityMVP) ((BaseFragmentMVP) CardAdministrationFragment.this).context).startNextFragment(lastTransactionsFragment);
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCardBlock(GetCards getCards, boolean z6) {
        String string;
        if (z6) {
            if (getCards.getStatusBlock() == 4) {
                this.statusBlock = 4;
                string = getString(R.string.label_question_disblock_tag);
            } else if (getCards.getStatus() == 2) {
                this.statusBlock = 1;
                string = getString(R.string.label_question_disblock_tag);
            } else {
                string = getString(R.string.label_question_block_tag);
                this.statusBlock = 2;
            }
        } else if (getCards.getStatus() == 2) {
            this.statusBlock = 1;
            string = getString(R.string.label_question_disblock_card);
        } else {
            string = getString(R.string.label_question_block_card);
            this.statusBlock = 2;
        }
        DialogBuilder.g(string, getString(R.string.action_accept), getString(R.string.action_cancel), getActivity(), false, this.blockCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$onChangeCardStatusSuccess$0(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
        if (((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType() == 8 && this.statusBlock == 4) {
            setCardStatus(((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatus(), ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType());
            setCardStatusTagPlus(((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatus(), 0, ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatusSuspe(), ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType());
        } else {
            setCardStatus(this.statusBlock, ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType());
            setCardStatusTagPlus(this.statusBlock, ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatusBlock(), ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatusSuspe(), ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onResetNipSuccess$1(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void navigateToRefundBalance(GetCards getCards, int i6) {
        CardRefundBalanceFragment cardRefundBalanceFragment = new CardRefundBalanceFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("actionType", i6);
        bundle.putParcelable("ARG_ITEM", getCards);
        cardRefundBalanceFragment.setArguments(bundle);
        ((BaseActivityMVP) this.context).startNextFragment(cardRefundBalanceFragment);
    }

    private void setCardImage(int i6) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 7) {
                    if (i6 != 8) {
                        return;
                    }
                    this.imgCard.setImageResource(2131231044);
                    return;
                }
                this.imgCard.setImageResource(2131231036);
                return;
            }
            this.imgCard.setImageResource(2131231055);
            return;
        }
        this.imgCard.setImageResource(2131231041);
    }

    private void setCardStatus(int i6, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.tvCardBlockAdministration.setText(getString(R.string.label_card_unlock));
            this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i7 == 8) {
                this.lblCardStatus.setText("INACTIVO");
                this.tvCardBlockAdministration.setText(getString(R.string.label_tag_on));
                return;
            } else {
                this.lblCardStatus.setText("INACTIVA");
                return;
            }
        }
        this.tvCardBlockAdministration.setText(getString(R.string.label_card_block));
        this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231006));
        this.lblCardStatus.setVisibility(0);
        this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
        if (i7 == 8) {
            this.lblCardStatus.setText("ACTIVO");
            this.tvCardBlockAdministration.setText(getString(R.string.label_tag_off));
        } else {
            this.lblCardStatus.setText("ACTIVA");
        }
    }

    private void setCardStatusTagPlus(int i6, int i7, int i8, int i9) {
        if (i8 == 5) {
            this.tvCardBlockAdministration.setText(getString(R.string.label_tag_on));
            this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setText("SUSPENDIDO");
            return;
        }
        if (i7 == 4) {
            this.tvCardBlockAdministration.setText("Desbloquear efectitag");
            this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i9 == 8) {
                this.lblCardStatus.setText("BLOQUEADO");
                return;
            } else {
                this.lblCardStatus.setText("BLOQUEADA");
                return;
            }
        }
        if (i6 == 1) {
            this.tvCardBlockAdministration.setText(getString(R.string.label_card_block));
            this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231006));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
            if (i9 == 8) {
                this.lblCardStatus.setText("ACTIVO");
                this.tvCardBlockAdministration.setText(getString(R.string.label_tag_off));
                return;
            } else {
                this.lblCardStatus.setText("ACTIVA");
                return;
            }
        }
        if (i6 == 2) {
            this.tvCardBlockAdministration.setText(getString(R.string.label_card_unlock));
            this.ivStatusCardAdministration.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i9 == 8) {
                this.lblCardStatus.setText("INACTIVO");
                this.tvCardBlockAdministration.setText(getString(R.string.label_tag_on));
            } else {
                this.lblCardStatus.setText("INACTIVA");
            }
        }
    }

    private void updateCardData(GetCards getCards) {
        this.tvClientNameAdministration.setText(getCards.getName());
        if (getCards.getCardType() == 8) {
            this.lblCardNumberAdministration.setText(getCards.getMaskCardTag());
            this.tvCardNumber.setText("Número de efectitag");
        } else {
            this.tvCardNumber.setText("Número de tarjeta");
            this.lblCardNumberAdministration.setText(getCards.getIdCard() + "");
        }
        this.tvCardBalanceAdministration.setText(String.format(getString(R.string.format_card_balance), Float.valueOf(getCards.getBalance())));
        this.tvPlatesNumber.setText(getCards.getPlacas());
        setCardImage(getCards.getCardType());
        setCardStatus(getCards.getStatus(), getCards.getCardType());
        setCardStatusTagPlus(getCards.getStatus(), getCards.getStatusBlock(), getCards.getStatusSuspe(), getCards.getCardType());
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.card_administration_fragment;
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
            updateCardData((GetCards) getArguments().getParcelable("ARG_ITEM"));
        }
        this.btnAssignBalance.setOnClickListener(this.onClickListener);
        this.btnCardBlock.setOnClickListener(this.onClickListener);
        this.btnRefundBalance.setOnClickListener(this.onClickListener);
        this.btnCardRestoreNip.setOnClickListener(this.onClickListener);
        this.btnLastTransactions.setOnClickListener(this.onClickListener);
        this.btnCardChangeParameters.setOnClickListener(this.onClickListener);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            String string = getString(R.string.dialog_change_card_status_success);
            if (((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getCardType() == 8 && this.statusBlock == 4) {
                ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().setStatus(((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().getStatus());
                ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().setStatusBlock(0);
            } else {
                ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected().setStatus(this.statusBlock);
            }
            DialogBuilder.b(string, getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardadministration.c
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i6) {
                    CardAdministrationFragment.this.lambda$onChangeCardStatusSuccess$0(dialogInterface, i6);
                }
            });
            getActivity().setResult(-1);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetParametersError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetParametersSuccess(GetParametersResponse getParametersResponse) {
        GetCards itemSelected = ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected();
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_ITEM", itemSelected);
        bundle.putParcelable("ARG_CARD_PARAMETERS", getParametersResponse);
        ChangeCardParametersFragment changeCardParametersFragment = new ChangeCardParametersFragment();
        changeCardParametersFragment.setArguments(bundle);
        ((BaseActivityMVP) this.context).startNextFragment(changeCardParametersFragment);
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
    public void onResetNipError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onResetNipSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            DialogBuilder.b(getString(R.string.dialog_reset_nip_success), getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.cardadministration.b
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i6) {
                    CardAdministrationFragment.this.lambda$onResetNipSuccess$1(dialogInterface, i6);
                }
            });
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        GetCards itemSelected = ((AdministratorCardsPresenter) getPresenter()).getPresentationModel().getItemSelected();
        if (itemSelected != null) {
            updateCardData(itemSelected);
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
    public void onAssignAmountError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onErrorGetCards(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountSuccess(BaseResponse baseResponse) {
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
