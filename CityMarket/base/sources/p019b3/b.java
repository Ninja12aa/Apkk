package p019b3;

import J2.a;
import android.content.ContentValues;
import android.database.Cursor;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ShardModelRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/shard/ShardModelRepository;", "Lcom/emarsys/core/database/repository/AbstractSqliteRepository;", "Lcom/emarsys/core/shard/ShardModel;", "coreDbHelper", "Lcom/emarsys/core/database/helper/CoreDbHelper;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/core/database/helper/CoreDbHelper;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "contentValuesFromItem", "Landroid/content/ContentValues;", "item", "itemFromCursor", "cursor", "Landroid/database/Cursor;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends C2.b<a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull B2.b coreDbHelper, @NotNull a concurrentHandlerHolder) {
        super("shard", coreDbHelper, concurrentHandlerHolder);
        Intrinsics.checkNotNullParameter(coreDbHelper, "coreDbHelper");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
    }

    @Override // C2.b
    public final ContentValues d(a aVar) {
        a item = aVar;
        Intrinsics.checkNotNullParameter(item, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("shard_id", item.f16219a);
        contentValues.put(S0.f24292a, item.f16220b);
        contentValues.put("data", p130i3.b.b(item.f16221c));
        contentValues.put(Constants.TIMESTAMP, Long.valueOf(item.f16222d));
        contentValues.put("ttl", Long.valueOf(item.f16223e));
        return contentValues;
    }

    @Override // C2.b
    public final a e(Cursor cursor) {
        Map map;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(cursor.getColumnIndexOrThrow("shard_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow(S0.f24292a));
        try {
            Object objA = p130i3.b.a(cursor.getBlob(cursor.getColumnIndexOrThrow("data")));
            Intrinsics.checkNotNullExpressionValue(objA, "blobToSerializable(...)");
            if (!(objA instanceof Map)) {
                throw new ClassCastException();
            }
            map = (Map) objA;
            return new a(string, string2, map, cursor.getLong(cursor.getColumnIndexOrThrow(Constants.TIMESTAMP)), cursor.getLong(cursor.getColumnIndexOrThrow("ttl")));
        } catch (p130i3.a | ClassCastException unused) {
            map = new HashMap();
        }
    }
}
