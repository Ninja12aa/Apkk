package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Qd.g;
import Rd.d;
import Rd.e;
import Rd.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.InterfaceC1508g;
import p046ce.M;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p394yd.T;

/* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends a<? extends A>> implements InterfaceC1508g<A> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final b f31713b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f31714a;

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public enum PropertyRelatedElement {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());
    }

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static abstract class a<A> {
    }

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public static x a(@NotNull M container, boolean z10, boolean z11, @Nullable Boolean bool, boolean z12, @NotNull v kotlinClassFinder, @NotNull e jvmMetadataVersion) {
            M.a aVar;
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.checkNotNullParameter(jvmMetadataVersion, "jvmMetadataVersion");
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof M.a) {
                    M.a aVar2 = (M.a) container;
                    if (aVar2.f16750g == ProtoBuf$Class.Kind.INTERFACE) {
                        f fVarJ = f.j("DefaultImpls");
                        Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                        return w.a(kotlinClassFinder, aVar2.f16749f.d(fVarJ), jvmMetadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof M.b)) {
                    T t10 = container.f16746c;
                    s sVar = t10 instanceof s ? (s) t10 : null;
                    Xd.c cVar = sVar != null ? sVar.f31816c : null;
                    if (cVar != null) {
                        kotlin.reflect.jvm.internal.impl.name.b.a aVar3 = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
                        String strE = cVar.e();
                        Intrinsics.checkNotNullExpressionValue(strE, "getInternalName(...)");
                        p174kotlin.reflect.jvm.internal.impl.name.c cVar2 = new p174kotlin.reflect.jvm.internal.impl.name.c(n.n(strE, '/', '.'));
                        aVar3.getClass();
                        return w.a(kotlinClassFinder, kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar2), jvmMetadataVersion);
                    }
                }
            }
            if (z11 && (container instanceof M.a)) {
                M.a aVar4 = (M.a) container;
                if (aVar4.f16750g == ProtoBuf$Class.Kind.COMPANION_OBJECT && (aVar = aVar4.f16748e) != null) {
                    ProtoBuf$Class.Kind kind = ProtoBuf$Class.Kind.CLASS;
                    ProtoBuf$Class.Kind kind2 = aVar.f16750g;
                    if (kind2 == kind || kind2 == ProtoBuf$Class.Kind.ENUM_CLASS || (z12 && (kind2 == ProtoBuf$Class.Kind.INTERFACE || kind2 == ProtoBuf$Class.Kind.ANNOTATION_CLASS))) {
                        T t11 = aVar.f16746c;
                        z zVar = t11 instanceof z ? (z) t11 : null;
                        if (zVar != null) {
                            return zVar.f31834b;
                        }
                        return null;
                    }
                }
            }
            if (container instanceof M.b) {
                T t12 = container.f16746c;
                if (t12 instanceof s) {
                    Intrinsics.d(t12, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
                    s sVar2 = (s) t12;
                    x xVar = sVar2.f31817d;
                    return xVar == null ? w.a(kotlinClassFinder, sVar2.d(), jvmMetadataVersion) : xVar;
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: AbstractBinaryClassAnnotationLoader.kt */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31715a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31715a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(@NotNull v kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f31714a = kotlinClassFinder;
    }

    public static /* synthetic */ List m(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, M m10, A a10, boolean z10, Boolean bool, boolean z11, int i10) {
        boolean z12 = (i10 & 4) != 0 ? false : z10;
        if ((i10 & 16) != 0) {
            bool = null;
        }
        return abstractBinaryClassAnnotationLoader.l(m10, a10, z12, false, bool, (i10 & 32) != 0 ? false : z11);
    }

    @Nullable
    public static A o(@NotNull p proto, @NotNull Qd.c nameResolver, @NotNull g typeTable, @NotNull AnnotatedCallableKind kind, boolean z10) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.a) {
            A.a aVar = A.f31711b;
            h.f6633a.getClass();
            d.b bVarA = h.a((p174kotlin.reflect.jvm.internal.impl.metadata.a) proto, nameResolver, typeTable);
            if (bVarA == null) {
                return null;
            }
            aVar.getClass();
            return A.a.b(bVarA);
        }
        if (proto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.d) {
            A.a aVar2 = A.f31711b;
            h.f6633a.getClass();
            d.b bVarC = h.c((p174kotlin.reflect.jvm.internal.impl.metadata.d) proto, nameResolver, typeTable);
            if (bVarC == null) {
                return null;
            }
            aVar2.getClass();
            return A.a.b(bVarC);
        }
        if (!(proto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.g)) {
            return null;
        }
        kotlin.reflect.jvm.internal.impl.protobuf.h.f<p174kotlin.reflect.jvm.internal.impl.metadata.g, JvmProtoBuf.d> propertySignature = JvmProtoBuf.f32272d;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        JvmProtoBuf.d dVar = (JvmProtoBuf.d) Qd.e.a((kotlin.reflect.jvm.internal.impl.protobuf.h.d) proto, propertySignature);
        if (dVar == null) {
            return null;
        }
        int i10 = c.f31715a[kind.ordinal()];
        if (i10 == 1) {
            if ((dVar.f32340b & 4) != 4) {
                return null;
            }
            A.a aVar3 = A.f31711b;
            JvmProtoBuf.c cVar = dVar.f32343e;
            Intrinsics.checkNotNullExpressionValue(cVar, "getGetter(...)");
            aVar3.getClass();
            return A.a.c(nameResolver, cVar);
        }
        if (i10 != 2) {
            if (i10 != 3) {
                return null;
            }
            return C3026g.a((p174kotlin.reflect.jvm.internal.impl.metadata.g) proto, nameResolver, typeTable, true, true, z10);
        }
        if ((dVar.f32340b & 8) != 8) {
            return null;
        }
        A.a aVar4 = A.f31711b;
        JvmProtoBuf.c cVar2 = dVar.f32344f;
        Intrinsics.checkNotNullExpressionValue(cVar2, "getSetter(...)");
        aVar4.getClass();
        return A.a.c(nameResolver, cVar2);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> b(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return t(container, proto, PropertyRelatedElement.BACKING_FIELD);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList c(@NotNull ProtoBuf$TypeParameter proto, @NotNull Qd.c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objL = proto.l(JvmProtoBuf.f32276h);
        Intrinsics.checkNotNullExpressionValue(objL, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) objL;
        ArrayList arrayList = new ArrayList(q.m(iterable, 10));
        for (ProtoBuf$Annotation proto2 : iterable) {
            Intrinsics.c(proto2);
            Intrinsics.checkNotNullParameter(proto2, "proto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            arrayList.add(((j) this).f31784g.a(proto2, nameResolver));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> e(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return t(container, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> f(@NotNull M container, @NotNull p callableProto, @NotNull AnnotatedCallableKind kind, int i10, @NotNull k proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        int i11 = 0;
        A aO = o(callableProto, container.f16744a, container.f16745b, kind, false);
        if (aO == null) {
            return EmptyList.f31207a;
        }
        if (callableProto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.d) {
            p174kotlin.reflect.jvm.internal.impl.metadata.d dVar = (p174kotlin.reflect.jvm.internal.impl.metadata.d) callableProto;
            Intrinsics.checkNotNullParameter(dVar, "<this>");
            if (dVar.r() || (dVar.f32124c & 64) == 64) {
                i11 = 1;
            }
        } else if (callableProto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.g) {
            p174kotlin.reflect.jvm.internal.impl.metadata.g gVar = (p174kotlin.reflect.jvm.internal.impl.metadata.g) callableProto;
            Intrinsics.checkNotNullParameter(gVar, "<this>");
            if (gVar.r() || (gVar.f32192c & 64) == 64) {
                i11 = 1;
            }
        } else {
            if (!(callableProto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.a)) {
                throw new UnsupportedOperationException("Unsupported message: " + callableProto.getClass());
            }
            M.a aVar = (M.a) container;
            if (aVar.f16750g == ProtoBuf$Class.Kind.ENUM_CLASS) {
                i11 = 2;
            } else if (aVar.f16751h) {
                i11 = 1;
            }
        }
        A.f31711b.getClass();
        return m(this, container, A.a.e(aO, i10 + i11), false, null, false, 60);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList g(@NotNull ProtoBuf$Type proto, @NotNull Qd.c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objL = proto.l(JvmProtoBuf.f32274f);
        Intrinsics.checkNotNullExpressionValue(objL, "getExtension(...)");
        Iterable<ProtoBuf$Annotation> iterable = (Iterable) objL;
        ArrayList arrayList = new ArrayList(q.m(iterable, 10));
        for (ProtoBuf$Annotation proto2 : iterable) {
            Intrinsics.c(proto2);
            Intrinsics.checkNotNullParameter(proto2, "proto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            arrayList.add(((j) this).f31784g.a(proto2, nameResolver));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> h(@NotNull M container, @NotNull p proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return t(container, (p174kotlin.reflect.jvm.internal.impl.metadata.g) proto, PropertyRelatedElement.PROPERTY);
        }
        A aO = o(proto, container.f16744a, container.f16745b, kind, false);
        return aO == null ? EmptyList.f31207a : m(this, container, aO, false, null, false, 60);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> i(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.c proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        A.a aVar = A.f31711b;
        String string = container.f16744a.getString(proto.f32116d);
        String strB = Rd.b.b(((M.a) container).f16749f.b());
        aVar.getClass();
        return m(this, container, A.a.a(string, strB), false, null, false, 60);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> j(@NotNull M container, @NotNull p proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        A aO = o(proto, container.f16744a, container.f16745b, kind, false);
        if (aO == null) {
            return EmptyList.f31207a;
        }
        A.f31711b.getClass();
        return m(this, container, A.a.e(aO, 0), false, null, false, 60);
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList k(@NotNull M.a container) {
        Intrinsics.checkNotNullParameter(container, "container");
        T t10 = container.f16746c;
        z zVar = t10 instanceof z ? (z) t10 : null;
        x kotlinClass = zVar != null ? zVar.f31834b : null;
        if (kotlinClass == null) {
            throw new IllegalStateException(("Class for loading annotations is not found: " + container.f16749f.a()).toString());
        }
        ArrayList arrayList = new ArrayList(1);
        C3025f c3025f = new C3025f(this, arrayList);
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        kotlinClass.c(c3025f);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    public final List<A> l(M container, A a10, boolean z10, boolean z11, Boolean bool, boolean z12) {
        List<A> list;
        e eVarP = p();
        f31713b.getClass();
        x xVarA = b.a(container, z10, z11, bool, z12, this.f31714a, eVarP);
        Intrinsics.checkNotNullParameter(container, "container");
        if (xVarA == null) {
            if (container instanceof M.a) {
                T t10 = ((M.a) container).f16746c;
                z zVar = t10 instanceof z ? (z) t10 : null;
                if (zVar != null) {
                    xVarA = zVar.f31834b;
                } else {
                    xVarA = null;
                }
            } else {
                xVarA = null;
            }
        }
        return (xVarA == null || (list = n(xVarA).f31746a.get(a10)) == null) ? EmptyList.f31207a : list;
    }

    @NotNull
    public abstract C3027h n(@NotNull x xVar);

    @NotNull
    public abstract e p();

    public final boolean q(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId) {
        x klass;
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.e() == null || !Intrinsics.a(classId.f().c(), "Container") || (klass = w.a(this.f31714a, classId, p())) == null) {
            return false;
        }
        p362wd.b.f36916a.getClass();
        Intrinsics.checkNotNullParameter(klass, "klass");
        F f10 = new F();
        klass.c(new p362wd.a(f10));
        return f10.f31217a;
    }

    @Nullable
    public abstract k r(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull T t10, @NotNull List list);

    @Nullable
    public final x.a s(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b annotationClassId, @NotNull Dd.b source, @NotNull List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        p362wd.b.f36916a.getClass();
        if (p362wd.b.f36917b.contains(annotationClassId)) {
            return null;
        }
        return r(annotationClassId, source, result);
    }

    public final List<A> t(M m10, p174kotlin.reflect.jvm.internal.impl.metadata.g gVar, PropertyRelatedElement propertyRelatedElement) {
        Boolean boolC = Qd.b.f6363B.c(gVar.f32193d);
        Intrinsics.checkNotNullExpressionValue(boolC, "get(...)");
        boolean zD = h.d(gVar);
        if (propertyRelatedElement == PropertyRelatedElement.PROPERTY) {
            A a10 = C3026g.a(gVar, m10.f16744a, m10.f16745b, (40 & 8) != 0 ? false : false, (40 & 16) != 0 ? false : true, true);
            return a10 == null ? EmptyList.f31207a : m(this, m10, a10, true, boolC, zD, 8);
        }
        A a11 = C3026g.a(gVar, m10.f16744a, m10.f16745b, (40 & 8) != 0 ? false : true, (40 & 16) != 0 ? false : false, true);
        if (a11 == null) {
            return EmptyList.f31207a;
        }
        return StringsKt.B(a11.f31712a, "$delegate", false) != (propertyRelatedElement == PropertyRelatedElement.DELEGATE_FIELD) ? EmptyList.f31207a : l(m10, a11, true, true, boolC, zD);
    }
}
