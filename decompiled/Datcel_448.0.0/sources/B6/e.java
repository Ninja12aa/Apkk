package B6;

import J2.C0077d;
import Z6.r;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.KeyEvent;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.metadata.ClimateForcast;
import t0.AbstractC1259e;
import t0.C1255a;
import t0.C1258d;
import v6.k;
import x7.C1496e;
import y7.C1548d;
import y7.h;
import y7.i;
import y7.s;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f445a;

    /* renamed from: b, reason: collision with root package name */
    public C1258d f446b;

    /* renamed from: c, reason: collision with root package name */
    public C0077d f447c;

    /* renamed from: d, reason: collision with root package name */
    public k f448d;

    /* renamed from: e, reason: collision with root package name */
    public Context f449e;

    /* renamed from: f, reason: collision with root package name */
    public AudioManager f450f;

    /* renamed from: g, reason: collision with root package name */
    public final d f451g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f452h;

    public e(Context applicationContext) {
        kotlin.jvm.internal.k.f(applicationContext, "applicationContext");
        Handler handler = new Handler(Looper.getMainLooper());
        this.f445a = new ArrayList();
        this.f452h = new ArrayList();
        this.f449e = applicationContext;
        Object systemService = applicationContext.getSystemService("audio");
        kotlin.jvm.internal.k.d(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.f450f = (AudioManager) systemService;
        this.f451g = new d(this, 0);
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        d dVar = this.f451g;
        kotlin.jvm.internal.k.d(dVar, "null cannot be cast to non-null type android.media.AudioDeviceCallback");
        audioManager.registerAudioDeviceCallback(dVar, handler);
    }

    public static Boolean l() {
        boolean isHapticPlaybackSupported;
        isHapticPlaybackSupported = AudioManager.isHapticPlaybackSupported();
        return Boolean.valueOf(isHapticPlaybackSupported);
    }

    public final boolean a() {
        Context context;
        Context context2 = this.f449e;
        if (context2 == null) {
            return false;
        }
        C0077d c0077d = this.f447c;
        if (c0077d != null) {
            context2.unregisterReceiver(c0077d);
            this.f447c = null;
        }
        k kVar = this.f448d;
        if (kVar != null && (context = this.f449e) != null) {
            context.unregisterReceiver(kVar);
            this.f448d = null;
        }
        if (this.f446b != null) {
            AudioManager audioManager = this.f450f;
            kotlin.jvm.internal.k.c(audioManager);
            C1258d c1258d = this.f446b;
            kotlin.jvm.internal.k.c(c1258d);
            int a2 = Build.VERSION.SDK_INT >= 26 ? AbstractC1259e.a(audioManager, org.apache.tika.io.b.b(c1258d.f16131f)) : audioManager.abandonAudioFocus(c1258d.f16127b);
            this.f446b = null;
            if (a2 != 1) {
                return false;
            }
        }
        return true;
    }

    public final void b(int i9, int i10, int i11) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.adjustStreamVolume(i9, i10, i11);
    }

    public final void c(Map map) {
        Long q4 = android.support.v4.media.session.b.q(map.get("downTime"));
        kotlin.jvm.internal.k.c(q4);
        long longValue = q4.longValue();
        Long q5 = android.support.v4.media.session.b.q(map.get("eventTime"));
        kotlin.jvm.internal.k.c(q5);
        long longValue2 = q5.longValue();
        Object obj = map.get("action");
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj).intValue();
        Object obj2 = map.get("keyCode");
        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.Int");
        int intValue2 = ((Integer) obj2).intValue();
        Object obj3 = map.get("repeatCount");
        kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type kotlin.Int");
        int intValue3 = ((Integer) obj3).intValue();
        Object obj4 = map.get("metaState");
        kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Int");
        int intValue4 = ((Integer) obj4).intValue();
        Object obj5 = map.get("deviceId");
        kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Int");
        int intValue5 = ((Integer) obj5).intValue();
        Object obj6 = map.get("scanCode");
        kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Int");
        int intValue6 = ((Integer) obj6).intValue();
        Object obj7 = map.get("flags");
        kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Int");
        int intValue7 = ((Integer) obj7).intValue();
        Object obj8 = map.get(ClimateForcast.SOURCE);
        kotlin.jvm.internal.k.d(obj8, "null cannot be cast to non-null type kotlin.Int");
        KeyEvent keyEvent = new KeyEvent(longValue, longValue2, intValue, intValue2, intValue3, intValue4, intValue5, intValue6, intValue7, ((Integer) obj8).intValue());
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.dispatchMediaKeyEvent(keyEvent);
    }

    public final ArrayList d() {
        List<AudioDeviceInfo> availableCommunicationDevices;
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
        kotlin.jvm.internal.k.e(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        ArrayList arrayList = new ArrayList(i.L(availableCommunicationDevices));
        for (AudioDeviceInfo audioDeviceInfo : availableCommunicationDevices) {
            kotlin.jvm.internal.k.c(audioDeviceInfo);
            arrayList.add(android.support.v4.media.session.b.m(audioDeviceInfo));
        }
        return arrayList;
    }

    public final Map e() {
        AudioDeviceInfo communicationDevice;
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        communicationDevice = audioManager.getCommunicationDevice();
        if (communicationDevice == null) {
            return null;
        }
        return android.support.v4.media.session.b.m(communicationDevice);
    }

    public final ArrayList f(int i9) {
        ArrayList arrayList = new ArrayList();
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        AudioDeviceInfo[] devices = audioManager.getDevices(i9);
        kotlin.jvm.internal.k.e(devices, "getDevices(...)");
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            arrayList.add(android.support.v4.media.session.b.m(audioDeviceInfo));
        }
        return arrayList;
    }

    public final ArrayList g() {
        List microphones;
        List<Pair> frequencyResponse;
        List<Pair> channelMapping;
        String description;
        int id;
        int type;
        String address;
        int location;
        int group;
        int indexInTheGroup;
        MicrophoneInfo.Coordinate3F position;
        MicrophoneInfo.Coordinate3F orientation;
        float sensitivity;
        float maxSpl;
        float minSpl;
        int directionality;
        ArrayList arrayList = new ArrayList();
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        microphones = audioManager.getMicrophones();
        kotlin.jvm.internal.k.e(microphones, "getMicrophones(...)");
        Iterator it = microphones.iterator();
        while (it.hasNext()) {
            MicrophoneInfo i9 = B3.d.i(it.next());
            frequencyResponse = i9.getFrequencyResponse();
            kotlin.jvm.internal.k.e(frequencyResponse, "getFrequencyResponse(...)");
            ArrayList arrayList2 = new ArrayList(i.L(frequencyResponse));
            for (Pair pair : frequencyResponse) {
                arrayList2.add(h.K(Double.valueOf(((Number) pair.first).floatValue()), Double.valueOf(((Number) pair.second).floatValue())));
            }
            channelMapping = i9.getChannelMapping();
            kotlin.jvm.internal.k.e(channelMapping, "getChannelMapping(...)");
            ArrayList arrayList3 = new ArrayList(i.L(channelMapping));
            for (Pair pair2 : channelMapping) {
                arrayList3.add(h.K(Integer.valueOf(((Number) pair2.first).intValue()), Integer.valueOf(((Number) pair2.second).intValue())));
            }
            description = i9.getDescription();
            C1496e c1496e = new C1496e("description", description);
            id = i9.getId();
            C1496e c1496e2 = new C1496e("id", Integer.valueOf(id));
            type = i9.getType();
            C1496e c1496e3 = new C1496e("type", Integer.valueOf(type));
            address = i9.getAddress();
            C1496e c1496e4 = new C1496e("address", address);
            location = i9.getLocation();
            C1496e c1496e5 = new C1496e("location", Integer.valueOf(location));
            group = i9.getGroup();
            C1496e c1496e6 = new C1496e("group", Integer.valueOf(group));
            indexInTheGroup = i9.getIndexInTheGroup();
            C1496e c1496e7 = new C1496e("indexInTheGroup", Integer.valueOf(indexInTheGroup));
            position = i9.getPosition();
            kotlin.jvm.internal.k.e(position, "getPosition(...)");
            C1496e c1496e8 = new C1496e("position", android.support.v4.media.session.b.e(position));
            orientation = i9.getOrientation();
            kotlin.jvm.internal.k.e(orientation, "getOrientation(...)");
            C1496e c1496e9 = new C1496e("orientation", android.support.v4.media.session.b.e(orientation));
            C1496e c1496e10 = new C1496e("frequencyResponse", arrayList2);
            C1496e c1496e11 = new C1496e("channelMapping", arrayList3);
            sensitivity = i9.getSensitivity();
            C1496e c1496e12 = new C1496e("sensitivity", Float.valueOf(sensitivity));
            maxSpl = i9.getMaxSpl();
            Iterator it2 = it;
            C1496e c1496e13 = new C1496e("maxSpl", Float.valueOf(maxSpl));
            minSpl = i9.getMinSpl();
            C1496e c1496e14 = new C1496e("minSpl", Float.valueOf(minSpl));
            directionality = i9.getDirectionality();
            arrayList.add(s.F(c1496e, c1496e2, c1496e3, c1496e4, c1496e5, c1496e6, c1496e7, c1496e8, c1496e9, c1496e10, c1496e11, c1496e12, c1496e13, c1496e14, new C1496e("directionality", Integer.valueOf(directionality))));
            it = it2;
        }
        return arrayList;
    }

    public final Integer h(int i9) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        return Integer.valueOf(audioManager.getStreamMaxVolume(i9));
    }

    public final Integer i(int i9) {
        int streamMinVolume;
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        streamMinVolume = audioManager.getStreamMinVolume(i9);
        return Integer.valueOf(streamMinVolume);
    }

    public final void j(String str, Object... objArr) {
        Iterator it = this.f445a.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            ArrayList arrayList = new ArrayList(new C1548d(objArr, false));
            r rVar = aVar.f440a;
            kotlin.jvm.internal.k.c(rVar);
            rVar.a(str, arrayList, null);
        }
    }

    public final Boolean k() {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        return Boolean.valueOf(audioManager.isBluetoothScoOn());
    }

    public final Boolean m() {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        return Boolean.valueOf(audioManager.isMicrophoneMute());
    }

    public final Boolean n() {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    public final void o() {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.loadSoundEffects();
    }

    public final boolean p(List args) {
        boolean z8;
        kotlin.jvm.internal.k.f(args, "args");
        if (this.f446b != null) {
            return true;
        }
        Object obj = args.get(0);
        kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        Map map = (Map) obj;
        Object obj2 = map.get("gainType");
        kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj2).intValue();
        AudioAttributesCompat audioAttributesCompat = C1258d.f16125g;
        if (intValue != 1 && intValue != 2 && intValue != 3 && intValue != 4) {
            throw new IllegalArgumentException(h.e.i(intValue, "Illegal audio focus gain type "));
        }
        c cVar = new c(this, 0);
        Handler handler = new Handler(Looper.getMainLooper());
        if (map.get("audioAttributes") != null) {
            Map map2 = (Map) map.get("audioAttributes");
            kotlin.jvm.internal.k.c(map2);
            int i9 = AudioAttributesCompat.f9130b;
            Y6.f c1255a = Build.VERSION.SDK_INT >= 26 ? new C1255a(27) : new Y6.f(27);
            Object obj3 = map2.get("contentType");
            AudioAttributes.Builder builder = (AudioAttributes.Builder) c1255a.f8065b;
            if (obj3 != null) {
                Object obj4 = map2.get("contentType");
                kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type kotlin.Int");
                builder.setContentType(((Integer) obj4).intValue());
            }
            if (map2.get("flags") != null) {
                Object obj5 = map2.get("flags");
                kotlin.jvm.internal.k.d(obj5, "null cannot be cast to non-null type kotlin.Int");
                builder.setFlags(((Integer) obj5).intValue());
            }
            if (map2.get("usage") != null) {
                Object obj6 = map2.get("usage");
                kotlin.jvm.internal.k.d(obj6, "null cannot be cast to non-null type kotlin.Int");
                c1255a.z(((Integer) obj6).intValue());
            }
            AudioAttributesImpl o8 = c1255a.o();
            audioAttributesCompat = new AudioAttributesCompat();
            audioAttributesCompat.f9131a = o8;
        }
        AudioAttributesCompat audioAttributesCompat2 = audioAttributesCompat;
        if (map.get("willPauseWhenDucked") != null) {
            Object obj7 = map.get("willPauseWhenDucked");
            kotlin.jvm.internal.k.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
            z8 = ((Boolean) obj7).booleanValue();
        } else {
            z8 = false;
        }
        this.f446b = new C1258d(intValue, cVar, handler, audioAttributesCompat2, z8);
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        C1258d c1258d = this.f446b;
        kotlin.jvm.internal.k.c(c1258d);
        boolean z9 = (Build.VERSION.SDK_INT >= 26 ? AbstractC1259e.b(audioManager, org.apache.tika.io.b.b(c1258d.f16131f)) : audioManager.requestAudioFocus(c1258d.f16127b, c1258d.f16129d.f9131a.a(), c1258d.f16126a)) == 1;
        if (z9) {
            if (this.f447c == null) {
                this.f447c = new C0077d(this, 1);
                Context context = this.f449e;
                kotlin.jvm.internal.k.c(context);
                J.d.d(context, this.f447c, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
            }
            if (this.f448d == null) {
                this.f448d = new k(this, 1);
                Context context2 = this.f449e;
                kotlin.jvm.internal.k.c(context2);
                J.d.d(context2, this.f448d, new IntentFilter("android.media.ACTION_SCO_AUDIO_STATE_UPDATED"));
            }
        }
        return z9;
    }

    public final void q(int i9) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.setAllowedCapturePolicy(i9);
    }

    public final void r(boolean z8) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.setBluetoothScoOn(z8);
    }

    public final boolean s(int i9) {
        boolean communicationDevice;
        Iterator it = this.f452h.iterator();
        while (it.hasNext()) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) it.next();
            if (audioDeviceInfo.getId() == i9) {
                AudioManager audioManager = this.f450f;
                kotlin.jvm.internal.k.c(audioManager);
                communicationDevice = audioManager.setCommunicationDevice(audioDeviceInfo);
                return communicationDevice;
            }
        }
        return false;
    }

    public final void t(boolean z8) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.setMicrophoneMute(z8);
    }

    public final void u(boolean z8) {
        AudioManager audioManager = this.f450f;
        kotlin.jvm.internal.k.c(audioManager);
        audioManager.setSpeakerphoneOn(z8);
    }
}
