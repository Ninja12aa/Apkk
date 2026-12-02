package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import androidx.annotation.UiThread;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardReplacementFragment_ViewBinding extends CardManagementHeaderFragment_ViewBinding {
    private CardReplacementFragment target;

    @UiThread
    public CardReplacementFragment_ViewBinding(CardReplacementFragment cardReplacementFragment, View view) {
        super(cardReplacementFragment, view);
        this.target = cardReplacementFragment;
        cardReplacementFragment.spReason = (Spinner) n0.a.c(view, R.id.sp_reason, "field 'spReason'", Spinner.class);
        cardReplacementFragment.tilDescription = (TextInputLayout) n0.a.c(view, R.id.til_description, "field 'tilDescription'", TextInputLayout.class);
        cardReplacementFragment.etDescription = (EfectivaleEditText) n0.a.c(view, R.id.et_description, "field 'etDescription'", EfectivaleEditText.class);
        cardReplacementFragment.llDescriptionError = (LinearLayout) n0.a.c(view, R.id.ll_description_error, "field 'llDescriptionError'", LinearLayout.class);
        cardReplacementFragment.rlReason = (RelativeLayout) n0.a.c(view, R.id.rl_reason, "field 'rlReason'", RelativeLayout.class);
        cardReplacementFragment.btnCancelReplacement = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_replacement, "field 'btnCancelReplacement'", EfectivaleButton.class);
        cardReplacementFragment.btnRequestReplacement = (EfectivaleButton) n0.a.c(view, R.id.btn_request_replacement, "field 'btnRequestReplacement'", EfectivaleButton.class);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment_ViewBinding
    public void unbind() {
        CardReplacementFragment cardReplacementFragment = this.target;
        if (cardReplacementFragment != null) {
            this.target = null;
            cardReplacementFragment.spReason = null;
            cardReplacementFragment.tilDescription = null;
            cardReplacementFragment.etDescription = null;
            cardReplacementFragment.llDescriptionError = null;
            cardReplacementFragment.rlReason = null;
            cardReplacementFragment.btnCancelReplacement = null;
            cardReplacementFragment.btnRequestReplacement = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
