package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.billingInvoices.AccountInvoice;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.databinding.ItemBillingInvoiceBinding;
import com.easytrip.user.ui.adapter.BillingInvoicesListAdapter;
import com.facebook.internal.AnalyticsEvents;
import com.google.android.material.card.MaterialCardView;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BillingInvoicesListAdapter.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001d\u001eB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u00020\f2\n\u0010\u0016\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u0019\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0018H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter$AccountInvoiceViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onClickItemListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "accountInvoice", "", "getOnClickItemListener", "()Lkotlin/jvm/functions/Function1;", "setOnClickItemListener", "(Lkotlin/jvm/functions/Function1;)V", "convertToMoneyFormat", "", "double", "", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "AccountInvoiceViewHolder", "DiffCallback", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BillingInvoicesListAdapter extends ListAdapter<AccountInvoice, AccountInvoiceViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    public Function1<? super AccountInvoice, Unit> onClickItemListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillingInvoicesListAdapter(Context context) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Function1<AccountInvoice, Unit> getOnClickItemListener() {
        Function1 function1 = this.onClickItemListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onClickItemListener");
        return null;
    }

    public final void setOnClickItemListener(Function1<? super AccountInvoice, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onClickItemListener = function1;
    }

    /* compiled from: BillingInvoicesListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter$AccountInvoiceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemBillingInvoiceBinding;", "(Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter;Lcom/easytrip/user/databinding/ItemBillingInvoiceBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemBillingInvoiceBinding;", "bind", "", "accountInvoice", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class AccountInvoiceViewHolder extends RecyclerView.ViewHolder {
        private final ItemBillingInvoiceBinding binding;
        final /* synthetic */ BillingInvoicesListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountInvoiceViewHolder(BillingInvoicesListAdapter billingInvoicesListAdapter, ItemBillingInvoiceBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = billingInvoicesListAdapter;
            this.binding = binding;
        }

        public final ItemBillingInvoiceBinding getBinding() {
            return this.binding;
        }

        public final void bind(final AccountInvoice accountInvoice) {
            Intrinsics.checkNotNullParameter(accountInvoice, "accountInvoice");
            this.binding.billingAmount.setText(this.this$0.convertToMoneyFormat(accountInvoice.getAmount()));
            if (Intrinsics.areEqual(accountInvoice.getStatus(), AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_CANCELLED)) {
                this.binding.iconActive.setBackgroundColor(-65536);
                this.binding.billingStatus.setText(this.this$0.context.getString(R.string.print_billing_cancelled));
            } else {
                this.binding.iconActive.setBackgroundColor(this.this$0.context.getColor(R.color.green));
                this.binding.billingStatus.setText(this.this$0.context.getString(R.string.print_billing_invoice));
            }
            this.binding.billingDate.setText(EasytripUtils.INSTANCE.convertStringToDateWithDayAndMonth(accountInvoice.getInvoiceTime()));
            MaterialCardView materialCardView = this.binding.cardItem;
            final BillingInvoicesListAdapter billingInvoicesListAdapter = this.this$0;
            materialCardView.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.BillingInvoicesListAdapter$AccountInvoiceViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BillingInvoicesListAdapter.AccountInvoiceViewHolder.bind$lambda$0(BillingInvoicesListAdapter.this, accountInvoice, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(BillingInvoicesListAdapter this$0, AccountInvoice accountInvoice, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountInvoice, "$accountInvoice");
            this$0.getOnClickItemListener().invoke(accountInvoice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String convertToMoneyFormat(double r4) {
        try {
            String format = NumberFormat.getCurrencyInstance(new Locale("es", "MX")).format(r4 / 100);
            Intrinsics.checkNotNull(format);
            return format;
        } catch (Exception unused) {
            return "$0.00";
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AccountInvoiceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemBillingInvoiceBinding inflate = ItemBillingInvoiceBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new AccountInvoiceViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AccountInvoiceViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountInvoice item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: BillingInvoicesListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/BillingInvoicesListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/billingInvoices/AccountInvoice;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.BillingInvoicesListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<AccountInvoice> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AccountInvoice oldItem, AccountInvoice newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getInvoiceID() == newItem.getInvoiceID();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AccountInvoice oldItem, AccountInvoice newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
