package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p092fd.b;
import p093fe.i;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p378xd.j;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class IntegerLiteralTypeConstructor implements p0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Companion f32632f = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f32633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f32634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Set<P> f32635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y f32636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f32637e;

    /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
    public static final class Companion {

        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public enum Mode {
            COMMON_SUPER_TYPE,
            INTERSECTION_TYPE;

            private static final /* synthetic */ p092fd.a $ENTRIES = b.a(values());
        }

        /* JADX INFO: compiled from: IntegerLiteralTypeConstructor.kt */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32638a;

            static {
                int[] iArr = new int[Mode.values().length];
                try {
                    iArr[Mode.COMMON_SUPER_TYPE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Mode.INTERSECTION_TYPE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f32638a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v16, types: [kotlin.reflect.jvm.internal.impl.types.Y] */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, kotlin.reflect.jvm.internal.impl.types.P, kotlin.reflect.jvm.internal.impl.types.Y] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v1 */
        @Nullable
        public static Y a(@NotNull ArrayList types) {
            LinkedHashSet linkedHashSetL;
            Intrinsics.checkNotNullParameter(types, "types");
            Mode mode = Mode.INTERSECTION_TYPE;
            if (types.isEmpty()) {
                return null;
            }
            Iterator it = types.iterator();
            if (!it.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            ?? next = it.next();
            while (it.hasNext()) {
                Y y10 = (Y) it.next();
                next = (Y) next;
                IntegerLiteralTypeConstructor.f32632f.getClass();
                if (next != 0 && y10 != null) {
                    p0 p0VarM0 = next.M0();
                    p0 p0VarM1 = y10.M0();
                    boolean z10 = p0VarM0 instanceof IntegerLiteralTypeConstructor;
                    if (z10 && (p0VarM1 instanceof IntegerLiteralTypeConstructor)) {
                        IntegerLiteralTypeConstructor integerLiteralTypeConstructor = (IntegerLiteralTypeConstructor) p0VarM0;
                        IntegerLiteralTypeConstructor integerLiteralTypeConstructor2 = (IntegerLiteralTypeConstructor) p0VarM1;
                        int i10 = a.f32638a[mode.ordinal()];
                        if (i10 == 1) {
                            linkedHashSetL = CollectionsKt.L(integerLiteralTypeConstructor.f32635c, integerLiteralTypeConstructor2.f32635c);
                        } else {
                            if (i10 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Set<P> set = integerLiteralTypeConstructor.f32635c;
                            Set<P> other = integerLiteralTypeConstructor2.f32635c;
                            Intrinsics.checkNotNullParameter(set, "<this>");
                            Intrinsics.checkNotNullParameter(other, "other");
                            linkedHashSetL = CollectionsKt.k0(set);
                            u.q(other, linkedHashSetL);
                        }
                        IntegerLiteralTypeConstructor constructor = new IntegerLiteralTypeConstructor(integerLiteralTypeConstructor.f32633a, integerLiteralTypeConstructor.f32634b, linkedHashSetL, null);
                        o0.f32825b.getClass();
                        o0 attributes = o0.f32826c;
                        T t10 = T.f32717a;
                        Intrinsics.checkNotNullParameter(attributes, "attributes");
                        Intrinsics.checkNotNullParameter(constructor, "constructor");
                        next = T.g(constructor, EmptyList.f31207a, attributes, false, i.a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
                    } else if (z10) {
                        if (!((IntegerLiteralTypeConstructor) p0VarM0).f32635c.contains(y10)) {
                            y10 = null;
                        }
                        next = y10;
                    } else if (!(p0VarM1 instanceof IntegerLiteralTypeConstructor) || !((IntegerLiteralTypeConstructor) p0VarM1).f32635c.contains(next)) {
                    }
                }
                next = 0;
            }
            return (Y) next;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private IntegerLiteralTypeConstructor(long j10, InterfaceC3385x interfaceC3385x, Set<? extends P> set) {
        o0.f32825b.getClass();
        o0 attributes = o0.f32826c;
        T t10 = T.f32717a;
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(this, "constructor");
        this.f32636d = T.g(this, EmptyList.f31207a, attributes, false, i.a(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
        this.f32637e = m.b(new o(this));
        this.f32633a = j10;
        this.f32634b = interfaceC3385x;
        this.f32635c = set;
    }

    public /* synthetic */ IntegerLiteralTypeConstructor(long j10, InterfaceC3385x interfaceC3385x, Set set, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, interfaceC3385x, set);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final List<p394yd.Y> getParameters() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final Collection<P> n() {
        return (List) this.f32637e.getValue();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @NotNull
    public final j p() {
        return this.f32634b.p();
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    @Nullable
    public final InterfaceC3366d q() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.p0
    public final boolean r() {
        return false;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntegerLiteralType");
        sb2.append("[" + CollectionsKt.N(this.f32635c, ",", null, null, 0, p.f32650a, 30) + ']');
        return sb2.toString();
    }
}
