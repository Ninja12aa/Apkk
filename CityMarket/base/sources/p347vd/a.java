package p347vd;

import java.util.Arrays;
import java.util.Map;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f36705a;

    public a(Map map) {
        this.f36705a = map;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iHashCode;
        int iHashCode2 = 0;
        for (Map.Entry entry : this.f36705a.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) value);
            } else if (value instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) value);
            } else if (value instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) value);
            } else if (value instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) value);
            } else if (value instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) value);
            } else if (value instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) value);
            } else if (value instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) value);
            } else if (value instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) value);
            } else {
                iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
            }
            iHashCode2 += iHashCode ^ (str.hashCode() * 127);
        }
        return Integer.valueOf(iHashCode2);
    }
}
