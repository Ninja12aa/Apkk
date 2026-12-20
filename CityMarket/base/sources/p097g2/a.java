package p097g2;

import Cc.i;
import F6.m;
import android.os.Handler;
import android.os.Looper;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.plugin.common.MethodChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J$\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0014\u001a\u00020\fH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/csdcorp/speech_to_text/ChannelResultWrapper;", "Lio/flutter/plugin/common/MethodChannel$Result;", "result", "<init>", "(Lio/flutter/plugin/common/MethodChannel$Result;)V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "getResult", "()Lio/flutter/plugin/common/MethodChannel$Result;", "success", "", "results", "", "error", "errorCode", "", "errorMessage", "data", "notImplemented", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements MethodChannel.Result {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Handler f27436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final MethodChannel.Result f27437b;

    public a(@NotNull MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f27436a = new Handler(Looper.getMainLooper());
        this.f27437b = result;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(@NotNull String errorCode, @Nullable String errorMessage, @Nullable Object data) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        this.f27436a.post(new i(this, errorCode, errorMessage, data, 6));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
        this.f27436a.post(new m(this, 26));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(@Nullable Object results) {
        this.f27436a.post(new RunnableC2457z(2, this, results));
    }
}
