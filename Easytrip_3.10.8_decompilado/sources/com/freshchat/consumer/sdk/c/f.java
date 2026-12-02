package com.freshchat.consumer.sdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.freshchat.consumer.sdk.beans.fragment.CalendarEventFragment;
import com.freshchat.consumer.sdk.beans.fragment.FragmentType;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.beans.fragment.TemplateType;
import com.freshchat.consumer.sdk.beans.fragment.UnknownFragment;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.cm;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class f extends b {
    private static final String[] eh = new com.freshchat.consumer.sdk.c.a.i().cR();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class a {
        private MessageFragment ei;
        private String ej;
        private int position;

        public a(MessageFragment messageFragment, String str, int i) {
            this.ei = messageFragment;
            this.ej = str;
            this.position = i;
        }
    }

    public f(Context context) {
        super(context);
    }

    private ContentValues c(MessageFragment messageFragment, String str, int i, int i2) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", str);
        contentValues.put("position", Integer.valueOf(i));
        contentValues.put("uploaded", Integer.valueOf(i2));
        String aH = as.aH(messageFragment.getContent());
        String aH2 = as.aH(messageFragment.getContentType());
        contentValues.put("content", aH);
        contentValues.put(FirebaseAnalytics.Param.CONTENT_TYPE, aH2);
        contentValues.put("frag_type", Integer.valueOf(messageFragment.getFragmentType()));
        try {
            JSONObject jSONObject = new JSONObject(ab.io().toJson(messageFragment, new m(this).getType()));
            jSONObject.remove("content");
            jSONObject.remove("contentType");
            jSONObject.remove("fragmentType");
            contentValues.put("extras_json", jSONObject.toString());
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        return contentValues;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00be A[Catch: Exception -> 0x00f5, TryCatch #1 {Exception -> 0x00f5, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0070, B:11:0x00be, B:13:0x00c9, B:14:0x00ce, B:16:0x00e8, B:9:0x00ac, B:26:0x0096, B:21:0x0074, B:23:0x0086), top: B:2:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e8 A[Catch: Exception -> 0x00f5, TRY_LEAVE, TryCatch #1 {Exception -> 0x00f5, blocks: (B:3:0x0005, B:5:0x000b, B:7:0x0070, B:11:0x00be, B:13:0x00c9, B:14:0x00ce, B:16:0x00e8, B:9:0x00ac, B:26:0x0096, B:21:0x0074, B:23:0x0086), top: B:2:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private a e(Cursor cursor, Map<String, Integer> map) {
        MessageFragment messageFragment;
        try {
            if (d(cursor)) {
                String string = cursor.getString(map.get("_id").intValue());
                int i = cursor.getInt(map.get("position").intValue());
                int i2 = cursor.getInt(map.get("frag_type").intValue());
                String string2 = cursor.getString(map.get("content").intValue());
                String string3 = cursor.getString(map.get(FirebaseAnalytics.Param.CONTENT_TYPE).intValue());
                String string4 = cursor.getString(map.get("extras_json").intValue());
                FragmentType fromInt = FragmentType.fromInt(i2);
                if (fromInt != null) {
                    if (fromInt == FragmentType.TEMPLATE) {
                        try {
                            TemplateType templateType = TemplateType.get(new JSONObject(string4).getString("templateType"));
                            if (templateType != null) {
                                messageFragment = (MessageFragment) ab.in().fromJson(string4, templateType.getClz());
                            }
                        } catch (Exception e) {
                            ai.e("FRESHCHAT", "Failed to parse TemplateFragment. " + e.toString());
                        }
                    } else {
                        messageFragment = (MessageFragment) ab.in().fromJson(string4, fromInt.getClz());
                    }
                    if (messageFragment == null) {
                        JSONObject jSONObject = new JSONObject();
                        if (as.a(string4)) {
                            jSONObject = new JSONObject(string4);
                        }
                        jSONObject.put("content", string2);
                        jSONObject.put("contentType", string3);
                        UnknownFragment unknownFragment = new UnknownFragment(i2);
                        UnknownFragment unknownFragment2 = unknownFragment;
                        unknownFragment.setRawJsonOfUnsupportedType(jSONObject.toString());
                        messageFragment = unknownFragment;
                    }
                    if (messageFragment != null) {
                        messageFragment.setContent(string2).setContentType(string3);
                        return new a(messageFragment, string, i);
                    }
                }
                messageFragment = null;
                if (messageFragment == null) {
                }
                if (messageFragment != null) {
                }
            }
        } catch (Exception e2) {
            com.freshchat.consumer.sdk.j.q.a(e2);
        }
        return null;
    }

    public List<MessageFragment> W(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("fragments", eh, "_id = ?", new String[]{str}, null, null, "position");
                if (b(cursor)) {
                    Map<String, Integer> a2 = a(cursor);
                    do {
                        a e = e(cursor, a2);
                        if (e != null) {
                            arrayList.add(e.ei);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (Exception e2) {
                com.freshchat.consumer.sdk.j.q.a(e2);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public List<Boolean> a(SQLiteDatabase sQLiteDatabase, List<MessageFragment> list, String str, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            int b = com.freshchat.consumer.sdk.j.k.b(list);
            for (int i2 = 0; i2 < b; i2++) {
                try {
                    arrayList.add(Boolean.valueOf(a(sQLiteDatabase, list.get(i2), str, i2, i)));
                } catch (Exception e) {
                    arrayList.add(false);
                    com.freshchat.consumer.sdk.j.q.a(e);
                    throw e;
                }
            }
        } catch (Exception e2) {
            com.freshchat.consumer.sdk.j.q.a(e2);
        }
        return arrayList;
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("position", Integer.valueOf(cursor.getColumnIndex("position")));
            hashMap.put("frag_type", Integer.valueOf(cursor.getColumnIndex("frag_type")));
            hashMap.put(FirebaseAnalytics.Param.CONTENT_TYPE, Integer.valueOf(cursor.getColumnIndex(FirebaseAnalytics.Param.CONTENT_TYPE)));
            hashMap.put("content", Integer.valueOf(cursor.getColumnIndex("content")));
            hashMap.put("extras_json", Integer.valueOf(cursor.getColumnIndex("extras_json")));
            hashMap.put("uploaded", Integer.valueOf(cursor.getColumnIndex("uploaded")));
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.query("fragments", eh, "extras_json LIKE ?", new String[]{"%rawJsonOfUnsupportedType%"}, null, null, null);
                if (b(cursor)) {
                    Map<String, Integer> a2 = a(cursor);
                    Integer num = a2.get("extras_json");
                    if (num == null) {
                        return;
                    }
                    Integer num2 = a2.get("uploaded");
                    if (num2 == null) {
                        return;
                    }
                    do {
                        String string = cursor.getString(num.intValue());
                        if (!as.isEmpty(string) && string.contains("rawJsonOfUnsupportedType")) {
                            try {
                                a e = e(cursor, a2);
                                if (e != null && (e.ei instanceof UnknownFragment)) {
                                    ((UnknownFragment) e.ei).setRawJsonOfUnsupportedType(new JSONObject(((UnknownFragment) e.ei).getRawJsonOfUnsupportedType()).getString("rawJsonOfUnsupportedType"));
                                    a(sQLiteDatabase, e.ei, e.ej, e.position, cursor.getInt(num2.intValue()));
                                }
                            } catch (Exception e2) {
                                com.freshchat.consumer.sdk.j.q.a(e2);
                            }
                        }
                    } while (cursor.moveToNext());
                }
            } finally {
                c(cursor);
            }
        } catch (Exception e3) {
            com.freshchat.consumer.sdk.j.q.a(e3);
        }
    }

    public boolean a(SQLiteDatabase sQLiteDatabase, MessageFragment messageFragment, String str, int i, int i2) {
        try {
            return sQLiteDatabase.replace("fragments", null, c(messageFragment, str, i, i2)) != -1;
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
            return false;
        }
    }

    public boolean b(MessageFragment messageFragment, String str, int i, int i2) {
        try {
            cs().update("fragments", c(messageFragment, str, i, i2), "_id=? AND position=?", new String[]{str, String.valueOf(i)});
            return true;
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
            return false;
        }
    }

    public Map<String, List<MessageFragment>> h(long j) {
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().rawQuery("SELECT fragments.* FROM fragments JOIN message ON message._id = fragments._id WHERE display!=-1 AND channel_id=? ORDER BY _id,position", new String[]{Long.toString(j)});
                if (b(cursor)) {
                    Map<String, Integer> a2 = a(cursor);
                    do {
                        a e = e(cursor, a2);
                        if (e != null) {
                            if (!hashMap.containsKey(e.ej)) {
                                hashMap.put(e.ej, new ArrayList());
                            }
                            List list = (List) hashMap.get(e.ej);
                            list.add(e.position, e.ei);
                            hashMap.put(e.ej, list);
                        }
                    } while (cursor.moveToNext());
                }
            } catch (Exception e2) {
                com.freshchat.consumer.sdk.j.q.a(e2);
            }
            return hashMap;
        } finally {
            c(cursor);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r8 < r5) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String z(long j) {
        String str;
        Cursor rawQuery;
        ?? r2 = 0;
        r2 = null;
        r2 = null;
        String str2 = null;
        Cursor cursor = null;
        try {
            try {
                rawQuery = cs().rawQuery("SELECT fragments.* FROM fragments JOIN message ON message._id = fragments._id WHERE display!=-1 AND frag_type=" + FragmentType.CALENDAR_EVENT.asInt() + " AND channel_id=? ORDER BY _id,position", new String[]{Long.toString(j)});
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            str = null;
        }
        try {
            if (b(rawQuery)) {
                Map<String, Integer> a2 = a(rawQuery);
                long fP = com.freshchat.consumer.sdk.j.n.fP();
                long j2 = 0;
                do {
                    a e2 = e(rawQuery, a2);
                    str2 = str2;
                    if (e2 != null) {
                        if (e2.ei instanceof CalendarEventFragment) {
                            CalendarEventFragment calendarEventFragment = (CalendarEventFragment) e2.ei;
                            if (cm.a(calendarEventFragment)) {
                                long startMillis = calendarEventFragment.getStartMillis();
                                str2 = str2;
                                if (startMillis > 0) {
                                    if (startMillis < fP) {
                                        str2 = str2;
                                    } else {
                                        if (j2 != 0) {
                                            str2 = str2;
                                        }
                                        j2 = startMillis;
                                        str2 = e2.ej;
                                    }
                                }
                            } else {
                                str2 = str2;
                            }
                        } else {
                            str2 = str2;
                        }
                    }
                } while (rawQuery.moveToNext());
            }
            c(rawQuery);
            r2 = str2;
        } catch (Exception e3) {
            e = e3;
            String str3 = str2;
            cursor = rawQuery;
            str = str3;
            com.freshchat.consumer.sdk.j.q.a(e);
            c(cursor);
            r2 = str;
            return r2;
        } catch (Throwable th2) {
            th = th2;
            r2 = rawQuery;
            c(r2);
            throw th;
        }
        return r2;
    }
}
