package org.reactnative.barcodedetector;

import android.util.SparseArray;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class BarcodeFormatUtils {
    public static final SparseArray<String> FORMATS;
    public static final Map<String, Integer> REVERSE_FORMATS;
    public static final Map<String, Integer> REVERSE_TYPES;
    public static final SparseArray<String> TYPES;
    private static final int UNKNOWN_FORMAT_INT = -1;
    private static final String UNKNOWN_FORMAT_STRING = "UNKNOWN_FORMAT";
    private static final String UNKNOWN_TYPE_STRING = "UNKNOWN_TYPE";

    static {
        SparseArray<String> sparseArray = new SparseArray<>();
        sparseArray.put(1, "CODE_128");
        sparseArray.put(2, "CODE_39");
        sparseArray.put(4, "CODE_93");
        sparseArray.put(8, "CODABAR");
        sparseArray.put(16, "DATA_MATRIX");
        sparseArray.put(32, "EAN_13");
        sparseArray.put(64, "EAN_8");
        sparseArray.put(128, "ITF");
        sparseArray.put(256, "QR_CODE");
        sparseArray.put(512, "UPC_A");
        sparseArray.put(1024, "UPC_E");
        sparseArray.put(2048, "PDF417");
        sparseArray.put(4096, "AZTEC");
        sparseArray.put(0, "ALL");
        sparseArray.put(512, "UPC_A");
        sparseArray.put(-1, "None");
        FORMATS = sparseArray;
        HashMap hashMap = new HashMap();
        for (int i = 0; i < sparseArray.size(); i++) {
            hashMap.put(sparseArray.valueAt(i), Integer.valueOf(sparseArray.keyAt(i)));
        }
        REVERSE_FORMATS = Collections.unmodifiableMap(hashMap);
        SparseArray<String> sparseArray2 = new SparseArray<>();
        sparseArray2.put(11, "CALENDAR_EVENT");
        sparseArray2.put(1, "CONTACT_INFO");
        sparseArray2.put(12, "DRIVER_LICENSE");
        sparseArray2.put(2, "EMAIL");
        sparseArray2.put(10, "GEO");
        sparseArray2.put(3, "ISBN");
        sparseArray2.put(4, "PHONE");
        sparseArray2.put(5, "PRODUCT");
        sparseArray2.put(6, "SMS");
        sparseArray2.put(7, "TEXT");
        sparseArray2.put(8, "URL");
        sparseArray2.put(9, "WIFI");
        sparseArray2.put(-1, "None");
        TYPES = sparseArray2;
        HashMap hashMap2 = new HashMap();
        for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
            hashMap2.put(sparseArray2.valueAt(i2), Integer.valueOf(sparseArray2.keyAt(i2)));
        }
        REVERSE_TYPES = Collections.unmodifiableMap(hashMap2);
    }

    public static String get(int format) {
        return TYPES.get(format, UNKNOWN_TYPE_STRING);
    }

    public static String getFormat(int format) {
        return FORMATS.get(format, UNKNOWN_FORMAT_STRING);
    }

    public static int get(String format) {
        Map<String, Integer> map = REVERSE_FORMATS;
        if (map.containsKey(format)) {
            return map.get(format).intValue();
        }
        return -1;
    }
}
