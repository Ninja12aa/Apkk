package com.google.firebase;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.p;
import p174kotlin.jvm.internal.Intrinsics;
import p261q7.i;
import p261q7.s;
import p261q7.t;
import p316te.C;
import p316te.C3286j0;

/* JADX INFO: compiled from: Firebase.kt */
/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/firebase/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "Lq7/a;", "getComponents", "()Ljava/util/List;", "com.google.firebase-firebase-common"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements p261q7.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<T> f21408a = new a<>();

        @Override // p261q7.d
        public final Object create(p261q7.b bVar) {
            Object objF = ((t) bVar).f(new s<>(p245p7.a.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objF, "get(...)");
            return C3286j0.a((Executor) objF);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b<T> implements p261q7.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b<T> f21409a = new b<>();

        @Override // p261q7.d
        public final Object create(p261q7.b bVar) {
            Object objF = ((t) bVar).f(new s<>(p245p7.c.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objF, "get(...)");
            return C3286j0.a((Executor) objF);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c<T> implements p261q7.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c<T> f21410a = new c<>();

        @Override // p261q7.d
        public final Object create(p261q7.b bVar) {
            Object objF = ((t) bVar).f(new s<>(p245p7.b.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objF, "get(...)");
            return C3286j0.a((Executor) objF);
        }
    }

    /* JADX INFO: compiled from: Firebase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d<T> implements p261q7.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d<T> f21411a = new d<>();

        @Override // p261q7.d
        public final Object create(p261q7.b bVar) {
            Object objF = ((t) bVar).f(new s<>(p245p7.d.class, Executor.class));
            Intrinsics.checkNotNullExpressionValue(objF, "get(...)");
            return C3286j0.a((Executor) objF);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<p261q7.a<?>> getComponents() {
        q7.a.b bVarB = p261q7.a.b(new s(p245p7.a.class, C.class));
        bVarB.a(i.f(new s(p245p7.a.class, Executor.class)));
        bVarB.c(a.f21408a);
        p261q7.a aVarB = bVarB.b();
        Intrinsics.checkNotNullExpressionValue(aVarB, "build(...)");
        q7.a.b bVarB2 = p261q7.a.b(new s(p245p7.c.class, C.class));
        bVarB2.a(i.f(new s(p245p7.c.class, Executor.class)));
        bVarB2.c(b.f21409a);
        p261q7.a aVarB2 = bVarB2.b();
        Intrinsics.checkNotNullExpressionValue(aVarB2, "build(...)");
        q7.a.b bVarB3 = p261q7.a.b(new s(p245p7.b.class, C.class));
        bVarB3.a(i.f(new s(p245p7.b.class, Executor.class)));
        bVarB3.c(c.f21410a);
        p261q7.a aVarB3 = bVarB3.b();
        Intrinsics.checkNotNullExpressionValue(aVarB3, "build(...)");
        q7.a.b bVarB4 = p261q7.a.b(new s(p245p7.d.class, C.class));
        bVarB4.a(i.f(new s(p245p7.d.class, Executor.class)));
        bVarB4.c(d.f21411a);
        p261q7.a aVarB4 = bVarB4.b();
        Intrinsics.checkNotNullExpressionValue(aVarB4, "build(...)");
        return p.g(aVarB, aVarB2, aVarB3, aVarB4);
    }
}
