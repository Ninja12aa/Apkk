package b0;

import B.E;
import D.C0079f;
import D.W0;
import V.C0189e;
import V.C0196l;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import c0.C0714c;
import c0.C0715d;
import c0.C0716e;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import v0.e;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f6318a;

    /* renamed from: b, reason: collision with root package name */
    public static final W0 f6319b;

    static {
        HashMap hashMap = new HashMap();
        f6318a = hashMap;
        f6319b = W0.f1008S;
        HashMap hashMap2 = new HashMap();
        C0716e c0716e = C0716e.f6429d;
        hashMap2.put(1, c0716e);
        C0716e c0716e2 = C0716e.f6431f;
        hashMap2.put(2, c0716e2);
        C0716e c0716e3 = C0716e.f6432g;
        hashMap2.put(4096, c0716e3);
        Integer valueOf = Integer.valueOf(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        hashMap2.put(valueOf, c0716e3);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(1, c0716e);
        hashMap3.put(2, c0716e2);
        hashMap3.put(4096, c0716e3);
        hashMap3.put(valueOf, c0716e3);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(1, c0716e);
        hashMap4.put(4, c0716e2);
        hashMap4.put(4096, c0716e3);
        hashMap4.put(16384, c0716e3);
        hashMap4.put(2, c0716e);
        hashMap4.put(8, c0716e2);
        hashMap4.put(valueOf, c0716e3);
        hashMap4.put(32768, c0716e3);
        HashMap hashMap5 = new HashMap();
        hashMap5.put(256, c0716e2);
        hashMap5.put(512, C0716e.f6430e);
        hashMap.put("video/hevc", hashMap2);
        hashMap.put("video/av01", hashMap3);
        hashMap.put("video/x-vnd.on2.vp9", hashMap4);
        hashMap.put("video/dolby-vision", hashMap5);
    }

    public static C0716e a(int i5, String str) {
        C0716e c0716e;
        Map map = (Map) f6318a.get(str);
        if (map != null && (c0716e = (C0716e) map.get(Integer.valueOf(i5))) != null) {
            return c0716e;
        }
        B5.a.h("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i5)));
        return C0716e.f6429d;
    }

    public static b b(C0189e c0189e, E e6, X.a aVar) {
        e.g(e6.b(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + e6 + "]");
        int i5 = c0189e.f3340c;
        String str = "video/avc";
        String str2 = i5 != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
        int i6 = e6.f77a;
        if (aVar != null) {
            Set set = (Set) d0.b.f8444b.get(Integer.valueOf(i6));
            if (set == null) {
                set = Collections.EMPTY_SET;
            }
            Set set2 = (Set) d0.b.f8443a.get(Integer.valueOf(e6.f78b));
            if (set2 == null) {
                set2 = Collections.EMPTY_SET;
            }
            for (C0079f c0079f : aVar.f3639d) {
                if (set.contains(Integer.valueOf(c0079f.j)) && set2.contains(Integer.valueOf(c0079f.f1097h))) {
                    String str3 = c0079f.f1091b;
                    if (str2.equals(str3)) {
                        B5.a.b("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + str2 + "]");
                    } else if (i5 == -1) {
                        B5.a.b("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + str2 + ", dynamic range: " + e6 + "]");
                    }
                    str2 = str3;
                    break;
                }
            }
        }
        c0079f = null;
        if (c0079f == null) {
            if (i5 == -1) {
                if (i6 != 1) {
                    if (i6 == 3 || i6 == 4 || i6 == 5) {
                        str = "video/hevc";
                    } else {
                        if (i6 != 6) {
                            throw new UnsupportedOperationException("Unsupported dynamic range: " + e6 + "\nNo supported default mime type available.");
                        }
                        str = "video/dolby-vision";
                    }
                }
                str2 = str;
            }
            if (aVar == null) {
                B5.a.b("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + str2 + ", dynamic range: " + e6 + "]");
            } else {
                B5.a.b("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + str2 + ", dynamic range: " + e6 + "]");
            }
        }
        if (str2 != null) {
            return new b(str2, -1, c0079f != null ? c0079f : null);
        }
        throw new NullPointerException("Null mimeType");
    }

    public static int c(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, Range range) {
        Rational rational = new Rational(i6, i7);
        Rational rational2 = new Rational(i8, i9);
        int doubleValue = (int) (new Rational(i12, i13).doubleValue() * new Rational(i10, i11).doubleValue() * rational2.doubleValue() * rational.doubleValue() * i5);
        String format = B5.a.e("VideoConfigUtil") ? String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(doubleValue)) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (!C0196l.f3377f.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(doubleValue));
            int intValue = num.intValue();
            if (B5.a.e("VideoConfigUtil")) {
                format = format.concat(String.format("\nClamped to range %s -> %dbps", range, num));
            }
            doubleValue = intValue;
        }
        B5.a.b("VideoConfigUtil", format);
        return doubleValue;
    }

    public static C0715d d(C0079f c0079f) {
        C0714c d4 = C0715d.d();
        String str = c0079f.f1091b;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        d4.f6411a = str;
        d4.f6412b = Integer.valueOf(c0079f.f1096g);
        d4.f6418h = new Size(c0079f.f1094e, c0079f.f1095f);
        d4.f6414d = Integer.valueOf(c0079f.f1093d);
        d4.f6416f = Integer.valueOf(c0079f.f1092c);
        W0 w02 = f6319b;
        if (w02 == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        d4.f6417g = w02;
        return d4.a();
    }
}
