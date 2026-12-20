package p174kotlin.reflect.jvm.internal.calls;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ThrowingCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/reflect/jvm/internal/calls/d;", "Lkotlin/reflect/jvm/internal/calls/a;", "", "<init>", "()V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d f31428a = new d();

    private d() {
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final List<Type> a() {
        return EmptyList.f31207a;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final /* bridge */ /* synthetic */ Member b() {
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    public final boolean c() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @Nullable
    public final Object call(@NotNull Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // p174kotlin.reflect.jvm.internal.calls.a
    @NotNull
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
        return TYPE;
    }
}
