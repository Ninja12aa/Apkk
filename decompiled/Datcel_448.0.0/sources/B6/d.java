package B6;

import E0.C0037b;
import E0.C0039d;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class d extends AudioDeviceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f443a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f444b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f443a = i9;
        this.f444b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] addedDevices) {
        switch (this.f443a) {
            case 0:
                k.f(addedDevices, "addedDevices");
                ArrayList arrayList = new ArrayList(addedDevices.length);
                for (AudioDeviceInfo audioDeviceInfo : addedDevices) {
                    arrayList.add(android.support.v4.media.session.b.m(audioDeviceInfo));
                }
                ((e) this.f444b).j("onAudioDevicesAdded", arrayList);
                break;
            default:
                C0039d c0039d = (C0039d) this.f444b;
                c0039d.a(C0037b.c(c0039d.f1904a, c0039d.f1912i, c0039d.f1911h));
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] removedDevices) {
        switch (this.f443a) {
            case 0:
                k.f(removedDevices, "removedDevices");
                ArrayList arrayList = new ArrayList(removedDevices.length);
                for (AudioDeviceInfo audioDeviceInfo : removedDevices) {
                    arrayList.add(android.support.v4.media.session.b.m(audioDeviceInfo));
                }
                ((e) this.f444b).j("onAudioDevicesRemoved", arrayList);
                break;
            default:
                C0039d c0039d = (C0039d) this.f444b;
                if (AbstractC1527v.l(removedDevices, c0039d.f1911h)) {
                    c0039d.f1911h = null;
                }
                c0039d.a(C0037b.c(c0039d.f1904a, c0039d.f1912i, c0039d.f1911h));
                break;
        }
    }
}
