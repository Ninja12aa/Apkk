package qa;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.location.places.Place;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class m extends Handler {

    /* renamed from: b, reason: collision with root package name */
    private static m f33053b;

    /* renamed from: a, reason: collision with root package name */
    private WeakReference f33054a;

    private m(Looper looper, na.d dVar) {
        super(looper);
        this.f33054a = new WeakReference(dVar);
    }

    public static synchronized m a(Looper looper, na.d dVar) {
        m mVar;
        synchronized (m.class) {
            try {
                if (f33053b == null) {
                    f33053b = new m(looper, dVar);
                }
                mVar = f33053b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        String str2;
        if (((na.d) this.f33054a.get()) != null) {
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 == 1) {
                    sb3 = new StringBuilder();
                    str2 = "device info payload error. ";
                } else {
                    if (i10 != 2) {
                        switch (i10) {
                            case 10:
                                sb2 = new StringBuilder();
                                str = "remote config started. fetching ";
                                break;
                            case 11:
                                sb3 = new StringBuilder();
                                str2 = "remote config error. ";
                                break;
                            case 12:
                                sb2 = new StringBuilder();
                                str = "remote config fetched successfully. ";
                                break;
                            default:
                                switch (i10) {
                                    case 20:
                                        sb2 = new StringBuilder();
                                        str = "beacon started. ";
                                        break;
                                    case 21:
                                        sb3 = new StringBuilder();
                                        str2 = "beacon error. ";
                                        break;
                                    case 22:
                                        sb2 = new StringBuilder();
                                        str = "beacon successed. ";
                                        break;
                                    default:
                                        switch (i10) {
                                            case Place.TYPE_FURNITURE_STORE /* 40 */:
                                                sb2 = new StringBuilder();
                                                str = "s request started. ";
                                                break;
                                            case Place.TYPE_GAS_STATION /* 41 */:
                                                sb3 = new StringBuilder();
                                                str2 = "s request error. ";
                                                break;
                                            case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                                                sb2 = new StringBuilder();
                                                str = "s request successed. ";
                                                break;
                                            default:
                                                switch (i10) {
                                                    case Place.TYPE_HOSPITAL /* 50 */:
                                                        sb2 = new StringBuilder();
                                                        sb2.append("GET request to ");
                                                        sb2.append(((n) message.obj).i());
                                                        sb2.append(" started.");
                                                        pa.a.a(m.class, 0, sb2.toString());
                                                        break;
                                                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                                                        sb3 = new StringBuilder();
                                                        str2 = "GET request error with HTTP code: ";
                                                        break;
                                                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                                                        sb2 = new StringBuilder();
                                                        str = "GET request succeeded with: ";
                                                        break;
                                                    case Place.TYPE_LAUNDRY /* 53 */:
                                                        sb2 = new StringBuilder();
                                                        sb2.append("POST request to ");
                                                        sb2.append(message.obj);
                                                        sb2.append(" started.");
                                                        pa.a.a(m.class, 0, sb2.toString());
                                                        break;
                                                    case Place.TYPE_LAWYER /* 54 */:
                                                        sb3 = new StringBuilder();
                                                        sb3.append("POST request to ");
                                                        sb3.append(message.obj);
                                                        sb3.append("error.");
                                                        pa.a.a(m.class, 3, sb3.toString());
                                                        break;
                                                    case Place.TYPE_LIBRARY /* 55 */:
                                                        sb2 = new StringBuilder();
                                                        sb2.append("POST request to ");
                                                        sb2.append(message.obj);
                                                        sb2.append(" successfully.");
                                                        pa.a.a(m.class, 0, sb2.toString());
                                                        break;
                                                }
                                        }
                                }
                        }
                    }
                    sb2 = new StringBuilder();
                    str = "device info payload successed. ";
                }
                sb3.append(str2);
                sb3.append(message.obj);
                pa.a.a(m.class, 3, sb3.toString());
                return;
            }
            sb2 = new StringBuilder();
            str = "device info payload started. ";
            sb2.append(str);
            sb2.append(message.obj);
            pa.a.a(m.class, 0, sb2.toString());
        }
    }
}
