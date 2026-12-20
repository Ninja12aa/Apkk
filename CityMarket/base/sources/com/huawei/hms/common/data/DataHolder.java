package com.huawei.hms.common.data;

import B.l;
import Dc.a;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.Cursor;
import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.internal.Preconditions;
import com.huawei.hms.common.internal.safeparcel.AbstractSafeParcelable;
import com.huawei.hms.common.internal.safeparcel.SafeParcelWriter;
import com.huawei.hms.common.sqlite.HMSCursorWrapper;
import com.huawei.hms.support.log.HMSLog;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final String TYPE_BOOLEAN = "type_boolean";
    public static final String TYPE_BYTE_ARRAY = "type_byte_array";
    public static final String TYPE_DOUBLE = "type_double";
    public static final String TYPE_FLOAT = "type_float";
    public static final String TYPE_INT = "type_int";
    public static final String TYPE_LONG = "type_long";
    public static final String TYPE_STRING = "type_string";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f22740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f22741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CursorWindow[] f22742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f22743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bundle f22744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f22745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f22746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f22747j;
    public static final Parcelable.Creator<DataHolder> CREATOR = new DataHolderCreator();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Builder f22737k = new DataHolderBuilderCreator(new String[0], null);

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f22748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<HashMap<String, Object>> f22749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f22750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap<Object, Integer> f22751d;

        private Builder(String[] strArr, String str) {
            Preconditions.checkNotNull(strArr, "builderColumnsP cannot be null");
            this.f22748a = strArr;
            this.f22749b = new ArrayList<>();
            this.f22750c = str;
            this.f22751d = new HashMap<>();
        }

        public Builder(String[] strArr, String str, DataHolderBuilderCreator dataHolderBuilderCreator) {
            this(strArr, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public DataHolder build(int i10) {
            return new DataHolder(this, i10, (Bundle) null);
        }

        public DataHolder build(int i10, Bundle bundle) {
            return new DataHolder(this, i10, bundle, -1);
        }

        public Builder setDataForContentValuesHashMap(HashMap<String, Object> map) {
            int iIntValue;
            boolean z10;
            Object obj;
            Preconditions.checkNotNull(map, "contentValuesHashMap cannot be null");
            ArrayList<HashMap<String, Object>> arrayList = this.f22749b;
            String str = this.f22750c;
            if (str == null || (obj = map.get(str)) == null) {
                iIntValue = 0;
                z10 = false;
            } else {
                HashMap<Object, Integer> map2 = this.f22751d;
                Integer num = map2.get(obj);
                if (num != null) {
                    iIntValue = num.intValue();
                    z10 = true;
                } else {
                    map2.put(obj, Integer.valueOf(arrayList.size()));
                    iIntValue = 0;
                    z10 = false;
                }
            }
            if (z10) {
                arrayList.remove(iIntValue);
                arrayList.add(iIntValue, map);
            } else {
                arrayList.add(map);
            }
            return this;
        }

        public Builder withRow(ContentValues contentValues) {
            Preconditions.checkNotNull(contentValues, "contentValues cannot be null");
            HashMap<String, Object> map = new HashMap<>(contentValues.size());
            for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                map.put(entry.getKey(), entry.getValue());
            }
            return setDataForContentValuesHashMap(map);
        }
    }

    public static class DataHolderException extends RuntimeException {
        public DataHolderException(String str) {
            super(str);
        }
    }

    public DataHolder(int i10, String[] strArr, CursorWindow[] cursorWindowArr, int i11, Bundle bundle) {
        this.f22738a = false;
        this.f22747j = true;
        this.f22739b = i10;
        this.f22740c = strArr;
        this.f22742e = cursorWindowArr;
        this.f22743f = i11;
        this.f22744g = bundle;
        collectColumsAndCount();
    }

    public DataHolder(Cursor cursor, int i10, Bundle bundle) {
        this(new HMSCursorWrapper(cursor), i10, bundle);
    }

    private DataHolder(Builder builder, int i10, Bundle bundle) {
        this(builder.f22748a, e(builder), i10, (Bundle) null);
    }

    private DataHolder(Builder builder, int i10, Bundle bundle, int i11) {
        this(builder.f22748a, e(builder), i10, bundle);
    }

    private DataHolder(HMSCursorWrapper hMSCursorWrapper, int i10, Bundle bundle) {
        CursorWindow[] cursorWindowArr;
        int numRows;
        String[] columnNames = hMSCursorWrapper.getColumnNames();
        ArrayList arrayList = new ArrayList();
        try {
            int count = hMSCursorWrapper.getCount();
            CursorWindow window = hMSCursorWrapper.getWindow();
            if (window == null || window.getStartPosition() != 0) {
                numRows = 0;
            } else {
                window.acquireReference();
                hMSCursorWrapper.setWindow(null);
                arrayList.add(window);
                numRows = window.getNumRows();
            }
            ArrayList arrayList2 = new ArrayList();
            while (numRows < count && hMSCursorWrapper.moveToPosition(numRows)) {
                CursorWindow window2 = hMSCursorWrapper.getWindow();
                if (window2 == null) {
                    window2 = new CursorWindow((String) null);
                    window2.setStartPosition(numRows);
                    hMSCursorWrapper.fillWindow(numRows, window2);
                } else {
                    window2.acquireReference();
                    hMSCursorWrapper.setWindow(null);
                }
                if (window2.getNumRows() == 0) {
                    break;
                }
                arrayList2.add(window2);
                numRows = window2.getNumRows() + window2.getStartPosition();
            }
            arrayList.addAll(arrayList2);
            cursorWindowArr = (CursorWindow[]) arrayList.toArray(new CursorWindow[arrayList.size()]);
            hMSCursorWrapper.close();
        } catch (Throwable th) {
            try {
                HMSLog.e("DataHolder", "fail to getCursorWindows: " + th.getMessage());
                cursorWindowArr = new CursorWindow[0];
                hMSCursorWrapper.close();
            } catch (Throwable th2) {
                hMSCursorWrapper.close();
                throw th2;
            }
        }
        this(columnNames, cursorWindowArr, i10, bundle);
    }

    public DataHolder(String[] strArr, CursorWindow[] cursorWindowArr, int i10, Bundle bundle) {
        Preconditions.checkNotNull(strArr, "columnsP cannot be null");
        Preconditions.checkNotNull(cursorWindowArr, "cursorWindowP cannot be null");
        this.f22738a = false;
        this.f22747j = true;
        this.f22739b = 1;
        this.f22740c = strArr;
        this.f22742e = cursorWindowArr;
        this.f22743f = i10;
        this.f22744g = bundle;
        collectColumsAndCount();
    }

    public static boolean Q(CursorWindow cursorWindow, Object obj, int i10, int i11) {
        if (obj == null) {
            return cursorWindow.putNull(i10, i11);
        }
        if (obj instanceof Boolean) {
            return cursorWindow.putLong(((Boolean) obj).booleanValue() ? 1L : 0L, i10, i11);
        }
        if (obj instanceof Integer) {
            return cursorWindow.putLong(((Integer) obj).intValue(), i10, i11);
        }
        if (obj instanceof Long) {
            return cursorWindow.putLong(((Long) obj).longValue(), i10, i11);
        }
        if (obj instanceof Float) {
            return cursorWindow.putDouble(((Float) obj).floatValue(), i10, i11);
        }
        if (obj instanceof Double) {
            return cursorWindow.putDouble(((Double) obj).doubleValue(), i10, i11);
        }
        if (obj instanceof String) {
            return cursorWindow.putString((String) obj, i10, i11);
        }
        if (obj instanceof byte[]) {
            return cursorWindow.putBlob((byte[]) obj, i10, i11);
        }
        throw new IllegalArgumentException("unsupported type for column: " + obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Builder builder(String[] strArr) {
        return new Builder(strArr, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0070 A[Catch: RuntimeException -> 0x0097, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0097, blocks: (B:8:0x002c, B:10:0x0032, B:16:0x0053, B:17:0x005b, B:19:0x005e, B:22:0x006b, B:24:0x0070), top: B:38:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2 A[LOOP:1: B:28:0x009c->B:30:0x00a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:24:0x0070, please report this as an issue */
    public static CursorWindow[] e(Builder builder) {
        CursorWindow cursorWindow;
        Iterator it;
        boolean zQ;
        int i10;
        if (builder.f22748a.length == 0) {
            return new CursorWindow[0];
        }
        ArrayList<HashMap<String, Object>> arrayList = builder.f22749b;
        int size = arrayList.size();
        List<HashMap<String, Object>> listSubList = arrayList.subList(0, size);
        ArrayList arrayList2 = new ArrayList();
        CursorWindow cursorWindow2 = new CursorWindow((String) null);
        String[] strArr = builder.f22748a;
        cursorWindow2.setNumColumns(strArr.length);
        arrayList2.add(cursorWindow2);
        for (int i11 = 0; i11 < size; i11++) {
            try {
                if (cursorWindow2.allocRow()) {
                    HashMap<String, Object> map = listSubList.get(i11);
                    zQ = true;
                    while (i10 < strArr.length) {
                    }
                    if (!zQ) {
                        HMSLog.d("DataHolder", "fail to put data for row " + i11);
                        cursorWindow2.freeLastRow();
                        CursorWindow cursorWindow3 = new CursorWindow((String) null);
                        cursorWindow3.setStartPosition(i11);
                        cursorWindow3.setNumColumns(strArr.length);
                        arrayList2.add(cursorWindow3);
                        break;
                        break;
                    }
                    continue;
                    it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((CursorWindow) it.next()).close();
                    }
                    HMSLog.w("DataHolder", "iter CursorWindow failed, RuntimeException occured.");
                    cursorWindow2 = cursorWindow;
                } else {
                    HMSLog.d("DataHolder", "Failed to allocate a row");
                    cursorWindow = new CursorWindow((String) null);
                    try {
                        cursorWindow.setStartPosition(i11);
                        cursorWindow.setNumColumns(strArr.length);
                        if (!cursorWindow.allocRow()) {
                            HMSLog.e("DataHolder", "Failed to retry to allocate a row");
                            break;
                        }
                        arrayList2.add(cursorWindow);
                        cursorWindow2 = cursorWindow;
                        HashMap<String, Object> map2 = listSubList.get(i11);
                        zQ = true;
                        for (i10 = 0; i10 < strArr.length && (zQ = Q(cursorWindow2, map2.get(strArr[i10]), i11, i10)); i10++) {
                        }
                        if (!zQ) {
                            HMSLog.d("DataHolder", "fail to put data for row " + i11);
                            cursorWindow2.freeLastRow();
                            CursorWindow cursorWindow4 = new CursorWindow((String) null);
                            cursorWindow4.setStartPosition(i11);
                            cursorWindow4.setNumColumns(strArr.length);
                            arrayList2.add(cursorWindow4);
                            break;
                        }
                        continue;
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ((CursorWindow) it.next()).close();
                        }
                        HMSLog.w("DataHolder", "iter CursorWindow failed, RuntimeException occured.");
                        cursorWindow2 = cursorWindow;
                    } catch (RuntimeException unused) {
                        it = arrayList2.iterator();
                        while (it.hasNext()) {
                            ((CursorWindow) it.next()).close();
                        }
                        HMSLog.w("DataHolder", "iter CursorWindow failed, RuntimeException occured.");
                        cursorWindow2 = cursorWindow;
                    }
                }
            } catch (RuntimeException unused2) {
                cursorWindow = cursorWindow2;
            }
        }
        return (CursorWindow[]) arrayList2.toArray(new CursorWindow[arrayList2.size()]);
    }

    public static DataHolder empty(int i10) {
        return new DataHolder(f22737k, i10, (Bundle) null);
    }

    public final void b(int i10, String str) {
        String strK;
        Bundle bundle = this.f22741d;
        if (bundle == null || !bundle.containsKey(str)) {
            strK = l.k("cannot find column: ", str);
        } else if (isClosed()) {
            strK = "buffer has been closed";
        } else {
            strK = (i10 < 0 || i10 >= this.f22746i) ? a.k(i10, "row is out of index:") : "";
        }
        Preconditions.checkArgument(strK.isEmpty(), strK);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (!this.f22738a) {
                for (CursorWindow cursorWindow : this.f22742e) {
                    cursorWindow.close();
                }
                this.f22738a = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void collectColumsAndCount() {
        this.f22741d = new Bundle();
        String[] strArr = this.f22740c;
        if (strArr == null || strArr.length == 0) {
            this.f22746i = 0;
            return;
        }
        for (int i10 = 0; i10 < strArr.length; i10++) {
            this.f22741d.putInt(strArr[i10], i10);
        }
        CursorWindow[] cursorWindowArr = this.f22742e;
        if (cursorWindowArr == null || cursorWindowArr.length == 0) {
            this.f22746i = 0;
            return;
        }
        this.f22745h = new int[cursorWindowArr.length];
        int startPosition = 0;
        for (int i11 = 0; i11 < cursorWindowArr.length; i11++) {
            this.f22745h[i11] = startPosition;
            startPosition = cursorWindowArr[i11].getStartPosition() + cursorWindowArr[i11].getNumRows();
        }
        this.f22746i = startPosition;
    }

    public final void copyToBuffer(String str, int i10, int i11, CharArrayBuffer charArrayBuffer) {
        b(i10, str);
        this.f22742e[i11].copyStringToBuffer(i10, this.f22741d.getInt(str), charArrayBuffer);
    }

    public final void finalize() throws Throwable {
        if (this.f22747j && this.f22742e.length > 0 && !isClosed()) {
            close();
        }
        super.finalize();
    }

    public final int getCount() {
        return this.f22746i;
    }

    public final Bundle getMetadata() {
        return this.f22744g;
    }

    public final int getStatusCode() {
        return this.f22743f;
    }

    public final Object getValue(String str, int i10, int i11, String str2) {
        str2.getClass();
        CursorWindow[] cursorWindowArr = this.f22742e;
        switch (str2) {
            case "type_float":
                b(i10, str);
                return Float.valueOf(cursorWindowArr[i11].getFloat(i10, this.f22741d.getInt(str)));
            case "type_boolean":
                b(i10, str);
                return Boolean.valueOf(cursorWindowArr[i11].getLong(i10, this.f22741d.getInt(str)) == 1);
            case "type_int":
                b(i10, str);
                return Integer.valueOf(cursorWindowArr[i11].getInt(i10, this.f22741d.getInt(str)));
            case "type_double":
                b(i10, str);
                return Double.valueOf(cursorWindowArr[i11].getDouble(i10, this.f22741d.getInt(str)));
            case "type_long":
                b(i10, str);
                return Long.valueOf(cursorWindowArr[i11].getLong(i10, this.f22741d.getInt(str)));
            case "type_string":
                b(i10, str);
                return cursorWindowArr[i11].getString(i10, this.f22741d.getInt(str));
            case "type_byte_array":
                b(i10, str);
                return cursorWindowArr[i11].getBlob(i10, this.f22741d.getInt(str));
            default:
                return null;
        }
    }

    public final int getWindowIndex(int i10) {
        int[] iArr;
        int i11 = 0;
        Preconditions.checkArgument(i10 >= 0 || i10 < this.f22746i, "rowIndex is out of index:" + i10);
        while (true) {
            iArr = this.f22745h;
            if (i11 >= iArr.length) {
                break;
            }
            if (i10 < iArr[i11]) {
                i11--;
                break;
            }
            i11++;
        }
        return i11 == iArr.length ? i11 - 1 : i11;
    }

    public final boolean hasColumn(String str) {
        return this.f22741d.containsKey(str);
    }

    public final boolean hasNull(String str, int i10, int i11) {
        b(i10, str);
        return this.f22742e[i11].getType(i10, this.f22741d.getInt(str)) == 0;
    }

    public final synchronized boolean isClosed() {
        return this.f22738a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        if (parcel == null) {
            return;
        }
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeStringArray(parcel, 1, this.f22740c, false);
        SafeParcelWriter.writeTypedArray(parcel, 2, this.f22742e, i10, false);
        SafeParcelWriter.writeInt(parcel, 3, getStatusCode());
        SafeParcelWriter.writeBundle(parcel, 4, getMetadata(), false);
        SafeParcelWriter.writeInt(parcel, 1000, this.f22739b);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
        if ((i10 & 1) != 0) {
            close();
        }
    }
}
