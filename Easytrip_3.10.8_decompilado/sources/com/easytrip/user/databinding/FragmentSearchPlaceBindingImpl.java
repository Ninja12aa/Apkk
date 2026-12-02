package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.cases.myroute.searchplace.SearchPlaceViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public class FragmentSearchPlaceBindingImpl extends FragmentSearchPlaceBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    private final ConstraintLayout mboundView0;
    private InverseBindingListener tietSelectDirectionandroidTextAttrChanged;

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tilSelectDirection, 2);
        sparseIntArray.put(R.id.loader, 3);
        sparseIntArray.put(R.id.clContainerListResultSearchPlace, 4);
        sparseIntArray.put(R.id.rvSearchPlacesResult, 5);
    }

    public FragmentSearchPlaceBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    private FragmentSearchPlaceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[4], (ProgressBar) objArr[3], (RecyclerView) objArr[5], (TextInputEditText) objArr[1], (TextInputLayout) objArr[2]);
        this.tietSelectDirectionandroidTextAttrChanged = new InverseBindingListener() { // from class: com.easytrip.user.databinding.FragmentSearchPlaceBindingImpl.1
            @Override // androidx.databinding.InverseBindingListener
            public void onChange() {
                String textString = TextViewBindingAdapter.getTextString(FragmentSearchPlaceBindingImpl.this.tietSelectDirection);
                SearchPlaceViewModel searchPlaceViewModel = FragmentSearchPlaceBindingImpl.this.mViewModel;
                if (searchPlaceViewModel != null) {
                    searchPlaceViewModel.setParamSearch(textString);
                }
            }
        };
        this.mDirtyFlags = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.mboundView0 = constraintLayout;
        constraintLayout.setTag(null);
        this.tietSelectDirection.setTag(null);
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
        setViewModel((SearchPlaceViewModel) obj);
        return true;
    }

    @Override // com.easytrip.user.databinding.FragmentSearchPlaceBinding
    public void setViewModel(SearchPlaceViewModel searchPlaceViewModel) {
        this.mViewModel = searchPlaceViewModel;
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
        SearchPlaceViewModel searchPlaceViewModel = this.mViewModel;
        long j2 = 3 & j;
        String paramSearch = (j2 == 0 || searchPlaceViewModel == null) ? null : searchPlaceViewModel.getParamSearch();
        if (j2 != 0) {
            TextViewBindingAdapter.setText(this.tietSelectDirection, paramSearch);
        }
        if ((j & 2) != 0) {
            TextViewBindingAdapter.setTextWatcher(this.tietSelectDirection, null, null, null, this.tietSelectDirectionandroidTextAttrChanged);
        }
    }
}
