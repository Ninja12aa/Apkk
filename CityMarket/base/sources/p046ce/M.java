package p046ce;

import Qd.c;
import Qd.g;
import androidx.camera.camera2.pipe.internal.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p394yd.T;

/* JADX INFO: compiled from: ProtoContainer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f16744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f16745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final T f16746c;

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class a extends M {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final ProtoBuf$Class f16747d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final a f16748e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.b f16749f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @NotNull
        public final ProtoBuf$Class.Kind f16750g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f16751h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull ProtoBuf$Class classProto, @NotNull c nameResolver, @NotNull g typeTable, @Nullable T t10, @Nullable a aVar) {
            super(nameResolver, typeTable, t10, null);
            Intrinsics.checkNotNullParameter(classProto, "classProto");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f16747d = classProto;
            this.f16748e = aVar;
            this.f16749f = K.a(nameResolver, classProto.f31900e);
            ProtoBuf$Class.Kind kind = (ProtoBuf$Class.Kind) Qd.b.f6381f.c(classProto.f31899d);
            this.f16750g = kind == null ? ProtoBuf$Class.Kind.CLASS : kind;
            this.f16751h = j.s(Qd.b.f6382g, classProto.f31899d, "get(...)");
            Intrinsics.checkNotNullExpressionValue(Qd.b.f6383h.c(classProto.f31899d), "get(...)");
        }

        @Override // p046ce.M
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.c a() {
            return this.f16749f.a();
        }
    }

    /* JADX INFO: compiled from: ProtoContainer.kt */
    public static final class b extends M {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.c f16752d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull c nameResolver, @NotNull g typeTable, @Nullable T t10) {
            super(nameResolver, typeTable, t10, null);
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(typeTable, "typeTable");
            this.f16752d = fqName;
        }

        @Override // p046ce.M
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.c a() {
            return this.f16752d;
        }
    }

    private M(c cVar, g gVar, T t10) {
        this.f16744a = cVar;
        this.f16745b = gVar;
        this.f16746c = t10;
    }

    public /* synthetic */ M(c cVar, g gVar, T t10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, gVar, t10);
    }

    @NotNull
    public abstract p174kotlin.reflect.jvm.internal.impl.name.c a();

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + ": " + a();
    }
}
