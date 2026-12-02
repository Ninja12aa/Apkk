package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.updateTag.UpdateTagViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentEditTagBindingImpl extends FragmentEditTagBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;
    private InverseBindingListener platesInputandroidTextAttrChanged;
    private InverseBindingListener tagPanInputandroidTextAttrChanged;
    private InverseBindingListener vehicleAliasInputandroidTextAttrChanged;
    private InverseBindingListener vehicleColorInputandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tag_pan_input_layout, 5);
        sparseIntArray.put(R.id.help_tag, 6);
        sparseIntArray.put(R.id.vehicle_alias_input_layout, 7);
        sparseIntArray.put(R.id.help_alias, 8);
        sparseIntArray.put(R.id.category_car_input_layout, 9);
        sparseIntArray.put(R.id.category_car_autocomplete_textview, 10);
        sparseIntArray.put(R.id.brand_input_layout, 11);
        sparseIntArray.put(R.id.brand_autocomplete_textview, 12);
        sparseIntArray.put(R.id.model_input_layout, 13);
        sparseIntArray.put(R.id.model_autocomplete_textview, 14);
        sparseIntArray.put(R.id.vehicle_color_input_layout, 15);
        sparseIntArray.put(R.id.plates_input_layout, 16);
        sparseIntArray.put(R.id.txt_label_required_fields, 17);
        sparseIntArray.put(R.id.btn_continue, 18);
        sparseIntArray.put(R.id.loader, 19);
        sparseIntArray.put(R.id.btn_back, 20);
    }

    public FragmentEditTagBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 21, sIncludes, sViewsWithIds));
    }

    private FragmentEditTagBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AutoCompleteTextView) objArr[12], (TextInputLayout) objArr[11], (Button) objArr[20], (Button) objArr[18], (AutoCompleteTextView) objArr[10], (TextInputLayout) objArr[9], (ImageView) objArr[8], (ImageView) objArr[6], (ProgressBar) objArr[19], (AutoCompleteTextView) objArr[14], (TextInputLayout) objArr[13], (TextInputEditText) objArr[4], (TextInputLayout) objArr[16], (TextInputEditText) objArr[1], (TextInputLayout) objArr[5], (TextView) objArr[17], (TextInputEditText) objArr[2], (TextInputLayout) objArr[7], (TextInputEditText) objArr[3], (TextInputLayout) objArr[15]);
        this.platesInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditTagBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditTagBindingImpl.this.platesInput);
                UpdateTagViewModel updateTagViewModel = FragmentEditTagBindingImpl.this.mViewModel;
                if (updateTagViewModel != null) {
                    updateTagViewModel.setVehiclePlate(textString);
                }
            }
        };
        this.tagPanInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditTagBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditTagBindingImpl.this.tagPanInput);
                UpdateTagViewModel updateTagViewModel = FragmentEditTagBindingImpl.this.mViewModel;
                if (updateTagViewModel != null) {
                    updateTagViewModel.setTagPan(textString);
                }
            }
        };
        this.vehicleAliasInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditTagBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditTagBindingImpl.this.vehicleAliasInput);
                UpdateTagViewModel updateTagViewModel = FragmentEditTagBindingImpl.this.mViewModel;
                if (updateTagViewModel != null) {
                    updateTagViewModel.setVehicleAlias(textString);
                }
            }
        };
        this.vehicleColorInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentEditTagBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentEditTagBindingImpl.this.vehicleColorInput);
                UpdateTagViewModel updateTagViewModel = FragmentEditTagBindingImpl.this.mViewModel;
                if (updateTagViewModel != null) {
                    updateTagViewModel.setVehicleColor(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        this.platesInput.setTag(null);
        this.tagPanInput.setTag(null);
        this.vehicleAliasInput.setTag(null);
        this.vehicleColorInput.setTag(null);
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
        setViewModel((UpdateTagViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentEditTagBinding
    public void setViewModel(UpdateTagViewModel updateTagViewModel) {
        this.mViewModel = updateTagViewModel;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(1);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0L;
        }
        UpdateTagViewModel updateTagViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || updateTagViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            str2 = updateTagViewModel.getVehicleColor();
            str3 = updateTagViewModel.getTagPan();
            str4 = updateTagViewModel.getVehicleAlias();
            str = updateTagViewModel.getVehiclePlate();
        }
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.platesInput, str);
            TextViewBindingAdapter.setText(this.tagPanInput, str3);
            TextViewBindingAdapter.setText(this.vehicleAliasInput, str4);
            TextViewBindingAdapter.setText(this.vehicleColorInput, str2);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.platesInput, null, null, null, this.platesInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.tagPanInput, null, null, null, this.tagPanInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.vehicleAliasInput, null, null, null, this.vehicleAliasInputandroidTextAttrChanged);
            TextViewBindingAdapter.setTextWatcher(this.vehicleColorInput, null, null, null, this.vehicleColorInputandroidTextAttrChanged);
        }
    }
}
