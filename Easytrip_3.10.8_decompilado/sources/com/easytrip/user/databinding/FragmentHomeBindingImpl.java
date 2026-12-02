package com.easytrip.user.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.easytrip.user.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import me.relex.circleindicator.CircleIndicator3;

/* loaded from: classes3.dex */
public class FragmentHomeBindingImpl extends FragmentHomeBinding {
    private static final ViewDataBinding.IncludedLayouts sIncludes = null;
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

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
        sparseIntArray.put(R.id.nested_scroll, 1);
        sparseIntArray.put(R.id.cl_container_notice, 2);
        sparseIntArray.put(R.id.tv_notice, 3);
        sparseIntArray.put(R.id.viewpager, 4);
        sparseIntArray.put(R.id.circle_indicator, 5);
        sparseIntArray.put(R.id.cl_container_next_step, 6);
        sparseIntArray.put(R.id.img_next_Step, 7);
        sparseIntArray.put(R.id.next_step_label_title, 8);
        sparseIntArray.put(R.id.next_step_label_subtitle, 9);
        sparseIntArray.put(R.id.next_step_button, 10);
        sparseIntArray.put(R.id.horizontal_scroll, 11);
        sparseIntArray.put(R.id.innerLay, 12);
        sparseIntArray.put(R.id.currently_credit_kpi_card, 13);
        sparseIntArray.put(R.id.currently_credit_label, 14);
        sparseIntArray.put(R.id.currently_credit_value, 15);
        sparseIntArray.put(R.id.latest_crosses_kpi_card, 16);
        sparseIntArray.put(R.id.crosses_label, 17);
        sparseIntArray.put(R.id.crosses_value, 18);
        sparseIntArray.put(R.id.latest_crosses_label, 19);
        sparseIntArray.put(R.id.latest_crosses_value, 20);
        sparseIntArray.put(R.id.average_balace_kpi, 21);
        sparseIntArray.put(R.id.average_balace_kpi_card, 22);
        sparseIntArray.put(R.id.average_balace_label, 23);
        sparseIntArray.put(R.id.average_balace_value, 24);
        sparseIntArray.put(R.id.latest_month_label, 25);
        sparseIntArray.put(R.id.latest_recharge_kpi_card, 26);
        sparseIntArray.put(R.id.latest_recharge_label, 27);
        sparseIntArray.put(R.id.latest_recharge_value, 28);
        sparseIntArray.put(R.id.latest_recharge_date_value, 29);
        sparseIntArray.put(R.id.card_label, 30);
        sparseIntArray.put(R.id.active_tags_kpi, 31);
        sparseIntArray.put(R.id.active_tags_kpi_card, 32);
        sparseIntArray.put(R.id.active_tags_label, 33);
        sparseIntArray.put(R.id.active_tags_value, 34);
        sparseIntArray.put(R.id.activate_initial_balance_container, 35);
        sparseIntArray.put(R.id.activate_initial_balance_card, 36);
        sparseIntArray.put(R.id.activate_initial_label_title, 37);
        sparseIntArray.put(R.id.activate_initial_label_subtitle, 38);
        sparseIntArray.put(R.id.activate_initial_balance_button, 39);
        sparseIntArray.put(R.id.txt_label_title, 40);
        sparseIntArray.put(R.id.linear_recycler, 41);
        sparseIntArray.put(R.id.rv_latest, 42);
    }

    public FragmentHomeBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 43, sIncludes, sViewsWithIds));
    }

    private FragmentHomeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialButton) objArr[39], (MaterialCardView) objArr[36], (ConstraintLayout) objArr[35], (TextView) objArr[38], (TextView) objArr[37], (LinearLayout) objArr[31], (MaterialCardView) objArr[32], (TextView) objArr[33], (TextView) objArr[34], (LinearLayout) objArr[21], (MaterialCardView) objArr[22], (TextView) objArr[23], (TextView) objArr[24], (TextView) objArr[30], (CircleIndicator3) objArr[5], (ConstraintLayout) objArr[6], (ConstraintLayout) objArr[2], (TextView) objArr[17], (TextView) objArr[18], (MaterialCardView) objArr[13], (TextView) objArr[14], (TextView) objArr[15], (HorizontalScrollView) objArr[11], (ImageView) objArr[7], (LinearLayout) objArr[12], (MaterialCardView) objArr[16], (TextView) objArr[19], (TextView) objArr[20], (TextView) objArr[25], (TextView) objArr[29], (MaterialCardView) objArr[26], (TextView) objArr[27], (TextView) objArr[28], (RelativeLayout) objArr[41], (NestedScrollView) objArr[1], (MaterialButton) objArr[10], (TextView) objArr[9], (TextView) objArr[8], (RecyclerView) objArr[42], (SwipeRefreshLayout) objArr[0], (TextView) objArr[3], (TextView) objArr[40], (ViewPager2) objArr[4]);
        this.mDirtyFlags = -1L;
        this.swipeRefreshLayout.setTag(null);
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
