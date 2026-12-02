package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.billCancel.CancelBillViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentBillDetailBinding extends ViewDataBinding {
    public final MaterialButton btnCancel;
    public final MaterialButton btnDownloadPdf;
    public final MaterialButton btnDownloadXml;
    public final MaterialCardView cardBillDetail;
    public final TextInputEditText commentCancellationInput;
    public final TextInputLayout commentCancellationInputLayout;
    public final ImageView imgAmount;
    public final ImageView imgDate;
    public final ImageView imgHour;
    public final ImageView imgId;
    public final ProgressBar loader;

    @Bindable
    protected CancelBillViewModel mViewModel;
    public final AutoCompleteTextView reasonCancellationAutocompleteTextview;
    public final TextInputLayout reasonCancellationInputLayout;
    public final TextView txtLabelAmount;
    public final TextView txtLabelCurrentMonth;
    public final TextView txtLabelDate;
    public final TextView txtLabelHour;
    public final TextView txtLabelId;
    public final TextView txtTitleLabel;
    public final TextView txtValueAmount;
    public final TextView txtValueDate;
    public final TextView txtValueHour;
    public final TextView txtValueId;

    public abstract void setViewModel(CancelBillViewModel cancelBillViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentBillDetailBinding(Object obj, View view, int i, MaterialButton materialButton, MaterialButton materialButton2, MaterialButton materialButton3, MaterialCardView materialCardView, TextInputEditText textInputEditText, TextInputLayout textInputLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ProgressBar progressBar, AutoCompleteTextView autoCompleteTextView, TextInputLayout textInputLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i);
        this.btnCancel = materialButton;
        this.btnDownloadPdf = materialButton2;
        this.btnDownloadXml = materialButton3;
        this.cardBillDetail = materialCardView;
        this.commentCancellationInput = textInputEditText;
        this.commentCancellationInputLayout = textInputLayout;
        this.imgAmount = imageView;
        this.imgDate = imageView2;
        this.imgHour = imageView3;
        this.imgId = imageView4;
        this.loader = progressBar;
        this.reasonCancellationAutocompleteTextview = autoCompleteTextView;
        this.reasonCancellationInputLayout = textInputLayout2;
        this.txtLabelAmount = textView;
        this.txtLabelCurrentMonth = textView2;
        this.txtLabelDate = textView3;
        this.txtLabelHour = textView4;
        this.txtLabelId = textView5;
        this.txtTitleLabel = textView6;
        this.txtValueAmount = textView7;
        this.txtValueDate = textView8;
        this.txtValueHour = textView9;
        this.txtValueId = textView10;
    }

    public CancelBillViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentBillDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBillDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentBillDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_bill_detail, viewGroup, z, obj);
    }

    public static FragmentBillDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBillDetailBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentBillDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_bill_detail, null, false, obj);
    }

    public static FragmentBillDetailBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentBillDetailBinding bind(View view, Object obj) {
        return (FragmentBillDetailBinding) bind(obj, view, R.layout.fragment_bill_detail);
    }
}
