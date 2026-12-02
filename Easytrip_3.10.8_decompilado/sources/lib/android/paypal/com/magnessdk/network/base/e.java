package lib.android.paypal.com.magnessdk.network.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import lib.android.paypal.com.magnessdk.MagnesSDK;
import lib.android.paypal.com.magnessdk.c;

/* loaded from: classes4.dex */
public final class e extends Handler {
    private static e b = null;
    private static final String c = "GET request to ";
    private static final String d = "POST request to ";
    private WeakReference<MagnesSDK> a;

    /* loaded from: classes4.dex */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.h.EnumC0139c.values().length];
            a = iArr;
            try {
                iArr[c.h.EnumC0139c.GET_REQUEST_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.h.EnumC0139c.GET_REQUEST_SUCCEEDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.h.EnumC0139c.GET_REQUEST_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.h.EnumC0139c.POST_REQUEST_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.h.EnumC0139c.POST_REQUEST_SUCCEEDED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[c.h.EnumC0139c.POST_REQUEST_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private e(Looper looper, MagnesSDK magnesSDK) {
        super(looper);
        this.a = new WeakReference<>(magnesSDK);
    }

    public static synchronized e a(Looper looper, MagnesSDK magnesSDK) {
        e eVar;
        synchronized (e.class) {
            if (b == null) {
                b = new e(looper, magnesSDK);
            }
            eVar = b;
        }
        return eVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0025. Please report as an issue. */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        c.h.EnumC0139c a2;
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        if (this.a.get() == null || (a2 = c.h.EnumC0139c.a(message.what)) == null) {
            return;
        }
        switch (a.a[a2.ordinal()]) {
            case 1:
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 0, c + c.h.d.RAMP_CONFIG_URL.toString());
            case 2:
                sb = new StringBuilder(c);
                sb.append(message.obj);
                str = " succeeded";
                sb.append(str);
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 0, sb.toString());
                return;
            case 3:
                sb2 = new StringBuilder(c);
                sb2.append(message.obj);
                sb2.append(" error.");
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 3, sb2.toString());
                return;
            case 4:
                sb = new StringBuilder(d);
                sb.append(message.obj);
                str = " started.";
                sb.append(str);
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 0, sb.toString());
                return;
            case 5:
                sb = new StringBuilder(d);
                sb.append(message.obj);
                str = " successfully.";
                sb.append(str);
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 0, sb.toString());
                return;
            case 6:
                sb2 = new StringBuilder(d);
                sb2.append(message.obj);
                sb2.append(" error.");
                lib.android.paypal.com.magnessdk.log.a.a((Class<?>) e.class, 3, sb2.toString());
                return;
            default:
                return;
        }
    }
}
