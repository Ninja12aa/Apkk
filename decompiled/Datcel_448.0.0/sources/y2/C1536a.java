package y2;

import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import kotlin.jvm.internal.k;
import x2.C1438a;
import z2.C1553b;

/* renamed from: y2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1536a implements OutcomeReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17825a;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onError(Throwable th) {
        String str;
        C1438a c1438a;
        String str2;
        C1438a c1438a2;
        switch (this.f17825a) {
            case 0:
                Exception error = (Exception) th;
                k.f(error, "error");
                if (!O2.a.b(C1537b.class)) {
                    try {
                        str = C1537b.f17827b;
                    } catch (Throwable th2) {
                        O2.a.a(th2, C1537b.class);
                    }
                    Log.d(str, "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                    if (!O2.a.b(C1537b.class)) {
                        try {
                            c1438a = C1537b.f17829d;
                        } catch (Throwable th3) {
                            O2.a.a(th3, C1537b.class);
                        }
                        if (c1438a == null) {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle = new Bundle();
                        bundle.putString("gps_ara_failed_reason", error.toString());
                        c1438a.a("gps_ara_failed", bundle);
                        return;
                    }
                    c1438a = null;
                    if (c1438a == null) {
                    }
                }
                str = null;
                Log.d(str, "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                if (!O2.a.b(C1537b.class)) {
                }
                c1438a = null;
                if (c1438a == null) {
                }
            default:
                Exception error2 = (Exception) th;
                k.f(error2, "error");
                if (!O2.a.b(C1553b.class)) {
                    try {
                        str2 = C1553b.f18012b;
                    } catch (Throwable th4) {
                        O2.a.a(th4, C1553b.class);
                    }
                    Log.e(str2, error2.toString());
                    if (!O2.a.b(C1553b.class)) {
                        try {
                            c1438a2 = C1553b.f18016f;
                        } catch (Throwable th5) {
                            O2.a.a(th5, C1553b.class);
                        }
                        if (c1438a2 == null) {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("gps_pa_failed_reason", error2.toString());
                        c1438a2.a("gps_pa_failed", bundle2);
                        return;
                    }
                    c1438a2 = null;
                    if (c1438a2 == null) {
                    }
                }
                str2 = null;
                Log.e(str2, error2.toString());
                if (!O2.a.b(C1553b.class)) {
                }
                c1438a2 = null;
                if (c1438a2 == null) {
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onResult(Object result) {
        String str;
        C1438a c1438a;
        String str2;
        C1438a c1438a2;
        switch (this.f17825a) {
            case 0:
                k.f(result, "result");
                if (!O2.a.b(C1537b.class)) {
                    try {
                        str = C1537b.f17827b;
                    } catch (Throwable th) {
                        O2.a.a(th, C1537b.class);
                    }
                    Log.d(str, "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                    if (!O2.a.b(C1537b.class)) {
                        try {
                            c1438a = C1537b.f17829d;
                        } catch (Throwable th2) {
                            O2.a.a(th2, C1537b.class);
                        }
                        if (c1438a != null) {
                            c1438a.a("gps_ara_succeed", null);
                            return;
                        } else {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                    }
                    c1438a = null;
                    if (c1438a != null) {
                    }
                }
                str = null;
                Log.d(str, "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                if (!O2.a.b(C1537b.class)) {
                }
                c1438a = null;
                if (c1438a != null) {
                }
            default:
                k.f(result, "result");
                if (!O2.a.b(C1553b.class)) {
                    try {
                        str2 = C1553b.f18012b;
                    } catch (Throwable th3) {
                        O2.a.a(th3, C1553b.class);
                    }
                    Log.i(str2, "Successfully joined custom audience");
                    if (!O2.a.b(C1553b.class)) {
                        try {
                            c1438a2 = C1553b.f18016f;
                        } catch (Throwable th4) {
                            O2.a.a(th4, C1553b.class);
                        }
                        if (c1438a2 != null) {
                            c1438a2.a("gps_pa_succeed", null);
                            return;
                        } else {
                            k.k("gpsDebugLogger");
                            throw null;
                        }
                    }
                    c1438a2 = null;
                    if (c1438a2 != null) {
                    }
                }
                str2 = null;
                Log.i(str2, "Successfully joined custom audience");
                if (!O2.a.b(C1553b.class)) {
                }
                c1438a2 = null;
                if (c1438a2 != null) {
                }
        }
    }
}
