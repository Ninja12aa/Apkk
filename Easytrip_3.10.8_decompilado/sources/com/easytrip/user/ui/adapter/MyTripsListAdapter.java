package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.mytrips.AccountPassage;
import com.easytrip.user.core.models.mytrips.FormatedData;
import com.easytrip.user.core.models.mytrips.TagItemObject;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.ui.fragments.home.interfaces.IListenerMyTripsAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MyTripsListAdapter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/adapter/MyTripsListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/adapter/MyTripsListAdapter$HolderCategory;", "listMyTrips", "", "Lcom/easytrip/user/core/models/mytrips/AccountPassage;", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerMyTripsAdapter;", "(Ljava/util/List;Landroid/content/Context;Lcom/easytrip/user/ui/fragments/home/interfaces/IListenerMyTripsAdapter;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "HolderCategory", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MyTripsListAdapter extends RecyclerView.Adapter<HolderCategory> {
    private final Context context;
    private final List<AccountPassage> listMyTrips;
    private final IListenerMyTripsAdapter listener;

    public MyTripsListAdapter(List<AccountPassage> listMyTrips, Context context, IListenerMyTripsAdapter listener) {
        Intrinsics.checkNotNullParameter(listMyTrips, "listMyTrips");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listMyTrips = listMyTrips;
        this.context = context;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HolderCategory onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_my_trips, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new HolderCategory(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HolderCategory holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AccountPassage accountPassage = this.listMyTrips.get(position);
        String freshdeskTicketId = accountPassage.getFreshdeskTicketId();
        if (freshdeskTicketId != null && freshdeskTicketId.length() != 0) {
            holder.getTvFolioAclaration().setText(this.context.getString(R.string.tv_folio_facturation, accountPassage.getFreshdeskTicketId()));
        }
        TagItemObject tagItem = accountPassage.getTagItem();
        String prettyName = tagItem != null ? tagItem.getPrettyName() : null;
        if (prettyName == null || prettyName.length() == 0) {
            holder.getTvStatusTag().setText("Tag cancelado");
            holder.getClParentView().setBackgroundColor(Color.parseColor("#F6F1F1"));
        } else {
            TextView tvStatusTag = holder.getTvStatusTag();
            TagItemObject tagItem2 = accountPassage.getTagItem();
            tvStatusTag.setText(tagItem2 != null ? tagItem2.getPrettyName() : null);
            holder.getClParentView().setBackgroundColor(Color.parseColor("#FFFFFF"));
        }
        holder.getTvModelVehicle().setText(accountPassage.getPlaza() + " - " + accountPassage.getVia());
        TextView tvDateMyTrip = holder.getTvDateMyTrip();
        FormatedData formatted = accountPassage.getFormatted();
        tvDateMyTrip.setText(formatted != null ? formatted.getPassageTime() : null);
        holder.getTvAmountMyTrips().setText(EasytripUtils.INSTANCE.convertToMoneyFormat(String.valueOf(accountPassage.getAmount() / 100)));
        holder.getTvDetalleMyTrip().setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.MyTripsListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTripsListAdapter.onBindViewHolder$lambda$0(MyTripsListAdapter.this, accountPassage, view);
            }
        });
        holder.getTvAclaracionMyTrips().setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.MyTripsListAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyTripsListAdapter.onBindViewHolder$lambda$1(MyTripsListAdapter.this, accountPassage, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(MyTripsListAdapter this$0, AccountPassage accountPassage, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(accountPassage, "$accountPassage");
        this$0.listener.tripSelected(accountPassage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(MyTripsListAdapter this$0, AccountPassage accountPassage, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(accountPassage, "$accountPassage");
        this$0.listener.tripSelectedDisputeReason(accountPassage);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listMyTrips.size();
    }

    /* compiled from: MyTripsListAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/easytrip/user/ui/adapter/MyTripsListAdapter$HolderCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "(Landroid/view/View;)V", "clParentView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getClParentView", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "mcvItemTrip", "Lcom/google/android/material/card/MaterialCardView;", "getMcvItemTrip", "()Lcom/google/android/material/card/MaterialCardView;", "tvAclaracionMyTrips", "Landroid/widget/TextView;", "getTvAclaracionMyTrips", "()Landroid/widget/TextView;", "tvAmountMyTrips", "getTvAmountMyTrips", "tvDateMyTrip", "getTvDateMyTrip", "tvDetalleMyTrip", "getTvDetalleMyTrip", "tvFolioAclaration", "getTvFolioAclaration", "tvModelVehicle", "getTvModelVehicle", "tvStatusTag", "getTvStatusTag", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HolderCategory extends RecyclerView.ViewHolder {
        private final ConstraintLayout clParentView;
        private final MaterialCardView mcvItemTrip;
        private final TextView tvAclaracionMyTrips;
        private final TextView tvAmountMyTrips;
        private final TextView tvDateMyTrip;
        private final TextView tvDetalleMyTrip;
        private final TextView tvFolioAclaration;
        private final TextView tvModelVehicle;
        private final TextView tvStatusTag;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HolderCategory(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.mcvItemTrip);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mcvItemTrip = (MaterialCardView) findViewById;
            View findViewById2 = view.findViewById(R.id.clParentView);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.clParentView = (ConstraintLayout) findViewById2;
            View findViewById3 = view.findViewById(R.id.tvStatusTag);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvStatusTag = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R.id.tvModelVehicle);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.tvModelVehicle = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R.id.tvDateMyTrip);
            Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
            this.tvDateMyTrip = (TextView) findViewById5;
            View findViewById6 = view.findViewById(R.id.tvAmountMyTrips);
            Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
            this.tvAmountMyTrips = (TextView) findViewById6;
            View findViewById7 = view.findViewById(R.id.tvDetalleMyTrip);
            Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
            this.tvDetalleMyTrip = (TextView) findViewById7;
            View findViewById8 = view.findViewById(R.id.tvAclaracionMyTrips);
            Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
            this.tvAclaracionMyTrips = (TextView) findViewById8;
            View findViewById9 = view.findViewById(R.id.tvFolioAclaration);
            Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
            this.tvFolioAclaration = (TextView) findViewById9;
        }

        public final MaterialCardView getMcvItemTrip() {
            return this.mcvItemTrip;
        }

        public final ConstraintLayout getClParentView() {
            return this.clParentView;
        }

        public final TextView getTvStatusTag() {
            return this.tvStatusTag;
        }

        public final TextView getTvModelVehicle() {
            return this.tvModelVehicle;
        }

        public final TextView getTvDateMyTrip() {
            return this.tvDateMyTrip;
        }

        public final TextView getTvAmountMyTrips() {
            return this.tvAmountMyTrips;
        }

        public final TextView getTvDetalleMyTrip() {
            return this.tvDetalleMyTrip;
        }

        public final TextView getTvAclaracionMyTrips() {
            return this.tvAclaracionMyTrips;
        }

        public final TextView getTvFolioAclaration() {
            return this.tvFolioAclaration;
        }
    }
}
