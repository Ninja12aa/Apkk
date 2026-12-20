package Da;

import Ca.k;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: LogFields.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDa/d;", "", "LCa/k;", "platformProvider", "<init>", "(LCa/k;)V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f1199a;

    public d(@NotNull k platformProvider) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        this.f1199a = platformProvider;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull p077ed.c cVar) {
        c cVar2;
        Pair[] pairArr;
        String str;
        Pair[] pairArr2;
        d dVar;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f1198g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f1198g = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f1196e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f1198g;
        if (i11 == 0) {
            q.b(obj);
            pairArr = new Pair[11];
            cVar2.f1192a = this;
            cVar2.f1193b = pairArr;
            cVar2.f1194c = pairArr;
            cVar2.f1195d = "ossdk.install_id";
            cVar2.f1198g = 1;
            String strR = this.f1199a.r();
            if (strR == coroutineSingletons) {
                return coroutineSingletons;
            }
            str = "ossdk.install_id";
            obj = strR;
            pairArr2 = pairArr;
            dVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cVar2.f1195d;
            pairArr = cVar2.f1194c;
            pairArr2 = cVar2.f1193b;
            dVar = cVar2.f1192a;
            q.b(obj);
        }
        pairArr[0] = new Pair(str, obj);
        pairArr2[1] = new Pair("ossdk.sdk_base", dVar.f1199a.getF8007g());
        k kVar = dVar.f1199a;
        pairArr2[2] = new Pair("ossdk.sdk_base_version", kVar.getF8008h());
        pairArr2[3] = new Pair("ossdk.kmp_version", "v0.6.0");
        pairArr2[4] = new Pair("ossdk.app_package_id", kVar.getF8002b());
        pairArr2[5] = new Pair("ossdk.app_version", kVar.getF8003c());
        pairArr2[6] = new Pair("device.manufacturer", kVar.getF8009i());
        pairArr2[7] = new Pair("device.model.identifier", kVar.getF8010j());
        pairArr2[8] = new Pair("os.name", kVar.getF8011k());
        pairArr2[9] = new Pair("os.version", kVar.getF8012l());
        pairArr2[10] = new Pair("os.build_id", kVar.getF8013m());
        LinkedHashMap linkedHashMapI = I.i(pairArr2);
        a.a("ossdk.sdk_wrapper", kVar.getF8014n(), linkedHashMapI);
        a.a("ossdk.sdk_wrapper_version", kVar.getF8015o(), linkedHashMapI);
        String f8016p = kVar.getF8016p();
        Intrinsics.checkNotNullParameter(linkedHashMapI, "<this>");
        Intrinsics.checkNotNullParameter("ossdk.kotlin_version", Constants.KEY);
        if (f8016p != null && !StringsKt.G(f8016p)) {
            linkedHashMapI.put("ossdk.kotlin_version", f8016p);
        }
        for (Map.Entry<String, String> entry : kVar.m().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            Intrinsics.checkNotNullParameter(key, "key");
            String string = StringsKt.X(key).toString();
            while (n.q(string, "ossdk.", false)) {
                String strSubstring = string.substring(6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                string = StringsKt.X(strSubstring).toString();
            }
            if (string.length() != 0 && !a.f1190a.contains(string) && value != null && !StringsKt.G(value)) {
                linkedHashMapI.put("ossdk.".concat(string), value);
            }
        }
        return I.o(linkedHashMapI);
    }
}
