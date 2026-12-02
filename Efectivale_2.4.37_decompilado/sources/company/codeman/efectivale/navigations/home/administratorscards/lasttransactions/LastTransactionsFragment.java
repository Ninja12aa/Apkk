package company.codeman.efectivale.navigations.home.administratorscards.lasttransactions;

import android.app.ProgressDialog;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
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
import company.codeman.efectivale.navigations.home.administratorscards.adapter.RVAdapterDataLastTransactions;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import company.codeman.efectivale.utils.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LastTransactionsFragment extends BaseFragmentMVP<AdministratorCardsModel, AdministratorCardsView, AdministratorCardsPresenter> implements AdministratorCardsView {
    RVAdapterDataLastTransactions adapter;
    GetCards card;

    @BindView
    ImageView imgCardTransactions;

    @BindView
    ImageView ivStatusCardTransactions;

    @BindView
    EfectivaleTextView lblCardNumberTransactions;

    @BindView
    EfectivaleTextView lblCardStatus;
    private ProgressDialog progressDialog;

    @BindView
    RelativeLayout rlCardLastTransactions;

    @BindView
    RelativeLayout rlLastMovementsEmpty;

    @BindView
    RelativeLayout rlLastMovementsFill;

    @BindView
    RecyclerView rvLastTransactions;
    private List<DataTransactionsCard> transactions;

    @BindView
    EfectivaleTextView tvCardBalanceTransactions;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvCleintNameTransactions;

    @BindView
    EfectivaleTextView tvPlatesNumber;

    private void setCardImage(int i6) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 7) {
                    if (i6 != 8) {
                        return;
                    }
                    this.imgCardTransactions.setImageResource(2131231044);
                    return;
                }
                this.imgCardTransactions.setImageResource(2131231036);
                return;
            }
            this.imgCardTransactions.setImageResource(2131231055);
            return;
        }
        this.imgCardTransactions.setImageResource(2131231041);
    }

    private void setCardStatus(int i6, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i7 == 8) {
                this.lblCardStatus.setText("INACTIVO");
                return;
            } else {
                this.lblCardStatus.setText("INACTIVA");
                return;
            }
        }
        this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231006));
        this.lblCardStatus.setVisibility(0);
        this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
        if (i7 == 8) {
            this.lblCardStatus.setText("ACTIVO");
        } else {
            this.lblCardStatus.setText("ACTIVA");
        }
    }

    private void setCardStatusTagPlus(int i6, int i7, int i8, int i9) {
        if (i8 == 5) {
            this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setText("SUSPENDIDO");
            return;
        }
        if (i7 == 4) {
            this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231011));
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
            this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231006));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
            if (i9 == 8) {
                this.lblCardStatus.setText("ACTIVO");
                return;
            } else {
                this.lblCardStatus.setText("ACTIVA");
                return;
            }
        }
        if (i6 == 2) {
            this.ivStatusCardTransactions.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i9 == 8) {
                this.lblCardStatus.setText("INACTIVO");
            } else {
                this.lblCardStatus.setText("INACTIVA");
            }
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_last_transactions;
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
    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.rlLastMovementsFill.setVisibility(8);
        this.rlLastMovementsEmpty.setVisibility(0);
        this.adapter = new RVAdapterDataLastTransactions(getActivity(), new ArrayList());
        this.rvLastTransactions.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.rvLastTransactions.setNestedScrollingEnabled(true);
        this.rvLastTransactions.setHasFixedSize(false);
        this.rvLastTransactions.setAdapter(this.adapter);
        if (getArguments() != null) {
            GetCards getCards = (GetCards) getArguments().getParcelable("ARG_ITEM");
            this.card = getCards;
            if (getCards != null) {
                this.tvCleintNameTransactions.setText(getCards.getName());
                this.tvCardBalanceTransactions.setText(String.format(getString(R.string.format_card_balance), Float.valueOf(this.card.getBalance())));
                this.tvPlatesNumber.setText(this.card.getPlacas());
                setCardImage(this.card.getCardType());
                setCardStatus(this.card.getStatus(), this.card.getCardType());
                setCardStatusTagPlus(this.card.getStatus(), this.card.getStatusBlock(), this.card.getStatusSuspe(), this.card.getCardType());
                if (this.card.getCardType() == 8) {
                    this.tvCardNumber.setText("Número de efectitag");
                    this.lblCardNumberTransactions.setText(this.card.getMaskCardTag());
                } else {
                    this.tvCardNumber.setText("Número de tarjeta");
                    this.lblCardNumberTransactions.setText(this.card.getIdCard() + "");
                }
                ((AdministratorCardsPresenter) getPresenter()).getLastTransactions(String.valueOf(this.card.getCardType()), String.valueOf(this.card.getIdCard()));
                return;
            }
            Log.e("LastTransactions", "Objeto card llegó nulo");
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        }
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
        this.rlLastMovementsEmpty.setVisibility(0);
        this.rlLastMovementsFill.setVisibility(8);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse) {
        if (lastTransactionsResponse.getCodeResponse() == 0) {
            Log.e("PRUEBAS", "Ya casi lo logramos patricio");
            if (lastTransactionsResponse.getData().getTransactions().size() > 0) {
                this.rlLastMovementsFill.setVisibility(0);
                this.rlLastMovementsEmpty.setVisibility(8);
                this.transactions = new ArrayList();
                this.transactions = lastTransactionsResponse.getData().getTransactions();
                Log.e("PRUEBAS", "Lo hicimos Patricio, salvamos la ciudad" + this.transactions);
                this.adapter.update(this.transactions);
                return;
            }
            this.rlLastMovementsEmpty.setVisibility(0);
            this.rlLastMovementsFill.setVisibility(8);
            Log.e("PRUEBAS", "No pudimos salvar la ciudad, pero te juro que la vengaremos");
            return;
        }
        new a(getActivity(), ErrorResponseEnum.getErrorType(lastTransactionsResponse.getCodeResponse()), lastTransactionsResponse.getMessage());
        this.rlLastMovementsEmpty.setVisibility(0);
        this.rlLastMovementsFill.setVisibility(8);
        Log.e("PRUEBAS", "Perdon señor, usted confio en mi y le falle...");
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
        return new AdministratorCardsModel();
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
    public void onChangeCardStatusError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onErrorGetCards(String str) {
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
