package company.codeman.efectivale.navigations.home.administratorscards.cardbalanceasing;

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
public class AdministratorCardsBalanceFragment_ViewBinding implements Unbinder {
    private AdministratorCardsBalanceFragment target;

    @UiThread
    public AdministratorCardsBalanceFragment_ViewBinding(AdministratorCardsBalanceFragment administratorCardsBalanceFragment, View view) {
        this.target = administratorCardsBalanceFragment;
        administratorCardsBalanceFragment.tvCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_number, "field 'tvCardNumber'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.tvTitleManage = (EfectivaleTextView) n0.a.c(view, R.id.tv_manage, "field 'tvTitleManage'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.tvUserName = (EfectivaleTextView) n0.a.c(view, R.id.tv_user_name, "field 'tvUserName'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.lblCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.lbl_card_number, "field 'lblCardNumber'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.imgCard = (ImageView) n0.a.c(view, R.id.img_card, "field 'imgCard'", ImageView.class);
        administratorCardsBalanceFragment.tvCardBalance = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_balance, "field 'tvCardBalance'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.rlAmount = (RelativeLayout) n0.a.c(view, R.id.rl_amount, "field 'rlAmount'", RelativeLayout.class);
        administratorCardsBalanceFragment.tvReason = (EfectivaleTextView) n0.a.c(view, R.id.tv_reason, "field 'tvReason'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.tvAmountDate = (EfectivaleTextView) n0.a.c(view, R.id.tv_amount_date_administrator, "field 'tvAmountDate'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.tvRequest = (EfectivaleTextView) n0.a.c(view, R.id.tv_amount_request_administrator, "field 'tvRequest'", EfectivaleTextView.class);
        administratorCardsBalanceFragment.rlAssignment = (RelativeLayout) n0.a.c(view, R.id.rl_amount_assignment, "field 'rlAssignment'", RelativeLayout.class);
        administratorCardsBalanceFragment.tilAssignment = (TextInputLayout) n0.a.c(view, R.id.til_amount_assignment, "field 'tilAssignment'", TextInputLayout.class);
        administratorCardsBalanceFragment.etAssignment = (EfectivaleEditText) n0.a.c(view, R.id.et_amount_assignment, "field 'etAssignment'", EfectivaleEditText.class);
        administratorCardsBalanceFragment.llErrorAssignment = (LinearLayout) n0.a.c(view, R.id.ll_error_assignment, "field 'llErrorAssignment'", LinearLayout.class);
        administratorCardsBalanceFragment.btnCancel = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_amount, "field 'btnCancel'", EfectivaleButton.class);
        administratorCardsBalanceFragment.btnAccept = (EfectivaleButton) n0.a.c(view, R.id.btn_accept_amount, "field 'btnAccept'", EfectivaleButton.class);
    }

    @CallSuper
    public void unbind() {
        AdministratorCardsBalanceFragment administratorCardsBalanceFragment = this.target;
        if (administratorCardsBalanceFragment != null) {
            this.target = null;
            administratorCardsBalanceFragment.tvCardNumber = null;
            administratorCardsBalanceFragment.tvTitleManage = null;
            administratorCardsBalanceFragment.tvUserName = null;
            administratorCardsBalanceFragment.lblCardNumber = null;
            administratorCardsBalanceFragment.imgCard = null;
            administratorCardsBalanceFragment.tvCardBalance = null;
            administratorCardsBalanceFragment.rlAmount = null;
            administratorCardsBalanceFragment.tvReason = null;
            administratorCardsBalanceFragment.tvAmountDate = null;
            administratorCardsBalanceFragment.tvRequest = null;
            administratorCardsBalanceFragment.rlAssignment = null;
            administratorCardsBalanceFragment.tilAssignment = null;
            administratorCardsBalanceFragment.etAssignment = null;
            administratorCardsBalanceFragment.llErrorAssignment = null;
            administratorCardsBalanceFragment.btnCancel = null;
            administratorCardsBalanceFragment.btnAccept = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
