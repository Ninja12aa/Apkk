package io.flutter.plugins.googlemaps;

import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;

/* JADX INFO: compiled from: ResultUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u0012*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0012B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u000f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\nR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0012\u0010\b\u001a\u0004\u0018\u00018\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0013"}, d2 = {"Lio/flutter/plugins/googlemaps/ResultCompat;", "T", "", "result", "Lkotlin/Result;", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "value", Constants.EXCEPTION, "", "isSuccess", "", "()Z", "isFailure", "getOrNull", "()Ljava/lang/Object;", "exceptionOrNull", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ResultCompat<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Throwable exception;
    private final boolean isFailure;
    private final boolean isSuccess;

    @NotNull
    private final Object result;

    @Nullable
    private final T value;

    /* JADX INFO: compiled from: ResultUtils.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0004\u001a\u00020\u0005\"\u0004\b\u0001\u0010\u00062\u0006\u0010\u0007\u001a\u0002H\u00062\u0006\u0010\b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\tJ:\u0010\n\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\f\u0012\u0004\u0012\u00020\u00050\u000b\"\u0004\b\u0001\u0010\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u000e\u0012\u0004\u0012\u00020\u00050\u000bH\u0007¨\u0006\u000f"}, d2 = {"Lio/flutter/plugins/googlemaps/ResultCompat$Companion;", "", "<init>", "()V", "success", "", "T", "value", "callback", "(Ljava/lang/Object;Ljava/lang/Object;)V", "asCompatCallback", "Lkotlin/Function1;", "Lkotlin/Result;", "result", "Lio/flutter/plugins/googlemaps/ResultCompat;", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit asCompatCallback$lambda$0(Function1 function1, Result result) {
            function1.invoke(new ResultCompat(result.f10351a));
            return Unit.f31176a;
        }

        @NotNull
        public final <T> Function1<Result<? extends T>, Unit> asCompatCallback(@NotNull Function1<? super ResultCompat<T>, Unit> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new D7.a(result, 6);
        }

        public final <T> void success(T value, @NotNull Object callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            P.e(1, callback);
            ((Function1) callback).invoke(Result.a(value));
        }
    }

    public ResultCompat(@NotNull Object obj) {
        this.result = obj;
        Result.a aVar = Result.f10350b;
        this.value = obj instanceof Result.b ? null : (T) obj;
        this.exception = Result.b(obj);
        this.isSuccess = !(obj instanceof Result.b);
        this.isFailure = obj instanceof Result.b;
    }

    @NotNull
    public static final <T> Function1<Result<? extends T>, Unit> asCompatCallback(@NotNull Function1<? super ResultCompat<T>, Unit> function1) {
        return INSTANCE.asCompatCallback(function1);
    }

    public static final <T> void success(T t10, @NotNull Object obj) {
        INSTANCE.success(t10, obj);
    }

    @Nullable
    /* JADX INFO: renamed from: exceptionOrNull, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    @Nullable
    public final T getOrNull() {
        return this.value;
    }

    /* JADX INFO: renamed from: isFailure, reason: from getter */
    public final boolean getIsFailure() {
        return this.isFailure;
    }

    /* JADX INFO: renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }
}
