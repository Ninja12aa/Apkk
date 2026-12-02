package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentMyAccountBindingImpl extends FragmentMyAccountBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ScrollView mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        return true;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.loader, 1);
        sparseIntArray.put(R.id.txt_forename_surname_value, 2);
        sparseIntArray.put(R.id.txt_email_value, 3);
        sparseIntArray.put(R.id.txt_phone_value, 4);
        sparseIntArray.put(R.id.btn_edit_information, 5);
        sparseIntArray.put(R.id.img_edit_information, 6);
        sparseIntArray.put(R.id.btn_change_password, 7);
        sparseIntArray.put(R.id.img_change_password, 8);
        sparseIntArray.put(R.id.btn_adresses, 9);
        sparseIntArray.put(R.id.img_adresses, 10);
        sparseIntArray.put(R.id.txt_adresses, 11);
        sparseIntArray.put(R.id.btn_payment_methods, 12);
        sparseIntArray.put(R.id.img_payment_methods, 13);
        sparseIntArray.put(R.id.txt_payment_methods, 14);
        sparseIntArray.put(R.id.btn_adresses_invoices, 15);
        sparseIntArray.put(R.id.img_adresses_invoices, 16);
        sparseIntArray.put(R.id.txt_adresses_invoices, 17);
        sparseIntArray.put(R.id.btn_contract, 18);
        sparseIntArray.put(R.id.img_contract, 19);
        sparseIntArray.put(R.id.txt_contract, 20);
        sparseIntArray.put(R.id.btn_active_notifications, 21);
        sparseIntArray.put(R.id.img_active_notifications, 22);
        sparseIntArray.put(R.id.txt_active_notifications, 23);
    }

    public FragmentMyAccountBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 24, sIncludes, sViewsWithIds));
    }

    private FragmentMyAccountBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialCardView) objArr[21], (MaterialCardView) objArr[9], (MaterialCardView) objArr[15], (TextView) objArr[7], (MaterialCardView) objArr[18], (TextView) objArr[5], (MaterialCardView) objArr[12], (ImageView) objArr[22], (ImageView) objArr[10], (ImageView) objArr[16], (ImageView) objArr[8], (ImageView) objArr[19], (ImageView) objArr[6], (ImageView) objArr[13], (ProgressBar) objArr[1], (TextView) objArr[23], (TextView) objArr[11], (TextView) objArr[17], (TextView) objArr[20], (TextView) objArr[3], (TextView) objArr[2], (TextView) objArr[14], (TextView) objArr[4]);
        this.mDirtyFlags = -1L;
        ScrollView scrollView = (ScrollView) objArr[0];
        this.mboundView0 = scrollView;
        scrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1L;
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
    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0L;
        }
    }
}
