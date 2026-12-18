package com.dynatrace.android.agent.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.dynatrace.android.agent.EventType;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.db.DatabaseWriteQueue;
import com.dynatrace.android.agent.util.Utility;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class EventsDbHelper extends SQLiteOpenHelper {
    static final int CRASH_EVENT_ID = EventType.CRASH.getProtocolId();
    private static final String TAG = Global.LOG_PREFIX + "EventsDbHelper";
    private SQLiteStatement stmtDeleteByDate;
    private SQLiteStatement stmtDeleteByDateNoCrashes;
    private SQLiteStatement stmtDeleteByEventId;

    public EventsDbHelper(Context context) {
        super(context, "DTXDb", (SQLiteDatabase.CursorFactory) null, 10);
        this.stmtDeleteByDate = getWritableDatabase().compileStatement("DELETE FROM Events WHERE session_start + event_start < ?");
        this.stmtDeleteByDateNoCrashes = getWritableDatabase().compileStatement("DELETE FROM Events WHERE session_start + event_start < ? AND event_id <> " + CRASH_EVENT_ID);
        this.stmtDeleteByEventId = getWritableDatabase().compileStatement("DELETE FROM Events WHERE event_id= ? AND id NOT IN (SELECT id FROM Events WHERE event_id= ? ORDER BY (session_start + event_start) DESC LIMIT ?)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Creating Db.Table(%s.%s)", "DTXDb", "Events"));
        }
        try {
            sQLiteDatabase.execSQL("CREATE table Events (id INTEGER PRIMARY KEY AUTOINCREMENT, visitor_id INTEGER NOT NULL, session_id INTEGER NOT NULL, sequence_nr INTEGER NOT NULL, basic_segment TEXT NOT NULL, event_segment TEXT NOT NULL, event_id INTEGER NOT NULL, session_start INTEGER NOT NULL, event_start INTEGER NOT NULL, multiplicity INTEGER NOT NULL,server_id INTEGER NOT NULL,app_id TEXT NOT NULL,sr_param TEXT);");
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, "CREATE table Events (id INTEGER PRIMARY KEY AUTOINCREMENT, visitor_id INTEGER NOT NULL, session_id INTEGER NOT NULL, sequence_nr INTEGER NOT NULL, basic_segment TEXT NOT NULL, event_segment TEXT NOT NULL, event_id INTEGER NOT NULL, session_start INTEGER NOT NULL, event_start INTEGER NOT NULL, multiplicity INTEGER NOT NULL,server_id INTEGER NOT NULL,app_id TEXT NOT NULL,sr_param TEXT);", e);
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        recreate(sQLiteDatabase, i, i2, "Upgrading");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        recreate(sQLiteDatabase, i, i2, "Downgrading");
    }

    private void recreate(SQLiteDatabase sQLiteDatabase, int i, int i2, String str) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("%s Db.Table(%s.%s) from version %s to %s.", str, "DTXDb", "Events", Integer.valueOf(i), Integer.valueOf(i2)));
        }
        dropTable(sQLiteDatabase, "Events");
        onCreate(sQLiteDatabase);
    }

    private void dropTable(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, "could not delete table " + str, e);
            }
        }
    }

    public void insertBatch(LinkedList<DatabaseWriteQueue.DatabaseRecord> linkedList) {
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        Iterator<DatabaseWriteQueue.DatabaseRecord> it = linkedList.iterator();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            writableDatabase.beginTransaction();
            while (it.hasNext()) {
                try {
                    DatabaseWriteQueue.DatabaseRecord next = it.next();
                    Session session = next.session;
                    int i = session.multiplicity;
                    if (i == -1) {
                        i = 1;
                    }
                    if (session.isActive()) {
                        Session session2 = next.session;
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("visitor_id", Long.valueOf(session2.visitorId));
                        contentValues.put("session_id", Integer.valueOf(session2.sessionId));
                        contentValues.put("sequence_nr", Integer.valueOf(session2.sequenceNumber));
                        contentValues.put("basic_segment", next.sObvc);
                        contentValues.put("event_segment", next.sOa);
                        contentValues.put("event_id", Integer.valueOf(next.eventId));
                        contentValues.put("session_start", Long.valueOf(session2.sessionStartTime));
                        contentValues.put("event_start", Long.valueOf(next.eventStart));
                        contentValues.put("multiplicity", Integer.valueOf(i));
                        contentValues.put("server_id", Integer.valueOf(next.serverId));
                        contentValues.put("app_id", next.appId);
                        contentValues.put("sr_param", session2.srBasicParam);
                        writableDatabase.insert("Events", null, contentValues);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            writableDatabase.endTransaction();
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, "Error inserting batch record into database.", e);
            }
        }
    }

    public void deleteEventsByDate(long j, boolean z) {
        SQLiteStatement sQLiteStatement = z ? this.stmtDeleteByDateNoCrashes : this.stmtDeleteByDate;
        sQLiteStatement.bindLong(1, j);
        int executeUpdateDelete = sQLiteStatement.executeUpdateDelete();
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "Rows deleted: " + executeUpdateDelete);
        }
    }

    public int deleteEventsByEventId(int i, int i2) {
        long j = i;
        this.stmtDeleteByEventId.bindLong(1, j);
        this.stmtDeleteByEventId.bindLong(2, j);
        this.stmtDeleteByEventId.bindLong(3, i2);
        int executeUpdateDelete = this.stmtDeleteByEventId.executeUpdateDelete();
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "Rows deleted: " + executeUpdateDelete);
        }
        return executeUpdateDelete;
    }

    public void deleteEventsWithMismatchAppId(String str) {
        getWritableDatabase().delete("Events", "app_id!= ?", new String[]{str});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deleteSentEvents(long j, int i, int i2, int i3, long j2) {
        int delete = getWritableDatabase().delete("Events", "visitor_id= ? AND session_id= ? AND sequence_nr= ? AND server_id= ? AND id<= ?", new String[]{String.valueOf(j), String.valueOf(i), String.valueOf(i2), String.valueOf(i3), String.valueOf(j2)});
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "Rows removed: " + delete);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void deleteEventsFromVisit(long j, int i) {
        getWritableDatabase().delete("Events", "visitor_id= ? AND session_id= ?", new String[]{String.valueOf(j), String.valueOf(i)});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean deleteAllEvents() {
        return getWritableDatabase().delete("Events", null, null) > 0;
    }

    public Cursor fetchEvents() {
        return fetchEvents(0L);
    }

    public Cursor fetchEvents(long j) {
        return getReadableDatabase().query(true, "Events", new String[]{"id", "visitor_id", "session_id", "sequence_nr", "basic_segment", "event_segment", "event_id", "session_start", "event_start", "multiplicity", "server_id", "app_id", "sr_param"}, "id >= " + j, null, null, null, "visitor_id ASC, session_id ASC, sequence_nr ASC, server_id ASC, id ASC", null);
    }

    public boolean updateSrAndMultiplicity(Session session) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("multiplicity", Integer.valueOf(session.multiplicity));
        contentValues.put("sr_param", session.srBasicParam);
        return getWritableDatabase().update("Events", contentValues, "visitor_id= ? AND session_id= ?", new String[]{String.valueOf(session.visitorId), String.valueOf(session.sessionId)}) > 0;
    }
}
