package X8;

import A3.f;
import C6.h;
import Cc.e;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import com.huawei.hms.framework.common.BundleUtil;
import com.it_nomads.fluttersecurestorage.ciphers.g;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: FlutterSecureStoragePlugin.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MethodChannel f9608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X8.a f9609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f9610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Handler f9611d;

    /* JADX INFO: compiled from: FlutterSecureStoragePlugin.java */
    public static class a implements MethodChannel.Result {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MethodChannel.Result f9612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Handler f9613b = new Handler(Looper.getMainLooper());

        public a(MethodChannel.Result result) {
            this.f9612a = result;
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void error(@NonNull String str, String str2, Object obj) {
            this.f9613b.post(new e((MethodChannel.Result) this, str, str2, obj, 3));
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void notImplemented() {
            Handler handler = this.f9613b;
            MethodChannel.Result result = this.f9612a;
            Objects.requireNonNull(result);
            handler.post(new h(result, 9));
        }

        @Override // io.flutter.plugin.common.MethodChannel.Result
        public final void success(Object obj) {
            this.f9613b.post(new f(16, this, obj));
        }
    }

    /* JADX INFO: renamed from: X8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FlutterSecureStoragePlugin.java */
    public class RunnableC0130b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MethodCall f9614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MethodChannel.Result f9615b;

        public RunnableC0130b(MethodCall methodCall, MethodChannel.Result result) {
            this.f9614a = methodCall;
            this.f9615b = result;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x008d  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            Exception e10;
            MethodCall methodCall = this.f9614a;
            MethodChannel.Result result = this.f9615b;
            b bVar = b.this;
            byte b10 = 0;
            try {
                try {
                    bVar.f9609b.f9602d = (Map) ((Map) methodCall.arguments).get("options");
                    bVar.f9609b.d();
                    X8.a aVar = bVar.f9609b;
                    z10 = aVar.f9602d.containsKey("resetOnError") && aVar.f9602d.get("resetOnError").equals("true");
                    try {
                        String str = methodCall.method;
                        switch (str.hashCode()) {
                            case -1335458389:
                                if (!str.equals("delete")) {
                                    b10 = -1;
                                } else {
                                    b10 = 4;
                                }
                                break;
                            case -358737930:
                                if (!str.equals("deleteAll")) {
                                    b10 = -1;
                                } else {
                                    b10 = 5;
                                }
                                break;
                            case 3496342:
                                if (!str.equals("read")) {
                                    b10 = -1;
                                } else {
                                    b10 = 1;
                                }
                                break;
                            case 113399775:
                                if (!str.equals("write")) {
                                    b10 = -1;
                                }
                                break;
                            case 208013248:
                                if (!str.equals("containsKey")) {
                                    b10 = -1;
                                } else {
                                    b10 = 3;
                                }
                                break;
                            case 1080375339:
                                if (!str.equals("readAll")) {
                                    b10 = -1;
                                } else {
                                    b10 = 2;
                                }
                                break;
                            default:
                                b10 = -1;
                                break;
                        }
                        if (b10 == 0) {
                            String strA = b.a(bVar, methodCall);
                            String str2 = (String) ((Map) methodCall.arguments).get("value");
                            if (str2 == null) {
                                result.error("null", null, null);
                                return;
                            } else {
                                bVar.f9609b.i(strA, str2);
                                result.success(null);
                                return;
                            }
                        }
                        if (b10 == 1) {
                            String strA2 = b.a(bVar, methodCall);
                            X8.a aVar2 = bVar.f9609b;
                            aVar2.c();
                            if (!aVar2.f9604f.contains(strA2)) {
                                result.success(null);
                                return;
                            }
                            X8.a aVar3 = bVar.f9609b;
                            aVar3.c();
                            String string = aVar3.f9604f.getString(strA2, null);
                            if (!aVar3.e()) {
                                string = aVar3.b(string);
                            }
                            result.success(string);
                            return;
                        }
                        if (b10 == 2) {
                            result.success(bVar.f9609b.h());
                            return;
                        }
                        if (b10 == 3) {
                            String strA3 = b.a(bVar, methodCall);
                            X8.a aVar4 = bVar.f9609b;
                            aVar4.c();
                            result.success(Boolean.valueOf(aVar4.f9604f.contains(strA3)));
                            return;
                        }
                        if (b10 == 4) {
                            String strA4 = b.a(bVar, methodCall);
                            X8.a aVar5 = bVar.f9609b;
                            aVar5.c();
                            SharedPreferences.Editor editorEdit = aVar5.f9604f.edit();
                            editorEdit.remove(strA4);
                            editorEdit.apply();
                            result.success(null);
                            return;
                        }
                        if (b10 != 5) {
                            result.notImplemented();
                            return;
                        }
                        X8.a aVar6 = bVar.f9609b;
                        aVar6.c();
                        SharedPreferences.Editor editorEdit2 = aVar6.f9604f.edit();
                        editorEdit2.clear();
                        if (!aVar6.e()) {
                            g gVar = aVar6.f9606h;
                            editorEdit2.putString("FlutterSecureSAlgorithmKey", gVar.f23086c.name());
                            editorEdit2.putString("FlutterSecureSAlgorithmStorage", gVar.f23087d.name());
                        }
                        editorEdit2.apply();
                        result.success(null);
                    } catch (Exception e11) {
                        e10 = e11;
                        if (!z10) {
                            StringWriter stringWriter = new StringWriter();
                            e10.printStackTrace(new PrintWriter(stringWriter));
                            result.error("Exception encountered", methodCall.method, stringWriter.toString());
                            return;
                        }
                        try {
                            X8.a aVar7 = bVar.f9609b;
                            aVar7.c();
                            SharedPreferences.Editor editorEdit3 = aVar7.f9604f.edit();
                            editorEdit3.clear();
                            if (!aVar7.e()) {
                                g gVar2 = aVar7.f9606h;
                                editorEdit3.putString("FlutterSecureSAlgorithmKey", gVar2.f23086c.name());
                                editorEdit3.putString("FlutterSecureSAlgorithmStorage", gVar2.f23087d.name());
                            }
                            editorEdit3.apply();
                            result.success("Data has been reset");
                        } catch (Exception e12) {
                            StringWriter stringWriter2 = new StringWriter();
                            e12.printStackTrace(new PrintWriter(stringWriter2));
                            result.error("Exception encountered", methodCall.method, stringWriter2.toString());
                        }
                    }
                } catch (FileNotFoundException e13) {
                    Log.i("Creating sharedPrefs", e13.getLocalizedMessage());
                }
            } catch (Exception e14) {
                z10 = false;
                e10 = e14;
            }
        }
    }

    public static String a(b bVar, MethodCall methodCall) {
        bVar.getClass();
        Map map = (Map) methodCall.arguments;
        X8.a aVar = bVar.f9609b;
        return Dc.a.m(new StringBuilder(), aVar.f9601c, BundleUtil.UNDERLINE_TAG, (String) map.get(Constants.KEY));
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        BinaryMessenger binaryMessenger = flutterPluginBinding.getBinaryMessenger();
        try {
            this.f9609b = new X8.a(flutterPluginBinding.getApplicationContext(), new HashMap());
            HandlerThread handlerThread = new HandlerThread("com.it_nomads.fluttersecurestorage.worker");
            this.f9610c = handlerThread;
            handlerThread.start();
            this.f9611d = new Handler(this.f9610c.getLooper());
            MethodChannel methodChannel = new MethodChannel(binaryMessenger, "plugins.it_nomads.com/flutter_secure_storage");
            this.f9608a = methodChannel;
            methodChannel.setMethodCallHandler(this);
        } catch (Exception e10) {
            Log.e("FlutterSecureStoragePl", "Registration failed", e10);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        if (this.f9608a != null) {
            this.f9610c.quitSafely();
            this.f9610c = null;
            this.f9608a.setMethodCallHandler(null);
            this.f9608a = null;
        }
        this.f9609b = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(@NonNull MethodCall methodCall, @NonNull MethodChannel.Result result) {
        this.f9611d.post(new RunnableC0130b(methodCall, new a(result)));
    }
}
