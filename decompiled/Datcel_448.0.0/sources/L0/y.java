package L0;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import v0.AbstractC1341D;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1447H;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f4275a = new HashMap();

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((o) arrayList.get(0)).f4186a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(o.i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new t(new j()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((o) arrayList.get(0)).f4186a)) {
            return;
        }
        arrayList.add((o) arrayList.remove(0));
    }

    public static String b(C1372o c1372o) {
        Pair c3;
        if ("audio/eac3-joc".equals(c1372o.f16970n)) {
            return "audio/eac3";
        }
        String str = c1372o.f16970n;
        if ("video/dolby-vision".equals(str) && (c3 = AbstractC1508c.c(c1372o)) != null) {
            int intValue = ((Integer) c3.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return "video/hevc";
            }
            if (intValue == 512) {
                return "video/avc";
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0003, B:9:0x0014, B:15:0x0029, B:17:0x0031, B:18:0x0037), top: B:3:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized List d(String str, boolean z8, boolean z9) {
        int i9;
        synchronized (y.class) {
            try {
                u uVar = new u(str, z8, z9);
                HashMap hashMap = f4275a;
                List list = (List) hashMap.get(uVar);
                if (list != null) {
                    return list;
                }
                boolean equals = str.equals("video/mv-hevc");
                w wVar = new w();
                if (!z8 && !z9 && !equals) {
                    i9 = 0;
                    wVar.f4273a = i9;
                    ArrayList e9 = e(uVar, wVar);
                    if (z8) {
                        e9.isEmpty();
                    }
                    a(str, e9);
                    AbstractC1451L D8 = AbstractC1451L.D(e9);
                    hashMap.put(uVar, D8);
                    return D8;
                }
                i9 = 1;
                wVar.f4273a = i9;
                ArrayList e92 = e(uVar, wVar);
                if (z8) {
                }
                a(str, e92);
                AbstractC1451L D82 = AbstractC1451L.D(e92);
                hashMap.put(uVar, D82);
                return D82;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ArrayList e(u uVar, w wVar) {
        int i9;
        String c3;
        String str;
        boolean isAlias;
        u uVar2 = uVar;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = uVar2.f4270a;
            MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) wVar.f4274b;
            int i10 = wVar.f4273a;
            if (mediaCodecInfoArr == null) {
                wVar.f4274b = new MediaCodecList(i10).getCodecInfos();
            }
            int length = ((MediaCodecInfo[]) wVar.f4274b).length;
            int i11 = 0;
            while (i11 < length) {
                if (((MediaCodecInfo[]) wVar.f4274b) == null) {
                    wVar.f4274b = new MediaCodecList(i10).getCodecInfos();
                }
                MediaCodecInfo mediaCodecInfo = ((MediaCodecInfo[]) wVar.f4274b)[i11];
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 29) {
                    isAlias = mediaCodecInfo.isAlias();
                    if (isAlias) {
                        i9 = i11;
                        i11 = i9 + 1;
                        uVar2 = uVar;
                    }
                }
                int i13 = i11;
                String name = mediaCodecInfo.getName();
                if (!mediaCodecInfo.isEncoder() && (c3 = c(mediaCodecInfo, name, str2)) != null) {
                    try {
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(c3);
                        boolean isFeatureSupported = capabilitiesForType.isFeatureSupported("tunneled-playback");
                        boolean isFeatureRequired = capabilitiesForType.isFeatureRequired("tunneled-playback");
                        boolean z8 = uVar2.f4272c;
                        if ((z8 || !isFeatureRequired) && (!z8 || isFeatureSupported)) {
                            boolean isFeatureSupported2 = capabilitiesForType.isFeatureSupported("secure-playback");
                            boolean isFeatureRequired2 = capabilitiesForType.isFeatureRequired("secure-playback");
                            boolean z9 = uVar2.f4271b;
                            if ((z9 || !isFeatureRequired2) && (!z9 || isFeatureSupported2)) {
                                boolean z10 = true;
                                boolean isHardwareAccelerated = i12 >= 29 ? mediaCodecInfo.isHardwareAccelerated() : !g(mediaCodecInfo, str2);
                                i9 = i13;
                                boolean g2 = g(mediaCodecInfo, str2);
                                boolean z11 = isHardwareAccelerated;
                                if (i12 >= 29) {
                                    z10 = mediaCodecInfo.isVendor();
                                } else {
                                    String v9 = s8.k.v(mediaCodecInfo.getName());
                                    if (v9.startsWith("omx.google.") || v9.startsWith("c2.android.") || v9.startsWith("c2.google.")) {
                                        z10 = false;
                                    }
                                }
                                if (z9 != isFeatureSupported2) {
                                    continue;
                                } else {
                                    str = c3;
                                    try {
                                        arrayList.add(o.i(name, str2, str, capabilitiesForType, z11, g2, z10, false));
                                    } catch (Exception e9) {
                                        e = e9;
                                        AbstractC1506a.m("MediaCodecUtil", "Failed to query codec " + name + " (" + str + ")");
                                        throw e;
                                    }
                                }
                                i11 = i9 + 1;
                                uVar2 = uVar;
                            }
                        }
                    } catch (Exception e10) {
                        e = e10;
                        str = c3;
                    }
                }
                i9 = i13;
                i11 = i9 + 1;
                uVar2 = uVar;
            }
            return arrayList;
        } catch (Exception e11) {
            throw new v("Failed to query underlying media codecs", e11);
        }
    }

    public static i0 f(j jVar, C1372o c1372o, boolean z8, boolean z9) {
        String str = c1372o.f16970n;
        jVar.getClass();
        List d4 = d(str, z8, z9);
        String b9 = b(c1372o);
        List d7 = b9 == null ? i0.f17552e : d(b9, z8, z9);
        C1447H C8 = AbstractC1451L.C();
        C8.c(d4);
        C8.c(d7);
        return C8.f();
    }

    public static boolean g(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (Build.VERSION.SDK_INT >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (AbstractC1341D.i(str)) {
            return true;
        }
        String v9 = s8.k.v(mediaCodecInfo.getName());
        if (v9.startsWith("arc.")) {
            return false;
        }
        if (v9.startsWith("omx.google.") || v9.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((v9.startsWith("omx.sec.") && v9.contains(".sw.")) || v9.equals("omx.qcom.video.decoder.hevcswvdec") || v9.startsWith("c2.android.") || v9.startsWith("c2.google.")) {
            return true;
        }
        return (v9.startsWith("omx.") || v9.startsWith("c2.")) ? false : true;
    }
}
