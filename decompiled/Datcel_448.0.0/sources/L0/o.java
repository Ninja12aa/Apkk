package L0;

import C0.C0015h;
import a1.K;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1364g;
import v0.C1372o;
import w0.AbstractC1404c;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f4186a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4187b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4188c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f4189d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4190e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4191f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f4192g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f4193h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f4194i;

    /* renamed from: j, reason: collision with root package name */
    public int f4195j;

    /* renamed from: k, reason: collision with root package name */
    public int f4196k;
    public float l;

    public o(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        str.getClass();
        this.f4186a = str;
        this.f4187b = str2;
        this.f4188c = str3;
        this.f4189d = codecCapabilities;
        this.f4192g = z8;
        this.f4190e = z11;
        this.f4191f = z12;
        this.f4193h = z13;
        this.f4194i = AbstractC1341D.m(str2);
        this.l = -3.4028235E38f;
        this.f4195j = -1;
        this.f4196k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i9, int i10, double d4) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(AbstractC1527v.f(i9, widthAlignment) * widthAlignment, AbstractC1527v.f(i10, heightAlignment) * heightAlignment);
        int i11 = point.x;
        int i12 = point.y;
        if (d4 == -1.0d || d4 < 1.0d) {
            return videoCapabilities.isSizeSupported(i11, i12);
        }
        double floor = Math.floor(d4);
        if (!videoCapabilities.areSizeAndRateSupported(i11, i12, floor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i11, i12);
        return achievableFrameRatesFor == null || floor <= achievableFrameRatesFor.getUpper().doubleValue();
    }

    public static o i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities codecCapabilities2;
        boolean z13;
        boolean z14;
        boolean z15;
        String str6;
        boolean z16 = codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback");
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        boolean z17 = z11 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface")) {
            String str7 = Build.MANUFACTURER;
            if (!str7.equals("Xiaomi") && !str7.equals("OPPO") && !str7.equals("realme") && !str7.equals("motorola") && !str7.equals("LENOVO")) {
                z12 = true;
                str6 = str;
                str5 = str3;
                codecCapabilities2 = codecCapabilities;
                z13 = z8;
                z14 = z9;
                z15 = z10;
                str4 = str2;
                return new o(str6, str4, str5, codecCapabilities2, z13, z14, z15, z16, z17, z12);
            }
        }
        z12 = false;
        str4 = str2;
        str5 = str3;
        codecCapabilities2 = codecCapabilities;
        z13 = z8;
        z14 = z9;
        z15 = z10;
        str6 = str;
        return new o(str6, str4, str5, codecCapabilities2, z13, z14, z15, z16, z17, z12);
    }

    public final C0015h b(C1372o c1372o, C1372o c1372o2) {
        C1372o c1372o3;
        C1372o c1372o4;
        int i9;
        int i10 = !Objects.equals(c1372o.f16970n, c1372o2.f16970n) ? 8 : 0;
        if (this.f4194i) {
            if (c1372o.f16982z != c1372o2.f16982z) {
                i10 |= 1024;
            }
            boolean z8 = (c1372o.f16977u == c1372o2.f16977u && c1372o.f16978v == c1372o2.f16978v) ? false : true;
            if (!this.f4190e && z8) {
                i10 |= 512;
            }
            C1364g c1364g = c1372o.f16947D;
            boolean e9 = C1364g.e(c1364g);
            C1364g c1364g2 = c1372o2.f16947D;
            if ((!e9 || !C1364g.e(c1364g2)) && !Objects.equals(c1364g, c1364g2)) {
                i10 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f4186a) && !c1372o.b(c1372o2)) {
                i10 |= 2;
            }
            int i11 = c1372o.f16979w;
            if (i11 != -1 && (i9 = c1372o.f16980x) != -1 && i11 == c1372o2.f16979w && i9 == c1372o2.f16980x && z8) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new C0015h(this.f4186a, c1372o, c1372o2, c1372o.b(c1372o2) ? 3 : 2, 0);
            }
            c1372o3 = c1372o;
            c1372o4 = c1372o2;
        } else {
            c1372o3 = c1372o;
            c1372o4 = c1372o2;
            if (c1372o3.f16949F != c1372o4.f16949F) {
                i10 |= 4096;
            }
            if (c1372o3.f16950G != c1372o4.f16950G) {
                i10 |= 8192;
            }
            if (c1372o3.f16951H != c1372o4.f16951H) {
                i10 |= 16384;
            }
            String str = this.f4187b;
            if (i10 == 0 && "audio/mp4a-latm".equals(str)) {
                HashMap hashMap = y.f4275a;
                Pair c3 = AbstractC1508c.c(c1372o3);
                Pair c9 = AbstractC1508c.c(c1372o4);
                if (c3 != null && c9 != null) {
                    int intValue = ((Integer) c3.first).intValue();
                    int intValue2 = ((Integer) c9.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C0015h(this.f4186a, c1372o3, c1372o4, 3, 0);
                    }
                }
            }
            if (!c1372o3.b(c1372o4)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new C0015h(this.f4186a, c1372o3, c1372o4, 1, 0);
            }
        }
        return new C0015h(this.f4186a, c1372o3, c1372o4, 0, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(C1372o c1372o, boolean z8) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        Pair pair;
        String str;
        Pair d4;
        HashMap hashMap = y.f4275a;
        Pair c3 = AbstractC1508c.c(c1372o);
        String str2 = this.f4188c;
        String str3 = c1372o.f16970n;
        if (str3 != null && str3.equals("video/mv-hevc")) {
            String n2 = AbstractC1341D.n(str2);
            if (n2.equals("video/mv-hevc")) {
                return true;
            }
            if (n2.equals("video/hevc")) {
                List list = c1372o.f16973q;
                int i9 = 0;
                loop0: while (true) {
                    if (i9 >= list.size()) {
                        pair = null;
                        str = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i9);
                    int length = bArr.length;
                    if (length > 3) {
                        boolean[] zArr = new boolean[3];
                        C1447H C8 = AbstractC1451L.C();
                        int i10 = 0;
                        while (i10 < bArr.length) {
                            int b9 = z0.o.b(bArr, i10, bArr.length, zArr);
                            if (b9 != bArr.length) {
                                C8.a(Integer.valueOf(b9));
                            }
                            i10 = b9 + 3;
                        }
                        i0 f9 = C8.f();
                        for (int i11 = 0; i11 < f9.f17554d; i11++) {
                            if (((Integer) f9.get(i11)).intValue() + 3 < length) {
                                K k2 = new K(bArr, ((Integer) f9.get(i11)).intValue() + 3, length);
                                Y0.j e9 = z0.o.e(k2);
                                if (e9.f7687a == 33 && e9.f7688b == 0) {
                                    k2.t(4);
                                    int i12 = k2.i(3);
                                    k2.s();
                                    pair = null;
                                    z0.h f10 = z0.o.f(k2, true, i12, null);
                                    str = AbstractC1508c.b(f10.f17916a, f10.f17917b, f10.f17918c, f10.f17919d, f10.f17920e, f10.f17921f);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i9++;
                }
                if (str == null) {
                    d4 = pair;
                } else {
                    String trim = str.trim();
                    String str4 = AbstractC1527v.f17731a;
                    d4 = AbstractC1508c.d(str, trim.split("\\.", -1), c1372o.f16947D);
                }
                c3 = d4;
                if (c3 != null) {
                    return true;
                }
                int intValue = ((Integer) c3.first).intValue();
                int intValue2 = ((Integer) c3.second).intValue();
                boolean equals = "video/dolby-vision".equals(str3);
                String str5 = this.f4187b;
                if (equals) {
                    str5.getClass();
                    switch (str5) {
                        case "video/av01":
                        case "video/hevc":
                            intValue = 2;
                            break;
                        case "video/avc":
                            intValue = 8;
                            break;
                    }
                    intValue2 = 0;
                }
                if (!this.f4194i && intValue != 42) {
                    return true;
                }
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4189d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                    if (codecProfileLevel.profile == intValue && (codecProfileLevel.level >= intValue2 || !z8)) {
                        if (!"video/hevc".equals(str5) || 2 != intValue) {
                            return true;
                        }
                        String str6 = Build.DEVICE;
                        if (!"sailfish".equals(str6) && !"marlin".equals(str6)) {
                            return true;
                        }
                    }
                }
                h("codec.profileLevel, " + c1372o.f16969k + ", " + str2);
                return false;
            }
        }
        if (c3 != null) {
        }
    }

    public final boolean d(C1372o c1372o) {
        return (Objects.equals(c1372o.f16970n, "audio/flac") && c1372o.f16951H == 22 && Build.VERSION.SDK_INT < 34 && this.f4186a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final boolean e(C1372o c1372o) {
        int i9;
        String str = c1372o.f16970n;
        String str2 = this.f4187b;
        if (!(str2.equals(str) || str2.equals(y.b(c1372o))) || !c(c1372o, true) || !d(c1372o)) {
            return false;
        }
        if (this.f4194i) {
            int i10 = c1372o.f16977u;
            if (i10 > 0 && (i9 = c1372o.f16978v) > 0) {
                return g(i10, i9, c1372o.f16981y);
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4189d;
            int i11 = c1372o.f16950G;
            if (i11 != -1) {
                if (codecCapabilities == null) {
                    h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i11)) {
                    h("sampleRate.support, " + i11);
                    return false;
                }
            }
            int i12 = c1372o.f16949F;
            if (i12 != -1) {
                if (codecCapabilities == null) {
                    h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    int i13 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    AbstractC1506a.A("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f4186a + ", [" + maxInputChannelCount + " to " + i13 + "]");
                    maxInputChannelCount = i13;
                }
                if (maxInputChannelCount < i12) {
                    h("channelCount.support, " + i12);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean f(C1372o c1372o) {
        if (this.f4194i) {
            return this.f4190e;
        }
        HashMap hashMap = y.f4275a;
        Pair c3 = AbstractC1508c.c(c1372o);
        return c3 != null && ((Integer) c3.first).intValue() == 42;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        r4 = r1.getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0089, code lost:
    
        if (r2 == false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(int i9, int i10, double d4) {
        char c3;
        Boolean bool;
        List supportedPerformancePoints;
        boolean z8;
        boolean covers;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f4189d;
        if (codecCapabilities == null) {
            h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            h("sizeAndRate.vCaps");
            return false;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            if (i11 >= 29 && (((bool = B2.x.f422a) == null || !bool.booleanValue()) && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty())) {
                p.k();
                MediaCodecInfo.VideoCapabilities.PerformancePoint e9 = p.e(i9, i10, (int) d4);
                int i12 = 0;
                while (true) {
                    if (i12 >= supportedPerformancePoints.size()) {
                        c3 = 1;
                        break;
                    }
                    covers = A3.a.i(supportedPerformancePoints.get(i12)).covers(e9);
                    if (covers) {
                        c3 = 2;
                        break;
                    }
                    i12++;
                }
                if (c3 == 1 && B2.x.f422a == null) {
                    if (i11 < 35) {
                        int j9 = AbstractC1404c.j(false);
                        int j10 = AbstractC1404c.j(true);
                        if (j9 == 0 || (j10 != 0 ? j9 != 2 || j10 != 2 : j9 != 2)) {
                            z8 = true;
                            B2.x.f422a = Boolean.valueOf(z8);
                        }
                    }
                    z8 = false;
                    B2.x.f422a = Boolean.valueOf(z8);
                }
                if (c3 != 2) {
                    if (c3 == 1) {
                        StringBuilder o8 = B2.v.o("sizeAndRate.cover, ", i9, "x", i10, "@");
                        o8.append(d4);
                        h(o8.toString());
                        return false;
                    }
                }
                return true;
            }
            c3 = 0;
            if (c3 != 2) {
            }
            return true;
        }
        if (!a(videoCapabilities, i9, i10, d4)) {
            if (i9 < i10) {
                String str = this.f4186a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i10, i9, d4)) {
                    StringBuilder o9 = B2.v.o("sizeAndRate.rotated, ", i9, "x", i10, "@");
                    o9.append(d4);
                    StringBuilder f9 = AbstractC1330t.f("AssumedSupport [", o9.toString(), "] [", str, ", ");
                    f9.append(this.f4187b);
                    f9.append("] [");
                    f9.append(AbstractC1527v.f17731a);
                    f9.append("]");
                    AbstractC1506a.l("MediaCodecInfo", f9.toString());
                    return true;
                }
            }
            StringBuilder o10 = B2.v.o("sizeAndRate.support, ", i9, "x", i10, "@");
            o10.append(d4);
            h(o10.toString());
            return false;
        }
        return true;
    }

    public final void h(String str) {
        StringBuilder l = h.e.l("NoSupport [", str, "] [");
        l.append(this.f4186a);
        l.append(", ");
        l.append(this.f4187b);
        l.append("] [");
        l.append(AbstractC1527v.f17731a);
        l.append("]");
        AbstractC1506a.l("MediaCodecInfo", l.toString());
    }

    public final String toString() {
        return this.f4186a;
    }
}
