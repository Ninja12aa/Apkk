package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.billCancel.CancelBillViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentBillDetailBindingImpl extends FragmentBillDetailBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener commentCancellationInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.card_bill_detail, 2);
        sparseIntArray.put(R.id.img_id, 3);
        sparseIntArray.put(R.id.txt_label_id, 4);
        sparseIntArray.put(R.id.txt_value_id, 5);
        sparseIntArray.put(R.id.img_hour, 6);
        sparseIntArray.put(R.id.txt_label_hour, 7);
        sparseIntArray.put(R.id.txt_value_hour, 8);
        sparseIntArray.put(R.id.img_date, 9);
        sparseIntArray.put(R.id.txt_label_date, 10);
        sparseIntArray.put(R.id.txt_value_date, 11);
        sparseIntArray.put(R.id.img_amount, 12);
        sparseIntArray.put(R.id.txt_label_amount, 13);
        sparseIntArray.put(R.id.txt_value_amount, 14);
        sparseIntArray.put(R.id.loader, 15);
        sparseIntArray.put(R.id.btn_download_pdf, 16);
        sparseIntArray.put(R.id.btn_download_xml, 17);
        sparseIntArray.put(R.id.txt_title_label, 18);
        sparseIntArray.put(R.id.txt_label_current_month, 19);
        sparseIntArray.put(R.id.reason_cancellation_input_layout, 20);
        sparseIntArray.put(R.id.reason_cancellation_autocomplete_textview, 21);
        sparseIntArray.put(R.id.comment_cancellation_input_layout, 22);
        sparseIntArray.put(R.id.btn_cancel, 23);
    }

    public FragmentBillDetailBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 24, sIncludes, sViewsWithIds));
    }

    private FragmentBillDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialButton) objArr[23], (MaterialButton) objArr[16], (MaterialButton) objArr[17], (MaterialCardView) objArr[2], (TextInputEditText) objArr[1], (TextInputLayout) objArr[22], (ImageView) objArr[12], (ImageView) objArr[9], (ImageView) objArr[6], (ImageView) objArr[3], (ProgressBar) objArr[15], (AutoCompleteTextView) objArr[21], (TextInputLayout) objArr[20], (TextView) objArr[13], (TextView) objArr[19], (TextView) objArr[10], (TextView) objArr[7], (TextView) objArr[4], (TextView) objArr[18], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[8], (TextView) objArr[5]);
        this.commentCancellationInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentBillDetailBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentBillDetailBindingImpl.this.commentCancellationInput);
                CancelBillViewModel cancelBillViewModel = FragmentBillDetailBindingImpl.this.mViewModel;
                if (cancelBillViewModel != null) {
                    cancelBillViewModel.setComment(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.commentCancellationInput.setTag(null);
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.mDirtyFlags != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        if (1 != i) {
            return false;
        }
        setViewModel((CancelBillViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentBillDetailBinding
    public void setViewModel(CancelBillViewModel cancelBillViewModel) {
        this.mViewModel = cancelBillViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        CancelBillViewModel cancelBillViewModel = this.mViewModel;
        long j2 = 3 & j;
        String comment = (j2 == 0 || cancelBillViewModel == null) ? null : cancelBillViewModel.getComment();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.commentCancellationInput, comment);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.commentCancellationInput, null, null, null, this.commentCancellationInputandroidTextAttrChanged);
        }
    }
}
