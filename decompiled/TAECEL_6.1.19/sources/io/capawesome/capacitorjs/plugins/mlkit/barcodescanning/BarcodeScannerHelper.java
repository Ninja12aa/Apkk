package io.capawesome.capacitorjs.plugins.mlkit.barcodescanning;

import android.graphics.Point;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.google.mlkit.vision.barcode.common.Barcode;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes2.dex */
public class BarcodeScannerHelper {
    public static String convertBarcodeScannerFormatToString(int i) {
        if (i == 1) {
            return "CODE_128";
        }
        if (i == 2) {
            return "CODE_39";
        }
        switch (i) {
            case 4:
                return "CODE_93";
            case 8:
                return "CODABAR";
            case 16:
                return "DATA_MATRIX";
            case 32:
                return "EAN_13";
            case 64:
                return "EAN_8";
            case 128:
                return "ITF";
            case 256:
                return "QR_CODE";
            case 512:
                return "UPC_A";
            case 1024:
                return "UPC_E";
            case 2048:
                return "PDF_417";
            case 4096:
                return "AZTEC";
            default:
                return null;
        }
    }

    public static String convertBarcodeValueTypeToString(int i) {
        switch (i) {
            case 1:
                return "CONTACT_INFO";
            case 2:
                return "EMAIL";
            case 3:
                return "ISBN";
            case 4:
                return "PHONE";
            case 5:
                return "PRODUCT";
            case 6:
                return "SMS";
            case 7:
                return "TEXT";
            case 8:
                return "URL";
            case 9:
                return "WIFI";
            case 10:
                return "GEO";
            case 11:
                return "CALENDAR_EVENT";
            case 12:
                return "DRIVERS_LICENSE";
            default:
                return "UNKNOWN";
        }
    }

    public static JSObject createBarcodeResultForBarcode(Barcode barcode, Point point, Point point2) {
        Point[] cornerPoints = barcode.getCornerPoints();
        JSArray jSArray = new JSArray();
        if (cornerPoints != null && point != null && point2 != null) {
            Point[] normalizeCornerPoints = normalizeCornerPoints(cornerPoints, point, point2);
            for (int i = 0; i < normalizeCornerPoints.length; i++) {
                JSArray jSArray2 = new JSArray();
                jSArray2.put(normalizeCornerPoints[i].x);
                jSArray2.put(normalizeCornerPoints[i].y);
                jSArray.put(jSArray2);
            }
        }
        JSObject jSObject = new JSObject();
        jSObject.put("bytes", (Object) convertByteArrayToJsonArray(barcode.getRawBytes()));
        if (cornerPoints != null) {
            jSObject.put("cornerPoints", (Object) jSArray);
        }
        jSObject.put("displayValue", barcode.getDisplayValue());
        jSObject.put("format", convertBarcodeScannerFormatToString(barcode.getFormat()));
        jSObject.put("rawValue", barcode.getRawValue());
        jSObject.put("valueType", convertBarcodeValueTypeToString(barcode.getValueType()));
        return jSObject;
    }

    public static int[] convertStringsToBarcodeScannerFormats(String[] strArr) throws JSONException {
        int[] iArr = new int[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            Integer convertStringToBarcodeScannerFormat = convertStringToBarcodeScannerFormat(strArr[i]);
            if (convertStringToBarcodeScannerFormat != null) {
                iArr[i] = convertStringToBarcodeScannerFormat.intValue();
            }
        }
        return iArr;
    }

    public static Integer convertStringToBarcodeScannerFormat(String str) {
        str.hashCode();
        switch (str) {
            case "DATA_MATRIX":
                return 16;
            case "CODE_128":
                return 1;
            case "ITF":
                return 128;
            case "PDF_417":
                return 2048;
            case "AZTEC":
                return 4096;
            case "EAN_8":
                return 64;
            case "UPC_A":
                return 512;
            case "UPC_E":
                return 1024;
            case "QR_CODE":
                return 256;
            case "CODABAR":
                return 8;
            case "CODE_39":
                return 2;
            case "CODE_93":
                return 4;
            case "EAN_13":
                return 32;
            default:
                return null;
        }
    }

    private static JSONArray convertByteArrayToJsonArray(byte[] bArr) {
        JSONArray jSONArray = new JSONArray();
        for (byte b : bArr) {
            jSONArray.put((int) b);
        }
        return jSONArray;
    }

    private static Point[] normalizeCornerPoints(Point[] pointArr, Point point, Point point2) {
        double d = point2.x;
        double d2 = point2.y;
        double d3 = point.x;
        double d4 = point.y;
        if (d > d2) {
            d3 = point.y;
            d4 = point.x;
        }
        double max = Math.max(d2 / d3, d / d4);
        double d5 = (d4 * max) - d;
        double d6 = (d3 * max) - d2;
        Point[] pointArr2 = new Point[pointArr.length];
        for (int i = 0; i < pointArr.length; i++) {
            pointArr2[i] = new Point((int) ((pointArr[i].x * max) - (d5 / 2.0d)), (int) ((pointArr[i].y * max) - (d6 / 2.0d)));
        }
        return pointArr2;
    }
}
