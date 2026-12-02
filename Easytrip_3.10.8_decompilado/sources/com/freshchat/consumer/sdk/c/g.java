package com.freshchat.consumer.sdk.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.freshchat.consumer.sdk.beans.Channel;
import com.freshchat.consumer.sdk.beans.Csat;
import com.freshchat.consumer.sdk.beans.Message;
import com.freshchat.consumer.sdk.beans.MessageInternalMeta;
import com.freshchat.consumer.sdk.beans.config.RemoteConfig;
import com.freshchat.consumer.sdk.beans.fragment.MessageFragment;
import com.freshchat.consumer.sdk.j.ab;
import com.freshchat.consumer.sdk.j.ad;
import com.freshchat.consumer.sdk.j.ai;
import com.freshchat.consumer.sdk.j.aj;
import com.freshchat.consumer.sdk.j.ap;
import com.freshchat.consumer.sdk.j.as;
import com.freshchat.consumer.sdk.j.au;
import com.freshchat.consumer.sdk.j.bc;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class g extends b {
    public static final String TAG = "com.freshchat.consumer.sdk.c.g";
    private static final String[] el = new com.freshchat.consumer.sdk.c.a.j().cR();
    public static final String kP = "SELECT CONV._id, CONV.channel_id,initiated_time FROM conversations AS CONV  JOIN custsat AS CSAT  ON (CONV._id=CSAT.conv_id AND CSAT._status=" + Csat.CSatStatus.NOT_RATED.asInt() + ")";
    private Context context;
    private f ek;

    public g(Context context) {
        super(context);
        this.context = context.getApplicationContext();
    }

    private void a(Cursor cursor, List<Message> list) {
        if (b(cursor)) {
            Map<String, Integer> a = a(cursor);
            do {
                Message f = f(cursor, a);
                if (f != null) {
                    f.setMessageFragments(cy().W(f.getAlias()));
                    list.add(f);
                }
            } while (cursor.moveToNext());
        }
    }

    private static ContentValues c(Message message) {
        if (message.getAlias() == null) {
            message.setAlias(String.valueOf(System.nanoTime()));
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("created_at", Long.valueOf(message.getCreatedMillis()));
        contentValues.put("_id", message.getAlias());
        contentValues.put("channel_id", Long.valueOf(message.getChannelId()));
        contentValues.put("message_type", Integer.valueOf(message.getMessageType()));
        contentValues.put("marketing_id", Long.valueOf(message.getMarketingId()));
        contentValues.put("conv_id", Long.valueOf(message.getConversationId()));
        contentValues.put("read", Integer.valueOf(message.isRead() ? 1 : 0));
        contentValues.put("user_id", message.getMessageUserAlias());
        contentValues.put("user_type", Integer.valueOf(message.getMessageUserType()));
        contentValues.put("uploaded", Integer.valueOf(message.getUploadState() != 1 ? 0 : 1));
        contentValues.put("should_translate", Integer.valueOf(message.getShouldTranslate()));
        contentValues.put("flow_step_id", message.getFlowStepId());
        contentValues.put("user_name", message.getMessageUserName());
        contentValues.put("user_profile_pic", message.getMessageUserProfilePic());
        contentValues.put("should_delete", (Integer) 0);
        String str = "[]";
        try {
            List<MessageFragment> replyFragments = message.getReplyFragments();
            if (com.freshchat.consumer.sdk.j.k.a(replyFragments)) {
                str = ab.in().toJson(replyFragments, new l().getType());
            }
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
        }
        contentValues.put("reply_fragments", str);
        String str2 = "{}";
        try {
            if (message.getInternalMeta() != null) {
                str2 = ab.in().toJson(message.getInternalMeta());
            }
        } catch (Exception e2) {
            com.freshchat.consumer.sdk.j.q.a(e2);
        }
        contentValues.put("internal_meta", str2);
        contentValues.put("responded", Integer.valueOf(message.isResponded() ? 1 : 0));
        try {
            JSONObject jSONObject = new JSONObject();
            if (message.getId() > 0) {
                jSONObject.put("id", message.getId());
            }
            if (message.getReplyTo() != null) {
                jSONObject.put("replyTo", new JSONObject(ab.in().toJson(message.getReplyTo())));
            }
            contentValues.put("extras_json", jSONObject.toString());
        } catch (Exception e3) {
            com.freshchat.consumer.sdk.j.q.a(e3);
        }
        return contentValues;
    }

    private Set<String> cA() {
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            try {
                cursor = cB();
                if (b(cursor)) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    do {
                        hashSet.add(cursor.getString(columnIndex));
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return hashSet;
        } finally {
            c(cursor);
        }
    }

    private Cursor cB() {
        return cs().query("message", el, null, null, null, null, "created_at");
    }

    private List<Long> cG() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().rawQuery(kP, null);
                RemoteConfig bD = ap.bD(this.context);
                if (cursor.moveToFirst()) {
                    int columnIndex = cursor.getColumnIndex("CONV.channel_id");
                    int columnIndex2 = cursor.getColumnIndex("initiated_time");
                    do {
                        if (!(au.a(bD) ? au.a(bD, cursor.getLong(columnIndex2)) : false)) {
                            arrayList.add(Long.valueOf(cursor.getLong(columnIndex)));
                        }
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    private f cy() {
        if (this.ek == null) {
            this.ek = new f(this.context);
        }
        return this.ek;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x022a A[Catch: Exception -> 0x0266, TryCatch #1 {Exception -> 0x0266, blocks: (B:25:0x0212, B:27:0x022a, B:29:0x0232, B:31:0x023f, B:32:0x0246, B:34:0x024e), top: B:24:0x0212 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v88, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Message f(Cursor cursor, Map<String, Integer> map) {
        boolean z;
        String str;
        ArrayList arrayList;
        String string;
        String str2;
        MessageInternalMeta messageInternalMeta;
        Message build;
        String string2;
        if (!d(cursor)) {
            return null;
        }
        String string3 = cursor.getString(map.get("_id").intValue());
        long j = cursor.getLong(map.get("channel_id").intValue());
        String string4 = cursor.getString(map.get("conv_id").intValue());
        int i = cursor.getInt(map.get("message_type").intValue());
        long j2 = cursor.getLong(map.get("marketing_id").intValue());
        long j3 = cursor.getLong(map.get("created_at").intValue());
        String string5 = cursor.getString(map.get("user_id").intValue());
        int i2 = cursor.getInt(map.get("user_type").intValue());
        int i3 = cursor.getInt(map.get("uploaded").intValue());
        boolean z2 = cursor.getInt(map.get("read").intValue()) == 1;
        String string6 = cursor.getString(map.get("reply_fragments").intValue());
        boolean z3 = cursor.getInt(map.get("responded").intValue()) == 1;
        int i4 = cursor.getInt(map.get("should_translate").intValue());
        String string7 = cursor.getString(map.get("flow_step_id").intValue());
        String string8 = cursor.getString(map.get("user_name").intValue());
        String string9 = cursor.getString(map.get("user_profile_pic").intValue());
        ArrayList arrayList2 = new ArrayList();
        try {
            if (as.a(string6)) {
                str = string9;
                if (as.p(string6, "[]")) {
                    try {
                        z = z3;
                    } catch (Exception e) {
                        e = e;
                        z = z3;
                    }
                    try {
                        arrayList = (List) ab.in().fromJson(string6, new n(this).getType());
                    } catch (Exception e2) {
                        e = e2;
                        com.freshchat.consumer.sdk.j.q.a(e);
                        arrayList = arrayList2;
                        string = cursor.getString(map.get("internal_meta").intValue());
                        MessageInternalMeta messageInternalMeta2 = new MessageInternalMeta();
                        if (!as.a(string)) {
                        }
                        str2 = "{}";
                        messageInternalMeta = messageInternalMeta2;
                        build = new Message.Builder().alias(string3).createdMillis(j3).channelId(j).messageType(i).marketingId(j2).hostConversationId(Long.parseLong(string4)).messageUserAlias(string5).messageUserType(i2).read(z2).uploadState(i3).replyFragments(arrayList).internalMeta(messageInternalMeta).isResponded(z).setShouldTranslate(i4).setFlowStepId(string7).setMessageUserName(string8).setMessageUserProfilePic(str).build();
                        string2 = cursor.getString(map.get("extras_json").intValue());
                        if (!as.a(string2)) {
                        }
                    }
                    string = cursor.getString(map.get("internal_meta").intValue());
                    MessageInternalMeta messageInternalMeta22 = new MessageInternalMeta();
                    if (!as.a(string) && as.p(string, "{}")) {
                        str2 = "{}";
                        try {
                            messageInternalMeta = (MessageInternalMeta) ab.in().fromJson(string, MessageInternalMeta.class);
                        } catch (Exception e3) {
                            com.freshchat.consumer.sdk.j.q.a(e3);
                        }
                        build = new Message.Builder().alias(string3).createdMillis(j3).channelId(j).messageType(i).marketingId(j2).hostConversationId(Long.parseLong(string4)).messageUserAlias(string5).messageUserType(i2).read(z2).uploadState(i3).replyFragments(arrayList).internalMeta(messageInternalMeta).isResponded(z).setShouldTranslate(i4).setFlowStepId(string7).setMessageUserName(string8).setMessageUserProfilePic(str).build();
                        string2 = cursor.getString(map.get("extras_json").intValue());
                        if (!as.a(string2) && as.p(string2, str2)) {
                            JSONObject jSONObject = new JSONObject(string2);
                            if (jSONObject.has("id")) {
                                build.setId(jSONObject.getLong("id"));
                            }
                            if (!jSONObject.has("replyTo")) {
                                return build;
                            }
                            build.setReplyTo((Message.ReplyTo) ab.in().fromJson(jSONObject.get("replyTo").toString(), Message.ReplyTo.class));
                            return build;
                        }
                    }
                    str2 = "{}";
                    messageInternalMeta = messageInternalMeta22;
                    build = new Message.Builder().alias(string3).createdMillis(j3).channelId(j).messageType(i).marketingId(j2).hostConversationId(Long.parseLong(string4)).messageUserAlias(string5).messageUserType(i2).read(z2).uploadState(i3).replyFragments(arrayList).internalMeta(messageInternalMeta).isResponded(z).setShouldTranslate(i4).setFlowStepId(string7).setMessageUserName(string8).setMessageUserProfilePic(str).build();
                    string2 = cursor.getString(map.get("extras_json").intValue());
                    return !as.a(string2) ? build : build;
                }
                z = z3;
            } else {
                z = z3;
                str = string9;
            }
            string2 = cursor.getString(map.get("extras_json").intValue());
            if (!as.a(string2)) {
            }
        } catch (Exception e4) {
            com.freshchat.consumer.sdk.j.q.a(e4);
            return build;
        }
        arrayList = arrayList2;
        string = cursor.getString(map.get("internal_meta").intValue());
        MessageInternalMeta messageInternalMeta222 = new MessageInternalMeta();
        if (!as.a(string)) {
        }
        str2 = "{}";
        messageInternalMeta = messageInternalMeta222;
        build = new Message.Builder().alias(string3).createdMillis(j3).channelId(j).messageType(i).marketingId(j2).hostConversationId(Long.parseLong(string4)).messageUserAlias(string5).messageUserType(i2).read(z2).uploadState(i3).replyFragments(arrayList).internalMeta(messageInternalMeta).isResponded(z).setShouldTranslate(i4).setFlowStepId(string7).setMessageUserName(string8).setMessageUserProfilePic(str).build();
    }

    private boolean n(long j) {
        boolean z = false;
        if (j <= 0) {
            return false;
        }
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", new String[]{"created_at"}, "marketing_id =0  AND uploaded=1 AND user_type=0 AND channel_id = ?", new String[]{Long.toString(j)}, null, null, null);
                if (b(cursor)) {
                    if (cursor.getCount() > 0) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return z;
        } finally {
            c(cursor);
        }
    }

    private long o(long j) {
        long j2 = 0;
        if (j <= 0) {
            return 0L;
        }
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", new String[]{"created_at"}, "marketing_id =0 AND channel_id = ?", new String[]{Long.toString(j)}, null, null, "created_at DESC ", "1");
                if (b(cursor)) {
                    j2 = cursor.getLong(0);
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return j2;
        } finally {
            c(cursor);
        }
    }

    public List<Message> A(long j) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", el, "message_type IN (" + Message.MessageType.MESSAGE_TYPE_CALENDER_INVITE_SENT_BY_AGENT.getIntValue() + ") AND responded!=1 AND channel_id=?", new String[]{Long.toString(j)}, null, null, null);
                a(cursor, arrayList);
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public Message B(long j) {
        String z = cy().z(j);
        if (as.isEmpty(z)) {
            return null;
        }
        return X(z);
    }

    public boolean E(long j) {
        Cursor cursor = null;
        try {
            cursor = cs().query("message", el, "display!=-1 AND uploaded=0 AND user_type=0 AND channel_id=" + j, null, null, null, null);
            return cursor.getCount() > 0;
        } catch (Exception e) {
            com.freshchat.consumer.sdk.j.q.a(e);
            return false;
        } finally {
            c(cursor);
        }
    }

    public void F(long j) {
        try {
            cs().delete("message", "channel_id=" + j + " AND should_delete=1", new String[0]);
        } catch (Exception e) {
            ai.e("FRESHCHAT", "Failed to delete marked messages. " + e.toString());
        }
    }

    public void J(List<String> list) {
        if (com.freshchat.consumer.sdk.j.k.isEmpty(list)) {
            return;
        }
        cs().beginTransaction();
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("should_delete", (Integer) 1);
                cs().update("message", contentValues, "_id IN (" + as.a("?", LogWriteConstants.SPLIT, com.freshchat.consumer.sdk.j.k.b(list)) + ")", (String[]) list.toArray(new String[0]));
                cs().setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        } finally {
            cs().endTransaction();
        }
    }

    public Message X(String str) {
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            cursor = cs().query("message", el, "_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    int count = cursor.getCount();
                    String str2 = TAG;
                    ai.d(str2, "Message by alias " + str + " count " + count);
                    if (b(cursor)) {
                        Message f = f(cursor, a(cursor));
                        if (f != null) {
                            f.setMessageFragments(cy().W(f.getAlias()));
                        }
                        ai.d(str2, "Message by alias " + str + " message " + f);
                        c(cursor);
                        return f;
                    }
                } catch (Exception e) {
                    e = e;
                    com.freshchat.consumer.sdk.j.q.a(e);
                    c(cursor);
                    return null;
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
        return null;
    }

    public List<Boolean> a(List<Message> list, long j) {
        String alias;
        long marketingId;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        Set<String> cA = cA();
        Set<Long> cz = cz();
        try {
            try {
                cs().beginTransaction();
                for (Message message : list) {
                    try {
                        alias = message.getAlias();
                        marketingId = message.getMarketingId();
                    } catch (Exception e) {
                        arrayList.add(false);
                        com.freshchat.consumer.sdk.j.q.a(e);
                    }
                    if (cA.contains(alias)) {
                        str = TAG;
                        str2 = "Ignoring duplicate message " + alias;
                    } else if (marketingId <= 0 || !cz.contains(Long.valueOf(marketingId))) {
                        message.setChannelId(j);
                        arrayList.add(Boolean.valueOf(a(cs(), message)));
                    } else {
                        str = TAG;
                        str2 = "Ignoring duplicate marketing message " + marketingId;
                    }
                    ai.d(str, str2);
                }
                cs().setTransactionSuccessful();
            } catch (Exception e2) {
                com.freshchat.consumer.sdk.j.q.a(e2);
            }
            return arrayList;
        } finally {
            cs().endTransaction();
        }
    }

    @Override // com.freshchat.consumer.sdk.c.b
    protected Map<String, Integer> a(Cursor cursor) {
        HashMap hashMap = new HashMap();
        if (d(cursor)) {
            hashMap.put("conv_id", Integer.valueOf(cursor.getColumnIndex("conv_id")));
            hashMap.put("channel_id", Integer.valueOf(cursor.getColumnIndex("channel_id")));
            hashMap.put("_id", Integer.valueOf(cursor.getColumnIndex("_id")));
            hashMap.put("marketing_id", Integer.valueOf(cursor.getColumnIndex("marketing_id")));
            hashMap.put("message_type", Integer.valueOf(cursor.getColumnIndex("message_type")));
            hashMap.put("user_id", Integer.valueOf(cursor.getColumnIndex("user_id")));
            hashMap.put("user_type", Integer.valueOf(cursor.getColumnIndex("user_type")));
            hashMap.put("created_at", Integer.valueOf(cursor.getColumnIndex("created_at")));
            hashMap.put("read", Integer.valueOf(cursor.getColumnIndex("read")));
            hashMap.put("uploaded", Integer.valueOf(cursor.getColumnIndex("uploaded")));
            hashMap.put("reply_fragments", Integer.valueOf(cursor.getColumnIndex("reply_fragments")));
            hashMap.put("internal_meta", Integer.valueOf(cursor.getColumnIndex("internal_meta")));
            hashMap.put("extras_json", Integer.valueOf(cursor.getColumnIndex("extras_json")));
            hashMap.put("responded", Integer.valueOf(cursor.getColumnIndex("responded")));
            hashMap.put("should_translate", Integer.valueOf(cursor.getColumnIndex("should_translate")));
            hashMap.put("flow_step_id", Integer.valueOf(cursor.getColumnIndex("flow_step_id")));
            hashMap.put("user_name", Integer.valueOf(cursor.getColumnIndex("user_name")));
            hashMap.put("user_profile_pic", Integer.valueOf(cursor.getColumnIndex("user_profile_pic")));
            hashMap.put("should_delete", Integer.valueOf(cursor.getColumnIndex("should_delete")));
        }
        return hashMap;
    }

    public boolean a(long j, long j2) {
        long o = o(j);
        return n(j) && ((o > 0L ? 1 : (o == 0L ? 0 : -1)) > 0 && ((System.currentTimeMillis() - o) > j2 ? 1 : ((System.currentTimeMillis() - o) == j2 ? 0 : -1)) < 0);
    }

    public boolean a(SQLiteDatabase sQLiteDatabase, Message message) {
        return a(sQLiteDatabase, message, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r9 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        r7.endTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007d, code lost:
    
        if (r9 == false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(SQLiteDatabase sQLiteDatabase, Message message, boolean z) {
        boolean z2 = false;
        try {
            try {
                if (message.isUserMessage() && !message.isUploaded()) {
                    bc.e(this.context, message);
                }
                if (!message.isUserMessage() && aj.D(message)) {
                    return false;
                }
                if (z) {
                    sQLiteDatabase.beginTransaction();
                }
                ContentValues c = c(message);
                if (!cy().a(sQLiteDatabase, message.getMessageFragments(), message.getAlias(), message.getUploadState()).contains(false)) {
                    long replace = sQLiteDatabase.replace("message", null, c);
                    ai.d(TAG, "Inserted message into DB with ID " + replace);
                    if (replace != -1) {
                        z2 = true;
                        if (z) {
                            sQLiteDatabase.setTransactionSuccessful();
                        }
                    }
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
        } finally {
            if (z) {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.rawQuery("SELECT _id FROM message EXCEPT SELECT DISTINCT fragments._id FROM fragments", null);
                ArrayList arrayList = new ArrayList();
                if (b(cursor) && d(cursor)) {
                    int columnIndex = cursor.getColumnIndex("_id");
                    do {
                        arrayList.add(cursor.getString(columnIndex));
                    } while (cursor.moveToNext());
                }
                if (com.freshchat.consumer.sdk.j.k.a(arrayList)) {
                    sQLiteDatabase.delete("message", "_id IN (" + as.a("?", LogWriteConstants.SPLIT, com.freshchat.consumer.sdk.j.k.b(arrayList)) + ")", (String[]) arrayList.toArray(new String[0]));
                }
                ad.a(cursor);
            } catch (Exception e) {
                ai.e("FRESHCHAT", "Failed to clean up empty messages. " + e.toString());
                ad.a(cursor);
            }
        } catch (Throwable th) {
            ad.a(cursor);
            throw th;
        }
    }

    public boolean b(Message message) {
        return a(cs(), message, true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (b(r1) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
    
        r5 = new org.json.JSONArray(r1.getString(r3.intValue()));
        r4 = r5.length();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r6 >= r4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        r7 = (org.json.JSONObject) r5.get(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r7.has("rawJsonOfUnsupportedType") != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        r5.put(r6, new org.json.JSONObject(r7.getString("rawJsonOfUnsupportedType")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        r4 = f(r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (r4 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006e, code lost:
    
        r4.setReplyFragments((java.util.List) com.freshchat.consumer.sdk.j.ab.io().fromJson(r5.toString(), new com.freshchat.consumer.sdk.c.o(r10).getType()));
        a(r11, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008d, code lost:
    
        com.freshchat.consumer.sdk.j.q.a(r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(SQLiteDatabase sQLiteDatabase) {
        Cursor cursor = null;
        try {
            try {
                cursor = sQLiteDatabase.query("message", el, "reply_fragments LIKE ?", new String[]{"%rawJsonOfUnsupportedType%"}, null, null, null);
                if (cursor == null) {
                    return;
                }
                Map<String, Integer> a = a(cursor);
                Integer num = a.get("reply_fragments");
                if (num == null) {
                    return;
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            if (!cursor.moveToNext()) {
            }
        } finally {
            c((Cursor) null);
        }
    }

    public List<Message> cC() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", el, "display!=-1 AND uploaded=0 AND user_type=0", null, null, null, null);
                if (b(cursor)) {
                    Map<String, Integer> a = a(cursor);
                    do {
                        Message f = f(cursor, a);
                        f.setMessageFragments(cy().W(f.getAlias()));
                        arrayList.add(f);
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    public long cD() {
        long j = 0;
        Cursor cursor = null;
        try {
            try {
                cursor = cs().rawQuery("SELECT MAX(created_at) as MAX_TIME FROM message WHERE user_type !=? ", new String[]{String.valueOf(0)});
                if (cursor.moveToNext()) {
                    j = cursor.getLong(0);
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return j;
        } finally {
            c(cursor);
        }
    }

    public Map<Long, Integer> cF() {
        HashMap hashMap = new HashMap();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", new String[]{"channel_id", "COUNT(1)"}, "display!=-1 AND read=0", null, "channel_id", null, null);
                while (cursor.moveToNext()) {
                    hashMap.put(Long.valueOf(cursor.getLong(0)), Integer.valueOf(cursor.getInt(1)));
                }
                for (Long l : cG()) {
                    l.longValue();
                    hashMap.put(l, hashMap.containsKey(l) ? Integer.valueOf(((Integer) hashMap.get(l)).intValue() + 1) : 1);
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return hashMap;
        } finally {
            c(cursor);
        }
    }

    public Set<Long> cz() {
        HashSet hashSet = new HashSet();
        Cursor cursor = null;
        try {
            try {
                cursor = cB();
                if (b(cursor)) {
                    int columnIndex = cursor.getColumnIndex("marketing_id");
                    do {
                        hashSet.add(Long.valueOf(cursor.getLong(columnIndex)));
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            c(cursor);
            ai.d(TAG, "Returning marketing IDs of size " + hashSet.size());
            return hashSet;
        } catch (Throwable th) {
            c(cursor);
            throw th;
        }
    }

    public int gr() {
        int i;
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", new String[]{"_id"}, "user_type!= 0", null, null, null, null);
                i = cursor.getCount();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
                c(cursor);
                i = 0;
            }
            return i;
        } finally {
            c(cursor);
        }
    }

    public Set<Long> i(long j) {
        HashSet hashSet = new HashSet();
        if (j <= 0) {
            return hashSet;
        }
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query("message", new String[]{"marketing_id"}, "marketing_id > 0 AND read=0 AND channel_id = ?", new String[]{Long.toString(j)}, null, null, null);
                if (b(cursor)) {
                    int columnIndex = cursor.getColumnIndex("marketing_id");
                    do {
                        hashSet.add(Long.valueOf(cursor.getLong(columnIndex)));
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return hashSet;
        } finally {
            c(cursor);
        }
    }

    public boolean j(long j) {
        Cursor cursor = null;
        boolean z = false;
        try {
            try {
                cursor = cs().query("message", el, "marketing_id=?", new String[]{String.valueOf(j)}, null, null, null);
                int count = cursor.getCount();
                ai.d(TAG, "Message by marketing ID " + j);
                if (count > 0) {
                    z = true;
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return z;
        } finally {
            c(cursor);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0024, code lost:
    
        if (r2.moveToFirst() != false) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0026, code lost:
    
        r1.add(r2.getString(r2.getColumnIndex("user_id")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0035, code lost:
    
        if (r2.moveToNext() != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<String> jN() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = cs().query(true, "message", new String[]{"user_id"}, "uploaded=1 AND user_type=0", null, null, null, null, null);
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
                return arrayList;
            }
        } finally {
            c(cursor);
        }
    }

    public List<Message> k(long j) {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                Map<String, List<MessageFragment>> h = cy().h(j);
                cursor = cs().query("message", el, "display!=-1 AND channel_id=?", new String[]{Long.toString(j)}, null, null, "created_at");
                if (b(cursor)) {
                    Map<String, Integer> a = a(cursor);
                    do {
                        Message f = f(cursor, a);
                        f.setMessageFragments(h.get(f.getAlias()));
                        arrayList.add(f);
                    } while (cursor.moveToNext());
                }
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return arrayList;
        } finally {
            c(cursor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.freshchat.consumer.sdk.beans.Message] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public Message l(long j) {
        Message message;
        Cursor query;
        ?? r0 = 0;
        Message message2 = null;
        Message message3 = null;
        Cursor cursor = null;
        try {
            try {
                query = cs().query("message", el, "channel_id=? AND display != -1", new String[]{Long.toString(j)}, null, null, "created_at DESC", "1");
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            message = null;
        }
        try {
            if (b(query)) {
                message3 = f(query, a(query));
                message3.setMessageFragments(cy().W(message3.getAlias()));
                message2 = message3;
            }
            c(query);
            r0 = message2;
        } catch (Exception e2) {
            e = e2;
            Message message4 = message3;
            cursor = query;
            message = message4;
            com.freshchat.consumer.sdk.j.q.a(e);
            c(cursor);
            r0 = message;
            return r0;
        } catch (Throwable th2) {
            th = th2;
            r0 = query;
            c((Cursor) r0);
            throw th;
        }
        return r0;
    }

    public int m(long j) {
        cs().beginTransaction();
        int i = 0;
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("read", (Integer) 1);
                i = cs().update("message", contentValues, "read=0 AND channel_id=?", new String[]{Long.toString(j)});
                cs().setTransactionSuccessful();
            } catch (Exception e) {
                com.freshchat.consumer.sdk.j.q.a(e);
            }
            return i;
        } finally {
            cs().endTransaction();
        }
    }

    public boolean p(long j) {
        Iterator<Channel> it = new c(this.context).cv().iterator();
        while (it.hasNext()) {
            if (a(it.next().getId(), j)) {
                return true;
            }
        }
        return false;
    }
}
