package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ClienteNotificacionesDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationViewModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J9\u0010\u001b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/viewmodel/NotificationState;", "", "notificaciones", "", "Lcom/grupopakar/zapateriaspakarapp/dto/ClienteNotificacionesDTO;", "progressBar", "", "count", "", "noMoreResults", "<init>", "(Ljava/util/List;ZIZ)V", "getNotificaciones", "()Ljava/util/List;", "getProgressBar", "()Z", "getCount", "()I", "setCount", "(I)V", "getNoMoreResults", "setNoMoreResults", "(Z)V", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NotificationState {
    public static final int $stable = 8;
    private int count;
    private boolean noMoreResults;
    private final List<ClienteNotificacionesDTO> notificaciones;
    private final boolean progressBar;

    public NotificationState() {
        this(null, false, 0, false, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NotificationState copy$default(NotificationState notificationState, List list, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = notificationState.notificaciones;
        }
        if ((i2 & 2) != 0) {
            z = notificationState.progressBar;
        }
        if ((i2 & 4) != 0) {
            i = notificationState.count;
        }
        if ((i2 & 8) != 0) {
            z2 = notificationState.noMoreResults;
        }
        return notificationState.copy(list, z, i, z2);
    }

    public final List<ClienteNotificacionesDTO> component1() {
        return this.notificaciones;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getProgressBar() {
        return this.progressBar;
    }

    /* renamed from: component3, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    public final NotificationState copy(List<ClienteNotificacionesDTO> notificaciones, boolean progressBar, int count, boolean noMoreResults) {
        return new NotificationState(notificaciones, progressBar, count, noMoreResults);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationState)) {
            return false;
        }
        NotificationState notificationState = (NotificationState) other;
        return Intrinsics.areEqual(this.notificaciones, notificationState.notificaciones) && this.progressBar == notificationState.progressBar && this.count == notificationState.count && this.noMoreResults == notificationState.noMoreResults;
    }

    public int hashCode() {
        List<ClienteNotificacionesDTO> list = this.notificaciones;
        return ((((((list == null ? 0 : list.hashCode()) * 31) + Boolean.hashCode(this.progressBar)) * 31) + Integer.hashCode(this.count)) * 31) + Boolean.hashCode(this.noMoreResults);
    }

    public String toString() {
        return "NotificationState(notificaciones=" + this.notificaciones + ", progressBar=" + this.progressBar + ", count=" + this.count + ", noMoreResults=" + this.noMoreResults + ")";
    }

    public NotificationState(List<ClienteNotificacionesDTO> list, boolean z, int i, boolean z2) {
        this.notificaciones = list;
        this.progressBar = z;
        this.count = i;
        this.noMoreResults = z2;
    }

    public /* synthetic */ NotificationState(List list, boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 1 : i, (i2 & 8) != 0 ? false : z2);
    }

    public final List<ClienteNotificacionesDTO> getNotificaciones() {
        return this.notificaciones;
    }

    public final boolean getProgressBar() {
        return this.progressBar;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final boolean getNoMoreResults() {
        return this.noMoreResults;
    }

    public final void setNoMoreResults(boolean z) {
        this.noMoreResults = z;
    }
}
