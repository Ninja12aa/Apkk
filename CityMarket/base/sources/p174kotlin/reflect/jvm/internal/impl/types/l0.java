package p174kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.X;
import p394yd.Y;
import p409zd.c;

/* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l0 {

    /* JADX INFO: compiled from: TypeAliasExpansionReportStrategy.kt */
    public static final class a implements l0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f32820a = new a();

        private a() {
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.l0
        public final void a(@NotNull X typeAlias) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.l0
        public final void b(@NotNull c annotation) {
            Intrinsics.checkNotNullParameter(annotation, "annotation");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.l0
        public final void c(@NotNull X typeAlias, @NotNull F0 substitutedArgument) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
            Intrinsics.checkNotNullParameter(substitutedArgument, "substitutedArgument");
        }

        @Override // p174kotlin.reflect.jvm.internal.impl.types.l0
        public final void d(@NotNull TypeSubstitutor substitutor, @NotNull P unsubstitutedArgument, @NotNull P argument, @NotNull Y typeParameter) {
            Intrinsics.checkNotNullParameter(substitutor, "substitutor");
            Intrinsics.checkNotNullParameter(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics.checkNotNullParameter(argument, "argument");
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        }
    }

    void a(@NotNull X x10);

    void b(@NotNull c cVar);

    void c(@NotNull X x10, @NotNull F0 f10);

    void d(@NotNull TypeSubstitutor typeSubstitutor, @NotNull P p10, @NotNull P p11, @NotNull Y y10);
}
