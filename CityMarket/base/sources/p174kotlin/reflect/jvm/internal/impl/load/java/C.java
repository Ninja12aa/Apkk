package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import p013ad.b;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: loaded from: classes3.dex */
public class C implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D f31584a;

    public C(D d10) {
        this.f31584a = d10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVarB = C2979o.b();
        D d10 = this.f31584a;
        bVarB.add(d10.f31585a.getDescription());
        ReportLevel reportLevel = d10.f31586b;
        if (reportLevel != null) {
            bVarB.add("under-migration:" + reportLevel.getDescription());
        }
        for (Map.Entry<c, ReportLevel> entry : d10.f31587c.entrySet()) {
            bVarB.add("@" + entry.getKey() + ':' + entry.getValue().getDescription());
        }
        return (String[]) C2979o.a(bVarB).toArray(new String[0]);
    }
}
