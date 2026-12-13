package v6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import android.util.Log;
import com.facebook.CustomTabActivity;
import io.flutter.plugins.urllauncher.WebViewActivity;
import o2.C1029a;
import w6.AbstractC1422b;

/* loaded from: classes.dex */
public final class k extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17190a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17191b;

    public /* synthetic */ k(Object obj, int i9) {
        this.f17190a = i9;
        this.f17191b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i9 = 1;
        int i10 = 0;
        switch (this.f17190a) {
            case 0:
                String action = intent.getAction();
                Log.d(k.class.getName(), action);
                if (!"com.android.example.USB_PERMISSION".equals(action)) {
                    if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(action)) {
                        Log.e("m", "USB Device Detached");
                        if (!((UsbDevice) intent.getParcelableExtra("device")).equals(((m) this.f17191b).f17200c) || ((m) this.f17191b).f17209y == null) {
                            return;
                        }
                        E2.e.B(new j(this, i9));
                        return;
                    }
                    return;
                }
                synchronized (this) {
                    try {
                        ((m) this.f17191b).f17200c = (UsbDevice) intent.getParcelableExtra("device");
                        if (intent.getBooleanExtra("permission", false)) {
                            AbstractC1422b.b("m", 5, "Allow USB Permission");
                            new Thread(new j(this, i10)).start();
                        } else {
                            Log.e("m", "permission denied for accessory ");
                            ((m) this.f17191b).v();
                        }
                    } finally {
                    }
                }
                return;
            case 1:
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(intent, "intent");
                ((B6.e) this.f17191b).j("onScoAudioStateUpdated", Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", -1)), Integer.valueOf(intent.getIntExtra("android.media.extra.SCO_AUDIO_PREVIOUS_STATE", -1)));
                return;
            case 2:
                ((E4.g) this.f17191b).n();
                return;
            case 3:
                if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
                    com.dexterous.flutterlocalnotifications.a aVar = (com.dexterous.flutterlocalnotifications.a) this.f17191b;
                    if (intExtra == 10) {
                        ((C1029a) aVar.f9888c).f14549u.b(1);
                        return;
                    } else {
                        if (intExtra != 12) {
                            return;
                        }
                        ((C1029a) aVar.f9888c).f14549u.b(0);
                        return;
                    }
                }
                return;
            case 4:
                kotlin.jvm.internal.k.f(context, "context");
                kotlin.jvm.internal.k.f(intent, "intent");
                ((CustomTabActivity) this.f17191b).finish();
                return;
            default:
                if ("close action".equals(intent.getAction())) {
                    ((WebViewActivity) this.f17191b).finish();
                    return;
                }
                return;
        }
    }
}
