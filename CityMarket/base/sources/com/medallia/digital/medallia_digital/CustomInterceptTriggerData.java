package com.medallia.digital.medallia_digital;

import androidx.camera.camera2.pipe.internal.j;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: platform_channels.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomInterceptTriggerData;", "", "engagementId", "", "actionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEngagementId", "()Ljava/lang/String;", "getActionType", "toList", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CustomInterceptTriggerData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String actionType;

    @NotNull
    private final String engagementId;

    /* JADX INFO: compiled from: platform_channels.g.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/medallia/digital/medallia_digital/CustomInterceptTriggerData$Companion;", "", "<init>", "()V", "fromList", "Lcom/medallia/digital/medallia_digital/CustomInterceptTriggerData;", "pigeonVar_list", "", "medallia_digital_flutter_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CustomInterceptTriggerData fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            return new CustomInterceptTriggerData(str, (String) obj);
        }
    }

    public CustomInterceptTriggerData(@NotNull String engagementId, @NotNull String actionType) {
        Intrinsics.checkNotNullParameter(engagementId, "engagementId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.engagementId = engagementId;
        this.actionType = actionType;
    }

    public static /* synthetic */ CustomInterceptTriggerData copy$default(CustomInterceptTriggerData customInterceptTriggerData, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = customInterceptTriggerData.engagementId;
        }
        if ((i10 & 2) != 0) {
            str2 = customInterceptTriggerData.actionType;
        }
        return customInterceptTriggerData.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEngagementId() {
        return this.engagementId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActionType() {
        return this.actionType;
    }

    @NotNull
    public final CustomInterceptTriggerData copy(@NotNull String engagementId, @NotNull String actionType) {
        Intrinsics.checkNotNullParameter(engagementId, "engagementId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new CustomInterceptTriggerData(engagementId, actionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomInterceptTriggerData)) {
            return false;
        }
        CustomInterceptTriggerData customInterceptTriggerData = (CustomInterceptTriggerData) other;
        return Intrinsics.a(this.engagementId, customInterceptTriggerData.engagementId) && Intrinsics.a(this.actionType, customInterceptTriggerData.actionType);
    }

    @NotNull
    public final String getActionType() {
        return this.actionType;
    }

    @NotNull
    public final String getEngagementId() {
        return this.engagementId;
    }

    public int hashCode() {
        return this.actionType.hashCode() + (this.engagementId.hashCode() * 31);
    }

    @NotNull
    public final List<Object> toList() {
        return p.g(this.engagementId, this.actionType);
    }

    @NotNull
    public String toString() {
        return j.n("CustomInterceptTriggerData(engagementId=", this.engagementId, ", actionType=", this.actionType, ")");
    }
}
