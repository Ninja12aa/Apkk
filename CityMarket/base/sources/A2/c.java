package A2;

import android.database.sqlite.SQLiteDatabase;
import com.emarsys.core.database.trigger.TriggerEvent;
import com.emarsys.core.database.trigger.TriggerType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DelegatingCoreSQLiteDatabase.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0016¢\u0006\u0002\u0010\u0015Jo\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00122\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J(\u0010\"\u001a\u00020!2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\bH\u0016J\"\u0010(\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u00122\u0006\u0010+\u001a\u00020,H\u0016J7\u0010-\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010+\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010\u00122\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0016¢\u0006\u0002\u00101J/\u00102\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u00122\b\u0010/\u001a\u0004\u0018\u00010\u00122\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0014H\u0016¢\u0006\u0002\u00103J\b\u00104\u001a\u00020!H\u0016J\b\u00105\u001a\u00020!H\u0016J\b\u00106\u001a\u00020!H\u0016J \u00107\u001a\u00020!2\u0006\u00108\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/emarsys/core/database/DelegatingCoreSQLiteDatabase;", "Lcom/emarsys/core/database/CoreSQLiteDatabase;", "backingDatabase", "Landroid/database/sqlite/SQLiteDatabase;", "registeredTriggers", "", "Lcom/emarsys/core/database/trigger/TriggerKey;", "", "Ljava/lang/Runnable;", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/util/Map;)V", "getBackingDatabase", "()Landroid/database/sqlite/SQLiteDatabase;", "locked", "", "rawQuery", "Landroid/database/Cursor;", "sql", "", "selectionArgs", "", "(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;", "query", "distinct", "table", "columns", "selection", "groupBy", "having", "orderBy", "limit", "(ZLjava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "execSQL", "", "registerTrigger", "triggerType", "Lcom/emarsys/core/database/trigger/TriggerType;", "triggerEvent", "Lcom/emarsys/core/database/trigger/TriggerEvent;", "trigger", "insert", "", "nullColumnHack", "values", "Landroid/content/ContentValues;", "update", "", "whereClause", "whereArgs", "(Ljava/lang/String;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "delete", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I", "beginTransaction", "setTransactionSuccessful", "endTransaction", "runTriggers", "tableName", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SQLiteDatabase f91a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<E2.a, List<Runnable>> f92b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f93c;

    public c(@NotNull SQLiteDatabase backingDatabase, @NotNull Map<E2.a, List<Runnable>> registeredTriggers) {
        Intrinsics.checkNotNullParameter(backingDatabase, "backingDatabase");
        Intrinsics.checkNotNullParameter(registeredTriggers, "registeredTriggers");
        this.f91a = backingDatabase;
        this.f92b = registeredTriggers;
    }

    @Override // A2.a
    public final void a(@NotNull TriggerType triggerType, @NotNull TriggerEvent triggerEvent, @NotNull Runnable trigger) {
        Intrinsics.checkNotNullParameter("shard", "table");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        E2.a aVar = new E2.a("shard", triggerType, triggerEvent);
        Map<E2.a, List<Runnable>> map = this.f92b;
        List<Runnable> arrayList = map.get(aVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(trigger);
        map.put(aVar, arrayList);
    }

    public final void b() {
        this.f91a.beginTransaction();
    }

    public final void c() {
        this.f91a.endTransaction();
    }

    public final void d(String str, TriggerType triggerType, TriggerEvent triggerEvent) {
        if (this.f93c) {
            return;
        }
        this.f93c = true;
        List<Runnable> list = this.f92b.get(new E2.a(str, triggerType, triggerEvent));
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.f93c = false;
    }

    public final void e() {
        this.f91a.setTransactionSuccessful();
    }
}
