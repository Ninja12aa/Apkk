package f5;

import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugins.googlemaps.C1081j;
import io.flutter.plugins.googlemaps.C1083k;
import io.sentry.protocol.User;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0960A implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7496H;

    public C0960A(V0.a aVar) {
        this.f7496H = aVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        ByteBuffer byteBuffer;
        Object obj;
        V0.a aVar = this.f7496H;
        io.flutter.plugin.platform.q qVar = (io.flutter.plugin.platform.q) aVar.f4559M;
        if (qVar != null) {
            String str = methodCall.f7810a;
            Object obj2 = methodCall.f7811b;
            boolean z3 = false;
            char c6 = 65535;
            switch (str.hashCode()) {
                case -1352294148:
                    if (str.equals("create")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -756050293:
                    if (str.equals("clearFocus")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 110550847:
                    if (str.equals("touch")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 576796989:
                    if (str.equals("setDirection")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 751366695:
                    if (str.equals("isSurfaceControlEnabled")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 1671767583:
                    if (str.equals("dispose")) {
                        c6 = 5;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    Map map = (Map) obj2;
                    if (map.containsKey("params")) {
                        byteBuffer = ByteBuffer.wrap((byte[]) map.get("params"));
                    } else {
                        byteBuffer = null;
                    }
                    try {
                        int intValue = ((Integer) map.get(User.JsonKeys.ID)).intValue();
                        String str2 = (String) map.get("viewType");
                        int intValue2 = ((Integer) map.get("direction")).intValue();
                        io.flutter.plugin.platform.t tVar = (io.flutter.plugin.platform.t) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L;
                        C1083k c1083k = (C1083k) ((HashMap) tVar.f7946H.f7943L).get(str2);
                        if (c1083k != null) {
                            if (byteBuffer != null) {
                                obj = c1083k.f8202a.b(byteBuffer);
                            } else {
                                obj = null;
                            }
                            C1081j a6 = c1083k.a(tVar.f7948M, intValue, obj);
                            U2.f fVar = a6.f8175X;
                            if (fVar != null) {
                                fVar.setLayoutDirection(intValue2);
                                tVar.f7954b0.put(intValue, a6);
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            }
                            throw new IllegalStateException("PlatformView#getView() returned null, but an Android view reference was expected.");
                        }
                        throw new IllegalStateException("Trying to create a platform view of unregistered type: " + str2);
                    } catch (IllegalStateException e5) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e5), null);
                        return;
                    }
                case 1:
                    try {
                        ((io.flutter.plugin.platform.q) aVar.f4559M).w(((Integer) obj2).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e6) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e6), null);
                        return;
                    }
                case 2:
                    List list = (List) obj2;
                    try {
                        ((io.flutter.plugin.platform.q) aVar.f4559M).z(new v(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e7) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e7), null);
                        return;
                    }
                case 3:
                    Map map2 = (Map) obj2;
                    try {
                        ((io.flutter.plugin.platform.q) aVar.f4559M).i(((Integer) map2.get(User.JsonKeys.ID)).intValue(), ((Integer) map2.get("direction")).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e8) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e8), null);
                        return;
                    }
                case 4:
                    FlutterJNI flutterJNI = ((io.flutter.plugin.platform.t) qVar.f7943L).f7950X;
                    if (flutterJNI != null) {
                        z3 = flutterJNI.IsSurfaceControlEnabled();
                    }
                    ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(z3));
                    return;
                case 5:
                    try {
                        ((io.flutter.plugin.platform.q) aVar.f4559M).G(((Integer) ((Map) obj2).get(User.JsonKeys.ID)).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e9) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e9), null);
                        return;
                    }
                default:
                    ((io.flutter.plugin.common.a) result).b();
                    return;
            }
        }
    }
}
