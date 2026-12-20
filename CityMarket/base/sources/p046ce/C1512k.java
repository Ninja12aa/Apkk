package p046ce;

import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.M;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.storage.h;
import p378xd.p;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: ce.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ClassDeserializer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C1512k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f16793c = new b(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Set<p174kotlin.reflect.jvm.internal.impl.name.b> f16794d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final C1514m f16795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f16796b;

    /* JADX INFO: renamed from: ce.k$a */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p174kotlin.reflect.jvm.internal.impl.name.b f16797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final C1509h f16798b;

        public a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, @Nullable C1509h c1509h) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.f16797a = classId;
            this.f16798b = c1509h;
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof a) {
                if (Intrinsics.a(this.f16797a, ((a) obj).f16797a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f16797a.hashCode();
        }
    }

    /* JADX INFO: renamed from: ce.k$b */
    /* JADX INFO: compiled from: ClassDeserializer.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        c cVarG = p.a.f37494d.g();
        aVar.getClass();
        f16794d = M.b(kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarG));
    }

    public C1512k(@NotNull C1514m components) {
        Intrinsics.checkNotNullParameter(components, "components");
        this.f16795a = components;
        this.f16796b = components.f16802a.i(new C1511j(this));
    }

    @Nullable
    public final InterfaceC3364b a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, @Nullable C1509h c1509h) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return (InterfaceC3364b) this.f16796b.invoke(new a(classId, c1509h));
    }
}
