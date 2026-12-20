package Zd;

import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptySet;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface l extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f10411a = a.f10412a;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10412a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final k f10413b = k.f10410a;

        private a() {
        }
    }

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class b extends m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public static final b f10414b = new b();

        private b() {
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
            return EmptySet.f31178a;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
            return EmptySet.f31178a;
        }

        @Override // Zd.m, Zd.l
        @NotNull
        public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
            return EmptySet.f31178a;
        }
    }

    @NotNull
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> a();

    @NotNull
    Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull NoLookupLocation noLookupLocation);

    @NotNull
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> c();

    @Nullable
    Set<p174kotlin.reflect.jvm.internal.impl.name.f> e();

    @NotNull
    Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Gd.b bVar);
}
