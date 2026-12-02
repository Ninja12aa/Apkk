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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
