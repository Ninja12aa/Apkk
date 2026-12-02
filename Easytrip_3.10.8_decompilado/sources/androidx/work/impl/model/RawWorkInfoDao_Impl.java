package androidx.work.impl.model;

import android.database.Cursor;
import androidx.collection.ArrayMap;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.Data;
import androidx.work.WorkInfo;
import androidx.work.impl.model.WorkSpec;
import com.facebook.internal.ServerProtocol;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(RoomDatabase __db) {
        this.__db = __db;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00db A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097 A[Catch: all -> 0x0104, TryCatch #0 {all -> 0x0104, blocks: (B:3:0x0011, B:4:0x003b, B:6:0x0041, B:8:0x004d, B:9:0x0055, B:12:0x0061, B:17:0x006a, B:18:0x007d, B:31:0x00cf, B:33:0x00db, B:34:0x00e0, B:36:0x00ee, B:38:0x00f3, B:40:0x00ca, B:41:0x00bf, B:42:0x00a7, B:45:0x00b3, B:46:0x00af, B:47:0x0097, B:48:0x0087, B:51:0x008e), top: B:2:0x0011 }] */
    @Override // androidx.work.impl.model.RawWorkInfoDao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(final SupportSQLiteQuery query) {
        String string;
        WorkInfo.State intToState;
        Data fromByteArray;
        ArrayList<String> arrayList;
        ArrayList<Data> arrayList2;
        this.__db.assertNotSuspendingTransaction();
        Cursor query2 = DBUtil.query(this.__db, query, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query2, "id");
            int columnIndex2 = CursorUtil.getColumnIndex(query2, ServerProtocol.DIALOG_PARAM_STATE);
            int columnIndex3 = CursorUtil.getColumnIndex(query2, "output");
            int columnIndex4 = CursorUtil.getColumnIndex(query2, "run_attempt_count");
            int columnIndex5 = CursorUtil.getColumnIndex(query2, "generation");
            ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>();
            ArrayMap<String, ArrayList<Data>> arrayMap2 = new ArrayMap<>();
            while (query2.moveToNext()) {
                String string2 = query2.getString(columnIndex);
                if (arrayMap.get(string2) == null) {
                    arrayMap.put(string2, new ArrayList<>());
                }
                String string3 = query2.getString(columnIndex);
                if (arrayMap2.get(string3) == null) {
                    arrayMap2.put(string3, new ArrayList<>());
                }
            }
            query2.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
            __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
            ArrayList arrayList3 = new ArrayList(query2.getCount());
            while (query2.moveToNext()) {
                if (columnIndex != -1 && !query2.isNull(columnIndex)) {
                    string = query2.getString(columnIndex);
                    if (columnIndex2 != -1) {
                        intToState = null;
                    } else {
                        int i = query2.getInt(columnIndex2);
                        WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                        intToState = WorkTypeConverters.intToState(i);
                    }
                    if (columnIndex3 != -1) {
                        fromByteArray = null;
                    } else {
                        fromByteArray = Data.fromByteArray(query2.isNull(columnIndex3) ? null : query2.getBlob(columnIndex3));
                    }
                    int i2 = columnIndex4 != -1 ? 0 : query2.getInt(columnIndex4);
                    int i3 = columnIndex5 != -1 ? query2.getInt(columnIndex5) : 0;
                    arrayList = arrayMap.get(query2.getString(columnIndex));
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    ArrayList<String> arrayList4 = arrayList;
                    arrayList2 = arrayMap2.get(query2.getString(columnIndex));
                    if (arrayList2 != null) {
                        arrayList2 = new ArrayList<>();
                    }
                    arrayList3.add(new WorkSpec.WorkInfoPojo(string, intToState, fromByteArray, i2, i3, arrayList4, arrayList2));
                }
                string = null;
                if (columnIndex2 != -1) {
                }
                if (columnIndex3 != -1) {
                }
                if (columnIndex4 != -1) {
                }
                int i32 = columnIndex5 != -1 ? query2.getInt(columnIndex5) : 0;
                arrayList = arrayMap.get(query2.getString(columnIndex));
                if (arrayList == null) {
                }
                ArrayList<String> arrayList42 = arrayList;
                arrayList2 = arrayMap2.get(query2.getString(columnIndex));
                if (arrayList2 != null) {
                }
                arrayList3.add(new WorkSpec.WorkInfoPojo(string, intToState, fromByteArray, i2, i32, arrayList42, arrayList2));
            }
            return arrayList3;
        } finally {
            query2.close();
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery query) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00de A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00f1 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x00f6 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00cd A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00c2 A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00aa A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            /* JADX WARN: Removed duplicated region for block: B:47:0x009a A[Catch: all -> 0x0107, TryCatch #0 {all -> 0x0107, blocks: (B:3:0x0010, B:4:0x003a, B:6:0x0040, B:8:0x004c, B:9:0x0054, B:12:0x0060, B:17:0x0069, B:18:0x0080, B:31:0x00d2, B:33:0x00de, B:34:0x00e3, B:36:0x00f1, B:38:0x00f6, B:40:0x00cd, B:41:0x00c2, B:42:0x00aa, B:45:0x00b6, B:46:0x00b2, B:47:0x009a, B:48:0x008a, B:51:0x0091), top: B:2:0x0010 }] */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                String string;
                WorkInfo.State intToState;
                Data fromByteArray;
                ArrayList arrayList;
                ArrayList arrayList2;
                Cursor query2 = DBUtil.query(RawWorkInfoDao_Impl.this.__db, query, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(query2, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(query2, ServerProtocol.DIALOG_PARAM_STATE);
                    int columnIndex3 = CursorUtil.getColumnIndex(query2, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(query2, "run_attempt_count");
                    int columnIndex5 = CursorUtil.getColumnIndex(query2, "generation");
                    ArrayMap arrayMap = new ArrayMap();
                    ArrayMap arrayMap2 = new ArrayMap();
                    while (query2.moveToNext()) {
                        String string2 = query2.getString(columnIndex);
                        if (((ArrayList) arrayMap.get(string2)) == null) {
                            arrayMap.put(string2, new ArrayList());
                        }
                        String string3 = query2.getString(columnIndex);
                        if (((ArrayList) arrayMap2.get(string3)) == null) {
                            arrayMap2.put(string3, new ArrayList());
                        }
                    }
                    query2.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap2);
                    ArrayList arrayList3 = new ArrayList(query2.getCount());
                    while (query2.moveToNext()) {
                        if (columnIndex != -1 && !query2.isNull(columnIndex)) {
                            string = query2.getString(columnIndex);
                            if (columnIndex2 != -1) {
                                intToState = null;
                            } else {
                                int i = query2.getInt(columnIndex2);
                                WorkTypeConverters workTypeConverters = WorkTypeConverters.INSTANCE;
                                intToState = WorkTypeConverters.intToState(i);
                            }
                            if (columnIndex3 != -1) {
                                fromByteArray = null;
                            } else {
                                fromByteArray = Data.fromByteArray(query2.isNull(columnIndex3) ? null : query2.getBlob(columnIndex3));
                            }
                            int i2 = columnIndex4 != -1 ? 0 : query2.getInt(columnIndex4);
                            int i3 = columnIndex5 != -1 ? query2.getInt(columnIndex5) : 0;
                            arrayList = (ArrayList) arrayMap.get(query2.getString(columnIndex));
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            ArrayList arrayList4 = arrayList;
                            arrayList2 = (ArrayList) arrayMap2.get(query2.getString(columnIndex));
                            if (arrayList2 != null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList3.add(new WorkSpec.WorkInfoPojo(string, intToState, fromByteArray, i2, i3, arrayList4, arrayList2));
                        }
                        string = null;
                        if (columnIndex2 != -1) {
                        }
                        if (columnIndex3 != -1) {
                        }
                        if (columnIndex4 != -1) {
                        }
                        int i32 = columnIndex5 != -1 ? query2.getInt(columnIndex5) : 0;
                        arrayList = (ArrayList) arrayMap.get(query2.getString(columnIndex));
                        if (arrayList == null) {
                        }
                        ArrayList arrayList42 = arrayList;
                        arrayList2 = (ArrayList) arrayMap2.get(query2.getString(columnIndex));
                        if (arrayList2 != null) {
                        }
                        arrayList3.add(new WorkSpec.WorkInfoPojo(string, intToState, fromByteArray, i2, i32, arrayList42, arrayList2));
                    }
                    return arrayList3;
                } finally {
                    query2.close();
                }
            }
        });
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(final ArrayMap<String, ArrayList<String>> _map) {
        Set<String> keySet = _map.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (_map.getSize() > 999) {
            ArrayMap<String, ArrayList<String>> arrayMap = new ArrayMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = _map.getSize();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                arrayMap.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                    arrayMap = new ArrayMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                __fetchRelationshipWorkTagAsjavaLangString(arrayMap);
                return;
            }
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size2);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size2);
        int i3 = 1;
        for (String str : keySet) {
            if (str == null) {
                acquire.bindNull(i3);
            } else {
                acquire.bindString(i3, str);
            }
            i3++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<String> arrayList = _map.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(query.isNull(0) ? null : query.getString(0));
                }
            }
        } finally {
            query.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(final ArrayMap<String, ArrayList<Data>> _map) {
        Set<String> keySet = _map.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (_map.getSize() > 999) {
            ArrayMap<String, ArrayList<Data>> arrayMap = new ArrayMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
            int size = _map.getSize();
            int i = 0;
            int i2 = 0;
            while (i < size) {
                arrayMap.put(_map.keyAt(i), _map.valueAt(i));
                i++;
                i2++;
                if (i2 == 999) {
                    __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap);
                    arrayMap = new ArrayMap<>(RoomDatabase.MAX_BIND_PARAMETER_CNT);
                    i2 = 0;
                }
            }
            if (i2 > 0) {
                __fetchRelationshipWorkProgressAsandroidxWorkData(arrayMap);
                return;
            }
            return;
        }
        StringBuilder newStringBuilder = StringUtil.newStringBuilder();
        newStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size2 = keySet.size();
        StringUtil.appendPlaceholders(newStringBuilder, size2);
        newStringBuilder.append(")");
        RoomSQLiteQuery acquire = RoomSQLiteQuery.acquire(newStringBuilder.toString(), size2);
        int i3 = 1;
        for (String str : keySet) {
            if (str == null) {
                acquire.bindNull(i3);
            } else {
                acquire.bindString(i3, str);
            }
            i3++;
        }
        Cursor query = DBUtil.query(this.__db, acquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(query, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList<Data> arrayList = _map.get(query.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(query.isNull(0) ? null : query.getBlob(0)));
                }
            }
        } finally {
            query.close();
        }
    }
}
