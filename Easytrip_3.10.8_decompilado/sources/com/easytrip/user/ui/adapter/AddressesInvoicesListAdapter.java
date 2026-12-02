package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.addressesInvoices.get.AccountAddressInvoices;
import com.easytrip.user.core.models.billingRFC.AccountRFCList;
import com.easytrip.user.databinding.ItemAddressInvoiceBinding;
import com.easytrip.user.ui.adapter.AddressesInvoicesListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressesInvoicesListAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0019\u001aB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0011\u001a\u00020\f2\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R5\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter$AccountAddressInvoicesViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onItemClickListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "accountAddressInvoices", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "AccountAddressInvoicesViewHolder", "DiffCallback", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AddressesInvoicesListAdapter extends ListAdapter<AccountAddressInvoices, AccountAddressInvoicesViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    public Function1<? super AccountAddressInvoices, Unit> onItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressesInvoicesListAdapter(Context context) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Function1<AccountAddressInvoices, Unit> getOnItemClickListener() {
        Function1 function1 = this.onItemClickListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        return null;
    }

    public final void setOnItemClickListener(Function1<? super AccountAddressInvoices, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onItemClickListener = function1;
    }

    /* compiled from: AddressesInvoicesListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter$AccountAddressInvoicesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "_binding", "Lcom/easytrip/user/databinding/ItemAddressInvoiceBinding;", "(Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter;Lcom/easytrip/user/databinding/ItemAddressInvoiceBinding;)V", "bind", "", "accountAddressInvoices", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class AccountAddressInvoicesViewHolder extends RecyclerView.ViewHolder {
        private final ItemAddressInvoiceBinding _binding;
        final /* synthetic */ AddressesInvoicesListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountAddressInvoicesViewHolder(AddressesInvoicesListAdapter addressesInvoicesListAdapter, ItemAddressInvoiceBinding _binding) {
            super(_binding.getRoot());
            Intrinsics.checkNotNullParameter(_binding, "_binding");
            this.this$0 = addressesInvoicesListAdapter;
            this._binding = _binding;
        }

        public final void bind(final AccountAddressInvoices accountAddressInvoices) {
            Intrinsics.checkNotNullParameter(accountAddressInvoices, "accountAddressInvoices");
            TextView textView = this._binding.txtNameAddressInvoice;
            AccountRFCList rfcItem = accountAddressInvoices.getRfcItem();
            textView.setText(rfcItem != null ? rfcItem.getName() : null);
            TextView textView2 = this._binding.txtRfcNumberValue;
            AccountRFCList rfcItem2 = accountAddressInvoices.getRfcItem();
            textView2.setText(rfcItem2 != null ? rfcItem2.getRfcNumber() : null);
            this._binding.txtAddressInvoiceValue.setText(this.this$0.context.getString(R.string.print_address_complete, accountAddressInvoices.getStreet(), accountAddressInvoices.getSuburb(), accountAddressInvoices.getMunicipality(), accountAddressInvoices.getState(), accountAddressInvoices.getZipCode()));
            this._binding.txtReferValue.setText(accountAddressInvoices.getReference());
            ImageView imageView = this._binding.imgDots;
            final AddressesInvoicesListAdapter addressesInvoicesListAdapter = this.this$0;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.AddressesInvoicesListAdapter$AccountAddressInvoicesViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AddressesInvoicesListAdapter.AccountAddressInvoicesViewHolder.bind$lambda$0(AddressesInvoicesListAdapter.this, accountAddressInvoices, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(AddressesInvoicesListAdapter this$0, AccountAddressInvoices accountAddressInvoices, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountAddressInvoices, "$accountAddressInvoices");
            this$0.getOnItemClickListener().invoke(accountAddressInvoices);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AccountAddressInvoicesViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemAddressInvoiceBinding inflate = ItemAddressInvoiceBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new AccountAddressInvoicesViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AccountAddressInvoicesViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountAddressInvoices item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: AddressesInvoicesListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/AddressesInvoicesListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/addressesInvoices/get/AccountAddressInvoices;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.AddressesInvoicesListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<AccountAddressInvoices> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AccountAddressInvoices oldItem, AccountAddressInvoices newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getAddressID() == newItem.getAddressID();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AccountAddressInvoices oldItem, AccountAddressInvoices newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
