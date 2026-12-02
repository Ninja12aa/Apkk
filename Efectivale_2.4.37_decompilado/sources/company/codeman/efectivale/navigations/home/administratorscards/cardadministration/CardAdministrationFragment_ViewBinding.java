package company.codeman.efectivale.navigations.home.administratorscards.cardadministration;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardAdministrationFragment_ViewBinding implements Unbinder {
    private CardAdministrationFragment target;

    @UiThread
    public CardAdministrationFragment_ViewBinding(CardAdministrationFragment cardAdministrationFragment, View view) {
        this.target = cardAdministrationFragment;
        cardAdministrationFragment.tvCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_number, "field 'tvCardNumber'", EfectivaleTextView.class);
        cardAdministrationFragment.btnAssignBalance = (RelativeLayout) n0.a.c(view, R.id.rl_assign_balance, "field 'btnAssignBalance'", RelativeLayout.class);
        cardAdministrationFragment.btnRefundBalance = (RelativeLayout) n0.a.c(view, R.id.rl_refund_balance, "field 'btnRefundBalance'", RelativeLayout.class);
        cardAdministrationFragment.btnCardBlock = (RelativeLayout) n0.a.c(view, R.id.rl_card_block, "field 'btnCardBlock'", RelativeLayout.class);
        cardAdministrationFragment.btnCardRestoreNip = (RelativeLayout) n0.a.c(view, R.id.rl_card_restore_nip, "field 'btnCardRestoreNip'", RelativeLayout.class);
        cardAdministrationFragment.btnCardChangeParameters = (RelativeLayout) n0.a.c(view, R.id.rl_card_change_parameters, "field 'btnCardChangeParameters'", RelativeLayout.class);
        cardAdministrationFragment.btnLastTransactions = (RelativeLayout) n0.a.c(view, R.id.rl_card_transactions, "field 'btnLastTransactions'", RelativeLayout.class);
        cardAdministrationFragment.tvClientNameAdministration = (EfectivaleTextView) n0.a.c(view, R.id.tv_client_name_administration, "field 'tvClientNameAdministration'", EfectivaleTextView.class);
        cardAdministrationFragment.ivStatusCardAdministration = (ImageView) n0.a.c(view, R.id.iv_status_card_administration, "field 'ivStatusCardAdministration'", ImageView.class);
        cardAdministrationFragment.lblCardNumberAdministration = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_number_administration, "field 'lblCardNumberAdministration'", EfectivaleTextView.class);
        cardAdministrationFragment.tvPlatesNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_plates_number, "field 'tvPlatesNumber'", EfectivaleTextView.class);
        cardAdministrationFragment.lblCardStatus = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_status, "field 'lblCardStatus'", EfectivaleTextView.class);
        cardAdministrationFragment.tvCardBalanceAdministration = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_balance_administration, "field 'tvCardBalanceAdministration'", EfectivaleTextView.class);
        cardAdministrationFragment.imgCard = (ImageView) n0.a.c(view, R.id.img_card_administration, "field 'imgCard'", ImageView.class);
        cardAdministrationFragment.tvCardBlockAdministration = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_block_administration, "field 'tvCardBlockAdministration'", EfectivaleTextView.class);
    }

    @CallSuper
    public void unbind() {
        CardAdministrationFragment cardAdministrationFragment = this.target;
        if (cardAdministrationFragment != null) {
            this.target = null;
            cardAdministrationFragment.tvCardNumber = null;
            cardAdministrationFragment.btnAssignBalance = null;
            cardAdministrationFragment.btnRefundBalance = null;
            cardAdministrationFragment.btnCardBlock = null;
            cardAdministrationFragment.btnCardRestoreNip = null;
            cardAdministrationFragment.btnCardChangeParameters = null;
            cardAdministrationFragment.btnLastTransactions = null;
            cardAdministrationFragment.tvClientNameAdministration = null;
            cardAdministrationFragment.ivStatusCardAdministration = null;
            cardAdministrationFragment.lblCardNumberAdministration = null;
            cardAdministrationFragment.tvPlatesNumber = null;
            cardAdministrationFragment.lblCardStatus = null;
            cardAdministrationFragment.tvCardBalanceAdministration = null;
            cardAdministrationFragment.imgCard = null;
            cardAdministrationFragment.tvCardBlockAdministration = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
