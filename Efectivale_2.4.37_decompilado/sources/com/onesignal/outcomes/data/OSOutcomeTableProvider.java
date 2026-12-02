package com.onesignal.outcomes.data;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.onesignal.influence.domain.OSInfluenceChannel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSOutcomeTableProvider {
    public final void upgradeCacheOutcomeTableRevision1To2(@NotNull SQLiteDatabase sQLiteDatabase) {
        h.f(sQLiteDatabase, "db");
        String str = "_id,name,notification_id";
        String str2 = "_id,name,channel_influence_id";
        try {
            sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
            sQLiteDatabase.execSQL(OutcomesDbContract.SQL_CREATE_UNIQUE_OUTCOME_ENTRIES_V2);
            sQLiteDatabase.execSQL("INSERT INTO cached_unique_outcome(" + str2 + ") SELECT " + str + " FROM " + CachedUniqueOutcomeTable.TABLE_NAME_V1 + ";");
            StringBuilder sb = new StringBuilder();
            sb.append("UPDATE cached_unique_outcome SET channel_type = '");
            sb.append(OSInfluenceChannel.NOTIFICATION.toString());
            sb.append("';");
            sQLiteDatabase.execSQL(sb.toString());
            sQLiteDatabase.execSQL("DROP TABLE " + CachedUniqueOutcomeTable.TABLE_NAME_V1 + ';');
        } catch (SQLiteException e6) {
            e6.printStackTrace();
        } finally {
            sQLiteDatabase.execSQL("COMMIT;");
        }
    }

    public final void upgradeOutcomeTableRevision1To2(@NotNull SQLiteDatabase sQLiteDatabase) {
        h.f(sQLiteDatabase, "db");
        try {
            sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
            sQLiteDatabase.execSQL("CREATE TEMPORARY TABLE outcome_backup(_id,session,notification_ids,name,timestamp);");
            sQLiteDatabase.execSQL("INSERT INTO outcome_backup SELECT _id,session,notification_ids,name,timestamp FROM outcome;");
            sQLiteDatabase.execSQL("DROP TABLE outcome;");
            sQLiteDatabase.execSQL(OutcomesDbContract.SQL_CREATE_OUTCOME_ENTRIES_V2);
            sQLiteDatabase.execSQL("INSERT INTO outcome (_id,session,notification_ids,name,timestamp, weight) SELECT _id,session,notification_ids,name,timestamp, 0 FROM outcome_backup;");
            sQLiteDatabase.execSQL("DROP TABLE outcome_backup;");
        } catch (SQLiteException e6) {
            e6.printStackTrace();
        } finally {
            sQLiteDatabase.execSQL("COMMIT;");
        }
    }

    public final void upgradeOutcomeTableRevision2To3(@NotNull SQLiteDatabase sQLiteDatabase) {
        h.f(sQLiteDatabase, "db");
        String str = "_id,name,timestamp,notification_ids,weight," + OutcomeEventsTable.COLUMN_NAME_SESSION;
        String str2 = "_id,name,timestamp,notification_ids,weight," + OutcomeEventsTable.COLUMN_NAME_NOTIFICATION_INFLUENCE_TYPE;
        try {
            sQLiteDatabase.execSQL("BEGIN TRANSACTION;");
            sQLiteDatabase.execSQL("ALTER TABLE outcome RENAME TO outcome_aux;");
            sQLiteDatabase.execSQL(OutcomesDbContract.SQL_CREATE_OUTCOME_ENTRIES_V3);
            sQLiteDatabase.execSQL("INSERT INTO outcome(" + str2 + ") SELECT " + str + " FROM outcome_aux;");
            StringBuilder sb = new StringBuilder();
            sb.append("DROP TABLE ");
            sb.append("outcome_aux");
            sb.append(';');
            sQLiteDatabase.execSQL(sb.toString());
        } catch (SQLiteException e6) {
            e6.printStackTrace();
        } finally {
            sQLiteDatabase.execSQL("COMMIT;");
        }
    }
}
