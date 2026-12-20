package com.onesignal.notifications.internal.ingress;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationIngress.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/c;", "Landroid/database/sqlite/SQLiteOpenHelper;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f25933a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public static volatile c f25934b;

    /* JADX INFO: compiled from: NotificationIngress.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0012\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/onesignal/notifications/internal/ingress/c$a;", "", "<init>", "()V", "", "ACTION_COLUMN_INDEX", "I", "", "ATTEMPT_COUNT_COLUMN", "Ljava/lang/String;", "ATTEMPT_COUNT_COLUMN_INDEX", "CREATED_AT_COLUMN_INDEX", "DATABASE_NAME", "DATABASE_VERSION", "ID_COLUMN_INDEX", "KIND_COLUMN_INDEX", "PAYLOAD_COLUMN_INDEX", "SCHEMA_WITH_ATTEMPTS_VERSION", "TABLE", "Lcom/onesignal/notifications/internal/ingress/c;", "instance", "Lcom/onesignal/notifications/internal/ingress/c;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final c a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            c cVar = c.f25934b;
            if (cVar == null) {
                synchronized (this) {
                    cVar = c.f25934b;
                    if (cVar == null) {
                        cVar = new c(context, null);
                        c.f25934b = cVar;
                    }
                }
            }
            return cVar;
        }
    }

    private c(Context context) {
        super(context.getApplicationContext(), "OneSignalIngress.db", (SQLiteDatabase.CursorFactory) null, 2);
    }

    public /* synthetic */ c(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public final void a(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        getWritableDatabase().delete("notification_ingress", "id = ?", new String[]{id2});
    }

    public final void b(@NotNull b record) {
        Intrinsics.checkNotNullParameter(record, "record");
        ContentValues contentValues = new ContentValues();
        String str = record.f25927a;
        contentValues.put("id", str);
        IngressKind ingressKind = record.f25928b;
        if (ingressKind == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        contentValues.put("kind", ingressKind.name());
        contentValues.put("action", record.f25929c);
        contentValues.put("payload", record.f25930d);
        contentValues.put("created_at", Long.valueOf(record.f25931e));
        contentValues.put("attempt_count", Integer.valueOf(record.f25932f));
        if (getWritableDatabase().insertWithOnConflict("notification_ingress", null, contentValues, 4) == -1) {
            contentValues.remove("created_at");
            contentValues.remove("attempt_count");
            if (getWritableDatabase().update("notification_ingress", contentValues, "id = ?", new String[]{str}) != 1) {
                throw new IllegalStateException("Unable to update notification ingress");
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(@NotNull SQLiteDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        database.execSQL("CREATE TABLE notification_ingress (\n    id TEXT PRIMARY KEY,\n    kind TEXT NOT NULL,\n    action TEXT,\n    payload TEXT NOT NULL,\n    created_at INTEGER NOT NULL,\n    attempt_count INTEGER NOT NULL DEFAULT 0\n)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(@NotNull SQLiteDatabase database, int i10, int i11) {
        Intrinsics.checkNotNullParameter(database, "database");
        if (i10 < 2) {
            database.execSQL("ALTER TABLE notification_ingress ADD COLUMN attempt_count INTEGER NOT NULL DEFAULT 0");
        }
    }
}
