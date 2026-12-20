package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Rd.e;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1507f;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.A;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3031a;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.C3034d;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.i;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.k;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.l;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.s;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.t;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.v;
import p174kotlin.reflect.jvm.internal.impl.resolve.constants.z;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p394yd.B;
import p394yd.C3379q;
import p394yd.InterfaceC3385x;
import p394yd.T;
import p409zd.c;

/* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j extends AbstractC3024e<c, g<?>> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f31782e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final B f31783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C1507f f31784g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public e f31785h;

    /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
    public abstract class a implements x.a {

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
        public static final class C0396a implements x.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList<g<?>> f31787a = new ArrayList<>();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ j f31788b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ f f31789c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ a f31790d;

            /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BinaryClassAnnotationAndConstantLoaderImpl.kt */
            public static final class C0397a implements x.a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ x.a f31791a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ x.a f31792b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C0396a f31793c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ ArrayList<c> f31794d;

                public C0397a(x.a aVar, C0396a c0396a, ArrayList<c> arrayList) {
                    this.f31792b = aVar;
                    this.f31793c = c0396a;
                    this.f31794d = arrayList;
                    this.f31791a = aVar;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final void a() {
                    this.f31792b.a();
                    this.f31793c.f31787a.add(new C3031a((c) CollectionsKt.Z(this.f31794d)));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final void b(f fVar, p174kotlin.reflect.jvm.internal.impl.resolve.constants.f value) {
                    Intrinsics.checkNotNullParameter(value, "value");
                    this.f31791a.b(fVar, value);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final void c(f fVar, Object obj) {
                    this.f31791a.c(fVar, obj);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final x.a d(b classId, f fVar) {
                    Intrinsics.checkNotNullParameter(classId, "classId");
                    return this.f31791a.d(classId, fVar);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final void e(f fVar, b enumClassId, f enumEntryName) {
                    Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                    Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                    this.f31791a.e(fVar, enumClassId, enumEntryName);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
                public final x.b f(f fVar) {
                    return this.f31791a.f(fVar);
                }
            }

            public C0396a(j jVar, f fVar, a aVar) {
                this.f31788b = jVar;
                this.f31789c = fVar;
                this.f31790d = aVar;
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
            public final void a() {
                this.f31790d.g(this.f31787a, this.f31789c);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
            public final void b(Object obj) {
                this.f31787a.add(j.w(this.f31788b, this.f31789c, obj));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
            public final void c(b enumClassId, f enumEntryName) {
                Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
                Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
                this.f31787a.add(new k(enumClassId, enumEntryName));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
            public final x.a d(b classId) {
                Intrinsics.checkNotNullParameter(classId, "classId");
                ArrayList arrayList = new ArrayList();
                T.a NO_SOURCE = T.f38018a;
                Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
                return new C0397a(this.f31788b.r(classId, NO_SOURCE, arrayList), this, arrayList);
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.b
            public final void e(p174kotlin.reflect.jvm.internal.impl.resolve.constants.f value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.f31787a.add(new s(value));
            }
        }

        public a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void b(@Nullable f fVar, @NotNull p174kotlin.reflect.jvm.internal.impl.resolve.constants.f value) {
            Intrinsics.checkNotNullParameter(value, "value");
            h(fVar, new s(value));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void c(@Nullable f fVar, @Nullable Object obj) {
            h(fVar, j.w(j.this, fVar, obj));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.a d(@NotNull b classId, @Nullable f fVar) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            ArrayList arrayList = new ArrayList();
            T.a NO_SOURCE = T.f38018a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            return new C3028i(j.this.r(classId, NO_SOURCE, arrayList), this, fVar, arrayList);
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        public final void e(@Nullable f fVar, @NotNull b enumClassId, @NotNull f enumEntryName) {
            Intrinsics.checkNotNullParameter(enumClassId, "enumClassId");
            Intrinsics.checkNotNullParameter(enumEntryName, "enumEntryName");
            h(fVar, new k(enumClassId, enumEntryName));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.x.a
        @Nullable
        public final x.b f(@Nullable f fVar) {
            return new C0396a(j.this, fVar, this);
        }

        public abstract void g(@NotNull ArrayList arrayList, @Nullable f fVar);

        public abstract void h(@Nullable f fVar, @NotNull g<?> gVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull InterfaceC3385x module, @NotNull B notFoundClasses, @NotNull n storageManager, @NotNull v kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f31782e = module;
        this.f31783f = notFoundClasses;
        this.f31784g = new C1507f(module, notFoundClasses);
        this.f31785h = e.f6625g;
    }

    public static final g w(j jVar, f fVar, Object obj) {
        jVar.getClass();
        g<?> gVarB = i.f32644a.b(obj, jVar.f31782e);
        if (gVarB != null) {
            return gVarB;
        }
        String message = "Unsupported annotation argument: " + fVar;
        l.f32647b.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        return new l.b(message);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @NotNull
    public final e p() {
        return this.f31785h;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    @Nullable
    public final k r(@NotNull b annotationClassId, @NotNull T source, @NotNull List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        return new k(this, C3379q.c(this.f31782e, annotationClassId, this.f31783f), annotationClassId, result, source);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractC3024e
    public final g v(Object obj) {
        g b10;
        g constant = (g) obj;
        Intrinsics.checkNotNullParameter(constant, "constant");
        if (constant instanceof C3034d) {
            b10 = new z(((Number) ((C3034d) constant).f32642a).byteValue());
        } else if (constant instanceof v) {
            b10 = new C(((Number) ((v) constant).f32642a).shortValue());
        } else if (constant instanceof p174kotlin.reflect.jvm.internal.impl.resolve.constants.n) {
            b10 = new A(((Number) ((p174kotlin.reflect.jvm.internal.impl.resolve.constants.n) constant).f32642a).intValue());
        } else {
            if (!(constant instanceof t)) {
                return constant;
            }
            b10 = new p174kotlin.reflect.jvm.internal.impl.resolve.constants.B(((Number) ((t) constant).f32642a).longValue());
        }
        return b10;
    }
}
