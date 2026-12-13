package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;

/* loaded from: classes.dex */
public final class j extends Q4.j {

    /* renamed from: a, reason: collision with root package name */
    public final int f11030a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f11031b;

    public j(int i9, int i10, Throwable th) {
        super(c(i9));
        this.f11031b = th;
        this.f11030a = i9;
        Log.e("StorageException", "StorageException has occurred.\n" + c(i9) + "\n Code: " + i9 + " HttpResult: " + i10);
        if (th != null) {
            Log.e("StorageException", th.getMessage(), th);
        }
    }

    public static j a(Status status) {
        D.b(!status.h());
        return new j(status.f9979a == 16 ? -13040 : status.equals(Status.f9977u) ? -13030 : -13000, 0, null);
    }

    public static j b(Throwable th, int i9) {
        if (th instanceof j) {
            return (j) th;
        }
        if ((i9 == 0 || (i9 >= 200 && i9 < 300)) && th == null) {
            return null;
        }
        return new j(th instanceof C0610a ? -13040 : i9 != -2 ? i9 != 401 ? i9 != 409 ? i9 != 403 ? i9 != 404 ? -13000 : -13010 : -13021 : -13031 : -13020 : -13030, i9, th);
    }

    public static String c(int i9) {
        if (i9 == -13040) {
            return "The operation was cancelled.";
        }
        if (i9 == -13031) {
            return "Object has a checksum which does not match. Please retry the operation.";
        }
        if (i9 == -13030) {
            return "The operation retry limit has been exceeded.";
        }
        if (i9 == -13021) {
            return "User does not have permission to access this object.";
        }
        if (i9 == -13020) {
            return "User is not authenticated, please authenticate using Firebase Authentication and try again.";
        }
        switch (i9) {
            case -13013:
                return "Quota for bucket exceeded, please view quota on www.firebase.google.com/storage.";
            case -13012:
                return "Project does not exist.";
            case -13011:
                return "Bucket does not exist.";
            case -13010:
                return "Object does not exist at location.";
            default:
                return "An unknown error occurred, please check the HTTP result code and inner exception for server response.";
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        Throwable th = this.f11031b;
        if (th == this) {
            return null;
        }
        return th;
    }
}
