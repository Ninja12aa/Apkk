package C2;

import android.content.ContentValues;
import android.database.Cursor;
import com.emarsys.core.database.trigger.TriggerEvent;
import com.emarsys.core.database.trigger.TriggerType;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractSqliteRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00030\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001eH&¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020$2\u0006\u0010\u001a\u001a\u00028\u00002\u0006\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0002\u0010&J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010%\u001a\u00020\u0003H\u0016J\u0010\u0010)\u001a\u00020!2\u0006\u0010%\u001a\u00020\u0003H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000(2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006-"}, d2 = {"Lcom/emarsys/core/database/repository/AbstractSqliteRepository;", "T", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "tableName", "", "dbHelper", "Lcom/emarsys/core/database/helper/DbHelper;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/database/helper/DbHelper;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "getTableName", "()Ljava/lang/String;", "setTableName", "(Ljava/lang/String;)V", "getDbHelper", "()Lcom/emarsys/core/database/helper/DbHelper;", "setDbHelper", "(Lcom/emarsys/core/database/helper/DbHelper;)V", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "setConcurrentHandlerHolder", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "contentValuesFromItem", "Landroid/content/ContentValues;", "item", "(Ljava/lang/Object;)Landroid/content/ContentValues;", "itemFromCursor", "cursor", "Landroid/database/Cursor;", "(Landroid/database/Cursor;)Ljava/lang/Object;", "add", "", "(Ljava/lang/Object;)V", "update", "", "specification", "(Ljava/lang/Object;Lcom/emarsys/core/database/repository/SqlSpecification;)I", "query", "", "remove", "isEmpty", "", "mapCursorToResultList", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class b<T> implements c<T, d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final B2.c f963b;

    public b(@NotNull String tableName, @NotNull B2.c dbHelper, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f962a = tableName;
        this.f963b = dbHelper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // C2.c
    public final int a(F2.a aVar, @NotNull F2.d specification) {
        Intrinsics.checkNotNullParameter(specification, "specification");
        ContentValues values = d(aVar);
        A2.c cVarB = this.f963b.b();
        cVarB.b();
        try {
            String table = this.f962a;
            String str = specification.f1988b;
            String[] strArr = {specification.f1987a};
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            TriggerType triggerType = TriggerType.BEFORE;
            TriggerEvent triggerEvent = TriggerEvent.UPDATE;
            cVarB.d(table, triggerType, triggerEvent);
            int iUpdate = cVarB.f91a.update(table, values, str, strArr);
            cVarB.d(table, TriggerType.AFTER, triggerEvent);
            Unit unit = Unit.f31176a;
            cVarB.e();
            return iUpdate;
        } finally {
            cVarB.c();
        }
    }

    @Override // C2.c
    public final void add(T item) {
        ContentValues values = d(item);
        A2.c cVarB = this.f963b.b();
        cVarB.b();
        try {
            String table = this.f962a;
            Intrinsics.checkNotNullParameter(table, "table");
            Intrinsics.checkNotNullParameter(values, "values");
            TriggerType triggerType = TriggerType.BEFORE;
            TriggerEvent triggerEvent = TriggerEvent.INSERT;
            cVarB.d(table, triggerType, triggerEvent);
            cVarB.f91a.insert(table, null, values);
            cVarB.d(table, TriggerType.AFTER, triggerEvent);
            cVarB.e();
        } finally {
            cVarB.c();
        }
    }

    @Override // C2.c
    public final void b(a specification) {
        Intrinsics.checkNotNullParameter(specification, "specification");
        A2.c cVarB = this.f963b.b();
        cVarB.b();
        try {
            String table = this.f962a;
            String f1988b = specification.getF1988b();
            String[] f9331a = specification.getF9331a();
            Intrinsics.checkNotNullParameter(table, "table");
            TriggerType triggerType = TriggerType.BEFORE;
            TriggerEvent triggerEvent = TriggerEvent.DELETE;
            cVarB.d(table, triggerType, triggerEvent);
            cVarB.f91a.delete(table, f1988b, f9331a);
            cVarB.d(table, TriggerType.AFTER, triggerEvent);
            Unit unit = Unit.f31176a;
            cVarB.e();
        } finally {
            cVarB.c();
        }
    }

    @Override // C2.c
    public final ArrayList c(Object obj) {
        d specification = (d) obj;
        Intrinsics.checkNotNullParameter(specification, "specification");
        A2.c cVarA = this.f963b.a();
        specification.getClass();
        String f1988b = specification.getF1988b();
        String[] f9331a = specification.getF9331a();
        String strD = specification.d();
        String strE = specification.e();
        String table = this.f962a;
        Intrinsics.checkNotNullParameter(table, "table");
        Cursor cursorQuery = cVarA.f91a.query(false, table, null, f1988b, f9331a, null, null, strD, strE);
        Intrinsics.checkNotNullExpressionValue(cursorQuery, "query(...)");
        try {
            ArrayList arrayList = new ArrayList();
            if (cursorQuery.moveToFirst()) {
                while (!cursorQuery.isAfterLast()) {
                    arrayList.add(e(cursorQuery));
                    cursorQuery.moveToNext();
                }
            }
            p156jd.c.a(cursorQuery, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p156jd.c.a(cursorQuery, th);
                throw th2;
            }
        }
    }

    @NotNull
    public abstract ContentValues d(T t10);

    public abstract T e(@NotNull Cursor cursor);

    @Override // C2.c
    public final boolean isEmpty() {
        A2.c cVarA = this.f963b.a();
        String sql = "SELECT COUNT(*) FROM " + this.f962a + ";";
        Intrinsics.checkNotNullParameter(sql, "sql");
        Cursor cursorRawQuery = cVarA.f91a.rawQuery(sql, null);
        Intrinsics.checkNotNullExpressionValue(cursorRawQuery, "rawQuery(...)");
        try {
            cursorRawQuery.moveToFirst();
            boolean z10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("COUNT(*)")) == 0;
            p156jd.c.a(cursorRawQuery, null);
            return z10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p156jd.c.a(cursorRawQuery, th);
                throw th2;
            }
        }
    }
}
