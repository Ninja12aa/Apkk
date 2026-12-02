package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.ExtensionFunctionsKt;
import com.easytrip.user.core.models.myroute.calculateroute.CasetasObjectInside;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: CasetasMapAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/adapter/CasetasMapAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/adapter/CasetasMapAdapter$HolderCategory;", "listCasetas", "", "Lcom/easytrip/user/core/models/myroute/calculateroute/CasetasObjectInside;", "context", "Landroid/content/Context;", "(Ljava/util/List;Landroid/content/Context;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "separatedStringFirstPart", "", "directionCaseta", "separatedStringLastPart", "HolderCategory", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CasetasMapAdapter extends RecyclerView.Adapter<HolderCategory> {
    private final Context context;
    private final List<CasetasObjectInside> listCasetas;

    public CasetasMapAdapter(List<CasetasObjectInside> listCasetas, Context context) {
        Intrinsics.checkNotNullParameter(listCasetas, "listCasetas");
        Intrinsics.checkNotNullParameter(context, "context");
        this.listCasetas = listCasetas;
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HolderCategory onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_casetas_adapter, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new HolderCategory(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HolderCategory holder, int position) {
        String convertToMoneyFormat;
        Intrinsics.checkNotNullParameter(holder, "holder");
        CasetasObjectInside casetasObjectInside = this.listCasetas.get(position);
        TextView tvTitleCruceCaseta = holder.getTvTitleCruceCaseta();
        String description = casetasObjectInside.getDescription();
        if (description == null) {
            description = "";
        }
        tvTitleCruceCaseta.setText(separatedStringFirstPart(description));
        TextView tvTitleNameCaseta = holder.getTvTitleNameCaseta();
        String description2 = casetasObjectInside.getDescription();
        if (description2 == null) {
            description2 = "";
        }
        tvTitleNameCaseta.setText(separatedStringLastPart(description2));
        TextView tvTitlePriceCaseta = holder.getTvTitlePriceCaseta();
        Double costo = casetasObjectInside.getCosto();
        tvTitlePriceCaseta.setText((costo == null || (convertToMoneyFormat = ExtensionFunctionsKt.convertToMoneyFormat(costo.doubleValue())) == null) ? "" : convertToMoneyFormat);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listCasetas.size();
    }

    /* compiled from: CasetasMapAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Lcom/easytrip/user/ui/adapter/CasetasMapAdapter$HolderCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "(Landroid/view/View;)V", "tvTitleCruceCaseta", "Landroid/widget/TextView;", "getTvTitleCruceCaseta", "()Landroid/widget/TextView;", "tvTitleNameCaseta", "getTvTitleNameCaseta", "tvTitlePriceCaseta", "getTvTitlePriceCaseta", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HolderCategory extends RecyclerView.ViewHolder {
        private final TextView tvTitleCruceCaseta;
        private final TextView tvTitleNameCaseta;
        private final TextView tvTitlePriceCaseta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HolderCategory(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.tvTitleCruceCaseta);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.tvTitleCruceCaseta = (TextView) findViewById;
            View findViewById2 = view.findViewById(R.id.tvTitleNameCaseta);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvTitleNameCaseta = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tvTitlePriceCaseta);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvTitlePriceCaseta = (TextView) findViewById3;
        }

        public final TextView getTvTitleCruceCaseta() {
            return this.tvTitleCruceCaseta;
        }

        public final TextView getTvTitleNameCaseta() {
            return this.tvTitleNameCaseta;
        }

        public final TextView getTvTitlePriceCaseta() {
            return this.tvTitlePriceCaseta;
        }
    }

    public final String separatedStringFirstPart(String directionCaseta) {
        Intrinsics.checkNotNullParameter(directionCaseta, "directionCaseta");
        return StringsKt.split$default((CharSequence) directionCaseta, new String[]{"caseta "}, false, 0, 6, (Object) null).get(0) + "caseta";
    }

    public final String separatedStringLastPart(String directionCaseta) {
        Intrinsics.checkNotNullParameter(directionCaseta, "directionCaseta");
        return (String) StringsKt.split$default((CharSequence) directionCaseta, new String[]{"caseta "}, false, 0, 6, (Object) null).get(1);
    }
}
