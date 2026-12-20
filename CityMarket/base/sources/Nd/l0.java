package Nd;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterable;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f5216a = new LinkedHashMap();

    /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f5217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ l0 f5218b;

        /* JADX INFO: renamed from: Nd.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
        public final class C0072a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final String f5219a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            public final String f5220b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @NotNull
            public final ArrayList f5221c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            @NotNull
            public Pair<String, n0> f5222d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ a f5223e;

            public C0072a(@NotNull a aVar, @Nullable String functionName, String str) {
                Intrinsics.checkNotNullParameter(functionName, "functionName");
                this.f5223e = aVar;
                this.f5219a = functionName;
                this.f5220b = str;
                this.f5221c = new ArrayList();
                this.f5222d = new Pair<>("V", null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void a(@NotNull String type, @NotNull C0932h... qualifiers) {
                n0 n0Var;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                ArrayList arrayList = this.f5221c;
                if (qualifiers.length == 0) {
                    n0Var = null;
                } else {
                    Intrinsics.checkNotNullParameter(qualifiers, "<this>");
                    IndexingIterable indexingIterable = new IndexingIterable(new Ie.V(qualifiers, 10));
                    int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(indexingIterable, 10));
                    if (iC < 16) {
                        iC = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                    Iterator it = indexingIterable.iterator();
                    while (true) {
                        IndexingIterator indexingIterator = (IndexingIterator) it;
                        if (!indexingIterator.f31180a.hasNext()) {
                            break;
                        }
                        IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                        linkedHashMap.put(Integer.valueOf(indexedValue.f31182a), (C0932h) indexedValue.f31183b);
                    }
                    n0Var = new n0(linkedHashMap);
                }
                arrayList.add(new Pair(type, n0Var));
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void b(@NotNull String type, @NotNull C0932h... qualifiers) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                Intrinsics.checkNotNullParameter(qualifiers, "<this>");
                IndexingIterable indexingIterable = new IndexingIterable(new Ie.V(qualifiers, 10));
                int iC = p174kotlin.collections.H.c(p174kotlin.collections.q.m(indexingIterable, 10));
                if (iC < 16) {
                    iC = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
                Iterator it = indexingIterable.iterator();
                while (true) {
                    IndexingIterator indexingIterator = (IndexingIterator) it;
                    if (!indexingIterator.f31180a.hasNext()) {
                        this.f5222d = new Pair<>(type, new n0(linkedHashMap));
                        return;
                    } else {
                        IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                        linkedHashMap.put(Integer.valueOf(indexedValue.f31182a), (C0932h) indexedValue.f31183b);
                    }
                }
            }

            public final void c(@NotNull JvmPrimitiveType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                String desc = type.getDesc();
                Intrinsics.checkNotNullExpressionValue(desc, "getDesc(...)");
                this.f5222d = new Pair<>(desc, null);
            }
        }

        public a(@NotNull l0 l0Var, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f5218b = l0Var;
            this.f5217a = className;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(@NotNull String name, @Nullable String str, @NotNull Function1<? super C0072a, Unit> block) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(block, "block");
            LinkedHashMap linkedHashMap = this.f5218b.f5216a;
            C0072a c0072a = new C0072a(this, name, str);
            block.invoke(c0072a);
            p174kotlin.reflect.jvm.internal.impl.load.kotlin.F f10 = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.f31718a;
            String str2 = c0072a.f5223e.f5217a;
            ArrayList arrayList = c0072a.f5221c;
            ArrayList parameters = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                parameters.add((String) ((Pair) it.next()).f31174a);
            }
            String ret = c0072a.f5222d.f31174a;
            f10.getClass();
            String name2 = c0072a.f5219a;
            Intrinsics.checkNotNullParameter(name2, "name");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Intrinsics.checkNotNullParameter(ret, "ret");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(name2);
            sb2.append('(');
            sb2.append(CollectionsKt.N(parameters, "", null, null, 0, p174kotlin.reflect.jvm.internal.impl.load.kotlin.E.f31717a, 30));
            sb2.append(')');
            if (ret.length() > 1) {
                ret = Dc.a.j(';', "L", ret);
            }
            sb2.append(ret);
            String strH = p174kotlin.reflect.jvm.internal.impl.load.kotlin.F.h(str2, sb2.toString());
            n0 n0Var = c0072a.f5222d.f31175b;
            ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((n0) ((Pair) it2.next()).f31175b);
            }
            Pair pair = new Pair(strH, new e0(n0Var, arrayList2, c0072a.f5220b));
            linkedHashMap.put(pair.f31174a, pair.f31175b);
        }
    }
}
