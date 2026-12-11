package Y1;

import V.J;
import Z1.b;
import Z1.c;
import Z1.d;
import android.content.Context;
import android.os.Build;
import android.util.SparseArray;
import c2.AbstractC0740a;
import e2.C1303a;
import f2.C1319a;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: U, reason: collision with root package name */
    public static boolean f4164U;

    /* renamed from: S, reason: collision with root package name */
    public Context f4165S;

    /* renamed from: T, reason: collision with root package name */
    public MethodChannel f4166T;

    public a() {
        SparseArray sparseArray = AbstractC0740a.f6533a;
        C1303a c1303a = new C1303a(0);
        SparseArray sparseArray2 = AbstractC0740a.f6533a;
        sparseArray2.append(c1303a.c(), c1303a);
        C1303a c1303a2 = new C1303a(1);
        sparseArray2.append(c1303a2.c(), c1303a2);
        sparseArray2.append(2, new C1319a());
        C1303a c1303a3 = new C1303a(3);
        sparseArray2.append(c1303a3.c(), c1303a3);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        Context applicationContext = binding.getApplicationContext();
        l.e(applicationContext, "getApplicationContext(...)");
        this.f4165S = applicationContext;
        MethodChannel methodChannel = new MethodChannel(binding.getBinaryMessenger(), "flutter_image_compress");
        this.f4166T = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        l.f(binding, "binding");
        MethodChannel methodChannel = this.f4166T;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        this.f4166T = null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        l.f(call, "call");
        l.f(result, "result");
        String str = call.method;
        if (str != null) {
            switch (str.hashCode()) {
                case -129880033:
                    if (str.equals("compressWithFileAndGetFile")) {
                        final b bVar = new b(call, result);
                        final Context context = this.f4165S;
                        if (context == null) {
                            l.k("context");
                            throw null;
                        }
                        final int i5 = 1;
                        d.f5068d.execute(new Runnable() { // from class: Z1.a
                            /* JADX WARN: Can't wrap try/catch for region: R(5:(10:52|53|54|55|(1:74)|59|60|61|62|63)|60|61|62|63) */
                            /* JADX WARN: Code restructure failed: missing block: B:65:0x0219, code lost:
                            
                                r0 = move-exception;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:67:0x021c, code lost:
                            
                                if (Y1.a.f4164U != false) goto L63;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:68:0x021e, code lost:
                            
                                r0.printStackTrace();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:69:0x0221, code lost:
                            
                                r13.a(null);
                             */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x0123  */
                            /* JADX WARN: Type inference failed for: r0v9, types: [byte[], java.io.Serializable] */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 562
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: Z1.a.run():void");
                            }
                        });
                        return;
                    }
                    break;
                case 86054116:
                    if (str.equals("compressWithFile")) {
                        final b bVar2 = new b(call, result);
                        final Context context2 = this.f4165S;
                        if (context2 == null) {
                            l.k("context");
                            throw null;
                        }
                        final int i6 = 0;
                        d.f5068d.execute(new Runnable() { // from class: Z1.a
                            @Override // java.lang.Runnable
                            public final void run() {
                                /*
                                    Method dump skipped, instructions count: 562
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: Z1.a.run():void");
                            }
                        });
                        return;
                    }
                    break;
                case 86233094:
                    if (str.equals("compressWithList")) {
                        c cVar = new c(call, result);
                        Context context3 = this.f4165S;
                        if (context3 == null) {
                            l.k("context");
                            throw null;
                        }
                        d.f5068d.execute(new J(6, cVar, context3));
                        return;
                    }
                    break;
                case 1262746611:
                    if (str.equals("getSystemVersion")) {
                        result.success(Integer.valueOf(Build.VERSION.SDK_INT));
                        return;
                    }
                    break;
                case 2067272455:
                    if (str.equals("showLog")) {
                        f4164U = l.a((Boolean) call.arguments(), Boolean.TRUE);
                        result.success(1);
                        return;
                    }
                    break;
            }
        }
        result.notImplemented();
    }
}
