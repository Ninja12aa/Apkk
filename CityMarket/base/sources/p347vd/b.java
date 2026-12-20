package p347vd;

import java.util.Map;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f36706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f36707b;

    public b(Class cls, Map map) {
        this.f36706a = cls;
        this.f36707b = map;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        sb2.append(this.f36706a.getCanonicalName());
        CollectionsKt___CollectionsKt.x(this.f36707b.entrySet(), sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : d.f36713a);
        return sb2.toString();
    }
}
