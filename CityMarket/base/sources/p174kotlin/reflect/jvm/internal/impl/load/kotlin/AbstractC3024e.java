package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Qd.b;
import Rd.e;
import Rd.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.InterfaceC1505d;
import p046ce.M;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.g;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p378xd.r;
import p394yd.T;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractBinaryClassAnnotationAndConstantLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3024e<A, C> extends AbstractBinaryClassAnnotationLoader<A, C3027h<? extends A, ? extends C>> implements InterfaceC1505d<A, C> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f31742d = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final g<x, C3027h<A, C>> f31743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3024e(@NotNull n storageManager, @NotNull v kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f31743c = storageManager.h(new C3020a(this));
    }

    @Override // p046ce.InterfaceC1505d
    @Nullable
    public final C a(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto, @NotNull P expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return u(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, C3022c.f31734a);
    }

    @Override // p046ce.InterfaceC1505d
    @Nullable
    public final C d(@NotNull M container, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.g proto, @NotNull P expectedType) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(expectedType, "expectedType");
        return u(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, C3021b.f31733a);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    public final C3027h n(x binaryClass) {
        Intrinsics.checkNotNullParameter(binaryClass, "binaryClass");
        return (C3027h) ((LockBasedStorageManager.k) this.f31743c).invoke(binaryClass);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    public final C u(M container, p174kotlin.reflect.jvm.internal.impl.metadata.g gVar, AnnotatedCallableKind annotatedCallableKind, P p10, Function2<? super C3027h<? extends A, ? extends C>, ? super A, ? extends C> function2) {
        C cInvoke;
        Boolean boolC = b.f6363B.c(gVar.f32193d);
        boolean zD = h.d(gVar);
        e eVarP = p();
        AbstractBinaryClassAnnotationLoader.f31713b.getClass();
        x xVarA = AbstractBinaryClassAnnotationLoader.b.a(container, true, true, boolC, zD, this.f31714a, eVarP);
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
        if (xVarA == null) {
            return null;
        }
        e eVar = xVarA.a().f31750b;
        p.f31806b.getClass();
        e version = p.f31810f;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(version, "version");
        A aO = AbstractBinaryClassAnnotationLoader.o(gVar, container.f16744a, container.f16745b, annotatedCallableKind, eVar.a(version.f6358b, version.f6359c, version.f6360d));
        if (aO == null || (cInvoke = function2.invoke((Object) ((LockBasedStorageManager.k) this.f31743c).invoke(xVarA), aO)) == null) {
            return null;
        }
        return r.a(p10) ? (C) v(cInvoke) : cInvoke;
    }

    @Nullable
    public abstract p174kotlin.reflect.jvm.internal.impl.resolve.constants.g v(@NotNull Object obj);
}
