package io.flutter.plugins.sharedpreferences;

import android.util.Log;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.IntIterator;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;

/* JADX INFO: compiled from: MessagesAsync.g.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00012\b\u0010\r\u001a\u0004\u0018\u00010\u0001¨\u0006\u000e"}, d2 = {"Lio/flutter/plugins/sharedpreferences/MessagesAsyncPigeonUtils;", "", "<init>", "()V", "wrapResult", "", "result", "wrapError", Constants.EXCEPTION, "", "deepEquals", "", "a", "b", "shared_preferences_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class MessagesAsyncPigeonUtils {

    @NotNull
    public static final MessagesAsyncPigeonUtils INSTANCE = new MessagesAsyncPigeonUtils();

    private MessagesAsyncPigeonUtils() {
    }

    public final boolean deepEquals(@Nullable Object a10, @Nullable Object b10) {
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
            return Arrays.equals((double[]) a10, (double[]) b10);
        }
        if ((a10 instanceof Object[]) && (b10 instanceof Object[])) {
            Object[] objArr = (Object[]) a10;
            Object[] objArr2 = (Object[]) b10;
            if (objArr.length == objArr2.length) {
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                Intrinsics.checkNotNullParameter(objArr, "<this>");
                Iterable intRange = new IntRange(0, objArr.length - 1);
                if ((intRange instanceof Collection) && ((Collection) intRange).isEmpty()) {
                    return true;
                }
                Iterator<Integer> it = intRange.iterator();
                while (((p299sd.a) it).f35960c) {
                    int iB = ((IntIterator) it).b();
                    if (!INSTANCE.deepEquals(objArr[iB], objArr2[iB])) {
                    }
                }
                return true;
            }
            return false;
        }
        if ((a10 instanceof List) && (b10 instanceof List)) {
            List list = (List) a10;
            List list2 = (List) b10;
            if (list.size() == list2.size()) {
                Iterable iterableE = p.e((Collection) a10);
                if ((iterableE instanceof Collection) && ((Collection) iterableE).isEmpty()) {
                    return true;
                }
                Iterator<Integer> it2 = iterableE.iterator();
                while (((p299sd.a) it2).f35960c) {
                    int iB2 = ((IntIterator) it2).b();
                    if (!INSTANCE.deepEquals(list.get(iB2), list2.get(iB2))) {
                    }
                }
                return true;
            }
            return false;
        }
        if (!(a10 instanceof Map) || !(b10 instanceof Map)) {
            return Intrinsics.a(a10, b10);
        }
        Map map = (Map) a10;
        Map map2 = (Map) b10;
        if (map.size() == map2.size()) {
            if (map.isEmpty()) {
                return true;
            }
            for (Map.Entry entry : map.entrySet()) {
                if (!map2.containsKey(entry.getKey()) || !INSTANCE.deepEquals(entry.getValue(), map2.get(entry.getKey()))) {
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Object> wrapError(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof SharedPreferencesError) {
            SharedPreferencesError sharedPreferencesError = (SharedPreferencesError) exception;
            return p.g(sharedPreferencesError.getCode(), sharedPreferencesError.getMessage(), sharedPreferencesError.getDetails());
        }
        return p.g(exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception));
    }

    @NotNull
    public final List<Object> wrapResult(@Nullable Object result) {
        return C2979o.c(result);
    }
}
