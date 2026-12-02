package company.codeman.efectivale.navigations.home.administratorscards.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import company.codeman.efectivale.navigations.home.administratorscards.beans.OnItemClick;
import company.codeman.efectivale.navigations.home.administratorscards.beans.OnLoadMoreListener;
import company.codeman.efectivale.ui.EfectivaleTextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RVAdapterDataCardManagement extends RecyclerView.g {
    private int cardManagementType;
    private Activity context;
    private List<GetCards> getCardsList;
    private boolean isAllLoaded;
    private OnItemClick onItemClick;
    private OnLoadMoreListener onLoadMoreListener;
    private RecyclerView recyclerView;
    private boolean isSearching = false;
    private boolean isFiltering = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.u {

        @BindView
        Button btnAuthorizeBalance;

        @BindView
        ImageView ivExclamation;

        @BindView
        ImageView ivStatusCard;

        @BindView
        EfectivaleTextView tvAdministratorCardManagement;

        @BindView
        EfectivaleTextView tvAmount;

        @BindView
        EfectivaleTextView tvAssinBalance;

        @BindView
        EfectivaleTextView tvCardType;

        @BindView
        EfectivaleTextView tvNameUser;

        @BindView
        EfectivaleTextView tvNumberCard;

        @BindView
        EfectivaleTextView tvPlatesNumber;

        public ViewHolder(View view) {
            super(view);
            ButterKnife.b(this, view);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class ViewHolder_ViewBinding implements Unbinder {
        private ViewHolder target;

        @UiThread
        public ViewHolder_ViewBinding(ViewHolder viewHolder, View view) {
            this.target = viewHolder;
            viewHolder.tvNameUser = (EfectivaleTextView) n0.a.c(view, R.id.tv_name_user_card, "field 'tvNameUser'", EfectivaleTextView.class);
            viewHolder.ivExclamation = (ImageView) n0.a.c(view, R.id.iv_exclamation_mark, "field 'ivExclamation'", ImageView.class);
            viewHolder.tvAmount = (EfectivaleTextView) n0.a.c(view, R.id.tv_amount_card_management, "field 'tvAmount'", EfectivaleTextView.class);
            viewHolder.tvNumberCard = (EfectivaleTextView) n0.a.c(view, R.id.tv_number_card, "field 'tvNumberCard'", EfectivaleTextView.class);
            viewHolder.tvAssinBalance = (EfectivaleTextView) n0.a.c(view, R.id.tv_assing_balance_card_management, "field 'tvAssinBalance'", EfectivaleTextView.class);
            viewHolder.btnAuthorizeBalance = (Button) n0.a.c(view, R.id.btn_authorize_balance_card_management, "field 'btnAuthorizeBalance'", Button.class);
            viewHolder.ivStatusCard = (ImageView) n0.a.c(view, R.id.iv_status_card, "field 'ivStatusCard'", ImageView.class);
            viewHolder.tvAdministratorCardManagement = (EfectivaleTextView) n0.a.c(view, R.id.tv_administrator_card_management, "field 'tvAdministratorCardManagement'", EfectivaleTextView.class);
            viewHolder.tvPlatesNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_plates_number, "field 'tvPlatesNumber'", EfectivaleTextView.class);
            viewHolder.tvCardType = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_type, "field 'tvCardType'", EfectivaleTextView.class);
        }

        @CallSuper
        public void unbind() {
            ViewHolder viewHolder = this.target;
            if (viewHolder != null) {
                this.target = null;
                viewHolder.tvNameUser = null;
                viewHolder.ivExclamation = null;
                viewHolder.tvAmount = null;
                viewHolder.tvNumberCard = null;
                viewHolder.tvAssinBalance = null;
                viewHolder.btnAuthorizeBalance = null;
                viewHolder.ivStatusCard = null;
                viewHolder.tvAdministratorCardManagement = null;
                viewHolder.tvPlatesNumber = null;
                viewHolder.tvCardType = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    public RVAdapterDataCardManagement(Activity activity, List<GetCards> list, OnLoadMoreListener onLoadMoreListener, RecyclerView recyclerView) {
        this.context = activity;
        this.getCardsList = new ArrayList(list);
        this.onLoadMoreListener = onLoadMoreListener;
        this.recyclerView = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$0(GetCards getCards, View view) {
        this.onItemClick.onItemClick(getCards, this.cardManagementType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$1(GetCards getCards, View view) {
        this.onItemClick.onItemClick(getCards, this.cardManagementType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBindViewHolder$2(GetCards getCards, View view) {
        this.onItemClick.onItemClick(getCards, this.cardManagementType);
    }

    private void setStatus(int i6, ImageView imageView) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return;
                }
                imageView.setImageDrawable(this.context.getResources().getDrawable(2131231010));
                return;
            }
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            return;
        }
        imageView.setImageDrawable(this.context.getResources().getDrawable(2131231006));
    }

    private void setStatusTagPlus(int i6, int i7, int i8, ImageView imageView) {
        if (i8 == 5) {
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            return;
        }
        if (i7 == 4) {
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            return;
        }
        if (i6 == 1) {
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231006));
        } else if (i6 == 2) {
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231011));
        } else if (i6 == 3) {
            imageView.setImageDrawable(this.context.getResources().getDrawable(2131231011));
        }
    }

    public void addToAdapter(List<GetCards> list) {
        this.getCardsList.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.getCardsList.size();
    }

    public void setAllLoaded(boolean z6) {
        this.isAllLoaded = z6;
    }

    public void setIsSearching(boolean z6) {
        this.isSearching = z6;
    }

    public void setOnItemClickListener(OnItemClick onItemClick) {
        this.onItemClick = onItemClick;
    }

    public void update(List<GetCards> list, int i6) {
        this.getCardsList.clear();
        this.getCardsList = new ArrayList(list);
        this.cardManagementType = i6;
        notifyDataSetChanged();
    }

    public void updateByFilter(List<GetCards> list, int i6, boolean z6) {
        this.isFiltering = z6;
        this.getCardsList.clear();
        this.getCardsList = new ArrayList(list);
        this.cardManagementType = i6;
        notifyDataSetChanged();
    }

    public void updateBySearch(List<GetCards> list, int i6, boolean z6) {
        this.isSearching = z6;
        this.getCardsList.clear();
        this.getCardsList = new ArrayList(list);
        this.cardManagementType = i6;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(ViewHolder viewHolder, int i6) {
        final GetCards getCards = this.getCardsList.get(i6);
        viewHolder.tvPlatesNumber.setVisibility(8);
        viewHolder.tvCardType.setVisibility(8);
        viewHolder.tvNameUser.setText(getCards.getName());
        viewHolder.tvAmount.setText(String.format(this.context.getString(R.string.currency_mx_entero_posivite), Float.valueOf(getCards.getBalance())));
        viewHolder.tvNumberCard.setText(String.format(this.context.getString(R.string.format_mask_card), getCards.getMaskCard()));
        int i7 = this.cardManagementType;
        if (i7 == 2) {
            viewHolder.tvNumberCard.setTextColor(this.context.getResources().getColor(R.color.warm_grey));
            viewHolder.tvAdministratorCardManagement.setVisibility(0);
            viewHolder.ivExclamation.setVisibility(8);
            viewHolder.btnAuthorizeBalance.setVisibility(8);
            viewHolder.tvAssinBalance.setVisibility(8);
            viewHolder.tvPlatesNumber.setVisibility(0);
            viewHolder.tvCardType.setVisibility(8);
            viewHolder.tvPlatesNumber.setText(getCards.getPlacas());
            if (getCards.getCardType() == 7) {
                viewHolder.tvNumberCard.setText("DG " + String.format(this.context.getString(R.string.format_mask_card), getCards.getMaskCard()));
                setStatus(getCards.getStatus(), viewHolder.ivStatusCard);
            } else if (getCards.getCardType() == 8) {
                viewHolder.tvNumberCard.setText("TG " + getCards.getMaskCardTag());
                setStatusTagPlus(getCards.getStatus(), getCards.getStatusBlock(), getCards.getStatusSuspe(), viewHolder.ivStatusCard);
            } else {
                viewHolder.tvNumberCard.setText("CH " + String.format(this.context.getString(R.string.format_mask_card), getCards.getMaskCard()));
                setStatus(getCards.getStatus(), viewHolder.ivStatusCard);
            }
        } else if (i7 == 3) {
            viewHolder.tvNumberCard.setTextColor(this.context.getResources().getColor(R.color.warm_grey));
            viewHolder.tvAdministratorCardManagement.setVisibility(0);
            viewHolder.ivExclamation.setVisibility(8);
            viewHolder.btnAuthorizeBalance.setVisibility(8);
            viewHolder.tvAssinBalance.setVisibility(8);
            setStatus(getCards.getStatus(), viewHolder.ivStatusCard);
        }
        viewHolder.btnAuthorizeBalance.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.adapter.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RVAdapterDataCardManagement.this.lambda$onBindViewHolder$0(getCards, view);
            }
        });
        viewHolder.tvAssinBalance.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.adapter.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RVAdapterDataCardManagement.this.lambda$onBindViewHolder$1(getCards, view);
            }
        });
        viewHolder.tvAdministratorCardManagement.setOnClickListener(new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RVAdapterDataCardManagement.this.lambda$onBindViewHolder$2(getCards, view);
            }
        });
        if (this.isAllLoaded || this.isSearching || this.isFiltering || i6 != this.getCardsList.size() - 1 || this.getCardsList.size() <= 18) {
            return;
        }
        this.onLoadMoreListener.onLoadMore(this.cardManagementType, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i6) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_data_card_management, viewGroup, false));
    }
}
