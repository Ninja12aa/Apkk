package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.easytrip.user.R;
import com.easytrip.user.cases.tags.TagsViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentFilterMyTagsBindingImpl extends FragmentFilterMyTagsBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private InverseBindingListener aliasNumTagInputandroidTextAttrChanged;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.alias_num_tag_input_layout, 2);
        sparseIntArray.put(R.id.btn_filter_my_trips, 3);
    }

    public FragmentFilterMyTagsBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 4, sIncludes, sViewsWithIds));
    }

    private FragmentFilterMyTagsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextInputEditText) objArr[1], (TextInputLayout) objArr[2], (Button) objArr[3]);
        this.aliasNumTagInputandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentFilterMyTagsBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentFilterMyTagsBindingImpl.this.aliasNumTagInput);
                TagsViewModel tagsViewModel = FragmentFilterMyTagsBindingImpl.this.mViewModel;
                if (tagsViewModel != null) {
                    tagsViewModel.setQ(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        this.aliasNumTagInput.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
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
        setViewModel((TagsViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentFilterMyTagsBinding
    public void setViewModel(TagsViewModel tagsViewModel) {
        this.mViewModel = tagsViewModel;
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
        TagsViewModel tagsViewModel = this.mViewModel;
        long j2 = 3 & j;
        String q = (j2 == 0 || tagsViewModel == null) ? null : tagsViewModel.getQ();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.aliasNumTagInput, q);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.aliasNumTagInput, null, null, null, this.aliasNumTagInputandroidTextAttrChanged);
        }
    }
}
