package p290s4;

import com.emarsys.mobileengage.service.NotificationOperation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/emarsys/mobileengage/service/NotificationMethod;", "", "collapseId", "", "operation", "Lcom/emarsys/mobileengage/service/NotificationOperation;", "<init>", "(Ljava/lang/String;Lcom/emarsys/mobileengage/service/NotificationOperation;)V", "getCollapseId", "()Ljava/lang/String;", "getOperation", "()Lcom/emarsys/mobileengage/service/NotificationOperation;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final NotificationOperation f35786b;

    public i(@NotNull String collapseId, @NotNull NotificationOperation operation) {
        Intrinsics.checkNotNullParameter(collapseId, "collapseId");
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.f35785a = collapseId;
        this.f35786b = operation;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof i)) {
            return false;
        }
        i iVar = (i) other;
        return Intrinsics.a(this.f35785a, iVar.f35785a) && this.f35786b == iVar.f35786b;
    }

    public final int hashCode() {
        return this.f35786b.hashCode() + (this.f35785a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "NotificationMethod(collapseId=" + this.f35785a + ", operation=" + this.f35786b + ")";
    }
}
