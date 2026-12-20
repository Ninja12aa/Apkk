package p009a9;

import A3.d;
import Cc.e;
import F.E;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MethodResultWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/mr/flutter/plugin/filepicker/MethodResultWrapper;", "Lio/flutter/plugin/common/MethodChannel$Result;", "methodResult", "<init>", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "handler", "Landroid/os/Handler;", "success", "", "result", "", "error", "errorCode", "", "errorMessage", "errorDetails", "notImplemented", "file_picker_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class h implements MethodChannel.Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final MethodChannel.Result f10646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f10647b;

    public h(@NotNull MethodChannel.Result methodResult) {
        Intrinsics.checkNotNullParameter(methodResult, "methodResult");
        this.f10646a = methodResult;
        this.f10647b = new Handler(Looper.getMainLooper());
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(@NotNull String errorCode, @Nullable String errorMessage, @Nullable Object errorDetails) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f10647b.post(new e((MethodChannel.Result) this, errorCode, errorMessage, errorDetails, 4));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
        this.f10647b.post(new E(this, 10));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(@Nullable Object result) {
        this.f10647b.post(new d(19, this, result));
    }
}
