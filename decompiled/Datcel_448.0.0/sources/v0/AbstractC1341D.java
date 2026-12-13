package v0;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import y0.AbstractC1527v;

/* renamed from: v0.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1341D {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f16757a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f16758b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    public static boolean a(String str, String str2) {
        D0.j f9;
        int a2;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (f9 = f(str2)) != null && (a2 = f9.a()) != 0 && a2 != 16) {
                }
                break;
        }
        return false;
    }

    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            String[] W7 = AbstractC1527v.W(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : W7) {
                if (str2.equals(d(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    public static int c(String str, String str2) {
        D0.j f9;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (f9 = f(str2)) == null) {
                    return 0;
                }
                return f9.a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static String d(String str) {
        D0.j f9;
        String str2 = null;
        if (str != null) {
            String v9 = s8.k.v(str.trim());
            if (v9.startsWith("avc1") || v9.startsWith("avc3")) {
                return "video/avc";
            }
            if (v9.startsWith("hev1") || v9.startsWith("hvc1")) {
                return "video/hevc";
            }
            if (v9.startsWith("dvav") || v9.startsWith("dva1") || v9.startsWith("dvhe") || v9.startsWith("dvh1")) {
                return "video/dolby-vision";
            }
            if (v9.startsWith("av01")) {
                return "video/av01";
            }
            if (v9.startsWith("vp9") || v9.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (v9.startsWith("vp8") || v9.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (v9.startsWith("mp4a")) {
                if (v9.startsWith("mp4a.") && (f9 = f(v9)) != null) {
                    str2 = e(f9.f1282b);
                }
                return str2 == null ? "audio/mp4a-latm" : str2;
            }
            if (v9.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (v9.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (v9.startsWith("ac-3") || v9.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (v9.startsWith("ec-3") || v9.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (v9.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (v9.startsWith("ac-4") || v9.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (v9.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (v9.startsWith("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (v9.startsWith("dtsh") || v9.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (v9.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (v9.startsWith("opus")) {
                return "audio/opus";
            }
            if (v9.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (v9.startsWith("flac")) {
                return "audio/flac";
            }
            if (v9.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (v9.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (v9.contains("cea708")) {
                return "application/cea-708";
            }
            if (v9.contains("eia608") || v9.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = f16757a;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    public static String e(int i9) {
        if (i9 == 32) {
            return "video/mp4v-es";
        }
        if (i9 == 33) {
            return "video/avc";
        }
        if (i9 == 35) {
            return "video/hevc";
        }
        if (i9 == 64) {
            return "audio/mp4a-latm";
        }
        if (i9 == 163) {
            return "video/wvc1";
        }
        if (i9 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i9 == 221) {
            return "audio/vorbis";
        }
        if (i9 == 165) {
            return "audio/ac3";
        }
        if (i9 == 166) {
            return "audio/eac3";
        }
        switch (i9) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i9) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static D0.j f(String str) {
        Matcher matcher = f16758b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new D0.j(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0, 9);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String g(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (l(str)) {
            return 3;
        }
        if (k(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f16757a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static boolean i(String str) {
        return "audio".equals(g(str));
    }

    public static boolean j(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean k(String str) {
        return "image".equals(g(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean l(String str) {
        return "text".equals(g(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean m(String str) {
        return "video".equals(g(str));
    }

    public static String n(String str) {
        String v9;
        if (str == null) {
            return null;
        }
        v9 = s8.k.v(str);
        v9.getClass();
        switch (v9) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return v9;
        }
    }
}
