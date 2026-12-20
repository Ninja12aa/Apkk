package p174kotlin.reflect.jvm.internal;

import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C2989b {
    static {
        Object objA;
        try {
            Result.a aVar = Result.f10350b;
            objA = Class.forName("java.lang.ClassValue");
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        if (!(objA instanceof Result.b)) {
            objA = Boolean.TRUE;
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof Result.b) {
            objA = obj;
        }
    }

    @NotNull
    public static final C3003i a(@NotNull Function1 compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        return new C3003i(compute);
    }
}
