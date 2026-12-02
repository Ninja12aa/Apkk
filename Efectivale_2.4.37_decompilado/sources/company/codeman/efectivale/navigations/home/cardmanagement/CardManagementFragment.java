package company.codeman.efectivale.navigations.home.cardmanagement;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.navigations.home.cardmanagement.beans.OnRecoverNipListener;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.CustomDialogs.ChangeNipPassDialogFragment;
import company.codeman.efectivale.utils.CustomDialogs.RecoverNipDialogFragment;
import company.codeman.efectivale.utils.CustomDialogs.TermsAndConditionsProgramFragment;
import company.codeman.efectivale.utils.DialogBuilder;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CardManagementFragment extends CardManagementHeaderFragment implements OnRecoverNipListener, ChangeNipPassDialogFragment.OnChangeListener {
    private ChangeNipPassDialogFragment changeNipPassDialogFragment;
    private DataCards dataCards;

    @BindView
    ImageView imgConsultaTerminosPrograma;

    @BindView
    ImageView imgConsultaTerminosProtect;

    @BindView
    View lineBelowBalance;

    @BindView
    View lineBelowBlock;

    @BindView
    View lineBelowCancelPantry;

    @BindView
    View lineBelowRecover;

    @BindView
    View lineBelowReplacement;

    @BindView
    LinearLayout llManageCardUser;
    private RecoverNipDialogFragment recoverNipDialogFragment;

    @BindView
    RelativeLayout rlCancelPantry;

    @BindView
    RelativeLayout rlCardBalance;

    @BindView
    RelativeLayout rlCardBlock;

    @BindView
    RelativeLayout rlCardChangeNip;

    @BindView
    RelativeLayout rlCardRecoverNip;

    @BindView
    RelativeLayout rlCardReplacement;

    @BindView
    LinearLayout rlConsultaTerminosPrograma;

    @BindView
    RelativeLayout rlDeleteCard;
    private int statusBlock;

    @BindView
    EfectivaleTextView tvCardBlock;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvConsultaTerminosGadgets;

    @BindView
    EfectivaleTextView tvUnasignCard;
    private DialogBuilder.AlertAction blockCard = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardManagementFragment.1
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((CardManagementActivity) CardManagementFragment.this.getActivity()).sendCardBlockRequest(CardManagementFragment.this.statusBlock);
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }
    };
    private DialogBuilder.AlertAction deleteCard = new DialogBuilder.AlertAction() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.CardManagementFragment.2
        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void PositiveMethod(DialogInterface dialogInterface, int i6) {
            ((CardManagementActivity) CardManagementFragment.this.getActivity()).sendRequestUnasignCard();
            dialogInterface.dismiss();
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void onCancel() {
        }

        @Override // company.codeman.efectivale.utils.DialogBuilder.AlertAction
        public void NegativeMethod(DialogInterface dialogInterface, int i6) {
        }
    };
    private View.OnClickListener clickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.cardmanagement.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CardManagementFragment.this.lambda$new$0(view);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        String string;
        String string2;
        switch (view.getId()) {
            case R.id.img_consulta_terminos_programa /* 2131362235 */:
                try {
                    TermsAndConditionsProgramFragment termsAndConditionsProgramFragment = new TermsAndConditionsProgramFragment(2, this.dataCards.getProgramaPrecio(), this.dataCards.getProgramaPrecioLetra());
                    sendDataCardBundle(termsAndConditionsProgramFragment);
                    ((CardManagementActivity) getActivity()).startNextFragment(termsAndConditionsProgramFragment);
                    return;
                } catch (Exception e6) {
                    Log.i("Error switch click", "Desc: " + e6.getLocalizedMessage());
                    return;
                }
            case R.id.img_consulta_terminos_protect /* 2131362236 */:
                try {
                    TermsAndConditionsProgramFragment termsAndConditionsProgramFragment2 = new TermsAndConditionsProgramFragment(3, this.dataCards.getPrecioProtect(), this.dataCards.getPrecioLetraProtect());
                    sendDataCardBundle(termsAndConditionsProgramFragment2);
                    ((CardManagementActivity) getActivity()).startNextFragment(termsAndConditionsProgramFragment2);
                    return;
                } catch (Exception e7) {
                    Log.i("Error switch click", "Desc: " + e7.getLocalizedMessage());
                    return;
                }
            case R.id.rl_card_balance /* 2131362648 */:
                CardBalanceFragment cardBalanceFragment = new CardBalanceFragment();
                sendDataCardBundle(cardBalanceFragment);
                ((CardManagementActivity) getActivity()).startNextFragment(cardBalanceFragment);
                return;
            case R.id.rl_card_block /* 2131362649 */:
                if (this.dataCards.getStatus() == 5 && this.dataCards.getCardType() == 8) {
                    DialogBuilder.a("Efectitag suspendido por falta de pago de renta mensual, favor de contactar a su administrador", "ACEPTAR", getContext(), false);
                    return;
                }
                if (this.dataCards.getStatus() == 4 && this.dataCards.getCardType() == 8) {
                    DialogBuilder.a("Efectitag bloqueado por seguridad, favor de contactar a su administrador", "ACEPTAR", getContext(), false);
                    return;
                }
                if (this.dataCards.getStatus() == 2) {
                    this.statusBlock = 1;
                    if (this.dataCards.getCardType() == 8) {
                        string = getString(R.string.label_question_disblock_tag);
                    } else {
                        string = getString(R.string.label_question_disblock_card);
                    }
                } else {
                    if (this.dataCards.getCardType() == 8) {
                        string = getString(R.string.label_question_block_tag);
                    } else {
                        string = getString(R.string.label_question_block_card);
                    }
                    this.statusBlock = 2;
                }
                DialogBuilder.g(string, getString(R.string.action_accept), getString(R.string.action_cancel), getActivity(), false, this.blockCard);
                return;
            case R.id.rl_card_cancel_pantry /* 2131362650 */:
            case R.id.rl_card_replacement /* 2131362659 */:
                CardReplacementFragment cardReplacementFragment = new CardReplacementFragment();
                sendDataCardBundle(cardReplacementFragment);
                ((CardManagementActivity) getActivity()).startNextFragment(cardReplacementFragment);
                return;
            case R.id.rl_card_change_nip /* 2131362651 */:
                ChangeNipPassDialogFragment E = ChangeNipPassDialogFragment.E(true, getString(R.string.label_change_nip), getString(R.string.label_password_enter), getString(R.string.label_new_nip), getString(R.string.label_confirm_nip), getString(R.string.action_change_NIP), false);
                this.changeNipPassDialogFragment = E;
                E.F(this);
                this.changeNipPassDialogFragment.C(getFragmentManager(), "DIALOG_CHANGE");
                return;
            case R.id.rl_card_delete /* 2131362653 */:
                if (this.dataCards.getCardType() == 8) {
                    string2 = getString(R.string.label_question_tag_delete);
                } else {
                    string2 = getString(R.string.label_question_card_delete);
                }
                DialogBuilder.g(string2, getString(R.string.action_accept), getString(R.string.action_cancel), getActivity(), false, this.deleteCard);
                return;
            case R.id.rl_card_recover_nip /* 2131362658 */:
                RecoverNipDialogFragment E2 = RecoverNipDialogFragment.E(getString(R.string.label_recover_NIP), getString(R.string.label_enter_password), getString(R.string.label_btn_recover_NIP), false);
                this.recoverNipDialogFragment = E2;
                E2.F(this);
                this.recoverNipDialogFragment.C(getFragmentManager(), "DIALOG_RECOVER_NIP");
                return;
            case R.id.tv_consulta_terminos_gadgets /* 2131362962 */:
                try {
                    TermsAndConditionsProgramFragment termsAndConditionsProgramFragment3 = new TermsAndConditionsProgramFragment(4, this.dataCards.getPrecioGadgets(), this.dataCards.getPrecioLetraGadgets());
                    sendDataCardBundle(termsAndConditionsProgramFragment3);
                    ((CardManagementActivity) getActivity()).startNextFragment(termsAndConditionsProgramFragment3);
                    return;
                } catch (Exception e8) {
                    Log.i("Error switch click", "Desc: " + e8.getLocalizedMessage());
                    return;
                }
            default:
                return;
        }
    }

    private void sendDataCardBundle(Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("ARG_DATA_CARD_MANAGEMENT", this.dataCards);
        fragment.setArguments(bundle);
    }

    public void blockCard(int i6, int i7) {
        if (i6 != 1) {
            if (i6 == 2) {
                if (this.dataCards.getCardType() == 8) {
                    this.tvCardBlock.setText(getString(R.string.label_tag_on));
                } else {
                    this.tvCardBlock.setText(getString(R.string.label_card_unlock));
                }
            }
        } else if (this.dataCards.getCardType() == 8) {
            this.tvCardBlock.setText(getString(R.string.label_tag_off));
        } else {
            this.tvCardBlock.setText(getString(R.string.label_card_block));
        }
        setDataCard(i6, i7);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_card_manager;
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (CardManagementModel.getInstance().getDataCards() != null) {
            DataCards dataCards = CardManagementModel.getInstance().getDataCards();
            this.dataCards = dataCards;
            if (dataCards.getStatus() == 3) {
                if (this.dataCards.getCardType() == 8) {
                    this.tvCardBlocked.setText(getString(R.string.label_tag_cancel));
                } else {
                    this.tvCardBlocked.setText(getString(R.string.label_card_cancel));
                }
                this.rlCardBlock.setVisibility(8);
                this.rlCardBalance.setVisibility(8);
                this.rlCardReplacement.setVisibility(8);
                this.rlCardRecoverNip.setVisibility(8);
                this.rlDeleteCard.setVisibility(0);
                this.lineBelowBlock.setVisibility(8);
                this.lineBelowBalance.setVisibility(8);
                this.lineBelowReplacement.setVisibility(8);
                this.lineBelowRecover.setVisibility(8);
                this.rlCancelPantry.setVisibility(8);
                this.lineBelowCancelPantry.setVisibility(8);
            } else {
                this.rlCardChangeNip.setVisibility(8);
                switch (this.dataCards.getCardType()) {
                    case 2:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        break;
                    case 3:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        break;
                    case 4:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        this.rlCardBlock.setVisibility(8);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBlock.setVisibility(8);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        if (this.dataCards.isTienePrograma()) {
                            this.imgConsultaTerminosPrograma.setVisibility(0);
                        }
                        if (this.dataCards.isTieneProtect()) {
                            this.imgConsultaTerminosProtect.setVisibility(0);
                        }
                        if (this.dataCards.isTieneGadgets()) {
                            this.tvConsultaTerminosGadgets.setVisibility(0);
                            EfectivaleTextView efectivaleTextView = this.tvConsultaTerminosGadgets;
                            efectivaleTextView.setPaintFlags(efectivaleTextView.getPaintFlags() | 8);
                            break;
                        }
                        break;
                    case 5:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        break;
                    case 6:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        if (this.dataCards.isTienePrograma()) {
                            this.imgConsultaTerminosPrograma.setVisibility(0);
                        }
                        if (this.dataCards.isTieneProtect()) {
                            this.imgConsultaTerminosProtect.setVisibility(0);
                        }
                        if (this.dataCards.isTieneGadgets()) {
                            this.tvConsultaTerminosGadgets.setVisibility(0);
                            EfectivaleTextView efectivaleTextView2 = this.tvConsultaTerminosGadgets;
                            efectivaleTextView2.setPaintFlags(efectivaleTextView2.getPaintFlags() | 8);
                        }
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(0);
                        this.lineBelowCancelPantry.setVisibility(0);
                        this.lineBelowReplacement.setVisibility(8);
                        break;
                    case 7:
                        this.tvCardBlock.setText("Inactivar tarjeta");
                        this.tvCardNumber.setText("Número de tarjeta");
                        this.tvUnasignCard.setText("Desvincular tarjeta");
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        break;
                    case 8:
                        if (this.dataCards.getStatus() == 4) {
                            this.tvCardBlocked.setText("BLOQUEADO");
                        } else if (this.dataCards.getStatus() == 5) {
                            this.tvCardBlocked.setText("SUSPENDIDO");
                        }
                        this.tvCardBlock.setText("Inactivar efectitag");
                        this.tvCardNumber.setText("Número de Efectitag");
                        this.tvUnasignCard.setText("Desvincular efectitag");
                        this.rlCardBlock.setVisibility(0);
                        this.rlCardBalance.setVisibility(8);
                        this.rlCardReplacement.setVisibility(8);
                        this.rlCardRecoverNip.setVisibility(8);
                        this.rlDeleteCard.setVisibility(0);
                        this.lineBelowBalance.setVisibility(8);
                        this.lineBelowReplacement.setVisibility(8);
                        this.lineBelowRecover.setVisibility(8);
                        this.rlCancelPantry.setVisibility(8);
                        this.lineBelowCancelPantry.setVisibility(8);
                        break;
                }
                if (this.dataCards.getStatus() == 2) {
                    if (this.dataCards.getCardType() == 8) {
                        this.tvCardBlock.setText(getString(R.string.label_tag_on));
                    } else {
                        this.tvCardBlock.setText(getString(R.string.label_card_unlock));
                    }
                }
            }
        }
        this.rlCardBlock.setOnClickListener(this.clickListener);
        this.rlCardBalance.setOnClickListener(this.clickListener);
        this.rlCardChangeNip.setOnClickListener(this.clickListener);
        this.rlCardRecoverNip.setOnClickListener(this.clickListener);
        this.rlCardReplacement.setOnClickListener(this.clickListener);
        this.rlDeleteCard.setOnClickListener(this.clickListener);
        this.rlCancelPantry.setOnClickListener(this.clickListener);
        this.imgConsultaTerminosPrograma.setOnClickListener(this.clickListener);
        this.imgConsultaTerminosProtect.setOnClickListener(this.clickListener);
        this.tvConsultaTerminosGadgets.setOnClickListener(this.clickListener);
        this.tvCardBlocked.setTextColor(ContextCompat.c(getActivity(), R.color.colorPrimary));
    }

    @Override // company.codeman.efectivale.utils.CustomDialogs.ChangeNipPassDialogFragment.OnChangeListener
    public void onChange(String str, String str2) {
        ((CardManagementActivity) getActivity()).sendChangeNipRequest(str, str2);
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.beans.OnRecoverNipListener
    public void onRecoverNIP(String str) {
        ((CardManagementActivity) getActivity()).sendRecoverNipRequest(str);
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (CardManagementModel.getInstance().getDataCards() != null) {
            this.dataCards = CardManagementModel.getInstance().getDataCards();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.navigations.home.cardmanagement.CardManagementHeaderFragment, io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public CardManagementModel createPresentationModel() {
        return CardManagementModel.getInstance();
    }
}
