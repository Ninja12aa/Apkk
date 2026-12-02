package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.easytrip.user.R;
import com.easytrip.user.cases.tags.TagsViewModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* loaded from: classes3.dex */
public abstract class FragmentFilterMyTagsBinding extends ViewDataBinding {
    public final TextInputEditText aliasNumTagInput;
    public final TextInputLayout aliasNumTagInputLayout;
    public final Button btnFilterMyTrips;

    @Bindable
    protected TagsViewModel mViewModel;

    public abstract void setViewModel(TagsViewModel tagsViewModel);

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentFilterMyTagsBinding(Object obj, View view, int i, TextInputEditText textInputEditText, TextInputLayout textInputLayout, Button button) {
        super(obj, view, i);
        this.aliasNumTagInput = textInputEditText;
        this.aliasNumTagInputLayout = textInputLayout;
        this.btnFilterMyTrips = button;
    }

    public TagsViewModel getViewModel() {
        return this.mViewModel;
    }

    public static FragmentFilterMyTagsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterMyTagsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentFilterMyTagsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_filter_my_tags, viewGroup, z, obj);
    }

    public static FragmentFilterMyTagsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterMyTagsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentFilterMyTagsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_filter_my_tags, null, false, obj);
    }

    public static FragmentFilterMyTagsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentFilterMyTagsBinding bind(View view, Object obj) {
        return (FragmentFilterMyTagsBinding) bind(obj, view, R.layout.fragment_filter_my_tags);
    }
}
