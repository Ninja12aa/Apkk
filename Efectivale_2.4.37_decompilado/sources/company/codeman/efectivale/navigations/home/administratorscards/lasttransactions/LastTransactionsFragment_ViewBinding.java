package company.codeman.efectivale.navigations.home.administratorscards.lasttransactions;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;
import n0.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LastTransactionsFragment_ViewBinding implements Unbinder {
    private LastTransactionsFragment target;

    @UiThread
    public LastTransactionsFragment_ViewBinding(LastTransactionsFragment lastTransactionsFragment, View view) {
        this.target = lastTransactionsFragment;
        lastTransactionsFragment.tvCardNumber = (EfectivaleTextView) a.c(view, R.id.tv_card_number, "field 'tvCardNumber'", EfectivaleTextView.class);
        lastTransactionsFragment.tvCleintNameTransactions = (EfectivaleTextView) a.c(view, R.id.tv_client_name_transactions, "field 'tvCleintNameTransactions'", EfectivaleTextView.class);
        lastTransactionsFragment.ivStatusCardTransactions = (ImageView) a.c(view, R.id.iv_status_card_transactions, "field 'ivStatusCardTransactions'", ImageView.class);
        lastTransactionsFragment.lblCardNumberTransactions = (EfectivaleTextView) a.c(view, R.id.lbl_card_number_transactions, "field 'lblCardNumberTransactions'", EfectivaleTextView.class);
        lastTransactionsFragment.tvCardBalanceTransactions = (EfectivaleTextView) a.c(view, R.id.tv_card_balance_transactions, "field 'tvCardBalanceTransactions'", EfectivaleTextView.class);
        lastTransactionsFragment.imgCardTransactions = (ImageView) a.c(view, R.id.img_card_transactions, "field 'imgCardTransactions'", ImageView.class);
        lastTransactionsFragment.lblCardStatus = (EfectivaleTextView) a.c(view, R.id.lbl_card_status, "field 'lblCardStatus'", EfectivaleTextView.class);
        lastTransactionsFragment.tvPlatesNumber = (EfectivaleTextView) a.c(view, R.id.tv_plates_number, "field 'tvPlatesNumber'", EfectivaleTextView.class);
        lastTransactionsFragment.rlCardLastTransactions = (RelativeLayout) a.c(view, R.id.rl_card_last_transactions, "field 'rlCardLastTransactions'", RelativeLayout.class);
        lastTransactionsFragment.rlLastMovementsFill = (RelativeLayout) a.c(view, R.id.rl_last_movements_fill, "field 'rlLastMovementsFill'", RelativeLayout.class);
        lastTransactionsFragment.rlLastMovementsEmpty = (RelativeLayout) a.c(view, R.id.rl_last_movements_empty, "field 'rlLastMovementsEmpty'", RelativeLayout.class);
        lastTransactionsFragment.rvLastTransactions = (RecyclerView) a.c(view, R.id.rv_last_transactions, "field 'rvLastTransactions'", RecyclerView.class);
    }

    @CallSuper
    public void unbind() {
        LastTransactionsFragment lastTransactionsFragment = this.target;
        if (lastTransactionsFragment != null) {
            this.target = null;
            lastTransactionsFragment.tvCardNumber = null;
            lastTransactionsFragment.tvCleintNameTransactions = null;
            lastTransactionsFragment.ivStatusCardTransactions = null;
            lastTransactionsFragment.lblCardNumberTransactions = null;
            lastTransactionsFragment.tvCardBalanceTransactions = null;
            lastTransactionsFragment.imgCardTransactions = null;
            lastTransactionsFragment.lblCardStatus = null;
            lastTransactionsFragment.tvPlatesNumber = null;
            lastTransactionsFragment.rlCardLastTransactions = null;
            lastTransactionsFragment.rlLastMovementsFill = null;
            lastTransactionsFragment.rlLastMovementsEmpty = null;
            lastTransactionsFragment.rvLastTransactions = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
