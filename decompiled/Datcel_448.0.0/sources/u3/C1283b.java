package u3;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Arrays;
import o3.s;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import v3.AbstractC1390a;

/* renamed from: u3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1283b extends AbstractC1390a {

    /* renamed from: a, reason: collision with root package name */
    public final int f16531a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16532b;

    /* renamed from: c, reason: collision with root package name */
    public final PendingIntent f16533c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16534d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1283b f16530e = new C1283b(0);
    public static final Parcelable.Creator<C1283b> CREATOR = new s(20);

    public C1283b(int i9, int i10, PendingIntent pendingIntent, String str) {
        this.f16531a = i9;
        this.f16532b = i10;
        this.f16533c = pendingIntent;
        this.f16534d = str;
    }

    public static String i(int i9) {
        if (i9 == 99) {
            return "UNFINISHED";
        }
        if (i9 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i9) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i9) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i9).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i9);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1283b)) {
            return false;
        }
        C1283b c1283b = (C1283b) obj;
        return this.f16532b == c1283b.f16532b && D.j(this.f16533c, c1283b.f16533c) && D.j(this.f16534d, c1283b.f16534d);
    }

    public final boolean h() {
        return this.f16532b == 0;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f16532b), this.f16533c, this.f16534d});
    }

    public final String toString() {
        b5.m mVar = new b5.m(this);
        mVar.s(i(this.f16532b), "statusCode");
        mVar.s(this.f16533c, "resolution");
        mVar.s(this.f16534d, "message");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f16531a);
        p8.a.Q(parcel, 2, 4);
        parcel.writeInt(this.f16532b);
        p8.a.K(parcel, 3, this.f16533c, i9, false);
        p8.a.L(parcel, 4, this.f16534d, false);
        p8.a.S(R8, parcel);
    }

    public C1283b(int i9) {
        this(1, i9, null, null);
    }

    public C1283b(int i9, PendingIntent pendingIntent) {
        this(1, i9, pendingIntent, null);
    }
}
