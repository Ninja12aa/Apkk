package p174kotlin.reflect.jvm.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt___CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.renderer.m;
import p174kotlin.reflect.jvm.internal.impl.renderer.t;
import p394yd.M;
import p394yd.P;
import p394yd.f0;

/* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlin/reflect/jvm/internal/c1;", "", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c1 f31399a = new c1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final t f31400b = m.f32544b;

    /* JADX INFO: compiled from: ReflectionObjectRenderer.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31401a;

        static {
            int[] iArr = new int[KParameter.Kind.values().length];
            try {
                iArr[KParameter.Kind.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KParameter.Kind.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KParameter.Kind.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31401a = iArr;
        }
    }

    private c1() {
    }

    public static void a(StringBuilder sb2, CallableMemberDescriptor callableMemberDescriptor) {
        P pG = f1.g(callableMemberDescriptor);
        P pL0 = callableMemberDescriptor.l0();
        if (pG != null) {
            p174kotlin.reflect.jvm.internal.impl.types.P type = pG.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(d(type));
            sb2.append(".");
        }
        boolean z10 = (pG == null || pL0 == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        if (pL0 != null) {
            p174kotlin.reflect.jvm.internal.impl.types.P type2 = pL0.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            sb2.append(d(type2));
            sb2.append(".");
        }
        if (z10) {
            sb2.append(")");
        }
    }

    @NotNull
    public static String b(@NotNull e descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        f31399a.getClass();
        a(sb2, descriptor);
        f name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(f31400b.O(name, true));
        List<f0> listH = descriptor.h();
        Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.x(listH, sb2, ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) != 0 ? "" : ")", -1, "...", (124 & 64) != 0 ? null : a1.f31394a);
        sb2.append(": ");
        p174kotlin.reflect.jvm.internal.impl.types.P returnType = descriptor.getReturnType();
        Intrinsics.c(returnType);
        sb2.append(d(returnType));
        return sb2.toString();
    }

    @NotNull
    public static String c(@NotNull M descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.j0() ? "var " : "val ");
        f31399a.getClass();
        a(sb2, descriptor);
        f name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(f31400b.O(name, true));
        sb2.append(": ");
        p174kotlin.reflect.jvm.internal.impl.types.P type = descriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(d(type));
        return sb2.toString();
    }

    @NotNull
    public static String d(@NotNull p174kotlin.reflect.jvm.internal.impl.types.P type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return f31400b.X(type);
    }
}
