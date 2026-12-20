package io.flutter.plugins.googlemaps;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0006\u0010\f\u001a\u00020\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0014J\u001a\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u001b\u001a\u00020\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001¨\u0006\u001d"}, d2 = {"Lio/flutter/plugins/googlemaps/MessagesPigeonUtils;", "", "<init>", "()V", "createConnectionError", "Lio/flutter/plugins/googlemaps/FlutterError;", "channelName", "", "wrapResult", "", "result", "wrapError", Constants.EXCEPTION, "", "doubleEquals", "", "a", "", "b", "floatEquals", "", "doubleHash", "", "d", "floatHash", "f", "deepEquals", "deepHash", "value", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MessagesPigeonUtils {

    @NotNull
    public static final MessagesPigeonUtils INSTANCE = new MessagesPigeonUtils();

    private MessagesPigeonUtils() {
    }

    @NotNull
    public final FlutterError createConnectionError(@NotNull String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return new FlutterError("channel-error", android.support.v4.media.session.c.k("Unable to establish connection on channel: '", channelName, "'."), "");
    }

    public final boolean deepEquals(@Nullable Object a10, @Nullable Object b10) {
        if (a10 == b10) {
            return true;
        }
        if (a10 == null || b10 == null) {
            return false;
        }
        if ((a10 instanceof byte[]) && (b10 instanceof byte[])) {
            return Arrays.equals((byte[]) a10, (byte[]) b10);
        }
        if ((a10 instanceof int[]) && (b10 instanceof int[])) {
            return Arrays.equals((int[]) a10, (int[]) b10);
        }
        if ((a10 instanceof long[]) && (b10 instanceof long[])) {
            return Arrays.equals((long[]) a10, (long[]) b10);
        }
        if ((a10 instanceof double[]) && (b10 instanceof double[])) {
            double[] dArr = (double[]) a10;
            double[] dArr2 = (double[]) b10;
            if (dArr.length != dArr2.length) {
                return false;
            }
            int length = dArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (!doubleEquals(dArr[i10], dArr2[i10])) {
                    return false;
                }
            }
            return true;
        }
        if ((a10 instanceof float[]) && (b10 instanceof float[])) {
            float[] fArr = (float[]) a10;
            float[] fArr2 = (float[]) b10;
            if (fArr.length != fArr2.length) {
                return false;
            }
            int length2 = fArr.length;
            for (int i11 = 0; i11 < length2; i11++) {
                if (!floatEquals(fArr[i11], fArr2[i11])) {
                    return false;
                }
            }
            return true;
        }
        if ((a10 instanceof Object[]) && (b10 instanceof Object[])) {
            Object[] objArr = (Object[]) a10;
            Object[] objArr2 = (Object[]) b10;
            if (objArr.length != objArr2.length) {
                return false;
            }
            int length3 = objArr.length;
            for (int i12 = 0; i12 < length3; i12++) {
                if (!deepEquals(objArr[i12], objArr2[i12])) {
                    return false;
                }
            }
            return true;
        }
        if ((a10 instanceof List) && (b10 instanceof List)) {
            List list = (List) a10;
            List list2 = (List) b10;
            if (list.size() != list2.size()) {
                return false;
            }
            Iterator it = list.iterator();
            Iterator it2 = list2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                if (!deepEquals(it.next(), it2.next())) {
                    return false;
                }
            }
            return true;
        }
        if (!(a10 instanceof Map) || !(b10 instanceof Map)) {
            if ((a10 instanceof Double) && (b10 instanceof Double)) {
                return doubleEquals(((Number) a10).doubleValue(), ((Number) b10).doubleValue());
            }
            return ((a10 instanceof Float) && (b10 instanceof Float)) ? floatEquals(((Number) a10).floatValue(), ((Number) b10).floatValue()) : a10.equals(b10);
        }
        Map map = (Map) a10;
        Map map2 = (Map) b10;
        if (map.size() != map2.size()) {
            return false;
        }
        loop4: for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            for (Map.Entry entry2 : map2.entrySet()) {
                if (deepEquals(key, entry2.getKey())) {
                    if (!deepEquals(entry.getValue(), entry2.getValue())) {
                        break loop4;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int deepHash(@Nullable Object value) {
        int iDeepHash = 0;
        if (value == null) {
            return 0;
        }
        if (value instanceof byte[]) {
            return Arrays.hashCode((byte[]) value);
        }
        if (value instanceof int[]) {
            return Arrays.hashCode((int[]) value);
        }
        if (value instanceof long[]) {
            return Arrays.hashCode((long[]) value);
        }
        int iDeepHash2 = 1;
        if (value instanceof double[]) {
            double[] dArr = (double[]) value;
            int length = dArr.length;
            while (iDeepHash < length) {
                iDeepHash2 = (iDeepHash2 * 31) + doubleHash(dArr[iDeepHash]);
                iDeepHash++;
            }
        } else if (value instanceof float[]) {
            float[] fArr = (float[]) value;
            int length2 = fArr.length;
            while (iDeepHash < length2) {
                iDeepHash2 = (iDeepHash2 * 31) + floatHash(fArr[iDeepHash]);
                iDeepHash++;
            }
        } else {
            if (!(value instanceof Object[])) {
                if (value instanceof List) {
                    Iterator it = ((List) value).iterator();
                    int iDeepHash3 = 1;
                    while (it.hasNext()) {
                        iDeepHash3 = (iDeepHash3 * 31) + deepHash(it.next());
                    }
                    return iDeepHash3;
                }
                if (!(value instanceof Map)) {
                    if (value instanceof Double) {
                        return doubleHash(((Number) value).doubleValue());
                    }
                    return value instanceof Float ? floatHash(((Number) value).floatValue()) : value.hashCode();
                }
                for (Map.Entry entry : ((Map) value).entrySet()) {
                    iDeepHash += deepHash(entry.getValue()) ^ (deepHash(entry.getKey()) * 31);
                }
                return iDeepHash;
            }
            Object[] objArr = (Object[]) value;
            int length3 = objArr.length;
            while (iDeepHash < length3) {
                iDeepHash2 = (iDeepHash2 * 31) + deepHash(objArr[iDeepHash]);
                iDeepHash++;
            }
        }
        return iDeepHash2;
    }

    public final boolean doubleEquals(double a10, double b10) {
        return ((a10 > 0.0d ? 1 : (a10 == 0.0d ? 0 : -1)) == 0 ? 0.0d : a10) == (b10 != 0.0d ? b10 : 0.0d) || (Double.isNaN(a10) && Double.isNaN(b10));
    }

    public final int doubleHash(double d10) {
        if (d10 == 0.0d) {
            d10 = 0.0d;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(d10);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final boolean floatEquals(float a10, float b10) {
        return ((a10 > 0.0f ? 1 : (a10 == 0.0f ? 0 : -1)) == 0 ? 0.0f : a10) == (b10 != 0.0f ? b10 : 0.0f) || (Float.isNaN(a10) && Float.isNaN(b10));
    }

    public final int floatHash(float f10) {
        if (f10 == 0.0f) {
            f10 = 0.0f;
        }
        return Float.floatToIntBits(f10);
    }

    @NotNull
    public final List<Object> wrapError(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) exception;
            return p174kotlin.collections.p.g(flutterError.getCode(), flutterError.getMessage(), flutterError.getDetails());
        }
        return p174kotlin.collections.p.g(exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception));
    }

    @NotNull
    public final List<Object> wrapResult(@Nullable Object result) {
        return C2979o.c(result);
    }
}
