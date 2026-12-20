package io.flutter.plugins.googlemaps;

import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\u001a3\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001d\u0010\u0003\u001a\u0019\u0012\u000f\u0012\r\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u00060\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b\u001a8\u0010\t\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u001d\u0010\u0003\u001a\u0019\u0012\u000f\u0012\r\u0012\t\u0012\u0007H\u0002¢\u0006\u0002\b\u00060\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\n\u001a\u0002H\u0002¢\u0006\u0002\u0010\u000b\u001a \u0010\f\u001a\u00020\u00012\u0018\u0010\u0003\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\u0004¨\u0006\r"}, d2 = {"completeWithError", "", "T", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "Lkotlin/jvm/JvmSuppressWildcards;", "failure", "", "completeWithValue", "value", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "completeWithUnitSuccess", "google_maps_flutter_android_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ResultUtilsKt {
    public static final <T> void completeWithError(@NotNull Function1<? super Result<T>, Unit> callback, @NotNull Throwable failure) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(failure, "failure");
        Result.a aVar = Result.f10350b;
        callback.invoke(Result.a(kotlin.q.a(failure)));
    }

    public static final void completeWithUnitSuccess(@NotNull Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Result.a aVar = Result.f10350b;
        callback.invoke(Result.a(Unit.f31176a));
    }

    public static final <T> void completeWithValue(@NotNull Function1<? super Result<T>, Unit> callback, T t10) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.invoke(Result.a(t10));
    }
}
