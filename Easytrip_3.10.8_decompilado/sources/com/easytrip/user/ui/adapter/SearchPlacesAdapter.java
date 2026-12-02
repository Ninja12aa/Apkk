package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.myroute.searchplace.ItemsDataObject;
import com.easytrip.user.ui.fragments.home.myroute.listener.IListenerSearchPlacesAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchPlacesAdapter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/adapter/SearchPlacesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/adapter/SearchPlacesAdapter$HolderCategory;", "listItems", "", "Lcom/easytrip/user/core/models/myroute/searchplace/ItemsDataObject;", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/fragments/home/myroute/listener/IListenerSearchPlacesAdapter;", "(Ljava/util/List;Landroid/content/Context;Lcom/easytrip/user/ui/fragments/home/myroute/listener/IListenerSearchPlacesAdapter;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "HolderCategory", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SearchPlacesAdapter extends RecyclerView.Adapter<HolderCategory> {
    private final Context context;
    private final List<ItemsDataObject> listItems;
    private final IListenerSearchPlacesAdapter listener;

    public SearchPlacesAdapter(List<ItemsDataObject> listItems, Context context, IListenerSearchPlacesAdapter listener) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listItems = listItems;
        this.context = context;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HolderCategory onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_search_places_adapter, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new HolderCategory(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HolderCategory holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ItemsDataObject itemsDataObject = this.listItems.get(position);
        holder.getTvTitleItemSearchPLaces().setText(itemsDataObject.getTitle());
        holder.getMcvMainContainer().setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.SearchPlacesAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchPlacesAdapter.onBindViewHolder$lambda$0(SearchPlacesAdapter.this, itemsDataObject, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(SearchPlacesAdapter this$0, ItemsDataObject itemObject, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(itemObject, "$itemObject");
        this$0.listener.itemSelected(itemObject);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listItems.size();
    }

    /* compiled from: SearchPlacesAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/adapter/SearchPlacesAdapter$HolderCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "(Landroid/view/View;)V", "mcvMainContainer", "Lcom/google/android/material/card/MaterialCardView;", "getMcvMainContainer", "()Lcom/google/android/material/card/MaterialCardView;", "tvTitleItemSearchPLaces", "Landroid/widget/TextView;", "getTvTitleItemSearchPLaces", "()Landroid/widget/TextView;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HolderCategory extends RecyclerView.ViewHolder {
        private final MaterialCardView mcvMainContainer;
        private final TextView tvTitleItemSearchPLaces;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HolderCategory(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.mcvMainContainer);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mcvMainContainer = (MaterialCardView) findViewById;
            View findViewById2 = view.findViewById(R.id.tvTitleItemSearchPLaces);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvTitleItemSearchPLaces = (TextView) findViewById2;
        }

        public final MaterialCardView getMcvMainContainer() {
            return this.mcvMainContainer;
        }

        public final TextView getTvTitleItemSearchPLaces() {
            return this.tvTitleItemSearchPLaces;
        }
    }
}
