package l5;

import android.content.Context;
import c5.InterfaceC0783a;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: l5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1386d implements InterfaceC0783a, k, i {

    /* renamed from: M, reason: collision with root package name */
    public static final HashMap f11550M = new HashMap();

    /* renamed from: H, reason: collision with root package name */
    public Context f11551H;

    /* renamed from: L, reason: collision with root package name */
    public boolean f11552L = false;

    /* JADX WARN: Type inference failed for: r7v0, types: [l5.f, java.lang.Object] */
    public static C1388f c(t3.h hVar) {
        String str = hVar.f13060a;
        String str2 = hVar.f13061b;
        String str3 = hVar.f13064e;
        if (str3 == null) {
            str3 = null;
        }
        String str4 = hVar.f13066g;
        if (str4 == null) {
            str4 = null;
        }
        String str5 = hVar.f13062c;
        String str6 = hVar.f13065f;
        String str7 = hVar.f13063d;
        ?? obj = new Object();
        if (str != null) {
            obj.f11555a = str;
            if (str2 != null) {
                obj.f11556b = str2;
                if (str3 != null) {
                    obj.f11557c = str3;
                    if (str4 != null) {
                        obj.f11558d = str4;
                        obj.f11559e = null;
                        obj.f11560f = str5;
                        obj.f11561g = str6;
                        obj.f11562h = null;
                        obj.f11563i = str7;
                        obj.j = null;
                        obj.f11564k = null;
                        obj.f11565l = null;
                        obj.f11566m = null;
                        obj.f11567n = null;
                        return obj;
                    }
                    throw new IllegalStateException("Nonnull field \"projectId\" is null.");
                }
                throw new IllegalStateException("Nonnull field \"messagingSenderId\" is null.");
            }
            throw new IllegalStateException("Nonnull field \"appId\" is null.");
        }
        throw new IllegalStateException("Nonnull field \"apiKey\" is null.");
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        k.a(flutterPlugin$FlutterPluginBinding.f7746b, this);
        i.b(flutterPlugin$FlutterPluginBinding.f7746b, this);
        this.f11551H = flutterPlugin$FlutterPluginBinding.f7745a;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f11551H = null;
        k.a(flutterPlugin$FlutterPluginBinding.f7746b, null);
        i.b(flutterPlugin$FlutterPluginBinding.f7746b, null);
    }
}
