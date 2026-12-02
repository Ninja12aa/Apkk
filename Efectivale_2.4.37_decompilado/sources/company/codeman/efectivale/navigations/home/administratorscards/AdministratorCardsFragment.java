package company.codeman.efectivale.navigations.home.administratorscards;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.navigations.access.AccessActivity;
import company.codeman.efectivale.navigations.home.HomeActivity;
import company.codeman.efectivale.navigations.home.administratorscards.adapter.RVAdapterDataCardManagement;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import company.codeman.efectivale.navigations.home.administratorscards.beans.OnItemClick;
import company.codeman.efectivale.navigations.home.administratorscards.beans.OnLoadMoreListener;
import company.codeman.efectivale.navigations.home.administratorscards.cardadministration.CardAdministrationActivity;
import company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsFragment extends BaseFragmentMVP<AdministratorCardsModel, HomeAdminView, HomeAdminPresenter> implements HomeAdminView, OnItemClick, OnLoadMoreListener {
    private static final int ACTIVITY_RESULT_MANAGMENT_CARD = 100;
    private RVAdapterDataCardManagement adapter;

    @BindView
    ImageView ivImageFilter;

    @BindView
    ImageView ivTypeCardBalance;

    @BindView
    LinearLayout llBalancePurse;

    @BindView
    LinearLayout llEmptyDataFilter;
    private ProgressDialog progressDialog;

    @BindView
    ProgressBar progressWheel;

    @BindView
    RecyclerView rvCardManagement;

    @BindView
    SwipeRefreshLayout swipeRefreshLayout;

    @BindView
    EfectivaleTextView tvBalance;

    @BindView
    EfectivaleTextView tvMessageFilter;
    private boolean isLoadingMore = false;
    private SwipeRefreshLayout.OnRefreshListener onRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.a
        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public final void a() {
            AdministratorCardsFragment.this.lambda$new$0();
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    private List<GetCards> filter(List<GetCards> list) {
        Observable filter;
        int cartTypeSelected = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected();
        int filterSelected = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getFilterSelected();
        if (cartTypeSelected == 2 && filterSelected != 3) {
            if (filterSelected == 1 || filterSelected == 2 || filterSelected == 4 || filterSelected == 5 || filterSelected == 6) {
                Observable fromIterable = Observable.fromIterable(list);
                if (filterSelected != 1) {
                    if (filterSelected != 2) {
                        if (filterSelected != 4) {
                            if (filterSelected != 5) {
                                if (filterSelected == 6) {
                                    filter = fromIterable.filter(new Predicate() { // from class: company.codeman.efectivale.navigations.home.administratorscards.g
                                        @Override // io.reactivex.functions.Predicate
                                        public final boolean test(Object obj) {
                                            return AdministratorCardsFragment.o((GetCards) obj);
                                        }
                                    });
                                } else {
                                    return list;
                                }
                            } else {
                                filter = fromIterable.filter(new Predicate() { // from class: company.codeman.efectivale.navigations.home.administratorscards.f
                                    @Override // io.reactivex.functions.Predicate
                                    public final boolean test(Object obj) {
                                        return AdministratorCardsFragment.n((GetCards) obj);
                                    }
                                });
                            }
                        } else {
                            filter = fromIterable.filter(new Predicate() { // from class: company.codeman.efectivale.navigations.home.administratorscards.e
                                @Override // io.reactivex.functions.Predicate
                                public final boolean test(Object obj) {
                                    return AdministratorCardsFragment.r((GetCards) obj);
                                }
                            });
                        }
                    } else {
                        filter = fromIterable.filter(new Predicate() { // from class: company.codeman.efectivale.navigations.home.administratorscards.d
                            @Override // io.reactivex.functions.Predicate
                            public final boolean test(Object obj) {
                                return AdministratorCardsFragment.m((GetCards) obj);
                            }
                        });
                    }
                } else {
                    filter = fromIterable.filter(new Predicate() { // from class: company.codeman.efectivale.navigations.home.administratorscards.c
                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Object obj) {
                            return AdministratorCardsFragment.q((GetCards) obj);
                        }
                    });
                }
                return (List) filter.toList().blockingGet();
            }
            return list;
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        refresh(true);
    }

    public static /* synthetic */ boolean m(GetCards getCards) {
        if (getCards.getRequestAmount() == null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean n(GetCards getCards) {
        if (getCards.getCardType() == 7) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean o(GetCards getCards) {
        if (getCards.getCardType() == 8) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean q(GetCards getCards) {
        if (getCards.getRequestAmount() != null) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean r(GetCards getCards) {
        if (getCards.getCardType() == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void refresh(boolean z6) {
        this.isLoadingMore = false;
        if (((HomeAdminPresenter) getPresenter()).getPresentationModel().getQuerySearch().isEmpty()) {
            ((HomeAdminPresenter) getPresenter()).getPresentationModel().setPage(1);
            ((HomeAdminPresenter) getPresenter()).getCards(z6);
        } else {
            ((HomeAdminPresenter) getPresenter()).searchCard();
        }
    }

    private void setViewDataError(int i6) {
        this.llEmptyDataFilter.setVisibility(0);
        this.rvCardManagement.setVisibility(8);
        this.swipeRefreshLayout.setVisibility(8);
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                this.tvMessageFilter.setText(getString(R.string.error_empty_cards_assign_balance));
                this.ivImageFilter.setBackgroundResource(2131230923);
                return;
            }
            this.tvMessageFilter.setText(getString(R.string.error_empty_cards_balance_request));
            this.ivImageFilter.setBackgroundResource(2131231129);
            return;
        }
        this.tvMessageFilter.setText(getString(R.string.error_empty_card_management));
        this.ivImageFilter.setBackgroundResource(2131230943);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updateHeaderImage() {
        if (this.ivTypeCardBalance == null) {
            return;
        }
        int cartTypeSelected = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected();
        List<GetCards> getDataCardsList = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList();
        if (cartTypeSelected == 3) {
            this.ivTypeCardBalance.setImageResource(2131231056);
            this.ivTypeCardBalance.setPadding(0, 0, 0, 0);
            return;
        }
        if (getDataCardsList != null && !getDataCardsList.isEmpty()) {
            int cardType = getDataCardsList.get(0).getCardType();
            if (cardType == 7) {
                this.ivTypeCardBalance.setImageResource(2131231040);
            } else if (cardType == 8) {
                this.ivTypeCardBalance.setImageResource(2131231046);
            } else {
                this.ivTypeCardBalance.setImageResource(2131231047);
            }
            this.ivTypeCardBalance.setPadding(0, 30, 0, 30);
            return;
        }
        this.ivTypeCardBalance.setImageResource(2131231014);
        this.ivTypeCardBalance.setPadding(0, 30, 0, 30);
    }

    private void validarSesionCaducada(int i6) {
        if (i6 != 2 && i6 != 401) {
            return;
        }
        this.preferencesHelper.n("KEY_DATA_USER", null);
        EfectivaleApplication.d().h(null);
        AdministratorCardsModel.getInstance().setGetCardsResponse(null);
        Intent intent = new Intent(getActivity(), (Class<?>) AccessActivity.class);
        intent.addFlags(268468224);
        startActivity(intent);
        getActivity().finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void closeSearch() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setQuerySearch("");
        this.adapter.setIsSearching(false);
        ((HomeAdminPresenter) getPresenter()).getCards(false);
        this.isLoadingMore = false;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_card_management;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressBar progressBar = this.progressWheel;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        SwipeRefreshLayout swipeRefreshLayout = this.swipeRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.progressDialog.dismiss();
            this.progressDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        this.rvCardManagement.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.rvCardManagement.setNestedScrollingEnabled(false);
        this.rvCardManagement.setHasFixedSize(true);
        RVAdapterDataCardManagement rVAdapterDataCardManagement = new RVAdapterDataCardManagement(getActivity(), new ArrayList(), new OnLoadMoreListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.b
            @Override // company.codeman.efectivale.navigations.home.administratorscards.beans.OnLoadMoreListener
            public final void onLoadMore(int i6, int i7) {
                AdministratorCardsFragment.this.onLoadMore(i6, i7);
            }
        }, this.rvCardManagement);
        this.adapter = rVAdapterDataCardManagement;
        rVAdapterDataCardManagement.setOnItemClickListener(this);
        this.rvCardManagement.setAdapter(this.adapter);
        this.swipeRefreshLayout.setOnRefreshListener(this.onRefreshListener);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 100 && i7 == -1) {
            refresh(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void onErrorGetCards(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
        this.llBalancePurse.setVisibility(0);
        this.tvBalance.setText("N/D");
        this.adapter.update(new ArrayList(), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.beans.OnItemClick
    public void onItemClick(GetCards getCards, int i6) {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setItemSelected(getCards);
        if (i6 != 2) {
            if (i6 != 3) {
                return;
            }
            this.adapter.setAllLoaded(false);
            Intent intent = new Intent(getActivity(), (Class<?>) CardAdministrationActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARG_ITEM", getCards);
            intent.putExtras(bundle);
            getActivity().startActivityForResult(intent, 100);
            return;
        }
        this.adapter.setAllLoaded(false);
        Intent intent2 = new Intent(getActivity(), (Class<?>) CardAdministrationActivity.class);
        Bundle bundle2 = new Bundle();
        Log.i("Crashh", "pico en administrar.");
        bundle2.putParcelable("ARG_ITEM", getCards);
        intent2.putExtras(bundle2);
        getActivity().startActivityForResult(intent2, 100);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        MenuItem menuItem;
        super.onPause();
        if (getActivity() != null && (menuItem = ((HomeActivity) getActivity()).MysearchView) != null) {
            menuItem.setVisible(false);
        }
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().isEmpty()) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.llBalancePurse.setVisibility(0);
            this.adapter.update(filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList()), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            if (((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetCardsResponse() != null && ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetCardsResponse().getData() != null) {
                Double accountBalance = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetCardsResponse().getData().getAccountBalance();
                accountBalance.doubleValue();
                this.tvBalance.setText(String.format(getString(R.string.format_card_balance), accountBalance));
            }
            updateHeaderImage();
        } else {
            ProgressDialog progressDialog = this.progressDialog;
            if (progressDialog == null || !progressDialog.isShowing()) {
                showLoading();
                ((HomeAdminPresenter) getPresenter()).getCards(false);
            }
        }
        if (getActivity() != null) {
            final HomeActivity homeActivity = (HomeActivity) getActivity();
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    MenuItem menuItem = homeActivity.MysearchView;
                    if (menuItem != null) {
                        menuItem.setVisible(true);
                    }
                }
            });
        }
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void onSearchCardError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void onSearchCardSuccess(GetCardsResponse getCardsResponse) {
        hideLoading();
        if (getCardsResponse.getCodeResponse() == 0) {
            if (getCardsResponse.getData().getAccountBalance() != null) {
                this.llBalancePurse.setVisibility(0);
                Double accountBalance = getCardsResponse.getData().getAccountBalance();
                accountBalance.doubleValue();
                ((HomeAdminPresenter) getPresenter()).getPresentationModel().setAccountBalance(accountBalance);
                this.tvBalance.setText(String.format(getString(R.string.format_card_balance), accountBalance));
            }
            if (getCardsResponse.data.getSearchCards().size() > 0) {
                this.adapter.setAllLoaded(false);
                this.rvCardManagement.setVisibility(0);
                this.swipeRefreshLayout.setVisibility(0);
                this.llEmptyDataFilter.setVisibility(8);
                if (this.isLoadingMore) {
                    this.isLoadingMore = false;
                    this.adapter.addToAdapter(filter(getCardsResponse.getData().getSearchCards()));
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().addAll(getCardsResponse.getData().getSearchCards());
                    return;
                } else {
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().clear();
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().addAll(getCardsResponse.getData().getSearchCards());
                    this.adapter.updateBySearch(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList(), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected(), true);
                    return;
                }
            }
            setViewDataError(1);
            return;
        }
        if (getCardsResponse.getCodeResponse() == 20) {
            this.adapter.setAllLoaded(true);
            this.llBalancePurse.setVisibility(0);
            this.tvBalance.setText("0.00");
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(getCardsResponse.getCodeResponse()), getCardsResponse.getMessage());
            this.llBalancePurse.setVisibility(0);
            this.tvBalance.setText("0.00");
            this.adapter.update(new ArrayList(), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void onSuccessGetCards(GetCardsResponse getCardsResponse) {
        if (getCardsResponse.getCodeResponse() == 0 && getCardsResponse.getData() != null) {
            if (getCardsResponse.getData().getCardsAdmin() != null && !getCardsResponse.getData().getCardsAdmin().isEmpty()) {
                this.llBalancePurse.setVisibility(0);
                Double accountBalance = getCardsResponse.getData().getAccountBalance();
                accountBalance.doubleValue();
                ((HomeAdminPresenter) getPresenter()).getPresentationModel().setAccountBalance(accountBalance);
                this.tvBalance.setText(String.format(getString(R.string.format_card_balance), accountBalance));
            } else {
                setViewDataError(1);
            }
            if (getCardsResponse.data.getCardsAdmin().size() > 0) {
                this.adapter.setAllLoaded(false);
                this.rvCardManagement.setVisibility(0);
                this.swipeRefreshLayout.setVisibility(0);
                this.llEmptyDataFilter.setVisibility(8);
                if (this.isLoadingMore) {
                    this.isLoadingMore = false;
                    this.adapter.addToAdapter(filter(getCardsResponse.getData().getCardsAdmin()));
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().addAll(getCardsResponse.getData().getCardsAdmin());
                } else {
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().clear();
                    ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().addAll(getCardsResponse.getData().getCardsAdmin());
                    this.adapter.update(filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList()), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
                }
            } else {
                setViewDataError(1);
            }
        } else if (getCardsResponse.getCodeResponse() == 20) {
            this.adapter.setAllLoaded(true);
            this.llBalancePurse.setVisibility(0);
            this.tvBalance.setText("0.00");
        } else {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(getCardsResponse.getCodeResponse()), getCardsResponse.getMessage());
            this.llBalancePurse.setVisibility(0);
            this.tvBalance.setText("0.00");
            this.adapter.update(new ArrayList(), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
        }
        if (!((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().isEmpty()) {
            int cardType = ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().get(0).getCardType();
            if (cardType == 2) {
                this.ivTypeCardBalance.setImageResource(2131231047);
            } else if (cardType == 7) {
                this.ivTypeCardBalance.setImageResource(2131231040);
            } else if (cardType == 8) {
                this.ivTypeCardBalance.setImageResource(2131231046);
            }
            this.ivTypeCardBalance.setPadding(0, 30, 0, 30);
        } else {
            this.ivTypeCardBalance.setImageResource(2131231014);
        }
        updateHeaderImage();
        hideLoading();
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void searchCard(String str) {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setQuerySearch(str);
        ((HomeAdminPresenter) getPresenter()).searchCard();
        this.isLoadingMore = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void selectCardType(int i6) {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setCartTypeSelected(i6);
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setPage(1);
        this.isLoadingMore = false;
        updateHeaderImage();
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().clear();
        ((HomeAdminPresenter) getPresenter()).getCards(false);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            return;
        }
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getContext(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void showPullToRefreshLoading() {
        this.swipeRefreshLayout.setRefreshing(true);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.home.HomeAdminView
    public void showScrollProgress() {
        this.progressWheel.setVisibility(0);
        this.isLoadingMore = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewAllData() {
        if (((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList().size() > 0) {
            ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(0);
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList(), ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewAllGAS() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(3);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        this.ivTypeCardBalance.setImageResource(2131231014);
        this.ivTypeCardBalance.setPadding(0, 30, 0, 30);
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewOnlyChip() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(4);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        this.ivTypeCardBalance.setImageResource(2131231047);
        this.ivTypeCardBalance.setPadding(0, 0, 0, 0);
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewOnlyDigital() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(5);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        this.ivTypeCardBalance.setImageResource(2131231040);
        this.ivTypeCardBalance.setPadding(0, 0, 0, 0);
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewOnlyTag() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(6);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        this.ivTypeCardBalance.setImageResource(2131231046);
        this.ivTypeCardBalance.setPadding(0, 0, 0, 0);
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewOnlyWithBalanceRequest() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(1);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void viewOnlyWithoutBalanceRequest() {
        ((HomeAdminPresenter) getPresenter()).getPresentationModel().setFilterSelected(2);
        List<GetCards> filter = filter(((HomeAdminPresenter) getPresenter()).getPresentationModel().getGetDataCardsList());
        if (filter.size() > 0) {
            this.rvCardManagement.setVisibility(0);
            this.swipeRefreshLayout.setVisibility(0);
            this.llEmptyDataFilter.setVisibility(8);
            this.adapter.update(filter, ((HomeAdminPresenter) getPresenter()).getPresentationModel().getCartTypeSelected());
            return;
        }
        setViewDataError(3);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public AdministratorCardsModel createPresentationModel() {
        AdministratorCardsModel administratorCardsModel = AdministratorCardsModel.getInstance();
        administratorCardsModel.setPage(1);
        String g6 = this.preferencesHelper.g("KEY_CARD_TYPES");
        String g7 = this.preferencesHelper.g("KEY_LAST_SPINNER_POS");
        if (!g6.isEmpty()) {
            String[] split = g6.split(",");
            ArrayList arrayList = new ArrayList();
            for (String str : split) {
                if (!str.trim().isEmpty()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str.trim())));
                }
            }
            int parseInt = (g7 == null || g7.isEmpty()) ? 0 : Integer.parseInt(g7);
            if (parseInt < arrayList.size()) {
                administratorCardsModel.setCartTypeSelected(((Integer) arrayList.get(parseInt)).intValue());
            } else if (!arrayList.isEmpty()) {
                administratorCardsModel.setCartTypeSelected(((Integer) arrayList.get(0)).intValue());
            }
        } else {
            administratorCardsModel.setCartTypeSelected(2);
        }
        if (administratorCardsModel.getGetDataCardsList() == null) {
            administratorCardsModel.setGetDataCardsList(new ArrayList());
        }
        return administratorCardsModel;
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.beans.OnLoadMoreListener
    public void onLoadMore(int i6, int i7) {
    }
}
