package f5;

import android.os.Build;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0965F implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C0966G f7507H;

    public C0965F(C0966G c0966g) {
        this.f7507H = c0966g;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        io.flutter.plugin.editing.h hVar = this.f7507H.f7508a;
        if (hVar != null) {
            String str = methodCall.f7810a;
            char c6 = 65535;
            switch (str.hashCode()) {
                case -705821951:
                    if (str.equals("Scribe.isFeatureAvailable")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 1759284829:
                    if (str.equals("Scribe.startStylusHandwriting")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 2119738044:
                    if (str.equals("Scribe.isStylusHandwritingAvailable")) {
                        c6 = 2;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    try {
                        ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(hVar.a()));
                        return;
                    } catch (IllegalStateException e5) {
                        ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
                        return;
                    }
                case 1:
                    if (Build.VERSION.SDK_INT < 33) {
                        ((io.flutter.plugin.common.a) result).c("error", "Requires API level 33 or higher.", null);
                        return;
                    }
                    try {
                        hVar.c();
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e6) {
                        ((io.flutter.plugin.common.a) result).c("error", e6.getMessage(), null);
                        return;
                    }
                case 2:
                    if (Build.VERSION.SDK_INT < 34) {
                        ((io.flutter.plugin.common.a) result).c("error", "Requires API level 34 or higher.", null);
                        return;
                    }
                    try {
                        ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(hVar.b()));
                        return;
                    } catch (IllegalStateException e7) {
                        ((io.flutter.plugin.common.a) result).c("error", e7.getMessage(), null);
                        return;
                    }
                default:
                    ((io.flutter.plugin.common.a) result).b();
                    return;
            }
        }
    }
}
