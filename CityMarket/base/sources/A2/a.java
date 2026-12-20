package A2;

import com.emarsys.core.database.trigger.TriggerEvent;
import com.emarsys.core.database.trigger.TriggerType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CoreSQLiteDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
public interface a {
    void a(@NotNull TriggerType triggerType, @NotNull TriggerEvent triggerEvent, @NotNull Runnable runnable);
}
