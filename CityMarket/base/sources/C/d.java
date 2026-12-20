package C;

import android.hardware.camera2.params.DynamicRangeProfiles;
import androidx.camera.core.F;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import okhttp3.internal.ws.RealWebSocket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DynamicRangeConversions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LC/d;", "", "<init>", "()V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f887a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f888b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final LinkedHashMap f889c;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f888b = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        f889c = linkedHashMap2;
        F f10 = F.f13462d;
        linkedHashMap.put(1L, f10);
        linkedHashMap2.put(f10, C2979o.c(1L));
        linkedHashMap.put(2L, F.f13463e);
        linkedHashMap2.put(linkedHashMap.get(2L), C2979o.c(2L));
        F f11 = F.f13464f;
        linkedHashMap.put(4L, f11);
        linkedHashMap2.put(f11, C2979o.c(4L));
        F f12 = F.f13465g;
        linkedHashMap.put(8L, f12);
        linkedHashMap2.put(f12, C2979o.c(8L));
        List listG = p.g(64L, 128L, 16L, 32L);
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            f888b.put(Long.valueOf(((Number) it.next()).longValue()), F.f13466h);
        }
        f889c.put(F.f13466h, listG);
        List listG2 = p.g(Long.valueOf(RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE), 2048L, 256L, 512L);
        Iterator it2 = listG2.iterator();
        while (it2.hasNext()) {
            f888b.put(Long.valueOf(((Number) it2.next()).longValue()), F.f13467i);
        }
        f889c.put(F.f13467i, listG2);
    }

    private d() {
    }

    @Nullable
    public static Long a(@NotNull F dynamicRange, @NotNull DynamicRangeProfiles dynamicRangeProfiles) {
        Intrinsics.checkNotNullParameter(dynamicRange, "dynamicRange");
        Intrinsics.checkNotNullParameter(dynamicRangeProfiles, "dynamicRangeProfiles");
        List list = (List) f889c.get(dynamicRange);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        Intrinsics.checkNotNullExpressionValue(supportedProfiles, "getSupportedProfiles(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (supportedProfiles.contains(Long.valueOf(jLongValue))) {
                return Long.valueOf(jLongValue);
            }
        }
        return null;
    }
}
