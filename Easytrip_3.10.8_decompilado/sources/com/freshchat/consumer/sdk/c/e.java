package com.freshchat.consumer.sdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.freshchat.consumer.sdk.beans.Conversation;
import com.freshchat.consumer.sdk.beans.Csat;
import com.freshchat.consumer.sdk.beans.Participant;
import com.freshchat.consumer.sdk.beans.config.RemoteConfig;
import com.freshchat.consumer.sdk.j.ap;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.au;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class e extends b {
    private static final String[] ef = new com.freshchat.consumer.sdk.c.a.f().cR();
    private static final String[] eg = new com.freshchat.consumer.sdk.c.a.g().cR();
    private final Context context;

    public e(Context context) {
        super(context);
        this.context = context;
    }

    private Conversation c(Cursor cursor, Map<String, Integer> map) {
        if (!d(cursor)) {
            return null;
        }
        long j = cursor.getLong(map.get("_id").intValue());
        Conversation conversation = new Conversation(j);
        conversation.setChannelId(cursor.getLong(map.get("channel_id").intValue()));
        conversation.setHasPendingCsat(cursor.getInt(map.get("has_pending_csat").intValue()) == 1);
        conversation.setStatus(cursor.getInt(map.get("status").intValue()));
        Csat g = g(j);
        if (g == null) {
            return conversation;
        }
        conversation.setCsat(g);
        return conversation;
    }

    private Csat d(Cursor cursor, Map<String, Integer> map) {
        if (!d(cursor)) {
            return null;
        }
        Csat csat = new Csat();
        csat.setCsatId(cursor.getLong(map.get("csat_id").intValue()));
        csat.setQuestion(cursor.getString(map.get("question").intValue()));
        csat.setMandatory(cursor.getInt(map.get("mandatory").intValue()) == 1);
        csat.setMobileUserCommentsAllowed(cursor.getInt(map.get("comments_allowed").intValue()) == 1);
        csat.setInitiatedTime(cursor.getLong(map.get("initiated_time").intValue()));
        csat.setStatus(Csat.CSatStatus.fromInt(cursor.getInt(map.get("_status").intValue())));
        return csat;
    }

    private Map<String, Integer> e(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("channel_id", Integer.valueOf(cursor.getColumnIndex("channel_id")));
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("has_pending_csat", Integer.valueOf(cursor.getColumnIndex("has_pending_csat")));
            hashMap.put("status", Integer.valueOf(cursor.getColumnIndex("status")));
        }
        return hashMap;
    }

    private Map<String, Integer> f(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("csat_id", Integer.valueOf(cursor.getColumnIndex("csat_id")));
            hashMap.put("_status", Integer.valueOf(cursor.getColumnIndex("_status")));
            hashMap.put("question", Integer.valueOf(cursor.getColumnIndex("question")));
            hashMap.put("mandatory", Integer.valueOf(cursor.getColumnIndex("mandatory")));
            hashMap.put("comments_allowed", Integer.valueOf(cursor.getColumnIndex("comments_allowed")));
            hashMap.put("initiated_time", Integer.valueOf(cursor.getColumnIndex("initiated_time")));
        }
        return hashMap;
    }

    public void U(String str) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_status", Integer.valueOf(Csat.CSatStatus.RATED_NOT_UPLOADED.asInt()));
            cs().update("custsat", contentValues, "conv_id=?", new String[]{str});
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        return null;
    }

    public void a(long j, Csat csat) {
        try {
            if (csat == null) {
                return;
            }
            try {
                SQLiteStatement compileStatement = cs().compileStatement(new com.freshchat.consumer.sdk.c.a.g().k(false));
                cs().beginTransaction();
                compileStatement.clearBindings();
                compileStatement.bindLong(1, j);
                compileStatement.bindLong(2, csat.getCsatId());
                compileStatement.bindString(3, csat.getQuestion());
                long j2 = 1;
                compileStatement.bindLong(4, csat.isMobileUserCommentsAllowed() ? 1L : 0L);
                if (!csat.isMandatory()) {
                    j2 = 0;
                }
                compileStatement.bindLong(5, j2);
                compileStatement.bindLong(6, csat.getStatus().asInt());
                compileStatement.bindLong(7, csat.getInitiatedTime());
                compileStatement.executeInsert();
                cs().setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        } finally {
            cs().endTransaction();
        }
    }

    public void a(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(conversation);
        f(arrayList);
    }

    public Conversation f(long j) {
        Cursor cursor;
        Cursor cursor2 = null;
        r0 = null;
        Conversation conversation = null;
        try {
            cursor = cs().query("conversations", ef, "channel_id=?", new String[]{Long.toString(j)}, null, null, null);
            try {
                try {
                    if (b(cursor)) {
                        conversation = c(cursor, e(cursor));
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(cursor);
                    return conversation;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                c(cursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            c(cursor2);
            throw th;
        }
        c(cursor);
        return conversation;
    }

    public void f(List<Conversation> list) {
        SQLiteStatement compileStatement = cs().compileStatement(new com.freshchat.consumer.sdk.c.a.f().cS());
        cs().beginTransaction();
        h hVar = new h(this.context);
        for (int i = 0; i < list.size(); i++) {
            Conversation conversation = list.get(i);
            long conversationId = conversation.getConversationId();
            if (conversationId != 0) {
                List<Participant> participants = conversation.getParticipants();
                if (com.freshchat.consumer.sdk.j.k.a(participants)) {
                    hVar.g(participants);
                }
                compileStatement.clearBindings();
                compileStatement.bindString(1, Long.toString(conversationId));
                compileStatement.bindLong(2, conversation.getChannelId());
                compileStatement.bindLong(3, conversation.hasPendingCsat() ? 1L : 0L);
                compileStatement.bindLong(4, conversation.getStatus());
                compileStatement.execute();
            }
        }
        cs().setTransactionSuccessful();
        cs().endTransaction();
    }

    public void fR() {
        RemoteConfig bD = ap.bD(this.context);
        if (au.a(bD)) {
            Cursor cursor = null;
            try {
                try {
                    cs().beginTransaction();
                    cursor = cs().rawQuery(g.kP, null);
                    ArrayList arrayList = new ArrayList();
                    if (cursor.moveToFirst()) {
                        int columnIndex = cursor.getColumnIndex("CONV._id");
                        int columnIndex2 = cursor.getColumnIndex("initiated_time");
                        do {
                            if (au.a(bD, cursor.getLong(columnIndex2))) {
                                arrayList.add(cursor.getString(columnIndex));
                            }
                        } while (cursor.moveToNext());
                        if (com.freshchat.consumer.sdk.j.k.a(arrayList)) {
                            cs().delete("custsat", "conv_id=" + as.a("?", LogWriteConstants.SPLIT, com.freshchat.consumer.sdk.j.k.b(arrayList)), (String[]) arrayList.toArray(new String[0]));
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("has_pending_csat", (Integer) 0);
                            cs().update("conversations", contentValues, "_id=" + as.a("?", LogWriteConstants.SPLIT, com.freshchat.consumer.sdk.j.k.b(arrayList)), (String[]) arrayList.toArray(new String[0]));
                        }
                    }
                    cs().setTransactionSuccessful();
                } catch (Exception e) {
                    com.freshchat.consumer.sdk.j.q.a(e);
                }
            } finally {
                c(cursor);
                cs().endTransaction();
            }
        }
    }

    public Csat g(long j) {
        Cursor cursor;
        Cursor cursor2 = null;
        r0 = null;
        Csat csat = null;
        try {
            cursor = cs().query("custsat", eg, "conv_id=?", new String[]{Long.toString(j)}, null, null, null);
            try {
                try {
                    if (b(cursor)) {
                        csat = d(cursor, f(cursor));
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(cursor);
                    return csat;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                c(cursor2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th2) {
            th = th2;
            c(cursor2);
            throw th;
        }
        c(cursor);
        return csat;
    }

    public void t(long j) {
        try {
            try {
                cs().beginTransaction();
                String l = Long.toString(j);
                cs().delete("custsat", "conv_id=?", new String[]{l});
                ContentValues contentValues = new ContentValues();
                contentValues.put("has_pending_csat", (Integer) 0);
                cs().update("conversations", contentValues, "_id=?", new String[]{l});
                cs().setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        } finally {
            cs().endTransaction();
        }
    }
}
