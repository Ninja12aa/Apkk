package B1;

import G5.i;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements OutcomeReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f654a;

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
        A1.a aVar;
        String str2;
        A1.a aVar2;
        switch (this.f654a) {
            case 0:
                Exception exc = (Exception) th;
                i.f("error", exc);
                if (!R1.a.b(e.class)) {
                    try {
                        str = e.f656b;
                    } catch (Throwable th2) {
                        R1.a.a(th2, e.class);
                    }
                    Log.d(str, "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                    if (!R1.a.b(e.class)) {
                        try {
                            aVar = e.f658d;
                        } catch (Throwable th3) {
                            R1.a.a(th3, e.class);
                        }
                        if (aVar != null) {
                            Bundle bundle = new Bundle();
                            bundle.putString("gps_ara_failed_reason", exc.toString());
                            aVar.a("gps_ara_failed", bundle);
                            return;
                        }
                        i.i("gpsDebugLogger");
                        throw null;
                    }
                    aVar = null;
                    if (aVar != null) {
                    }
                }
                str = null;
                Log.d(str, "OUTCOME_RECEIVER_TRIGGER_FAILURE");
                if (!R1.a.b(e.class)) {
                }
                aVar = null;
                if (aVar != null) {
                }
            default:
                Exception exc2 = (Exception) th;
                i.f("error", exc2);
                if (!R1.a.b(C1.a.class)) {
                    try {
                        str2 = C1.a.f677b;
                    } catch (Throwable th4) {
                        R1.a.a(th4, C1.a.class);
                    }
                    Log.e(str2, exc2.toString());
                    if (!R1.a.b(C1.a.class)) {
                        try {
                            aVar2 = C1.a.f681f;
                        } catch (Throwable th5) {
                            R1.a.a(th5, C1.a.class);
                        }
                        if (aVar2 != null) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putString("gps_pa_failed_reason", exc2.toString());
                            aVar2.a("gps_pa_failed", bundle2);
                            return;
                        }
                        i.i("gpsDebugLogger");
                        throw null;
                    }
                    aVar2 = null;
                    if (aVar2 != null) {
                    }
                }
                str2 = null;
                Log.e(str2, exc2.toString());
                if (!R1.a.b(C1.a.class)) {
                }
                aVar2 = null;
                if (aVar2 != null) {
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
    public final void onResult(Object obj) {
        String str;
        A1.a aVar;
        String str2;
        A1.a aVar2;
        switch (this.f654a) {
            case 0:
                i.f("result", obj);
                if (!R1.a.b(e.class)) {
                    try {
                        str = e.f656b;
                    } catch (Throwable th) {
                        R1.a.a(th, e.class);
                    }
                    Log.d(str, "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                    if (!R1.a.b(e.class)) {
                        try {
                            aVar = e.f658d;
                        } catch (Throwable th2) {
                            R1.a.a(th2, e.class);
                        }
                        if (aVar != null) {
                            aVar.a("gps_ara_succeed", null);
                            return;
                        } else {
                            i.i("gpsDebugLogger");
                            throw null;
                        }
                    }
                    aVar = null;
                    if (aVar != null) {
                    }
                }
                str = null;
                Log.d(str, "OUTCOME_RECEIVER_TRIGGER_SUCCESS");
                if (!R1.a.b(e.class)) {
                }
                aVar = null;
                if (aVar != null) {
                }
            default:
                i.f("result", obj);
                if (!R1.a.b(C1.a.class)) {
                    try {
                        str2 = C1.a.f677b;
                    } catch (Throwable th3) {
                        R1.a.a(th3, C1.a.class);
                    }
                    Log.i(str2, "Successfully joined custom audience");
                    if (!R1.a.b(C1.a.class)) {
                        try {
                            aVar2 = C1.a.f681f;
                        } catch (Throwable th4) {
                            R1.a.a(th4, C1.a.class);
                        }
                        if (aVar2 != null) {
                            aVar2.a("gps_pa_succeed", null);
                            return;
                        } else {
                            i.i("gpsDebugLogger");
                            throw null;
                        }
                    }
                    aVar2 = null;
                    if (aVar2 != null) {
                    }
                }
                str2 = null;
                Log.i(str2, "Successfully joined custom audience");
                if (!R1.a.b(C1.a.class)) {
                }
                aVar2 = null;
                if (aVar2 != null) {
                }
        }
    }
}
