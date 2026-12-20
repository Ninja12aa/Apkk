package G;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: renamed from: G.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Debug.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/f;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0628f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0628f f2334a = new C0628f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final w f2335b = new w();

    /* JADX INFO: renamed from: G.f$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p029bd.a.a((String) ((Pair) t10).f31174a, (String) ((Pair) t11).f31174a);
        }
    }

    private C0628f() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(StringBuilder sb2, String str, Map map) {
        String strValueOf;
        if (map.isEmpty()) {
            sb2.append(str.concat(": (None)\n"));
            return;
        }
        sb2.append(str.concat("\n"));
        f2334a.getClass();
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            f2334a.getClass();
            if (key instanceof CameraCharacteristics.Key) {
                strValueOf = ((CameraCharacteristics.Key) key).getName();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "getName(...)");
            } else if (key instanceof CaptureRequest.Key) {
                strValueOf = ((CaptureRequest.Key) key).getName();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "getName(...)");
            } else if (key instanceof CaptureResult.Key) {
                strValueOf = ((CaptureResult.Key) key).getName();
                Intrinsics.checkNotNullExpressionValue(strValueOf, "getName(...)");
            } else {
                strValueOf = String.valueOf(key);
            }
            Dc.a.p(strValueOf, b(entry.getValue()), arrayList);
        }
        for (Pair pair : CollectionsKt.e0(arrayList, new a())) {
            sb2.append("  " + StringsKt.J(50, (String) pair.f31174a) + ' ' + ((String) pair.f31175b) + '\n');
        }
    }

    public static String b(Object obj) {
        return obj instanceof Object[] ? C2978n.B((Object[]) obj, null, "[", "]", new A3.a(1), 25) : String.valueOf(obj);
    }
}
