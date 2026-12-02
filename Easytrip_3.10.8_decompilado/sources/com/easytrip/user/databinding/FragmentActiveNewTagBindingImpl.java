package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.activeNewTag.ActiveNewTagViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentActiveNewTagBindingImpl extends FragmentActiveNewTagBinding {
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
        sparseIntArray.put(R.id.clContainerTag, 5);
        sparseIntArray.put(R.id.glOneTagRegister, 6);
        sparseIntArray.put(R.id.ivCaptureBarCode, 7);
        sparseIntArray.put(R.id.help_tag, 8);
        sparseIntArray.put(R.id.vehicle_alias_input_layout, 9);
        sparseIntArray.put(R.id.help_alias, 10);
        sparseIntArray.put(R.id.category_car_input_layout, 11);
        sparseIntArray.put(R.id.category_car_autocomplete_textview, 12);
        sparseIntArray.put(R.id.brand_input_layout, 13);
        sparseIntArray.put(R.id.brand_autocomplete_textview, 14);
        sparseIntArray.put(R.id.model_input_layout, 15);
        sparseIntArray.put(R.id.model_autocomplete_textview, 16);
        sparseIntArray.put(R.id.vehicle_color_input_layout, 17);
        sparseIntArray.put(R.id.plates_input_layout, 18);
        sparseIntArray.put(R.id.txt_label_required_fields, 19);
        sparseIntArray.put(R.id.btn_continue, 20);
        sparseIntArray.put(R.id.loader, 21);
        sparseIntArray.put(R.id.btn_back, 22);
    }

    public FragmentActiveNewTagBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 23, sIncludes, sViewsWithIds));
    }

    private FragmentActiveNewTagBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AutoCompleteTextView) objArr[14], (TextInputLayout) objArr[13], (Button) objArr[22], (Button) objArr[20], (AutoCompleteTextView) objArr[12], (TextInputLayout) objArr[11], (ConstraintLayout) objArr[5], (Guideline) objArr[6], (ImageView) objArr[10], (ImageView) objArr[8], (ImageView) objArr[7], (ProgressBar) objArr[21], (AutoCompleteTextView) objArr[16], (TextInputLayout) objArr[15], (TextInputEditText) objArr[4], (TextInputLayout) objArr[18], (EditText) objArr[1], (TextView) objArr[19], (TextInputEditText) objArr[2], (TextInputLayout) objArr[9], (TextInputEditText) objArr[3], (TextInputLayout) objArr[17]);
        this.platesInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveNewTagBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveNewTagBindingImpl.this.platesInput);
                ActiveNewTagViewModel activeNewTagViewModel = FragmentActiveNewTagBindingImpl.this.mViewModel;
                if (activeNewTagViewModel != null) {
                    activeNewTagViewModel.setVehiclePlate(textString);
                }
            }
        };
        this.tagPanInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveNewTagBindingImpl.2
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveNewTagBindingImpl.this.tagPanInput);
                ActiveNewTagViewModel activeNewTagViewModel = FragmentActiveNewTagBindingImpl.this.mViewModel;
                if (activeNewTagViewModel != null) {
                    activeNewTagViewModel.setTagPan(textString);
                }
            }
        };
        this.vehicleAliasInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveNewTagBindingImpl.3
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveNewTagBindingImpl.this.vehicleAliasInput);
                ActiveNewTagViewModel activeNewTagViewModel = FragmentActiveNewTagBindingImpl.this.mViewModel;
                if (activeNewTagViewModel != null) {
                    activeNewTagViewModel.setVehicleAlias(textString);
                }
            }
        };
        this.vehicleColorInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentActiveNewTagBindingImpl.4
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentActiveNewTagBindingImpl.this.vehicleColorInput);
                ActiveNewTagViewModel activeNewTagViewModel = FragmentActiveNewTagBindingImpl.this.mViewModel;
                if (activeNewTagViewModel != null) {
                    activeNewTagViewModel.setVehicleColor(textString);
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
        setViewModel((ActiveNewTagViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentActiveNewTagBinding
    public void setViewModel(ActiveNewTagViewModel activeNewTagViewModel) {
        this.mViewModel = activeNewTagViewModel;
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
        ActiveNewTagViewModel activeNewTagViewModel = this.mViewModel;
        long j2 = 3 & j;
        if (j2 == 0 || activeNewTagViewModel == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        } else {
            str2 = activeNewTagViewModel.getVehicleColor();
            str3 = activeNewTagViewModel.getTagPan();
            str4 = activeNewTagViewModel.getVehicleAlias();
            str = activeNewTagViewModel.getVehiclePlate();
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
