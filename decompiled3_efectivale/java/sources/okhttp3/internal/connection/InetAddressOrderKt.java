package okhttp3.internal.connection;

import g5.k;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class InetAddressOrderKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final List<InetAddress> reorderForHappyEyeballs(@NotNull List<? extends InetAddress> list) {
        h.f(list, "addresses");
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((InetAddress) obj) instanceof Inet6Address) {
                    arrayList.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            k kVar = new k(arrayList, arrayList2);
            List list2 = (List) kVar.a();
            List list3 = (List) kVar.b();
            if (!list2.isEmpty() && !list3.isEmpty()) {
                return _UtilCommonKt.interleave(list2, list3);
            }
            return list;
        }
        return list;
    }
}
