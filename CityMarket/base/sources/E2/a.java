package E2;

import com.emarsys.core.database.trigger.TriggerEvent;
import com.emarsys.core.database.trigger.TriggerType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TriggerKey.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/emarsys/core/database/trigger/TriggerKey;", "", "tableName", "", "triggerType", "Lcom/emarsys/core/database/trigger/TriggerType;", "triggerEvent", "Lcom/emarsys/core/database/trigger/TriggerEvent;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/database/trigger/TriggerType;Lcom/emarsys/core/database/trigger/TriggerEvent;)V", "getTableName", "()Ljava/lang/String;", "getTriggerType", "()Lcom/emarsys/core/database/trigger/TriggerType;", "getTriggerEvent", "()Lcom/emarsys/core/database/trigger/TriggerEvent;", "equals", "", "other", "hashCode", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final TriggerType f1654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TriggerEvent f1655c;

    public a(@NotNull String tableName, @NotNull TriggerType triggerType, @NotNull TriggerEvent triggerEvent) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        this.f1653a = tableName;
        this.f1654b = triggerType;
        this.f1655c = triggerEvent;
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !a.class.equals(other.getClass())) {
            return false;
        }
        a aVar = (a) other;
        if (Intrinsics.a(this.f1653a, aVar.f1653a)) {
            return this.f1654b == aVar.f1654b && this.f1655c == aVar.f1655c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1655c.hashCode() + ((this.f1654b.hashCode() + (this.f1653a.hashCode() * 31)) * 31);
    }
}
