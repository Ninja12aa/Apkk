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
import com.easytrip.user.databinding.ItemAccountCardBinding;
import com.easytrip.user.ui.adapter.AccountCardListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountCardListAdapter.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0019\u001aB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0011\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001c\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/AccountCard;", "Lcom/easytrip/user/ui/adapter/AccountCardListAdapter$AccountCardViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onItemClickListenerDeleteCard", "getOnItemClickListenerDeleteCard", "setOnItemClickListenerDeleteCard", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "AccountCardViewHolder", "DiffCallback", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AccountCardListAdapter extends ListAdapter<AccountCard, AccountCardViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    public Function1<? super AccountCard, Unit> onItemClickListener;
    private Function1<? super AccountCard, Unit> onItemClickListenerDeleteCard;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCardListAdapter(Context context) {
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

    public final Function1<AccountCard, Unit> getOnItemClickListenerDeleteCard() {
        return this.onItemClickListenerDeleteCard;
    }

    public final void setOnItemClickListenerDeleteCard(Function1<? super AccountCard, Unit> function1) {
        this.onItemClickListenerDeleteCard = function1;
    }

    /* compiled from: AccountCardListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardListAdapter$AccountCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemAccountCardBinding;", "(Lcom/easytrip/user/ui/adapter/AccountCardListAdapter;Lcom/easytrip/user/databinding/ItemAccountCardBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemAccountCardBinding;", "bind", "", "accountCard", "Lcom/easytrip/user/core/models/AccountCard;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class AccountCardViewHolder extends RecyclerView.ViewHolder {
        private final ItemAccountCardBinding binding;
        final /* synthetic */ AccountCardListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccountCardViewHolder(AccountCardListAdapter accountCardListAdapter, ItemAccountCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = accountCardListAdapter;
            this.binding = binding;
        }

        public final ItemAccountCardBinding getBinding() {
            return this.binding;
        }

        public final void bind(final AccountCard accountCard) {
            String cardExpirationDate;
            Intrinsics.checkNotNullParameter(accountCard, "accountCard");
            ItemAccountCardBinding itemAccountCardBinding = this.binding;
            final AccountCardListAdapter accountCardListAdapter = this.this$0;
            itemAccountCardBinding.imageCardType.setImageDrawable(ExtensionFunctionsKt.setCreditCardImage(accountCard.getCardType(), accountCardListAdapter.context));
            itemAccountCardBinding.typeCard.setText(ExtensionFunctionsKt.creditCardTitle(accountCard.getCardType()));
            if (!Intrinsics.areEqual(accountCard.getCardType(), accountCardListAdapter.context.getString(R.string.paypal))) {
                itemAccountCardBinding.lastDigits.setText(accountCardListAdapter.context.getString(R.string.print_last_digits, accountCard.getCardLast4Digit()));
                TextView textView = itemAccountCardBinding.expiredDate;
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
            }
            itemAccountCardBinding.cardCardMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.AccountCardListAdapter$AccountCardViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountCardListAdapter.AccountCardViewHolder.bind$lambda$3$lambda$0(AccountCardListAdapter.this, accountCard, view);
                }
            });
            itemAccountCardBinding.imgDeletePaymentMethod.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.AccountCardListAdapter$AccountCardViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AccountCardListAdapter.AccountCardViewHolder.bind$lambda$3$lambda$2(AccountCardListAdapter.this, accountCard, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$0(AccountCardListAdapter this$0, AccountCard accountCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountCard, "$accountCard");
            this$0.getOnItemClickListener().invoke(accountCard);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$3$lambda$2(AccountCardListAdapter this$0, AccountCard accountCard, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountCard, "$accountCard");
            Function1<AccountCard, Unit> onItemClickListenerDeleteCard = this$0.getOnItemClickListenerDeleteCard();
            if (onItemClickListenerDeleteCard != null) {
                onItemClickListenerDeleteCard.invoke(accountCard);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public AccountCardViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemAccountCardBinding inflate = ItemAccountCardBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new AccountCardViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(AccountCardViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountCard item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: AccountCardListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/AccountCardListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/AccountCard;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.AccountCardListAdapter$DiffCallback, reason: from kotlin metadata */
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
