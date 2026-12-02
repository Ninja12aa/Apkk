package com.easytrip.user.ui.customViews.customSheet;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.addresses.get.AccountAddress;
import com.easytrip.user.databinding.FragmentBottomSheetCustomizeBinding;
import com.easytrip.user.databinding.ItemAddressSelectForInvoicesBinding;
import com.easytrip.user.ui.customViews.customSheet.CustomBottomSheet;
import com.easytrip.user.ui.customViews.customSheet.listeners.IListenerCustomBottomSheet;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomBottomSheet.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u001a\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "title", "", "listData", "", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/customViews/customSheet/listeners/IListenerCustomBottomSheet;", "(Ljava/lang/String;Ljava/util/List;Lcom/easytrip/user/ui/customViews/customSheet/listeners/IListenerCustomBottomSheet;)V", "_binding", "Lcom/easytrip/user/databinding/FragmentBottomSheetCustomizeBinding;", "binding", "getBinding", "()Lcom/easytrip/user/databinding/FragmentBottomSheetCustomizeBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", ViewHierarchyConstants.VIEW_KEY, "ItemAdapter", "ViewHolder", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomBottomSheet extends BottomSheetDialogFragment {
    private FragmentBottomSheetCustomizeBinding _binding;
    private final List<AccountAddress> listData;
    private final IListenerCustomBottomSheet listener;
    private final String title;

    public CustomBottomSheet(String title, List<AccountAddress> listData, IListenerCustomBottomSheet iListenerCustomBottomSheet) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listData, "listData");
        this.title = title;
        this.listData = listData;
        this.listener = iListenerCustomBottomSheet;
    }

    private final FragmentBottomSheetCustomizeBinding getBinding() {
        FragmentBottomSheetCustomizeBinding fragmentBottomSheetCustomizeBinding = this._binding;
        Intrinsics.checkNotNull(fragmentBottomSheetCustomizeBinding);
        return fragmentBottomSheetCustomizeBinding;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.ThemeOverlay_Demo_BottomSheetDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentBottomSheetCustomizeBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentBottomSheetCustomizeBinding fragmentBottomSheetCustomizeBinding = this._binding;
        RecyclerView recyclerView = fragmentBottomSheetCustomizeBinding != null ? fragmentBottomSheetCustomizeBinding.rvBottomSheet : null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        }
        FragmentBottomSheetCustomizeBinding fragmentBottomSheetCustomizeBinding2 = this._binding;
        RecyclerView recyclerView2 = fragmentBottomSheetCustomizeBinding2 != null ? fragmentBottomSheetCustomizeBinding2.rvBottomSheet : null;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(new ItemAdapter(this, this.listData, this));
        }
        FragmentBottomSheetCustomizeBinding fragmentBottomSheetCustomizeBinding3 = this._binding;
        TextView textView2 = fragmentBottomSheetCustomizeBinding3 != null ? fragmentBottomSheetCustomizeBinding3.tvTitleBottomSheet : null;
        if (textView2 != null) {
            textView2.setText(this.title);
        }
        FragmentBottomSheetCustomizeBinding fragmentBottomSheetCustomizeBinding4 = this._binding;
        if (fragmentBottomSheetCustomizeBinding4 == null || (textView = fragmentBottomSheetCustomizeBinding4.tvCancelBottomSheet) == null) {
            return;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomBottomSheet$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                CustomBottomSheet.onViewCreated$lambda$2(CustomBottomSheet.this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(CustomBottomSheet this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
        IListenerCustomBottomSheet iListenerCustomBottomSheet = this$0.listener;
        if (iListenerCustomBottomSheet != null) {
            iListenerCustomBottomSheet.continueWithOutAdress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomBottomSheet.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/easytrip/user/databinding/ItemAddressSelectForInvoicesBinding;", "(Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet;Lcom/easytrip/user/databinding/ItemAddressSelectForInvoicesBinding;)V", "tvNameItem", "Landroid/widget/TextView;", "getTvNameItem", "()Landroid/widget/TextView;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ CustomBottomSheet this$0;
        private final TextView tvNameItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(CustomBottomSheet customBottomSheet, ItemAddressSelectForInvoicesBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = customBottomSheet;
            TextView txtAddressAlias = binding.txtAddressAlias;
            Intrinsics.checkNotNullExpressionValue(txtAddressAlias, "txtAddressAlias");
            this.tvNameItem = txtAddressAlias;
        }

        public final TextView getTvNameItem() {
            return this.tvNameItem;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CustomBottomSheet.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u001c\u0010\u000b\u001a\u00020\f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u001c\u0010\u000f\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet$ItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet$ViewHolder;", "Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet;", "listData", "", "Lcom/easytrip/user/core/models/addresses/get/AccountAddress;", "bottomSheet", "(Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet;Ljava/util/List;Lcom/easytrip/user/ui/customViews/customSheet/CustomBottomSheet;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public final class ItemAdapter extends RecyclerView.Adapter<ViewHolder> {
        private final CustomBottomSheet bottomSheet;
        private final List<AccountAddress> listData;
        final /* synthetic */ CustomBottomSheet this$0;

        public ItemAdapter(CustomBottomSheet customBottomSheet, List<AccountAddress> listData, CustomBottomSheet bottomSheet) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            this.this$0 = customBottomSheet;
            this.listData = listData;
            this.bottomSheet = bottomSheet;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            CustomBottomSheet customBottomSheet = this.this$0;
            ItemAddressSelectForInvoicesBinding inflate = ItemAddressSelectForInvoicesBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolder(customBottomSheet, inflate);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ViewHolder holder, final int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            TextView tvNameItem = holder.getTvNameItem();
            String addressAlias = this.listData.get(position).getAddressAlias();
            if (addressAlias == null) {
                addressAlias = "-";
            }
            tvNameItem.setText(addressAlias);
            if (this.this$0.listener != null) {
                final CustomBottomSheet customBottomSheet = this.this$0;
                holder.getTvNameItem().setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.customViews.customSheet.CustomBottomSheet$ItemAdapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        CustomBottomSheet.ItemAdapter.onBindViewHolder$lambda$1$lambda$0(CustomBottomSheet.ItemAdapter.this, customBottomSheet, position, view);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$1$lambda$0(ItemAdapter this$0, CustomBottomSheet this$1, int i, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            this$0.bottomSheet.dismiss();
            this$1.listener.itemSelected(this$0.listData.get(i));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.listData.size();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
