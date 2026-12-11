package android.support.v4.media.session;

import F4.i;
import F4.j;
import F4.p;
import X2.AbstractC0323t;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.H;
import androidx.fragment.app.j0;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.gms.internal.measurement.AbstractC0773a0;
import com.google.android.gms.internal.measurement.InterfaceC0956t0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1104k5;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import io.flutter.Build;
import io.flutter.plugins.webviewflutter.AndroidWebKitError;
import java.util.List;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ String A(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }

    public static /* synthetic */ String B(int i5) {
        switch (i5) {
            case 1:
                return "CONFIGURED";
            case 2:
                return "STARTED";
            case 3:
                return "PAUSED";
            case 4:
                return "STOPPING";
            case 5:
                return "PENDING_START";
            case 6:
                return "PENDING_START_PAUSED";
            case 7:
                return "PENDING_RELEASE";
            case 8:
                return "ERROR";
            case 9:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static /* synthetic */ int C(String str) {
        if (str == null) {
            throw new NullPointerException("Name is null");
        }
        if (str.equals("ACHIEVE_LEVEL")) {
            return 1;
        }
        if (str.equals(ViewHierarchyConstants.ADD_PAYMENT_INFO)) {
            return 2;
        }
        if (str.equals("COMPLETE_TUTORIAL")) {
            return 3;
        }
        if (str.equals("CREATE_GROUP")) {
            return 4;
        }
        if (str.equals("CREATE_ROLE")) {
            return 5;
        }
        if (str.equals("GENERATE_LEAD")) {
            return 6;
        }
        if (str.equals("IN_APP_AD_CLICK")) {
            return 7;
        }
        if (str.equals("IN_APP_AD_IMPR")) {
            return 8;
        }
        if (str.equals("INSTALL_APP")) {
            return 9;
        }
        if (str.equals("JOIN_GROUP")) {
            return 10;
        }
        if (str.equals("LAUNCH_APP")) {
            return 11;
        }
        if (str.equals("LOAN_APPLICATION")) {
            return 12;
        }
        if (str.equals("LOAN_APPROVAL")) {
            return 13;
        }
        if (str.equals("LOAN_DISBURSAL")) {
            return 14;
        }
        if (str.equals("LOGIN")) {
            return 15;
        }
        if (str.equals("RATE")) {
            return 16;
        }
        if (str.equals("REGISTRATION")) {
            return 17;
        }
        if (str.equals(ViewHierarchyConstants.SEARCH)) {
            return 18;
        }
        if (str.equals("SPEND_CREDITS")) {
            return 19;
        }
        if (str.equals("START_TRIAL")) {
            return 20;
        }
        if (str.equals("SUBSCRIBE")) {
            return 21;
        }
        if (str.equals("UNLOCK_ACHIEVEMENT")) {
            return 22;
        }
        throw new IllegalArgumentException("No enum constant com.tiktok.appevents.base.EventName.".concat(str));
    }

    public static final void a(int i5, View view, ViewGroup container) {
        l.f(view, "view");
        l.f(container, "container");
        int j = AbstractC1781v.j(i5);
        if (j == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (j == 1) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (j0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Adding view " + view + " to Container " + container);
                }
                container.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (j == 2) {
            if (j0.J(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            view.setVisibility(8);
            return;
        }
        if (j != 3) {
            return;
        }
        if (j0.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
        }
        view.setVisibility(4);
    }

    public static /* synthetic */ int b(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static int c(int i5) {
        switch (i5) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i5) {
                    case 20:
                        return 10;
                    case Build.API_LEVELS.API_21 /* 21 */:
                        return 11;
                    case Build.API_LEVELS.API_22 /* 22 */:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    public static /* synthetic */ int d(int i5) {
        switch (i5) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    public static int e(int i5, int i6, int i7) {
        return AbstractC0773a0.p(i5) + i6 + i7;
    }

    public static int f(int i5, int i6, int i7, int i8) {
        return ((i5 * i6) / i7) + i8;
    }

    public static i g(String str, String str2, String str3) {
        return AbstractC0323t.a(new AndroidWebKitError(str, str2, str3));
    }

    public static InterfaceC0956t0 h(InterfaceC0956t0 interfaceC0956t0) {
        int size = interfaceC0956t0.size();
        return interfaceC0956t0.k(size + size);
    }

    public static FieldDescriptor i(int i5, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i5).build()).build();
    }

    public static Object j(List list, String str, int i5, String str2) {
        l.f(list, str);
        Object obj = list.get(i5);
        l.d(obj, str2);
        return obj;
    }

    public static String k(int i5, int i6, String str, String str2) {
        return str + i5 + str2 + i6;
    }

    public static String l(int i5, String str) {
        return str + i5;
    }

    public static String m(String str, H h6, String str2) {
        return str + h6 + str2;
    }

    public static String n(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static String o(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static /* synthetic */ void p(int i5, String str) {
        if (i5 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = l.class.getName();
            int i6 = 0;
            while (!stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            while (stackTrace[i6].getClassName().equals(name)) {
                i6++;
            }
            StackTraceElement stackTraceElement = stackTrace[i6];
            NullPointerException nullPointerException = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str);
            l.i(nullPointerException, l.class.getName());
            throw nullPointerException;
        }
    }

    public static void q(i iVar, R4.l lVar) {
        lVar.invoke(new j(iVar));
    }

    public static void r(p pVar, R4.l lVar) {
        lVar.invoke(new j(pVar));
    }

    public static /* synthetic */ void s(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static int t(int i5, int i6, int i7) {
        return C1104k5.b(i5) + i6 + i7;
    }

    public static int u(int i5, int i6, int i7, int i8) {
        return AbstractC0773a0.p(i5) + i6 + i7 + i8;
    }

    public static int v(int i5, int i6, int i7, int i8) {
        return C1104k5.b(i5) + i6 + i7 + i8;
    }

    public static /* synthetic */ String w(int i5) {
        switch (i5) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String x(int i5) {
        switch (i5) {
            case 1:
                return "THRESHOLD";
            case 2:
                return "TIMER";
            case 3:
                return "START_UP";
            case 4:
                return "FORCE_FLUSH";
            case 5:
                return "IDENTIFY";
            case 6:
                return "LOGOUT";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String y(int i5) {
        switch (i5) {
            case 1:
                return "ACHIEVE_LEVEL";
            case 2:
                return ViewHierarchyConstants.ADD_PAYMENT_INFO;
            case 3:
                return "COMPLETE_TUTORIAL";
            case 4:
                return "CREATE_GROUP";
            case 5:
                return "CREATE_ROLE";
            case 6:
                return "GENERATE_LEAD";
            case 7:
                return "IN_APP_AD_CLICK";
            case 8:
                return "IN_APP_AD_IMPR";
            case 9:
                return "INSTALL_APP";
            case 10:
                return "JOIN_GROUP";
            case 11:
                return "LAUNCH_APP";
            case 12:
                return "LOAN_APPLICATION";
            case 13:
                return "LOAN_APPROVAL";
            case 14:
                return "LOAN_DISBURSAL";
            case 15:
                return "LOGIN";
            case 16:
                return "RATE";
            case 17:
                return "REGISTRATION";
            case IWLAN_VALUE:
                return ViewHierarchyConstants.SEARCH;
            case LTE_CA_VALUE:
                return "SPEND_CREDITS";
            case 20:
                return "START_TRIAL";
            case Build.API_LEVELS.API_21 /* 21 */:
                return "SUBSCRIBE";
            case Build.API_LEVELS.API_22 /* 22 */:
                return "UNLOCK_ACHIEVEMENT";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String z(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }
}
