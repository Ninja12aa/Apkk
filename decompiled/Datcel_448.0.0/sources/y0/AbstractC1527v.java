package y0;

import L0.w;
import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import j$.util.DesugarTimeZone;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import v0.AbstractC1341D;
import v0.C1342E;
import w0.AbstractC1404c;
import x4.AbstractC1451L;
import z4.AbstractC1556b;
import z4.AbstractC1557c;

/* renamed from: y0.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1527v {

    /* renamed from: a, reason: collision with root package name */
    public static final String f17731a;

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f17732b;

    /* renamed from: c, reason: collision with root package name */
    public static final long[] f17733c;

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f17734d;

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f17735e;

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f17736f;

    /* renamed from: g, reason: collision with root package name */
    public static HashMap f17737g;

    /* renamed from: h, reason: collision with root package name */
    public static final String[] f17738h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f17739i;

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f17740j;

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f17741k;
    public static final int[] l;

    static {
        int i9 = Build.VERSION.SDK_INT;
        String str = Build.DEVICE;
        String str2 = Build.MANUFACTURER;
        f17731a = str + ", " + Build.MODEL + ", " + str2 + ", " + i9;
        f17732b = new byte[0];
        f17733c = new long[0];
        f17734d = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)))?");
        f17735e = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        Pattern.compile("%([A-Fa-f0-9]{2})");
        f17736f = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f17738h = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f17739i = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f17740j = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f17741k = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        l = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static int A(int i9, ByteOrder byteOrder) {
        if (i9 == 8) {
            return 3;
        }
        if (i9 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i9 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i9 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static long B(long j9, float f9) {
        return f9 == 1.0f ? j9 : Math.round(j9 / f9);
    }

    public static String C(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e9) {
            AbstractC1506a.n("Util", "Failed to read system property ".concat(str), e9);
            return null;
        }
    }

    public static String D(int i9) {
        switch (i9) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return ExternalParsersConfigReaderMetKeys.METADATA_TAG;
            case 6:
                return "camera motion";
            default:
                return i9 >= 10000 ? U4.e.g("custom (", i9, ")") : "?";
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int E(Uri uri, String str) {
        int i9;
        if (str == null) {
            String scheme = uri.getScheme();
            if (scheme == null || (!s8.k.g("rtsp", scheme) && !s8.k.g("rtspt", scheme))) {
                String lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    int lastIndexOf = lastPathSegment.lastIndexOf(46);
                    if (lastIndexOf >= 0) {
                        String v9 = s8.k.v(lastPathSegment.substring(lastIndexOf + 1));
                        v9.getClass();
                        switch (v9) {
                            case "ism":
                            case "isml":
                                i9 = 1;
                                break;
                            case "mpd":
                                i9 = 0;
                                break;
                            case "m3u8":
                                i9 = 2;
                                break;
                            default:
                                i9 = 4;
                                break;
                        }
                        if (i9 != 4) {
                            return i9;
                        }
                    }
                    String path = uri.getPath();
                    path.getClass();
                    Matcher matcher = f17736f.matcher(path);
                    if (matcher.matches()) {
                        String group = matcher.group(2);
                        if (group != null) {
                            if (!group.contains("format=mpd-time-csf")) {
                                if (group.contains("format=m3u8-aapl")) {
                                    return 2;
                                }
                            }
                            return 0;
                        }
                        return 1;
                    }
                }
                return 4;
            }
            return 3;
        }
        switch (str.hashCode()) {
            case -979127466:
                if (str.equals("application/x-mpegURL")) {
                    break;
                }
                break;
            case -156749520:
                if (str.equals("application/vnd.ms-sstr+xml")) {
                    break;
                }
                break;
            case 64194685:
                if (str.equals("application/dash+xml")) {
                    break;
                }
                break;
            case 1154777587:
                if (str.equals("application/x-rtsp")) {
                    break;
                }
                break;
        }
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Switch insn not found in header
            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:84)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            */
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.AbstractC1527v.E(android.net.Uri, java.lang.String):int");
    }

    public static void F(int i9) {
        Integer.toString(i9, 36);
    }

    public static boolean G(int i9) {
        return i9 == 3 || i9 == 2 || i9 == 268435456 || i9 == 21 || i9 == 1342177280 || i9 == 22 || i9 == 1610612736 || i9 == 4;
    }

    public static boolean H(Context context) {
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i9 == 30) {
            String str = Build.MODEL;
            if (s8.k.g(str, "moto g(20)") || s8.k.g(str, "rmx3231")) {
                return true;
            }
        }
        return i9 == 34 && s8.k.g(Build.MODEL, "sm-x200");
    }

    public static boolean I(int i9) {
        return i9 == 10 || i9 == 13;
    }

    public static boolean J(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static boolean K(C1521p c1521p, C1521p c1521p2, Inflater inflater) {
        if (c1521p.a() > 0 && c1521p.h() == 120 && c1521p.a() != 0) {
            if (c1521p2.f17717a.length < c1521p.a()) {
                c1521p2.c(c1521p.a() * 2);
            }
            if (inflater == null) {
                inflater = new Inflater();
            }
            inflater.setInput(c1521p.f17717a, c1521p.f17718b, c1521p.a());
            int i9 = 0;
            while (true) {
                try {
                    byte[] bArr = c1521p2.f17717a;
                    i9 += inflater.inflate(bArr, i9, bArr.length - i9);
                    if (!inflater.finished()) {
                        if (inflater.needsDictionary() || inflater.needsInput()) {
                            break;
                        }
                        byte[] bArr2 = c1521p2.f17717a;
                        if (i9 == bArr2.length) {
                            c1521p2.c(bArr2.length * 2);
                        }
                    } else {
                        c1521p2.I(i9);
                        inflater.reset();
                        return true;
                    }
                } catch (DataFormatException unused) {
                } catch (Throwable th) {
                    inflater.reset();
                    throw th;
                }
            }
            inflater.reset();
        }
        return false;
    }

    public static void L(ArrayList arrayList, int i9, int i10, int i11) {
        ArrayDeque arrayDeque = new ArrayDeque();
        for (int i12 = (i10 - i9) - 1; i12 >= 0; i12--) {
            arrayDeque.addFirst(arrayList.remove(i9 + i12));
        }
        arrayList.addAll(Math.min(i11, arrayList.size()), arrayDeque);
    }

    public static long M(long j9) {
        return (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? j9 : j9 * 1000;
    }

    public static String N(String str) {
        if (str == null) {
            return null;
        }
        String replace = str.replace('_', '-');
        if (!replace.isEmpty() && !replace.equals("und")) {
            str = replace;
        }
        String v9 = s8.k.v(str);
        int i9 = 0;
        String str2 = v9.split("-", 2)[0];
        if (f17737g == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f17738h;
            HashMap hashMap = new HashMap(length + strArr.length);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        hashMap.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i10 = 0; i10 < strArr.length; i10 += 2) {
                hashMap.put(strArr[i10], strArr[i10 + 1]);
            }
            f17737g = hashMap;
        }
        String str4 = (String) f17737g.get(str2);
        if (str4 != null) {
            StringBuilder b9 = B.j.b(str4);
            b9.append(v9.substring(str2.length()));
            v9 = b9.toString();
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return v9;
        }
        while (true) {
            String[] strArr2 = f17739i;
            if (i9 >= strArr2.length) {
                return v9;
            }
            if (v9.startsWith(strArr2[i9])) {
                return strArr2[i9 + 1] + v9.substring(strArr2[i9].length());
            }
            i9 += 2;
        }
    }

    public static Object[] O(int i9, Object[] objArr) {
        AbstractC1506a.c(i9 <= objArr.length);
        return Arrays.copyOf(objArr, i9);
    }

    public static long P(String str) {
        Matcher matcher = f17734d.matcher(str);
        if (!matcher.matches()) {
            throw C1342E.a(null, "Invalid date/time format: " + str);
        }
        int i9 = 0;
        if (matcher.group(9) != null && !matcher.group(9).equalsIgnoreCase("Z")) {
            i9 = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
            if ("-".equals(matcher.group(11))) {
                i9 *= -1;
            }
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(DesugarTimeZone.getTimeZone("GMT"));
        gregorianCalendar.clear();
        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
        if (!TextUtils.isEmpty(matcher.group(8))) {
            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
        }
        long timeInMillis = gregorianCalendar.getTimeInMillis();
        return i9 != 0 ? timeInMillis - (i9 * 60000) : timeInMillis;
    }

    public static void Q(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (looper.getThread().isAlive()) {
            if (looper == Looper.myLooper()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    public static void R(ArrayList arrayList, int i9, int i10) {
        if (i9 < 0 || i10 > arrayList.size() || i9 > i10) {
            throw new IllegalArgumentException();
        }
        if (i9 != i10) {
            arrayList.subList(i9, i10).clear();
        }
    }

    public static long S(int i9, long j9) {
        return U(j9, 1000000L, i9, RoundingMode.DOWN);
    }

    public static void T(long[] jArr, long j9) {
        long j10;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i9 = 0;
        if (j9 >= 1000000 && j9 % 1000000 == 0) {
            long i10 = D2.e.i(j9, 1000000L, RoundingMode.UNNECESSARY);
            while (i9 < jArr.length) {
                jArr[i9] = D2.e.i(jArr[i9], i10, roundingMode);
                i9++;
            }
            return;
        }
        if (j9 < 1000000 && 1000000 % j9 == 0) {
            long i11 = D2.e.i(1000000L, j9, RoundingMode.UNNECESSARY);
            while (i9 < jArr.length) {
                jArr[i9] = D2.e.B(jArr[i9], i11);
                i9++;
            }
            return;
        }
        int i12 = 0;
        while (i12 < jArr.length) {
            long j11 = jArr[i12];
            if (j11 != 0) {
                if (j9 >= j11 && j9 % j11 == 0) {
                    jArr[i12] = D2.e.i(1000000L, D2.e.i(j9, j11, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j9 >= j11 || j11 % j9 != 0) {
                    j10 = j9;
                    jArr[i12] = V(j11, 1000000L, j10, roundingMode);
                    i12++;
                    j9 = j10;
                } else {
                    jArr[i12] = D2.e.B(1000000L, D2.e.i(j11, j9, RoundingMode.UNNECESSARY));
                }
            }
            j10 = j9;
            i12++;
            j9 = j10;
        }
    }

    public static long U(long j9, long j10, long j11, RoundingMode roundingMode) {
        if (j9 == 0 || j10 == 0) {
            return 0L;
        }
        return (j11 < j10 || j11 % j10 != 0) ? (j11 >= j10 || j10 % j11 != 0) ? (j11 < j9 || j11 % j9 != 0) ? (j11 >= j9 || j9 % j11 != 0) ? V(j9, j10, j11, roundingMode) : D2.e.B(j10, D2.e.i(j9, j11, RoundingMode.UNNECESSARY)) : D2.e.i(j10, D2.e.i(j11, j9, RoundingMode.UNNECESSARY), roundingMode) : D2.e.B(j9, D2.e.i(j10, j11, RoundingMode.UNNECESSARY)) : D2.e.i(j9, D2.e.i(j11, j10, RoundingMode.UNNECESSARY), roundingMode);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0092, code lost:
    
        if (java.lang.Math.abs(r9 - r2) == 0.5d) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long V(long j9, long j10, long j11, RoundingMode roundingMode) {
        double d4;
        long j12;
        long B8 = D2.e.B(j9, j10);
        if (B8 != Long.MAX_VALUE && B8 != Long.MIN_VALUE) {
            return D2.e.i(B8, j11, roundingMode);
        }
        long m = D2.e.m(Math.abs(j10), Math.abs(j11));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long i9 = D2.e.i(j10, m, roundingMode2);
        long i10 = D2.e.i(j11, m, roundingMode2);
        long m2 = D2.e.m(Math.abs(j9), Math.abs(i10));
        long i11 = D2.e.i(j9, m2, roundingMode2);
        long i12 = D2.e.i(i10, m2, roundingMode2);
        long B9 = D2.e.B(i11, i9);
        if (B9 != Long.MAX_VALUE && B9 != Long.MIN_VALUE) {
            return D2.e.i(B9, i12, roundingMode);
        }
        double d7 = i11 * (i9 / i12);
        if (d7 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d7 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        int i13 = AbstractC1557c.f18047a;
        if (!AbstractC1404c.q(d7)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (AbstractC1556b.f18046a[roundingMode.ordinal()]) {
            case 1:
                if (!AbstractC1557c.a(d7)) {
                    throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                }
                d4 = d7;
                if (!((-9.223372036854776E18d) - d4 >= 1.0d) || !(d4 < 9.223372036854776E18d)) {
                    return (long) d4;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d7 + " and rounding mode " + roundingMode);
            case 2:
                if (d7 < 0.0d && !AbstractC1557c.a(d7)) {
                    j12 = ((long) d7) - 1;
                    d4 = j12;
                    if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                    }
                }
                d4 = d7;
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 3:
                if (d7 > 0.0d && !AbstractC1557c.a(d7)) {
                    j12 = ((long) d7) + 1;
                    d4 = j12;
                    if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                    }
                }
                d4 = d7;
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 4:
                d4 = d7;
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 5:
                if (!AbstractC1557c.a(d7)) {
                    d4 = ((long) d7) + (d7 > 0.0d ? 1 : -1);
                    if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                    }
                }
                d4 = d7;
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 6:
                d4 = Math.rint(d7);
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 7:
                d4 = Math.rint(d7);
                if (Math.abs(d7 - d4) == 0.5d) {
                    d4 = Math.copySign(0.5d, d7) + d7;
                }
                if (!(((-9.223372036854776E18d) - d4 >= 1.0d) & (d4 < 9.223372036854776E18d))) {
                }
                break;
            case 8:
                d4 = Math.rint(d7);
                break;
            default:
                throw new AssertionError();
        }
    }

    public static String[] W(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
    }

    public static String X(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            sb.append(Character.forDigit((bArr[i9] >> 4) & 15, 16));
            sb.append(Character.forDigit(bArr[i9] & 15, 16));
        }
        return sb.toString();
    }

    public static long Y(long j9) {
        return (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? j9 : j9 / 1000;
    }

    public static int a(long[] jArr, long j9, boolean z8) {
        int i9;
        int binarySearch = Arrays.binarySearch(jArr, j9);
        if (binarySearch < 0) {
            return ~binarySearch;
        }
        while (true) {
            i9 = binarySearch + 1;
            if (i9 >= jArr.length || jArr[i9] != j9) {
                break;
            }
            binarySearch = i9;
        }
        return z8 ? binarySearch : i9;
    }

    public static int b(w wVar, long j9) {
        int i9 = wVar.f4273a - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            if (wVar.i(i11) < j9) {
                i10 = i11 + 1;
            } else {
                i9 = i11 - 1;
            }
        }
        int i12 = i9 + 1;
        if (i12 < wVar.f4273a && wVar.i(i12) == j9) {
            return i12;
        }
        if (i9 == -1) {
            return 0;
        }
        return i9;
    }

    public static int c(AbstractC1451L abstractC1451L, Long l8, boolean z8) {
        int i9;
        int binarySearch = Collections.binarySearch(abstractC1451L, l8);
        if (binarySearch < 0) {
            i9 = -(binarySearch + 2);
        } else {
            while (true) {
                int i10 = binarySearch - 1;
                if (i10 < 0 || ((Comparable) abstractC1451L.get(i10)).compareTo(l8) != 0) {
                    break;
                }
                binarySearch = i10;
            }
            i9 = binarySearch;
        }
        return z8 ? Math.max(0, i9) : i9;
    }

    public static int d(int[] iArr, int i9, boolean z8, boolean z9) {
        int i10;
        int i11;
        int binarySearch = Arrays.binarySearch(iArr, i9);
        if (binarySearch < 0) {
            i11 = -(binarySearch + 2);
        } else {
            while (true) {
                i10 = binarySearch - 1;
                if (i10 < 0 || iArr[i10] != i9) {
                    break;
                }
                binarySearch = i10;
            }
            i11 = z8 ? binarySearch : i10;
        }
        return z9 ? Math.max(0, i11) : i11;
    }

    public static int e(long[] jArr, long j9, boolean z8) {
        int i9;
        int binarySearch = Arrays.binarySearch(jArr, j9);
        if (binarySearch < 0) {
            i9 = -(binarySearch + 2);
        } else {
            while (true) {
                int i10 = binarySearch - 1;
                if (i10 < 0 || jArr[i10] != j9) {
                    break;
                }
                binarySearch = i10;
            }
            i9 = binarySearch;
        }
        return z8 ? Math.max(0, i9) : i9;
    }

    public static int f(int i9, int i10) {
        return ((i9 + i10) - 1) / i10;
    }

    public static void g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static float h(float f9, float f10, float f11) {
        return Math.max(f10, Math.min(f9, f11));
    }

    public static int i(int i9, int i10, int i11) {
        return Math.max(i10, Math.min(i9, i11));
    }

    public static long j(long j9, long j10, long j11) {
        return Math.max(j10, Math.min(j9, j11));
    }

    public static boolean k(SparseArray sparseArray, int i9) {
        return sparseArray.indexOfKey(i9) >= 0;
    }

    public static boolean l(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static int m(int i9, byte[] bArr, int i10, int i11) {
        while (i9 < i10) {
            i11 = f17740j[((i11 >>> 24) ^ (bArr[i9] & 255)) & 255] ^ (i11 << 8);
            i9++;
        }
        return i11;
    }

    public static Handler n(Handler.Callback callback) {
        Looper myLooper = Looper.myLooper();
        AbstractC1506a.j(myLooper);
        return new Handler(myLooper, callback);
    }

    public static String o(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static int p(int i9) {
        if (i9 == 30) {
            return 34;
        }
        switch (i9) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
            case 10:
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
            case 12:
                return 28;
            default:
                switch (i9) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                    case 18:
                        return 28;
                    default:
                        switch (i9) {
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                return 30;
                            case 21:
                            case 22:
                                return 31;
                            default:
                                return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                        }
                }
        }
    }

    public static int q(int i9) {
        if (i9 == 10) {
            return Build.VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i9 == 12) {
            return 743676;
        }
        if (i9 == 24) {
            return Build.VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i9) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                return 0;
        }
    }

    public static int r(int i9) {
        if (i9 != 2) {
            if (i9 == 3) {
                return 1;
            }
            if (i9 != 4) {
                if (i9 != 21) {
                    if (i9 != 22) {
                        if (i9 != 268435456) {
                            if (i9 != 1342177280) {
                                if (i9 != 1610612736) {
                                    throw new IllegalArgumentException();
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static byte[] s(String str) {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) (Character.digit(str.charAt(i10 + 1), 16) + (Character.digit(str.charAt(i10), 16) << 4));
        }
        return bArr;
    }

    public static int t(int i9, String str) {
        int i10 = 0;
        for (String str2 : W(str)) {
            if (i9 == AbstractC1341D.h(AbstractC1341D.d(str2))) {
                i10++;
            }
        }
        return i10;
    }

    public static String u(int i9, String str) {
        String[] W7 = W(str);
        if (W7.length == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : W7) {
            if (i9 == AbstractC1341D.h(AbstractC1341D.d(str2))) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(str2);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    public static Point v(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        if (display.getDisplayId() == 0 && J(context)) {
            String C8 = Build.VERSION.SDK_INT < 28 ? C("sys.display-size") : C("vendor.display-size");
            if (!TextUtils.isEmpty(C8)) {
                try {
                    String[] split = C8.trim().split("x", -1);
                    if (split.length == 2) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        if (parseInt > 0 && parseInt2 > 0) {
                            return new Point(parseInt, parseInt2);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                AbstractC1506a.m("Util", "Invalid display size: " + C8);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        Display.Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
        return point;
    }

    public static int w(int i9) {
        if (i9 == 2 || i9 == 4) {
            return 6005;
        }
        if (i9 == 10) {
            return 6004;
        }
        if (i9 == 7) {
            return 6005;
        }
        if (i9 == 8) {
            return 6003;
        }
        switch (i9) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
            case 19:
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i9) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int x(String str) {
        String[] split;
        int length;
        int i9 = 0;
        if (str == null || (length = (split = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = split[length - 1];
        boolean z8 = length >= 3 && "neg".equals(split[length - 2]);
        try {
            str2.getClass();
            i9 = Integer.parseInt(str2);
            if (z8) {
                return -i9;
            }
        } catch (NumberFormatException unused) {
        }
        return i9;
    }

    public static long y(long j9, float f9) {
        return f9 == 1.0f ? j9 : Math.round(j9 * f9);
    }

    public static long z(long j9) {
        return j9 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j9;
    }
}
