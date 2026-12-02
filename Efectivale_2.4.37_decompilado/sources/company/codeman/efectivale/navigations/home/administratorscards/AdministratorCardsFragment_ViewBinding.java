package company.codeman.efectivale.navigations.home.administratorscards;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AdministratorCardsFragment_ViewBinding implements Unbinder {
    private AdministratorCardsFragment target;

    @UiThread
    public AdministratorCardsFragment_ViewBinding(AdministratorCardsFragment administratorCardsFragment, View view) {
        this.target = administratorCardsFragment;
        administratorCardsFragment.rvCardManagement = (RecyclerView) n0.a.c(view, R.id.rv_card_management, "field 'rvCardManagement'", RecyclerView.class);
        administratorCardsFragment.llEmptyDataFilter = (LinearLayout) n0.a.c(view, R.id.ll_empty_data_filter, "field 'llEmptyDataFilter'", LinearLayout.class);
        administratorCardsFragment.tvMessageFilter = (EfectivaleTextView) n0.a.c(view, R.id.tv_message_filter, "field 'tvMessageFilter'", EfectivaleTextView.class);
        administratorCardsFragment.ivImageFilter = (ImageView) n0.a.c(view, R.id.iv_image_filter, "field 'ivImageFilter'", ImageView.class);
        administratorCardsFragment.swipeRefreshLayout = (SwipeRefreshLayout) n0.a.c(view, R.id.swipe_container, "field 'swipeRefreshLayout'", SwipeRefreshLayout.class);
        administratorCardsFragment.tvBalance = (EfectivaleTextView) n0.a.c(view, R.id.tv_balance, "field 'tvBalance'", EfectivaleTextView.class);
        administratorCardsFragment.llBalancePurse = (LinearLayout) n0.a.c(view, R.id.ll_balance_purse, "field 'llBalancePurse'", LinearLayout.class);
        administratorCardsFragment.ivTypeCardBalance = (ImageView) n0.a.c(view, R.id.iv_type_card_balance, "field 'ivTypeCardBalance'", ImageView.class);
        administratorCardsFragment.progressWheel = (ProgressBar) n0.a.c(view, R.id.progress_wheel, "field 'progressWheel'", ProgressBar.class);
    }

    @CallSuper
    public void unbind() {
        AdministratorCardsFragment administratorCardsFragment = this.target;
        if (administratorCardsFragment != null) {
            this.target = null;
            administratorCardsFragment.rvCardManagement = null;
            administratorCardsFragment.llEmptyDataFilter = null;
            administratorCardsFragment.tvMessageFilter = null;
            administratorCardsFragment.ivImageFilter = null;
            administratorCardsFragment.swipeRefreshLayout = null;
            administratorCardsFragment.tvBalance = null;
            administratorCardsFragment.llBalancePurse = null;
            administratorCardsFragment.ivTypeCardBalance = null;
            administratorCardsFragment.progressWheel = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
