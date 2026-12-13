package h;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import l0.AbstractComponentCallbacksC0965x;
import l0.C0930M;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import u7.C1311a;
import u7.C1317g;
import x7.C1498g;

/* loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static final void a(int i9, View view, ViewGroup container) {
        k.f(view, "view");
        k.f(container, "container");
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Calling apply state");
        }
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (C0930M.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (d4 == 1) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (C0930M.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                }
                container.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (d4 == 2) {
            if (C0930M.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (d4 != 3) {
            return;
        }
        if (C0930M.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    public static int b(int i9) {
        for (int i10 : B.j.e(4)) {
            if (c(i10) == i9) {
                return i10;
            }
        }
        throw new IllegalArgumentException(i(i9, "Invalid rotation degrees specified: "));
    }

    public static /* synthetic */ int c(int i9) {
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 90;
        }
        if (i9 == 3) {
            return 180;
        }
        if (i9 == 4) {
            return 270;
        }
        throw null;
    }

    public static /* synthetic */ String d(int i9) {
        switch (i9) {
            case 1:
                return MimeTypesReaderMetKeys.MATCH_VALUE_ATTR;
            case 2:
                return "event_time";
            case 3:
                return "event_name";
            case 4:
                return "content_ids";
            case 5:
                return "contents";
            case 6:
                return "content_type";
            case 7:
                return "description";
            case 8:
                return "level";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "max_rating_value";
            case 10:
                return "num_items";
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return "payment_info_available";
            case 12:
                return "registration_method";
            case 13:
                return "search_string";
            case 14:
                return "success";
            case 15:
                return "order_id";
            case 16:
                return "ad_type";
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return "currency";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String e(int i9) {
        switch (i9) {
            case 1:
                return "anon_id";
            case 2:
                return "fb_login_id";
            case 3:
                return "madid";
            case 4:
                return "page_id";
            case 5:
                return "page_scoped_user_id";
            case 6:
                return "ud";
            case 7:
                return "advertiser_tracking_enabled";
            case 8:
                return "application_tracking_enabled";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "consider_views";
            case 10:
                return "device_token";
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return "extInfo";
            case 12:
                return "include_dwell_data";
            case 13:
                return "include_video_data";
            case 14:
                return "install_referrer";
            case 15:
                return "installer_package";
            case 16:
                return "receipt_data";
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return "url_schemes";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int f(int i9) {
        switch (i9) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return 256;
            case 10:
                return 512;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            case 30:
                return 536870912;
            case 31:
                return 1073741824;
            case 32:
                return Integer.MIN_VALUE;
            default:
                throw null;
        }
    }

    public static /* synthetic */ int g(int i9) {
        switch (i9) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return 9;
            case 10:
                return 10;
            default:
                throw null;
        }
    }

    public static /* synthetic */ int h(int i9) {
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 90;
        }
        if (i9 == 3) {
            return 180;
        }
        if (i9 == 4) {
            return 270;
        }
        throw null;
    }

    public static String i(int i9, String str) {
        return str + i9;
    }

    public static /* synthetic */ String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append((CharSequence) StringUtils.SPACE);
            }
        }
        return sb.toString();
    }

    public static String k(String str, AbstractComponentCallbacksC0965x abstractComponentCallbacksC0965x, String str2) {
        return str + abstractComponentCallbacksC0965x + str2;
    }

    public static StringBuilder l(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void m(int i9, String str) {
        if (i9 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = k.class.getName();
            int i10 = 0;
            while (!stackTrace[i10].getClassName().equals(name)) {
                i10++;
            }
            while (stackTrace[i10].getClassName().equals(name)) {
                i10++;
            }
            StackTraceElement stackTraceElement = stackTrace[i10];
            StringBuilder f9 = AbstractC1330t.f("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            f9.append(str);
            NullPointerException nullPointerException = new NullPointerException(f9.toString());
            k.i(nullPointerException, k.class.getName());
            throw nullPointerException;
        }
    }

    public static void n(String str, String str2, String str3) {
        p8.a.e(new C1311a(str, str2, str3));
    }

    public static void o(C1311a c1311a, String str, Object obj) {
        C1317g.l(str, obj, C1498g.a(p8.a.e(c1311a)));
    }

    public static /* synthetic */ String p(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }

    public static /* synthetic */ String q(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    public static /* synthetic */ String r(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? i9 != 5 ? "null" : "VALUE" : "CHILD_CHANGED" : "CHILD_MOVED" : "CHILD_ADDED" : "CHILD_REMOVED";
    }

    public static /* synthetic */ String s(int i9) {
        return i9 != 1 ? i9 != 2 ? "null" : "V2" : "V1";
    }

    public static /* synthetic */ String t(int i9) {
        return i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "null" : "CUSTOM_EVENTS" : "CUSTOM_DATA" : "APP_DATA" : "USER_DATA";
    }

    public static /* synthetic */ int u(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("MUL_1")) {
            return 1;
        }
        if (str.equals("MUL_2")) {
            return 2;
        }
        if (str.equals("MUL_3")) {
            return 3;
        }
        if (str.equals("MUL_4")) {
            return 4;
        }
        if (str.equals("MUL_5")) {
            return 5;
        }
        if (str.equals("MUL_6")) {
            return 6;
        }
        if (str.equals("MUL_7")) {
            return 7;
        }
        if (str.equals("MUL_8")) {
            return 8;
        }
        if (str.equals("MUL_9")) {
            return 9;
        }
        if (str.equals("MUL_10")) {
            return 10;
        }
        throw new IllegalArgumentException("No enum constant com.gprinter.command.LabelCommand.FONTMUL.".concat(str));
    }

    public static /* synthetic */ int v(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("ROTATION_0")) {
            return 1;
        }
        if (str.equals("ROTATION_90")) {
            return 2;
        }
        if (str.equals("ROTATION_180")) {
            return 3;
        }
        if (str.equals("ROTATION_270")) {
            return 4;
        }
        throw new IllegalArgumentException("No enum constant com.gprinter.command.LabelCommand.ROTATION.".concat(str));
    }
}
