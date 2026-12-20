package L7;

import android.app.Application;
import io.flutter.embedding.engine.dart.DartExecutor;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4559a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f4562d;

    public /* synthetic */ h(k kVar, String str, String str2, T0.f.a aVar) {
        this.f4560b = str;
        this.f4561c = str2;
        this.f4562d = aVar;
    }

    public /* synthetic */ h(String str, String str2, p180l4.d dVar) {
        this.f4562d = dVar;
        this.f4560b = str;
        this.f4561c = str2;
    }

    public /* synthetic */ h(p225o3.b bVar, Function1 function1, A3.h hVar) {
        this.f4560b = bVar;
        this.f4561c = function1;
        this.f4562d = hVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0087  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        List<String> list;
        Object obj2 = this.f4562d;
        Object obj3 = this.f4561c;
        Object obj4 = this.f4560b;
        switch (this.f4559a) {
            case 0:
                T0.b bVar = (T0.b) obj;
                T0.f.a<Long> aVar = k.f4566b;
                T0.f.a<String> key = k.f4568d;
                String str = "";
                String str2 = (String) obj4;
                T0.f.a<?> key2 = (T0.f.a) obj2;
                if (((String) D7.h.a(bVar, key, "")).equals(str2)) {
                    T0.f.a aVarC = k.c(bVar, str2);
                    if (aVarC == null) {
                        return null;
                    }
                    if (aVarC.f7915a.equals((String) obj3)) {
                        return null;
                    }
                    k.d(bVar, str2);
                    HashSet hashSet = new HashSet((Collection) D7.h.a(bVar, key2, new HashSet()));
                    hashSet.add(str2);
                    Intrinsics.checkNotNullParameter(key2, "key");
                    bVar.f(key2, hashSet);
                    return null;
                }
                T0.f.a<Long> key3 = k.f4567c;
                long jLongValue = ((Long) D7.h.a(bVar, key3, 0L)).longValue();
                if (jLongValue + 1 == 30) {
                    long jLongValue2 = ((Long) D7.h.a(bVar, key3, 0L)).longValue();
                    Set hashSet2 = new HashSet();
                    String str3 = null;
                    for (Map.Entry<T0.f.a<?>, Object> entry : bVar.a().entrySet()) {
                        if (entry.getValue() instanceof Set) {
                            Set<String> set = (Set) entry.getValue();
                            for (String str4 : set) {
                                if (str3 == null || str3.compareTo(str4) > 0) {
                                    str = entry.getKey().f7915a;
                                    hashSet2 = set;
                                    str3 = str4;
                                }
                            }
                        }
                    }
                    HashSet hashSet3 = new HashSet(hashSet2);
                    hashSet3.remove(str3);
                    T0.f.a<Set<String>> key4 = T0.h.d(str);
                    Intrinsics.checkNotNullParameter(key4, "key");
                    bVar.f(key4, hashSet3);
                    long j10 = jLongValue2 - 1;
                    Long lValueOf = Long.valueOf(j10);
                    Intrinsics.checkNotNullParameter(key3, "key");
                    bVar.f(key3, lValueOf);
                    jLongValue = j10;
                }
                HashSet hashSet4 = new HashSet((Collection) D7.h.a(bVar, key2, new HashSet()));
                hashSet4.add(str2);
                bVar.getClass();
                Intrinsics.checkNotNullParameter(key2, "key");
                bVar.f(key2, hashSet4);
                Long lValueOf2 = Long.valueOf(jLongValue + 1);
                Intrinsics.checkNotNullParameter(key3, "key");
                bVar.f(key3, lValueOf2);
                Intrinsics.checkNotNullParameter(key, "key");
                bVar.f(key, str2);
                return null;
            case 1:
                R3.b it = (R3.b) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                ((p180l4.d) obj2).getClass();
                String str5 = it.f6468a;
                Locale locale = Locale.ROOT;
                String lowerCase = str5.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((String) obj4).toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!Intrinsics.a(lowerCase, lowerCase2) || (list = it.f6478k) == null) {
                    z10 = false;
                } else {
                    String lowerCase3 = ((String) obj3).toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (list.contains(lowerCase3)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            default:
                DartExecutor dartExecutor = (DartExecutor) obj;
                o3.b.a aVar2 = p225o3.b.f33839a;
                Intrinsics.checkNotNullParameter(dartExecutor, "dartExecutor");
                p400z3.c.f38245a.getClass();
                if (z3.c.a.f38247b != null) {
                    ((p400z3.b) p400z3.d.a()).j(dartExecutor);
                } else {
                    Application application = ((p225o3.b) obj4).getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    p400z3.d.b(new p400z3.b(application, dartExecutor));
                }
                ((Function1) obj3).invoke((A3.h) obj2);
                return Unit.f31176a;
        }
    }
}
