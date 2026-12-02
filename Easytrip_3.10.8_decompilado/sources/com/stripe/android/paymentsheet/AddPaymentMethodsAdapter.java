package com.stripe.android.paymentsheet;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.stripe.android.paymentsheet.databinding.LayoutPaymentsheetAddPaymentMethodCardViewBinding;
import com.stripe.android.paymentsheet.model.SupportedPaymentMethod;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.properties.Delegates;
import kotlin.properties.ObservableProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* compiled from: AddPaymentMethodsAdapter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B>\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0002\u0010\u000eJ\b\u0010\u001a\u001a\u00020\u0007H\u0016J\u0018\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0007H\u0016J\u0018\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0007H\u0016J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R,\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/stripe/android/paymentsheet/AddPaymentMethodsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/stripe/android/paymentsheet/AddPaymentMethodsAdapter$AddPaymentMethodViewHolder;", "paymentMethods", "", "Lcom/stripe/android/paymentsheet/model/SupportedPaymentMethod;", "selectedItemPosition", "", "paymentMethodSelectedListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "paymentMethod", "", "(Ljava/util/List;ILkotlin/jvm/functions/Function1;)V", "<set-?>", "", "isEnabled", "isEnabled$paymentsheet_release", "()Z", "setEnabled$paymentsheet_release", "(Z)V", "isEnabled$delegate", "Lkotlin/properties/ReadWriteProperty;", "getPaymentMethodSelectedListener", "()Lkotlin/jvm/functions/Function1;", "getItemCount", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onItemSelected", "AddPaymentMethodViewHolder", "paymentsheet_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AddPaymentMethodsAdapter extends RecyclerView.Adapter<AddPaymentMethodViewHolder> {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(AddPaymentMethodsAdapter.class, "isEnabled", "isEnabled$paymentsheet_release()Z", 0))};

    /* renamed from: isEnabled$delegate, reason: from kotlin metadata */
    private final ReadWriteProperty isEnabled;
    private final Function1<SupportedPaymentMethod, Unit> paymentMethodSelectedListener;
    private final List<SupportedPaymentMethod> paymentMethods;
    private int selectedItemPosition;

    public final Function1<SupportedPaymentMethod, Unit> getPaymentMethodSelectedListener() {
        return this.paymentMethodSelectedListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AddPaymentMethodsAdapter(List<? extends SupportedPaymentMethod> paymentMethods, int i, Function1<? super SupportedPaymentMethod, Unit> paymentMethodSelectedListener) {
        Intrinsics.checkNotNullParameter(paymentMethods, "paymentMethods");
        Intrinsics.checkNotNullParameter(paymentMethodSelectedListener, "paymentMethodSelectedListener");
        this.paymentMethods = paymentMethods;
        this.selectedItemPosition = i;
        this.paymentMethodSelectedListener = paymentMethodSelectedListener;
        Delegates delegates = Delegates.INSTANCE;
        final boolean z = true;
        this.isEnabled = new ObservableProperty<Boolean>(z, this) { // from class: com.stripe.android.paymentsheet.AddPaymentMethodsAdapter$special$$inlined$observable$1
            final /* synthetic */ Object $initialValue;
            final /* synthetic */ AddPaymentMethodsAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(z);
                this.$initialValue = z;
                this.this$0 = this;
            }

            @Override // kotlin.properties.ObservableProperty
            protected void afterChange(KProperty<?> property, Boolean oldValue, Boolean newValue) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (oldValue.booleanValue() != newValue.booleanValue()) {
                    this.this$0.notifyDataSetChanged();
                }
            }
        };
    }

    public final boolean isEnabled$paymentsheet_release() {
        return ((Boolean) this.isEnabled.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    public final void setEnabled$paymentsheet_release(boolean z) {
        this.isEnabled.setValue(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.paymentMethods.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AddPaymentMethodViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Number valueOf;
        Intrinsics.checkNotNullParameter(parent, "parent");
        final AddPaymentMethodViewHolder addPaymentMethodViewHolder = new AddPaymentMethodViewHolder(parent);
        int measuredWidth = (parent.getMeasuredWidth() - parent.getPaddingStart()) - parent.getPaddingEnd();
        float f = 100 * parent.getContext().getResources().getDisplayMetrics().density;
        View itemView = addPaymentMethodViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        float marginEnd = f + (itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) r6) : 0);
        View itemView2 = addPaymentMethodViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        float f2 = measuredWidth;
        if (this.paymentMethods.size() * (marginEnd + (itemView2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) r6) : 0)) < f2) {
            valueOf = Integer.valueOf(measuredWidth / this.paymentMethods.size());
        } else {
            valueOf = Float.valueOf(f2 / (((int) ((measuredWidth * 2) / r1)) / 2.0f));
        }
        ViewGroup.LayoutParams layoutParams = addPaymentMethodViewHolder.itemView.getLayoutParams();
        int intValue = valueOf.intValue();
        View itemView3 = addPaymentMethodViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView3, "itemView");
        ViewGroup.LayoutParams layoutParams2 = itemView3.getLayoutParams();
        int marginEnd2 = intValue - (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams2) : 0);
        View itemView4 = addPaymentMethodViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView4, "itemView");
        ViewGroup.LayoutParams layoutParams3 = itemView4.getLayoutParams();
        layoutParams.width = marginEnd2 - (layoutParams3 instanceof ViewGroup.MarginLayoutParams ? MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams3) : 0);
        addPaymentMethodViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.stripe.android.paymentsheet.AddPaymentMethodsAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AddPaymentMethodsAdapter.m4555onCreateViewHolder$lambda2$lambda1(AddPaymentMethodsAdapter.this, addPaymentMethodViewHolder, view);
            }
        });
        return addPaymentMethodViewHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onCreateViewHolder$lambda-2$lambda-1, reason: not valid java name */
    public static final void m4555onCreateViewHolder$lambda2$lambda1(AddPaymentMethodsAdapter this$0, AddPaymentMethodViewHolder this_apply, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        this$0.onItemSelected(this_apply.getBindingAdapterPosition());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AddPaymentMethodViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.paymentMethods.get(position));
        holder.setSelected(position == this.selectedItemPosition);
        holder.setEnabled(isEnabled$paymentsheet_release());
    }

    private final void onItemSelected(int position) {
        int i;
        if (position == -1 || position == (i = this.selectedItemPosition)) {
            return;
        }
        this.selectedItemPosition = position;
        notifyItemChanged(i);
        notifyItemChanged(position);
        this.paymentMethodSelectedListener.invoke(this.paymentMethods.get(position));
    }

    /* compiled from: AddPaymentMethodsAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/stripe/android/paymentsheet/AddPaymentMethodsAdapter$AddPaymentMethodViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "binding", "Lcom/stripe/android/paymentsheet/databinding/LayoutPaymentsheetAddPaymentMethodCardViewBinding;", "(Lcom/stripe/android/paymentsheet/databinding/LayoutPaymentsheetAddPaymentMethodCardViewBinding;)V", "bind", "", "paymentMethod", "Lcom/stripe/android/paymentsheet/model/SupportedPaymentMethod;", "setEnabled", "enabled", "", "setSelected", "selected", "paymentsheet_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class AddPaymentMethodViewHolder extends RecyclerView.ViewHolder {
        private final LayoutPaymentsheetAddPaymentMethodCardViewBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddPaymentMethodViewHolder(LayoutPaymentsheetAddPaymentMethodCardViewBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public AddPaymentMethodViewHolder(ViewGroup parent) {
            this(r3);
            Intrinsics.checkNotNullParameter(parent, "parent");
            LayoutPaymentsheetAddPaymentMethodCardViewBinding inflate = LayoutPaymentsheetAddPaymentMethodCardViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(\n               …rent, false\n            )");
        }

        public final void setSelected(boolean selected) {
            int roundToInt;
            float dimension;
            this.binding.getRoot().setSelected(selected);
            MaterialCardView root = this.binding.getRoot();
            if (selected) {
                roundToInt = MathKt.roundToInt(this.itemView.getResources().getDimension(R.dimen.stripe_paymentsheet_add_pm_card_stroke_width_selected));
            } else {
                roundToInt = MathKt.roundToInt(this.itemView.getResources().getDimension(R.dimen.stripe_paymentsheet_add_pm_card_stroke_width));
            }
            root.setStrokeWidth(roundToInt);
            MaterialCardView root2 = this.binding.getRoot();
            if (selected) {
                dimension = this.itemView.getResources().getDimension(R.dimen.stripe_paymentsheet_add_pm_card_elevation_selected);
            } else {
                dimension = this.itemView.getResources().getDimension(R.dimen.stripe_paymentsheet_add_pm_card_elevation);
            }
            root2.setElevation(dimension);
        }

        public final void setEnabled(boolean enabled) {
            this.binding.getRoot().setEnabled(enabled);
            this.binding.title.setEnabled(enabled);
        }

        public final void bind(SupportedPaymentMethod paymentMethod) {
            Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
            this.binding.icon.setImageResource(paymentMethod.getIconResource());
            this.binding.title.setText(this.itemView.getResources().getString(paymentMethod.getDisplayNameResource()));
        }
    }
}
