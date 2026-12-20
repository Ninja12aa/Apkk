package Jd;

import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Jd.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeclaredMemberIndex.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0851c {

    /* JADX INFO: renamed from: Jd.c$a */
    /* JADX INFO: compiled from: DeclaredMemberIndex.kt */
    public static final class a implements InterfaceC0851c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f3970a = new a();

        private a() {
        }

        @Override // Jd.InterfaceC0851c
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
            return EmptySet.f31178a;
        }

        @Override // Jd.InterfaceC0851c
        @Nullable
        public final Md.v b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // Jd.InterfaceC0851c
        @Nullable
        public final Md.n c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return null;
        }

        @Override // Jd.InterfaceC0851c
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> d() {
            return EmptySet.f31178a;
        }

        @Override // Jd.InterfaceC0851c
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
            return EmptySet.f31178a;
        }

        @Override // Jd.InterfaceC0851c
        public final Collection f(p174kotlin.reflect.jvm.internal.impl.name.f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return EmptyList.f31207a;
        }
    }

    @NotNull
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> a();

    @Nullable
    Md.v b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar);

    @Nullable
    Md.n c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar);

    @NotNull
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> d();

    @NotNull
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> e();

    @NotNull
    Collection<Md.q> f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar);
}
