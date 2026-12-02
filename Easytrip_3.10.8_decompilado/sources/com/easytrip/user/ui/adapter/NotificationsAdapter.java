package com.easytrip.user.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.easytrip.user.R;
import com.easytrip.user.core.models.notifications.NotificationsObject;
import com.easytrip.user.core.util.EasytripUtils;
import com.easytrip.user.ui.fragments.home.notifications.listeners.IListenerNotificationsAdapter;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationsAdapter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0016J\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\fH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/easytrip/user/ui/adapter/NotificationsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/easytrip/user/ui/adapter/NotificationsAdapter$HolderCategory;", "listNotifications", "", "Lcom/easytrip/user/core/models/notifications/NotificationsObject;", "context", "Landroid/content/Context;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/easytrip/user/ui/fragments/home/notifications/listeners/IListenerNotificationsAdapter;", "(Ljava/util/List;Landroid/content/Context;Lcom/easytrip/user/ui/fragments/home/notifications/listeners/IListenerNotificationsAdapter;)V", "getItemCount", "", "onBindViewHolder", "", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "HolderCategory", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotificationsAdapter extends RecyclerView.Adapter<HolderCategory> {
    private final Context context;
    private final List<NotificationsObject> listNotifications;
    private final IListenerNotificationsAdapter listener;

    public NotificationsAdapter(List<NotificationsObject> listNotifications, Context context, IListenerNotificationsAdapter listener) {
        Intrinsics.checkNotNullParameter(listNotifications, "listNotifications");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listNotifications = listNotifications;
        this.context = context;
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public HolderCategory onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_notifications_adapter, parent, false);
        Intrinsics.checkNotNull(inflate);
        return new HolderCategory(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(HolderCategory holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final NotificationsObject notificationsObject = this.listNotifications.get(position);
        holder.getContentNotification().setText(notificationsObject.getPushText());
        TextView dateNotification = holder.getDateNotification();
        EasytripUtils.Companion companion = EasytripUtils.INSTANCE;
        String pushDateSent = notificationsObject.getPushDateSent();
        if (pushDateSent == null) {
            pushDateSent = "";
        }
        dateNotification.setText(companion.convertStringToDate(pushDateSent));
        TextView hourNotification = holder.getHourNotification();
        EasytripUtils.Companion companion2 = EasytripUtils.INSTANCE;
        String pushDateSent2 = notificationsObject.getPushDateSent();
        hourNotification.setText(companion2.convertStringToHour(pushDateSent2 != null ? pushDateSent2 : ""));
        holder.getMcvMainContainer().setOnClickListener(new View.OnClickListener() { // from class: com.easytrip.user.ui.adapter.NotificationsAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NotificationsAdapter.onBindViewHolder$lambda$0(NotificationsAdapter.this, notificationsObject, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(NotificationsAdapter this$0, NotificationsObject notificationObject, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(notificationObject, "$notificationObject");
        this$0.listener.notificationsSelected(notificationObject);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.listNotifications.size();
    }

    /* compiled from: NotificationsAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/easytrip/user/ui/adapter/NotificationsAdapter$HolderCategory;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", ViewHierarchyConstants.VIEW_KEY, "Landroid/view/View;", "(Landroid/view/View;)V", "contentNotification", "Landroid/widget/TextView;", "getContentNotification", "()Landroid/widget/TextView;", "dateNotification", "getDateNotification", "hourNotification", "getHourNotification", "mcvMainContainer", "Lcom/google/android/material/card/MaterialCardView;", "getMcvMainContainer", "()Lcom/google/android/material/card/MaterialCardView;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class HolderCategory extends RecyclerView.ViewHolder {
        private final TextView contentNotification;
        private final TextView dateNotification;
        private final TextView hourNotification;
        private final MaterialCardView mcvMainContainer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HolderCategory(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "view");
            View findViewById = view.findViewById(R.id.mcvMainContainer);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.mcvMainContainer = (MaterialCardView) findViewById;
            View findViewById2 = view.findViewById(R.id.content_notification);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.contentNotification = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R.id.date_notification);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.dateNotification = (TextView) findViewById3;
            View findViewById4 = view.findViewById(R.id.hour_notification);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.hourNotification = (TextView) findViewById4;
        }

        public final MaterialCardView getMcvMainContainer() {
            return this.mcvMainContainer;
        }

        public final TextView getContentNotification() {
            return this.contentNotification;
        }

        public final TextView getDateNotification() {
            return this.dateNotification;
        }

        public final TextView getHourNotification() {
            return this.hourNotification;
        }
    }
}
