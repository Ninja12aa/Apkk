package com.dynatrace.android.agent.db;

import android.content.Context;
import android.database.Cursor;
import com.dynatrace.android.agent.BasicSegment;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.db.DatabaseWriteQueue;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public class DataAccessObject {
    private static final String TAG = Global.LOG_PREFIX + "DataAccessObject";
    private final EventsDbHelper eventsHelper;

    public DataAccessObject(Context context) {
        this(new EventsDbHelper(context));
    }

    public DataAccessObject(EventsDbHelper eventsDbHelper) {
        this.eventsHelper = eventsDbHelper;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001f, code lost:
    
        r3.eventsHelper.deleteEventsByEventId(r2, r5.getMaxCachedCrashesCount());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void insertBatchEvents(LinkedList<DatabaseWriteQueue.DatabaseRecord> linkedList, ServerConfiguration serverConfiguration) {
        this.eventsHelper.insertBatch(linkedList);
        if (serverConfiguration.isCachingCrashes()) {
            int i = 0;
            while (true) {
                if (i >= linkedList.size()) {
                    break;
                }
                int i2 = linkedList.get(i).eventId;
                int i3 = EventsDbHelper.CRASH_EVENT_ID;
                if (i2 == i3) {
                    try {
                        break;
                    } catch (Exception e) {
                        if (Global.DEBUG) {
                            Utility.zlogD(TAG, "Database error.", e);
                        }
                    }
                } else {
                    i++;
                }
            }
        }
    }

    public synchronized void deleteEventsFromVisit(long j, int i) {
        try {
            this.eventsHelper.deleteEventsFromVisit(j, i);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Database error.", e);
            }
        }
    }

    public synchronized void deleteEventsWithMismatchAppId(String str) {
        try {
            this.eventsHelper.deleteEventsWithMismatchAppId(str);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Database error.", e);
            }
        }
    }

    public synchronized void deleteSentEvents(MonitoringDataEntity monitoringDataEntity) {
        try {
            this.eventsHelper.deleteSentEvents(monitoringDataEntity.visitorId, monitoringDataEntity.sessionId, monitoringDataEntity.sequenceNumber, monitoringDataEntity.serverId, monitoringDataEntity.lastRowId);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Database error.", e);
            }
        }
    }

    public synchronized void deleteOldEvents(long j, boolean z) {
        try {
            this.eventsHelper.deleteEventsByDate(j - 540000, z);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, "Database error.", e);
            }
        }
    }

    public synchronized void deleteOldCrashes(int i) {
        try {
            this.eventsHelper.deleteEventsByEventId(EventsDbHelper.CRASH_EVENT_ID, i);
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, "Database error.", e);
            }
        }
    }

    public boolean deleteAllEvents() {
        try {
            return this.eventsHelper.deleteAllEvents();
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return false;
            }
            Utility.zlogE(TAG, "Database error.", e);
            return false;
        }
    }

    public MonitoringDataEntity fetchEvents(long j, BasicSegment.UpdatableDataGenerator updatableDataGenerator, long j2) {
        int i;
        int i2;
        int i3;
        boolean z;
        String string;
        Cursor fetchEvents = this.eventsHelper.fetchEvents();
        if (fetchEvents == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "null cursor for fetchEvents");
            }
            return null;
        }
        if (!fetchEvents.moveToFirst()) {
            fetchEvents.close();
            return null;
        }
        int columnIndexOrThrow = fetchEvents.getColumnIndexOrThrow("id");
        int columnIndexOrThrow2 = fetchEvents.getColumnIndexOrThrow("visitor_id");
        int columnIndexOrThrow3 = fetchEvents.getColumnIndexOrThrow("session_id");
        int columnIndexOrThrow4 = fetchEvents.getColumnIndexOrThrow("sequence_nr");
        int columnIndexOrThrow5 = fetchEvents.getColumnIndexOrThrow("basic_segment");
        int columnIndexOrThrow6 = fetchEvents.getColumnIndexOrThrow("event_segment");
        int columnIndexOrThrow7 = fetchEvents.getColumnIndexOrThrow("event_id");
        int columnIndexOrThrow8 = fetchEvents.getColumnIndexOrThrow("session_start");
        fetchEvents.getColumnIndexOrThrow("event_start");
        int columnIndexOrThrow9 = fetchEvents.getColumnIndexOrThrow("multiplicity");
        int columnIndexOrThrow10 = fetchEvents.getColumnIndexOrThrow("server_id");
        int columnIndexOrThrow11 = fetchEvents.getColumnIndexOrThrow("sr_param");
        ArrayList arrayList = new ArrayList();
        long j3 = -1;
        String str = null;
        long j4 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            long j5 = fetchEvents.getLong(columnIndexOrThrow2);
            int i8 = columnIndexOrThrow2;
            int i9 = fetchEvents.getInt(columnIndexOrThrow3);
            int i10 = columnIndexOrThrow3;
            int i11 = fetchEvents.getInt(columnIndexOrThrow4);
            int i12 = columnIndexOrThrow4;
            String string2 = fetchEvents.getString(columnIndexOrThrow6);
            fetchEvents.getInt(columnIndexOrThrow7);
            int i13 = columnIndexOrThrow6;
            int i14 = fetchEvents.getInt(columnIndexOrThrow10);
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(fetchEvents.getString(columnIndexOrThrow5));
                long j6 = fetchEvents.getLong(columnIndexOrThrow8);
                i = columnIndexOrThrow5;
                int i15 = fetchEvents.getInt(columnIndexOrThrow9);
                if (fetchEvents.isNull(columnIndexOrThrow11)) {
                    i2 = columnIndexOrThrow7;
                    string = null;
                } else {
                    i2 = columnIndexOrThrow7;
                    string = fetchEvents.getString(columnIndexOrThrow11);
                }
                i3 = columnIndexOrThrow8;
                sb.append(updatableDataGenerator.generateUpdatableData(j6, i15, string));
                str = sb.toString();
                arrayList.add(string2);
                i7 = str.length() + 1 + string2.length();
                i4 = i9;
                i5 = i11;
                j3 = fetchEvents.getLong(columnIndexOrThrow);
                i6 = i14;
                j4 = j5;
            } else {
                i = columnIndexOrThrow5;
                i2 = columnIndexOrThrow7;
                i3 = columnIndexOrThrow8;
                int length = i7 + 1 + string2.length();
                if (j4 != j5 || i4 != i9 || i5 != i11 || i6 != i14 || length > j) {
                    break;
                }
                arrayList.add(string2);
                j3 = fetchEvents.getLong(columnIndexOrThrow);
                i7 = length;
            }
            if (!fetchEvents.moveToNext()) {
                z = true;
                break;
            }
            columnIndexOrThrow2 = i8;
            columnIndexOrThrow3 = i10;
            columnIndexOrThrow4 = i12;
            columnIndexOrThrow6 = i13;
            columnIndexOrThrow5 = i;
            columnIndexOrThrow7 = i2;
            columnIndexOrThrow8 = i3;
        }
        int i16 = i4;
        int i17 = i5;
        int i18 = i6;
        long j7 = j3;
        String str2 = str;
        long j8 = j4;
        fetchEvents.close();
        return new MonitoringDataEntity(j8, i16, i17, i18, j7, new MonitoringDataPacket(str2, arrayList), z);
    }

    public synchronized boolean updateSessionProperties(Session session) {
        try {
        } catch (Exception e) {
            if (!Global.DEBUG) {
                return false;
            }
            Utility.zlogE(TAG, "can't update multiplicity", e);
            return false;
        }
        return this.eventsHelper.updateSrAndMultiplicity(session);
    }
}
