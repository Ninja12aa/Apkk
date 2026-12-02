package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public class FragmentCustomerServiceBindingImpl extends FragmentCustomerServiceBinding {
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
        sparseIntArray.put(R.id.card_personal_account, 1);
        sparseIntArray.put(R.id.img_phone, 2);
        sparseIntArray.put(R.id.txt_label_tel, 3);
        sparseIntArray.put(R.id.txt_value_tel, 4);
        sparseIntArray.put(R.id.txt_value_tel_two, 5);
        sparseIntArray.put(R.id.txt_value_tel_three, 6);
        sparseIntArray.put(R.id.img_whats_app, 7);
        sparseIntArray.put(R.id.txt_label_whats_app, 8);
        sparseIntArray.put(R.id.txt_value_whats_app, 9);
        sparseIntArray.put(R.id.img_email, 10);
        sparseIntArray.put(R.id.txt_label_email, 11);
        sparseIntArray.put(R.id.txt_value_email, 12);
        sparseIntArray.put(R.id.img_freq_questions, 13);
        sparseIntArray.put(R.id.img_instagram, 14);
        sparseIntArray.put(R.id.img_information, 15);
        sparseIntArray.put(R.id.txt_label_help, 16);
        sparseIntArray.put(R.id.txt_value_help, 17);
        sparseIntArray.put(R.id.txt_label_insta, 18);
        sparseIntArray.put(R.id.txt_value_insta, 19);
        sparseIntArray.put(R.id.img_facebook, 20);
        sparseIntArray.put(R.id.txt_label_facebook, 21);
        sparseIntArray.put(R.id.txt_value_facebook, 22);
        sparseIntArray.put(R.id.txt_label_information, 23);
        sparseIntArray.put(R.id.txt_value_information, 24);
    }

    public FragmentCustomerServiceBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 25, sIncludes, sViewsWithIds));
    }

    private FragmentCustomerServiceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialCardView) objArr[1], (ImageView) objArr[10], (ImageView) objArr[20], (ImageView) objArr[13], (ImageView) objArr[15], (ImageView) objArr[14], (ImageView) objArr[2], (ImageView) objArr[7], (TextView) objArr[11], (TextView) objArr[21], (TextView) objArr[16], (TextView) objArr[23], (TextView) objArr[18], (TextView) objArr[3], (TextView) objArr[8], (TextView) objArr[12], (TextView) objArr[22], (TextView) objArr[17], (TextView) objArr[24], (TextView) objArr[19], (TextView) objArr[4], (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[9]);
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
