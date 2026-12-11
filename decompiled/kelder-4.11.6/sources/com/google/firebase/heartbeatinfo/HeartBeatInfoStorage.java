package com.google.firebase.heartbeatinfo;

import F4.p;
import R4.l;
import X2.AbstractC0335v;
import android.content.Context;
import android.os.Build;
import com.google.firebase.datastorage.JavaDataStorage;
import com.google.firebase.datastorage.JavaDataStorageKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import u.AbstractC1781v;

/* loaded from: classes.dex */
class HeartBeatInfoStorage {
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final JavaDataStorage firebaseDataStore;
    private static final G0.e GLOBAL = AbstractC0335v.b("fire-global");
    private static final G0.e HEART_BEAT_COUNT_TAG = AbstractC0335v.b("fire-count");
    private static final G0.e LAST_STORED_DATE = AbstractC0335v.c("last-used-date");

    public HeartBeatInfoStorage(Context context, String str) {
        this.firebaseDataStore = new JavaDataStorage(context, AbstractC1781v.d(HEARTBEAT_PREFERENCES_NAME, str));
    }

    private synchronized long cleanUpStoredHeartBeats(G0.b bVar) {
        long j;
        try {
            long longValue = ((Long) JavaDataStorageKt.getOrDefault(bVar, HEART_BEAT_COUNT_TAG, 0L)).longValue();
            String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            Set hashSet = new HashSet();
            String str2 = null;
            for (Map.Entry entry : bVar.a().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set<String> set = (Set) entry.getValue();
                    for (String str3 : set) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = ((G0.e) entry.getKey()).f1696a;
                        hashSet = set;
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet2.remove(str2);
            bVar.f(AbstractC0335v.d(str), hashSet2);
            j = longValue - 1;
            bVar.e(HEART_BEAT_COUNT_TAG, Long.valueOf(j));
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    private synchronized String getFormattedDate(long j) {
        Instant instant;
        OffsetDateTime atOffset;
        LocalDateTime localDateTime;
        String format;
        ZoneOffset unused;
        DateTimeFormatter unused2;
        if (Build.VERSION.SDK_INT < 26) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
        }
        instant = new Date(j).toInstant();
        unused = ZoneOffset.UTC;
        atOffset = instant.atOffset(ZoneOffset.UTC);
        localDateTime = atOffset.toLocalDateTime();
        unused2 = DateTimeFormatter.ISO_LOCAL_DATE;
        format = localDateTime.format(DateTimeFormatter.ISO_LOCAL_DATE);
        return format;
    }

    private synchronized G0.e getStoredUserAgentString(G0.b bVar, String str) {
        for (Map.Entry entry : bVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return AbstractC0335v.d(((G0.e) entry.getKey()).f1696a);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p lambda$deleteAllHeartBeats$0(G0.b bVar) {
        long j = 0;
        for (Map.Entry entry : bVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                G0.e eVar = (G0.e) entry.getKey();
                Set set = (Set) entry.getValue();
                String formattedDate = getFormattedDate(System.currentTimeMillis());
                if (set.contains(formattedDate)) {
                    Object[] objArr = {formattedDate};
                    HashSet hashSet = new HashSet(1);
                    Object obj = objArr[0];
                    Objects.requireNonNull(obj);
                    if (!hashSet.add(obj)) {
                        throw new IllegalArgumentException("duplicate element: " + obj);
                    }
                    bVar.e(eVar, Collections.unmodifiableSet(hashSet));
                    j++;
                } else {
                    bVar.d(eVar);
                }
            }
        }
        if (j == 0) {
            bVar.d(HEART_BEAT_COUNT_TAG);
            return null;
        }
        bVar.e(HEART_BEAT_COUNT_TAG, Long.valueOf(j));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ p lambda$postHeartBeatCleanUp$1(String str, G0.b bVar) {
        bVar.e(LAST_STORED_DATE, str);
        removeStoredDate(bVar, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public p lambda$storeHeartBeat$2(String str, String str2, G0.e eVar, G0.b bVar) {
        G0.e eVar2 = LAST_STORED_DATE;
        if (((String) JavaDataStorageKt.getOrDefault(bVar, eVar2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)).equals(str)) {
            G0.e storedUserAgentString = getStoredUserAgentString(bVar, str);
            if (storedUserAgentString == null || storedUserAgentString.f1696a.equals(str2)) {
                return null;
            }
            updateStoredUserAgent(bVar, eVar, str);
            return null;
        }
        G0.e eVar3 = HEART_BEAT_COUNT_TAG;
        long longValue = ((Long) JavaDataStorageKt.getOrDefault(bVar, eVar3, 0L)).longValue();
        if (longValue + 1 == 30) {
            longValue = cleanUpStoredHeartBeats(bVar);
        }
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(bVar, eVar, new HashSet()));
        hashSet.add(str);
        bVar.e(eVar, hashSet);
        bVar.e(eVar3, Long.valueOf(longValue + 1));
        bVar.e(eVar2, str);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p lambda$updateGlobalHeartBeat$3(long j, G0.b bVar) {
        bVar.e(GLOBAL, Long.valueOf(j));
        return null;
    }

    private synchronized void removeStoredDate(G0.b bVar, String str) {
        try {
            G0.e storedUserAgentString = getStoredUserAgentString(bVar, str);
            if (storedUserAgentString == null) {
                return;
            }
            HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(bVar, storedUserAgentString, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                bVar.d(storedUserAgentString);
            } else {
                bVar.getClass();
                bVar.f(storedUserAgentString, hashSet);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void updateStoredUserAgent(G0.b bVar, G0.e eVar, String str) {
        removeStoredDate(bVar, str);
        HashSet hashSet = new HashSet((Collection) JavaDataStorageKt.getOrDefault(bVar, eVar, new HashSet()));
        hashSet.add(str);
        bVar.e(eVar, hashSet);
    }

    public synchronized void deleteAllHeartBeats() {
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.f
            @Override // R4.l
            public final Object invoke(Object obj) {
                p lambda$deleteAllHeartBeats$0;
                lambda$deleteAllHeartBeats$0 = HeartBeatInfoStorage.this.lambda$deleteAllHeartBeats$0((G0.b) obj);
                return lambda$deleteAllHeartBeats$0;
            }
        });
    }

    public synchronized List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            for (Map.Entry<G0.e, Object> entry : this.firebaseDataStore.getAllSync().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(formattedDate);
                    if (!hashSet.isEmpty()) {
                        arrayList.add(HeartBeatResult.create(entry.getKey().f1696a, new ArrayList(hashSet)));
                    }
                }
            }
            updateGlobalHeartBeat(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public int getHeartBeatCount() {
        return ((Long) this.firebaseDataStore.getSync(HEART_BEAT_COUNT_TAG, 0L)).intValue();
    }

    public synchronized long getLastGlobalHeartBeat() {
        return ((Long) this.firebaseDataStore.getSync(GLOBAL, -1L)).longValue();
    }

    public synchronized boolean isSameDateUtc(long j, long j6) {
        return getFormattedDate(j).equals(getFormattedDate(j6));
    }

    public synchronized void postHeartBeatCleanUp() {
        final String formattedDate = getFormattedDate(System.currentTimeMillis());
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.g
            @Override // R4.l
            public final Object invoke(Object obj) {
                p lambda$postHeartBeatCleanUp$1;
                lambda$postHeartBeatCleanUp$1 = HeartBeatInfoStorage.this.lambda$postHeartBeatCleanUp$1(formattedDate, (G0.b) obj);
                return lambda$postHeartBeatCleanUp$1;
            }
        });
    }

    public synchronized boolean shouldSendGlobalHeartBeat(long j) {
        return shouldSendSdkHeartBeat(GLOBAL, j);
    }

    public synchronized boolean shouldSendSdkHeartBeat(G0.e eVar, long j) {
        if (isSameDateUtc(((Long) this.firebaseDataStore.getSync(eVar, -1L)).longValue(), j)) {
            return false;
        }
        this.firebaseDataStore.putSync(eVar, Long.valueOf(j));
        return true;
    }

    public synchronized void storeHeartBeat(long j, final String str) {
        final String formattedDate = getFormattedDate(j);
        final G0.e d4 = AbstractC0335v.d(str);
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.e
            @Override // R4.l
            public final Object invoke(Object obj) {
                p lambda$storeHeartBeat$2;
                HeartBeatInfoStorage heartBeatInfoStorage = HeartBeatInfoStorage.this;
                String str2 = str;
                lambda$storeHeartBeat$2 = heartBeatInfoStorage.lambda$storeHeartBeat$2(formattedDate, str2, d4, (G0.b) obj);
                return lambda$storeHeartBeat$2;
            }
        });
    }

    public synchronized void updateGlobalHeartBeat(final long j) {
        this.firebaseDataStore.editSync(new l() { // from class: com.google.firebase.heartbeatinfo.h
            @Override // R4.l
            public final Object invoke(Object obj) {
                p lambda$updateGlobalHeartBeat$3;
                lambda$updateGlobalHeartBeat$3 = HeartBeatInfoStorage.lambda$updateGlobalHeartBeat$3(j, (G0.b) obj);
                return lambda$updateGlobalHeartBeat$3;
            }
        });
    }

    public HeartBeatInfoStorage(JavaDataStorage javaDataStorage) {
        this.firebaseDataStore = javaDataStorage;
    }
}
