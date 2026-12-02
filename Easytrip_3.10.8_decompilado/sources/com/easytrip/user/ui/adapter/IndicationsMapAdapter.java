package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.myroute.calculateroute.ActionsObject;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: IndicationsMapAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\nH\u0016J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/easytrip/user/ui/adapter/IndicationsMapAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/adapter/IndicationsMapAdapter$HolderCategory;", "listActions", "", "Lcom/easytrip/user/core/models/myroute/calculateroute/ActionsObject;", "context", "Landroid/content/Context;", "(Ljava/util/List;Landroid/content/Context;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "separatedStringFirstPart", "", "instruccion", "separatedStringLastPart", "HolderCategory", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IndicationsMapAdapter extends RecyclerView.Adapter<HolderCategory> {
    private final Context context;
    private final List<ActionsObject> listActions;

    public IndicationsMapAdapter(List<ActionsObject> listActions, Context context) {
        Intrinsics.checkNotNullParameter(listActions, "listActions");
        Intrinsics.checkNotNullParameter(context, "context");
        this.listActions = listActions;
        this.context = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HolderCategory onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_indications_adapter, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new HolderCategory(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HolderCategory holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ActionsObject actionsObject = this.listActions.get(position);
        String action = actionsObject.getAction();
        if (Intrinsics.areEqual(action, this.context.getString(R.string.depart))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_depart_map);
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.turn))) {
            if (Intrinsics.areEqual(actionsObject.getDirection(), this.context.getString(R.string.right))) {
                holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_turn_right_map);
            } else if (Intrinsics.areEqual(actionsObject.getDirection(), this.context.getString(R.string.left))) {
                holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_turn_left_map);
            }
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.ramp))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrow_rect_map);
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.exit))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrow_rect_map);
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.continu))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrow_rect_map);
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.keep))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrow_rect_map);
        } else if (Intrinsics.areEqual(action, this.context.getString(R.string.arrive))) {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrive_map);
            holder.getCardIndications().setBackgroundResource(R.drawable.background_custom_accent_color_map);
            holder.getTvIndication().setTextColor(this.context.getColor(R.color.white));
            holder.getTvContinueFor().setTextColor(this.context.getColor(R.color.white));
        } else {
            holder.getIvIconIndication().setBackgroundResource(R.drawable.ic_icon_arrow_rect_map);
        }
        TextView tvIndication = holder.getTvIndication();
        String instruction = actionsObject.getInstruction();
        if (instruction == null) {
            instruction = "";
        }
        tvIndication.setText(separatedStringFirstPart(instruction));
        TextView tvContinueFor = holder.getTvContinueFor();
        String instruction2 = actionsObject.getInstruction();
        tvContinueFor.setText(separatedStringLastPart(instruction2 != null ? instruction2 : ""));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listActions.size();
    }

    /* compiled from: IndicationsMapAdapter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/easytrip/user/ui/adapter/IndicationsMapAdapter$HolderCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "(Landroid/view/View;)V", "cardIndications", "Lcom/google/android/material/card/MaterialCardView;", "getCardIndications", "()Lcom/google/android/material/card/MaterialCardView;", "ivIconIndication", "Landroid/widget/ImageView;", "getIvIconIndication", "()Landroid/widget/ImageView;", "tvContinueFor", "Landroid/widget/TextView;", "getTvContinueFor", "()Landroid/widget/TextView;", "tvIndication", "getTvIndication", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HolderCategory extends RecyclerView.ViewHolder {
        private final MaterialCardView cardIndications;
        private final ImageView ivIconIndication;
        private final TextView tvContinueFor;
        private final TextView tvIndication;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HolderCategory(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.ivIconIndication);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.ivIconIndication = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R.id.tvIndication);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.tvIndication = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.tvContinueFor);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.tvContinueFor = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R.id.cardIndications);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.cardIndications = (MaterialCardView) findViewById4;
        }

        public final ImageView getIvIconIndication() {
            return this.ivIconIndication;
        }

        public final TextView getTvIndication() {
            return this.tvIndication;
        }

        public final TextView getTvContinueFor() {
            return this.tvContinueFor;
        }

        public final MaterialCardView getCardIndications() {
            return this.cardIndications;
        }
    }

    public final String separatedStringFirstPart(String instruccion) {
        Intrinsics.checkNotNullParameter(instruccion, "instruccion");
        String str = instruccion;
        return StringsKt.contains$default((CharSequence) str, (CharSequence) ". S", false, 2, (Object) null) ? (String) StringsKt.split$default((CharSequence) str, new String[]{". S"}, false, 0, 6, (Object) null).get(0) : instruccion;
    }

    public final String separatedStringLastPart(String instruccion) {
        Intrinsics.checkNotNullParameter(instruccion, "instruccion");
        String str = instruccion;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) ". S", false, 2, (Object) null)) {
            return ExifInterface.LATITUDE_SOUTH + StringsKt.split$default((CharSequence) str, new String[]{". S"}, false, 0, 6, (Object) null).get(1);
        }
        return "";
    }
}
