package V9;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: FlutterMessengerResponder.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ExecutorService f8554d = Executors.newSingleThreadExecutor(new ThreadFactoryC0115a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f8555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MethodChannel f8556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BinaryMessenger f8557c;

    /* JADX INFO: renamed from: V9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlutterMessengerResponder.java */
    public class ThreadFactoryC0115a implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "OneSignalFlutterBg");
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: compiled from: FlutterMessengerResponder.java */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8558a;

        public b(a aVar, MethodChannel.Result result) {
            this.f8558a = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8558a.notImplemented();
        }
    }

    /* JADX INFO: compiled from: FlutterMessengerResponder.java */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f8559a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f8560b;

        public c(Runnable runnable, MethodChannel.Result result) {
            this.f8559a = runnable;
            this.f8560b = result;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f8559a.run();
            } catch (Exception e10) {
                S9.a.c("Encountered an error while handling a Flutter method call: " + e10.toString(), e10);
                a.this.n(this.f8560b, e10.getMessage());
            }
        }
    }

    /* JADX INFO: compiled from: FlutterMessengerResponder.java */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f8562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ HashMap f8563b;

        public d(String str, HashMap map) {
            this.f8562a = str;
            this.f8563b = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.f8556b.invokeMethod(this.f8562a, this.f8563b);
        }
    }

    public static void r(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public final void k(BinaryMessenger binaryMessenger, String str, MethodChannel.MethodCallHandler methodCallHandler) {
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
        methodChannel.setMethodCallHandler(methodCallHandler);
        if (this.f8556b != null) {
            return;
        }
        this.f8557c = binaryMessenger;
        this.f8556b = methodChannel;
    }

    public final void l(String str, HashMap map) {
        r(new d(str, map));
    }

    public final void m(BinaryMessenger binaryMessenger, String str, MethodChannel.MethodCallHandler methodCallHandler) {
        if (binaryMessenger == null || binaryMessenger == this.f8557c) {
            return;
        }
        this.f8557c = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, str);
        this.f8556b = methodChannel;
        methodChannel.setMethodCallHandler(methodCallHandler);
    }

    public final void n(MethodChannel.Result result, String str) {
        r(new V9.c(this, result, "OneSignal", str, null));
    }

    public final void o(MethodChannel.Result result) {
        r(new b(this, result));
    }

    public final void p(Object obj, MethodChannel.Result result) {
        r(new V9.b(this, result, obj));
    }

    public final void q(MethodChannel.Result result, Runnable runnable) {
        f8554d.execute(new c(runnable, result));
    }
}
