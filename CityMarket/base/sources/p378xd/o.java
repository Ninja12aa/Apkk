package p378xd;

import android.support.v4.media.session.c;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.j;
import p394yd.B;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: ReflectionTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final b f37439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f37440e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final B f37441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f37442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f37443c;

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f37444a;

        public a(int i10) {
            this.f37444a = i10;
        }
    }

    /* JADX INFO: compiled from: ReflectionTypes.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        p174kotlin.jvm.internal.B b10 = new p174kotlin.jvm.internal.B(o.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0);
        K k10 = J.f31221a;
        f37440e = new j[]{k10.f(b10), c.p(o.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10), c.p(o.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0, k10)};
        f37439d = new b(null);
    }

    public o(@NotNull InterfaceC3385x module, @NotNull B notFoundClasses) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        this.f37441a = notFoundClasses;
        this.f37442b = m.a(LazyThreadSafetyMode.PUBLICATION, new n(module));
        this.f37443c = new a(1);
        new a(1);
        new a(1);
        new a(2);
        new a(3);
        new a(1);
        new a(2);
        new a(3);
    }
}
