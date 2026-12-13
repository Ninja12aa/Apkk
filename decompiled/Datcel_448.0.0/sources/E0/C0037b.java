package E0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import v0.AbstractC1341D;
import v0.C1361d;
import v0.C1372o;
import w0.AbstractC1404c;
import x4.AbstractC1451L;
import x4.AbstractC1461W;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1459U;
import x4.i0;
import x4.n0;
import x4.x0;
import y0.AbstractC1527v;

/* renamed from: E0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0037b {

    /* renamed from: c, reason: collision with root package name */
    public static final C0037b f1896c = new C0037b(AbstractC1451L.H(C0036a.f1892d));

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f1897d;

    /* renamed from: e, reason: collision with root package name */
    public static final n0 f1898e;

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f1899a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final int f1900b;

    static {
        Object[] objArr = {2, 5, 6};
        AbstractC1484t.b(3, objArr);
        f1897d = AbstractC1451L.B(3, objArr);
        D0.k kVar = new D0.k(4, 14);
        kVar.o(5, 6);
        kVar.o(17, 6);
        kVar.o(7, 6);
        kVar.o(30, 10);
        kVar.o(18, 6);
        kVar.o(6, 8);
        kVar.o(8, 8);
        kVar.o(14, 8);
        f1898e = kVar.f();
    }

    public C0037b(i0 i0Var) {
        for (int i9 = 0; i9 < i0Var.f17554d; i9++) {
            C0036a c0036a = (C0036a) i0Var.get(i9);
            this.f1899a.put(c0036a.f1893a, c0036a);
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f1899a.size(); i11++) {
            i10 = Math.max(i10, ((C0036a) this.f1899a.valueAt(i11)).f1894b);
        }
        this.f1900b = i10;
    }

    public static i0 a(int[] iArr, int i9) {
        C1447H C8 = AbstractC1451L.C();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i10 : iArr) {
            C8.a(new C0036a(i10, i9));
        }
        return C8.f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x024e, code lost:
    
        if (r4.equals("Xiaomi") == false) goto L83;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0037b b(Context context, Intent intent, C1361d c1361d, D0.n nVar) {
        D0.n nVar2;
        List audioDevicesForAttributes;
        boolean isDirectPlaybackSupported;
        List directProfilesForAttributes;
        int encapsulationType;
        int format;
        int[] channelMasks;
        int[] channelMasks2;
        AudioManager k2 = AbstractC1404c.k(context);
        if (nVar != null) {
            nVar2 = nVar;
        } else {
            nVar2 = null;
            if (Build.VERSION.SDK_INT >= 33) {
                audioDevicesForAttributes = k2.getAudioDevicesForAttributes((AudioAttributes) c1361d.a().f16873a);
                if (!audioDevicesForAttributes.isEmpty()) {
                    nVar2 = new D0.n((AudioDeviceInfo) audioDevicesForAttributes.get(0), 1);
                }
            }
        }
        int i9 = Build.VERSION.SDK_INT;
        n0 n0Var = f1898e;
        if (i9 >= 33 && (AbstractC1527v.J(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            directProfilesForAttributes = k2.getDirectProfilesForAttributes((AudioAttributes) c1361d.a().f16873a);
            HashMap hashMap = new HashMap();
            hashMap.put(2, new HashSet(D3.c.h(12)));
            for (int i10 = 0; i10 < directProfilesForAttributes.size(); i10++) {
                AudioProfile l = D0.m.l(directProfilesForAttributes.get(i10));
                encapsulationType = l.getEncapsulationType();
                if (encapsulationType != 1) {
                    format = l.getFormat();
                    if (AbstractC1527v.G(format) || n0Var.containsKey(Integer.valueOf(format))) {
                        if (hashMap.containsKey(Integer.valueOf(format))) {
                            Set set = (Set) hashMap.get(Integer.valueOf(format));
                            set.getClass();
                            channelMasks2 = l.getChannelMasks();
                            set.addAll(D3.c.h(channelMasks2));
                        } else {
                            Integer valueOf = Integer.valueOf(format);
                            channelMasks = l.getChannelMasks();
                            hashMap.put(valueOf, new HashSet(D3.c.h(channelMasks)));
                        }
                    }
                }
            }
            C1447H C8 = AbstractC1451L.C();
            for (Map.Entry entry : hashMap.entrySet()) {
                C8.a(new C0036a(((Integer) entry.getKey()).intValue(), (Set) entry.getValue()));
            }
            return new C0037b(C8.f());
        }
        AudioDeviceInfo[] devices = nVar2 == null ? k2.getDevices(2) : new AudioDeviceInfo[]{(AudioDeviceInfo) nVar2.f1314b};
        C1459U c1459u = new C1459U(4);
        Integer[] numArr = {8, 7};
        AbstractC1484t.b(2, numArr);
        c1459u.d(2);
        System.arraycopy(numArr, 0, c1459u.f17486a, c1459u.f17487b, 2);
        c1459u.f17487b += 2;
        if (i9 >= 31) {
            Integer[] numArr2 = {26, 27};
            AbstractC1484t.b(2, numArr2);
            c1459u.d(2);
            System.arraycopy(numArr2, 0, c1459u.f17486a, c1459u.f17487b, 2);
            c1459u.f17487b += 2;
        }
        if (i9 >= 33) {
            c1459u.a(30);
        }
        AbstractC1461W f9 = c1459u.f();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (f9.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return f1896c;
            }
        }
        C1459U c1459u2 = new C1459U(4);
        c1459u2.a(2);
        if (Build.VERSION.SDK_INT >= 29 && (AbstractC1527v.J(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            C1447H C9 = AbstractC1451L.C();
            x0 it = n0Var.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int intValue = num.intValue();
                if (Build.VERSION.SDK_INT >= AbstractC1527v.p(intValue)) {
                    isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(48000).build(), (AudioAttributes) c1361d.a().f16873a);
                    if (isDirectPlaybackSupported) {
                        C9.a(num);
                    }
                }
            }
            C9.a(2);
            i0 f10 = C9.f();
            f10.getClass();
            c1459u2.c(f10);
            return new C0037b(a(D3.c.a0(c1459u2.f()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z8 = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z8) {
            String str = Build.MANUFACTURER;
            if (!str.equals("Amazon")) {
            }
        }
        if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            i0 i0Var = f1897d;
            i0Var.getClass();
            c1459u2.c(i0Var);
        }
        if (intent == null || z8 || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new C0037b(a(D3.c.a0(c1459u2.f()), 10));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            List h9 = D3.c.h(intArrayExtra);
            h9.getClass();
            c1459u2.c(h9);
        }
        return new C0037b(a(D3.c.a0(c1459u2.f()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
    }

    public static C0037b c(Context context, C1361d c1361d, D0.n nVar) {
        return b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), c1361d, nVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fe, code lost:
    
        if (r15 != 5) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair d(C1372o c1372o, C1361d c1361d) {
        boolean isDirectPlaybackSupported;
        int q4;
        String str = c1372o.f16970n;
        str.getClass();
        int c3 = AbstractC1341D.c(str, c1372o.f16969k);
        Integer valueOf = Integer.valueOf(c3);
        n0 n0Var = f1898e;
        if (!n0Var.containsKey(valueOf)) {
            return null;
        }
        SparseArray sparseArray = this.f1899a;
        int i9 = 6;
        if (c3 == 18 && !AbstractC1527v.k(sparseArray, 18)) {
            c3 = 6;
        } else if ((c3 == 8 && !AbstractC1527v.k(sparseArray, 8)) || (c3 == 30 && !AbstractC1527v.k(sparseArray, 30))) {
            c3 = 7;
        }
        if (!AbstractC1527v.k(sparseArray, c3)) {
            return null;
        }
        C0036a c0036a = (C0036a) sparseArray.get(c3);
        c0036a.getClass();
        int i10 = 0;
        r11 = false;
        boolean contains = false;
        int i11 = 10;
        int i12 = c0036a.f1894b;
        AbstractC1461W abstractC1461W = c0036a.f1895c;
        int i13 = c1372o.f16949F;
        if (i13 == -1 || c3 == 18) {
            int i14 = c1372o.f16950G;
            if (i14 == -1) {
                i14 = 48000;
            }
            if (abstractC1461W != null) {
                i10 = i12;
            } else {
                int i15 = Build.VERSION.SDK_INT;
                int i16 = c0036a.f1893a;
                if (i15 >= 29) {
                    while (true) {
                        if (i11 <= 0) {
                            break;
                        }
                        int q5 = AbstractC1527v.q(i11);
                        if (q5 != 0) {
                            isDirectPlaybackSupported = AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i16).setSampleRate(i14).setChannelMask(q5).build(), (AudioAttributes) c1361d.a().f16873a);
                            if (isDirectPlaybackSupported) {
                                i10 = i11;
                                break;
                            }
                        }
                        i11--;
                    }
                } else {
                    Object obj = n0Var.get(Integer.valueOf(i16));
                    i10 = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
            i13 = i10;
        } else if (!c1372o.f16970n.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
            if (abstractC1461W != null) {
                int q9 = AbstractC1527v.q(i13);
                if (q9 != 0) {
                    contains = abstractC1461W.contains(Integer.valueOf(q9));
                }
            } else if (i13 <= i12) {
                contains = true;
            }
            if (!contains) {
                return null;
            }
        } else if (i13 > 10) {
            return null;
        }
        int i17 = Build.VERSION.SDK_INT;
        if (i17 <= 28) {
            if (i13 == 7) {
                i9 = 8;
            } else if (i13 != 3) {
                if (i13 != 4) {
                }
            }
            if (i17 <= 26 && "fugu".equals(Build.DEVICE) && i9 == 1) {
                i9 = 2;
            }
            q4 = AbstractC1527v.q(i9);
            if (q4 != 0) {
                return null;
            }
            return Pair.create(Integer.valueOf(c3), Integer.valueOf(q4));
        }
        i9 = i13;
        if (i17 <= 26) {
            i9 = 2;
        }
        q4 = AbstractC1527v.q(i9);
        if (q4 != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r3 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean contentEquals;
        if (this != obj) {
            if (obj instanceof C0037b) {
                C0037b c0037b = (C0037b) obj;
                SparseArray sparseArray = this.f1899a;
                SparseArray sparseArray2 = c0037b.f1899a;
                String str = AbstractC1527v.f17731a;
                if (sparseArray != null) {
                    if (sparseArray2 != null) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            contentEquals = sparseArray.contentEquals(sparseArray2);
                        } else {
                            int size = sparseArray.size();
                            if (size == sparseArray2.size()) {
                                for (int i9 = 0; i9 < size; i9++) {
                                    if (Objects.equals(sparseArray.valueAt(i9), sparseArray2.get(sparseArray.keyAt(i9)))) {
                                    }
                                }
                                contentEquals = true;
                            }
                        }
                    }
                    contentEquals = false;
                    break;
                }
                if (!contentEquals || this.f1900b != c0037b.f1900b) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i9;
        SparseArray sparseArray = this.f1899a;
        String str = AbstractC1527v.f17731a;
        if (Build.VERSION.SDK_INT >= 31) {
            i9 = sparseArray.contentHashCode();
        } else {
            int i10 = 17;
            for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                i10 = Objects.hashCode(sparseArray.valueAt(i11)) + ((sparseArray.keyAt(i11) + (i10 * 31)) * 31);
            }
            i9 = i10;
        }
        return (i9 * 31) + this.f1900b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.f1900b + ", audioProfiles=" + this.f1899a + "]";
    }
}
