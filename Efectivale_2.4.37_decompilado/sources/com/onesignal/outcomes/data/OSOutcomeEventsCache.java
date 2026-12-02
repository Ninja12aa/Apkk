package com.onesignal.outcomes.data;

import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.WorkerThread;
import com.onesignal.OSLogger;
import com.onesignal.OSSharedPreferences;
import com.onesignal.OneSignalDb;
import com.onesignal.influence.domain.OSInfluence;
import com.onesignal.influence.domain.OSInfluenceChannel;
import com.onesignal.influence.domain.OSInfluenceType;
import com.onesignal.outcomes.OSOutcomeConstants;
import com.onesignal.outcomes.domain.OSCachedUniqueOutcome;
import com.onesignal.outcomes.domain.OSOutcomeEventParams;
import com.onesignal.outcomes.domain.OSOutcomeSource;
import com.onesignal.outcomes.domain.OSOutcomeSourceBody;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class OSOutcomeEventsCache {
    private final OneSignalDb dbHelper;
    private final OSLogger logger;
    private final OSSharedPreferences preferences;

    @Metadata
    /* loaded from: classes.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OSInfluenceType.values().length];
            $EnumSwitchMapping$0 = iArr;
            OSInfluenceType oSInfluenceType = OSInfluenceType.DIRECT;
            iArr[oSInfluenceType.ordinal()] = 1;
            OSInfluenceType oSInfluenceType2 = OSInfluenceType.INDIRECT;
            iArr[oSInfluenceType2.ordinal()] = 2;
            int[] iArr2 = new int[OSInfluenceType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[oSInfluenceType.ordinal()] = 1;
            iArr2[oSInfluenceType2.ordinal()] = 2;
        }
    }

    public OSOutcomeEventsCache(@NotNull OSLogger oSLogger, @NotNull OneSignalDb oneSignalDb, @NotNull OSSharedPreferences oSSharedPreferences) {
        h.f(oSLogger, "logger");
        h.f(oneSignalDb, "dbHelper");
        h.f(oSSharedPreferences, "preferences");
        this.logger = oSLogger;
        this.dbHelper = oneSignalDb;
        this.preferences = oSSharedPreferences;
    }

    private final void addIdToListFromChannel(List<OSCachedUniqueOutcome> list, JSONArray jSONArray, OSInfluenceChannel oSInfluenceChannel) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i6 = 0; i6 < length; i6++) {
                try {
                    String string = jSONArray.getString(i6);
                    h.e(string, "influenceId");
                    list.add(new OSCachedUniqueOutcome(string, oSInfluenceChannel));
                } catch (JSONException e6) {
                    e6.printStackTrace();
                }
            }
        }
    }

    private final void addIdsToListFromSource(List<OSCachedUniqueOutcome> list, OSOutcomeSourceBody oSOutcomeSourceBody) {
        if (oSOutcomeSourceBody != null) {
            JSONArray inAppMessagesIds = oSOutcomeSourceBody.getInAppMessagesIds();
            JSONArray notificationIds = oSOutcomeSourceBody.getNotificationIds();
            addIdToListFromChannel(list, inAppMessagesIds, OSInfluenceChannel.IAM);
            addIdToListFromChannel(list, notificationIds, OSInfluenceChannel.NOTIFICATION);
        }
    }

    private final OSOutcomeSource getIAMInfluenceSource(OSInfluenceType oSInfluenceType, OSOutcomeSourceBody oSOutcomeSourceBody, OSOutcomeSourceBody oSOutcomeSourceBody2, String str, OSOutcomeSource oSOutcomeSource) {
        OSOutcomeSource directBody;
        OSOutcomeSource indirectBody;
        int i6 = WhenMappings.$EnumSwitchMapping$1[oSInfluenceType.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                return oSOutcomeSource;
            }
            oSOutcomeSourceBody2.setInAppMessagesIds(new JSONArray(str));
            if (oSOutcomeSource != null && (indirectBody = oSOutcomeSource.setIndirectBody(oSOutcomeSourceBody2)) != null) {
                return indirectBody;
            }
            return new OSOutcomeSource(null, oSOutcomeSourceBody2);
        }
        oSOutcomeSourceBody.setInAppMessagesIds(new JSONArray(str));
        if (oSOutcomeSource != null && (directBody = oSOutcomeSource.setDirectBody(oSOutcomeSourceBody)) != null) {
            return directBody;
        }
        return new OSOutcomeSource(oSOutcomeSourceBody, null);
    }

    private final OSOutcomeSource getNotificationInfluenceSource(OSInfluenceType oSInfluenceType, OSOutcomeSourceBody oSOutcomeSourceBody, OSOutcomeSourceBody oSOutcomeSourceBody2, String str) {
        int i6 = WhenMappings.$EnumSwitchMapping$0[oSInfluenceType.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                return null;
            }
            oSOutcomeSourceBody2.setNotificationIds(new JSONArray(str));
            return new OSOutcomeSource(null, oSOutcomeSourceBody2);
        }
        oSOutcomeSourceBody.setNotificationIds(new JSONArray(str));
        return new OSOutcomeSource(oSOutcomeSourceBody, null);
    }

    @WorkerThread
    public final synchronized void cleanCachedUniqueOutcomeEventNotifications(@NotNull String str, @NotNull String str2) {
        h.f(str, "notificationTableName");
        h.f(str2, "notificationIdColumnName");
        StringBuilder sb = new StringBuilder();
        sb.append("NOT EXISTS(SELECT NULL FROM ");
        sb.append(str);
        sb.append(" n ");
        sb.append("WHERE");
        sb.append(" n.");
        sb.append(str2);
        sb.append(" = ");
        sb.append("channel_influence_id");
        sb.append(" AND ");
        sb.append("channel_type");
        sb.append(" = \"");
        String oSInfluenceChannel = OSInfluenceChannel.NOTIFICATION.toString();
        Locale locale = Locale.ROOT;
        h.e(locale, "Locale.ROOT");
        if (oSInfluenceChannel != null) {
            String lowerCase = oSInfluenceChannel.toLowerCase(locale);
            h.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            sb.append(lowerCase);
            sb.append("\")");
            this.dbHelper.delete("cached_unique_outcome", sb.toString(), null);
        } else {
            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
        }
    }

    @WorkerThread
    public final synchronized void deleteOldOutcomeEvent(@NotNull OSOutcomeEventParams oSOutcomeEventParams) {
        h.f(oSOutcomeEventParams, "event");
        this.dbHelper.delete("outcome", "timestamp = ?", new String[]{String.valueOf(oSOutcomeEventParams.getTimestamp())});
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r9.moveToFirst() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r0 = r9.getString(r9.getColumnIndex(com.onesignal.outcomes.data.OutcomeEventsTable.COLUMN_NAME_NOTIFICATION_INFLUENCE_TYPE));
        r2 = com.onesignal.influence.domain.OSInfluenceType.Companion;
        r0 = r2.fromString(r0);
        r2 = r2.fromString(r9.getString(r9.getColumnIndex(com.onesignal.outcomes.data.OutcomeEventsTable.COLUMN_NAME_IAM_INFLUENCE_TYPE)));
        r3 = r9.getString(r9.getColumnIndex("notification_ids"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r3 == null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        r4 = r9.getString(r9.getColumnIndex(com.onesignal.outcomes.data.OutcomeEventsTable.COLUMN_NAME_IAM_IDS));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r4 == null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        r11 = r9.getString(r9.getColumnIndex("name"));
        r13 = r9.getFloat(r9.getColumnIndex("weight"));
        r14 = r9.getLong(r9.getColumnIndex("timestamp"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007a, code lost:
    
        r4 = new com.onesignal.outcomes.domain.OSOutcomeSourceBody(null, null, 3, null);
        r10 = new com.onesignal.outcomes.domain.OSOutcomeSourceBody(null, null, 3, null);
        r6 = getNotificationInfluenceSource(r0, r4, r10, r3);
        getIAMInfluenceSource(r2, r4, r10, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x008e, code lost:
    
        if (r6 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
    
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
    
        s5.h.e(r11, "name");
        r7.add(new com.onesignal.outcomes.domain.OSOutcomeEventParams(r11, r12, r13, r14));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r6 = new com.onesignal.outcomes.domain.OSOutcomeSource(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a9, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        r17.logger.error("Generating JSONArray from notifications ids outcome:JSON Failed.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0059, code lost:
    
        r4 = okhttp3.internal.url._UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0049, code lost:
    
        r3 = okhttp3.internal.url._UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
     */
    @WorkerThread
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<OSOutcomeEventParams> getAllEventsToSend() {
        ArrayList arrayList;
        Cursor query;
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            query = this.dbHelper.query("outcome", null, null, null, null, null, null);
        } catch (Throwable th) {
            th = th;
        }
        try {
        } catch (Throwable th2) {
            th = th2;
            cursor = query;
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            throw th;
        }
        return arrayList;
        if (!query.moveToNext()) {
            if (!query.isClosed()) {
                query.close();
            }
            return arrayList;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008b, code lost:
    
        if (r4.isClosed() == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x009c, code lost:
    
        if (r4.isClosed() == false) goto L28;
     */
    @WorkerThread
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized List<OSInfluence> getNotCachedUniqueInfluencesForOutcome(@NotNull String str, @NotNull List<OSInfluence> list) {
        ArrayList arrayList;
        h.f(str, "name");
        h.f(list, "influences");
        arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                for (OSInfluence oSInfluence : list) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray ids = oSInfluence.getIds();
                    if (ids != null) {
                        int length = ids.length();
                        for (int i6 = 0; i6 < length; i6++) {
                            String string = ids.getString(i6);
                            cursor = this.dbHelper.query("cached_unique_outcome", new String[0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[]{string, oSInfluence.getInfluenceChannel().toString(), str}, null, null, null, "1");
                            h.e(cursor, "cursor");
                            if (cursor.getCount() == 0) {
                                jSONArray.put(string);
                            }
                        }
                        if (jSONArray.length() > 0) {
                            OSInfluence copy = oSInfluence.copy();
                            copy.setIds(jSONArray);
                            arrayList.add(copy);
                        }
                    }
                }
                if (cursor != null) {
                }
            } catch (Throwable th) {
                if (0 != 0 && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        } catch (JSONException e6) {
            e6.printStackTrace();
            if (cursor != null) {
            }
        }
        return arrayList;
    }

    @Nullable
    public final Set<String> getUnattributedUniqueOutcomeEventsSentByChannel() {
        OSSharedPreferences oSSharedPreferences = this.preferences;
        return oSSharedPreferences.getStringSet(oSSharedPreferences.getPreferencesName(), OSOutcomeConstants.PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT, null);
    }

    public final boolean isOutcomesV2ServiceEnabled() {
        OSSharedPreferences oSSharedPreferences = this.preferences;
        return oSSharedPreferences.getBool(oSSharedPreferences.getPreferencesName(), this.preferences.getOutcomesV2KeyName(), false);
    }

    @WorkerThread
    public final synchronized void saveOutcomeEvent(@NotNull OSOutcomeEventParams oSOutcomeEventParams) {
        OSInfluenceType oSInfluenceType;
        OSOutcomeSourceBody indirectBody;
        OSOutcomeSourceBody directBody;
        OSInfluenceType oSInfluenceType2;
        try {
            h.f(oSOutcomeEventParams, "eventParams");
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            OSInfluenceType oSInfluenceType3 = OSInfluenceType.UNATTRIBUTED;
            OSOutcomeSource outcomeSource = oSOutcomeEventParams.getOutcomeSource();
            if (outcomeSource != null && (directBody = outcomeSource.getDirectBody()) != null) {
                JSONArray notificationIds = directBody.getNotificationIds();
                if (notificationIds != null && notificationIds.length() > 0) {
                    oSInfluenceType2 = OSInfluenceType.DIRECT;
                    jSONArray = notificationIds;
                } else {
                    oSInfluenceType2 = oSInfluenceType3;
                }
                JSONArray inAppMessagesIds = directBody.getInAppMessagesIds();
                if (inAppMessagesIds != null && inAppMessagesIds.length() > 0) {
                    oSInfluenceType3 = OSInfluenceType.DIRECT;
                    jSONArray2 = inAppMessagesIds;
                }
                oSInfluenceType = oSInfluenceType3;
                oSInfluenceType3 = oSInfluenceType2;
            } else {
                oSInfluenceType = oSInfluenceType3;
            }
            OSOutcomeSource outcomeSource2 = oSOutcomeEventParams.getOutcomeSource();
            if (outcomeSource2 != null && (indirectBody = outcomeSource2.getIndirectBody()) != null) {
                JSONArray notificationIds2 = indirectBody.getNotificationIds();
                if (notificationIds2 != null && notificationIds2.length() > 0) {
                    oSInfluenceType3 = OSInfluenceType.INDIRECT;
                    jSONArray = notificationIds2;
                }
                JSONArray inAppMessagesIds2 = indirectBody.getInAppMessagesIds();
                if (inAppMessagesIds2 != null && inAppMessagesIds2.length() > 0) {
                    oSInfluenceType = OSInfluenceType.INDIRECT;
                    jSONArray2 = inAppMessagesIds2;
                }
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("notification_ids", jSONArray.toString());
            contentValues.put(OutcomeEventsTable.COLUMN_NAME_IAM_IDS, jSONArray2.toString());
            String obj = oSInfluenceType3.toString();
            if (obj != null) {
                String lowerCase = obj.toLowerCase();
                h.e(lowerCase, "(this as java.lang.String).toLowerCase()");
                contentValues.put(OutcomeEventsTable.COLUMN_NAME_NOTIFICATION_INFLUENCE_TYPE, lowerCase);
                String obj2 = oSInfluenceType.toString();
                if (obj2 != null) {
                    String lowerCase2 = obj2.toLowerCase();
                    h.e(lowerCase2, "(this as java.lang.String).toLowerCase()");
                    contentValues.put(OutcomeEventsTable.COLUMN_NAME_IAM_INFLUENCE_TYPE, lowerCase2);
                    contentValues.put("name", oSOutcomeEventParams.getOutcomeId());
                    contentValues.put("weight", Float.valueOf(oSOutcomeEventParams.getWeight()));
                    contentValues.put("timestamp", Long.valueOf(oSOutcomeEventParams.getTimestamp()));
                    this.dbHelper.insert("outcome", null, contentValues);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void saveUnattributedUniqueOutcomeEventsSentByChannel(@Nullable Set<String> set) {
        OSSharedPreferences oSSharedPreferences = this.preferences;
        String preferencesName = oSSharedPreferences.getPreferencesName();
        h.c(set);
        oSSharedPreferences.saveStringSet(preferencesName, OSOutcomeConstants.PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT, set);
    }

    @WorkerThread
    public final synchronized void saveUniqueOutcomeEventParams(@NotNull OSOutcomeEventParams oSOutcomeEventParams) {
        OSOutcomeSourceBody oSOutcomeSourceBody;
        OSOutcomeSourceBody oSOutcomeSourceBody2;
        try {
            h.f(oSOutcomeEventParams, "eventParams");
            this.logger.debug("OneSignal saveUniqueOutcomeEventParams: " + oSOutcomeEventParams);
            String outcomeId = oSOutcomeEventParams.getOutcomeId();
            ArrayList arrayList = new ArrayList();
            OSOutcomeSource outcomeSource = oSOutcomeEventParams.getOutcomeSource();
            if (outcomeSource != null) {
                oSOutcomeSourceBody = outcomeSource.getDirectBody();
            } else {
                oSOutcomeSourceBody = null;
            }
            OSOutcomeSource outcomeSource2 = oSOutcomeEventParams.getOutcomeSource();
            if (outcomeSource2 != null) {
                oSOutcomeSourceBody2 = outcomeSource2.getIndirectBody();
            } else {
                oSOutcomeSourceBody2 = null;
            }
            addIdsToListFromSource(arrayList, oSOutcomeSourceBody);
            addIdsToListFromSource(arrayList, oSOutcomeSourceBody2);
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                OSCachedUniqueOutcome oSCachedUniqueOutcome = (OSCachedUniqueOutcome) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("channel_influence_id", oSCachedUniqueOutcome.getInfluenceId());
                contentValues.put("channel_type", oSCachedUniqueOutcome.getChannel().toString());
                contentValues.put("name", outcomeId);
                this.dbHelper.insert("cached_unique_outcome", null, contentValues);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
