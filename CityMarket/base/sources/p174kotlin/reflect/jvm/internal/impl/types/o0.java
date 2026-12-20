package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import p173ke.d;
import p173ke.e;
import p173ke.i;
import p173ke.o;
import p173ke.y;
import p173ke.z;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.c;

/* JADX INFO: compiled from: TypeAttributes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o0 extends e<m0<?>, m0<?>> implements Iterable<m0<?>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f32825b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final o0 f32826c = new o0(EmptyList.f31207a);

    /* JADX INFO: compiled from: TypeAttributes.kt */
    public static final class a extends z<m0<?>, m0<?>> {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static o0 a(@NotNull List attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return attributes.isEmpty() ? o0.f32826c : new o0(attributes, null);
        }

        public final int b(@NotNull ConcurrentHashMap concurrentHashMap, @NotNull String key, @NotNull y compute) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(compute, "compute");
            Integer num = (Integer) concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) objInvoke).intValue()));
                        iIntValue = ((Number) objInvoke).intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private o0(List<? extends m0<?>> list) {
        for (m0<?> value : list) {
            c<? extends T> tClass = value.b();
            Intrinsics.checkNotNullParameter(tClass, "tClass");
            Intrinsics.checkNotNullParameter(value, "value");
            String keyQualifiedName = tClass.p();
            Intrinsics.c(keyQualifiedName);
            Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
            Intrinsics.checkNotNullParameter(value, "value");
            a aVarC = c();
            aVarC.getClass();
            Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
            int iB = aVarC.b(aVarC.f31172a, keyQualifiedName, new y(aVarC));
            int iB2 = this.f31111a.b();
            if (iB2 != 0) {
                if (iB2 == 1) {
                    p219nd.a aVar = this.f31111a;
                    try {
                        Intrinsics.d(aVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                        o oVar = (o) aVar;
                        int i10 = oVar.f31133b;
                        if (i10 == iB) {
                            this.f31111a = new o(value, iB);
                        } else {
                            d dVar = new d();
                            this.f31111a = dVar;
                            dVar.c(i10, oVar.f31132a);
                        }
                    } catch (ClassCastException e10) {
                        throw new IllegalStateException(d(aVar, 1, "OneElementArrayMap"), e10);
                    }
                }
                this.f31111a.c(iB, value);
            } else {
                p219nd.a aVar2 = this.f31111a;
                if (!(aVar2 instanceof i)) {
                    throw new IllegalStateException(d(aVar2, 0, "EmptyArrayMap"));
                }
                this.f31111a = new o(value, iB);
            }
        }
    }

    public /* synthetic */ o0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this((List<? extends m0<?>>) list);
    }

    private o0(m0<?> m0Var) {
        this((List<? extends m0<?>>) C2979o.c(m0Var));
    }

    @Override // p173ke.AbstractC2973a
    @NotNull
    public final a c() {
        return f32825b;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @NotNull
    public final o0 e(@NotNull C3059q attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        c<? extends C3059q> kClass = attribute.b();
        a aVar = f32825b;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        String keyQualifiedName = kClass.p();
        Intrinsics.c(keyQualifiedName);
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        if (this.f31111a.get(aVar.b(aVar.f31172a, keyQualifiedName, new y(aVar))) != null) {
            return this;
        }
        return isEmpty() ? new o0(attribute) : a.a(CollectionsKt.W(attribute, CollectionsKt.i0(this)));
    }
}
