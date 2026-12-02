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
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.models.AccountCard;
import com.easytrip.user.databinding.ItemAccountCardDeleteBinding;
import com.easytrip.user.ui.adapter.AccountCardDeleteListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountCardDeleteListAdapter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0016\u0017B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000e\u001a\u00020\t2\n\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/AccountCard;", "Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter$AccountCardDeleteViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "AccountCardDeleteViewHolder", "DiffCallback", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccountCardDeleteListAdapter extends ListAdapter<AccountCard, AccountCardDeleteViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    public Function1<? super AccountCard, Unit> onItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCardDeleteListAdapter(Context context) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Function1<AccountCard, Unit> getOnItemClickListener() {
        Function1 function1 = this.onItemClickListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        return null;
    }

    public final void setOnItemClickListener(Function1<? super AccountCard, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onItemClickListener = function1;
    }

    /* compiled from: AccountCardDeleteListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter$AccountCardDeleteViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemAccountCardDeleteBinding;", "(Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter;Lcom/easytrip/user/databinding/ItemAccountCardDeleteBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemAccountCardDeleteBinding;", "bind", "", "accountCard", "Lcom/easytrip/user/core/models/AccountCard;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class AccountCardDeleteViewHolder extends RecyclerView.ViewHolder {
        private final ItemAccountCardDeleteBinding binding;
        final /* synthetic */ AccountCardDeleteListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountCardDeleteViewHolder(AccountCardDeleteListAdapter accountCardDeleteListAdapter, ItemAccountCardDeleteBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = accountCardDeleteListAdapter;
            this.binding = binding;
        }

        public final ItemAccountCardDeleteBinding getBinding() {
            return this.binding;
        }

        public final void bind(final AccountCard accountCard) {
            String cardExpirationDate;
            Intrinsics.checkNotNullParameter(accountCard, "accountCard");
            ItemAccountCardDeleteBinding itemAccountCardDeleteBinding = this.binding;
            final AccountCardDeleteListAdapter accountCardDeleteListAdapter = this.this$0;
            itemAccountCardDeleteBinding.imageCardType.setImageDrawable(ExtensionFunctionsKt.setCreditCardImage(accountCard.getCardType(), accountCardDeleteListAdapter.context));
            itemAccountCardDeleteBinding.typeCard.setText(ExtensionFunctionsKt.creditCardTitle(accountCard.getCardType()));
            itemAccountCardDeleteBinding.lastDigits.setText(accountCardDeleteListAdapter.context.getString(R.string.print_last_digits, accountCard.getCardLast4Digit()));
            TextView textView = itemAccountCardDeleteBinding.expiredDate;
            if (accountCard.getCardExpirationDate().length() == 6) {
                String substring = accountCard.getCardExpirationDate().substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String substring2 = accountCard.getCardExpirationDate().substring(4, 6);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                cardExpirationDate = substring + "/" + substring2;
            } else {
                cardExpirationDate = accountCard.getCardExpirationDate();
            }
            textView.setText(cardExpirationDate);
            itemAccountCardDeleteBinding.imgDeletePaymentMethod.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.AccountCardDeleteListAdapter$AccountCardDeleteViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountCardDeleteListAdapter.AccountCardDeleteViewHolder.bind$lambda$1$lambda$0(AccountCardDeleteListAdapter.this, accountCard, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$1$lambda$0(AccountCardDeleteListAdapter this$0, AccountCard accountCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountCard, "$accountCard");
            this$0.getOnItemClickListener().invoke(accountCard);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AccountCardDeleteViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemAccountCardDeleteBinding inflate = ItemAccountCardDeleteBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new AccountCardDeleteViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AccountCardDeleteViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountCard item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: AccountCardDeleteListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardDeleteListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/AccountCard;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.AccountCardDeleteListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<AccountCard> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AccountCard oldItem, AccountCard newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getCardID(), newItem.getCardID());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AccountCard oldItem, AccountCard newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
