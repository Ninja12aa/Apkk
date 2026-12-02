package M1;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.CustomTabActivity;
import com.facebook.CustomTabMainActivity;
import io.flutter.plugins.urllauncher.WebViewActivity;
import java.util.Set;
import java.util.regex.Pattern;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0132d extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static C0132d f2056c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2057a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f2058b;

    public /* synthetic */ C0132d(Activity activity, int i6) {
        this.f2057a = i6;
        this.f2058b = activity;
    }

    public static final /* synthetic */ C0132d a() {
        if (R1.a.b(C0132d.class)) {
            return null;
        }
        try {
            return f2056c;
        } catch (Throwable th) {
            R1.a.a(th, C0132d.class);
            return null;
        }
    }

    public void finalize() {
        switch (this.f2057a) {
            case 0:
                if (!R1.a.b(this)) {
                    try {
                        if (!R1.a.b(this)) {
                            try {
                                G0.c a6 = G0.c.a(this.f2058b);
                                G5.i.e("getInstance(applicationContext)", a6);
                                a6.d(this);
                                return;
                            } catch (Throwable th) {
                                R1.a.a(th, this);
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, this);
                        return;
                    }
                }
                return;
            default:
                super.finalize();
                return;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Bundle bundle;
        int i6 = this.f2057a;
        Context context2 = this.f2058b;
        switch (i6) {
            case 0:
                if (!R1.a.b(this)) {
                    try {
                        Set<String> set = null;
                        C1776k c1776k = new C1776k(context, (String) null);
                        StringBuilder sb = new StringBuilder("bf_");
                        if (intent != null) {
                            str = intent.getStringExtra("event_name");
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        String sb2 = sb.toString();
                        if (intent != null) {
                            bundle = intent.getBundleExtra("event_args");
                        } else {
                            bundle = null;
                        }
                        Bundle bundle2 = new Bundle();
                        if (bundle != null) {
                            set = bundle.keySet();
                        }
                        if (set != null) {
                            for (String str2 : set) {
                                G5.i.e("key", str2);
                                Pattern compile = Pattern.compile("[^0-9a-zA-Z _-]");
                                G5.i.e("compile(...)", compile);
                                String replaceAll = compile.matcher(str2).replaceAll("-");
                                G5.i.e("replaceAll(...)", replaceAll);
                                Pattern compile2 = Pattern.compile("^[ -]*");
                                G5.i.e("compile(...)", compile2);
                                String replaceAll2 = compile2.matcher(replaceAll).replaceAll("");
                                G5.i.e("replaceAll(...)", replaceAll2);
                                Pattern compile3 = Pattern.compile("[ -]*$");
                                G5.i.e("compile(...)", compile3);
                                String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("");
                                G5.i.e("replaceAll(...)", replaceAll3);
                                bundle2.putString(replaceAll3, (String) bundle.get(str2));
                            }
                        }
                        t1.s sVar = t1.s.f12996a;
                        if (t1.J.c()) {
                            c1776k.d(sb2, bundle2);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                        return;
                    }
                }
                return;
            case 1:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) context2).finish();
                    return;
                }
                return;
            case 2:
                G5.i.f("context", context);
                G5.i.f("intent", intent);
                ((CustomTabActivity) context2).finish();
                return;
            default:
                G5.i.f("context", context);
                G5.i.f("intent", intent);
                CustomTabMainActivity customTabMainActivity = (CustomTabMainActivity) context2;
                Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                int i7 = CustomTabMainActivity.f6472M;
                intent2.setAction("CustomTabMainActivity.action_refresh");
                intent2.putExtra("CustomTabMainActivity.extra_url", intent.getStringExtra("CustomTabMainActivity.extra_url"));
                intent2.addFlags(603979776);
                customTabMainActivity.startActivity(intent2);
                return;
        }
    }

    public C0132d(Context context) {
        this.f2057a = 0;
        Context applicationContext = context.getApplicationContext();
        G5.i.e("context.applicationContext", applicationContext);
        this.f2058b = applicationContext;
    }
}
