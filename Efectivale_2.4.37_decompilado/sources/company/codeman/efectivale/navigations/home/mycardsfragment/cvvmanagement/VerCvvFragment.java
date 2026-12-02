package company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import butterknife.BindView;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvApiResponse;
import company.codeman.efectivale.connection.interactors.beans.responses.VerCvvResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.beans.DataCards;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import e5.b;
import java.security.GeneralSecurityException;
import java.util.Locale;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class VerCvvFragment extends BaseFragmentMVP<VerCvvViewModel, VerCvvView, VerCvvPresenter> implements VerCvvView {
    private static final Log log = LogFactory.getLog(VerCvvFragment.class);

    @BindView
    EfectivaleTextView BtnCvv;

    @BindView
    ImageView blackCardContiner;

    @BindView
    ImageView blueCardContiner;

    @BindView
    EfectivaleButton btnCancelCod;

    @BindView
    EfectivaleButton btnContinueCod;

    @BindView
    EfectivaleTextView cardNumber;
    private String codeVerify;

    @BindView
    EfectivaleTextView cvvText;
    private DataCards dataCards;

    @BindView
    ImageView digitalCardContiner;

    @BindView
    EfectivaleEditText etCodigo;

    @BindView
    ImageView imgCard;

    @BindView
    ImageView imgTimer;
    private long mTimeLeftInMill;
    private VerCvvViewModel mViewModel;
    private ProgressDialog progressDialog;

    @BindView
    ImageView redCardContiner;

    @BindView
    RelativeLayout rlCodVerifyCont;

    @BindView
    EfectivaleTextView textInfoCod;
    private CountDownTimer timer;

    @BindView
    EfectivaleTextView title;

    @BindView
    EfectivaleTextView txtInfo;

    @BindView
    EfectivaleTextView txtInfo2;

    @BindView
    EfectivaleTextView txtTimer;

    @BindView
    ImageView yellowCardContiner;
    public View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() != R.id.text_show) {
                return;
            }
            if (VerCvvFragment.this.dataCards.getCardType() == 7) {
                ((CvvManagementActivity) VerCvvFragment.this.getActivity()).sendVerCvv(VerCvvFragment.this.dataCards.getCardNumber(), VerCvvFragment.this.dataCards.getCardType(), VerCvvFragment.this.dataCards.getCliente(), VerCvvFragment.this.dataCards.getConsignatario());
            } else {
                VerCvvFragment.this.rlCodVerifyCont.setVisibility(0);
            }
        }
    };
    public View.OnClickListener onClickImgListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(VerCvvFragment.this.imgCard, "scaleX", 1.0f, 0.0f);
            final ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(VerCvvFragment.this.imgCard, "scaleX", 0.0f, 1.0f);
            ofFloat.setInterpolator(new DecelerateInterpolator());
            ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.3.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (VerCvvFragment.this.imgCard.getDrawable().getConstantState() == VerCvvFragment.this.getResources().getDrawable(2131231034).getConstantState()) {
                        VerCvvFragment.this.imgCard.setImageResource(2131231038);
                        VerCvvFragment.this.cardNumber.setVisibility(4);
                    } else {
                        VerCvvFragment.this.imgCard.setImageResource(2131231034);
                        VerCvvFragment.this.cardNumber.setVisibility(0);
                    }
                    ofFloat2.start();
                }
            });
            ofFloat.start();
        }
    };
    public View.OnClickListener onClickListenerVerify = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_button_continue_cod) {
                if (id != R.id.btn_cancel_cod) {
                    return;
                }
                VerCvvFragment.this.getActivity().onBackPressed();
            } else if (VerCvvFragment.this.isValidateForm()) {
                ((VerCvvPresenter) VerCvvFragment.this.getPresenter()).verifyCod(VerCvvFragment.this.dataCards.getCardNumber(), VerCvvFragment.this.etCodigo.getText().toString());
            } else {
                DialogBuilder.a(((BaseFragmentMVP) VerCvvFragment.this).context.getString(R.string.dialog_validate_cod), ((BaseFragmentMVP) VerCvvFragment.this).context.getString(R.string.action_accept), ((BaseFragmentMVP) VerCvvFragment.this).context, true);
            }
        }
    };
    public View.OnClickListener onClickListenerVerifyCvv = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_button_continue_cod) {
                if (id == R.id.btn_cancel_cod) {
                    VerCvvFragment.this.rlCodVerifyCont.setVisibility(8);
                    VerCvvFragment.this.etCodigo.setText("");
                    try {
                        ((InputMethodManager) VerCvvFragment.this.getActivity().getSystemService("input_method")).hideSoftInputFromWindow(VerCvvFragment.this.rlCodVerifyCont.getWindowToken(), 0);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            }
            android.util.Log.i("probando", "le doy a continuar");
            if (VerCvvFragment.this.isValidateForm()) {
                String trim = VerCvvFragment.this.etCodigo.getText().toString().trim();
                try {
                    Integer.parseInt(trim);
                    ((CvvManagementActivity) VerCvvFragment.this.getActivity()).sendVerCvv(VerCvvFragment.this.dataCards.getCardNumber(), VerCvvFragment.this.dataCards.getCardType(), VerCvvFragment.this.dataCards.getCliente(), VerCvvFragment.this.dataCards.getConsignatario(), trim);
                    return;
                } catch (NumberFormatException unused2) {
                    DialogBuilder.a("El código es inválido", "Aceptar", ((BaseFragmentMVP) VerCvvFragment.this).context, true);
                    return;
                }
            }
            DialogBuilder.a(((BaseFragmentMVP) VerCvvFragment.this).context.getString(R.string.dialog_validate_nip), ((BaseFragmentMVP) VerCvvFragment.this).context.getString(R.string.action_accept), ((BaseFragmentMVP) VerCvvFragment.this).context, true);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTimerFinish(boolean z6, int i6) {
        String str;
        this.BtnCvv.setVisibility(0);
        this.cvvText.setVisibility(4);
        this.BtnCvv.setOnClickListener(this.onClickListener);
        if (z6) {
            this.BtnCvv.setText("Obtener");
            this.txtInfo.setText("Tu NIP dinámico tendrá una \n validez limitada de tiempo.");
            return;
        }
        this.txtInfo.setText("Tu código de seguridad(CVV) tendrá una \n validez limitada de tiempo");
        this.txtTimer.setText("00:00 min.");
        this.txtInfo2.setVisibility(0);
        EfectivaleTextView efectivaleTextView = this.BtnCvv;
        if (i6 == 0) {
            str = "Mostrar";
        } else {
            str = "Nuevo";
        }
        efectivaleTextView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidateForm() {
        String trim = this.etCodigo.getText().toString().trim();
        if (!trim.isEmpty() && trim.length() >= 4) {
            return trim.matches("\\d+");
        }
        return false;
    }

    public static VerCvvFragment newInstance() {
        return new VerCvvFragment();
    }

    private void setCardImage(int i6) {
        switch (i6) {
            case 2:
                this.imgCard.setImageResource(2131231031);
                this.yellowCardContiner.setVisibility(8);
                this.redCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(0);
                return;
            case 3:
                this.imgCard.setImageResource(2131231052);
                return;
            case 4:
                this.imgCard.setImageResource(2131231057);
                this.redCardContiner.setVisibility(0);
                this.yellowCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(8);
                return;
            case 5:
                this.imgCard.setImageResource(2131231048);
                this.yellowCardContiner.setVisibility(0);
                this.redCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(8);
                return;
            case 6:
                this.imgCard.setImageResource(2131230902);
                this.redCardContiner.setVisibility(0);
                this.yellowCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(8);
                return;
            case 7:
                this.imgCard.setImageResource(2131231034);
                this.yellowCardContiner.setVisibility(8);
                this.redCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(0);
                return;
            case 8:
                this.imgCard.setImageResource(2131231031);
                this.yellowCardContiner.setVisibility(8);
                this.redCardContiner.setVisibility(8);
                this.blackCardContiner.setVisibility(8);
                this.digitalCardContiner.setVisibility(0);
                return;
            default:
                return;
        }
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_ver_cvv;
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

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_ver_cvv, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (VerCvvViewModel.getInstance().getDataCards() != null) {
            this.dataCards = VerCvvViewModel.getInstance().getDataCards();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onSesionExpirada(String str) {
        if (getActivity() != null) {
            new company.codeman.efectivale.utils.a(getActivity(), ErrorResponseEnum.INVALID_SESSION, str);
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onValidateNipError(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onValidateNipSuccess(VerCvvResponse verCvvResponse) {
        int parseInt = Integer.parseInt(verCvvResponse.getData().getCodigo());
        if (parseInt != 2) {
            String message = verCvvResponse.getMessage();
            if (parseInt == 3 || parseInt == 4 || parseInt == 5) {
                message = "NIP incorrecto, favor de validar para evitar un bloqueo temporal que le impida generar CVV Dinámicos";
            }
            onValidateNipError(message);
            return;
        }
        this.rlCodVerifyCont.setVisibility(8);
        try {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.rlCodVerifyCont.getWindowToken(), 0);
        } catch (Exception unused) {
        }
        this.etCodigo.setText("");
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerCvvError(String str) {
        String str2;
        str.getClass();
        if (!str.equals("1")) {
            if (!str.equals("7")) {
                str2 = "No fue posible obtener el CVV, por favor intente más tarde";
            } else {
                str2 = "No fue posible obtener el NIP dinámico, por favor intente más tarde";
            }
        } else {
            str2 = "No fue posible habilitar el E-Commerce, por favor intente más tarde";
        }
        DialogBuilder.a(str2, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerCvvSuccess(VerCvvApiResponse verCvvApiResponse) {
        int parseInt;
        String str;
        final boolean z6;
        String str2;
        String str3;
        if (verCvvApiResponse == null) {
            onValidateNipError("Error en la respuesta del servidor.");
            return;
        }
        if (verCvvApiResponse.getCodeResponse() != 2 && verCvvApiResponse.getCodeResponse() != 0) {
            String message = verCvvApiResponse.getMessage();
            if (verCvvApiResponse.getCodeResponse() == 3 || verCvvApiResponse.getCodeResponse() == 4 || verCvvApiResponse.getCodeResponse() == 5) {
                message = "NIP incorrecto, favor de validar para evitar un bloqueo temporal que le impida generar CVV Dinámicos";
            }
            onValidateNipError(message);
            return;
        }
        try {
            String a7 = e5.a.a(verCvvApiResponse.getData(), verCvvApiResponse.getLlaveSesion());
            if (!a7.isEmpty()) {
                String b7 = b.b(a7, "codigo");
                b.b(a7, "fechaExpiracion");
                String b8 = b.b(a7, "nipdinamico");
                String b9 = b.b(a7, "segundosExpiracion");
                int i6 = 0;
                if (b9.isEmpty()) {
                    parseInt = 0;
                } else {
                    parseInt = Integer.parseInt(b9);
                }
                int parseInt2 = Integer.parseInt(verCvvApiResponse.getCodeResponse() + "");
                String b10 = b.b(a7, "responseMessage");
                int i7 = parseInt / 60;
                if (this.dataCards.getCardType() == 7) {
                    str = b7;
                    z6 = true;
                } else {
                    str = b7;
                    z6 = false;
                }
                if (z6) {
                    str2 = "NIP dinamico";
                } else {
                    str2 = "codigo de seguridad(CVV)";
                }
                if (!z6) {
                    b8 = str;
                }
                if (z6 && parseInt2 != 2) {
                    if (b10.isEmpty()) {
                        b10 = verCvvApiResponse.getMessage();
                    }
                    onValidateNipError(b10);
                    return;
                }
                if (!z6 && parseInt2 != 0) {
                    if (b10.isEmpty()) {
                        b10 = verCvvApiResponse.getMessage();
                    }
                    if (!str.isEmpty()) {
                        i6 = Integer.parseInt(str);
                    }
                    if (i6 >= 3 && i6 <= 5) {
                        b10 = "NIP incorrecto, favor de validar para evitar un bloqueo temporal que le impida generar CVV Dinamicos";
                    }
                    onValidateNipError(b10);
                    return;
                }
                if (getActivity() instanceof CvvManagementActivity) {
                    ((CvvManagementActivity) getActivity()).hideKeyboard();
                }
                this.BtnCvv.setVisibility(8);
                this.BtnCvv.setOnClickListener(null);
                this.cvvText.setVisibility(0);
                this.cvvText.setText(b8);
                if (!z6) {
                    this.rlCodVerifyCont.setVisibility(8);
                    this.etCodigo.setText("");
                    this.txtInfo2.setVisibility(8);
                }
                if (i7 > 1) {
                    str3 = "minutos.";
                } else {
                    str3 = "minuto.";
                }
                this.txtInfo.setText(String.format("Tu %s tiene una \n validez de %d %s", str2, Integer.valueOf(i7), str3));
                CountDownTimer countDownTimer = this.timer;
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
                if (!str.isEmpty()) {
                    i6 = Integer.parseInt(str);
                }
                final int i8 = i6;
                this.timer = new CountDownTimer(parseInt * 1000, 1000L) { // from class: company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvFragment.2
                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        VerCvvFragment.this.handleTimerFinish(z6, i8);
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long j6) {
                        VerCvvFragment.this.mTimeLeftInMill = j6;
                        VerCvvFragment.this.updateCountDownText();
                    }
                }.start();
                return;
            }
            throw new GeneralSecurityException("Error al abrir el bloque de datos seguros.");
        } catch (Exception e6) {
            android.util.Log.e("PRUEBAS", "Error critico al desencriptar el bloque de retorno: " + e6.getMessage());
            onValidateNipError("Operacion no realizada por motivos de seguridad, asegurate de tener la ultima version de la aplicacion.");
        }
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerifyCodError(String str) {
        String str2;
        if (str.equals("3")) {
            str2 = "No se encontró información de la tarjeta";
        } else {
            str2 = "El código de verificación es incorrecto, por favor intente nuevamente";
        }
        DialogBuilder.a(str2, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // company.codeman.efectivale.navigations.home.mycardsfragment.cvvmanagement.VerCvvView
    public void onVerifyCodSuccess(VerCvvResponse verCvvResponse) {
        hideLoading();
        if (Integer.parseInt(verCvvResponse.getData().getCodigo()) != 2) {
            onVerifyCodError(verCvvResponse.getData().getCodigo() + "");
            return;
        }
        this.etCodigo.clearFocus();
        try {
            ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.rlCodVerifyCont.getWindowToken(), 0);
        } catch (Exception unused) {
        }
        this.dataCards.setCliente(verCvvResponse.getData().getCliente());
        this.dataCards.setConsignatario(verCvvResponse.getData().getConsignatario());
        this.rlCodVerifyCont.setVisibility(8);
        this.etCodigo.setText("");
        this.BtnCvv.setOnClickListener(this.onClickListener);
        this.imgCard.setOnClickListener(this.onClickImgListener);
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.mViewModel = (VerCvvViewModel) new ViewModelProvider(this).a(VerCvvViewModel.class);
        DataCards dataCards = VerCvvViewModel.getInstance().getDataCards();
        this.dataCards = dataCards;
        if (dataCards == null) {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().Z0();
                return;
            }
            return;
        }
        setCardImage(dataCards.getCardType());
        this.cvvText.setText("000");
        this.btnCancelCod.setOnClickListener(this.onClickListenerVerify);
        this.btnContinueCod.setOnClickListener(this.onClickListenerVerify);
        if (this.dataCards.getCardType() == 7) {
            this.btnCancelCod.setOnClickListener(this.onClickListenerVerify);
            this.btnContinueCod.setOnClickListener(this.onClickListenerVerify);
            this.cvvText.setText("0000");
            this.BtnCvv.setText("Generar NIP");
            this.title.setText("GENERAR NIP DINÁMICO");
            this.textInfoCod.setText("Por favor ingresa tu NIP de Activación \n (El NIP contiene 4 dígitos) ");
            this.textInfoCod.setHint("NIP de Activación");
            this.cardNumber.setVisibility(0);
            this.cardNumber.setText(this.dataCards.getCardNumber());
            if (getContext() != null) {
                this.txtInfo.setText(getContext().getString(R.string.label_ver_cvv_info_fuel_digital));
            }
            this.txtInfo2.setVisibility(8);
        } else {
            this.rlCodVerifyCont.setVisibility(8);
            this.etCodigo.setText("");
            this.textInfoCod.setHint("");
            this.textInfoCod.setText("Por favor ingresa tu NIP \n (El NIP contiene 4 dígitos) ");
            this.BtnCvv.setOnClickListener(this.onClickListener);
            this.btnCancelCod.setOnClickListener(this.onClickListenerVerifyCvv);
            this.btnContinueCod.setOnClickListener(this.onClickListenerVerifyCvv);
        }
        this.etCodigo.setInputType(18);
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getActivity(), false);
    }

    public void updateCountDownText() {
        long j6 = this.mTimeLeftInMill;
        String format = String.format(Locale.getDefault(), "%02d:%02d", Integer.valueOf((int) ((j6 / 1000) / 60)), Integer.valueOf((int) ((j6 / 1000) % 60)));
        this.txtTimer.setText(format + " min");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public VerCvvViewModel createPresentationModel() {
        return new VerCvvViewModel();
    }
}
