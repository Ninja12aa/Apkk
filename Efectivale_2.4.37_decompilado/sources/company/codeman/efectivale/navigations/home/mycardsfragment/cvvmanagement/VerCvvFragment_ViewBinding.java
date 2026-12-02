package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import company.codeman.efectivale.R;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class VerCvvFragment_ViewBinding implements Unbinder {
    private VerCvvFragment target;

    @UiThread
    public VerCvvFragment_ViewBinding(VerCvvFragment verCvvFragment, View view) {
        this.target = verCvvFragment;
        verCvvFragment.imgCard = (ImageView) n0.a.c(view, R.id.img_card, "field 'imgCard'", ImageView.class);
        verCvvFragment.imgTimer = (ImageView) n0.a.c(view, R.id.img_timer, "field 'imgTimer'", ImageView.class);
        verCvvFragment.redCardContiner = (ImageView) n0.a.c(view, R.id.img_red_continer, "field 'redCardContiner'", ImageView.class);
        verCvvFragment.yellowCardContiner = (ImageView) n0.a.c(view, R.id.img_yellow_continer, "field 'yellowCardContiner'", ImageView.class);
        verCvvFragment.blackCardContiner = (ImageView) n0.a.c(view, R.id.img_black_continer, "field 'blackCardContiner'", ImageView.class);
        verCvvFragment.blueCardContiner = (ImageView) n0.a.c(view, R.id.img_blue_continer, "field 'blueCardContiner'", ImageView.class);
        verCvvFragment.digitalCardContiner = (ImageView) n0.a.c(view, R.id.img_digital_continer, "field 'digitalCardContiner'", ImageView.class);
        verCvvFragment.title = (EfectivaleTextView) n0.a.c(view, R.id.tv_manage, "field 'title'", EfectivaleTextView.class);
        verCvvFragment.BtnCvv = (EfectivaleTextView) n0.a.c(view, R.id.text_show, "field 'BtnCvv'", EfectivaleTextView.class);
        verCvvFragment.txtTimer = (EfectivaleTextView) n0.a.c(view, R.id.text_timer, "field 'txtTimer'", EfectivaleTextView.class);
        verCvvFragment.textInfoCod = (EfectivaleTextView) n0.a.c(view, R.id.text_info_cod, "field 'textInfoCod'", EfectivaleTextView.class);
        verCvvFragment.txtInfo = (EfectivaleTextView) n0.a.c(view, R.id.text_info, "field 'txtInfo'", EfectivaleTextView.class);
        verCvvFragment.txtInfo2 = (EfectivaleTextView) n0.a.c(view, R.id.text_info2, "field 'txtInfo2'", EfectivaleTextView.class);
        verCvvFragment.cvvText = (EfectivaleTextView) n0.a.c(view, R.id.cvv_text, "field 'cvvText'", EfectivaleTextView.class);
        verCvvFragment.rlCodVerifyCont = (RelativeLayout) n0.a.c(view, R.id.rl_verify_cod_cont, "field 'rlCodVerifyCont'", RelativeLayout.class);
        verCvvFragment.cardNumber = (EfectivaleTextView) n0.a.c(view, R.id.real_number_card_chip, "field 'cardNumber'", EfectivaleTextView.class);
        verCvvFragment.btnCancelCod = (EfectivaleButton) n0.a.c(view, R.id.btn_cancel_cod, "field 'btnCancelCod'", EfectivaleButton.class);
        verCvvFragment.btnContinueCod = (EfectivaleButton) n0.a.c(view, R.id.btn_button_continue_cod, "field 'btnContinueCod'", EfectivaleButton.class);
        verCvvFragment.etCodigo = (EfectivaleEditText) n0.a.c(view, R.id.et_verify_cod, "field 'etCodigo'", EfectivaleEditText.class);
    }

    @CallSuper
    public void unbind() {
        VerCvvFragment verCvvFragment = this.target;
        if (verCvvFragment != null) {
            this.target = null;
            verCvvFragment.imgCard = null;
            verCvvFragment.imgTimer = null;
            verCvvFragment.redCardContiner = null;
            verCvvFragment.yellowCardContiner = null;
            verCvvFragment.blackCardContiner = null;
            verCvvFragment.blueCardContiner = null;
            verCvvFragment.digitalCardContiner = null;
            verCvvFragment.title = null;
            verCvvFragment.BtnCvv = null;
            verCvvFragment.txtTimer = null;
            verCvvFragment.textInfoCod = null;
            verCvvFragment.txtInfo = null;
            verCvvFragment.txtInfo2 = null;
            verCvvFragment.cvvText = null;
            verCvvFragment.rlCodVerifyCont = null;
            verCvvFragment.cardNumber = null;
            verCvvFragment.btnCancelCod = null;
            verCvvFragment.btnContinueCod = null;
            verCvvFragment.etCodigo = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
