package company.codeman.efectivale.navigations.home.cardmanagement;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.UiThread;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementFragment_ViewBinding extends CardManagementHeaderFragment_ViewBinding {
    private CardManagementFragment target;

    @UiThread
    public CardManagementFragment_ViewBinding(CardManagementFragment cardManagementFragment, View view) {
        super(cardManagementFragment, view);
        this.target = cardManagementFragment;
        cardManagementFragment.rlCardBlock = (RelativeLayout) n0.a.c(view, R.id.rl_card_block, "field 'rlCardBlock'", RelativeLayout.class);
        cardManagementFragment.tvCardBlock = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_block, "field 'tvCardBlock'", EfectivaleTextView.class);
        cardManagementFragment.tvUnasignCard = (EfectivaleTextView) n0.a.c(view, R.id.tv_unasign_card, "field 'tvUnasignCard'", EfectivaleTextView.class);
        cardManagementFragment.tvCardNumber = (EfectivaleTextView) n0.a.c(view, R.id.tv_card_number, "field 'tvCardNumber'", EfectivaleTextView.class);
        cardManagementFragment.rlCardBalance = (RelativeLayout) n0.a.c(view, R.id.rl_card_balance, "field 'rlCardBalance'", RelativeLayout.class);
        cardManagementFragment.rlCardReplacement = (RelativeLayout) n0.a.c(view, R.id.rl_card_replacement, "field 'rlCardReplacement'", RelativeLayout.class);
        cardManagementFragment.rlCardRecoverNip = (RelativeLayout) n0.a.c(view, R.id.rl_card_recover_nip, "field 'rlCardRecoverNip'", RelativeLayout.class);
        cardManagementFragment.rlCardChangeNip = (RelativeLayout) n0.a.c(view, R.id.rl_card_change_nip, "field 'rlCardChangeNip'", RelativeLayout.class);
        cardManagementFragment.rlDeleteCard = (RelativeLayout) n0.a.c(view, R.id.rl_card_delete, "field 'rlDeleteCard'", RelativeLayout.class);
        cardManagementFragment.rlCancelPantry = (RelativeLayout) n0.a.c(view, R.id.rl_card_cancel_pantry, "field 'rlCancelPantry'", RelativeLayout.class);
        cardManagementFragment.lineBelowBalance = n0.a.b(view, R.id.line_below_balance, "field 'lineBelowBalance'");
        cardManagementFragment.lineBelowReplacement = n0.a.b(view, R.id.line_below_replacement, "field 'lineBelowReplacement'");
        cardManagementFragment.lineBelowRecover = n0.a.b(view, R.id.line_below_recover_nip, "field 'lineBelowRecover'");
        cardManagementFragment.lineBelowBlock = n0.a.b(view, R.id.line_below_block, "field 'lineBelowBlock'");
        cardManagementFragment.lineBelowCancelPantry = n0.a.b(view, R.id.line_below_cancel_pantry, "field 'lineBelowCancelPantry'");
        cardManagementFragment.rlConsultaTerminosPrograma = (LinearLayout) n0.a.c(view, R.id.rl_consulta_terminos_programa, "field 'rlConsultaTerminosPrograma'", LinearLayout.class);
        cardManagementFragment.imgConsultaTerminosPrograma = (ImageView) n0.a.c(view, R.id.img_consulta_terminos_programa, "field 'imgConsultaTerminosPrograma'", ImageView.class);
        cardManagementFragment.imgConsultaTerminosProtect = (ImageView) n0.a.c(view, R.id.img_consulta_terminos_protect, "field 'imgConsultaTerminosProtect'", ImageView.class);
        cardManagementFragment.tvConsultaTerminosGadgets = (EfectivaleTextView) n0.a.c(view, R.id.tv_consulta_terminos_gadgets, "field 'tvConsultaTerminosGadgets'", EfectivaleTextView.class);
        cardManagementFragment.llManageCardUser = (LinearLayout) n0.a.c(view, R.id.ll_manage_card_user, "field 'llManageCardUser'", LinearLayout.class);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment_ViewBinding
    public void unbind() {
        CardManagementFragment cardManagementFragment = this.target;
        if (cardManagementFragment != null) {
            this.target = null;
            cardManagementFragment.rlCardBlock = null;
            cardManagementFragment.tvCardBlock = null;
            cardManagementFragment.tvUnasignCard = null;
            cardManagementFragment.tvCardNumber = null;
            cardManagementFragment.rlCardBalance = null;
            cardManagementFragment.rlCardReplacement = null;
            cardManagementFragment.rlCardRecoverNip = null;
            cardManagementFragment.rlCardChangeNip = null;
            cardManagementFragment.rlDeleteCard = null;
            cardManagementFragment.rlCancelPantry = null;
            cardManagementFragment.lineBelowBalance = null;
            cardManagementFragment.lineBelowReplacement = null;
            cardManagementFragment.lineBelowRecover = null;
            cardManagementFragment.lineBelowBlock = null;
            cardManagementFragment.lineBelowCancelPantry = null;
            cardManagementFragment.rlConsultaTerminosPrograma = null;
            cardManagementFragment.imgConsultaTerminosPrograma = null;
            cardManagementFragment.imgConsultaTerminosProtect = null;
            cardManagementFragment.tvConsultaTerminosGadgets = null;
            cardManagementFragment.llManageCardUser = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
