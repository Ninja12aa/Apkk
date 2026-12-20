package p046ce;

import Qd.c;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Type;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.k;
import p174kotlin.reflect.jvm.internal.impl.protobuf.p;
import p174kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;

/* JADX INFO: renamed from: ce.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AnnotationLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1508g<A> {
    @NotNull
    List<A> b(@NotNull M m10, @NotNull g gVar);

    @NotNull
    ArrayList c(@NotNull ProtoBuf$TypeParameter protoBuf$TypeParameter, @NotNull c cVar);

    @NotNull
    List<A> e(@NotNull M m10, @NotNull g gVar);

    @NotNull
    List<A> f(@NotNull M m10, @NotNull p pVar, @NotNull AnnotatedCallableKind annotatedCallableKind, int i10, @NotNull k kVar);

    @NotNull
    ArrayList g(@NotNull ProtoBuf$Type protoBuf$Type, @NotNull c cVar);

    @NotNull
    List<A> h(@NotNull M m10, @NotNull p pVar, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    List<A> i(@NotNull M m10, @NotNull p174kotlin.reflect.jvm.internal.impl.metadata.c cVar);

    @NotNull
    List<A> j(@NotNull M m10, @NotNull p pVar, @NotNull AnnotatedCallableKind annotatedCallableKind);

    @NotNull
    ArrayList k(@NotNull M.a aVar);
}
