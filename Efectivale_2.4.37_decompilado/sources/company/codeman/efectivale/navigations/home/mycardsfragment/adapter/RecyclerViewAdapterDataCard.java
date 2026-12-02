package company.codeman.efectivale.navigations.home.mycardsfragment.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataTransactionsCard;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.OnClickCameraListener;
import company.codeman.efectivale.ui.EfectivaleTextView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class RecyclerViewAdapterDataCard extends RecyclerView.g {
    private int cardType;
    private Activity context;
    private List<DataTransactionsCard> dataTransactionsCardList;
    private OnClickCameraListener onClickCameraListener;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class ViewHolder extends RecyclerView.u {

        @BindView
        ImageView ivCamera;

        @BindView
        EfectivaleTextView tvBalance;

        @BindView
        EfectivaleTextView tvDate;

        @BindView
        EfectivaleTextView tvMovements;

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
            viewHolder.tvDate = (EfectivaleTextView) n0.a.c(view, R.id.tv_item_date, "field 'tvDate'", EfectivaleTextView.class);
            viewHolder.tvMovements = (EfectivaleTextView) n0.a.c(view, R.id.tv_item_type_movements, "field 'tvMovements'", EfectivaleTextView.class);
            viewHolder.ivCamera = (ImageView) n0.a.c(view, R.id.iv_item_camera, "field 'ivCamera'", ImageView.class);
            viewHolder.tvBalance = (EfectivaleTextView) n0.a.c(view, R.id.tv_item_balance, "field 'tvBalance'", EfectivaleTextView.class);
        }

        @CallSuper
        public void unbind() {
            ViewHolder viewHolder = this.target;
            if (viewHolder != null) {
                this.target = null;
                viewHolder.tvDate = null;
                viewHolder.tvMovements = null;
                viewHolder.ivCamera = null;
                viewHolder.tvBalance = null;
                return;
            }
            throw new IllegalStateException("Bindings already cleared.");
        }
    }

    public RecyclerViewAdapterDataCard(Activity activity, List<DataTransactionsCard> list, OnClickCameraListener onClickCameraListener) {
        this.context = activity;
        this.dataTransactionsCardList = new ArrayList(list);
        this.onClickCameraListener = onClickCameraListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.dataTransactionsCardList.size();
    }

    public void update(List<DataTransactionsCard> list, int i6) {
        this.dataTransactionsCardList.clear();
        this.dataTransactionsCardList = new ArrayList(list);
        this.cardType = new Integer(i6).intValue();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public void onBindViewHolder(ViewHolder viewHolder, int i6) {
        DataTransactionsCard dataTransactionsCard = this.dataTransactionsCardList.get(i6);
        viewHolder.tvDate.setText(b5.a.d(dataTransactionsCard.getDate()));
        viewHolder.tvMovements.setText(dataTransactionsCard.getDescripction());
        if (dataTransactionsCard.getAmount() >= 0.0f) {
            viewHolder.tvBalance.setText(String.format(this.context.getString(R.string.currency_mx_entero_posivite), Float.valueOf(dataTransactionsCard.getAmount())));
            viewHolder.tvBalance.setTextColor(this.context.getResources().getColor(R.color.grass));
        } else {
            viewHolder.tvBalance.setText(String.format(this.context.getString(R.string.currency_mx_entero_posivite), Float.valueOf(dataTransactionsCard.getAmount())));
            viewHolder.tvBalance.setTextColor(this.context.getResources().getColor(R.color.rouge));
        }
        viewHolder.ivCamera.setVisibility(4);
        viewHolder.ivCamera.setOnClickListener(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i6) {
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.item_data_card, viewGroup, false));
    }
}
