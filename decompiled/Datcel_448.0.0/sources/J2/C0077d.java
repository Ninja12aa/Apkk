package J2;

import E0.C0037b;
import E0.C0039d;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.CustomTabMainActivity;
import com.google.android.play.core.install.zza;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import o2.C1029a;
import o4.C1033c;
import org.apache.tika.utils.StringUtils;
import r2.C1196j;
import s0.C1227b;
import w6.AbstractC1422b;
import y0.C1520o;

/* renamed from: J2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077d extends BroadcastReceiver {

    /* renamed from: c, reason: collision with root package name */
    public static C0077d f3550c;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3551a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3552b;

    public /* synthetic */ C0077d(Object obj, int i9) {
        this.f3551a = i9;
        this.f3552b = obj;
    }

    public static final /* synthetic */ C0077d a() {
        if (O2.a.b(C0077d.class)) {
            return null;
        }
        try {
            return f3550c;
        } catch (Throwable th) {
            O2.a.a(th, C0077d.class);
            return null;
        }
    }

    public void finalize() {
        switch (this.f3551a) {
            case 0:
                if (!O2.a.b(this)) {
                    try {
                        if (!O2.a.b(this)) {
                            try {
                                C1227b a2 = C1227b.a((Context) this.f3552b);
                                kotlin.jvm.internal.k.e(a2, "getInstance(applicationContext)");
                                a2.d(this);
                                break;
                            } catch (Throwable th) {
                                O2.a.a(th, this);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, this);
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
        BluetoothDevice bluetoothDevice;
        switch (this.f3551a) {
            case 0:
                if (O2.a.b(this)) {
                    return;
                }
                try {
                    C1196j c1196j = new C1196j(context, (String) null);
                    StringBuilder sb = new StringBuilder("bf_");
                    sb.append(intent != null ? intent.getStringExtra("event_name") : null);
                    String sb2 = sb.toString();
                    Bundle bundleExtra = intent != null ? intent.getBundleExtra("event_args") : null;
                    Bundle bundle = new Bundle();
                    Set<String> keySet = bundleExtra != null ? bundleExtra.keySet() : null;
                    if (keySet != null) {
                        for (String key : keySet) {
                            kotlin.jvm.internal.k.e(key, "key");
                            Pattern compile = Pattern.compile("[^0-9a-zA-Z _-]");
                            kotlin.jvm.internal.k.e(compile, "compile(...)");
                            String replaceAll = compile.matcher(key).replaceAll("-");
                            kotlin.jvm.internal.k.e(replaceAll, "replaceAll(...)");
                            Pattern compile2 = Pattern.compile("^[ -]*");
                            kotlin.jvm.internal.k.e(compile2, "compile(...)");
                            String replaceAll2 = compile2.matcher(replaceAll).replaceAll(StringUtils.EMPTY);
                            kotlin.jvm.internal.k.e(replaceAll2, "replaceAll(...)");
                            Pattern compile3 = Pattern.compile("[ -]*$");
                            kotlin.jvm.internal.k.e(compile3, "compile(...)");
                            String replaceAll3 = compile3.matcher(replaceAll2).replaceAll(StringUtils.EMPTY);
                            kotlin.jvm.internal.k.e(replaceAll3, "replaceAll(...)");
                            bundle.putString(replaceAll3, (String) bundleExtra.get(key));
                        }
                    }
                    q2.s sVar = q2.s.f15565a;
                    if (q2.I.c()) {
                        c1196j.d(sb2, bundle);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    O2.a.a(th, this);
                    return;
                }
            case 1:
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(intent, "intent");
                if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                    ((B6.e) this.f3552b).j("onBecomingNoisy", new Object[0]);
                    return;
                }
                return;
            case 2:
                if (isInitialStickyBroadcast()) {
                    return;
                }
                C0039d c0039d = (C0039d) this.f3552b;
                c0039d.a(C0037b.b(context, intent, c0039d.f1912i, c0039d.f1911h));
                return;
            case 3:
                if (!"android.bluetooth.device.action.FOUND".equals(intent.getAction()) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null || bluetoothDevice.getName() == null || bluetoothDevice.getType() == 2) {
                    return;
                }
                Bundle extras = intent.getExtras();
                Objects.requireNonNull(extras);
                short s5 = extras.getShort("android.bluetooth.device.extra.RSSI");
                bluetoothDevice.getName();
                bluetoothDevice.getAddress();
                AbstractC1422b.b("BluetoothPrintPlusPlugin", 3, "\nBlueToothName: " + bluetoothDevice.getName() + "\nMacAddress: " + bluetoothDevice.getAddress() + "\nrssi: " + ((int) s5));
                C1029a c1029a = (C1029a) this.f3552b;
                HashMap hashMap = new HashMap();
                hashMap.put("address", bluetoothDevice.getAddress());
                hashMap.put("name", bluetoothDevice.getName());
                hashMap.put("type", Integer.valueOf(bluetoothDevice.getType()));
                new Handler(Looper.getMainLooper()).post(new Z4.d(22, c1029a, hashMap));
                return;
            case 4:
                C1033c c1033c = (C1033c) this.f3552b;
                c1033c.getClass();
                if (!context.getPackageName().equals(intent.getStringExtra("package.name"))) {
                    c1033c.f14629a.b("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
                    return;
                }
                c1033c.f14629a.b("List of extras in received intent:", new Object[0]);
                for (String str : intent.getExtras().keySet()) {
                    c1033c.f14629a.b("Key: %s; value: %s", str, intent.getExtras().get(str));
                }
                V7.v vVar = c1033c.f14629a;
                vVar.b("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
                vVar.b("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
                vVar.b("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
                zza zzaVar = new zza(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
                c1033c.f14629a.b("ListenerRegistryBroadcastReceiver.onReceive: %s", zzaVar);
                synchronized (c1033c) {
                    Iterator it = new HashSet(c1033c.f14632d).iterator();
                    while (it.hasNext()) {
                        ((F6.b) it.next()).a(zzaVar);
                    }
                }
                return;
            case 5:
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(intent, "intent");
                CustomTabMainActivity customTabMainActivity = (CustomTabMainActivity) this.f3552b;
                Intent intent2 = new Intent(customTabMainActivity, (Class<?>) CustomTabMainActivity.class);
                int i9 = CustomTabMainActivity.f9902c;
                intent2.setAction("CustomTabMainActivity.action_refresh");
                intent2.putExtra("CustomTabMainActivity.extra_url", intent.getStringExtra("CustomTabMainActivity.extra_url"));
                intent2.addFlags(603979776);
                customTabMainActivity.startActivity(intent2);
                return;
            default:
                ((C1520o) this.f3552b).f17709a.execute(new s2.d(10, this, context));
                return;
        }
    }

    public C0077d(Context context) {
        this.f3551a = 0;
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.k.e(applicationContext, "context.applicationContext");
        this.f3552b = applicationContext;
    }
}
