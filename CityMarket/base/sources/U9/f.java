package U9;

import Je.A;
import Je.B;
import Je.C0875b;
import Je.C0877d;
import Je.D;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: FeatureFlagsJsonParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LU9/f;", "", "<init>", "()V", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final f f8353a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Je.r f8354b = Je.s.a(a.f8355a);

    /* JADX INFO: compiled from: FeatureFlagsJsonParser.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LJe/d;", "", "invoke", "(LJe/d;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<C0877d, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f8355a = new a();

        public a() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(C0877d c0877d) {
            C0877d Json = c0877d;
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.f4055c = true;
            Json.f4056d = false;
            Json.f4066n = false;
            Json.f4057e = false;
            return Unit.f31176a;
        }
    }

    private f() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    public static q a(A a10) {
        LinkedHashMap linkedHashMap;
        A element;
        Pair pair;
        String f4095c;
        String string;
        Je.h hVar = (Je.h) a10.get("features");
        if (hVar == null) {
            return null;
        }
        C0875b c0875b = hVar instanceof C0875b ? (C0875b) hVar : null;
        if (c0875b == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<Je.h> list = c0875b.f4047a;
        for (Je.h hVar2 : list) {
            D d10 = hVar2 instanceof D ? (D) hVar2 : null;
            if (d10 == null) {
                pair = null;
            } else {
                if (!d10.getF4093a()) {
                    d10 = null;
                }
                if (d10 == null || (f4095c = d10.getF4095c()) == null || (string = StringsKt.X(f4095c).toString()) == null) {
                    pair = null;
                } else {
                    if (string.length() <= 0) {
                        string = null;
                    }
                    if (string != null) {
                        pair = new Pair(string, b.a(string));
                    } else {
                        pair = null;
                    }
                }
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (hashSet.add((String) ((Pair) obj).f31175b)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            if (list.isEmpty()) {
                return new q(EmptyList.f31207a, null);
            }
            return null;
        }
        ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add((String) ((Pair) it.next()).f31175b);
        }
        B b10 = new B();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            linkedHashMap = b10.f4035a;
            if (!zHasNext) {
                break;
            }
            Pair pair2 = (Pair) it2.next();
            String str = (String) pair2.f31174a;
            String key = (String) pair2.f31175b;
            f8353a.getClass();
            Iterator it3 = p174kotlin.collections.p.g(str, key).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    Iterator<Map.Entry<String, Je.h>> it4 = a10.f4034a.entrySet().iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            element = null;
                            break;
                        }
                        Map.Entry<String, Je.h> next = it4.next();
                        String key2 = next.getKey();
                        Je.h value = next.getValue();
                        if (!Intrinsics.a(key2, "features") && p174kotlin.text.n.j(key2, str, true) && (value instanceof A)) {
                            element = (A) value;
                            break;
                        }
                    }
                } else {
                    String str2 = (String) it3.next();
                    if (!Intrinsics.a(str2, "features")) {
                        Je.h hVar3 = (Je.h) a10.get(str2);
                        if (hVar3 instanceof A) {
                            element = (A) hVar3;
                            break;
                        }
                    }
                }
            }
            if (element != null) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(element, "element");
            }
        }
        A a11 = new A(linkedHashMap);
        return new q(arrayList3, a11.f4034a.isEmpty() ? null : f8354b.b(Je.h.INSTANCE.serializer(), a11));
    }
}
