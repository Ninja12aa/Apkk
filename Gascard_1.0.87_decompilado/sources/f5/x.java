package f5;

import android.util.Log;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.protocol.User;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7575H;

    public x(V0.a aVar) {
        this.f7575H = aVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z3;
        ByteBuffer byteBuffer;
        double d6;
        t tVar;
        String str;
        V0.a aVar = this.f7575H;
        z zVar = (z) aVar.f4559M;
        if (zVar != null) {
            String str2 = methodCall.f7810a;
            Object obj = methodCall.f7811b;
            boolean z4 = false;
            char c6 = 65535;
            switch (str2.hashCode()) {
                case -1352294148:
                    if (str2.equals("create")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -1019779949:
                    if (str2.equals("offset")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case -934437708:
                    if (str2.equals("resize")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -756050293:
                    if (str2.equals("clearFocus")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case -308988850:
                    if (str2.equals("synchronizeToNativeViewHierarchy")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 110550847:
                    if (str2.equals("touch")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 576796989:
                    if (str2.equals("setDirection")) {
                        c6 = 6;
                        break;
                    }
                    break;
                case 1671767583:
                    if (str2.equals("dispose")) {
                        c6 = 7;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    Map map = (Map) obj;
                    if (map.containsKey("hybrid") && ((Boolean) map.get("hybrid")).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (map.containsKey("params")) {
                        byteBuffer = ByteBuffer.wrap((byte[]) map.get("params"));
                    } else {
                        byteBuffer = null;
                    }
                    try {
                        if (((z) aVar.f4559M).L()) {
                            ((z) aVar.f4559M).u(new u(((Integer) map.get(User.JsonKeys.ID)).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), null, byteBuffer));
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        if (z3) {
                            ((z) aVar.f4559M).J(new u(((Integer) map.get(User.JsonKeys.ID)).intValue(), (String) map.get("viewType"), 0.0d, 0.0d, 0.0d, 0.0d, ((Integer) map.get("direction")).intValue(), t.HYBRID_ONLY, byteBuffer));
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        if (map.containsKey("hybridFallback") && ((Boolean) map.get("hybridFallback")).booleanValue()) {
                            z4 = true;
                        }
                        int intValue = ((Integer) map.get(User.JsonKeys.ID)).intValue();
                        String str3 = (String) map.get("viewType");
                        double d7 = 0.0d;
                        if (map.containsKey("top")) {
                            d6 = ((Double) map.get("top")).doubleValue();
                        } else {
                            d6 = 0.0d;
                        }
                        if (map.containsKey("left")) {
                            d7 = ((Double) map.get("left")).doubleValue();
                        }
                        double d8 = d7;
                        double doubleValue = ((Double) map.get("width")).doubleValue();
                        double doubleValue2 = ((Double) map.get("height")).doubleValue();
                        int intValue2 = ((Integer) map.get("direction")).intValue();
                        if (z4) {
                            tVar = t.TEXTURE_WITH_HYBRID_FALLBACK;
                        } else {
                            tVar = t.TEXTURE_WITH_VIRTUAL_FALLBACK;
                        }
                        long a6 = ((z) aVar.f4559M).a(new u(intValue, str3, d6, d8, doubleValue, doubleValue2, intValue2, tVar, byteBuffer));
                        if (a6 == -2) {
                            if (z4) {
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            }
                            throw new AssertionError("Platform view attempted to fall back to hybrid mode when not requested.");
                        }
                        ((io.flutter.plugin.common.a) result).a(Long.valueOf(a6));
                        return;
                    } catch (IllegalStateException e5) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e5), null);
                        return;
                    }
                case 1:
                    Map map2 = (Map) obj;
                    try {
                        str = "error";
                        try {
                            zVar.g(((Integer) map2.get(User.JsonKeys.ID)).intValue(), ((Double) map2.get("top")).doubleValue(), ((Double) map2.get("left")).doubleValue());
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        } catch (IllegalStateException e6) {
                            e = e6;
                            ((io.flutter.plugin.common.a) result).c(str, Log.getStackTraceString(e), null);
                            return;
                        }
                    } catch (IllegalStateException e7) {
                        e = e7;
                        str = "error";
                    }
                case 2:
                    Map map3 = (Map) obj;
                    try {
                        ((z) aVar.f4559M).j(new y(((Integer) map3.get(User.JsonKeys.ID)).intValue(), ((Double) map3.get("width")).doubleValue(), ((Double) map3.get("height")).doubleValue()), new w((io.flutter.plugin.common.a) result, 0));
                        return;
                    } catch (IllegalStateException e8) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e8), null);
                        return;
                    }
                case 3:
                    try {
                        ((z) aVar.f4559M).w(((Integer) obj).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e9) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e9), null);
                        return;
                    }
                case 4:
                    try {
                        ((z) aVar.f4559M).b(((Boolean) obj).booleanValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e10) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e10), null);
                        return;
                    }
                case 5:
                    List list = (List) obj;
                    try {
                        ((z) aVar.f4559M).z(new v(((Integer) list.get(0)).intValue(), (Number) list.get(1), (Number) list.get(2), ((Integer) list.get(3)).intValue(), ((Integer) list.get(4)).intValue(), list.get(5), list.get(6), ((Integer) list.get(7)).intValue(), ((Integer) list.get(8)).intValue(), (float) ((Double) list.get(9)).doubleValue(), (float) ((Double) list.get(10)).doubleValue(), ((Integer) list.get(11)).intValue(), ((Integer) list.get(12)).intValue(), ((Integer) list.get(13)).intValue(), ((Integer) list.get(14)).intValue(), ((Number) list.get(15)).longValue()));
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e11) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e11), null);
                        return;
                    }
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    Map map4 = (Map) obj;
                    try {
                        ((z) aVar.f4559M).i(((Integer) map4.get(User.JsonKeys.ID)).intValue(), ((Integer) map4.get("direction")).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e12) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e12), null);
                        return;
                    }
                case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                    try {
                        ((z) aVar.f4559M).G(((Integer) ((Map) obj).get(User.JsonKeys.ID)).intValue());
                        ((io.flutter.plugin.common.a) result).a(null);
                        return;
                    } catch (IllegalStateException e13) {
                        ((io.flutter.plugin.common.a) result).c("error", Log.getStackTraceString(e13), null);
                        return;
                    }
                default:
                    ((io.flutter.plugin.common.a) result).b();
                    return;
            }
        }
    }
}
