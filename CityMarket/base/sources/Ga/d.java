package Ga;

import com.onesignal.logger.LogSeverity;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OtlpLogEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LGa/d;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f2435a = new d();

    private d() {
    }

    @NotNull
    public static byte[] a(@NotNull Map resourceAttributes, @NotNull List records) {
        int i10;
        Intrinsics.checkNotNullParameter(resourceAttributes, "resourceAttributes");
        Intrinsics.checkNotNullParameter(records, "records");
        e eVar = new e();
        d dVar = f2435a;
        dVar.getClass();
        p013ad.d builder = new p013ad.d();
        builder.putAll(resourceAttributes);
        builder.put("service.name", "OneSignalDeviceSDK");
        Intrinsics.checkNotNullParameter(builder, "builder");
        p013ad.d dVarC = builder.c();
        e eVar2 = new e();
        Iterator it = CollectionsKt.e0(dVarC.entrySet(), new c()).iterator();
        while (true) {
            i10 = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            e eVar3 = new e();
            eVar3.e(1, str);
            dVar.getClass();
            e eVar4 = new e();
            if (str2.length() > 0) {
                eVar4.e(1, str2);
            }
            eVar3.d(2, eVar4.b());
            eVar2.d(1, eVar3.b());
        }
        eVar.d(1, eVar2.b());
        e eVar5 = new e();
        e eVar6 = new e();
        eVar6.e(1, "loggerBuilder");
        eVar5.d(1, eVar6.b());
        Iterator it2 = records.iterator();
        while (it2.hasNext()) {
            a aVar = (a) it2.next();
            e eVar7 = new e();
            eVar7.c(i10, aVar.f2433d);
            LogSeverity logSeverity = aVar.f2430a;
            long severityNumber = logSeverity.getSeverityNumber();
            long j10 = 16;
            eVar7.f(j10);
            eVar7.f(severityNumber);
            eVar7.e(3, logSeverity.getSeverityText());
            e eVar8 = new e();
            String str3 = aVar.f2431b;
            if (str3.length() > 0) {
                eVar8.e(i10, str3);
            }
            eVar7.d(5, eVar8.b());
            Iterator it3 = CollectionsKt.e0(aVar.f2434e.entrySet(), new b()).iterator();
            int i11 = 0;
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                String str4 = (String) entry2.getKey();
                boolean zBooleanValue = ((Boolean) entry2.getValue()).booleanValue();
                if (i11 >= 128) {
                    break;
                }
                e eVar9 = new e();
                eVar9.e(i10, str4);
                e eVar10 = new e();
                Iterator it4 = it3;
                long j11 = zBooleanValue ? 1L : 0L;
                eVar10.f(j10);
                eVar10.f(j11);
                eVar9.d(2, eVar10.b());
                eVar7.d(6, eVar9.b());
                i11++;
                it3 = it4;
                i10 = 1;
            }
            for (Map.Entry entry3 : CollectionsKt.e0(aVar.f2432c.entrySet(), new c())) {
                String str5 = (String) entry3.getKey();
                String strSubstring = (String) entry3.getValue();
                if (i11 >= 128) {
                    break;
                }
                if (strSubstring.length() > 32000) {
                    strSubstring = strSubstring.substring(0, 32000);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                }
                e eVar11 = new e();
                eVar11.e(1, str5);
                dVar.getClass();
                e eVar12 = new e();
                if (strSubstring.length() > 0) {
                    eVar12.e(1, strSubstring);
                }
                eVar11.d(2, eVar12.b());
                eVar7.d(6, eVar11.b());
                i11++;
            }
            eVar7.c(11, aVar.f2433d);
            eVar5.d(2, eVar7.b());
            i10 = 1;
        }
        eVar.d(2, eVar5.b());
        byte[] bArrB = eVar.b();
        e eVar13 = new e();
        eVar13.d(1, bArrB);
        return eVar13.b();
    }
}
