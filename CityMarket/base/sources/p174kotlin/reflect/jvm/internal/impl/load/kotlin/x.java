package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import p174kotlin.reflect.jvm.internal.impl.name.f;

/* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface x {

    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface a {
        void a();

        void b(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar2);

        void c(@Nullable f fVar, @Nullable Object obj);

        @Nullable
        a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @Nullable f fVar);

        void e(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar2);

        @Nullable
        b f(@Nullable f fVar);
    }

    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface b {
        void a();

        void b(@Nullable Object obj);

        void c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull f fVar);

        @Nullable
        a d(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar);

        void e(@NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f fVar);
    }

    /* JADX INFO: compiled from: KotlinJvmBinaryClass.kt */
    public interface c {
        void a();

        @Nullable
        a b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b bVar, @NotNull Dd.b bVar2);
    }

    @NotNull
    KotlinClassHeader a();

    void b(@NotNull C3023d c3023d);

    void c(@NotNull c cVar);

    @NotNull
    p174kotlin.reflect.jvm.internal.impl.name.b f();

    @NotNull
    String getLocation();
}
