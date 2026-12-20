package Qd;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProtoBufUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <M extends kotlin.reflect.jvm.internal.impl.protobuf.h.d<M>, T> T a(@NotNull kotlin.reflect.jvm.internal.impl.protobuf.h.d<M> dVar, @NotNull kotlin.reflect.jvm.internal.impl.protobuf.h.f<M, T> extension) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        if (dVar.m(extension)) {
            return (T) dVar.l(extension);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <M extends kotlin.reflect.jvm.internal.impl.protobuf.h.d<M>, T> T b(@NotNull kotlin.reflect.jvm.internal.impl.protobuf.h.d<M> dVar, @NotNull kotlin.reflect.jvm.internal.impl.protobuf.h.f<M, List<T>> extension, int i10) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        dVar.q(extension);
        p174kotlin.reflect.jvm.internal.impl.protobuf.g<kotlin.reflect.jvm.internal.impl.protobuf.h.e> gVar = dVar.f32470a;
        gVar.getClass();
        kotlin.reflect.jvm.internal.impl.protobuf.h.e eVar = extension.f32482d;
        if (!eVar.g()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE = gVar.e(eVar);
        if (i10 >= (objE == null ? 0 : ((List) objE).size())) {
            return null;
        }
        dVar.q(extension);
        gVar.getClass();
        if (!eVar.g()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE2 = gVar.e(eVar);
        if (objE2 != null) {
            return (T) extension.a(((List) objE2).get(i10));
        }
        throw new IndexOutOfBoundsException();
    }
}
