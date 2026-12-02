package com.easytrip.user.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.easytrip.user.R;
import com.google.android.material.card.MaterialCardView;

/* loaded from: classes3.dex */
public abstract class FragmentMyTagsBinding extends ViewDataBinding {
    public final MaterialCardView btnActiveNewTag;
    public final MaterialCardView btnActiveTagPortatil;
    public final Button btnFilterMyTags;
    public final MaterialCardView btnTagCalcomanie;
    public final MaterialCardView cardCurrentBalance;
    public final ConstraintLayout clContainerLoader;
    public final TextView currentlyCreditLabel;
    public final TextView currentlyCreditValue;
    public final ImageView imgActiveNewTag;
    public final ImageView imgActiveTagCalcomanie;
    public final ImageView imgActiveTagPortatil;
    public final LinearLayout linearCurrentBalance;
    public final ProgressBar loader;
    public final RecyclerView rvTags;
    public final SwipeRefreshLayout swipeRefreshLayout;
    public final TextView txtActiveNewTag;
    public final TextView txtActiveTagCalcomanie;
    public final TextView txtActiveTagPortatil;
    public final TextView txtLabelTitle;

    /* JADX INFO: Access modifiers changed from: protected */
    public FragmentMyTagsBinding(Object obj, View view, int i, MaterialCardView materialCardView, MaterialCardView materialCardView2, Button button, MaterialCardView materialCardView3, MaterialCardView materialCardView4, ConstraintLayout constraintLayout, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout, ProgressBar progressBar, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        super(obj, view, i);
        this.btnActiveNewTag = materialCardView;
        this.btnActiveTagPortatil = materialCardView2;
        this.btnFilterMyTags = button;
        this.btnTagCalcomanie = materialCardView3;
        this.cardCurrentBalance = materialCardView4;
        this.clContainerLoader = constraintLayout;
        this.currentlyCreditLabel = textView;
        this.currentlyCreditValue = textView2;
        this.imgActiveNewTag = imageView;
        this.imgActiveTagCalcomanie = imageView2;
        this.imgActiveTagPortatil = imageView3;
        this.linearCurrentBalance = linearLayout;
        this.loader = progressBar;
        this.rvTags = recyclerView;
        this.swipeRefreshLayout = swipeRefreshLayout;
        this.txtActiveNewTag = textView3;
        this.txtActiveTagCalcomanie = textView4;
        this.txtActiveTagPortatil = textView5;
        this.txtLabelTitle = textView6;
    }

    public static FragmentMyTagsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTagsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (FragmentMyTagsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_tags, viewGroup, z, obj);
    }

    public static FragmentMyTagsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTagsBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentMyTagsBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_my_tags, null, false, obj);
    }

    public static FragmentMyTagsBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMyTagsBinding bind(View view, Object obj) {
        return (FragmentMyTagsBinding) bind(obj, view, R.layout.fragment_my_tags);
    }
}
