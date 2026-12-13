package s2;

import A6.n;
import J2.C0077d;
import J2.N;
import J5.B;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import kotlin.jvm.internal.k;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import q2.C1156a;
import q2.s;
import r2.C1196j;
import t2.h;
import u2.j;
import u7.C1313c;
import u7.C1326p;
import u7.C1329s;
import u7.C1336z;
import w0.AbstractC1404c;
import y0.C1510e;
import y0.C1518m;
import y0.C1520o;
import y0.C1525t;
import y0.RunnableC1507b;
import y7.g;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15984b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15985c;

    public /* synthetic */ d(int i9, Object obj, Object obj2) {
        this.f15983a = i9;
        this.f15984b = obj;
        this.f15985c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9 = 6;
        int i10 = 2;
        int i11 = 1;
        Object obj = this.f15985c;
        Object obj2 = this.f15984b;
        switch (this.f15983a) {
            case 0:
                View view = (View) obj2;
                e this$0 = (e) obj;
                if (!O2.a.b(e.class)) {
                    try {
                        k.f(this$0, "this$0");
                        if (!(view instanceof EditText)) {
                            break;
                        } else {
                            this$0.b(view);
                            break;
                        }
                    } catch (Throwable th) {
                        O2.a.a(th, e.class);
                        return;
                    }
                }
                break;
            case 1:
                List list = (List) obj;
                Integer num = (Integer) obj2;
                if (!g.N(h.f16215a, num) && g.N(h.f16216b, num)) {
                    if (h.f16219e < 5) {
                        h.b().addAll(0, list);
                        h.f16219e++;
                        break;
                    } else {
                        h.b().clear();
                        h.f16219e = 0;
                        break;
                    }
                }
                break;
            case 2:
                String str = (String) obj2;
                Bundle bundle = (Bundle) obj;
                if (!O2.a.b(u2.c.class)) {
                    try {
                        new C1196j(s.a(), (String) null).d(str, bundle);
                        break;
                    } catch (Throwable th2) {
                        O2.a.a(th2, u2.c.class);
                        return;
                    }
                }
                break;
            case 3:
                u2.k this$02 = (u2.k) obj2;
                j jVar = (j) obj;
                if (!O2.a.b(u2.k.class)) {
                    try {
                        k.f(this$02, "this$0");
                        try {
                            Timer timer = this$02.f16525c;
                            if (timer != null) {
                                timer.cancel();
                            }
                            this$02.f16526d = null;
                            Timer timer2 = new Timer();
                            timer2.scheduleAtFixedRate(jVar, 0L, 1000L);
                            this$02.f16525c = timer2;
                            break;
                        } catch (Exception e9) {
                            Log.e(u2.k.f16522e, "Error scheduling indexing job", e9);
                            return;
                        }
                    } catch (Throwable th3) {
                        O2.a.a(th3, u2.k.class);
                        return;
                    }
                }
                break;
            case 4:
                String str2 = (String) obj2;
                u2.k this$03 = (u2.k) obj;
                if (!O2.a.b(u2.k.class)) {
                    try {
                        k.f(this$03, "this$0");
                        byte[] bytes = str2.getBytes(P7.a.f5348a);
                        k.e(bytes, "this as java.lang.String).getBytes(charset)");
                        String w9 = N.w("MD5", bytes);
                        Date date = C1156a.f15477y;
                        C1156a o8 = E2.e.o();
                        if (w9 != null && w9.equals(this$03.f16526d)) {
                            break;
                        } else {
                            String str3 = u2.k.f16522e;
                            this$03.b(android.support.v4.media.session.b.b(str2, o8, s.b()), w9);
                            break;
                        }
                    } catch (Throwable th4) {
                        O2.a.a(th4, u2.k.class);
                        return;
                    }
                }
                break;
            case 5:
                O7.k kVar = new O7.k(i11);
                C1329s c1329s = (C1329s) obj2;
                C1326p c1326p = c1329s.f16703b;
                String messageArg = (String) obj;
                k.f(messageArg, "messageArg");
                C4.k kVar2 = c1326p.f16692a;
                kVar2.getClass();
                if (!((C1313c) kVar2.f1097b).d(c1329s)) {
                    h.e.n("missing-instance-error", "Callback to `JavaScriptChannel.postMessage` failed because native instance was not in the instance manager.", StringUtils.EMPTY);
                    break;
                } else {
                    new B(kVar2.f1096a, "dev.flutter.pigeon.webview_flutter_android.JavaScriptChannel.postMessage", (Object) kVar2.n(), (Object) null, 16).E(y7.h.K(c1329s, messageArg), new C1336z(kVar, i10));
                    break;
                }
            case 6:
                AbstractC1404c.f17232a = (AudioManager) ((Context) obj2).getSystemService("audio");
                ((C1510e) obj).c();
                break;
            case 7:
                ((n) obj2).f166b.c(obj);
                break;
            case 8:
                D2.n nVar = (D2.n) obj2;
                Object apply = ((C0.B) obj).apply(nVar.f1419f);
                nVar.f1419f = apply;
                RunnableC1507b runnableC1507b = new RunnableC1507b(nVar, apply, i11);
                C1525t c1525t = (C1525t) nVar.f1416c;
                if (c1525t.f17726a.getLooper().getThread().isAlive()) {
                    c1525t.c(runnableC1507b);
                    break;
                }
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                C1520o c1520o = (C1520o) obj2;
                c1520o.getClass();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                ((Context) obj).registerReceiver(new C0077d(c1520o, i9), intentFilter);
                break;
            default:
                C1520o c1520o2 = (C1520o) ((C0077d) obj2).f3552b;
                c1520o2.getClass();
                Context context = (Context) obj;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            i9 = type != 9 ? 8 : 7;
                                        }
                                        i9 = 5;
                                    }
                                }
                                i9 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i9 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                case 10:
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                case 12:
                                case 14:
                                case 15:
                                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                    i9 = 4;
                                    break;
                                case 13:
                                    i9 = 5;
                                    break;
                                case 18:
                                    i9 = 2;
                                    break;
                                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i9 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i9 = 1;
                        }
                    } catch (SecurityException unused) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i9 != 5) {
                        c1520o2.c(i9);
                        break;
                    } else {
                        try {
                            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                            telephonyManager.getClass();
                            C1518m c1518m = new C1518m(c1520o2);
                            telephonyManager.registerTelephonyCallback(c1520o2.f17709a, c1518m);
                            telephonyManager.unregisterTelephonyCallback(c1518m);
                            break;
                        } catch (RuntimeException unused2) {
                            c1520o2.c(5);
                            return;
                        }
                    }
                }
                i9 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                c1520o2.c(i9);
                break;
        }
    }
}
