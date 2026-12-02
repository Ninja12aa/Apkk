package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.AccountOperation;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.databinding.ItemMyBillingRechargesBinding;
import com.easytrip.user.ui.adapter.MyBillingListAdapter;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyBillingListAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0019\u001aB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0011\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/ui/adapter/MyBillingListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/AccountOperation;", "Lcom/easytrip/user/ui/adapter/MyBillingListAdapter$RechargeViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onClickItemListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "accountOperation", "", "getOnClickItemListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickItemListener", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "RechargeViewHolder", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyBillingListAdapter extends ListAdapter<AccountOperation, RechargeViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    public Function1<? super AccountOperation, Unit> onClickItemListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBillingListAdapter(Context context) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Function1<AccountOperation, Unit> getOnClickItemListener() {
        Function1 function1 = this.onClickItemListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onClickItemListener");
        return null;
    }

    public final void setOnClickItemListener(Function1<? super AccountOperation, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onClickItemListener = function1;
    }

    /* compiled from: MyBillingListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/MyBillingListAdapter$RechargeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemMyBillingRechargesBinding;", "(Lcom/easytrip/user/ui/adapter/MyBillingListAdapter;Lcom/easytrip/user/databinding/ItemMyBillingRechargesBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemMyBillingRechargesBinding;", "bind", "", "accountOperation", "Lcom/easytrip/user/core/models/AccountOperation;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class RechargeViewHolder extends RecyclerView.ViewHolder {
        private final ItemMyBillingRechargesBinding binding;
        final /* synthetic */ MyBillingListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RechargeViewHolder(MyBillingListAdapter myBillingListAdapter, ItemMyBillingRechargesBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = myBillingListAdapter;
            this.binding = binding;
        }

        public final ItemMyBillingRechargesBinding getBinding() {
            return this.binding;
        }

        public final void bind(final AccountOperation accountOperation) {
            String string;
            Intrinsics.checkNotNullParameter(accountOperation, "accountOperation");
            TextView textView = this.binding.tvNamePayment;
            String operationType = accountOperation.getOperationType();
            int hashCode = operationType.hashCode();
            if (hashCode == 2619) {
                if (operationType.equals("RM")) {
                    string = this.this$0.context.getString(R.string.txt_manual_recharge);
                }
                string = accountOperation.getOperationType();
            } else if (hashCode == 2750) {
                if (operationType.equals("VT")) {
                    string = this.this$0.context.getString(R.string.txt_tag_sale);
                }
                string = accountOperation.getOperationType();
            } else if (hashCode != 2624) {
                if (hashCode == 2625 && operationType.equals("RS")) {
                    string = this.this$0.context.getString(R.string.txt_recharge_for_minimum_balance);
                }
                string = accountOperation.getOperationType();
            } else {
                if (operationType.equals("RR")) {
                    string = this.this$0.context.getString(R.string.txt_recurring_recharge);
                }
                string = accountOperation.getOperationType();
            }
            textView.setText(string);
            String paymentType = accountOperation.getPaymentType();
            int hashCode2 = paymentType.hashCode();
            if (hashCode2 != 2121) {
                if (hashCode2 != 2142) {
                    if (hashCode2 != 2537) {
                        if (hashCode2 == 2678 && paymentType.equals("TJ")) {
                            this.binding.tvTypePayment.setText("Tarjeta");
                        }
                    } else if (paymentType.equals("OX")) {
                        this.binding.tvNamePayment.setText("OXXO");
                    }
                } else if (paymentType.equals("CA")) {
                    this.binding.tvNamePayment.setText("Efectivo");
                }
            } else if (paymentType.equals("BK")) {
                this.binding.tvNamePayment.setText("SPEI");
            }
            this.binding.tvAmountRecharge.setText(EasytripUtils.INSTANCE.convertToMoneyFormat(String.valueOf(accountOperation.getAmount() / 100)));
            TextView textView2 = this.binding.tvStatusPayment;
            String status = accountOperation.getStatus();
            textView2.setText(Intrinsics.areEqual(status, "Paid") ? this.this$0.context.getString(R.string.txt_sin_facturar) : Intrinsics.areEqual(status, "Billed") ? this.this$0.context.getString(R.string.txt_billed) : accountOperation.getStatus());
            if (Intrinsics.areEqual(accountOperation.getStatus(), "Paid")) {
                this.binding.iconActiveBlue.setVisibility(8);
                this.binding.iconActiveOrange.setVisibility(0);
            } else {
                this.binding.iconActiveBlue.setVisibility(0);
                this.binding.iconActiveOrange.setVisibility(8);
            }
            this.binding.tvDateRecharge.setText(EasytripUtils.INSTANCE.convertStringToDateWithDayAndMonth(accountOperation.getOperationTime()));
            MaterialCardView materialCardView = this.binding.cardRecharge;
            final MyBillingListAdapter myBillingListAdapter = this.this$0;
            materialCardView.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.MyBillingListAdapter$RechargeViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MyBillingListAdapter.RechargeViewHolder.bind$lambda$0(MyBillingListAdapter.this, accountOperation, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(MyBillingListAdapter this$0, AccountOperation accountOperation, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountOperation, "$accountOperation");
            this$0.getOnClickItemListener().invoke(accountOperation);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RechargeViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemMyBillingRechargesBinding inflate = ItemMyBillingRechargesBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new RechargeViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RechargeViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountOperation item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: MyBillingListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/MyBillingListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/AccountOperation;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.MyBillingListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<AccountOperation> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AccountOperation oldItem, AccountOperation newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getOperationId() == newItem.getOperationId();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AccountOperation oldItem, AccountOperation newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
