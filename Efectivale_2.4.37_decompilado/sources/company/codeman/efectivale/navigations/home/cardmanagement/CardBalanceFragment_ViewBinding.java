package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.UiThread;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardBalanceFragment_ViewBinding extends CardManagementHeaderFragment_ViewBinding {
    private CardBalanceFragment target;

    @UiThread
    public CardBalanceFragment_ViewBinding(CardBalanceFragment cardBalanceFragment, View view) {
        super(cardBalanceFragment, view);
        this.target = cardBalanceFragment;
        cardBalanceFragment.tilReason = (TextInputLayout) n0.a.c(view, R.id.label_reason, "field 'tilReason'", TextInputLayout.class);
        cardBalanceFragment.etReason = (EfectivaleEditText) n0.a.c(view, R.id.tv_reason, "field 'etReason'", EfectivaleEditText.class);
        cardBalanceFragment.llErrorReason = (LinearLayout) n0.a.c(view, R.id.ll_error_reason, "field 'llErrorReason'", LinearLayout.class);
        cardBalanceFragment.tilRequest = (TextInputLayout) n0.a.c(view, R.id.label_amount_request, "field 'tilRequest'", TextInputLayout.class);
        cardBalanceFragment.etRequest = (EfectivaleEditText) n0.a.c(view, R.id.tv_amount_request, "field 'etRequest'", EfectivaleEditText.class);
        cardBalanceFragment.llErrorRequest = (LinearLayout) n0.a.c(view, R.id.ll_error_amount, "field 'llErrorRequest'", LinearLayout.class);
        cardBalanceFragment.btnCancel = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_amount, "field 'btnCancel'", EfectivaleButton.class);
        cardBalanceFragment.btnAccept = (EfectivaleButton) n0.a.c(view, R.id.btn_accept_amount, "field 'btnAccept'", EfectivaleButton.class);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment_ViewBinding
    public void unbind() {
        CardBalanceFragment cardBalanceFragment = this.target;
        if (cardBalanceFragment != null) {
            this.target = null;
            cardBalanceFragment.tilReason = null;
            cardBalanceFragment.etReason = null;
            cardBalanceFragment.llErrorReason = null;
            cardBalanceFragment.tilRequest = null;
            cardBalanceFragment.etRequest = null;
            cardBalanceFragment.llErrorRequest = null;
            cardBalanceFragment.btnCancel = null;
            cardBalanceFragment.btnAccept = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
