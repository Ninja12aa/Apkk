package f5;

import B.AbstractC0025m0;
import android.os.Build;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import k5.C1374a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0967H implements io.flutter.plugin.common.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Q3.c f7509H;

    public C0967H(Q3.c cVar) {
        this.f7509H = cVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Q3.c cVar = this.f7509H;
        C1374a c1374a = (C1374a) cVar.f3867L;
        if (c1374a != null) {
            String str = methodCall.f7810a;
            int i6 = 2;
            boolean z3 = false;
            char c6 = 65535;
            switch (str.hashCode()) {
                case -1937987631:
                    if (str.equals("SensitiveContent.getContentSensitivity")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case 598223325:
                    if (str.equals("SensitiveContent.setContentSensitivity")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 1615625817:
                    if (str.equals("SensitiveContent.isSupported")) {
                        c6 = 2;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    try {
                        int a6 = c1374a.a();
                        if (a6 != 0) {
                            if (a6 != 1) {
                                if (a6 != 2) {
                                    i6 = 3;
                                }
                            } else {
                                i6 = 1;
                            }
                        } else {
                            i6 = 0;
                        }
                        ((io.flutter.plugin.common.a) result).a(Integer.valueOf(i6));
                        return;
                    } catch (IllegalArgumentException | IllegalStateException e5) {
                        ((io.flutter.plugin.common.a) result).c("error", e5.getMessage(), null);
                        return;
                    }
                case 1:
                    int intValue = ((Integer) methodCall.f7811b).intValue();
                    try {
                        C1374a c1374a2 = (C1374a) cVar.f3867L;
                        if (intValue != 0) {
                            if (intValue != 1) {
                                if (intValue != 2) {
                                    throw new IllegalArgumentException(AbstractC0025m0.k("contentSensitivityIndex ", intValue, " not known to the SensitiveContentChannel."));
                                }
                            } else {
                                i6 = 1;
                            }
                        } else {
                            i6 = 0;
                        }
                        c1374a2.b(i6);
                        return;
                    } catch (IllegalArgumentException | IllegalStateException e6) {
                        ((io.flutter.plugin.common.a) result).c("error", e6.getMessage(), null);
                        return;
                    }
                case 2:
                    c1374a.getClass();
                    if (Build.VERSION.SDK_INT >= 35) {
                        z3 = true;
                    }
                    ((io.flutter.plugin.common.a) result).a(Boolean.valueOf(z3));
                    return;
                default:
                    ((io.flutter.plugin.common.a) result).b();
                    return;
            }
        }
    }
}
