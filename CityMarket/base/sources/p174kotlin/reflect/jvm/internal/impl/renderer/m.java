package p174kotlin.reflect.jvm.internal.impl.renderer;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p394yd.f0;

/* JADX INFO: compiled from: DescriptorRenderer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f32543a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final t f32544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final t f32545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final t f32546d;

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public static final class a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.renderer.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public /* synthetic */ class C0408a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f32547a;

            static {
                int[] iArr = new int[ClassKind.values().length];
                try {
                    iArr[ClassKind.CLASS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ClassKind.INTERFACE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ClassKind.ENUM_CLASS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ClassKind.OBJECT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ClassKind.ENUM_ENTRY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f32547a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static t a(@NotNull Function1 changeOptions) {
            Intrinsics.checkNotNullParameter(changeOptions, "changeOptions");
            y yVar = new y();
            changeOptions.invoke(yVar);
            yVar.f32590a = true;
            return new t(yVar);
        }
    }

    /* JADX INFO: compiled from: DescriptorRenderer.kt */
    public interface b {

        /* JADX INFO: compiled from: DescriptorRenderer.kt */
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final a f32548a = new a();

            private a() {
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void a(@NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append("(");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void b(@NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                builder.append(")");
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void c(@NotNull f0 parameter, int i10, int i11, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
                if (i10 != i11 - 1) {
                    builder.append(", ");
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.renderer.m.b
            public final void d(@NotNull f0 parameter, @NotNull StringBuilder builder) {
                Intrinsics.checkNotNullParameter(parameter, "parameter");
                Intrinsics.checkNotNullParameter(builder, "builder");
            }
        }

        void a(@NotNull StringBuilder sb2);

        void b(@NotNull StringBuilder sb2);

        void c(@NotNull f0 f0Var, int i10, int i11, @NotNull StringBuilder sb2);

        void d(@NotNull f0 f0Var, @NotNull StringBuilder sb2);
    }

    static {
        a.a(C3030b.f32532a);
        a.a(d.f32534a);
        a.a(e.f32535a);
        a.a(f.f32536a);
        a.a(g.f32537a);
        a.a(h.f32538a);
        f32544b = a.a(i.f32539a);
        a.a(j.f32540a);
        f32545c = a.a(k.f32541a);
        f32546d = a.a(l.f32542a);
        a.a(c.f32533a);
    }
}
