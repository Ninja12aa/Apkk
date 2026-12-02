package company.codeman.efectivale.navigations.home.addnewcard;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.fragment.app.q;
import b5.h;
import butterknife.BindView;
import com.google.android.material.textfield.TextInputLayout;
import company.codeman.efectivale.EfectivaleApplication;
import company.codeman.efectivale.R;
import company.codeman.efectivale.base.BaseFragmentMVP;
import company.codeman.efectivale.connection.beans.ErrorResponseEnum;
import company.codeman.efectivale.connection.interactors.beans.responses.AddCardResponse;
import company.codeman.efectivale.navigations.home.mycardsfragment.MyCardModel;
import company.codeman.efectivale.ui.EfectivaleButton;
import company.codeman.efectivale.ui.EfectivaleEditText;
import company.codeman.efectivale.ui.EfectivaleTextView;
import company.codeman.efectivale.utils.DialogBuilder;
import java.util.Calendar;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class AddNewCardFragment extends BaseFragmentMVP<AddNewCardModel, AddNewCardView, AddNewCardPresenter> implements AddNewCardView {

    @BindView
    Button btnCancel;

    @BindView
    EfectivaleButton btnCancelCod;

    @BindView
    EfectivaleButton btnContinueCod;

    @BindView
    Button btnSalve;
    private Calendar calendar;

    @BindView
    EfectivaleEditText etCodigo;

    @BindView
    EfectivaleEditText etDateExpiration;

    @BindView
    EfectivaleEditText etEmployerNumber;

    @BindView
    EfectivaleEditText etNipNumber;

    @BindView
    EfectivaleEditText etNumberCard;
    private int idCardSelect;

    @BindView
    ImageView ivTypeCard;

    @BindView
    LinearLayout llErrorEmptyDateExpiration;

    @BindView
    LinearLayout llErrorEmptyNumberCard;

    @BindView
    EfectivaleTextView llErrorEmptyNumberCardText;

    @BindView
    LinearLayout llErrorEmptyNumberEmployer;

    @BindView
    LinearLayout llErrorEmptyNumberNip;
    private ProgressDialog progressDialog;

    @BindView
    RelativeLayout rlDateExpitation;

    @BindView
    RelativeLayout rlNumberEmployer;

    @BindView
    RelativeLayout rlNumberNip;

    @BindView
    RelativeLayout rlVerifyCodCont;

    @BindView
    Spinner spinnerTypeCard;

    @BindView
    TextInputLayout tilDateExpiration;

    @BindView
    TextInputLayout tilEmployerNumber;

    @BindView
    TextInputLayout tilNipNumber;

    @BindView
    TextInputLayout tilNumberCard;

    @BindView
    EfectivaleTextView tvErrorEmployer;

    @BindView
    EfectivaleTextView tvErrorNip;
    private DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.1
        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i6, int i7, int i8) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, i8);
            calendar.set(2, i7);
            calendar.set(1, i6);
            AddNewCardFragment.this.etDateExpiration.setText(b5.a.b().format(calendar.getTime()));
        }
    };
    private AdapterView.OnItemSelectedListener onItemSelectedListener = new AdapterView.OnItemSelectedListener() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.2
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i6, long j6) {
            AddNewCardFragment.this.etNipNumber.setText("");
            String valueOf = String.valueOf(adapterView.getItemAtPosition(i6));
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_gas))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(0);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(8);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231012);
                AddNewCardFragment addNewCardFragment = AddNewCardFragment.this;
                addNewCardFragment.tilNumberCard.setHint(addNewCardFragment.getString(R.string.enter_number_card));
                AddNewCardFragment addNewCardFragment2 = AddNewCardFragment.this;
                addNewCardFragment2.tilNipNumber.setHint(addNewCardFragment2.getString(R.string.enter_nip));
                AddNewCardFragment addNewCardFragment3 = AddNewCardFragment.this;
                addNewCardFragment3.llErrorEmptyNumberCardText.setText(addNewCardFragment3.getString(R.string.error_empty_number_card));
                AddNewCardFragment addNewCardFragment4 = AddNewCardFragment.this;
                addNewCardFragment4.tvErrorNip.setText(addNewCardFragment4.getString(R.string.error_empty_nip));
                AddNewCardFragment.this.idCardSelect = 2;
                return;
            }
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_tag_plus))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(0);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(8);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231013);
                AddNewCardFragment addNewCardFragment5 = AddNewCardFragment.this;
                addNewCardFragment5.tilNumberCard.setHint(addNewCardFragment5.getString(R.string.enter_number_tag));
                AddNewCardFragment addNewCardFragment6 = AddNewCardFragment.this;
                addNewCardFragment6.llErrorEmptyNumberCardText.setText(addNewCardFragment6.getString(R.string.error_empty_number_tag));
                AddNewCardFragment addNewCardFragment7 = AddNewCardFragment.this;
                addNewCardFragment7.tilNipNumber.setHint(addNewCardFragment7.getString(R.string.enter_nip));
                AddNewCardFragment addNewCardFragment8 = AddNewCardFragment.this;
                addNewCardFragment8.tvErrorNip.setText(addNewCardFragment8.getString(R.string.error_empty_nip));
                AddNewCardFragment.this.idCardSelect = 8;
                return;
            }
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_corporate))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(8);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(0);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231016);
                AddNewCardFragment addNewCardFragment9 = AddNewCardFragment.this;
                addNewCardFragment9.tilNumberCard.setHint(addNewCardFragment9.getString(R.string.enter_number_card));
                AddNewCardFragment addNewCardFragment10 = AddNewCardFragment.this;
                addNewCardFragment10.tilEmployerNumber.setHint(addNewCardFragment10.getString(R.string.enter_number_employe));
                AddNewCardFragment addNewCardFragment11 = AddNewCardFragment.this;
                addNewCardFragment11.llErrorEmptyNumberCardText.setText(addNewCardFragment11.getString(R.string.error_empty_number_card));
                AddNewCardFragment addNewCardFragment12 = AddNewCardFragment.this;
                addNewCardFragment12.tvErrorEmployer.setText(addNewCardFragment12.getString(R.string.error_empty_number_employee));
                AddNewCardFragment.this.idCardSelect = 3;
                return;
            }
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_eat))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(8);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(0);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231015);
                AddNewCardFragment addNewCardFragment13 = AddNewCardFragment.this;
                addNewCardFragment13.tilNumberCard.setHint(addNewCardFragment13.getString(R.string.enter_number_card));
                AddNewCardFragment addNewCardFragment14 = AddNewCardFragment.this;
                addNewCardFragment14.tilEmployerNumber.setHint(addNewCardFragment14.getString(R.string.enter_number_employe));
                AddNewCardFragment addNewCardFragment15 = AddNewCardFragment.this;
                addNewCardFragment15.llErrorEmptyNumberCardText.setText(addNewCardFragment15.getString(R.string.error_empty_number_card));
                AddNewCardFragment addNewCardFragment16 = AddNewCardFragment.this;
                addNewCardFragment16.tvErrorEmployer.setText(addNewCardFragment16.getString(R.string.error_empty_number_employee));
                AddNewCardFragment.this.idCardSelect = 5;
                return;
            }
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_pantry))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(8);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(0);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231017);
                AddNewCardFragment addNewCardFragment17 = AddNewCardFragment.this;
                addNewCardFragment17.tilNumberCard.setHint(addNewCardFragment17.getString(R.string.enter_number_card));
                AddNewCardFragment addNewCardFragment18 = AddNewCardFragment.this;
                addNewCardFragment18.tilEmployerNumber.setHint(addNewCardFragment18.getString(R.string.enter_number_employe));
                AddNewCardFragment addNewCardFragment19 = AddNewCardFragment.this;
                addNewCardFragment19.llErrorEmptyNumberCardText.setText(addNewCardFragment19.getString(R.string.error_empty_number_card));
                AddNewCardFragment addNewCardFragment20 = AddNewCardFragment.this;
                addNewCardFragment20.tvErrorEmployer.setText(addNewCardFragment20.getString(R.string.error_empty_number_employee));
                AddNewCardFragment.this.idCardSelect = 4;
                return;
            }
            if (valueOf.equals(AddNewCardFragment.this.getString(R.string.type_card_pantry_plus))) {
                AddNewCardFragment.this.rlNumberNip.setVisibility(8);
                AddNewCardFragment.this.rlNumberEmployer.setVisibility(0);
                AddNewCardFragment.this.ivTypeCard.setImageResource(2131231018);
                AddNewCardFragment addNewCardFragment21 = AddNewCardFragment.this;
                addNewCardFragment21.tilNumberCard.setHint(addNewCardFragment21.getString(R.string.enter_number_card));
                AddNewCardFragment addNewCardFragment22 = AddNewCardFragment.this;
                addNewCardFragment22.tilEmployerNumber.setHint(addNewCardFragment22.getString(R.string.enter_number_employe));
                AddNewCardFragment addNewCardFragment23 = AddNewCardFragment.this;
                addNewCardFragment23.llErrorEmptyNumberCardText.setText(addNewCardFragment23.getString(R.string.error_empty_number_card));
                AddNewCardFragment addNewCardFragment24 = AddNewCardFragment.this;
                addNewCardFragment24.tvErrorEmployer.setText(addNewCardFragment24.getString(R.string.error_empty_number_employee));
                AddNewCardFragment.this.idCardSelect = 6;
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    };
    public View.OnClickListener onClickListener = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_cancel_add_card) {
                if (id != R.id.btn_salve_card) {
                    if (id != R.id.et_date_expiration) {
                        return;
                    }
                    AddNewCardFragment.this.calendar = Calendar.getInstance();
                    new DatePickerDialog(AddNewCardFragment.this.getActivity(), R.style.datepicker, AddNewCardFragment.this.dateSetListener, AddNewCardFragment.this.calendar.get(1), AddNewCardFragment.this.calendar.get(2) + 1, AddNewCardFragment.this.calendar.get(5)) { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.3.1
                        @Override // android.app.AlertDialog, android.app.Dialog
                        protected void onCreate(Bundle bundle) {
                            super.onCreate(bundle);
                            getDatePicker().setMinDate(AddNewCardFragment.this.calendar.getTimeInMillis());
                            Calendar calendar = Calendar.getInstance();
                            calendar.set(calendar.get(1) + 100, calendar.get(2) + 1, calendar.get(5));
                            getDatePicker().setMaxDate(calendar.getTimeInMillis());
                        }
                    }.show();
                    return;
                }
                Log.e("PRUEBAS", "idCardSelect: " + AddNewCardFragment.this.idCardSelect);
                if (AddNewCardFragment.this.isValidateForm()) {
                    Log.e("PRUEBAS", "idCardSelect valid: " + AddNewCardFragment.this.idCardSelect);
                    if (AddNewCardFragment.this.idCardSelect != 6 && AddNewCardFragment.this.idCardSelect != 5) {
                        if (AddNewCardFragment.this.idCardSelect != 2 && AddNewCardFragment.this.idCardSelect != 8) {
                            ((AddNewCardPresenter) AddNewCardFragment.this.getPresenter()).addNewCard(AddNewCardFragment.this.idCardSelect, AddNewCardFragment.this.etNumberCard.getText().toString(), null, AddNewCardFragment.this.etEmployerNumber.getText().toString(), 0);
                            return;
                        } else {
                            ((AddNewCardPresenter) AddNewCardFragment.this.getPresenter()).addNewCard(AddNewCardFragment.this.idCardSelect, AddNewCardFragment.this.etNumberCard.getText().toString(), null, AddNewCardFragment.this.etNipNumber.getText().toString(), 0);
                            return;
                        }
                    }
                    AddNewCardFragment.this.rlVerifyCodCont.setVisibility(0);
                    AddNewCardFragment.this.btnCancel.setEnabled(false);
                    AddNewCardFragment.this.btnSalve.setEnabled(false);
                    AddNewCardFragment.this.spinnerTypeCard.setEnabled(false);
                    AddNewCardFragment.openSoftKeyboard(AddNewCardFragment.this.getContext(), AddNewCardFragment.this.etCodigo);
                    return;
                }
                Log.e("PRUEBAS", "idCardSelect false invalid: " + AddNewCardFragment.this.idCardSelect);
                return;
            }
            AddNewCardFragment.this.getActivity().finish();
        }
    };
    private TextWatcher onTextWatcherListener = new TextWatcher() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.7
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (!AddNewCardFragment.this.etNumberCard.getText().toString().isEmpty()) {
                q activity = AddNewCardFragment.this.getActivity();
                AddNewCardFragment addNewCardFragment = AddNewCardFragment.this;
                h.b(activity, addNewCardFragment.llErrorEmptyNumberCard, addNewCardFragment.tilNumberCard, addNewCardFragment.etNumberCard);
            }
            if (!AddNewCardFragment.this.etDateExpiration.getText().toString().isEmpty() && AddNewCardFragment.this.idCardSelect != 2) {
                q activity2 = AddNewCardFragment.this.getActivity();
                AddNewCardFragment addNewCardFragment2 = AddNewCardFragment.this;
                h.b(activity2, addNewCardFragment2.llErrorEmptyDateExpiration, addNewCardFragment2.tilDateExpiration, addNewCardFragment2.etDateExpiration);
            }
            if (!AddNewCardFragment.this.etNipNumber.getText().toString().isEmpty()) {
                q activity3 = AddNewCardFragment.this.getActivity();
                AddNewCardFragment addNewCardFragment3 = AddNewCardFragment.this;
                h.b(activity3, addNewCardFragment3.llErrorEmptyNumberNip, addNewCardFragment3.tilNipNumber, addNewCardFragment3.etNipNumber);
            } else if (AddNewCardFragment.this.idCardSelect == 5 && AddNewCardFragment.this.etNipNumber.getText().toString().length() > 1) {
                q activity4 = AddNewCardFragment.this.getActivity();
                AddNewCardFragment addNewCardFragment4 = AddNewCardFragment.this;
                h.b(activity4, addNewCardFragment4.llErrorEmptyNumberNip, addNewCardFragment4.tilNipNumber, addNewCardFragment4.etNipNumber);
            } else if (AddNewCardFragment.this.idCardSelect == 3 && AddNewCardFragment.this.etNipNumber.getText().toString().length() > 1) {
                q activity5 = AddNewCardFragment.this.getActivity();
                AddNewCardFragment addNewCardFragment5 = AddNewCardFragment.this;
                h.b(activity5, addNewCardFragment5.llErrorEmptyNumberNip, addNewCardFragment5.tilNipNumber, addNewCardFragment5.etNipNumber);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    };
    public View.OnClickListener onClickListenerVerifyAdd = new View.OnClickListener() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.8
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id != R.id.btn_button_continue_cod_add) {
                if (id != R.id.btn_cancel_cod_add) {
                    return;
                }
                AddNewCardFragment.this.btnCancel.setEnabled(true);
                AddNewCardFragment.this.btnSalve.setEnabled(true);
                AddNewCardFragment.this.spinnerTypeCard.setEnabled(true);
                AddNewCardFragment.this.rlVerifyCodCont.setVisibility(8);
                return;
            }
            String trim = AddNewCardFragment.this.etCodigo.getText().toString().trim();
            if (AddNewCardFragment.this.isValidateNip()) {
                if (!trim.isEmpty()) {
                    try {
                        int parseInt = Integer.parseInt(trim);
                        if (AddNewCardFragment.this.idCardSelect != 2 && AddNewCardFragment.this.idCardSelect != 8) {
                            ((AddNewCardPresenter) AddNewCardFragment.this.getPresenter()).addNewCard(AddNewCardFragment.this.idCardSelect, AddNewCardFragment.this.etNumberCard.getText().toString(), null, AddNewCardFragment.this.etEmployerNumber.getText().toString(), parseInt);
                            return;
                        } else {
                            ((AddNewCardPresenter) AddNewCardFragment.this.getPresenter()).addNewCard(AddNewCardFragment.this.idCardSelect, AddNewCardFragment.this.etNumberCard.getText().toString(), null, AddNewCardFragment.this.etNipNumber.getText().toString(), 0);
                            return;
                        }
                    } catch (NumberFormatException unused) {
                        AddNewCardFragment addNewCardFragment = AddNewCardFragment.this;
                        addNewCardFragment.etCodigo.setError(((BaseFragmentMVP) addNewCardFragment).context.getString(R.string.error_invalid_nip));
                        return;
                    }
                }
                AddNewCardFragment addNewCardFragment2 = AddNewCardFragment.this;
                addNewCardFragment2.etCodigo.setError(((BaseFragmentMVP) addNewCardFragment2).context.getString(R.string.error_field_required));
                return;
            }
            DialogBuilder.a(((BaseFragmentMVP) AddNewCardFragment.this).context.getString(R.string.dialog_validate_nip), ((BaseFragmentMVP) AddNewCardFragment.this).context.getString(R.string.action_accept), ((BaseFragmentMVP) AddNewCardFragment.this).context, true);
        }
    };

    public static void hideSoftKeyboard(final Context context, final View view) {
        if (context == null) {
            return;
        }
        view.requestFocus();
        view.postDelayed(new Runnable() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.4
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }, 1000L);
    }

    private ArrayAdapter<CharSequence> initSpinner() {
        ArrayAdapter<CharSequence> createFromResource = ArrayAdapter.createFromResource(getActivity(), R.array.string_array_type_card, R.layout.item_spinner);
        createFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return createFromResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidateForm() {
        String trim = this.etNumberCard.getText().toString().trim();
        if (trim.isEmpty()) {
            h.c(getActivity(), this.llErrorEmptyNumberCard, this.tilNumberCard, this.etNumberCard);
            return false;
        }
        int i6 = this.idCardSelect;
        if (i6 != 2) {
            if (i6 != 3) {
                if (i6 != 4) {
                    if (i6 != 5) {
                        if (i6 != 6) {
                            if (i6 == 8 && trim.length() >= 6 && (trim.startsWith("542917") || trim.startsWith("50625416") || trim.startsWith("62731811") || trim.startsWith("50641315") || trim.startsWith("50625411"))) {
                                this.llErrorEmptyNumberCardText.setText("Tipo de tarjeta incorrecto, selecciona el tipo correcto.");
                                h.c(getActivity(), this.llErrorEmptyNumberCard, this.tilNumberCard, this.etNumberCard);
                                return false;
                            }
                        } else if (!trim.startsWith("50625411")) {
                            showFormatError();
                            return false;
                        }
                    } else if (!trim.startsWith("50641315")) {
                        showFormatError();
                        return false;
                    }
                } else if (!trim.startsWith("62731811")) {
                    showFormatError();
                    return false;
                }
            } else if (!trim.startsWith("50625416")) {
                showFormatError();
                return false;
            }
        } else if (trim.length() >= 6) {
            if (trim.startsWith("542917") || trim.startsWith("50625416") || trim.startsWith("62731811") || trim.startsWith("50641315") || trim.startsWith("50625411")) {
                this.llErrorEmptyNumberCardText.setText("Tipo de tarjeta incorrecto, selecciona el tipo correcto.");
                h.c(getActivity(), this.llErrorEmptyNumberCard, this.tilNumberCard, this.etNumberCard);
                return false;
            }
        } else {
            this.llErrorEmptyNumberCardText.setText("La tarjeta debe tener 6 o más dígitos.");
            h.c(getActivity(), this.llErrorEmptyNumberCard, this.tilNumberCard, this.etNumberCard);
            return false;
        }
        int i7 = this.idCardSelect;
        if (i7 != 2 && i7 != 8 && this.etEmployerNumber.getText().toString().isEmpty()) {
            h.c(getActivity(), this.llErrorEmptyNumberEmployer, this.tilEmployerNumber, this.etEmployerNumber);
            return false;
        }
        int i8 = this.idCardSelect;
        if ((i8 == 2 || i8 == 8) && this.etNipNumber.getText().toString().isEmpty()) {
            h.c(getActivity(), this.llErrorEmptyNumberNip, this.tilNipNumber, this.etNipNumber);
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidateNip() {
        String trim = this.etCodigo.getText().toString().trim();
        if (!trim.isEmpty() && trim.length() >= 4) {
            return trim.matches("\\d+");
        }
        return false;
    }

    public static void openSoftKeyboard(final Context context, final EditText editText) {
        editText.requestFocus();
        editText.postDelayed(new Runnable() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.6
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(editText, 1);
            }
        }, 1000L);
    }

    private void showFormatError() {
        this.llErrorEmptyNumberCardText.setText("Tipo de tarjeta incorrecto, selecciona el tipo correcto.");
        h.c(getActivity(), this.llErrorEmptyNumberCard, this.tilNumberCard, this.etNumberCard);
    }

    @NonNull
    protected MyCardModel createPresentationModel2() {
        return new MyCardModel();
    }

    @Override // company.codeman.efectivale.base.BaseFragmentMVP
    protected int getFragmentLayout() {
        return R.layout.fragment_add_card;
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
        this.spinnerTypeCard.setAdapter((SpinnerAdapter) initSpinner());
        this.spinnerTypeCard.setOnItemSelectedListener(this.onItemSelectedListener);
        this.etDateExpiration.setOnClickListener(this.onClickListener);
        this.btnCancel.setOnClickListener(this.onClickListener);
        this.btnSalve.setOnClickListener(this.onClickListener);
        this.etNumberCard.addTextChangedListener(this.onTextWatcherListener);
        this.etDateExpiration.addTextChangedListener(this.onTextWatcherListener);
        this.etNipNumber.addTextChangedListener(this.onTextWatcherListener);
        this.rlVerifyCodCont.setVisibility(8);
        this.btnCancelCod.setOnClickListener(this.onClickListenerVerifyAdd);
        this.btnContinueCod.setOnClickListener(this.onClickListenerVerifyAdd);
    }

    @Override // company.codeman.efectivale.navigations.home.addnewcard.AddNewCardView
    public void onErrorAddNewCard(String str) {
        DialogBuilder.a(str, getString(R.string.action_accept), getActivity(), false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }

    @Override // company.codeman.efectivale.navigations.home.addnewcard.AddNewCardView
    public void onSuccessAddNewCard(AddCardResponse addCardResponse) {
        String str;
        EfectivaleEditText efectivaleEditText;
        this.btnCancel.setEnabled(true);
        this.btnSalve.setEnabled(true);
        this.spinnerTypeCard.setEnabled(true);
        this.rlVerifyCodCont.setVisibility(8);
        try {
            if (addCardResponse.getCodeResponse() == 0 && addCardResponse.getMessage() != null) {
                if (addCardResponse.getData() != null && (efectivaleEditText = this.etNumberCard) != null) {
                    addCardResponse.getData().setCardNumber(efectivaleEditText.getText().toString().replace(" ", "").trim());
                }
                Intent intent = getActivity().getIntent();
                intent.putExtra("ARG_DATA_NEW_CARD", addCardResponse);
                getActivity().setResult(-1, intent);
                EfectivaleApplication.d().e().k("KEY_UPDATE_CARD", true);
                EfectivaleApplication.d().e().k("KEY_ADD_NEW_CARD", true);
                getActivity().finish();
                return;
            }
            q activity = getActivity();
            ErrorResponseEnum errorType = ErrorResponseEnum.getErrorType(addCardResponse.getCodeResponse());
            if (addCardResponse.getMessage() != null) {
                str = addCardResponse.getMessage();
            } else {
                str = "No se encontró información de los datos enviados, revise detenidamente.";
            }
            new company.codeman.efectivale.utils.a(activity, errorType, str);
        } catch (Exception e6) {
            Log.e("PRUEBAS", "addNewCard onSuccessAddNewCard" + e6);
        }
    }

    @Override // io.appflate.droidmvp.DroidMVPFragment
    protected void performFieldInjection() {
        EfectivaleApplication.b().inject(this);
    }

    @Override // company.codeman.efectivale.base.BaseViewMVP
    public void showLoading() {
        ProgressDialog progressDialog = this.progressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            return;
        }
        this.progressDialog = DialogBuilder.e(getString(R.string.loading_wait_moment), getContext(), false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.appflate.droidmvp.DroidMVPFragment
    @NonNull
    public AddNewCardModel createPresentationModel() {
        return new AddNewCardModel();
    }

    public static void hideSoftKeyboard(final Context context, final EditText editText) {
        editText.requestFocus();
        editText.postDelayed(new Runnable() { // from class: company.codeman.efectivale.navigations.home.addnewcard.AddNewCardFragment.5
            static final /* synthetic */ boolean $assertionsDisabled = false;

            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
            }
        }, 1000L);
    }
}
