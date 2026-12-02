package company.codeman.efectivale.navigations.home.administratorscards.cardrefundbalance;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardRefundBalanceFragment_ViewBinding implements Unbinder {
    private CardRefundBalanceFragment target;

    @UiThread
    public CardRefundBalanceFragment_ViewBinding(CardRefundBalanceFragment cardRefundBalanceFragment, View view) {
        this.target = cardRefundBalanceFragment;
        cardRefundBalanceFragment.tvCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_number, "field 'tvCardNumber'", EfectivaleTextView.class);
        cardRefundBalanceFragment.llCardManageRefund = (LinearLayout) n0.a.c(view, R.id.ll_card_manage_refund, "field 'llCardManageRefund'", LinearLayout.class);
        cardRefundBalanceFragment.llCardManageBalance = (LinearLayout) n0.a.c(view, R.id.ll_card_manage_balance, "field 'llCardManageBalance'", LinearLayout.class);
        cardRefundBalanceFragment.tvClientNameRefund = (EfectivaleTextView) n0.a.c(view, R.id.tv_client_name_refund, "field 'tvClientNameRefund'", EfectivaleTextView.class);
        cardRefundBalanceFragment.ivCardStatusRefund = (ImageView) n0.a.c(view, R.id.iv_card_status_refund, "field 'ivCardStatusRefund'", ImageView.class);
        cardRefundBalanceFragment.lblCardNumberRefund = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_number_refund, "field 'lblCardNumberRefund'", EfectivaleTextView.class);
        cardRefundBalanceFragment.tvCardBalanceRefund = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_balance_refund, "field 'tvCardBalanceRefund'", EfectivaleTextView.class);
        cardRefundBalanceFragment.imgCardRefund = (ImageView) n0.a.c(view, R.id.img_card_refund, "field 'imgCardRefund'", ImageView.class);
        cardRefundBalanceFragment.lblCardStatus = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_status, "field 'lblCardStatus'", EfectivaleTextView.class);
        cardRefundBalanceFragment.tvPlatesNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_plates_number, "field 'tvPlatesNumber'", EfectivaleTextView.class);
        cardRefundBalanceFragment.rlCardOptionsRefund = (RelativeLayout) n0.a.c(view, R.id.rl_card_options_refund, "field 'rlCardOptionsRefund'", RelativeLayout.class);
        cardRefundBalanceFragment.rlCardOptionsBalance = (RelativeLayout) n0.a.c(view, R.id.rl_card_options_balance, "field 'rlCardOptionsBalance'", RelativeLayout.class);
        cardRefundBalanceFragment.tilAmountAssigmentRefund = (TextInputLayout) n0.a.c(view, R.id.til_amount_assignment_refund, "field 'tilAmountAssigmentRefund'", TextInputLayout.class);
        cardRefundBalanceFragment.etAmountAssigmentRefund = (EfectivaleEditText) n0.a.c(view, R.id.et_amount_assignment_refund, "field 'etAmountAssigmentRefund'", EfectivaleEditText.class);
        cardRefundBalanceFragment.btnCancelAmountRefund = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_amount_refund, "field 'btnCancelAmountRefund'", EfectivaleButton.class);
        cardRefundBalanceFragment.btnAcceptAmountRefund = (EfectivaleButton) n0.a.c(view, R.id.btn_accept_amount_refund, "field 'btnAcceptAmountRefund'", EfectivaleButton.class);
        cardRefundBalanceFragment.llErrorAssigmentRefund = (LinearLayout) n0.a.c(view, R.id.ll_error_assignment_refund, "field 'llErrorAssigmentRefund'", LinearLayout.class);
        cardRefundBalanceFragment.tilAmountAssigmentBalance = (TextInputLayout) n0.a.c(view, R.id.til_amount_assignment_balance, "field 'tilAmountAssigmentBalance'", TextInputLayout.class);
        cardRefundBalanceFragment.etAmountAssgimentBalance = (EfectivaleEditText) n0.a.c(view, R.id.et_amount_assignment_balance, "field 'etAmountAssgimentBalance'", EfectivaleEditText.class);
        cardRefundBalanceFragment.btnCancelAmountBalance = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_amount_balance, "field 'btnCancelAmountBalance'", EfectivaleButton.class);
        cardRefundBalanceFragment.btnAcceptAmountBalance = (EfectivaleButton) n0.a.c(view, R.id.btn_accept_amount_balance, "field 'btnAcceptAmountBalance'", EfectivaleButton.class);
        cardRefundBalanceFragment.llErrorAssigmentBalance = (LinearLayout) n0.a.c(view, R.id.ll_error_assignment_balance, "field 'llErrorAssigmentBalance'", LinearLayout.class);
    }

    @CallSuper
    public void unbind() {
        CardRefundBalanceFragment cardRefundBalanceFragment = this.target;
        if (cardRefundBalanceFragment != null) {
            this.target = null;
            cardRefundBalanceFragment.tvCardNumber = null;
            cardRefundBalanceFragment.llCardManageRefund = null;
            cardRefundBalanceFragment.llCardManageBalance = null;
            cardRefundBalanceFragment.tvClientNameRefund = null;
            cardRefundBalanceFragment.ivCardStatusRefund = null;
            cardRefundBalanceFragment.lblCardNumberRefund = null;
            cardRefundBalanceFragment.tvCardBalanceRefund = null;
            cardRefundBalanceFragment.imgCardRefund = null;
            cardRefundBalanceFragment.lblCardStatus = null;
            cardRefundBalanceFragment.tvPlatesNumber = null;
            cardRefundBalanceFragment.rlCardOptionsRefund = null;
            cardRefundBalanceFragment.rlCardOptionsBalance = null;
            cardRefundBalanceFragment.tilAmountAssigmentRefund = null;
            cardRefundBalanceFragment.etAmountAssigmentRefund = null;
            cardRefundBalanceFragment.btnCancelAmountRefund = null;
            cardRefundBalanceFragment.btnAcceptAmountRefund = null;
            cardRefundBalanceFragment.llErrorAssigmentRefund = null;
            cardRefundBalanceFragment.tilAmountAssigmentBalance = null;
            cardRefundBalanceFragment.etAmountAssgimentBalance = null;
            cardRefundBalanceFragment.btnCancelAmountBalance = null;
            cardRefundBalanceFragment.btnAcceptAmountBalance = null;
            cardRefundBalanceFragment.llErrorAssigmentBalance = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
