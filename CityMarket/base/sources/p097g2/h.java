package p097g2;

import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SpeechToTextPlugin.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/csdcorp/speech_to_text/SpeechToTextPlugin$setupBluetooth$mProfileListener$1", "Landroid/bluetooth/BluetoothProfile$ServiceListener;", "onServiceConnected", "", "profile", "", "proxy", "Landroid/bluetooth/BluetoothProfile;", "onServiceDisconnected", "speech_to_text_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class h implements BluetoothProfile.ServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f27489a;

    public h(g gVar) {
        this.f27489a = gVar;
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int profile, BluetoothProfile proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        if (profile == 1) {
            BluetoothHeadset bluetoothHeadset = (BluetoothHeadset) proxy;
            g gVar = this.f27489a;
            gVar.f27481u = bluetoothHeadset;
            gVar.c("Found a headset: " + bluetoothHeadset);
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int profile) {
        if (profile == 1) {
            g gVar = this.f27489a;
            gVar.c("Clearing headset: ");
            gVar.f27481u = null;
        }
    }
}
