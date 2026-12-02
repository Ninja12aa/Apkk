package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.models.tags.AccountTagList;
import com.easytrip.user.databinding.ItemTagsActivedBinding;
import com.easytrip.user.ui.adapter.TagsListAdapter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TagsListAdapter.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u001b2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u001b\u001cB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001c\u0010\u0010\u001a\u00020\u000b2\n\u0010\u0011\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/ui/adapter/TagsListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "Lcom/easytrip/user/ui/adapter/TagsListAdapter$TagsViewHolder;", "context", "Landroid/content/Context;", "isParticularAccount", "", "(Landroid/content/Context;Z)V", "onItemClickListener", "Lkotlin/Function1;", "", "getOnItemClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "setSpendingPeriod", "", "spendingPeriod", "DiffCallback", "TagsViewHolder", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TagsListAdapter extends ListAdapter<AccountTagList, TagsViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;
    private final boolean isParticularAccount;
    public Function1<? super AccountTagList, Unit> onItemClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TagsListAdapter(Context context, boolean z) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isParticularAccount = z;
    }

    public final Function1<AccountTagList, Unit> getOnItemClickListener() {
        Function1 function1 = this.onItemClickListener;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("onItemClickListener");
        return null;
    }

    public final void setOnItemClickListener(Function1<? super AccountTagList, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onItemClickListener = function1;
    }

    /* compiled from: TagsListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/TagsListAdapter$TagsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemTagsActivedBinding;", "(Lcom/easytrip/user/ui/adapter/TagsListAdapter;Lcom/easytrip/user/databinding/ItemTagsActivedBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemTagsActivedBinding;", "bind", "", "accountTagList", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class TagsViewHolder extends RecyclerView.ViewHolder {
        private final ItemTagsActivedBinding binding;
        final /* synthetic */ TagsListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TagsViewHolder(TagsListAdapter tagsListAdapter, ItemTagsActivedBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = tagsListAdapter;
            this.binding = binding;
        }

        public final ItemTagsActivedBinding getBinding() {
            return this.binding;
        }

        public final void bind(final AccountTagList accountTagList) {
            Intrinsics.checkNotNullParameter(accountTagList, "accountTagList");
            String vehicleAlias = accountTagList.getVehicleAlias();
            if (vehicleAlias == null || vehicleAlias.length() == 0) {
                this.binding.vehicleAlias.setText(this.this$0.context.getString(R.string.guiones));
            } else {
                this.binding.vehicleAlias.setText(accountTagList.getVehicleAlias());
            }
            this.binding.tagPan.setText(accountTagList.getTagPan());
            if (Intrinsics.areEqual(accountTagList.getStatus(), "Activated")) {
                this.binding.iconActive.setBackgroundColor(this.this$0.context.getColor(R.color.green));
                this.binding.status.setText(this.this$0.context.getString(R.string.message_actived));
            } else {
                this.binding.iconActive.setBackgroundColor(this.this$0.context.getColor(R.color.colorGrey));
                this.binding.status.setText(this.this$0.context.getString(R.string.message_desactived));
            }
            ImageView imageView = this.binding.dotsMore;
            final TagsListAdapter tagsListAdapter = this.this$0;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.TagsListAdapter$TagsViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TagsListAdapter.TagsViewHolder.bind$lambda$0(TagsListAdapter.this, accountTagList, view);
                }
            });
            if (!this.this$0.isParticularAccount) {
                if (accountTagList.getMaxSpending() != null && !Intrinsics.areEqual(accountTagList.getMaxSpending(), 0.0d)) {
                    this.binding.maxLimitLabel.setText(this.this$0.context.getString(R.string.print_infinite_limit_saldo_tag));
                    this.binding.maxLimitValue.setText(ExtensionFunctionsKt.convertToMoneyFormat(accountTagList.getMaxSpending().doubleValue() / 100.0d));
                    TextView textView = this.binding.spendingPeriodValue;
                    TagsListAdapter tagsListAdapter2 = this.this$0;
                    String spendingPeriod = accountTagList.getSpendingPeriod();
                    textView.setText(tagsListAdapter2.setSpendingPeriod(spendingPeriod != null ? spendingPeriod : ""));
                    return;
                }
                this.binding.maxLimitLabel.setText(this.this$0.context.getString(R.string.message_infinite_limit_tag));
                this.binding.maxLimitValue.setText("");
                this.binding.spendingPeriodValue.setVisibility(8);
                return;
            }
            this.binding.maxLimitLabel.setVisibility(8);
            this.binding.maxLimitValue.setVisibility(8);
            this.binding.spendingPeriodValue.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(TagsListAdapter this$0, AccountTagList accountTagList, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(accountTagList, "$accountTagList");
            this$0.getOnItemClickListener().invoke(accountTagList);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public TagsViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemTagsActivedBinding inflate = ItemTagsActivedBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new TagsViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(TagsViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccountTagList item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: TagsListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/TagsListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/tags/AccountTagList;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.TagsListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<AccountTagList> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(AccountTagList oldItem, AccountTagList newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.getTagID() == newItem.getTagID();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(AccountTagList oldItem, AccountTagList newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String setSpendingPeriod(String spendingPeriod) {
        String string;
        int hashCode = spendingPeriod.hashCode();
        if (hashCode == 68) {
            if (spendingPeriod.equals("D")) {
                string = this.context.getString(R.string.spinner_diario);
            }
            string = "";
        } else if (hashCode == 70) {
            if (spendingPeriod.equals("F")) {
                string = this.context.getString(R.string.spinner_quincenal);
            }
            string = "";
        } else if (hashCode != 77) {
            if (hashCode == 87 && spendingPeriod.equals(ExifInterface.LONGITUDE_WEST)) {
                string = this.context.getString(R.string.spinner_semanal);
            }
            string = "";
        } else {
            if (spendingPeriod.equals("M")) {
                string = this.context.getString(R.string.spinner_mensual);
            }
            string = "";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }
}
