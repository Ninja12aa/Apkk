package Y1;

import V1.h;
import V1.i;
import V1.m;
import V1.r;
import V1.u;
import V1.w;
import androidx.datastore.preferences.protobuf.C1443e;
import androidx.work.l;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiagnosticsWorker.kt */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f9876a;

    static {
        String strG = l.g("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(strG, "tagWithPrefix(\"DiagnosticsWrkr\")");
        f9876a = strG;
    }

    public static final String a(m mVar, w wVar, i iVar, List list) {
        StringBuilder sb2 = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r rVar = (r) it.next();
            h hVarC = iVar.c(u.a(rVar));
            Integer numValueOf = hVarC != null ? Integer.valueOf(hVarC.f8431c) : null;
            String str = rVar.f8449a;
            String strN = CollectionsKt.N(mVar.b(str), ",", null, null, 0, null, 62);
            String strN2 = CollectionsKt.N(wVar.a(str), ",", null, null, 0, null, 62);
            StringBuilder sbQ = C1443e.q("\n", str, "\t ");
            sbQ.append(rVar.f8451c);
            sbQ.append("\t ");
            sbQ.append(numValueOf);
            sbQ.append("\t ");
            sbQ.append(rVar.f8450b.name());
            sbQ.append("\t ");
            sbQ.append(strN);
            sbQ.append("\t ");
            sbQ.append(strN2);
            sbQ.append('\t');
            sb2.append(sbQ.toString());
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
