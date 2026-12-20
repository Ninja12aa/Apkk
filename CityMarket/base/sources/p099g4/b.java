package p099g4;

import B2.c;
import J2.a;
import android.content.ContentValues;
import android.database.Cursor;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ButtonClickedRepository.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClickedRepository;", "Lcom/emarsys/core/database/repository/AbstractSqliteRepository;", "Lcom/emarsys/mobileengage/iam/model/buttonclicked/ButtonClicked;", "dbHelper", "Lcom/emarsys/core/database/helper/DbHelper;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/core/database/helper/DbHelper;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "contentValuesFromItem", "Landroid/content/ContentValues;", "item", "itemFromCursor", "cursor", "Landroid/database/Cursor;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends C2.b<a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull c dbHelper, @NotNull a concurrentHandlerHolder) {
        super("button_clicked", dbHelper, concurrentHandlerHolder);
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
    }

    @Override // C2.b
    public final ContentValues d(a aVar) {
        a item = aVar;
        Intrinsics.checkNotNullParameter(item, "item");
        ContentValues contentValues = new ContentValues();
        contentValues.put("campaign_id", item.f27504a);
        contentValues.put("button_id", item.f27505b);
        contentValues.put(Constants.TIMESTAMP, Long.valueOf(item.f27506c));
        return contentValues;
    }

    @Override // C2.b
    public final a e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        String string = cursor.getString(cursor.getColumnIndexOrThrow("campaign_id"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("button_id"));
        long j10 = cursor.getLong(cursor.getColumnIndexOrThrow(Constants.TIMESTAMP));
        Intrinsics.c(string);
        Intrinsics.c(string2);
        return new a(string, string2, j10);
    }
}
