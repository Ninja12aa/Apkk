package f5;

import V4.AbstractActivityC0630d;
import V4.InterfaceC0633g;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.View;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.AbstractC1059e;
import io.flutter.plugin.platform.ViewOnSystemUiVisibilityChangeListenerC1061g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0989l implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.a f7548H;

    public C0989l(V0.a aVar) {
        this.f7548H = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001f. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f9 A[Catch: JSONException -> 0x00a4, TryCatch #0 {JSONException -> 0x00a4, blocks: (B:5:0x0013, B:8:0x0024, B:52:0x0098, B:54:0x00a7, B:61:0x00c7, B:63:0x00d3, B:65:0x00db, B:75:0x00df, B:68:0x00ef, B:70:0x00f9, B:72:0x0109, B:77:0x00e4, B:78:0x0111, B:85:0x0135, B:87:0x0141, B:104:0x017b, B:106:0x0187, B:108:0x018f, B:111:0x01b3, B:113:0x01a6, B:116:0x01ad, B:117:0x01c5, B:119:0x01cd, B:121:0x01e0, B:124:0x01e8, B:126:0x01fa, B:127:0x0207, B:131:0x0210, B:133:0x021c, B:136:0x0224, B:140:0x023a, B:142:0x0246, B:156:0x028c, B:158:0x0298, B:160:0x02a0, B:162:0x02c2, B:164:0x02ca, B:166:0x02f1, B:168:0x02f9, B:170:0x0307, B:171:0x0314, B:173:0x0311, B:174:0x031c, B:176:0x0324, B:178:0x0352, B:180:0x035a, B:182:0x036c, B:183:0x0371, B:185:0x0378, B:145:0x024e, B:147:0x0258, B:148:0x025b, B:150:0x0271, B:151:0x0283, B:154:0x027a), top: B:4:0x0013, inners: #3, #5, #10, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109 A[Catch: JSONException -> 0x00a4, TryCatch #0 {JSONException -> 0x00a4, blocks: (B:5:0x0013, B:8:0x0024, B:52:0x0098, B:54:0x00a7, B:61:0x00c7, B:63:0x00d3, B:65:0x00db, B:75:0x00df, B:68:0x00ef, B:70:0x00f9, B:72:0x0109, B:77:0x00e4, B:78:0x0111, B:85:0x0135, B:87:0x0141, B:104:0x017b, B:106:0x0187, B:108:0x018f, B:111:0x01b3, B:113:0x01a6, B:116:0x01ad, B:117:0x01c5, B:119:0x01cd, B:121:0x01e0, B:124:0x01e8, B:126:0x01fa, B:127:0x0207, B:131:0x0210, B:133:0x021c, B:136:0x0224, B:140:0x023a, B:142:0x0246, B:156:0x028c, B:158:0x0298, B:160:0x02a0, B:162:0x02c2, B:164:0x02ca, B:166:0x02f1, B:168:0x02f9, B:170:0x0307, B:171:0x0314, B:173:0x0311, B:174:0x031c, B:176:0x0324, B:178:0x0352, B:180:0x035a, B:182:0x036c, B:183:0x0371, B:185:0x0378, B:145:0x024e, B:147:0x0258, B:148:0x025b, B:150:0x0271, B:151:0x0283, B:154:0x027a), top: B:4:0x0013, inners: #3, #5, #10, #11 }] */
    @Override // io.flutter.plugin.common.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        ClipDescription primaryClipDescription;
        EnumC0995r enumC0995r;
        EnumC0991n a6;
        CharSequence d6;
        V0.a aVar = this.f7548H;
        if (((io.flutter.plugin.platform.q) aVar.f4559M) != null) {
            String str = methodCall.f7810a;
            Object obj = methodCall.f7811b;
            try {
                int i6 = 1;
                boolean z3 = false;
                switch (str.hashCode()) {
                    case -1501580720:
                        if (str.equals("SystemNavigator.setFrameworkHandlesBack")) {
                            boolean booleanValue = ((Boolean) obj).booleanValue();
                            InterfaceC0633g interfaceC0633g = ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7921c;
                            if (interfaceC0633g != null) {
                                ((AbstractActivityC0630d) interfaceC0633g).j(booleanValue);
                            }
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -931781241:
                        if (str.equals("Share.invoke")) {
                            io.flutter.plugin.platform.i iVar = (io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L;
                            Intent intent = new Intent();
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", (String) obj);
                            iVar.f7919a.startActivity(Intent.createChooser(intent, null));
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -766342101:
                        if (str.equals("SystemNavigator.pop")) {
                            Activity activity = ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7919a;
                            if (activity instanceof e.x) {
                                ((e.x) activity).b().b();
                            } else {
                                activity.finish();
                            }
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -720677196:
                        if (str.equals("Clipboard.setData")) {
                            ((ClipboardManager) ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7919a.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", ((JSONObject) obj).getString("text")));
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -577225884:
                        if (str.equals("SystemChrome.setSystemUIChangeListener")) {
                            io.flutter.plugin.platform.i iVar2 = (io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L;
                            View decorView = iVar2.f7919a.getWindow().getDecorView();
                            decorView.setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC1061g(iVar2, decorView));
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -548468504:
                        if (str.equals("SystemChrome.setApplicationSwitcherDescription")) {
                            try {
                                JSONObject jSONObject = (JSONObject) obj;
                                int i7 = jSONObject.getInt("primaryColor");
                                if (i7 != 0) {
                                    i7 |= -16777216;
                                }
                                String string = jSONObject.getString("label");
                                Activity activity2 = ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7919a;
                                if (Build.VERSION.SDK_INT < 28) {
                                    activity2.setTaskDescription(new ActivityManager.TaskDescription(string, (Bitmap) null, i7));
                                } else {
                                    activity2.setTaskDescription(AbstractC1059e.a(i7, string));
                                }
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (JSONException e5) {
                                ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -247230243:
                        if (str.equals("HapticFeedback.vibrate")) {
                            try {
                                ((io.flutter.plugin.platform.q) aVar.f4559M).h(EnumC0993p.a((String) obj));
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException e6) {
                                ((io.flutter.plugin.common.a) result).c("error", e6.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case -215273374:
                        if (str.equals("SystemSound.play")) {
                            try {
                                EnumC0994q a7 = EnumC0994q.a((String) obj);
                                io.flutter.plugin.platform.i iVar3 = (io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L;
                                if (a7 == EnumC0994q.CLICK) {
                                    iVar3.f7919a.getWindow().getDecorView().playSoundEffect(0);
                                }
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException e7) {
                                ((io.flutter.plugin.common.a) result).c("error", e7.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 241845679:
                        if (str.equals("SystemChrome.restoreSystemUIOverlays")) {
                            ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).b();
                            ((io.flutter.plugin.common.a) result).a(null);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 875995648:
                        if (str.equals("Clipboard.hasStrings")) {
                            ClipboardManager clipboardManager = (ClipboardManager) ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7919a.getSystemService("clipboard");
                            if (clipboardManager.hasPrimaryClip() && (primaryClipDescription = clipboardManager.getPrimaryClipDescription()) != null) {
                                z3 = primaryClipDescription.hasMimeType("text/*");
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("value", z3);
                            ((io.flutter.plugin.common.a) result).a(jSONObject2);
                            return;
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 1128339786:
                        if (str.equals("SystemChrome.setEnabledSystemUIMode")) {
                            try {
                                int ordinal = EnumC0995r.a((String) obj).ordinal();
                                if (ordinal != 0) {
                                    if (ordinal != 1) {
                                        if (ordinal != 2) {
                                            if (ordinal != 3) {
                                                enumC0995r = EnumC0995r.EDGE_TO_EDGE;
                                            } else {
                                                enumC0995r = EnumC0995r.EDGE_TO_EDGE;
                                            }
                                        } else {
                                            enumC0995r = EnumC0995r.IMMERSIVE_STICKY;
                                        }
                                    } else {
                                        enumC0995r = EnumC0995r.IMMERSIVE;
                                    }
                                } else {
                                    enumC0995r = EnumC0995r.LEAN_BACK;
                                }
                                ((io.flutter.plugin.platform.q) aVar.f4559M).f(enumC0995r);
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e8) {
                                ((io.flutter.plugin.common.a) result).c("error", e8.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 1390477857:
                        if (str.equals("SystemChrome.setSystemUIOverlayStyle")) {
                            try {
                                ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).a(V0.a.N(aVar, (JSONObject) obj));
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e9) {
                                ((io.flutter.plugin.common.a) result).c("error", e9.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 1514180520:
                        if (str.equals("Clipboard.getData")) {
                            String str2 = (String) obj;
                            if (str2 != null) {
                                try {
                                    a6 = EnumC0991n.a(str2);
                                } catch (NoSuchFieldException unused) {
                                    ((io.flutter.plugin.common.a) result).c("error", "No such clipboard content format: ".concat(str2), null);
                                }
                                d6 = ((io.flutter.plugin.platform.q) aVar.f4559M).d(a6);
                                if (d6 == null) {
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("text", d6);
                                    ((io.flutter.plugin.common.a) result).a(jSONObject3);
                                    return;
                                }
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            }
                            a6 = null;
                            d6 = ((io.flutter.plugin.platform.q) aVar.f4559M).d(a6);
                            if (d6 == null) {
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 1674312266:
                        if (str.equals("SystemChrome.setEnabledSystemUIOverlays")) {
                            try {
                                ((io.flutter.plugin.platform.q) aVar.f4559M).e(V0.a.M(aVar, (JSONArray) obj));
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e10) {
                                ((io.flutter.plugin.common.a) result).c("error", e10.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    case 2119655719:
                        if (str.equals("SystemChrome.setPreferredOrientations")) {
                            try {
                                JSONArray jSONArray = (JSONArray) obj;
                                int i8 = 0;
                                int i9 = 0;
                                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                    int ordinal2 = EnumC0992o.a(jSONArray.getString(i10)).ordinal();
                                    if (ordinal2 != 0) {
                                        if (ordinal2 != 1) {
                                            if (ordinal2 != 2) {
                                                if (ordinal2 == 3) {
                                                    i8 |= 8;
                                                }
                                            } else {
                                                i8 |= 2;
                                            }
                                        } else {
                                            i8 |= 4;
                                        }
                                    } else {
                                        i8 |= 1;
                                    }
                                    if (i9 == 0) {
                                        i9 = i8;
                                    }
                                }
                                if (i8 != 0) {
                                    switch (i8) {
                                        case 2:
                                            i6 = 0;
                                            break;
                                        case 3:
                                        case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                                        case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                                        case 9:
                                        case 12:
                                        case 13:
                                        case 14:
                                            if (i9 != 2) {
                                                if (i9 != 4) {
                                                    if (i9 != 8) {
                                                        break;
                                                    }
                                                    i6 = 8;
                                                    break;
                                                }
                                                i6 = 9;
                                                break;
                                            }
                                            i6 = 0;
                                            break;
                                        case 4:
                                            i6 = 9;
                                            break;
                                        case 5:
                                            i6 = 12;
                                            break;
                                        case 8:
                                            i6 = 8;
                                            break;
                                        case 10:
                                            i6 = 11;
                                            break;
                                        case 11:
                                            i6 = 2;
                                            break;
                                        case 15:
                                            i6 = 13;
                                            break;
                                    }
                                } else {
                                    i6 = -1;
                                }
                                ((io.flutter.plugin.platform.i) ((io.flutter.plugin.platform.q) aVar.f4559M).f7943L).f7919a.setRequestedOrientation(i6);
                                ((io.flutter.plugin.common.a) result).a(null);
                                return;
                            } catch (NoSuchFieldException | JSONException e11) {
                                ((io.flutter.plugin.common.a) result).c("error", e11.getMessage(), null);
                                return;
                            }
                        }
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                    default:
                        ((io.flutter.plugin.common.a) result).b();
                        return;
                }
            } catch (JSONException e12) {
                ((io.flutter.plugin.common.a) result).c("error", "JSON error: " + e12.getMessage(), null);
            }
        }
    }
}
