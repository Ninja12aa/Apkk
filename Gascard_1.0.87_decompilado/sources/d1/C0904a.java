package d1;

import G5.i;
import O2.AbstractC0349t5;
import android.util.Log;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.renderer.l;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import io.flutter.view.t;
import io.sentry.protocol.User;
import java.util.Iterator;
import java.util.LinkedHashMap;
import s5.C1678f;
import t5.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: d1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0904a implements InterfaceC0783a, d {

    /* renamed from: H, reason: collision with root package name */
    public MethodChannel f7123H;

    /* renamed from: L, reason: collision with root package name */
    public l f7124L;

    /* renamed from: M, reason: collision with root package name */
    public final LinkedHashMap f7125M = new LinkedHashMap();

    static {
        System.loadLibrary("rive_native");
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("flutterPluginBinding", flutterPlugin$FlutterPluginBinding);
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f7746b, "rive_native");
        this.f7123H = methodChannel;
        methodChannel.b(this);
        l lVar = flutterPlugin$FlutterPluginBinding.f7747c;
        i.e("getTextureRegistry(...)", lVar);
        this.f7124L = lVar;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        i.f("binding", flutterPlugin$FlutterPluginBinding);
        LinkedHashMap linkedHashMap = this.f7125M;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((C0905b) it.next()).a();
        }
        linkedHashMap.clear();
        MethodChannel methodChannel = this.f7123H;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            i.i("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Long l4;
        i.f("call", methodCall);
        String str = methodCall.f7810a;
        int hashCode = str.hashCode();
        if (hashCode != -1057393789) {
            LinkedHashMap linkedHashMap = this.f7125M;
            if (hashCode != -222324745) {
                if (hashCode == 828700799 && str.equals("createTexture")) {
                    Integer num = (Integer) methodCall.a("width");
                    Integer num2 = (Integer) methodCall.a("height");
                    if (num != null && num2 != null) {
                        l lVar = this.f7124L;
                        if (lVar != null) {
                            TextureRegistry$SurfaceProducer d6 = lVar.d(t.manual);
                            C0905b c0905b = new C0905b(d6, num.intValue(), num2.intValue());
                            linkedHashMap.put(Long.valueOf(d6.id()), c0905b);
                            C1678f c1678f = new C1678f("textureId", Long.valueOf(d6.id()));
                            long j = c0905b.f7128M;
                            AbstractC0349t5.a(16);
                            String l6 = Long.toString(j, 16);
                            i.e("toString(...)", l6);
                            ((io.flutter.plugin.common.a) result).a(s.e(c1678f, new C1678f("renderer", l6)));
                            return;
                        }
                        i.i("textureRegistry");
                        throw null;
                    }
                    ((io.flutter.plugin.common.a) result).c("CreateTexture Error", "Width and height are required", null);
                    return;
                }
            } else if (str.equals("removeTexture")) {
                if (((Integer) methodCall.a(User.JsonKeys.ID)) != null) {
                    l4 = Long.valueOf(r7.intValue());
                } else {
                    l4 = null;
                }
                if (l4 == null) {
                    ((io.flutter.plugin.common.a) result).c("removeTexture Error", "Texture ID is required", null);
                    return;
                }
                C0905b c0905b2 = (C0905b) linkedHashMap.get(l4);
                if (c0905b2 != null) {
                    c0905b2.a();
                    linkedHashMap.remove(l4);
                    ((io.flutter.plugin.common.a) result).a(null);
                    return;
                } else {
                    Log.e("RiveNativePlugin", "removeTexture: texture " + l4 + " not found");
                    ((io.flutter.plugin.common.a) result).c("removeTexture Error", "Texture not found", null);
                    return;
                }
            }
        } else if (str.equals("getRenderContext")) {
            ((io.flutter.plugin.common.a) result).a(s.d(new C1678f("rendererContext", "android")));
            return;
        }
        ((io.flutter.plugin.common.a) result).b();
    }
}
