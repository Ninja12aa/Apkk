package p046ce;

import Qd.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p030be.a;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Annotation;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;

/* JADX INFO: renamed from: ce.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1502a<A> implements InterfaceC1508g<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f16776a;

    /* JADX INFO: renamed from: ce.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractAnnotationLoader.kt */
    public /* synthetic */ class C0218a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f16777a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16777a = iArr;
        }
    }

    public AbstractC1502a(@NotNull a protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.f16776a = protocol;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> b(@NotNull M container, @NotNull g proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        h.f<g, List<ProtoBuf$Annotation>> fVar = this.f16776a.f16402j;
        List list = fVar != null ? (List) proto.l(fVar) : null;
        if (list == null) {
            list = EmptyList.f31207a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList c(@NotNull ProtoBuf$TypeParameter proto, @NotNull c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.l(this.f16776a.f16408p);
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> e(@NotNull M container, @NotNull g proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        h.f<g, List<ProtoBuf$Annotation>> fVar = this.f16776a.f16403k;
        List list = fVar != null ? (List) proto.l(fVar) : null;
        if (list == null) {
            list = EmptyList.f31207a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> f(@NotNull M container, @NotNull p callableProto, @NotNull AnnotatedCallableKind kind, int i10, @NotNull k proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Iterable iterable = (List) proto.l(this.f16776a.f16406n);
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList g(@NotNull ProtoBuf$Type proto, @NotNull c nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Iterable iterable = (List) proto.l(this.f16776a.f16407o);
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> h(@NotNull M container, @NotNull p proto, @NotNull AnnotatedCallableKind kind) {
        List list;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean z10 = proto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.a;
        a aVar = this.f16776a;
        if (z10) {
            list = (List) ((p174kotlin.reflect.jvm.internal.impl.metadata.a) proto).l(aVar.f16394b);
        } else if (proto instanceof d) {
            list = (List) ((d) proto).l(aVar.f16396d);
        } else {
            if (!(proto instanceof g)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0218a.f16777a[kind.ordinal()];
            if (i10 == 1) {
                list = (List) ((g) proto).l(aVar.f16398f);
            } else if (i10 == 2) {
                list = (List) ((g) proto).l(aVar.f16399g);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                list = (List) ((g) proto).l(aVar.f16400h);
            }
        }
        if (list == null) {
            list = EmptyList.f31207a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> i(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.c proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Iterable iterable = (List) proto.l(this.f16776a.f16404l);
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final List<A> j(@NotNull M container, @NotNull p proto, @NotNull AnnotatedCallableKind kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        boolean z10 = proto instanceof d;
        List list = null;
        a aVar = this.f16776a;
        if (z10) {
            h.f<d, List<ProtoBuf$Annotation>> fVar = aVar.f16397e;
            if (fVar != null) {
                list = (List) ((d) proto).l(fVar);
            }
        } else {
            if (!(proto instanceof g)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i10 = C0218a.f16777a[kind.ordinal()];
            if (i10 != 1 && i10 != 2 && i10 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            h.f<g, List<ProtoBuf$Annotation>> fVar2 = aVar.f16401i;
            if (fVar2 != null) {
                list = (List) ((g) proto).l(fVar2);
            }
        }
        if (list == null) {
            list = EmptyList.f31207a;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }

    @Override // p046ce.InterfaceC1508g
    @NotNull
    public final ArrayList k(@NotNull M.a container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Iterable iterable = (List) container.f16747d.l(this.f16776a.f16395c);
        if (iterable == null) {
            iterable = EmptyList.f31207a;
        }
        Iterable iterable2 = iterable;
        ArrayList arrayList = new ArrayList(q.m(iterable2, 10));
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1506e) this).l((ProtoBuf$Annotation) it.next(), container.f16744a));
        }
        return arrayList;
    }
}
