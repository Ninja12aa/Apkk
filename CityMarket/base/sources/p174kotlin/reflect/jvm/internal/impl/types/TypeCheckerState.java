package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.e;
import p125he.f;
import p125he.l;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AbstractTypeChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
public class TypeCheckerState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l f32722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AbstractC3057o f32723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final AbstractC3058p f32724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public ArrayDeque<f> f32726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public p220ne.l f32727h;

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());
    }

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public interface a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0411a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f32728a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.a
            public final void a(@NotNull C3048g block) {
                Intrinsics.checkNotNullParameter(block, "block");
                if (this.f32728a) {
                    return;
                }
                this.f32728a = ((Boolean) block.invoke()).booleanValue();
            }
        }

        void a(@NotNull C3048g c3048g);
    }

    /* JADX INFO: compiled from: AbstractTypeChecker.kt */
    public static abstract class b {

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static abstract class a extends b {
            public a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.TypeCheckerState$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class C0412b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final C0412b f32729a = new C0412b();

            private C0412b() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            @NotNull
            public final f a(@NotNull TypeCheckerState state, @NotNull e type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.f32722c.d0(type);
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final c f32730a = new c();

            private c() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            public final f a(TypeCheckerState state, e type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        /* JADX INFO: compiled from: AbstractTypeChecker.kt */
        public static final class d extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final d f32731a = new d();

            private d() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
            @NotNull
            public final f a(@NotNull TypeCheckerState state, @NotNull e type) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(type, "type");
                return state.f32722c.T(type);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public abstract f a(@NotNull TypeCheckerState typeCheckerState, @NotNull e eVar);
    }

    public TypeCheckerState(boolean z10, boolean z11, boolean z12, @NotNull l typeSystemContext, @NotNull AbstractC3057o kotlinTypePreparator, @NotNull AbstractC3058p kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSystemContext, "typeSystemContext");
        Intrinsics.checkNotNullParameter(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f32720a = z10;
        this.f32721b = z11;
        this.f32722c = typeSystemContext;
        this.f32723d = kotlinTypePreparator;
        this.f32724e = kotlinTypeRefiner;
    }

    public final void a() {
        ArrayDeque<f> arrayDeque = this.f32726g;
        Intrinsics.c(arrayDeque);
        arrayDeque.clear();
        p220ne.l lVar = this.f32727h;
        Intrinsics.c(lVar);
        lVar.clear();
    }

    public boolean b(@NotNull e subType, @NotNull e superType) {
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return true;
    }

    public final void c() {
        if (this.f32726g == null) {
            this.f32726g = new ArrayDeque<>(4);
        }
        if (this.f32727h == null) {
            p220ne.l.f33750c.getClass();
            this.f32727h = ne.l.b.a();
        }
    }

    @NotNull
    public final e d(@NotNull e type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return this.f32723d.a(type);
    }
}
