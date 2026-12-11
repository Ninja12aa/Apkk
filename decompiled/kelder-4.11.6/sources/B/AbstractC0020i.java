package B;

import X2.C0210a;
import com.google.firebase.encoders.FieldDescriptor;
import java.util.Iterator;
import u.AbstractC1781v;

/* renamed from: B.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0020i {
    public static final String a(int i5) {
        int j = AbstractC1781v.j(i5);
        if (j == 0) {
            return "Activity is missing. This might happen when running a certain function from the background that requires a UI element (e.g. requesting permissions or enabling the location services).";
        }
        if (j == 1) {
            return "An unexpected error occurred while trying to acquire the device's position.";
        }
        if (j == 2) {
            return "Location services are disabled. To receive location updates the location services should be enabled.";
        }
        if (j == 3) {
            return "No location permissions are defined in the manifest. Make sure at least ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION are defined in the manifest.";
        }
        if (j == 4) {
            return "User denied permissions to access the device's location.";
        }
        if (j == 5) {
            return "Already listening for location updates. If you want to restart listening please cancel other subscriptions first";
        }
        throw new IndexOutOfBoundsException();
    }

    public static final String b(int i5) {
        int j = AbstractC1781v.j(i5);
        if (j == 0) {
            return "ACTIVITY_MISSING";
        }
        if (j == 1) {
            return "ERROR_WHILE_ACQUIRING_POSITION";
        }
        if (j == 2) {
            return "LOCATION_SERVICES_DISABLED";
        }
        if (j == 3) {
            return "PERMISSION_DEFINITIONS_NOT_FOUND";
        }
        if (j == 4) {
            return "PERMISSION_DENIED";
        }
        if (j == 5) {
            return "PERMISSION_REQUEST_IN_PROGRESS";
        }
        throw new IndexOutOfBoundsException();
    }

    public static /* synthetic */ boolean c(int i5) {
        switch (i5) {
            case 1:
                return true;
            case 2:
            case 3:
                return false;
            case 4:
            case 5:
                return true;
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String d(int i5) {
        if (i5 == 1) {
            return null;
        }
        if (i5 == 2) {
            return "only_me";
        }
        if (i5 == 3) {
            return "friends";
        }
        if (i5 == 4) {
            return "everyone";
        }
        throw null;
    }

    public static /* synthetic */ String e(int i5) {
        if (i5 == 1) {
            return "facebook";
        }
        if (i5 == 2) {
            return "instagram";
        }
        throw null;
    }

    public static FieldDescriptor.Builder f(int i5, FieldDescriptor.Builder builder, String str) {
        builder.withProperty(new C0210a(i5)).build();
        return FieldDescriptor.builder(str);
    }

    public static FieldDescriptor g(int i5, FieldDescriptor.Builder builder) {
        return builder.withProperty(new C0210a(i5)).build();
    }

    public static ClassCastException h(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(StringBuilder sb, int i5, String str) {
        sb.append(i5);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, int i5) {
        sb.append(str);
        sb.append(i5);
        return sb.toString();
    }

    public static String m(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static void n(int i5, FieldDescriptor.Builder builder) {
        builder.withProperty(new C0210a(i5)).build();
    }

    public static FieldDescriptor.Builder o(int i5, FieldDescriptor.Builder builder, String str) {
        builder.withProperty(new Y2.G(i5)).build();
        return FieldDescriptor.builder(str);
    }

    public static FieldDescriptor p(int i5, FieldDescriptor.Builder builder) {
        return builder.withProperty(new Y2.G(i5)).build();
    }

    public static void q(int i5, FieldDescriptor.Builder builder) {
        builder.withProperty(new Y2.G(i5)).build();
    }

    public static /* synthetic */ String r(int i5) {
        if (i5 == 1) {
            return "S256";
        }
        if (i5 == 2) {
            return "PLAIN";
        }
        throw null;
    }

    public static /* synthetic */ String s(int i5) {
        switch (i5) {
            case 1:
                return "NATIVE_WITH_FALLBACK";
            case 2:
                return "NATIVE_ONLY";
            case 3:
                return "KATANA_ONLY";
            case 4:
                return "WEB_ONLY";
            case 5:
                return "DIALOG_ONLY";
            case 6:
                return "DEVICE_AUTH";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String t(int i5) {
        switch (i5) {
            case 1:
                return "AZTEC";
            case 2:
                return "CODABAR";
            case 3:
                return "CODE_39";
            case 4:
                return "CODE_93";
            case 5:
                return "CODE_128";
            case 6:
                return "DATA_MATRIX";
            case 7:
                return "EAN_8";
            case 8:
                return "EAN_13";
            case 9:
                return "ITF";
            case 10:
                return "MAXICODE";
            case 11:
                return "PDF_417";
            case 12:
                return "QR_CODE";
            case 13:
                return "RSS_14";
            case 14:
                return "RSS_EXPANDED";
            case 15:
                return "UPC_A";
            case 16:
                return "UPC_E";
            case 17:
                return "UPC_EAN_EXTENSION";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String u(int i5) {
        switch (i5) {
            case 1:
                return "INITIALIZING";
            case 2:
                return "IDLING";
            case 3:
                return "DISABLED";
            case 4:
                return "ENABLED";
            case 5:
                return "ERROR_ENCODER";
            case 6:
                return "ERROR_SOURCE";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String v(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "null" : "RELEASED" : "READY" : "PENDING_RELEASE" : "INITIALIZING" : "NOT_INITIALIZED";
    }

    public static /* synthetic */ String w(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "INACTIVE" : "ACTIVE_NON_STREAMING" : "ACTIVE_STREAMING";
    }

    public static /* synthetic */ String x(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 3 ? "null" : "RELEASED" : "STARTED" : "CONFIGURED";
    }
}
