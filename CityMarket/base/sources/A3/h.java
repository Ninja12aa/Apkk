package A3;

import android.app.Application;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterBackgroundExecutor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/emarsys/emarsys_sdk/flutter/FlutterBackgroundExecutor;", "", "application", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "backgroundChannel", "Lio/flutter/plugin/common/MethodChannel;", "backgroundFlutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "isCallbackDispatcherReady", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executor", "Lio/flutter/embedding/engine/dart/DartExecutor;", "isRunning", "", "()Z", "startBackgroundIsolate", "", "callback", "Lkotlin/Function1;", "awakeFlutterCallback", "sharedPreferences", "Landroid/content/SharedPreferences;", "initializeMethodChannel", "isolate", "Lio/flutter/plugin/common/BinaryMessenger;", "Companion", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f112e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Application f113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public FlutterEngine f114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f115c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DartExecutor f116d;

    /* JADX INFO: compiled from: FlutterBackgroundExecutor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/emarsys/emarsys_sdk/flutter/FlutterBackgroundExecutor$Companion;", "", "<init>", "()V", "CALLBACK_HANDLE_KEY", "", "BACKGROUND_CHANNEL_NAME", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new a(null);
    }

    public h(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f113a = application;
        this.f115c = new AtomicBoolean(false);
    }

    public final void a(@NotNull Function1<? super DartExecutor, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.f114b == null && !this.f115c.get()) {
            D3.b.f1138a.getClass();
            D3.b.a().post(new c(1, this, callback));
        }
    }
}
