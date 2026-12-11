package io.flutter.plugins.googlemaps;

import B.AbstractC0020i;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class MessagesPigeonUtils {
    public static final MessagesPigeonUtils INSTANCE = new MessagesPigeonUtils();

    private MessagesPigeonUtils() {
    }

    public final FlutterError createConnectionError(String channelName) {
        kotlin.jvm.internal.l.f(channelName, "channelName");
        return new FlutterError("channel-error", AbstractC0020i.j("Unable to establish connection on channel: '", channelName, "'."), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x013e, code lost:
    
        if (deepEquals(r2.getValue(), r5.getValue()) == false) goto L132;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean deepEquals(java.lang.Object r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.googlemaps.MessagesPigeonUtils.deepEquals(java.lang.Object, java.lang.Object):boolean");
    }

    public final int deepHash(Object obj) {
        int i5 = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int i6 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (i5 < length) {
                i6 = (i6 * 31) + doubleHash(dArr[i5]);
                i5++;
            }
            return i6;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (i5 < length2) {
                i6 = (i6 * 31) + floatHash(fArr[i5]);
                i5++;
            }
            return i6;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (i5 < length3) {
                i6 = (i6 * 31) + deepHash(objArr[i5]);
                i5++;
            }
            return i6;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i6 = (i6 * 31) + deepHash(it.next());
            }
            return i6;
        }
        if (!(obj instanceof Map)) {
            return obj instanceof Double ? doubleHash(((Number) obj).doubleValue()) : obj instanceof Float ? floatHash(((Number) obj).floatValue()) : obj.hashCode();
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            i5 += deepHash(entry.getValue()) ^ (deepHash(entry.getKey()) * 31);
        }
        return i5;
    }

    public final boolean doubleEquals(double d4, double d6) {
        if ((d4 == 0.0d ? 0.0d : d4) == (d6 != 0.0d ? d6 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d4) && Double.isNaN(d6);
    }

    public final int doubleHash(double d4) {
        if (d4 == 0.0d) {
            d4 = 0.0d;
        }
        long doubleToLongBits = Double.doubleToLongBits(d4);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public final boolean floatEquals(float f6, float f7) {
        if ((f6 == 0.0f ? 0.0f : f6) == (f7 != 0.0f ? f7 : 0.0f)) {
            return true;
        }
        return Float.isNaN(f6) && Float.isNaN(f7);
    }

    public final int floatHash(float f6) {
        if (f6 == 0.0f) {
            f6 = 0.0f;
        }
        return Float.floatToIntBits(f6);
    }

    public final List<Object> wrapError(Throwable exception) {
        kotlin.jvm.internal.l.f(exception, "exception");
        if (exception instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) exception;
            return G4.l.f(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        return G4.l.f(exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception));
    }

    public final List<Object> wrapResult(Object obj) {
        return G4.l.e(obj);
    }
}
