package B2;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractDbHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/emarsys/core/database/helper/AbstractDbHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Lcom/emarsys/core/database/helper/DbHelper;", "context", "Landroid/content/Context;", "databaseName", "", "databaseVersion", "", "triggerMap", "", "Lcom/emarsys/core/database/trigger/TriggerKey;", "", "Ljava/lang/Runnable;", "<init>", "(Landroid/content/Context;Ljava/lang/String;ILjava/util/Map;)V", "readableCoreDatabase", "Lcom/emarsys/core/database/CoreSQLiteDatabase;", "getReadableCoreDatabase", "()Lcom/emarsys/core/database/CoreSQLiteDatabase;", "writableCoreDatabase", "getWritableCoreDatabase", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a extends SQLiteOpenHelper implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<E2.a, List<Runnable>> f358a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull String databaseName, int i10, @NotNull Map<E2.a, List<Runnable>> triggerMap) {
        super(context, databaseName, (SQLiteDatabase.CursorFactory) null, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(databaseName, "databaseName");
        Intrinsics.checkNotNullParameter(triggerMap, "triggerMap");
        this.f358a = triggerMap;
    }

    @Override // B2.c
    @NotNull
    public final A2.c a() {
        SQLiteDatabase readableDatabase = super.getReadableDatabase();
        Intrinsics.checkNotNullExpressionValue(readableDatabase, "getReadableDatabase(...)");
        return new A2.c(readableDatabase, this.f358a);
    }

    @Override // B2.c
    @NotNull
    public final A2.c b() {
        SQLiteDatabase writableDatabase = super.getWritableDatabase();
        Intrinsics.checkNotNullExpressionValue(writableDatabase, "getWritableDatabase(...)");
        return new A2.c(writableDatabase, this.f358a);
    }
}
