package F2;

import android.content.ContentValues;
import android.database.Cursor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClientRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/device/ClientRepository;", "Lcom/emarsys/core/database/repository/AbstractSqliteRepository;", "Lcom/emarsys/core/device/ClientIdentification;", "dbHelper", "Lcom/emarsys/core/database/helper/DbHelper;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/core/database/helper/DbHelper;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "contentValuesFromItem", "Landroid/content/ContentValues;", "item", "itemFromCursor", "cursor", "Landroid/database/Cursor;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends C2.b<a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull B2.c dbHelper, @NotNull J2.a concurrentHandlerHolder) {
        super("hardware_identification", dbHelper, concurrentHandlerHolder);
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
    }

    @Override // C2.b
    public final ContentValues d(a aVar) {
        a aVar2 = aVar;
        ContentValues contentValues = new ContentValues();
        contentValues.put("hardware_id", aVar2 != null ? aVar2.f1967a : null);
        contentValues.put("encrypted_hardware_id", aVar2 != null ? aVar2.f1968b : null);
        contentValues.put("salt", aVar2 != null ? aVar2.f1969c : null);
        contentValues.put("iv", aVar2 != null ? aVar2.f1970d : null);
        return contentValues;
    }

    @Override // C2.b
    public final a e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(cursor.getColumnIndexOrThrow("hardware_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("encrypted_hardware_id"));
        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("salt"));
        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("iv"));
        Intrinsics.c(string);
        return new a(string, string2, string3, string4);
    }
}
