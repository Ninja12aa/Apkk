package company.codeman.efectivale.navigations.home.administratorscards.changecardparameters;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import androidx.annotation.NonNull;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest;
import company.codeman.efectivale.connection.interactors.beans.responses.GetCardsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.GetParametersResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.LastTransactionsResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.SearchCardResponse;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsModel;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsPresenter;
import company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView;
import company.codeman.efectivale.navigations.home.administratorscards.beans.GetCards;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.ChargeFrequency;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DailyCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DaysOfCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.MonthlyCharge;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ChangeCardParametersFragment extends BaseFragmentMVP<AdministratorCardsModel, AdministratorCardsView, AdministratorCardsPresenter> implements AdministratorCardsView {
    MonthlyCharge amountByCharge;

    @BindView
    EfectivaleButton btnSaveParameters;
    GetCards card;
    ChargeFrequency chargeFrequency;

    @BindView
    CheckBox checkBoxFriday;

    @BindView
    CheckBox checkBoxMonday;

    @BindView
    CheckBox checkBoxSaturday;

    @BindView
    CheckBox checkBoxSunday;

    @BindView
    CheckBox checkBoxThursday;

    @BindView
    CheckBox checkBoxTuesday;

    @BindView
    CheckBox checkBoxWednesday;
    DailyCharge dailyCharge;
    DaysOfCharge daysOfCharge;
    List<Boolean> daysOfChargeList;

    @BindView
    EfectivaleEditText etAmountConsumption;

    @BindView
    EfectivaleTextView etAmountConsumptionError;

    @BindView
    EfectivaleEditText etChargeAmountConsumption;

    @BindView
    EfectivaleEditText etConsumptionFrequency;

    @BindView
    EfectivaleEditText etConsumptionFrequency2;

    @BindView
    EfectivaleEditText etDispersionMontoField;

    @BindView
    EfectivaleTextView etErrorDispersion;

    @BindView
    EfectivaleTextView etErrorHorario;

    @BindView
    EfectivaleTextView etErrorParametroPerValor1;

    @BindView
    EfectivaleTextView etErrorPlacasField;

    @BindView
    EfectivaleTextView etErrorUser;

    @BindView
    EfectivaleTextView etFrequencyConsumptionTitle;

    @BindView
    EfectivaleEditText etHorarioField;

    @BindView
    EfectivaleEditText etHorarioField2;

    @BindView
    EfectivaleEditText etListaEstacionesField;

    @BindView
    EfectivaleEditText etMaxLitros;

    @BindView
    EfectivaleEditText etMonthlyAmountConsumption;

    @BindView
    EfectivaleEditText etParamatroPer1Field;

    @BindView
    EfectivaleEditText etParamatroPer1ValorField;

    @BindView
    EfectivaleEditText etParamatroPer2Field;

    @BindView
    EfectivaleEditText etParamatroPer2ValorField;

    @BindView
    EfectivaleEditText etParamatroPer3Field;

    @BindView
    EfectivaleEditText etParamatroPer3ValorField;

    @BindView
    EfectivaleEditText etPlacasField;

    @BindView
    EfectivaleEditText etUserField;

    @BindView
    ImageView imgCardParameters;

    @BindView
    ImageView ivStatusCardParameters;

    @BindView
    EfectivaleTextView lblCardNumberParameters;

    @BindView
    EfectivaleTextView lblCardStatus;

    @BindView
    LinearLayout llAskPlates;

    @BindView
    LinearLayout llAskempleado;

    @BindView
    LinearLayout llChargeErrorConsumption;

    @BindView
    LinearLayout llConsumeDiasFestivos;

    @BindView
    LinearLayout llDispersionContiner;

    @BindView
    LinearLayout llErrorCapacidadTanque;

    @BindView
    LinearLayout llErrorConsumption;

    @BindView
    LinearLayout llErrorConsumptionFrequency;

    @BindView
    LinearLayout llErrorDispersionMontoField;

    @BindView
    LinearLayout llErrorHorario;

    @BindView
    LinearLayout llErrorListaEstaciones;

    @BindView
    LinearLayout llErrorParamatroPer2ValorField;

    @BindView
    LinearLayout llErrorParamatroPer3ValorField;

    @BindView
    LinearLayout llErrorParametroPer1;

    @BindView
    LinearLayout llErrorParametroPer2;

    @BindView
    LinearLayout llErrorParametroPer3;

    @BindView
    LinearLayout llErrorParametroPerValor1;

    @BindView
    LinearLayout llErrorPlacasField;

    @BindView
    LinearLayout llErrorUser;

    @BindView
    LinearLayout llErrorWeekConsumption;

    @BindView
    LinearLayout llMonthlyErrorConsumption;

    @BindView
    LinearLayout llSwitchParamatroPer1;

    @BindView
    LinearLayout llSwitchParamatroPer2;

    @BindView
    LinearLayout llSwitchParamatroPer3;

    @BindView
    LinearLayout llWeeklyConsumptionParent;
    MonthlyCharge monthlyCharge;
    private ProgressDialog progressDialog;

    @BindView
    RadioButton radioAcumulacionSaldo;

    @BindView
    RadioButton radioComDiesel;

    @BindView
    RadioButton radioComGaslp;

    @BindView
    RadioButton radioComMagna;

    @BindView
    RadioButton radioComPremium;

    @BindView
    RadioButton radioComTodos;

    @BindView
    RadioButton radioComplementoSaldo;

    @BindView
    RadioButton radioEstacionesLista;

    @BindView
    RadioButton radioEstacionesNoLista;

    @BindView
    RadioButton radioEstacionesTodas;

    @BindView
    RadioButton radioOdoDes;

    @BindView
    RadioButton radioOdoNo;

    @BindView
    RadioButton radioOdoSi;

    @BindView
    RadioButton radioPDiario;

    @BindView
    RadioButton radioPMensual;

    @BindView
    RadioButton radioPQuincenal;

    @BindView
    RadioButton radioPSemanal;

    @BindView
    RadioButton radioPSinLimites;

    @BindView
    RelativeLayout rlAskOdometro;

    @BindView
    RelativeLayout rlCapacidadTanque;

    @BindView
    RelativeLayout rlChargeAmountConsumption;

    @BindView
    RelativeLayout rlChargeConsumption;

    @BindView
    RelativeLayout rlConsumeDiasFestivos;

    @BindView
    RelativeLayout rlConsumptionFrequency;

    @BindView
    RelativeLayout rlDailyAmountConsumption;

    @BindView
    RelativeLayout rlDispersionRadios;

    @BindView
    RelativeLayout rlEstacionesPermitidas;

    @BindView
    RelativeLayout rlHorario;

    @BindView
    RelativeLayout rlHorarioField;

    @BindView
    RelativeLayout rlListaEstaciones;

    @BindView
    RelativeLayout rlMaxLitros;

    @BindView
    RelativeLayout rlMonthlyAmountConsumption;

    @BindView
    RelativeLayout rlMonthlyConsumption;

    @BindView
    RelativeLayout rlParamatroPer2;

    @BindView
    RelativeLayout rlParamatroPer3;

    @BindView
    RelativeLayout rlParamatrosPers;

    @BindView
    RelativeLayout rlPeriocidad;

    @BindView
    RelativeLayout rlPlacas;

    @BindView
    RelativeLayout rlPlacasField;

    @BindView
    RelativeLayout rlTipoCombustible;

    @BindView
    RelativeLayout rlUser;

    @BindView
    RelativeLayout rlWeeklyConsumption;

    @BindView
    ScrollView scrollMainView;

    @BindView
    Switch switchAskEmpleado;

    @BindView
    Switch switchAskPlates;

    @BindView
    Switch switchCapacidadTanque;

    @BindView
    Switch switchChargeConsumption;

    @BindView
    Switch switchConsumeDiasFestivos;

    @BindView
    Switch switchConsumptionFrequency;

    @BindView
    Switch switchDailyConsumption;

    @BindView
    Switch switchDispersion;

    @BindView
    Switch switchHorario;

    @BindView
    Switch switchMonthlyConsumption;

    @BindView
    Switch switchParamatroPer1;

    @BindView
    Switch switchParamatroPer2;

    @BindView
    Switch switchParamatroPer3;

    @BindView
    Switch switchPlacas;

    @BindView
    Switch switchWeeklyConsumption;

    @BindView
    TextInputLayout tilAmountConsumption;

    @BindView
    TextInputLayout tilChargeAmountConsumption;

    @BindView
    TextInputLayout tilConsumptionFrequency;

    @BindView
    TextInputLayout tilConsumptionFrequency2;

    @BindView
    TextInputLayout tilDispersionMontoField;

    @BindView
    TextInputLayout tilHorarioField;

    @BindView
    TextInputLayout tilHorarioField2;

    @BindView
    TextInputLayout tilMaxLitros;

    @BindView
    TextInputLayout tilMonthlyAmountConsumption;

    @BindView
    TextInputLayout tilParamatroPer1Field;

    @BindView
    TextInputLayout tilParamatroPer1ValorField;

    @BindView
    TextInputLayout tilParamatroPer2Field;

    @BindView
    TextInputLayout tilParamatroPer2ValorField;

    @BindView
    TextInputLayout tilParamatroPer3Field;

    @BindView
    TextInputLayout tilParamatroPer3ValorField;

    @BindView
    TextInputLayout tilPlacasField;

    @BindView
    TextInputLayout tilUserField;

    @BindView
    EfectivaleTextView tvCardBalanceParameters;

    @BindView
    EfectivaleTextView tvCardNumber;

    @BindView
    EfectivaleTextView tvClientNameParameters;

    @BindView
    EfectivaleTextView tvConsumoSemanalTitle;

    @BindView
    EfectivaleTextView tvDailyConsumptionTittle;

    @BindView
    EfectivaleTextView tvHorario24;

    @BindView
    EfectivaleTextView tvHorarioTitle;

    @BindView
    EfectivaleTextView tvNoDispersion;

    @BindView
    EfectivaleTextView tvNoLimitCapacidadTanque;

    @BindView
    EfectivaleTextView tvNoLimitChargeConsumption;

    @BindView
    EfectivaleTextView tvNoLimitDailyConsumption;

    @BindView
    EfectivaleTextView tvNoLimitMonthlyConsumption;

    @BindView
    EfectivaleTextView tvNoRestrictionsConsumptionFrequency;

    @BindView
    EfectivaleTextView tvPlacasComodin;

    @BindView
    EfectivaleTextView tvPlatesNumber;

    @BindView
    EfectivaleTextView tvSwitchCapacidadTanqueTitle;
    String usuario = "";
    String placas = "";
    private int cardType = 0;
    private View.OnClickListener onClickRadioListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.9
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            switch (view.getId()) {
                case R.id.radio_acumulacion_saldo /* 2131362607 */:
                    ChangeCardParametersFragment.this.radioAcumulacionSaldo.setChecked(true);
                    ChangeCardParametersFragment.this.radioComplementoSaldo.setChecked(false);
                    return;
                case R.id.radio_com_diesel /* 2131362608 */:
                    ChangeCardParametersFragment.this.radioComTodos.setChecked(false);
                    ChangeCardParametersFragment.this.radioComMagna.setChecked(false);
                    ChangeCardParametersFragment.this.radioComPremium.setChecked(false);
                    ChangeCardParametersFragment.this.radioComDiesel.setChecked(true);
                    ChangeCardParametersFragment.this.radioComGaslp.setChecked(false);
                    return;
                case R.id.radio_com_gaslp /* 2131362609 */:
                    ChangeCardParametersFragment.this.radioComTodos.setChecked(false);
                    ChangeCardParametersFragment.this.radioComMagna.setChecked(false);
                    ChangeCardParametersFragment.this.radioComPremium.setChecked(false);
                    ChangeCardParametersFragment.this.radioComDiesel.setChecked(false);
                    ChangeCardParametersFragment.this.radioComGaslp.setChecked(true);
                    return;
                case R.id.radio_com_magna /* 2131362610 */:
                    ChangeCardParametersFragment.this.radioComTodos.setChecked(false);
                    ChangeCardParametersFragment.this.radioComMagna.setChecked(true);
                    ChangeCardParametersFragment.this.radioComPremium.setChecked(false);
                    ChangeCardParametersFragment.this.radioComDiesel.setChecked(false);
                    ChangeCardParametersFragment.this.radioComGaslp.setChecked(false);
                    return;
                case R.id.radio_com_premium /* 2131362611 */:
                    ChangeCardParametersFragment.this.radioComTodos.setChecked(false);
                    ChangeCardParametersFragment.this.radioComMagna.setChecked(false);
                    ChangeCardParametersFragment.this.radioComPremium.setChecked(true);
                    ChangeCardParametersFragment.this.radioComDiesel.setChecked(false);
                    ChangeCardParametersFragment.this.radioComGaslp.setChecked(false);
                    return;
                case R.id.radio_com_todos /* 2131362612 */:
                    ChangeCardParametersFragment.this.radioComTodos.setChecked(true);
                    ChangeCardParametersFragment.this.radioComMagna.setChecked(false);
                    ChangeCardParametersFragment.this.radioComPremium.setChecked(false);
                    ChangeCardParametersFragment.this.radioComDiesel.setChecked(false);
                    ChangeCardParametersFragment.this.radioComGaslp.setChecked(false);
                    return;
                case R.id.radio_complemento_saldo /* 2131362613 */:
                    ChangeCardParametersFragment.this.radioAcumulacionSaldo.setChecked(false);
                    ChangeCardParametersFragment.this.radioComplementoSaldo.setChecked(true);
                    return;
                case R.id.radio_estaciones_lista /* 2131362614 */:
                    ChangeCardParametersFragment.this.radioEstacionesTodas.setChecked(false);
                    ChangeCardParametersFragment.this.radioEstacionesLista.setChecked(true);
                    ChangeCardParametersFragment.this.radioEstacionesNoLista.setChecked(false);
                    return;
                case R.id.radio_estaciones_no_lista /* 2131362615 */:
                    ChangeCardParametersFragment.this.radioEstacionesTodas.setChecked(false);
                    ChangeCardParametersFragment.this.radioEstacionesLista.setChecked(false);
                    ChangeCardParametersFragment.this.radioEstacionesNoLista.setChecked(true);
                    return;
                case R.id.radio_estaciones_todas /* 2131362616 */:
                    ChangeCardParametersFragment.this.radioEstacionesTodas.setChecked(true);
                    ChangeCardParametersFragment.this.radioEstacionesLista.setChecked(false);
                    ChangeCardParametersFragment.this.radioEstacionesNoLista.setChecked(false);
                    return;
                case R.id.radio_odo_no /* 2131362617 */:
                    ChangeCardParametersFragment.this.radioOdoSi.setChecked(false);
                    ChangeCardParametersFragment.this.radioOdoNo.setChecked(true);
                    ChangeCardParametersFragment.this.radioOdoDes.setChecked(false);
                    return;
                case R.id.radio_odo_res /* 2131362618 */:
                    ChangeCardParametersFragment.this.radioOdoSi.setChecked(false);
                    ChangeCardParametersFragment.this.radioOdoNo.setChecked(false);
                    ChangeCardParametersFragment.this.radioOdoDes.setChecked(true);
                    return;
                case R.id.radio_odo_si /* 2131362619 */:
                    ChangeCardParametersFragment.this.radioOdoSi.setChecked(true);
                    ChangeCardParametersFragment.this.radioOdoNo.setChecked(false);
                    ChangeCardParametersFragment.this.radioOdoDes.setChecked(false);
                    return;
                case R.id.radio_p_diario /* 2131362620 */:
                    ChangeCardParametersFragment.this.radioPDiario.setChecked(true);
                    ChangeCardParametersFragment.this.radioPSemanal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPQuincenal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPMensual.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSinLimites.setChecked(false);
                    return;
                case R.id.radio_p_mensual /* 2131362621 */:
                    ChangeCardParametersFragment.this.radioPDiario.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSemanal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPQuincenal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPMensual.setChecked(true);
                    ChangeCardParametersFragment.this.radioPSinLimites.setChecked(false);
                    return;
                case R.id.radio_p_quincenal /* 2131362622 */:
                    ChangeCardParametersFragment.this.radioPDiario.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSemanal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPQuincenal.setChecked(true);
                    ChangeCardParametersFragment.this.radioPMensual.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSinLimites.setChecked(false);
                    return;
                case R.id.radio_p_semanal /* 2131362623 */:
                    ChangeCardParametersFragment.this.radioPDiario.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSemanal.setChecked(true);
                    ChangeCardParametersFragment.this.radioPQuincenal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPMensual.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSinLimites.setChecked(false);
                    return;
                case R.id.radio_p_sin_limites /* 2131362624 */:
                    ChangeCardParametersFragment.this.radioPDiario.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSemanal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPQuincenal.setChecked(false);
                    ChangeCardParametersFragment.this.radioPMensual.setChecked(false);
                    ChangeCardParametersFragment.this.radioPSinLimites.setChecked(true);
                    return;
                default:
                    return;
            }
        }
    };
    private View.OnClickListener onClickSwitchListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.10
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_save_parameters) {
                if (id != R.id.switch_weekly_consumption) {
                    switch (id) {
                        case R.id.switch_capacidad_tanque /* 2131362811 */:
                            if (ChangeCardParametersFragment.this.switchCapacidadTanque.isChecked()) {
                                ChangeCardParametersFragment.this.tvNoLimitCapacidadTanque.setVisibility(8);
                                ChangeCardParametersFragment.this.tvSwitchCapacidadTanqueTitle.setText("Capacidad del tanque sin límite");
                                ChangeCardParametersFragment.this.rlMaxLitros.setVisibility(8);
                                return;
                            } else {
                                ChangeCardParametersFragment.this.tvNoLimitCapacidadTanque.setVisibility(8);
                                ChangeCardParametersFragment.this.tvSwitchCapacidadTanqueTitle.setText("Capacidad del tanque: ");
                                ChangeCardParametersFragment.this.rlMaxLitros.setVisibility(0);
                                return;
                            }
                        case R.id.switch_charge_consumption /* 2131362812 */:
                            if (ChangeCardParametersFragment.this.switchChargeConsumption.isChecked()) {
                                ChangeCardParametersFragment.this.rlChargeAmountConsumption.setVisibility(0);
                                ChangeCardParametersFragment.this.tvNoLimitChargeConsumption.setVisibility(8);
                                return;
                            } else {
                                ChangeCardParametersFragment.this.rlChargeAmountConsumption.setVisibility(8);
                                ChangeCardParametersFragment.this.tvNoLimitChargeConsumption.setVisibility(0);
                                return;
                            }
                        default:
                            switch (id) {
                                case R.id.switch_consumption_frequency /* 2131362814 */:
                                    break;
                                case R.id.switch_daily_consumption /* 2131362815 */:
                                    if (ChangeCardParametersFragment.this.switchDailyConsumption.isChecked()) {
                                        ChangeCardParametersFragment.this.rlDailyAmountConsumption.setVisibility(8);
                                        ChangeCardParametersFragment.this.tvDailyConsumptionTittle.setText("Consumo diario sin límite");
                                        ChangeCardParametersFragment.this.tvNoLimitDailyConsumption.setVisibility(8);
                                        return;
                                    } else {
                                        ChangeCardParametersFragment.this.rlDailyAmountConsumption.setVisibility(0);
                                        ChangeCardParametersFragment.this.tvDailyConsumptionTittle.setText("Consumo diario: ");
                                        ChangeCardParametersFragment.this.tvNoLimitDailyConsumption.setVisibility(8);
                                        return;
                                    }
                                case R.id.switch_dispersion /* 2131362816 */:
                                    if (ChangeCardParametersFragment.this.switchDispersion.isChecked()) {
                                        ChangeCardParametersFragment.this.tvNoDispersion.setVisibility(8);
                                        ChangeCardParametersFragment.this.rlPeriocidad.setVisibility(0);
                                        ChangeCardParametersFragment.this.rlDispersionRadios.setVisibility(0);
                                        return;
                                    } else {
                                        ChangeCardParametersFragment.this.tvNoDispersion.setVisibility(0);
                                        ChangeCardParametersFragment.this.rlPeriocidad.setVisibility(8);
                                        ChangeCardParametersFragment.this.rlDispersionRadios.setVisibility(8);
                                        return;
                                    }
                                case R.id.switch_horario /* 2131362817 */:
                                    if (ChangeCardParametersFragment.this.switchHorario.isChecked()) {
                                        ChangeCardParametersFragment.this.tvHorario24.setVisibility(8);
                                        ChangeCardParametersFragment.this.tvHorarioTitle.setText("Consumo sin límite de horario ");
                                        ChangeCardParametersFragment.this.rlHorarioField.setVisibility(8);
                                        return;
                                    } else {
                                        ChangeCardParametersFragment.this.tvHorario24.setVisibility(8);
                                        ChangeCardParametersFragment.this.tvHorarioTitle.setText("Horario de consumo (24 hrs): ");
                                        ChangeCardParametersFragment.this.rlHorarioField.setVisibility(0);
                                        return;
                                    }
                                case R.id.switch_monthly_consumption /* 2131362818 */:
                                    if (ChangeCardParametersFragment.this.switchMonthlyConsumption.isChecked()) {
                                        ChangeCardParametersFragment.this.rlMonthlyAmountConsumption.setVisibility(0);
                                        ChangeCardParametersFragment.this.tvNoLimitMonthlyConsumption.setVisibility(8);
                                        break;
                                    } else {
                                        ChangeCardParametersFragment.this.rlMonthlyAmountConsumption.setVisibility(8);
                                        ChangeCardParametersFragment.this.tvNoLimitMonthlyConsumption.setVisibility(0);
                                        break;
                                    }
                                default:
                                    return;
                            }
                            if (!ChangeCardParametersFragment.this.switchConsumptionFrequency.isChecked()) {
                                ChangeCardParametersFragment.this.rlConsumptionFrequency.setVisibility(0);
                                ChangeCardParametersFragment.this.tvNoRestrictionsConsumptionFrequency.setVisibility(8);
                                return;
                            } else {
                                ChangeCardParametersFragment.this.rlConsumptionFrequency.setVisibility(8);
                                ChangeCardParametersFragment.this.tvNoRestrictionsConsumptionFrequency.setVisibility(0);
                                return;
                            }
                    }
                }
                if (ChangeCardParametersFragment.this.switchWeeklyConsumption.isChecked()) {
                    ChangeCardParametersFragment.this.rlWeeklyConsumption.setVisibility(8);
                    ChangeCardParametersFragment.this.tvConsumoSemanalTitle.setText("Consumir toda la semana");
                    ChangeCardParametersFragment.this.llErrorWeekConsumption.setVisibility(8);
                    return;
                } else {
                    ChangeCardParametersFragment.this.rlWeeklyConsumption.setVisibility(0);
                    ChangeCardParametersFragment.this.tvConsumoSemanalTitle.setText("Únicamente los días: ");
                    ChangeCardParametersFragment.this.llErrorWeekConsumption.setVisibility(8);
                    return;
                }
            }
            if (ChangeCardParametersFragment.this.validateForm()) {
                ChangeCardParametersFragment.this.saveParameters();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onChangeCardParametersSuccess$0(DialogInterface dialogInterface, int i6) {
        this.preferencesHelper.k("KEY_UPDATE_CARD_ADMIN", true);
        getActivity().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x01f9, code lost:
    
        if (r1 != 8) goto L116;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void saveParameters() {
        String str;
        int i6;
        String str2;
        String str3;
        String str4;
        int i7;
        int i8;
        String str5;
        int parseInt;
        String str6;
        String str7;
        String str8;
        String str9;
        int parseInt2;
        this.dailyCharge = new DailyCharge();
        this.daysOfCharge = new DaysOfCharge();
        this.monthlyCharge = new MonthlyCharge();
        this.amountByCharge = new MonthlyCharge();
        this.chargeFrequency = new ChargeFrequency();
        this.usuario = this.etUserField.getText().toString();
        String obj = this.etAmountConsumption.getText().toString();
        String obj2 = this.etConsumptionFrequency.getText().toString();
        int i9 = this.cardType;
        String str10 = "I";
        String str11 = "N";
        if (i9 != 2 && i9 != 7 && i9 != 8) {
            str5 = "";
            str6 = str5;
            str = str6;
            str8 = str;
            str3 = str8;
            str9 = str3;
            str7 = str9;
            i6 = 0;
            i7 = 0;
            parseInt = 0;
            i8 = 0;
        } else {
            this.placas = this.etPlacasField.getText().toString();
            if (!this.switchDispersion.isChecked()) {
                str = "N";
            } else {
                if (this.radioAcumulacionSaldo.isChecked()) {
                    i6 = Integer.parseInt(this.etDispersionMontoField.getText().toString());
                    str = "F";
                } else if (!this.radioComplementoSaldo.isChecked()) {
                    str = "";
                } else {
                    i6 = Integer.parseInt(this.etDispersionMontoField.getText().toString());
                    str = "M";
                }
                if (this.radioPDiario.isChecked()) {
                    str2 = "I";
                } else {
                    str2 = "D";
                }
                String str12 = "S";
                if (this.radioPSemanal.isChecked()) {
                    str2 = "S";
                }
                if (this.radioPQuincenal.isChecked()) {
                    str2 = "Q";
                }
                if (this.radioPMensual.isChecked()) {
                    str2 = "M";
                }
                if (!this.radioPSinLimites.isChecked()) {
                    str10 = str2;
                }
                str3 = "SI";
                if (!this.switchHorario.isChecked()) {
                    str4 = "SI";
                    i7 = 0;
                    i8 = 0;
                } else {
                    i8 = Integer.parseInt(this.etHorarioField.getText().toString());
                    i7 = Integer.parseInt(this.etHorarioField2.getText().toString());
                    str4 = "NO";
                }
                if (!this.switchConsumeDiasFestivos.isChecked()) {
                    str5 = "SI";
                } else {
                    str5 = "NO";
                }
                if (!this.radioOdoSi.isChecked()) {
                    if (this.radioOdoNo.isChecked()) {
                        str12 = "N";
                    } else if (!this.radioOdoDes.isChecked()) {
                        str12 = "";
                    } else {
                        str12 = "R";
                    }
                }
                String str13 = "T";
                if (!this.radioComTodos.isChecked()) {
                    str11 = "T";
                } else if (this.radioComMagna.isChecked()) {
                    str11 = "M";
                } else if (this.radioComPremium.isChecked()) {
                    str11 = "P";
                } else if (this.radioComDiesel.isChecked()) {
                    str11 = "D";
                } else if (this.radioComGaslp.isChecked()) {
                    str11 = "G";
                }
                if (!this.switchCapacidadTanque.isChecked()) {
                    str6 = "SI";
                    parseInt = 0;
                } else {
                    parseInt = Integer.parseInt(this.etMaxLitros.getText().toString());
                    str6 = "NO";
                }
                if (!this.switchAskEmpleado.isChecked()) {
                    str3 = "NO";
                }
                if (!this.radioEstacionesTodas.isChecked()) {
                    if (this.radioEstacionesLista.isChecked()) {
                        str13 = "L";
                    } else if (!this.radioEstacionesNoLista.isChecked()) {
                        str7 = "";
                        str8 = str12;
                        str9 = str4;
                    } else {
                        str13 = "E";
                    }
                }
                str8 = str12;
                str9 = str4;
                str7 = str13;
            }
            i6 = 0;
            if (this.radioPDiario.isChecked()) {
            }
            String str122 = "S";
            if (this.radioPSemanal.isChecked()) {
            }
            if (this.radioPQuincenal.isChecked()) {
            }
            if (this.radioPMensual.isChecked()) {
            }
            if (!this.radioPSinLimites.isChecked()) {
            }
            str3 = "SI";
            if (!this.switchHorario.isChecked()) {
            }
            if (!this.switchConsumeDiasFestivos.isChecked()) {
            }
            if (!this.radioOdoSi.isChecked()) {
            }
            String str132 = "T";
            if (!this.radioComTodos.isChecked()) {
            }
            if (!this.switchCapacidadTanque.isChecked()) {
            }
            if (!this.switchAskEmpleado.isChecked()) {
            }
            if (!this.radioEstacionesTodas.isChecked()) {
            }
            str8 = str122;
            str9 = str4;
            str7 = str132;
        }
        if (!this.switchDailyConsumption.isChecked()) {
            this.dailyCharge.setUnlimited(false);
            this.dailyCharge.setAmount(Integer.parseInt(obj));
        } else {
            this.dailyCharge.setUnlimited(true);
        }
        int i10 = this.cardType;
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 7) {
                }
            } else {
                if (this.switchMonthlyConsumption.isChecked()) {
                    this.monthlyCharge.setUnlimited(false);
                    this.monthlyCharge.setAmount(Integer.parseInt(this.etMonthlyAmountConsumption.getText().toString()));
                } else {
                    this.monthlyCharge.setUnlimited(true);
                }
                if (this.switchChargeConsumption.isChecked()) {
                    this.amountByCharge.setUnlimited(false);
                    this.amountByCharge.setAmount(Integer.parseInt(this.etChargeAmountConsumption.getText().toString()));
                } else {
                    this.amountByCharge.setUnlimited(true);
                }
                if (!this.switchConsumptionFrequency.isChecked()) {
                    this.chargeFrequency.setUnlimited(false);
                    this.chargeFrequency.setTime(Integer.parseInt(obj2));
                    parseInt2 = Integer.parseInt(this.etConsumptionFrequency.getText().toString());
                    if (this.switchWeeklyConsumption.isChecked()) {
                        ArrayList arrayList = new ArrayList();
                        this.daysOfChargeList = arrayList;
                        arrayList.add(Boolean.valueOf(this.checkBoxSunday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxMonday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxTuesday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxWednesday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxThursday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxFriday.isChecked()));
                        this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxSaturday.isChecked()));
                        this.daysOfCharge.setAllWeek(this.switchWeeklyConsumption.isChecked());
                        this.daysOfCharge.setDays(this.daysOfChargeList);
                    } else {
                        this.daysOfCharge.setAllWeek(this.switchWeeklyConsumption.isChecked());
                    }
                    ChangeParametersRequest changeParametersRequest = new ChangeParametersRequest();
                    changeParametersRequest.setCardType(this.card.getCardType());
                    changeParametersRequest.setIdCard(this.card.getIdCard());
                    changeParametersRequest.setDailyCharge(this.dailyCharge);
                    changeParametersRequest.setMonthlyCharge(this.monthlyCharge);
                    changeParametersRequest.setConsumoMontoCarga(this.amountByCharge);
                    changeParametersRequest.setDaysOfCharge(this.daysOfCharge);
                    changeParametersRequest.setChargeFrequency(this.chargeFrequency);
                    changeParametersRequest.setPlateIsRequired(this.switchAskPlates.isChecked());
                    changeParametersRequest.setUsuario(this.etUserField.getText().toString());
                    changeParametersRequest.setComodin("");
                    changeParametersRequest.setPlacas(this.placas);
                    changeParametersRequest.setDispersionAutomatica(str);
                    changeParametersRequest.setDispersionMonto(i6);
                    changeParametersRequest.setDispersionPeriodicidad(str10);
                    changeParametersRequest.setConsumo24Horas(str9);
                    changeParametersRequest.setConsumoDesde(i8);
                    changeParametersRequest.setConsumoHasta(i7);
                    changeParametersRequest.setConsumoDiasFestivos(str5);
                    changeParametersRequest.setPedirOdometro(str8);
                    changeParametersRequest.setProductoCombustible(str11);
                    changeParametersRequest.setTanqueSinLimite(str6);
                    changeParametersRequest.setTanqueCapacidad(parseInt);
                    changeParametersRequest.setFrecuanciaOdometro(parseInt2);
                    changeParametersRequest.setIdentificarEmpleado(str3);
                    changeParametersRequest.setEstacionesAutorizadas(str7);
                    changeParametersRequest.setListaEstaciones(0);
                    ((AdministratorCardsPresenter) getPresenter()).changeCardParameters(changeParametersRequest);
                }
                this.chargeFrequency.setUnlimited(true);
            }
            parseInt2 = 0;
            if (this.switchWeeklyConsumption.isChecked()) {
            }
            ChangeParametersRequest changeParametersRequest2 = new ChangeParametersRequest();
            changeParametersRequest2.setCardType(this.card.getCardType());
            changeParametersRequest2.setIdCard(this.card.getIdCard());
            changeParametersRequest2.setDailyCharge(this.dailyCharge);
            changeParametersRequest2.setMonthlyCharge(this.monthlyCharge);
            changeParametersRequest2.setConsumoMontoCarga(this.amountByCharge);
            changeParametersRequest2.setDaysOfCharge(this.daysOfCharge);
            changeParametersRequest2.setChargeFrequency(this.chargeFrequency);
            changeParametersRequest2.setPlateIsRequired(this.switchAskPlates.isChecked());
            changeParametersRequest2.setUsuario(this.etUserField.getText().toString());
            changeParametersRequest2.setComodin("");
            changeParametersRequest2.setPlacas(this.placas);
            changeParametersRequest2.setDispersionAutomatica(str);
            changeParametersRequest2.setDispersionMonto(i6);
            changeParametersRequest2.setDispersionPeriodicidad(str10);
            changeParametersRequest2.setConsumo24Horas(str9);
            changeParametersRequest2.setConsumoDesde(i8);
            changeParametersRequest2.setConsumoHasta(i7);
            changeParametersRequest2.setConsumoDiasFestivos(str5);
            changeParametersRequest2.setPedirOdometro(str8);
            changeParametersRequest2.setProductoCombustible(str11);
            changeParametersRequest2.setTanqueSinLimite(str6);
            changeParametersRequest2.setTanqueCapacidad(parseInt);
            changeParametersRequest2.setFrecuanciaOdometro(parseInt2);
            changeParametersRequest2.setIdentificarEmpleado(str3);
            changeParametersRequest2.setEstacionesAutorizadas(str7);
            changeParametersRequest2.setListaEstaciones(0);
            ((AdministratorCardsPresenter) getPresenter()).changeCardParameters(changeParametersRequest2);
        }
        if (!this.switchConsumptionFrequency.isChecked()) {
            this.chargeFrequency.setUnlimited(false);
            this.chargeFrequency.setTime(Integer.parseInt(obj2));
            parseInt2 = Integer.parseInt(this.etConsumptionFrequency2.getText().toString());
            if (this.switchWeeklyConsumption.isChecked()) {
            }
            ChangeParametersRequest changeParametersRequest22 = new ChangeParametersRequest();
            changeParametersRequest22.setCardType(this.card.getCardType());
            changeParametersRequest22.setIdCard(this.card.getIdCard());
            changeParametersRequest22.setDailyCharge(this.dailyCharge);
            changeParametersRequest22.setMonthlyCharge(this.monthlyCharge);
            changeParametersRequest22.setConsumoMontoCarga(this.amountByCharge);
            changeParametersRequest22.setDaysOfCharge(this.daysOfCharge);
            changeParametersRequest22.setChargeFrequency(this.chargeFrequency);
            changeParametersRequest22.setPlateIsRequired(this.switchAskPlates.isChecked());
            changeParametersRequest22.setUsuario(this.etUserField.getText().toString());
            changeParametersRequest22.setComodin("");
            changeParametersRequest22.setPlacas(this.placas);
            changeParametersRequest22.setDispersionAutomatica(str);
            changeParametersRequest22.setDispersionMonto(i6);
            changeParametersRequest22.setDispersionPeriodicidad(str10);
            changeParametersRequest22.setConsumo24Horas(str9);
            changeParametersRequest22.setConsumoDesde(i8);
            changeParametersRequest22.setConsumoHasta(i7);
            changeParametersRequest22.setConsumoDiasFestivos(str5);
            changeParametersRequest22.setPedirOdometro(str8);
            changeParametersRequest22.setProductoCombustible(str11);
            changeParametersRequest22.setTanqueSinLimite(str6);
            changeParametersRequest22.setTanqueCapacidad(parseInt);
            changeParametersRequest22.setFrecuanciaOdometro(parseInt2);
            changeParametersRequest22.setIdentificarEmpleado(str3);
            changeParametersRequest22.setEstacionesAutorizadas(str7);
            changeParametersRequest22.setListaEstaciones(0);
            ((AdministratorCardsPresenter) getPresenter()).changeCardParameters(changeParametersRequest22);
        }
        this.chargeFrequency.setUnlimited(true);
        parseInt2 = 0;
        if (this.switchWeeklyConsumption.isChecked()) {
        }
        ChangeParametersRequest changeParametersRequest222 = new ChangeParametersRequest();
        changeParametersRequest222.setCardType(this.card.getCardType());
        changeParametersRequest222.setIdCard(this.card.getIdCard());
        changeParametersRequest222.setDailyCharge(this.dailyCharge);
        changeParametersRequest222.setMonthlyCharge(this.monthlyCharge);
        changeParametersRequest222.setConsumoMontoCarga(this.amountByCharge);
        changeParametersRequest222.setDaysOfCharge(this.daysOfCharge);
        changeParametersRequest222.setChargeFrequency(this.chargeFrequency);
        changeParametersRequest222.setPlateIsRequired(this.switchAskPlates.isChecked());
        changeParametersRequest222.setUsuario(this.etUserField.getText().toString());
        changeParametersRequest222.setComodin("");
        changeParametersRequest222.setPlacas(this.placas);
        changeParametersRequest222.setDispersionAutomatica(str);
        changeParametersRequest222.setDispersionMonto(i6);
        changeParametersRequest222.setDispersionPeriodicidad(str10);
        changeParametersRequest222.setConsumo24Horas(str9);
        changeParametersRequest222.setConsumoDesde(i8);
        changeParametersRequest222.setConsumoHasta(i7);
        changeParametersRequest222.setConsumoDiasFestivos(str5);
        changeParametersRequest222.setPedirOdometro(str8);
        changeParametersRequest222.setProductoCombustible(str11);
        changeParametersRequest222.setTanqueSinLimite(str6);
        changeParametersRequest222.setTanqueCapacidad(parseInt);
        changeParametersRequest222.setFrecuanciaOdometro(parseInt2);
        changeParametersRequest222.setIdentificarEmpleado(str3);
        changeParametersRequest222.setEstacionesAutorizadas(str7);
        changeParametersRequest222.setListaEstaciones(0);
        ((AdministratorCardsPresenter) getPresenter()).changeCardParameters(changeParametersRequest222);
    }

    private void setCardImage(int i6) {
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 7) {
                    if (i6 != 8) {
                        return;
                    }
                    this.imgCardParameters.setImageResource(2131231044);
                    return;
                }
                this.imgCardParameters.setImageResource(2131231036);
                return;
            }
            this.imgCardParameters.setImageResource(2131231055);
            return;
        }
        this.imgCardParameters.setImageResource(2131231041);
    }

    private void setCardStatus(int i6) {
        if (i6 != 1) {
            if (i6 != 2) {
                return;
            }
            this.ivStatusCardParameters.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            return;
        }
        this.lblCardStatus.setVisibility(0);
        this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
        this.ivStatusCardParameters.setImageDrawable(this.context.getResources().getDrawable(2131231006));
    }

    private void setCardStatusTagPlus(int i6, int i7, int i8, int i9) {
        if (i7 == 4) {
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            this.lblCardStatus.setText("BLOQUEADO");
            this.ivStatusCardParameters.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            return;
        }
        if (i6 == 1) {
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(0, 153, 0));
            this.ivStatusCardParameters.setImageDrawable(this.context.getResources().getDrawable(2131231006));
            if (i9 == 8) {
                this.lblCardStatus.setText("ACTIVO");
                return;
            } else {
                this.lblCardStatus.setText("ACTIVA");
                return;
            }
        }
        if (i6 == 2) {
            this.ivStatusCardParameters.setImageDrawable(this.context.getResources().getDrawable(2131231011));
            this.lblCardStatus.setVisibility(0);
            this.lblCardStatus.setTextColor(Color.rgb(193, 2, 48));
            if (i9 == 8) {
                this.lblCardStatus.setText("INACTIVO");
            } else {
                this.lblCardStatus.setText("INACTIVA");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateForm() {
        if (this.cardType != 3) {
            ArrayList arrayList = new ArrayList();
            this.daysOfChargeList = arrayList;
            arrayList.add(Boolean.valueOf(this.checkBoxSunday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxMonday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxTuesday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxWednesday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxThursday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxFriday.isChecked()));
            this.daysOfChargeList.add(Boolean.valueOf(this.checkBoxSaturday.isChecked()));
            if (!this.switchWeeklyConsumption.isChecked()) {
                int i6 = 0;
                for (int i7 = 0; i7 < this.daysOfChargeList.size(); i7++) {
                    if (this.daysOfChargeList.get(i7).booleanValue()) {
                        i6++;
                    }
                }
                if (i6 == 0) {
                    Log.e("PRUEBAS", "Lista de dias ESTÁ vacia");
                    this.llErrorWeekConsumption.setVisibility(0);
                    this.scrollMainView.scrollTo(0, (int) this.llErrorWeekConsumption.getY());
                    return false;
                }
                this.llErrorWeekConsumption.setVisibility(8);
                Log.e("PRUEBAS", "Lista de dias no vacia");
            }
            if (this.switchDispersion.isChecked()) {
                if (!this.radioComplementoSaldo.isChecked() && !this.radioAcumulacionSaldo.isChecked()) {
                    h.c(getActivity(), this.llErrorDispersionMontoField, this.tilDispersionMontoField, this.etDispersionMontoField);
                    this.scrollMainView.scrollTo(0, (int) this.llErrorDispersionMontoField.getY());
                    return false;
                }
                if (!this.etDispersionMontoField.getText().toString().isEmpty()) {
                    if (Integer.parseInt(this.etDispersionMontoField.getText().toString()) <= 0) {
                        this.etErrorDispersion.setText("Debes proporcionar el monto de dispersión si la tarjeta tiene dispersión automática");
                        h.c(getActivity(), this.llErrorDispersionMontoField, this.tilDispersionMontoField, this.etDispersionMontoField);
                        this.scrollMainView.scrollTo(0, (int) this.llErrorDispersionMontoField.getY());
                        return false;
                    }
                } else {
                    this.etErrorDispersion.setText("Debes proporcionar el monto de dispersión si la tarjeta tiene dispersión automática");
                    h.c(getActivity(), this.llErrorDispersionMontoField, this.tilDispersionMontoField, this.etDispersionMontoField);
                    this.scrollMainView.scrollTo(0, (int) this.llErrorDispersionMontoField.getY());
                    return false;
                }
            }
        }
        if (!this.switchDailyConsumption.isChecked()) {
            if (!this.etAmountConsumption.getText().toString().isEmpty() && Integer.parseInt(this.etAmountConsumption.getText().toString()) > 0) {
                if (Integer.parseInt(this.etAmountConsumption.getText().toString()) >= 99999999) {
                    this.etAmountConsumptionError.setText("El monto máximo de consumo no debe ser mayor que 99,999,999.");
                    h.c(getActivity(), this.llErrorConsumption, this.tilAmountConsumption, this.etAmountConsumption);
                    this.scrollMainView.scrollTo(0, (int) this.llErrorConsumption.getY());
                    return false;
                }
                h.b(getActivity(), this.llErrorConsumption, this.tilAmountConsumption, this.etAmountConsumption);
            } else {
                h.c(getActivity(), this.llErrorConsumption, this.tilAmountConsumption, this.etAmountConsumption);
                this.scrollMainView.scrollTo(0, (int) this.llErrorConsumption.getY());
                return false;
            }
        }
        int i8 = this.cardType;
        if (i8 != 2) {
            if (i8 != 3) {
                if (i8 != 7 && i8 != 8) {
                    return true;
                }
            } else {
                if (this.switchMonthlyConsumption.isChecked()) {
                    if (!this.etMonthlyAmountConsumption.getText().toString().isEmpty() && Double.parseDouble(this.etMonthlyAmountConsumption.getText().toString()) > 0.0d) {
                        h.b(getActivity(), this.llMonthlyErrorConsumption, this.tilMonthlyAmountConsumption, this.etMonthlyAmountConsumption);
                    } else {
                        h.c(getActivity(), this.llMonthlyErrorConsumption, this.tilMonthlyAmountConsumption, this.etMonthlyAmountConsumption);
                        return false;
                    }
                }
                if (!this.switchConsumptionFrequency.isChecked()) {
                    if (!this.etConsumptionFrequency.getText().toString().isEmpty() && Double.parseDouble(this.etConsumptionFrequency.getText().toString()) > 0.0d) {
                        h.b(getActivity(), this.llErrorConsumptionFrequency, this.tilConsumptionFrequency, this.etConsumptionFrequency);
                    } else {
                        h.c(getActivity(), this.llErrorConsumptionFrequency, this.tilConsumptionFrequency, this.etConsumptionFrequency);
                        return false;
                    }
                }
                if (this.switchChargeConsumption.isChecked()) {
                    if (!this.etChargeAmountConsumption.getText().toString().isEmpty() && Double.parseDouble(this.etChargeAmountConsumption.getText().toString()) > 0.0d) {
                        h.b(getActivity(), this.llChargeErrorConsumption, this.tilChargeAmountConsumption, this.etChargeAmountConsumption);
                    } else {
                        h.c(getActivity(), this.llChargeErrorConsumption, this.tilChargeAmountConsumption, this.etChargeAmountConsumption);
                        return false;
                    }
                }
                return true;
            }
        }
        if (!this.switchConsumptionFrequency.isChecked()) {
            if (!this.etConsumptionFrequency.getText().toString().isEmpty() && Double.parseDouble(this.etConsumptionFrequency.getText().toString()) > 0.0d) {
                h.b(getActivity(), this.llErrorConsumptionFrequency, this.tilConsumptionFrequency, this.etConsumptionFrequency);
            } else {
                h.c(getActivity(), this.llErrorConsumptionFrequency, this.tilConsumptionFrequency, this.etConsumptionFrequency);
                return false;
            }
        }
        if (this.etUserField.getText().toString().isEmpty()) {
            this.etErrorUser.setText("El usuario no debe ir vacio");
            h.c(getActivity(), this.llErrorUser, this.tilUserField, this.etUserField);
            return false;
        }
        h.b(getActivity(), this.llErrorUser, this.tilUserField, this.etUserField);
        if (this.etPlacasField.getText().toString().isEmpty()) {
            this.etErrorPlacasField.setText("El campo de placa no puede ir vacio");
            h.c(getActivity(), this.llErrorPlacasField, this.tilPlacasField, this.etPlacasField);
            this.scrollMainView.scrollTo(0, (int) this.etErrorPlacasField.getY());
            return false;
        }
        h.b(getActivity(), this.llErrorPlacasField, this.tilPlacasField, this.etPlacasField);
        if (!this.etPlacasField.getText().toString().matches(".*[0-9].*")) {
            this.etErrorPlacasField.setText("El campo placas requiere al menos un carácter numérico");
            this.scrollMainView.scrollTo(0, (int) this.etErrorPlacasField.getY());
            h.c(getActivity(), this.llErrorPlacasField, this.tilPlacasField, this.etPlacasField);
            return false;
        }
        h.b(getActivity(), this.llErrorPlacasField, this.tilPlacasField, this.etPlacasField);
        if (!this.switchHorario.isChecked()) {
            if (this.etHorarioField.getText().toString().isEmpty()) {
                this.etErrorHorario.setText("El campo de inicio no puede ir vacio ");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            if (this.etHorarioField2.getText().toString().isEmpty()) {
                this.etErrorHorario.setText("El campo de fin no puede ir vacio");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField2, this.etHorarioField2);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            if (Integer.parseInt(this.etHorarioField.getText().toString()) == 0 && Integer.parseInt(this.etHorarioField2.getText().toString()) == 0) {
                this.etErrorHorario.setText("La hora de inicio y fin no pueden estar ambas en 0");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            if (Integer.parseInt(this.etHorarioField.getText().toString()) > 24) {
                this.etErrorHorario.setText("La hora de inicio del horario de consumo debe ser un numero entero entre 0 y 24");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            if (Integer.parseInt(this.etHorarioField2.getText().toString()) > 24) {
                this.etErrorHorario.setText("La hora de fin del horario de consumo debe ser un numero entero entre 0 y 24");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            if (Integer.parseInt(this.etHorarioField.getText().toString()) >= Integer.parseInt(this.etHorarioField2.getText().toString())) {
                this.etErrorHorario.setText("La hora de fin del horario de consumo debe ser superior a la hora de inicio");
                h.c(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
                this.scrollMainView.scrollTo(0, (int) this.llErrorHorario.getY());
                return false;
            }
            h.b(getActivity(), this.llErrorHorario, this.tilHorarioField, this.etHorarioField);
            h.b(getActivity(), this.llErrorHorario, this.tilHorarioField2, this.etHorarioField2);
        }
        if (this.etMaxLitros.getText().toString().isEmpty()) {
            h.c(getActivity(), this.llErrorCapacidadTanque, this.tilMaxLitros, this.etMaxLitros);
            return false;
        }
        if (!this.switchCapacidadTanque.isChecked() && Integer.parseInt(this.etMaxLitros.getText().toString()) <= 0) {
            h.c(getActivity(), this.llErrorCapacidadTanque, this.tilMaxLitros, this.etMaxLitros);
            return false;
        }
        h.b(getActivity(), this.llErrorCapacidadTanque, this.tilMaxLitros, this.etMaxLitros);
        return true;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_change_parameters;
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected String getTitle() {
        return null;
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void hideLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    public void initView(View view) {
        super.initView(view);
        if (getArguments() != null) {
            GetCards getCards = (GetCards) getArguments().getParcelable("ARG_ITEM");
            this.card = getCards;
            this.cardType = getCards.getCardType();
            this.tvClientNameParameters.setText(this.card.getName());
            this.tvCardBalanceParameters.setText(String.format(getString(R.string.format_card_balance), Float.valueOf(this.card.getBalance())));
            setCardImage(this.card.getCardType());
            setCardStatus(this.card.getStatus());
            setCardStatusTagPlus(this.card.getStatus(), this.card.getStatusBlock(), this.card.getStatusSuspe(), this.cardType);
            this.tvPlatesNumber.setText(this.card.getPlacas());
            if (this.cardType == 8) {
                this.tvCardNumber.setText("Número de efectitag");
                this.lblCardNumberParameters.setText(this.card.getMaskCardTag());
            } else {
                this.tvCardNumber.setText("Número de tarjeta");
                this.lblCardNumberParameters.setText(this.card.getIdCard() + "");
            }
            this.llAskempleado.setVisibility(8);
            this.rlEstacionesPermitidas.setVisibility(8);
            this.etListaEstacionesField.setVisibility(8);
            this.rlParamatrosPers.setVisibility(8);
            if (this.card.getCardType() == 3) {
                this.llWeeklyConsumptionParent.setVisibility(0);
                this.rlMonthlyConsumption.setVisibility(0);
                this.rlChargeConsumption.setVisibility(0);
                this.llAskPlates.setVisibility(8);
                this.etFrequencyConsumptionTitle.setText("Frecuencia de consumo (min): ");
                this.rlUser.setVisibility(8);
                this.rlPlacas.setVisibility(8);
                this.rlHorario.setVisibility(8);
                this.rlConsumeDiasFestivos.setVisibility(8);
                this.rlAskOdometro.setVisibility(8);
                this.rlDispersionRadios.setVisibility(8);
                this.rlPeriocidad.setVisibility(8);
                this.rlCapacidadTanque.setVisibility(8);
                this.rlTipoCombustible.setVisibility(8);
                this.llDispersionContiner.setVisibility(8);
                this.tilConsumptionFrequency2.setVisibility(8);
            }
        }
        this.switchDailyConsumption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.rlDailyAmountConsumption.setVisibility(8);
                    ChangeCardParametersFragment.this.tvDailyConsumptionTittle.setText("Consumo diario sin límite");
                    ChangeCardParametersFragment.this.tvNoLimitDailyConsumption.setVisibility(8);
                } else {
                    ChangeCardParametersFragment.this.rlDailyAmountConsumption.setVisibility(0);
                    ChangeCardParametersFragment.this.tvDailyConsumptionTittle.setText("Consumo diario: ");
                    ChangeCardParametersFragment.this.tvNoLimitDailyConsumption.setVisibility(8);
                }
            }
        });
        this.switchWeeklyConsumption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.rlWeeklyConsumption.setVisibility(8);
                    ChangeCardParametersFragment.this.llErrorWeekConsumption.setVisibility(8);
                } else {
                    ChangeCardParametersFragment.this.rlWeeklyConsumption.setVisibility(0);
                    ChangeCardParametersFragment.this.llErrorWeekConsumption.setVisibility(8);
                }
            }
        });
        this.switchMonthlyConsumption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.3
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.rlMonthlyAmountConsumption.setVisibility(0);
                    ChangeCardParametersFragment.this.tvNoLimitMonthlyConsumption.setVisibility(8);
                } else {
                    ChangeCardParametersFragment.this.rlMonthlyAmountConsumption.setVisibility(8);
                    ChangeCardParametersFragment.this.tvNoLimitMonthlyConsumption.setVisibility(0);
                }
            }
        });
        this.switchChargeConsumption.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (ChangeCardParametersFragment.this.switchChargeConsumption.isChecked()) {
                    ChangeCardParametersFragment.this.rlChargeAmountConsumption.setVisibility(0);
                    ChangeCardParametersFragment.this.tvNoLimitChargeConsumption.setVisibility(8);
                } else {
                    ChangeCardParametersFragment.this.rlChargeAmountConsumption.setVisibility(8);
                    ChangeCardParametersFragment.this.tvNoLimitChargeConsumption.setVisibility(0);
                }
            }
        });
        this.switchConsumptionFrequency.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.rlConsumptionFrequency.setVisibility(8);
                    ChangeCardParametersFragment.this.tvNoRestrictionsConsumptionFrequency.setVisibility(0);
                } else {
                    ChangeCardParametersFragment.this.rlConsumptionFrequency.setVisibility(0);
                    ChangeCardParametersFragment.this.tvNoRestrictionsConsumptionFrequency.setVisibility(8);
                }
            }
        });
        this.switchHorario.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.6
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.tvHorario24.setVisibility(0);
                    ChangeCardParametersFragment.this.rlHorarioField.setVisibility(8);
                } else {
                    ChangeCardParametersFragment.this.tvHorario24.setVisibility(8);
                    ChangeCardParametersFragment.this.rlHorarioField.setVisibility(0);
                }
            }
        });
        this.switchDispersion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.tvNoDispersion.setVisibility(8);
                    ChangeCardParametersFragment.this.rlDispersionRadios.setVisibility(0);
                } else {
                    ChangeCardParametersFragment.this.tvNoDispersion.setVisibility(0);
                    ChangeCardParametersFragment.this.rlDispersionRadios.setVisibility(8);
                }
            }
        });
        this.switchCapacidadTanque.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.ChangeCardParametersFragment.8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z6) {
                if (z6) {
                    ChangeCardParametersFragment.this.tvNoLimitCapacidadTanque.setVisibility(8);
                    ChangeCardParametersFragment.this.rlMaxLitros.setVisibility(0);
                } else {
                    ChangeCardParametersFragment.this.tvNoLimitCapacidadTanque.setVisibility(0);
                    ChangeCardParametersFragment.this.rlMaxLitros.setVisibility(8);
                }
            }
        });
        this.switchDailyConsumption.setOnClickListener(this.onClickSwitchListener);
        this.switchWeeklyConsumption.setOnClickListener(this.onClickSwitchListener);
        this.switchMonthlyConsumption.setOnClickListener(this.onClickSwitchListener);
        this.switchChargeConsumption.setOnClickListener(this.onClickSwitchListener);
        this.switchConsumptionFrequency.setOnClickListener(this.onClickSwitchListener);
        this.switchHorario.setOnClickListener(this.onClickSwitchListener);
        this.switchDispersion.setOnClickListener(this.onClickSwitchListener);
        this.switchCapacidadTanque.setOnClickListener(this.onClickSwitchListener);
        this.radioOdoSi.setOnClickListener(this.onClickRadioListener);
        this.radioOdoNo.setOnClickListener(this.onClickRadioListener);
        this.radioOdoDes.setOnClickListener(this.onClickRadioListener);
        this.radioAcumulacionSaldo.setOnClickListener(this.onClickRadioListener);
        this.radioComplementoSaldo.setOnClickListener(this.onClickRadioListener);
        this.radioPDiario.setOnClickListener(this.onClickRadioListener);
        this.radioPSemanal.setOnClickListener(this.onClickRadioListener);
        this.radioPQuincenal.setOnClickListener(this.onClickRadioListener);
        this.radioPMensual.setOnClickListener(this.onClickRadioListener);
        this.radioPSinLimites.setOnClickListener(this.onClickRadioListener);
        this.radioEstacionesTodas.setOnClickListener(this.onClickRadioListener);
        this.radioEstacionesLista.setOnClickListener(this.onClickRadioListener);
        this.radioEstacionesNoLista.setOnClickListener(this.onClickRadioListener);
        this.radioComTodos.setOnClickListener(this.onClickRadioListener);
        this.radioComMagna.setOnClickListener(this.onClickRadioListener);
        this.radioComPremium.setOnClickListener(this.onClickRadioListener);
        this.radioComDiesel.setOnClickListener(this.onClickRadioListener);
        this.radioComGaslp.setOnClickListener(this.onClickRadioListener);
        this.btnSaveParameters.setOnClickListener(this.onClickSwitchListener);
        onGetParametersSuccess((GetParametersResponse) getArguments().getParcelable("ARG_CARD_PARAMETERS"));
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardParametersSuccess(BaseResponse baseResponse) {
        if (baseResponse.getCodeResponse() == 0) {
            String string = getString(R.string.dialog_change_card_parameters_success);
            GetCards getCards = (GetCards) getArguments().getParcelable("ARG_ITEM");
            int i6 = this.cardType;
            if (i6 == 2 || i6 == 7 || i6 == 8) {
                if (!getCards.getName().equals(this.usuario)) {
                    getCards.setName(this.usuario);
                }
                if (!getCards.getPlacas().equals(this.placas)) {
                    getCards.setPlacas(this.placas);
                }
            }
            DialogBuilder.b(string, getString(R.string.action_accept), getActivity(), false, new DialogBuilder.SimpleAlertAction() { // from class: company.codeman.efectivale.navigations.home.administratorscards.changecardparameters.a
                @Override // company.codeman.efectivale.utils.DialogBuilder.SimpleAlertAction
                public final void OnAcept(DialogInterface dialogInterface, int i7) {
                    ChangeCardParametersFragment.this.lambda$onChangeCardParametersSuccess$0(dialogInterface, i7);
                }
            });
            getActivity().setResult(-1);
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(baseResponse.getCodeResponse()), baseResponse.getMessage());
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetParametersError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0076, code lost:
    
        if (r0 != 8) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x039b  */
    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onGetParametersSuccess(GetParametersResponse getParametersResponse) {
        if (getParametersResponse.getCodeResponse() == 0) {
            if (getParametersResponse.getData() != null) {
                if (!getParametersResponse.getData().getDailyCharge().isUnlimited()) {
                    this.tvDailyConsumptionTittle.setText("Comsumo diario: ");
                    this.switchDailyConsumption.setChecked(false);
                    this.tvNoLimitDailyConsumption.setVisibility(8);
                    this.rlDailyAmountConsumption.setVisibility(0);
                    this.etAmountConsumption.setText(String.valueOf(getParametersResponse.getData().getDailyCharge().getAmount()));
                } else {
                    this.tvNoLimitDailyConsumption.setVisibility(8);
                    this.switchDailyConsumption.setChecked(true);
                    this.tvDailyConsumptionTittle.setText("Consumo diario sin límite");
                    this.rlDailyAmountConsumption.setVisibility(8);
                }
                int cardType = this.card.getCardType();
                if (cardType != 2) {
                    if (cardType != 3) {
                        if (cardType != 7) {
                        }
                    } else {
                        if (getParametersResponse.getData().getDaysOfCharge().isAllWeek()) {
                            this.tvConsumoSemanalTitle.setText("Consumir toda la semana: ");
                            this.rlWeeklyConsumption.setVisibility(8);
                            this.switchWeeklyConsumption.setChecked(true);
                        } else {
                            this.rlWeeklyConsumption.setVisibility(0);
                            this.tvConsumoSemanalTitle.setText("Únicamente los días: ");
                            List<Boolean> days = getParametersResponse.getData().getDaysOfCharge().getDays();
                            this.checkBoxSunday.setChecked(days.get(0).booleanValue());
                            this.checkBoxMonday.setChecked(days.get(1).booleanValue());
                            this.checkBoxTuesday.setChecked(days.get(2).booleanValue());
                            this.checkBoxWednesday.setChecked(days.get(3).booleanValue());
                            this.checkBoxThursday.setChecked(days.get(4).booleanValue());
                            this.checkBoxFriday.setChecked(days.get(5).booleanValue());
                            this.checkBoxSaturday.setChecked(days.get(6).booleanValue());
                        }
                        if (getParametersResponse.getData().getMonthlyCharge().isUnlimited()) {
                            this.switchMonthlyConsumption.setChecked(false);
                            this.tvNoLimitMonthlyConsumption.setVisibility(0);
                            this.rlMonthlyAmountConsumption.setVisibility(8);
                        } else {
                            this.switchMonthlyConsumption.setChecked(true);
                            this.rlMonthlyConsumption.setVisibility(0);
                            this.tvNoLimitMonthlyConsumption.setVisibility(8);
                            this.rlMonthlyAmountConsumption.setVisibility(0);
                            this.etMonthlyAmountConsumption.setVisibility(0);
                            this.etMonthlyAmountConsumption.setText(String.valueOf(getParametersResponse.getData().getMonthlyCharge().getAmount()));
                        }
                        if (getParametersResponse.getData().getConsumoMontoCarga().isUnlimited()) {
                            this.switchChargeConsumption.setChecked(false);
                            this.tvNoLimitChargeConsumption.setVisibility(0);
                            this.rlChargeAmountConsumption.setVisibility(8);
                        } else {
                            this.switchChargeConsumption.setChecked(true);
                            this.rlChargeConsumption.setVisibility(0);
                            this.tvNoLimitChargeConsumption.setVisibility(8);
                            this.rlChargeAmountConsumption.setVisibility(0);
                            this.etChargeAmountConsumption.setVisibility(0);
                            this.etChargeAmountConsumption.setText(String.valueOf(getParametersResponse.getData().getConsumoMontoCarga().getAmount()));
                        }
                    }
                    if (!getParametersResponse.getData().getChargeFrequency().isUnlimited()) {
                        this.switchConsumptionFrequency.setChecked(true);
                        this.rlConsumptionFrequency.setVisibility(8);
                        this.tvNoRestrictionsConsumptionFrequency.setVisibility(0);
                    } else {
                        this.switchConsumptionFrequency.setChecked(false);
                        this.etConsumptionFrequency.setText(String.valueOf(getParametersResponse.getData().getChargeFrequency().getTime()));
                        this.etConsumptionFrequency2.setText(String.valueOf(getParametersResponse.getData().getFrecuanciaOdometro()));
                        this.rlConsumptionFrequency.setVisibility(0);
                        this.tvNoRestrictionsConsumptionFrequency.setVisibility(8);
                    }
                    if (getParametersResponse.getData().isPlateIsRequired()) {
                        this.switchAskPlates.setChecked(true);
                    }
                    if (this.card.getCardType() != 2 || this.card.getCardType() == 7 || this.card.getCardType() == 8) {
                        this.etUserField.setText(getParametersResponse.getData().getUsuario());
                        this.etPlacasField.setText(getParametersResponse.getData().getPlacas());
                        if (!getParametersResponse.getData().getConsumo24Horas().equals("NO")) {
                            this.switchHorario.setChecked(false);
                            this.tvHorarioTitle.setText("Horario de consumo (24 hrs): ");
                            this.rlHorarioField.setVisibility(0);
                            this.etHorarioField.setText(getParametersResponse.getData().getConsumoDesde() + "");
                            this.etHorarioField2.setText(getParametersResponse.getData().getConsumoHasta() + "");
                            this.tvHorario24.setVisibility(8);
                        } else {
                            this.switchHorario.setChecked(true);
                            this.tvHorarioTitle.setText("Consumo sin límite de horario");
                            this.rlHorarioField.setVisibility(8);
                            this.tvHorario24.setVisibility(8);
                            this.etHorarioField.setText("0");
                            this.etHorarioField2.setText("0");
                        }
                        if (!getParametersResponse.getData().getConsumoDiasFestivos().equals("NO")) {
                            this.llConsumeDiasFestivos.setVisibility(0);
                            this.switchConsumeDiasFestivos.setChecked(false);
                        } else {
                            this.llConsumeDiasFestivos.setVisibility(0);
                            this.switchConsumeDiasFestivos.setChecked(true);
                        }
                        if (!getParametersResponse.getData().getPedirOdometro().equals("NO")) {
                            this.radioOdoSi.setChecked(false);
                            this.radioOdoDes.setChecked(false);
                            this.radioOdoNo.setChecked(true);
                        } else if (getParametersResponse.getData().getPedirOdometro().equals("SI")) {
                            this.radioOdoSi.setChecked(true);
                            this.radioOdoDes.setChecked(false);
                            this.radioOdoNo.setChecked(false);
                        } else {
                            this.radioOdoSi.setChecked(false);
                            this.radioOdoDes.setChecked(true);
                            this.radioOdoNo.setChecked(false);
                        }
                        if (!getParametersResponse.getData().getDispersionAutomatica().equals("Acumulacion") && getParametersResponse.getData().getDispersionAutomatica() != null) {
                            this.rlPeriocidad.setVisibility(0);
                            this.switchDispersion.setChecked(true);
                            this.rlDispersionRadios.setVisibility(0);
                            this.radioAcumulacionSaldo.setChecked(true);
                            this.radioComplementoSaldo.setChecked(false);
                            this.etDispersionMontoField.setText(getParametersResponse.getData().getDispersionMonto() + "");
                        } else if (!getParametersResponse.getData().getDispersionAutomatica().equals("Complemento") && getParametersResponse.getData().getDispersionAutomatica() != null) {
                            this.rlPeriocidad.setVisibility(0);
                            this.switchDispersion.setChecked(true);
                            this.rlDispersionRadios.setVisibility(0);
                            this.radioAcumulacionSaldo.setChecked(false);
                            this.radioComplementoSaldo.setChecked(true);
                            this.etDispersionMontoField.setText(getParametersResponse.getData().getDispersionMonto() + "");
                        } else {
                            this.rlPeriocidad.setVisibility(8);
                            this.switchDispersion.setChecked(false);
                            this.rlDispersionRadios.setVisibility(8);
                            this.etDispersionMontoField.setText("0");
                        }
                        if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Diario") && getParametersResponse.getData().getDispersionPeriodicidad() != null) {
                            this.radioPDiario.setChecked(true);
                            this.radioPSemanal.setChecked(false);
                            this.radioPQuincenal.setChecked(false);
                            this.radioPMensual.setChecked(false);
                            this.radioPSinLimites.setChecked(false);
                        } else if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Semanal") && getParametersResponse.getData().getDispersionPeriodicidad() != null) {
                            this.radioPDiario.setChecked(false);
                            this.radioPSemanal.setChecked(true);
                            this.radioPQuincenal.setChecked(false);
                            this.radioPMensual.setChecked(false);
                            this.radioPSinLimites.setChecked(false);
                        } else if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Quincenal") && getParametersResponse.getData().getDispersionPeriodicidad() != null) {
                            this.radioPDiario.setChecked(false);
                            this.radioPSemanal.setChecked(false);
                            this.radioPQuincenal.setChecked(true);
                            this.radioPMensual.setChecked(false);
                            this.radioPSinLimites.setChecked(false);
                        } else if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Mensual") && getParametersResponse.getData().getDispersionPeriodicidad() != null) {
                            this.radioPDiario.setChecked(false);
                            this.radioPSemanal.setChecked(false);
                            this.radioPQuincenal.setChecked(false);
                            this.radioPMensual.setChecked(true);
                            this.radioPSinLimites.setChecked(false);
                        } else if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("SinLimite") && getParametersResponse.getData().getDispersionPeriodicidad() != null) {
                            this.radioPDiario.setChecked(false);
                            this.radioPSemanal.setChecked(false);
                            this.radioPQuincenal.setChecked(false);
                            this.radioPMensual.setChecked(false);
                            this.radioPSinLimites.setChecked(true);
                        } else {
                            this.radioPDiario.setChecked(false);
                            this.radioPSemanal.setChecked(false);
                            this.radioPQuincenal.setChecked(false);
                            this.radioPMensual.setChecked(false);
                            this.radioPSinLimites.setChecked(false);
                        }
                        if (!getParametersResponse.getData().getTanqueSinLimite().equals("SI") && getParametersResponse.getData().getTanqueSinLimite() != null) {
                            this.switchCapacidadTanque.setChecked(true);
                            this.rlMaxLitros.setVisibility(8);
                            this.tvSwitchCapacidadTanqueTitle.setText("Capacidad del tanque sin límite");
                            this.tvNoLimitCapacidadTanque.setVisibility(8);
                            this.etMaxLitros.setText("0");
                        } else {
                            this.switchCapacidadTanque.setChecked(false);
                            this.tvSwitchCapacidadTanqueTitle.setText("Capacidad máxima en litros: ");
                            this.tvNoLimitCapacidadTanque.setVisibility(8);
                            this.rlMaxLitros.setVisibility(0);
                            this.etMaxLitros.setText(getParametersResponse.getData().getTanqueCapacidad() + "");
                        }
                        if (!getParametersResponse.getData().getProductoCombustible().equals("Todas") && getParametersResponse.getData().getProductoCombustible() != null) {
                            this.radioComTodos.setChecked(true);
                            this.radioComMagna.setChecked(false);
                            this.radioComPremium.setChecked(false);
                            this.radioComDiesel.setChecked(false);
                            this.radioComGaslp.setChecked(false);
                            return;
                        }
                        if (!getParametersResponse.getData().getProductoCombustible().equals("Magna") && getParametersResponse.getData().getProductoCombustible() != null) {
                            this.radioComTodos.setChecked(false);
                            this.radioComMagna.setChecked(true);
                            this.radioComPremium.setChecked(false);
                            this.radioComDiesel.setChecked(false);
                            this.radioComGaslp.setChecked(false);
                            return;
                        }
                        if (!getParametersResponse.getData().getProductoCombustible().equals("Premium") && getParametersResponse.getData().getProductoCombustible() != null) {
                            this.radioComTodos.setChecked(false);
                            this.radioComMagna.setChecked(false);
                            this.radioComPremium.setChecked(true);
                            this.radioComDiesel.setChecked(false);
                            this.radioComGaslp.setChecked(false);
                            return;
                        }
                        if (!getParametersResponse.getData().getProductoCombustible().equals("Diesel") && getParametersResponse.getData().getProductoCombustible() != null) {
                            this.radioComTodos.setChecked(false);
                            this.radioComMagna.setChecked(false);
                            this.radioComPremium.setChecked(false);
                            this.radioComDiesel.setChecked(true);
                            this.radioComGaslp.setChecked(false);
                            return;
                        }
                        if (!getParametersResponse.getData().getProductoCombustible().equals("GasLP") && getParametersResponse.getData().getProductoCombustible() != null) {
                            this.radioComTodos.setChecked(false);
                            this.radioComMagna.setChecked(false);
                            this.radioComPremium.setChecked(false);
                            this.radioComDiesel.setChecked(false);
                            this.radioComGaslp.setChecked(true);
                            return;
                        }
                        this.radioComTodos.setChecked(false);
                        this.radioComMagna.setChecked(false);
                        this.radioComPremium.setChecked(false);
                        this.radioComDiesel.setChecked(false);
                        this.radioComGaslp.setChecked(false);
                        return;
                    }
                    return;
                }
                if (getParametersResponse.getData().getDaysOfCharge().isAllWeek()) {
                    this.tvConsumoSemanalTitle.setText("Consumir toda la semana: ");
                    this.rlWeeklyConsumption.setVisibility(8);
                    this.switchWeeklyConsumption.setChecked(true);
                } else {
                    this.rlWeeklyConsumption.setVisibility(0);
                    this.tvConsumoSemanalTitle.setText("Únicamente los días: ");
                    List<Boolean> days2 = getParametersResponse.getData().getDaysOfCharge().getDays();
                    this.checkBoxSunday.setChecked(days2.get(0).booleanValue());
                    this.checkBoxMonday.setChecked(days2.get(1).booleanValue());
                    this.checkBoxTuesday.setChecked(days2.get(2).booleanValue());
                    this.checkBoxWednesday.setChecked(days2.get(3).booleanValue());
                    this.checkBoxThursday.setChecked(days2.get(4).booleanValue());
                    this.checkBoxFriday.setChecked(days2.get(5).booleanValue());
                    this.checkBoxSaturday.setChecked(days2.get(6).booleanValue());
                }
                if (!getParametersResponse.getData().getChargeFrequency().isUnlimited()) {
                }
                if (getParametersResponse.getData().isPlateIsRequired()) {
                }
                if (this.card.getCardType() != 2) {
                }
                this.etUserField.setText(getParametersResponse.getData().getUsuario());
                this.etPlacasField.setText(getParametersResponse.getData().getPlacas());
                if (!getParametersResponse.getData().getConsumo24Horas().equals("NO")) {
                }
                if (!getParametersResponse.getData().getConsumoDiasFestivos().equals("NO")) {
                }
                if (!getParametersResponse.getData().getPedirOdometro().equals("NO")) {
                }
                if (!getParametersResponse.getData().getDispersionAutomatica().equals("Acumulacion")) {
                }
                if (!getParametersResponse.getData().getDispersionAutomatica().equals("Complemento")) {
                }
                this.rlPeriocidad.setVisibility(8);
                this.switchDispersion.setChecked(false);
                this.rlDispersionRadios.setVisibility(8);
                this.etDispersionMontoField.setText("0");
                if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Diario")) {
                }
                if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Semanal")) {
                }
                if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Quincenal")) {
                }
                if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("Mensual")) {
                }
                if (!getParametersResponse.getData().getDispersionPeriodicidad().equals("SinLimite")) {
                }
                this.radioPDiario.setChecked(false);
                this.radioPSemanal.setChecked(false);
                this.radioPQuincenal.setChecked(false);
                this.radioPMensual.setChecked(false);
                this.radioPSinLimites.setChecked(false);
                if (!getParametersResponse.getData().getTanqueSinLimite().equals("SI")) {
                }
                this.switchCapacidadTanque.setChecked(false);
                this.tvSwitchCapacidadTanqueTitle.setText("Capacidad máxima en litros: ");
                this.tvNoLimitCapacidadTanque.setVisibility(8);
                this.rlMaxLitros.setVisibility(0);
                this.etMaxLitros.setText(getParametersResponse.getData().getTanqueCapacidad() + "");
                if (!getParametersResponse.getData().getProductoCombustible().equals("Todas")) {
                }
                if (!getParametersResponse.getData().getProductoCombustible().equals("Magna")) {
                }
                if (!getParametersResponse.getData().getProductoCombustible().equals("Premium")) {
                }
                if (!getParametersResponse.getData().getProductoCombustible().equals("Diesel")) {
                }
                if (!getParametersResponse.getData().getProductoCombustible().equals("GasLP")) {
                }
                this.radioComTodos.setChecked(false);
                this.radioComMagna.setChecked(false);
                this.radioComPremium.setChecked(false);
                this.radioComDiesel.setChecked(false);
                this.radioComGaslp.setChecked(false);
                return;
            }
            return;
        }
        new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.getErrorType(getParametersResponse.getCodeResponse()), getParametersResponse.getMessage());
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public AdministratorCardsModel createPresentationModel() {
        return new AdministratorCardsModel();
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onAssignAmountSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onChangeCardStatusSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onErrorGetCards(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onGetLastTransactionsSuccess(LastTransactionsResponse lastTransactionsResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onRefundAmountSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onResetNipError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onResetNipSuccess(BaseResponse baseResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSearchCardError(String str) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSearchCardSuccess(SearchCardResponse searchCardResponse) {
    }

    @Override // company.codeman.efectivale.navigations.home.administratorscards.AdministratorCardsView
    public void onSuccessGetCards(GetCardsResponse getCardsResponse) {
    }
}
