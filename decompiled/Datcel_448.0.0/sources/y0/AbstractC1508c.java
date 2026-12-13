package y0;

import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.StringUtils;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1364g;
import v0.C1372o;

/* renamed from: y0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1508c {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f17675a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f17676b = {StringUtils.EMPTY, "A", "B", "C"};

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f17677c = Pattern.compile("^\\D?(\\d+)$");

    public static String a(int i9, int i10, int i11) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public static String b(int i9, boolean z8, int i10, int i11, int[] iArr, int i12) {
        Object[] objArr = {f17676b[i9], Integer.valueOf(i10), Integer.valueOf(i11), Character.valueOf(z8 ? 'H' : 'L'), Integer.valueOf(i12)};
        String str = AbstractC1527v.f17731a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int length = iArr.length;
        while (length > 0 && iArr[length - 1] == 0) {
            length--;
        }
        for (int i13 = 0; i13 < length; i13++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i13])));
        }
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x06c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair c(C1372o c1372o) {
        char c3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int parseInt;
        int parseInt2;
        int i18;
        int i19;
        char c9;
        int i20;
        int i21;
        int i22;
        char c10;
        Integer num;
        char c11;
        Integer num2;
        String str = c1372o.f16969k;
        if (str == null) {
            return null;
        }
        String[] split = str.split("\\.");
        boolean equals = "video/dolby-vision".equals(c1372o.f16970n);
        String str2 = c1372o.f16969k;
        if (!equals) {
            String str3 = split[0];
            str3.getClass();
            switch (str3.hashCode()) {
                case 2986313:
                    if (str3.equals("ac-4")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3004662:
                    if (str3.equals("av01")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3006243:
                    if (str3.equals("avc1")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3006244:
                    if (str3.equals("avc2")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3199032:
                    if (str3.equals("hev1")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3214780:
                    if (str3.equals("hvc1")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3224753:
                    if (str3.equals("iamf")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3356560:
                    if (str3.equals("mp4a")) {
                        c3 = 7;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3475740:
                    if (str3.equals("s263")) {
                        c3 = '\b';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 3624515:
                    if (str3.equals("vp09")) {
                        c3 = '\t';
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                    if (split.length != 4) {
                        AbstractC1330t.j("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt3 = Integer.parseInt(split[1]);
                            int parseInt4 = Integer.parseInt(split[2]);
                            int parseInt5 = Integer.parseInt(split[3]);
                            if (parseInt3 == 0) {
                                if (parseInt4 == 0) {
                                    i9 = 257;
                                }
                                i9 = -1;
                            } else if (parseInt3 != 1) {
                                if (parseInt3 == 2) {
                                    if (parseInt4 == 1) {
                                        i9 = 1026;
                                    } else if (parseInt4 == 2) {
                                        i9 = 1028;
                                    }
                                }
                                i9 = -1;
                            } else if (parseInt4 == 0) {
                                i9 = 513;
                            } else {
                                if (parseInt4 == 1) {
                                    i9 = 514;
                                }
                                i9 = -1;
                            }
                            if (i9 == -1) {
                                AbstractC1506a.A("CodecSpecificDataUtil", "Unknown AC-4 profile: " + parseInt3 + "." + parseInt4);
                                break;
                            } else {
                                if (parseInt5 != 0) {
                                    if (parseInt5 == 1) {
                                        i12 = 2;
                                    } else if (parseInt5 == 2) {
                                        i12 = 4;
                                    } else if (parseInt5 == 3) {
                                        i10 = 8;
                                    } else if (parseInt5 != 4) {
                                        i11 = -1;
                                        i10 = -1;
                                        if (i10 == i11) {
                                            break;
                                        } else {
                                            AbstractC1330t.i("Unknown AC-4 level: ", parseInt5, "CodecSpecificDataUtil");
                                            break;
                                        }
                                    } else {
                                        i10 = 16;
                                    }
                                    i10 = i12;
                                } else {
                                    i10 = 1;
                                }
                                i11 = -1;
                                if (i10 == i11) {
                                }
                            }
                        } catch (NumberFormatException unused) {
                            AbstractC1330t.j("Ignoring malformed AC-4 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                case 1:
                    if (split.length < 4) {
                        AbstractC1330t.j("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt6 = Integer.parseInt(split[1]);
                            int parseInt7 = Integer.parseInt(split[2].substring(0, 2));
                            int parseInt8 = Integer.parseInt(split[3]);
                            if (parseInt6 == 0) {
                                if (parseInt8 != 8 && parseInt8 != 10) {
                                    AbstractC1330t.i("Unknown AV1 bit depth: ", parseInt8, "CodecSpecificDataUtil");
                                    break;
                                } else {
                                    if (parseInt8 == 8) {
                                        i13 = 1;
                                    } else {
                                        C1364g c1364g = c1372o.f16947D;
                                        i13 = (c1364g == null || !(c1364g.f16888d != null || (i14 = c1364g.f16887c) == 7 || i14 == 6)) ? 2 : 4096;
                                    }
                                    switch (parseInt7) {
                                        case 0:
                                            i15 = -1;
                                            i16 = 1;
                                            break;
                                        case 1:
                                            i15 = -1;
                                            i16 = 2;
                                            break;
                                        case 2:
                                            i15 = -1;
                                            i16 = 4;
                                            break;
                                        case 3:
                                            i16 = 8;
                                            i15 = -1;
                                            break;
                                        case 4:
                                            i16 = 16;
                                            i15 = -1;
                                            break;
                                        case 5:
                                            i16 = 32;
                                            i15 = -1;
                                            break;
                                        case 6:
                                            i16 = 64;
                                            i15 = -1;
                                            break;
                                        case 7:
                                            i16 = 128;
                                            i15 = -1;
                                            break;
                                        case 8:
                                            i16 = 256;
                                            i15 = -1;
                                            break;
                                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                            i16 = 512;
                                            i15 = -1;
                                            break;
                                        case 10:
                                            i16 = 1024;
                                            i15 = -1;
                                            break;
                                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                            i16 = 2048;
                                            i15 = -1;
                                            break;
                                        case 12:
                                            i16 = 4096;
                                            i15 = -1;
                                            break;
                                        case 13:
                                            i16 = 8192;
                                            i15 = -1;
                                            break;
                                        case 14:
                                            i16 = 16384;
                                            i15 = -1;
                                            break;
                                        case 15:
                                            i16 = 32768;
                                            i15 = -1;
                                            break;
                                        case 16:
                                            i16 = 65536;
                                            i15 = -1;
                                            break;
                                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                            i16 = 131072;
                                            i15 = -1;
                                            break;
                                        case 18:
                                            i16 = 262144;
                                            i15 = -1;
                                            break;
                                        case 19:
                                            i16 = 524288;
                                            i15 = -1;
                                            break;
                                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                            i16 = 1048576;
                                            i15 = -1;
                                            break;
                                        case 21:
                                            i16 = 2097152;
                                            i15 = -1;
                                            break;
                                        case 22:
                                            i16 = 4194304;
                                            i15 = -1;
                                            break;
                                        case 23:
                                            i16 = 8388608;
                                            i15 = -1;
                                            break;
                                        default:
                                            i15 = -1;
                                            i16 = -1;
                                            break;
                                    }
                                    if (i16 != i15) {
                                        break;
                                    } else {
                                        AbstractC1330t.i("Unknown AV1 level: ", parseInt7, "CodecSpecificDataUtil");
                                        break;
                                    }
                                }
                            } else {
                                AbstractC1330t.i("Unknown AV1 profile: ", parseInt6, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused2) {
                            AbstractC1330t.j("Ignoring malformed AV1 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                    break;
                case 2:
                case 3:
                    if (split.length < 2) {
                        AbstractC1330t.j("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            if (split[1].length() != 6) {
                                i17 = 16;
                                if (split.length < 3) {
                                    AbstractC1506a.A("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str2);
                                    break;
                                } else {
                                    parseInt = Integer.parseInt(split[1]);
                                    parseInt2 = Integer.parseInt(split[2]);
                                }
                            } else {
                                i17 = 16;
                                parseInt = Integer.parseInt(split[1].substring(0, 2), 16);
                                parseInt2 = Integer.parseInt(split[1].substring(4), 16);
                            }
                            int i23 = parseInt != 66 ? parseInt != 77 ? parseInt != 88 ? parseInt != 100 ? parseInt != 110 ? parseInt != 122 ? parseInt != 244 ? -1 : 64 : 32 : i17 : 8 : 4 : 2 : 1;
                            if (i23 != -1) {
                                switch (parseInt2) {
                                    case 10:
                                        i18 = -1;
                                        i19 = 1;
                                        break;
                                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                        i18 = -1;
                                        i19 = 4;
                                        break;
                                    case 12:
                                        i19 = 8;
                                        i18 = -1;
                                        break;
                                    case 13:
                                        i19 = i17;
                                        i18 = -1;
                                        break;
                                    default:
                                        switch (parseInt2) {
                                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                                i19 = 32;
                                                i18 = -1;
                                                break;
                                            case 21:
                                                i19 = 64;
                                                i18 = -1;
                                                break;
                                            case 22:
                                                i19 = 128;
                                                i18 = -1;
                                                break;
                                            default:
                                                switch (parseInt2) {
                                                    case 30:
                                                        i19 = 256;
                                                        i18 = -1;
                                                        break;
                                                    case 31:
                                                        i19 = 512;
                                                        i18 = -1;
                                                        break;
                                                    case 32:
                                                        i19 = 1024;
                                                        i18 = -1;
                                                        break;
                                                    default:
                                                        switch (parseInt2) {
                                                            case 40:
                                                                i19 = 2048;
                                                                i18 = -1;
                                                                break;
                                                            case 41:
                                                                i19 = 4096;
                                                                i18 = -1;
                                                                break;
                                                            case 42:
                                                                i19 = 8192;
                                                                i18 = -1;
                                                                break;
                                                            default:
                                                                switch (parseInt2) {
                                                                    case 50:
                                                                        i19 = 16384;
                                                                        i18 = -1;
                                                                        break;
                                                                    case 51:
                                                                        i19 = 32768;
                                                                        i18 = -1;
                                                                        break;
                                                                    case 52:
                                                                        i19 = 65536;
                                                                        i18 = -1;
                                                                        break;
                                                                    default:
                                                                        i18 = -1;
                                                                        i19 = -1;
                                                                        break;
                                                                }
                                                        }
                                                }
                                        }
                                }
                                if (i19 != i18) {
                                    break;
                                } else {
                                    AbstractC1330t.i("Unknown AVC level: ", parseInt2, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                AbstractC1330t.i("Unknown AVC profile: ", parseInt, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused3) {
                            AbstractC1330t.j("Ignoring malformed AVC codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
                case 6:
                    if (split.length < 4) {
                        AbstractC1330t.j("Ignoring malformed IAMF codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt9 = 1 << (Integer.parseInt(split[1]) + 16);
                            String str4 = split[3];
                            str4.getClass();
                            switch (str4.hashCode()) {
                                case 2464863:
                                    if (str4.equals("Opus")) {
                                        c9 = 0;
                                        break;
                                    }
                                    c9 = 65535;
                                    break;
                                case 3114792:
                                    if (str4.equals("fLaC")) {
                                        c9 = 1;
                                        break;
                                    }
                                    c9 = 65535;
                                    break;
                                case 3238865:
                                    if (str4.equals("ipcm")) {
                                        c9 = 2;
                                        break;
                                    }
                                    c9 = 65535;
                                    break;
                                case 3356560:
                                    if (str4.equals("mp4a")) {
                                        c9 = 3;
                                        break;
                                    }
                                    c9 = 65535;
                                    break;
                                default:
                                    c9 = 65535;
                                    break;
                            }
                            switch (c9) {
                                case 0:
                                    i20 = 1;
                                    break;
                                case 1:
                                    i20 = 4;
                                    break;
                                case 2:
                                    i20 = 8;
                                    break;
                                case 3:
                                    i20 = 2;
                                    break;
                                default:
                                    AbstractC1506a.A("CodecSpecificDataUtil", "Ignoring unknown codec identifier for IAMF auxiliary profile: " + split[3]);
                                    break;
                            }
                            break;
                        } catch (NumberFormatException e9) {
                            AbstractC1506a.B("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: " + split[1], e9);
                            return null;
                        }
                    }
                case 7:
                    if (split.length == 3) {
                        try {
                            if ("audio/mp4a-latm".equals(AbstractC1341D.e(Integer.parseInt(split[1], 16)))) {
                                int parseInt10 = Integer.parseInt(split[2]);
                                int i24 = 17;
                                if (parseInt10 != 17) {
                                    i24 = 20;
                                    if (parseInt10 != 20) {
                                        i24 = 23;
                                        if (parseInt10 != 23) {
                                            i24 = 29;
                                            if (parseInt10 != 29) {
                                                i24 = 39;
                                                if (parseInt10 != 39) {
                                                    i24 = 42;
                                                    if (parseInt10 != 42) {
                                                        switch (parseInt10) {
                                                            case 1:
                                                                i24 = 1;
                                                                break;
                                                            case 2:
                                                                i24 = 2;
                                                                break;
                                                            case 3:
                                                                i24 = 3;
                                                                break;
                                                            case 4:
                                                                i24 = 4;
                                                                break;
                                                            case 5:
                                                                i24 = 5;
                                                                break;
                                                            case 6:
                                                                i24 = 6;
                                                                break;
                                                            default:
                                                                i24 = -1;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (i24 != -1) {
                                    break;
                                }
                            }
                        } catch (NumberFormatException unused4) {
                            AbstractC1330t.j("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                            break;
                        }
                    } else {
                        AbstractC1330t.j("Ignoring malformed MP4A codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    }
                    break;
                case '\b':
                    Pair pair = new Pair(1, 1);
                    if (split.length < 3) {
                        AbstractC1330t.j("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            break;
                        } catch (NumberFormatException unused5) {
                            AbstractC1330t.j("Ignoring malformed H263 codec string: ", str2, "CodecSpecificDataUtil");
                            return pair;
                        }
                    }
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    if (split.length < 3) {
                        AbstractC1330t.j("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                        break;
                    } else {
                        try {
                            int parseInt11 = Integer.parseInt(split[1]);
                            int parseInt12 = Integer.parseInt(split[2]);
                            int i25 = parseInt11 != 0 ? parseInt11 != 1 ? parseInt11 != 2 ? parseInt11 != 3 ? -1 : 8 : 4 : 2 : 1;
                            if (i25 != -1) {
                                if (parseInt12 == 10) {
                                    i21 = -1;
                                    i22 = 1;
                                } else if (parseInt12 != 11) {
                                    if (parseInt12 == 20) {
                                        i22 = 4;
                                    } else if (parseInt12 == 21) {
                                        i22 = 8;
                                    } else if (parseInt12 == 30) {
                                        i22 = 16;
                                    } else if (parseInt12 == 31) {
                                        i22 = 32;
                                    } else if (parseInt12 == 40) {
                                        i22 = 64;
                                    } else if (parseInt12 == 41) {
                                        i22 = 128;
                                    } else if (parseInt12 == 50) {
                                        i22 = 256;
                                    } else if (parseInt12 != 51) {
                                        switch (parseInt12) {
                                            case PipesConfigBase.DEFAULT_STALE_FETCHER_DELAY_SECONDS /* 60 */:
                                                i22 = 2048;
                                                break;
                                            case 61:
                                                i22 = 4096;
                                                break;
                                            case 62:
                                                i22 = 8192;
                                                break;
                                            default:
                                                i21 = -1;
                                                i22 = -1;
                                                break;
                                        }
                                    } else {
                                        i22 = 512;
                                    }
                                    i21 = -1;
                                } else {
                                    i21 = -1;
                                    i22 = 2;
                                }
                                if (i22 != i21) {
                                    break;
                                } else {
                                    AbstractC1330t.i("Unknown VP9 level: ", parseInt12, "CodecSpecificDataUtil");
                                    break;
                                }
                            } else {
                                AbstractC1330t.i("Unknown VP9 profile: ", parseInt11, "CodecSpecificDataUtil");
                                break;
                            }
                        } catch (NumberFormatException unused6) {
                            AbstractC1330t.j("Ignoring malformed VP9 codec string: ", str2, "CodecSpecificDataUtil");
                            return null;
                        }
                    }
            }
            return null;
        }
        if (split.length < 3) {
            AbstractC1330t.j("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = f17677c.matcher(split[1]);
        if (!matcher.matches()) {
            AbstractC1330t.j("Ignoring malformed Dolby Vision codec string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        String group = matcher.group(1);
        if (group != null) {
            switch (group.hashCode()) {
                case 1536:
                    if (group.equals("00")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1537:
                    if (group.equals("01")) {
                        c10 = 1;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1538:
                    if (group.equals("02")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1539:
                    if (group.equals("03")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1540:
                    if (group.equals("04")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1541:
                    if (group.equals("05")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1542:
                    if (group.equals("06")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1543:
                    if (group.equals("07")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1544:
                    if (group.equals("08")) {
                        c10 = '\b';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1545:
                    if (group.equals("09")) {
                        c10 = '\t';
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1567:
                    if (group.equals("10")) {
                        c10 = '\n';
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    num = 1;
                    break;
                case 1:
                    num = 2;
                    break;
                case 2:
                    num = 4;
                    break;
                case 3:
                    num = 8;
                    break;
                case 4:
                    num = 16;
                    break;
                case 5:
                    num = 32;
                    break;
                case 6:
                    num = 64;
                    break;
                case 7:
                    num = 128;
                    break;
                case '\b':
                    num = 256;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    num = 512;
                    break;
                case '\n':
                    num = 1024;
                    break;
            }
            if (num != null) {
                AbstractC1330t.j("Unknown Dolby Vision profile string: ", group, "CodecSpecificDataUtil");
                return null;
            }
            String str5 = split[2];
            if (str5 != null) {
                switch (str5.hashCode()) {
                    case 1537:
                        if (str5.equals("01")) {
                            c11 = 0;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1538:
                        if (str5.equals("02")) {
                            c11 = 1;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1539:
                        if (str5.equals("03")) {
                            c11 = 2;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1540:
                        if (str5.equals("04")) {
                            c11 = 3;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1541:
                        if (str5.equals("05")) {
                            c11 = 4;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1542:
                        if (str5.equals("06")) {
                            c11 = 5;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1543:
                        if (str5.equals("07")) {
                            c11 = 6;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1544:
                        if (str5.equals("08")) {
                            c11 = 7;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1545:
                        if (str5.equals("09")) {
                            c11 = '\b';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1567:
                        if (str5.equals("10")) {
                            c11 = '\t';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1568:
                        if (str5.equals("11")) {
                            c11 = '\n';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1569:
                        if (str5.equals("12")) {
                            c11 = 11;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1570:
                        if (str5.equals("13")) {
                            c11 = '\f';
                            break;
                        }
                        c11 = 65535;
                        break;
                    default:
                        c11 = 65535;
                        break;
                }
                switch (c11) {
                    case 0:
                        num2 = 1;
                        break;
                    case 1:
                        num2 = 2;
                        break;
                    case 2:
                        num2 = 4;
                        break;
                    case 3:
                        num2 = 8;
                        break;
                    case 4:
                        num2 = 16;
                        break;
                    case 5:
                        num2 = 32;
                        break;
                    case 6:
                        num2 = 64;
                        break;
                    case 7:
                        num2 = 128;
                        break;
                    case '\b':
                        num2 = 256;
                        break;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        num2 = 512;
                        break;
                    case '\n':
                        num2 = 1024;
                        break;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        num2 = 2048;
                        break;
                    case '\f':
                        num2 = 4096;
                        break;
                }
                if (num2 == null) {
                    return new Pair(num, num2);
                }
                AbstractC1330t.j("Unknown Dolby Vision level string: ", str5, "CodecSpecificDataUtil");
                return null;
            }
            num2 = null;
            if (num2 == null) {
            }
        }
        num = null;
        if (num != null) {
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x018b, code lost:
    
        if (r13.equals("H90") == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair d(String str, String[] strArr, C1364g c1364g) {
        int i9;
        Integer num;
        char c3 = 3;
        if (strArr.length < 4) {
            AbstractC1330t.j("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = f17677c.matcher(strArr[1]);
        if (!matcher.matches()) {
            AbstractC1330t.j("Ignoring malformed HEVC codec string: ", str, "CodecSpecificDataUtil");
            return null;
        }
        String group = matcher.group(1);
        if ("1".equals(group)) {
            i9 = 1;
        } else if ("2".equals(group)) {
            i9 = (c1364g == null || c1364g.f16887c != 6) ? 2 : 4096;
        } else {
            if (!"6".equals(group)) {
                AbstractC1330t.j("Unknown HEVC profile string: ", group, "CodecSpecificDataUtil");
                return null;
            }
            i9 = 6;
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2.hashCode()) {
                case 70821:
                    if (str2.equals("H30")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 70914:
                    if (str2.equals("H60")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 70917:
                    if (str2.equals("H63")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 71007:
                    break;
                case 71010:
                    if (str2.equals("H93")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 74665:
                    if (str2.equals("L30")) {
                        c3 = 5;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 74758:
                    if (str2.equals("L60")) {
                        c3 = 6;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 74761:
                    if (str2.equals("L63")) {
                        c3 = 7;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 74851:
                    if (str2.equals("L90")) {
                        c3 = '\b';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 74854:
                    if (str2.equals("L93")) {
                        c3 = '\t';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193639:
                    if (str2.equals("H120")) {
                        c3 = '\n';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193642:
                    if (str2.equals("H123")) {
                        c3 = 11;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193732:
                    if (str2.equals("H150")) {
                        c3 = '\f';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193735:
                    if (str2.equals("H153")) {
                        c3 = '\r';
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193738:
                    if (str2.equals("H156")) {
                        c3 = 14;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193825:
                    if (str2.equals("H180")) {
                        c3 = 15;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193828:
                    if (str2.equals("H183")) {
                        c3 = 16;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2193831:
                    if (str2.equals("H186")) {
                        c3 = 17;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312803:
                    if (str2.equals("L120")) {
                        c3 = 18;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312806:
                    if (str2.equals("L123")) {
                        c3 = 19;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312896:
                    if (str2.equals("L150")) {
                        c3 = 20;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312899:
                    if (str2.equals("L153")) {
                        c3 = 21;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312902:
                    if (str2.equals("L156")) {
                        c3 = 22;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312989:
                    if (str2.equals("L180")) {
                        c3 = 23;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312992:
                    if (str2.equals("L183")) {
                        c3 = 24;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 2312995:
                    if (str2.equals("L186")) {
                        c3 = 25;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                    num = 2;
                    break;
                case 1:
                    num = 8;
                    break;
                case 2:
                    num = 32;
                    break;
                case 3:
                    num = 128;
                    break;
                case 4:
                    num = 512;
                    break;
                case 5:
                    num = 1;
                    break;
                case 6:
                    num = 4;
                    break;
                case 7:
                    num = 16;
                    break;
                case '\b':
                    num = 64;
                    break;
                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                    num = 256;
                    break;
                case '\n':
                    num = 2048;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                    num = 8192;
                    break;
                case '\f':
                    num = 32768;
                    break;
                case '\r':
                    num = 131072;
                    break;
                case 14:
                    num = 524288;
                    break;
                case 15:
                    num = 2097152;
                    break;
                case 16:
                    num = 8388608;
                    break;
                case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    num = 33554432;
                    break;
                case 18:
                    num = 1024;
                    break;
                case 19:
                    num = 4096;
                    break;
                case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                    num = 16384;
                    break;
                case 21:
                    num = 65536;
                    break;
                case 22:
                    num = 262144;
                    break;
                case 23:
                    num = 1048576;
                    break;
                case 24:
                    num = 4194304;
                    break;
                case 25:
                    num = 16777216;
                    break;
            }
            if (num == null) {
                return new Pair(Integer.valueOf(i9), num);
            }
            AbstractC1330t.j("Unknown HEVC level string: ", str2, "CodecSpecificDataUtil");
            return null;
        }
        num = null;
        if (num == null) {
        }
    }
}
