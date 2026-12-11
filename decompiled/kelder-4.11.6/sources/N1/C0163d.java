package N1;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.CustomTabActivity;
import com.facebook.CustomTabMainActivity;
import com.facebook.appevents.InternalAppEventsLogger;
import com.google.android.gms.internal.measurement.U1;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import g3.C1390o0;
import g3.C1396q0;
import g3.X;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: N1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0163d extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static C0163d f2638c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2639a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2640b;

    public /* synthetic */ C0163d(Activity activity, int i5) {
        this.f2639a = i5;
        this.f2640b = activity;
    }

    public static final /* synthetic */ C0163d a() {
        if (S1.a.b(C0163d.class)) {
            return null;
        }
        try {
            return f2638c;
        } catch (Throwable th) {
            S1.a.a(C0163d.class, th);
            return null;
        }
    }

    public void finalize() {
        switch (this.f2639a) {
            case 0:
                if (!S1.a.b(this)) {
                    try {
                        if (!S1.a.b(this)) {
                            try {
                                R0.b a3 = R0.b.a((Context) this.f2640b);
                                kotlin.jvm.internal.l.e(a3, "getInstance(applicationContext)");
                                a3.d(this);
                                break;
                            } catch (Throwable th) {
                                S1.a.a(this, th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        S1.a.a(this, th2);
                        return;
                    }
                }
                break;
            default:
                super.finalize();
                break;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        char c6;
        Object obj = this.f2640b;
        switch (this.f2639a) {
            case 0:
                if (!S1.a.b(this)) {
                    try {
                        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(context);
                        StringBuilder sb = new StringBuilder("bf_");
                        sb.append(intent != null ? intent.getStringExtra("event_name") : null);
                        String sb2 = sb.toString();
                        Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
                        Bundle bundle = new Bundle();
                        Set<String> keySet = bundleExtra != null ? bundleExtra.keySet() : null;
                        if (keySet != null) {
                            for (String key : keySet) {
                                kotlin.jvm.internal.l.e(key, "key");
                                Pattern compile = Pattern.compile("[^0-9a-zA-Z _-]");
                                kotlin.jvm.internal.l.e(compile, "compile(...)");
                                String replaceAll = compile.matcher(key).replaceAll("-");
                                kotlin.jvm.internal.l.e(replaceAll, "replaceAll(...)");
                                Pattern compile2 = Pattern.compile("^[ -]*");
                                kotlin.jvm.internal.l.e(compile2, "compile(...)");
                                String replaceAll2 = compile2.matcher(replaceAll).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                kotlin.jvm.internal.l.e(replaceAll2, "replaceAll(...)");
                                Pattern compile3 = Pattern.compile("[ -]*$");
                                kotlin.jvm.internal.l.e(compile3, "compile(...)");
                                String replaceAll3 = compile3.matcher(replaceAll2).replaceAll(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                                kotlin.jvm.internal.l.e(replaceAll3, "replaceAll(...)");
                                bundle.putString(replaceAll3, (String) bundleExtra.get(key));
                            }
                        }
                        internalAppEventsLogger.logEvent(sb2, bundle);
                        break;
                    } catch (Throwable th) {
                        S1.a.a(this, th);
                        return;
                    }
                }
                break;
            case 1:
                kotlin.jvm.internal.l.f(context, "context");
                kotlin.jvm.internal.l.f(intent, "intent");
                ((CustomTabActivity) obj).finish();
                break;
            case 2:
                kotlin.jvm.internal.l.f(context, "context");
                kotlin.jvm.internal.l.f(intent, "intent");
                CustomTabMainActivity customTabMainActivity = (CustomTabMainActivity) obj;
                Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                int i5 = CustomTabMainActivity.f6666U;
                intent2.setAction("CustomTabMainActivity.action_refresh");
                intent2.putExtra("CustomTabMainActivity.extra_url", intent.getStringExtra("CustomTabMainActivity.extra_url"));
                intent2.addFlags(603979776);
                customTabMainActivity.startActivity(intent2);
                break;
            default:
                C1396q0 c1396q0 = (C1396q0) obj;
                if (intent == null) {
                    X x6 = c1396q0.f9713X;
                    C1396q0.i(x6);
                    x6.f9398a0.a("App receiver called with null intent");
                    break;
                } else {
                    String action = intent.getAction();
                    if (action == null) {
                        X x7 = c1396q0.f9713X;
                        C1396q0.i(x7);
                        x7.f9398a0.a("App receiver called with null action");
                        break;
                    } else {
                        int hashCode = action.hashCode();
                        if (hashCode != -1928239649) {
                            if (hashCode == 1279883384 && action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                                c6 = 1;
                            }
                            c6 = 65535;
                        } else {
                            if (action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
                                c6 = 0;
                            }
                            c6 = 65535;
                        }
                        if (c6 != 0) {
                            if (c6 != 1) {
                                X x8 = c1396q0.f9713X;
                                C1396q0.i(x8);
                                x8.f9398a0.a("App receiver called with unknown action");
                                break;
                            } else {
                                X x9 = c1396q0.f9713X;
                                C1396q0.i(x9);
                                x9.f9403f0.a("[sgtm] App Receiver notified batches are available");
                                C1390o0 c1390o0 = c1396q0.f9714Y;
                                C1396q0.i(c1390o0);
                                c1390o0.L(new A3.a(20, this));
                                break;
                            }
                        } else {
                            U1.a();
                            if (c1396q0.f9711V.N(null, g3.G.f9090P0)) {
                                X x10 = c1396q0.f9713X;
                                C1396q0.i(x10);
                                x10.f9403f0.a("App receiver notified triggers are available");
                                C1390o0 c1390o02 = c1396q0.f9714Y;
                                C1396q0.i(c1390o02);
                                c1390o02.L(new A3.a(21, c1396q0));
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    public C0163d(C1396q0 c1396q0) {
        this.f2639a = 3;
        this.f2640b = c1396q0;
    }

    public C0163d(Context context) {
        this.f2639a = 0;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.l.e(applicationContext, "context.applicationContext");
        this.f2640b = applicationContext;
    }
}
