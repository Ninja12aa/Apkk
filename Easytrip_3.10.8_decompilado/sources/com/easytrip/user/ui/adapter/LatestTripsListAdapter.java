package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.Latest;
import com.easytrip.user.databinding.ItemLatestTripsBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.java.util.jar.Pack200;

/* compiled from: LatestTripsListAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0010\u0011B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001c\u0010\f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/easytrip/user/core/models/Latest;", "Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter$LatestViewHolder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "LatestViewHolder", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class LatestTripsListAdapter extends ListAdapter<Latest, LatestViewHolder> {

    /* renamed from: DiffCallback, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatestTripsListAdapter(Context context) {
        super(INSTANCE);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* compiled from: LatestTripsListAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter$LatestViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemLatestTripsBinding;", "(Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter;Lcom/easytrip/user/databinding/ItemLatestTripsBinding;)V", "getBinding", "()Lcom/easytrip/user/databinding/ItemLatestTripsBinding;", "bind", "", Pack200.Packer.LATEST, "Lcom/easytrip/user/core/models/Latest;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class LatestViewHolder extends RecyclerView.ViewHolder {
        private final ItemLatestTripsBinding binding;
        final /* synthetic */ LatestTripsListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LatestViewHolder(LatestTripsListAdapter latestTripsListAdapter, ItemLatestTripsBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = latestTripsListAdapter;
            this.binding = binding;
        }

        public final ItemLatestTripsBinding getBinding() {
            return this.binding;
        }

        public final void bind(Latest latest) {
            String text;
            String tagPan;
            Intrinsics.checkNotNullParameter(latest, "latest");
            TextView textView = this.binding.tagAlias;
            if (latest.getTagItem() == null) {
                text = this.this$0.context.getText(R.string.tag_canceled);
            } else {
                String vehicleAlias = latest.getTagItem().getVehicleAlias();
                if (vehicleAlias != null && vehicleAlias.length() != 0) {
                    tagPan = latest.getTagItem().getVehicleAlias();
                } else {
                    tagPan = latest.getTagItem().getTagPan();
                }
                text = tagPan;
            }
            textView.setText(text);
            this.binding.plazaVia.setText(this.this$0.context.getString(R.string.print_plaza_via, latest.getPlaza(), latest.getVia()));
            this.binding.amountValue.setText(latest.getFormatted().getAmount());
            this.binding.dateTrip.setText(latest.getFormatted().getPassageTime());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public LatestViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemLatestTripsBinding inflate = ItemLatestTripsBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new LatestViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(LatestViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Latest item = getItem(position);
        Intrinsics.checkNotNull(item);
        holder.bind(item);
    }

    /* compiled from: LatestTripsListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/adapter/LatestTripsListAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/easytrip/user/core/models/Latest;", "()V", "areContentsTheSame", "", "oldItem", "newItem", "areItemsTheSame", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.easytrip.user.ui.adapter.LatestTripsListAdapter$DiffCallback, reason: from kotlin metadata */
    /* loaded from: classes3.dex */
    public static final class Companion extends DiffUtil.ItemCallback<Latest> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(Latest oldItem, Latest newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getPassageID(), newItem.getPassageID());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(Latest oldItem, Latest newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }
}
