package J0;

import B2.v;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.AbstractC1363f;
import v0.C1340C;
import v0.C1342E;
import v0.C1368k;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class r implements W0.p {

    /* renamed from: a, reason: collision with root package name */
    public final o f3464a;

    /* renamed from: b, reason: collision with root package name */
    public final l f3465b;

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f3430c = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f3432d = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f3433e = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f3435f = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f3450t = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");

    /* renamed from: u, reason: collision with root package name */
    public static final Pattern f3452u = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");

    /* renamed from: v, reason: collision with root package name */
    public static final Pattern f3454v = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");

    /* renamed from: w, reason: collision with root package name */
    public static final Pattern f3456w = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");

    /* renamed from: x, reason: collision with root package name */
    public static final Pattern f3458x = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");

    /* renamed from: y, reason: collision with root package name */
    public static final Pattern f3460y = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");

    /* renamed from: z, reason: collision with root package name */
    public static final Pattern f3462z = Pattern.compile("RESOLUTION=(\\d+x\\d+)");

    /* renamed from: A, reason: collision with root package name */
    public static final Pattern f3394A = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");

    /* renamed from: B, reason: collision with root package name */
    public static final Pattern f3396B = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");

    /* renamed from: C, reason: collision with root package name */
    public static final Pattern f3398C = Pattern.compile("DURATION=([\\d\\.]+)\\b");

    /* renamed from: D, reason: collision with root package name */
    public static final Pattern f3400D = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");

    /* renamed from: E, reason: collision with root package name */
    public static final Pattern f3402E = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");

    /* renamed from: F, reason: collision with root package name */
    public static final Pattern f3404F = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");

    /* renamed from: G, reason: collision with root package name */
    public static final Pattern f3406G = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");

    /* renamed from: H, reason: collision with root package name */
    public static final Pattern f3408H = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");

    /* renamed from: I, reason: collision with root package name */
    public static final Pattern f3410I = a("CAN-SKIP-DATERANGES");

    /* renamed from: J, reason: collision with root package name */
    public static final Pattern f3412J = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");

    /* renamed from: K, reason: collision with root package name */
    public static final Pattern f3413K = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: L, reason: collision with root package name */
    public static final Pattern f3414L = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");

    /* renamed from: M, reason: collision with root package name */
    public static final Pattern f3415M = a("CAN-BLOCK-RELOAD");

    /* renamed from: N, reason: collision with root package name */
    public static final Pattern f3416N = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");

    /* renamed from: O, reason: collision with root package name */
    public static final Pattern f3417O = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern P = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");

    /* renamed from: Q, reason: collision with root package name */
    public static final Pattern f3418Q = Pattern.compile("LAST-MSN=(\\d+)\\b");

    /* renamed from: R, reason: collision with root package name */
    public static final Pattern f3419R = Pattern.compile("LAST-PART=(\\d+)\\b");

    /* renamed from: S, reason: collision with root package name */
    public static final Pattern f3420S = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: T, reason: collision with root package name */
    public static final Pattern f3421T = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");

    /* renamed from: U, reason: collision with root package name */
    public static final Pattern f3422U = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");

    /* renamed from: V, reason: collision with root package name */
    public static final Pattern f3423V = Pattern.compile("BYTERANGE-START=(\\d+)\\b");

    /* renamed from: W, reason: collision with root package name */
    public static final Pattern f3424W = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");

    /* renamed from: X, reason: collision with root package name */
    public static final Pattern f3425X = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");

    /* renamed from: Y, reason: collision with root package name */
    public static final Pattern f3426Y = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");

    /* renamed from: Z, reason: collision with root package name */
    public static final Pattern f3427Z = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");

    /* renamed from: a0, reason: collision with root package name */
    public static final Pattern f3428a0 = Pattern.compile("URI=\"((?:.|\f)+?)\"");

    /* renamed from: b0, reason: collision with root package name */
    public static final Pattern f3429b0 = Pattern.compile("IV=([^,.*]+)");

    /* renamed from: c0, reason: collision with root package name */
    public static final Pattern f3431c0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern d0 = Pattern.compile("TYPE=(PART|MAP)");

    /* renamed from: e0, reason: collision with root package name */
    public static final Pattern f3434e0 = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");

    /* renamed from: f0, reason: collision with root package name */
    public static final Pattern f3436f0 = Pattern.compile("NAME=\"((?:.|\f)+?)\"");

    /* renamed from: g0, reason: collision with root package name */
    public static final Pattern f3437g0 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");

    /* renamed from: h0, reason: collision with root package name */
    public static final Pattern f3438h0 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");

    /* renamed from: i0, reason: collision with root package name */
    public static final Pattern f3439i0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");

    /* renamed from: j0, reason: collision with root package name */
    public static final Pattern f3440j0 = a("AUTOSELECT");

    /* renamed from: k0, reason: collision with root package name */
    public static final Pattern f3441k0 = a("DEFAULT");

    /* renamed from: l0, reason: collision with root package name */
    public static final Pattern f3442l0 = a("FORCED");

    /* renamed from: m0, reason: collision with root package name */
    public static final Pattern f3443m0 = a("INDEPENDENT");

    /* renamed from: n0, reason: collision with root package name */
    public static final Pattern f3444n0 = a("GAP");

    /* renamed from: o0, reason: collision with root package name */
    public static final Pattern f3445o0 = a("PRECISE");

    /* renamed from: p0, reason: collision with root package name */
    public static final Pattern f3446p0 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");

    /* renamed from: q0, reason: collision with root package name */
    public static final Pattern f3447q0 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");

    /* renamed from: r0, reason: collision with root package name */
    public static final Pattern f3448r0 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");

    /* renamed from: s0, reason: collision with root package name */
    public static final Pattern f3449s0 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");

    /* renamed from: t0, reason: collision with root package name */
    public static final Pattern f3451t0 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: u0, reason: collision with root package name */
    public static final Pattern f3453u0 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");

    /* renamed from: v0, reason: collision with root package name */
    public static final Pattern f3455v0 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");

    /* renamed from: w0, reason: collision with root package name */
    public static final Pattern f3457w0 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");

    /* renamed from: x0, reason: collision with root package name */
    public static final Pattern f3459x0 = a("END-ON-NEXT");

    /* renamed from: y0, reason: collision with root package name */
    public static final Pattern f3461y0 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");

    /* renamed from: z0, reason: collision with root package name */
    public static final Pattern f3463z0 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");

    /* renamed from: A0, reason: collision with root package name */
    public static final Pattern f3395A0 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");

    /* renamed from: B0, reason: collision with root package name */
    public static final Pattern f3397B0 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");

    /* renamed from: C0, reason: collision with root package name */
    public static final Pattern f3399C0 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");

    /* renamed from: D0, reason: collision with root package name */
    public static final Pattern f3401D0 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");

    /* renamed from: E0, reason: collision with root package name */
    public static final Pattern f3403E0 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");

    /* renamed from: F0, reason: collision with root package name */
    public static final Pattern f3405F0 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");

    /* renamed from: G0, reason: collision with root package name */
    public static final Pattern f3407G0 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");

    /* renamed from: H0, reason: collision with root package name */
    public static final Pattern f3409H0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    /* renamed from: I0, reason: collision with root package name */
    public static final Pattern f3411I0 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public r(o oVar, l lVar) {
        this.f3464a = oVar;
        this.f3465b = lVar;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static C1369l b(String str, C1368k[] c1368kArr) {
        C1368k[] c1368kArr2 = new C1368k[c1368kArr.length];
        for (int i9 = 0; i9 < c1368kArr.length; i9++) {
            C1368k c1368k = c1368kArr[i9];
            c1368kArr2[i9] = new C1368k(c1368k.f16897b, c1368k.f16898c, c1368k.f16899d, null);
        }
        return new C1369l(str, true, c1368kArr2);
    }

    public static C1368k c(String str, String str2, HashMap hashMap) {
        String i9 = i(str, f3427Z, "1", hashMap);
        boolean equals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = f3428a0;
        if (equals) {
            String j9 = j(str, pattern, hashMap);
            return new C1368k(AbstractC1363f.f16882d, null, "video/mp4", Base64.decode(j9.substring(j9.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = AbstractC1363f.f16882d;
            String str3 = AbstractC1527v.f17731a;
            return new C1368k(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(i9)) {
            return null;
        }
        String j10 = j(str, pattern, hashMap);
        byte[] decode = Base64.decode(j10.substring(j10.indexOf(44)), 0);
        UUID uuid2 = AbstractC1363f.f16883e;
        return new C1368k(uuid2, null, "video/mp4", u1.o.a(uuid2, null, decode));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0aed  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0afd  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0b27  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0b7f  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0bac  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0bd9  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0c10  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0c88  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0c90  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0cc2  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0cf7  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0d7c  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0dfd  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0e53  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0e7b  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x0ea3  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0b01  */
    /* JADX WARN: Removed duplicated region for block: B:515:0x0af4  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:551:0x0f6e  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0fa1  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0fa4  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0f87  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x1111  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x1114 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l d(o oVar, l lVar, s3.k kVar, String str) {
        HashMap hashMap;
        Iterator it;
        ArrayList arrayList;
        f fVar;
        ArrayList arrayList2;
        String str2;
        HashMap hashMap2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        TreeMap treeMap;
        int i9;
        String str3;
        long j9;
        LinkedHashMap linkedHashMap;
        String str4;
        long j10;
        int i10;
        i iVar;
        int i11;
        String str5;
        HashMap hashMap3;
        ArrayList arrayList6;
        ArrayList arrayList7;
        i iVar2;
        int i12;
        i iVar3;
        C1369l c1369l;
        String str6;
        long j11;
        String str7;
        String str8;
        String str9;
        String i13;
        String str10;
        String str11;
        ArrayList arrayList8;
        String str12;
        Matcher matcher;
        ArrayList arrayList9;
        long j12;
        Boolean bool;
        long j13;
        ArrayList arrayList10;
        ArrayList arrayList11;
        long j14;
        long j15;
        long j16;
        Boolean bool2;
        char c3;
        ArrayList arrayList12;
        long j17;
        d dVar;
        int i14;
        char c9;
        long j18;
        C1369l c1369l2;
        C1369l c1369l3;
        C1369l c1369l4;
        C1369l c1369l5;
        g gVar;
        int i15;
        o oVar2 = oVar;
        l lVar2 = lVar;
        String str13 = "HIGHLIGHT";
        String str14 = "POINT";
        boolean z8 = oVar2.f3393c;
        HashMap hashMap4 = new HashMap();
        HashMap hashMap5 = new HashMap();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        k kVar2 = new k(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap2 = new TreeMap();
        int i16 = 0;
        String str15 = StringUtils.EMPTY;
        String str16 = StringUtils.EMPTY;
        boolean z9 = z8;
        long j19 = -9223372036854775807L;
        long j20 = -9223372036854775807L;
        long j21 = 0;
        long j22 = 0;
        long j23 = 0;
        long j24 = 0;
        long j25 = 0;
        long j26 = 0;
        long j27 = 0;
        int i17 = 0;
        int i18 = 0;
        boolean z10 = false;
        boolean z11 = false;
        int i19 = 0;
        long j28 = -1;
        g gVar2 = null;
        i iVar4 = null;
        C1369l c1369l6 = null;
        String str17 = null;
        String str18 = null;
        int i20 = 1;
        String str19 = null;
        long j29 = -9223372036854775807L;
        long j30 = 0;
        boolean z12 = false;
        int i21 = 0;
        boolean z13 = false;
        C1369l c1369l7 = null;
        while (kVar.K()) {
            String O5 = kVar.O();
            k kVar3 = kVar2;
            if (O5.startsWith("#EXT")) {
                arrayList16.add(O5);
            }
            if (O5.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String j31 = j(O5, f3406G, hashMap4);
                if ("VOD".equals(j31)) {
                    i18 = 1;
                } else if ("EVENT".equals(j31)) {
                    i18 = 2;
                }
                kVar2 = kVar3;
            } else if (O5.equals("#EXT-X-I-FRAMES-ONLY")) {
                kVar2 = kVar3;
                z11 = true;
            } else {
                if (O5.startsWith("#EXT-X-START")) {
                    arrayList2 = arrayList16;
                    long parseDouble = (long) (Double.parseDouble(j(O5, f3420S, Collections.EMPTY_MAP)) * 1000000.0d);
                    z13 = f(O5, f3445o0);
                    linkedHashMap2 = linkedHashMap2;
                    j19 = parseDouble;
                } else {
                    arrayList2 = arrayList16;
                    LinkedHashMap linkedHashMap3 = linkedHashMap2;
                    if (O5.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double g2 = g(O5, f3408H, -9.223372036854776E18d);
                        long j32 = g2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g2 * 1000000.0d);
                        boolean f9 = f(O5, f3410I);
                        double g9 = g(O5, f3413K, -9.223372036854776E18d);
                        long j33 = g9 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g9 * 1000000.0d);
                        double g10 = g(O5, f3414L, -9.223372036854776E18d);
                        linkedHashMap2 = linkedHashMap3;
                        arrayList16 = arrayList2;
                        kVar2 = new k(j32, f9, j33, g10 == -9.223372036854776E18d ? -9223372036854775807L : (long) (g10 * 1000000.0d), f(O5, f3415M));
                    } else if (O5.startsWith("#EXT-X-PART-INF")) {
                        j29 = (long) (Double.parseDouble(j(O5, f3402E, Collections.EMPTY_MAP)) * 1000000.0d);
                        linkedHashMap2 = linkedHashMap3;
                    } else {
                        boolean startsWith = O5.startsWith("#EXT-X-MAP");
                        Pattern pattern = f3422U;
                        Pattern pattern2 = f3428a0;
                        if (startsWith) {
                            String j34 = j(O5, pattern2, hashMap4);
                            String i22 = i(O5, pattern, null, hashMap4);
                            if (i22 != null) {
                                String str20 = AbstractC1527v.f17731a;
                                String[] split = i22.split("@", -1);
                                j28 = Long.parseLong(split[i16]);
                                if (split.length > 1) {
                                    j24 = Long.parseLong(split[1]);
                                }
                            }
                            long j35 = j28;
                            if (j35 == -1) {
                                j24 = 0;
                            }
                            if (str17 != null && str18 == null) {
                                throw C1342E.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str21 = str17;
                            i iVar5 = new i(j34, j24, j35, str21, str18);
                            str17 = str21;
                            String str22 = str18;
                            if (j35 != -1) {
                                j24 += j35;
                            }
                            iVar4 = iVar5;
                            j28 = -1;
                            linkedHashMap2 = linkedHashMap3;
                            kVar2 = kVar3;
                            arrayList16 = arrayList2;
                            str18 = str22;
                        } else {
                            g gVar3 = gVar2;
                            String str23 = str18;
                            String str24 = str13;
                            String str25 = str14;
                            if (O5.startsWith("#EXT-X-TARGETDURATION")) {
                                j20 = Integer.parseInt(j(O5, f3396B, Collections.EMPTY_MAP)) * 1000000;
                            } else if (O5.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j23 = Long.parseLong(j(O5, f3416N, Collections.EMPTY_MAP));
                                j22 = j23;
                            } else if (O5.startsWith("#EXT-X-VERSION")) {
                                i20 = Integer.parseInt(j(O5, f3404F, Collections.EMPTY_MAP));
                            } else {
                                if (O5.startsWith("#EXT-X-DEFINE")) {
                                    String i23 = i(O5, f3447q0, null, hashMap4);
                                    if (i23 != null) {
                                        String str26 = (String) oVar2.l.get(i23);
                                        if (str26 != null) {
                                            hashMap4.put(i23, str26);
                                        }
                                    } else {
                                        hashMap4.put(j(O5, f3436f0, hashMap4), j(O5, f3446p0, hashMap4));
                                    }
                                    str2 = str15;
                                    hashMap2 = hashMap5;
                                    arrayList3 = arrayList13;
                                    arrayList4 = arrayList14;
                                    arrayList5 = arrayList15;
                                    treeMap = treeMap2;
                                    i9 = i16;
                                    str3 = str17;
                                    j9 = j28;
                                    linkedHashMap = linkedHashMap3;
                                    str4 = str19;
                                    j10 = j25;
                                    i10 = i19;
                                    iVar = iVar4;
                                } else if (O5.startsWith("#EXTINF")) {
                                    j26 = new BigDecimal(j(O5, f3417O, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                                    str16 = i(O5, P, str15, hashMap4);
                                } else {
                                    if (O5.startsWith("#EXT-X-SKIP")) {
                                        int parseInt = Integer.parseInt(j(O5, f3412J, Collections.EMPTY_MAP));
                                        AbstractC1506a.i((lVar2 == null || !arrayList13.isEmpty()) ? i16 : 1);
                                        String str27 = AbstractC1527v.f17731a;
                                        int i24 = (int) (j22 - lVar2.f3362k);
                                        int i25 = parseInt + i24;
                                        if (i24 >= 0) {
                                            AbstractC1451L abstractC1451L = lVar2.f3367r;
                                            if (i25 <= abstractC1451L.size()) {
                                                long j36 = j25;
                                                str18 = str23;
                                                while (i24 < i25) {
                                                    i iVar6 = (i) abstractC1451L.get(i24);
                                                    if (j22 != lVar2.f3362k) {
                                                        int i26 = (lVar2.f3361j - i21) + iVar6.f3342d;
                                                        ArrayList arrayList17 = new ArrayList();
                                                        int i27 = i16;
                                                        long j37 = j36;
                                                        while (true) {
                                                            AbstractC1451L abstractC1451L2 = iVar6.f3338z;
                                                            if (i27 < abstractC1451L2.size()) {
                                                                g gVar4 = (g) abstractC1451L2.get(i27);
                                                                arrayList17.add(new g(gVar4.f3339a, gVar4.f3340b, gVar4.f3341c, i26, j37, gVar4.f3344f, gVar4.f3345t, gVar4.f3346u, gVar4.f3347v, gVar4.f3348w, gVar4.f3349x, gVar4.f3332y, gVar4.f3333z));
                                                                j37 += gVar4.f3341c;
                                                                i27++;
                                                                i25 = i25;
                                                            } else {
                                                                i15 = i25;
                                                                iVar6 = new i(iVar6.f3339a, iVar6.f3340b, iVar6.f3337y, iVar6.f3341c, i26, j36, iVar6.f3344f, iVar6.f3345t, iVar6.f3346u, iVar6.f3347v, iVar6.f3348w, iVar6.f3349x, arrayList17);
                                                            }
                                                        }
                                                    } else {
                                                        i15 = i25;
                                                    }
                                                    arrayList13.add(iVar6);
                                                    j36 += iVar6.f3341c;
                                                    long j38 = iVar6.f3348w;
                                                    if (j38 != -1) {
                                                        j24 = iVar6.f3347v + j38;
                                                    }
                                                    String str28 = iVar6.f3346u;
                                                    if (str28 == null || !str28.equals(Long.toHexString(j23))) {
                                                        str18 = str28;
                                                    }
                                                    j23++;
                                                    i24++;
                                                    i17 = iVar6.f3342d;
                                                    iVar4 = iVar6.f3340b;
                                                    c1369l7 = iVar6.f3344f;
                                                    str17 = iVar6.f3345t;
                                                    i25 = i15;
                                                    j21 = j36;
                                                    lVar2 = lVar;
                                                }
                                                oVar2 = oVar;
                                                lVar2 = lVar;
                                                linkedHashMap2 = linkedHashMap3;
                                                kVar2 = kVar3;
                                                arrayList16 = arrayList2;
                                                gVar2 = gVar3;
                                                str13 = str24;
                                                str14 = str25;
                                                j25 = j36;
                                            }
                                        }
                                        throw new q();
                                    }
                                    if (O5.startsWith("#EXT-X-KEY")) {
                                        String j39 = j(O5, f3425X, hashMap4);
                                        String i28 = i(O5, f3426Y, "identity", hashMap4);
                                        if ("NONE".equals(j39)) {
                                            treeMap2.clear();
                                            c1369l7 = null;
                                            str17 = null;
                                            str18 = null;
                                        } else {
                                            String i29 = i(O5, f3429b0, null, hashMap4);
                                            if (!"identity".equals(i28)) {
                                                String str29 = str19;
                                                str19 = str29 == null ? ("SAMPLE-AES-CENC".equals(j39) || "SAMPLE-AES-CTR".equals(j39)) ? "cenc" : "cbcs" : str29;
                                                C1368k c10 = c(O5, i28, hashMap4);
                                                if (c10 != null) {
                                                    treeMap2.put(i28, c10);
                                                    str18 = i29;
                                                    c1369l7 = null;
                                                    str17 = null;
                                                }
                                            } else if ("AES-128".equals(j39)) {
                                                str17 = j(O5, pattern2, hashMap4);
                                                str18 = i29;
                                            }
                                            str18 = i29;
                                            str17 = null;
                                        }
                                        oVar2 = oVar;
                                        lVar2 = lVar;
                                        linkedHashMap2 = linkedHashMap3;
                                        kVar2 = kVar3;
                                        arrayList16 = arrayList2;
                                        gVar2 = gVar3;
                                        str13 = str24;
                                        str14 = str25;
                                    } else {
                                        String str30 = str19;
                                        if (O5.startsWith("#EXT-X-BYTERANGE")) {
                                            String j40 = j(O5, f3421T, hashMap4);
                                            String str31 = AbstractC1527v.f17731a;
                                            String[] split2 = j40.split("@", -1);
                                            j28 = Long.parseLong(split2[i16]);
                                            if (split2.length > 1) {
                                                j24 = Long.parseLong(split2[1]);
                                            }
                                        } else if (O5.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i21 = Integer.parseInt(O5.substring(O5.indexOf(58) + 1));
                                            oVar2 = oVar;
                                            lVar2 = lVar;
                                            str19 = str30;
                                            z12 = true;
                                        } else if (O5.equals("#EXT-X-DISCONTINUITY")) {
                                            i17++;
                                        } else {
                                            if (O5.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (j30 == 0) {
                                                    j30 = AbstractC1527v.M(AbstractC1527v.P(O5.substring(O5.indexOf(58) + 1))) - j25;
                                                }
                                            } else if (O5.equals("#EXT-X-GAP")) {
                                                oVar2 = oVar;
                                                lVar2 = lVar;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                kVar2 = kVar3;
                                                arrayList16 = arrayList2;
                                                str18 = str23;
                                                gVar2 = gVar3;
                                                str13 = str24;
                                                str14 = str25;
                                                i19 = 1;
                                            } else if (O5.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                oVar2 = oVar;
                                                lVar2 = lVar;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                kVar2 = kVar3;
                                                arrayList16 = arrayList2;
                                                str18 = str23;
                                                gVar2 = gVar3;
                                                str13 = str24;
                                                str14 = str25;
                                                z9 = true;
                                            } else if (O5.equals("#EXT-X-ENDLIST")) {
                                                oVar2 = oVar;
                                                lVar2 = lVar;
                                                str19 = str30;
                                                linkedHashMap2 = linkedHashMap3;
                                                kVar2 = kVar3;
                                                arrayList16 = arrayList2;
                                                str18 = str23;
                                                gVar2 = gVar3;
                                                str13 = str24;
                                                str14 = str25;
                                                z10 = true;
                                            } else if (O5.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                long h9 = h(O5, f3418Q);
                                                Matcher matcher2 = f3419R.matcher(O5);
                                                if (matcher2.find()) {
                                                    String group = matcher2.group(1);
                                                    group.getClass();
                                                    i11 = Integer.parseInt(group);
                                                } else {
                                                    i11 = -1;
                                                }
                                                arrayList15.add(new h(i11, h9, Uri.parse(AbstractC1506a.x(str, j(O5, pattern2, hashMap4)))));
                                            } else {
                                                if (O5.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                    if (gVar3 == null && "PART".equals(j(O5, d0, hashMap4))) {
                                                        String j41 = j(O5, pattern2, hashMap4);
                                                        long h10 = h(O5, f3423V);
                                                        long h11 = h(O5, f3424W);
                                                        String hexString = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j23);
                                                        if (c1369l7 != null || treeMap2.isEmpty()) {
                                                            c1369l4 = c1369l7;
                                                        } else {
                                                            C1368k[] c1368kArr = (C1368k[]) treeMap2.values().toArray(new C1368k[i16]);
                                                            C1369l c1369l8 = new C1369l(str30, true, c1368kArr);
                                                            if (c1369l6 == null) {
                                                                c1369l5 = b(str30, c1368kArr);
                                                                c1369l4 = c1369l8;
                                                                if (h10 == -1 && h11 == -1) {
                                                                    gVar = gVar3;
                                                                } else {
                                                                    i iVar7 = iVar4;
                                                                    long j42 = j21;
                                                                    gVar = new g(j41, iVar7, 0L, i17, j42, c1369l4, str17, hexString, h10 == -1 ? h10 : 0L, h11, false, false, true);
                                                                    iVar4 = iVar7;
                                                                    j21 = j42;
                                                                }
                                                                lVar2 = lVar;
                                                                gVar2 = gVar;
                                                                str19 = str30;
                                                                c1369l6 = c1369l5;
                                                                c1369l7 = c1369l4;
                                                                linkedHashMap2 = linkedHashMap3;
                                                                kVar2 = kVar3;
                                                                arrayList16 = arrayList2;
                                                                str18 = str23;
                                                            } else {
                                                                c1369l4 = c1369l8;
                                                            }
                                                        }
                                                        c1369l5 = c1369l6;
                                                        if (h10 == -1) {
                                                        }
                                                        i iVar72 = iVar4;
                                                        long j422 = j21;
                                                        gVar = new g(j41, iVar72, 0L, i17, j422, c1369l4, str17, hexString, h10 == -1 ? h10 : 0L, h11, false, false, true);
                                                        iVar4 = iVar72;
                                                        j21 = j422;
                                                        lVar2 = lVar;
                                                        gVar2 = gVar;
                                                        str19 = str30;
                                                        c1369l6 = c1369l5;
                                                        c1369l7 = c1369l4;
                                                        linkedHashMap2 = linkedHashMap3;
                                                        kVar2 = kVar3;
                                                        arrayList16 = arrayList2;
                                                        str18 = str23;
                                                    }
                                                } else if (O5.startsWith("#EXT-X-PART")) {
                                                    String hexString2 = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j23);
                                                    String j43 = j(O5, pattern2, hashMap4);
                                                    long parseDouble2 = (long) (Double.parseDouble(j(O5, f3398C, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean f10 = f(O5, f3443m0) | (z9 && arrayList14.isEmpty());
                                                    boolean f11 = f(O5, f3444n0);
                                                    String i30 = i(O5, pattern, null, hashMap4);
                                                    if (i30 != null) {
                                                        String str32 = AbstractC1527v.f17731a;
                                                        String[] split3 = i30.split("@", -1);
                                                        long parseLong = Long.parseLong(split3[0]);
                                                        if (split3.length > 1) {
                                                            j27 = Long.parseLong(split3[1]);
                                                        }
                                                        j18 = parseLong;
                                                    } else {
                                                        j18 = -1;
                                                    }
                                                    long j44 = j18 == -1 ? 0L : j27;
                                                    if (c1369l7 != null || treeMap2.isEmpty()) {
                                                        c1369l2 = c1369l7;
                                                    } else {
                                                        C1368k[] c1368kArr2 = (C1368k[]) treeMap2.values().toArray(new C1368k[0]);
                                                        C1369l c1369l9 = new C1369l(str30, true, c1368kArr2);
                                                        if (c1369l6 == null) {
                                                            c1369l3 = b(str30, c1368kArr2);
                                                            c1369l2 = c1369l9;
                                                            i iVar8 = iVar4;
                                                            long j45 = j21;
                                                            arrayList14.add(new g(j43, iVar8, parseDouble2, i17, j45, c1369l2, str17, hexString2, j44, j18, f11, f10, false));
                                                            j21 = j45 + parseDouble2;
                                                            if (j18 != -1) {
                                                                j44 += j18;
                                                            }
                                                            j27 = j44;
                                                            lVar2 = lVar;
                                                            iVar4 = iVar8;
                                                            str19 = str30;
                                                            c1369l6 = c1369l3;
                                                            c1369l7 = c1369l2;
                                                            linkedHashMap2 = linkedHashMap3;
                                                            kVar2 = kVar3;
                                                            arrayList16 = arrayList2;
                                                            str18 = str23;
                                                            gVar2 = gVar3;
                                                        } else {
                                                            c1369l2 = c1369l9;
                                                        }
                                                    }
                                                    c1369l3 = c1369l6;
                                                    i iVar82 = iVar4;
                                                    long j452 = j21;
                                                    arrayList14.add(new g(j43, iVar82, parseDouble2, i17, j452, c1369l2, str17, hexString2, j44, j18, f11, f10, false));
                                                    j21 = j452 + parseDouble2;
                                                    if (j18 != -1) {
                                                    }
                                                    j27 = j44;
                                                    lVar2 = lVar;
                                                    iVar4 = iVar82;
                                                    str19 = str30;
                                                    c1369l6 = c1369l3;
                                                    c1369l7 = c1369l2;
                                                    linkedHashMap2 = linkedHashMap3;
                                                    kVar2 = kVar3;
                                                    arrayList16 = arrayList2;
                                                    str18 = str23;
                                                    gVar2 = gVar3;
                                                } else {
                                                    i iVar9 = iVar4;
                                                    if (O5.startsWith("#EXT-X-DATERANGE") && i(O5, f3449s0, str15, hashMap4).equals("com.apple.hls.interstitial")) {
                                                        String j46 = j(O5, f3448r0, hashMap4);
                                                        String i31 = i(O5, f3461y0, null, hashMap4);
                                                        Uri parse = i31 != null ? Uri.parse(i31) : null;
                                                        String i32 = i(O5, f3463z0, null, hashMap4);
                                                        Uri parse2 = i32 != null ? Uri.parse(i32) : null;
                                                        String i33 = i(O5, f3451t0, null, hashMap4);
                                                        if (i33 != null) {
                                                            long M8 = AbstractC1527v.M(AbstractC1527v.P(i33));
                                                            str6 = str15;
                                                            j11 = M8;
                                                        } else {
                                                            str6 = str15;
                                                            j11 = -9223372036854775807L;
                                                        }
                                                        iVar = iVar9;
                                                        String i34 = i(O5, f3455v0, null, hashMap4);
                                                        long M9 = i34 != null ? AbstractC1527v.M(AbstractC1527v.P(i34)) : -9223372036854775807L;
                                                        ArrayList arrayList18 = new ArrayList();
                                                        arrayList7 = arrayList14;
                                                        String i35 = i(O5, f3453u0, null, hashMap4);
                                                        if (i35 != null) {
                                                            String str33 = AbstractC1527v.f17731a;
                                                            str2 = str6;
                                                            String[] split4 = i35.split(",", -1);
                                                            int length = split4.length;
                                                            int i36 = 0;
                                                            while (i36 < length) {
                                                                int i37 = i36;
                                                                String trim = split4[i36].trim();
                                                                trim.getClass();
                                                                switch (trim.hashCode()) {
                                                                    case 79491:
                                                                        i14 = length;
                                                                        if (trim.equals("PRE")) {
                                                                            c9 = 0;
                                                                            break;
                                                                        }
                                                                        c9 = 65535;
                                                                        break;
                                                                    case 2430593:
                                                                        i14 = length;
                                                                        if (trim.equals("ONCE")) {
                                                                            c9 = 1;
                                                                            break;
                                                                        }
                                                                        c9 = 65535;
                                                                        break;
                                                                    case 2461856:
                                                                        i14 = length;
                                                                        if (trim.equals("POST")) {
                                                                            c9 = 2;
                                                                            break;
                                                                        }
                                                                        c9 = 65535;
                                                                        break;
                                                                    default:
                                                                        i14 = length;
                                                                        c9 = 65535;
                                                                        break;
                                                                }
                                                                switch (c9) {
                                                                    case 0:
                                                                    case 1:
                                                                    case 2:
                                                                        arrayList18.add(trim);
                                                                        break;
                                                                }
                                                                i36 = i37 + 1;
                                                                length = i14;
                                                            }
                                                        } else {
                                                            str2 = str6;
                                                        }
                                                        treeMap = treeMap2;
                                                        double g11 = g(O5, f3400D, -1.0d);
                                                        long j47 = g11 >= 0.0d ? (long) (g11 * 1000000.0d) : -9223372036854775807L;
                                                        hashMap3 = hashMap5;
                                                        arrayList6 = arrayList13;
                                                        double g12 = g(O5, f3457w0, -1.0d);
                                                        long j48 = g12 >= 0.0d ? (long) (g12 * 1000000.0d) : -9223372036854775807L;
                                                        boolean f12 = f(O5, f3459x0);
                                                        long j49 = j48;
                                                        double g13 = g(O5, f3395A0, Double.MIN_VALUE);
                                                        long j50 = g13 != Double.MIN_VALUE ? (long) (g13 * 1000000.0d) : -9223372036854775807L;
                                                        double g14 = g(O5, f3397B0, -1.0d);
                                                        long j51 = g14 >= 0.0d ? (long) (g14 * 1000000.0d) : -9223372036854775807L;
                                                        ArrayList arrayList19 = new ArrayList();
                                                        arrayList5 = arrayList15;
                                                        str5 = str30;
                                                        String i38 = i(O5, f3399C0, null, hashMap4);
                                                        if (i38 != null) {
                                                            String str34 = AbstractC1527v.f17731a;
                                                            String[] split5 = i38.split(",", -1);
                                                            int length2 = split5.length;
                                                            int i39 = 0;
                                                            while (i39 < length2) {
                                                                int i40 = length2;
                                                                String trim2 = split5[i39].trim();
                                                                trim2.getClass();
                                                                int i41 = i39;
                                                                if (trim2.equals("IN") || trim2.equals("OUT")) {
                                                                    arrayList19.add(trim2);
                                                                }
                                                                i39 = i41 + 1;
                                                                length2 = i40;
                                                            }
                                                        }
                                                        ArrayList arrayList20 = new ArrayList();
                                                        String i42 = i(O5, f3401D0, null, hashMap4);
                                                        if (i42 != null) {
                                                            String str35 = AbstractC1527v.f17731a;
                                                            String[] split6 = i42.split(",", -1);
                                                            int length3 = split6.length;
                                                            int i43 = 0;
                                                            while (i43 < length3) {
                                                                int i44 = length3;
                                                                String trim3 = split6[i43].trim();
                                                                trim3.getClass();
                                                                String[] strArr = split6;
                                                                if (trim3.equals("JUMP") || trim3.equals("SKIP")) {
                                                                    arrayList20.add(trim3);
                                                                }
                                                                i43++;
                                                                split6 = strArr;
                                                                length3 = i44;
                                                            }
                                                        }
                                                        Boolean valueOf = i(O5, f3403E0, null, hashMap4) != null ? Boolean.valueOf(!r10.equals("NO")) : null;
                                                        String i45 = i(O5, f3405F0, null, hashMap4);
                                                        if (i45 != null) {
                                                            if (i45.equals("RANGE")) {
                                                                str8 = "RANGE";
                                                            } else {
                                                                str7 = str25;
                                                                if (i45.equals(str7)) {
                                                                    str8 = str7;
                                                                    str25 = str8;
                                                                }
                                                            }
                                                            str9 = str8;
                                                            i13 = i(O5, f3407G0, null, hashMap4);
                                                            if (i13 == null) {
                                                                if (i13.equals("PRIMARY")) {
                                                                    str11 = "PRIMARY";
                                                                } else {
                                                                    str10 = str24;
                                                                    if (i13.equals(str10)) {
                                                                        str11 = str10;
                                                                        str24 = str11;
                                                                    }
                                                                }
                                                                arrayList8 = new ArrayList();
                                                                str12 = str11;
                                                                String substring = O5.substring(17);
                                                                matcher = f3411I0.matcher(substring);
                                                                while (matcher.find()) {
                                                                    Matcher matcher3 = matcher;
                                                                    String group2 = matcher3.group();
                                                                    group2.getClass();
                                                                    switch (group2.hashCode()) {
                                                                        case -2136701954:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-SNAP=")) {
                                                                                c3 = 0;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case -1843050726:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-CONTENT-MAY-VARY=")) {
                                                                                c3 = 1;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case -148960310:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-PLAYOUT-LIMIT=")) {
                                                                                c3 = 2;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case -36345757:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-TIMELINE-STYLE=")) {
                                                                                c3 = 3;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 397239341:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-ASSET-LIST=")) {
                                                                                c3 = 4;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 850193465:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-TIMELINE-OCCUPIES=")) {
                                                                                c3 = 5;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 1472528844:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-RESTRICT=")) {
                                                                                c3 = 6;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 1748487807:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-RESUME-OFFSET=")) {
                                                                                c3 = 7;
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        case 1814205923:
                                                                            bool2 = valueOf;
                                                                            if (group2.equals("X-ASSET-URI=")) {
                                                                                c3 = '\b';
                                                                                break;
                                                                            }
                                                                            c3 = 65535;
                                                                            break;
                                                                        default:
                                                                            bool2 = valueOf;
                                                                            c3 = 65535;
                                                                            break;
                                                                    }
                                                                    switch (c3) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                        case 3:
                                                                        case 4:
                                                                        case 5:
                                                                        case 6:
                                                                        case 7:
                                                                        case '\b':
                                                                            arrayList12 = arrayList20;
                                                                            j17 = j51;
                                                                            break;
                                                                        default:
                                                                            arrayList12 = arrayList20;
                                                                            String j52 = v.j(1, 0, group2);
                                                                            String c11 = AbstractC1330t.c(j52, "=");
                                                                            int length4 = c11.length() + substring.indexOf(c11);
                                                                            j17 = j51;
                                                                            String substring2 = substring.substring(length4, (substring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                            if (substring2.startsWith("\"")) {
                                                                                dVar = new d(j52, 0, j(substring, Pattern.compile(j52 + "=\"((?:.|\f)+?)\""), hashMap4));
                                                                            } else if (substring2.equals("0x") || substring2.equals("0X")) {
                                                                                dVar = new d(j52, 1, j(substring, Pattern.compile(j52 + "=(0[xX][A-F0-9]+)"), hashMap4));
                                                                            } else {
                                                                                dVar = new d(j52, Double.parseDouble(j(substring, Pattern.compile(j52 + "=([\\d\\.]+)\\b"), Collections.EMPTY_MAP)));
                                                                            }
                                                                            arrayList8.add(dVar);
                                                                            break;
                                                                    }
                                                                    matcher = matcher3;
                                                                    valueOf = bool2;
                                                                    arrayList20 = arrayList12;
                                                                    j51 = j17;
                                                                }
                                                                arrayList9 = arrayList20;
                                                                j12 = j51;
                                                                bool = valueOf;
                                                                linkedHashMap = linkedHashMap3;
                                                                e eVar = linkedHashMap.containsKey(j46) ? (e) linkedHashMap.get(j46) : new e(j46);
                                                                if (parse == null) {
                                                                    eVar.getClass();
                                                                } else {
                                                                    Uri uri = eVar.f3304c;
                                                                    if (uri != null) {
                                                                        AbstractC1506a.b("Can't change assetUri from " + eVar.f3304c + " to " + parse, uri.equals(parse));
                                                                    }
                                                                    eVar.f3304c = parse;
                                                                }
                                                                if (parse2 != null) {
                                                                    Uri uri2 = eVar.f3305d;
                                                                    if (uri2 != null) {
                                                                        AbstractC1506a.b("Can't change assetListUri from " + eVar.f3305d + " to " + parse2, uri2.equals(parse2));
                                                                    }
                                                                    eVar.f3305d = parse2;
                                                                }
                                                                if (j11 != -9223372036854775807L) {
                                                                    long j53 = eVar.f3306e;
                                                                    if (j53 != -9223372036854775807L) {
                                                                        AbstractC1506a.b("Can't change startDateUnixUs from " + eVar.f3306e + " to " + j11, j53 == j11);
                                                                    }
                                                                    eVar.f3306e = j11;
                                                                }
                                                                j13 = M9;
                                                                if (j13 != -9223372036854775807L) {
                                                                    long j54 = eVar.f3307f;
                                                                    if (j54 != -9223372036854775807L) {
                                                                        AbstractC1506a.b("Can't change endDateUnixUs from " + eVar.f3307f + " to " + j13, j54 == j13);
                                                                    }
                                                                    eVar.f3307f = j13;
                                                                }
                                                                if (j47 != -9223372036854775807L) {
                                                                    long j55 = eVar.f3308g;
                                                                    if (j55 != -9223372036854775807L) {
                                                                        AbstractC1506a.b("Can't change durationUs from " + eVar.f3308g + " to " + j47, j55 == j47);
                                                                    }
                                                                    eVar.f3308g = j47;
                                                                }
                                                                if (j49 != -9223372036854775807L) {
                                                                    long j56 = eVar.f3309h;
                                                                    if (j56 != -9223372036854775807L) {
                                                                        boolean z14 = j56 == j49;
                                                                        StringBuilder sb = new StringBuilder("Can't change plannedDurationUs from ");
                                                                        sb.append(eVar.f3309h);
                                                                        sb.append(" to ");
                                                                        j16 = j49;
                                                                        sb.append(j16);
                                                                        AbstractC1506a.b(sb.toString(), z14);
                                                                    } else {
                                                                        j16 = j49;
                                                                    }
                                                                    eVar.f3309h = j16;
                                                                }
                                                                if (!arrayList18.isEmpty()) {
                                                                    if (!eVar.f3310i.isEmpty()) {
                                                                        boolean equals = eVar.f3310i.equals(arrayList18);
                                                                        StringBuilder sb2 = new StringBuilder("Can't change cue from ");
                                                                        ArrayList arrayList21 = eVar.f3310i;
                                                                        StringBuilder sb3 = new StringBuilder();
                                                                        Iterator it2 = arrayList21.iterator();
                                                                        if (it2.hasNext()) {
                                                                            while (true) {
                                                                                sb3.append((CharSequence) it2.next());
                                                                                if (it2.hasNext()) {
                                                                                    sb3.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb2.append(sb3.toString());
                                                                        sb2.append(" to ");
                                                                        StringBuilder sb4 = new StringBuilder();
                                                                        Iterator it3 = arrayList18.iterator();
                                                                        if (it3.hasNext()) {
                                                                            while (true) {
                                                                                sb4.append((CharSequence) it3.next());
                                                                                if (it3.hasNext()) {
                                                                                    sb4.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb2.append(sb4.toString());
                                                                        AbstractC1506a.b(sb2.toString(), equals);
                                                                    }
                                                                    eVar.f3310i = arrayList18;
                                                                }
                                                                if (f12) {
                                                                    eVar.f3311j = true;
                                                                }
                                                                if (j50 != -9223372036854775807L) {
                                                                    long j57 = eVar.f3312k;
                                                                    if (j57 != -9223372036854775807L) {
                                                                        boolean z15 = j57 == j50;
                                                                        StringBuilder sb5 = new StringBuilder("Can't change resumeOffsetUs from ");
                                                                        sb5.append(eVar.f3312k);
                                                                        sb5.append(" to ");
                                                                        j15 = j50;
                                                                        sb5.append(j15);
                                                                        AbstractC1506a.b(sb5.toString(), z15);
                                                                    } else {
                                                                        j15 = j50;
                                                                    }
                                                                    eVar.f3312k = j15;
                                                                }
                                                                if (j12 != -9223372036854775807L) {
                                                                    long j58 = eVar.l;
                                                                    if (j58 != -9223372036854775807L) {
                                                                        boolean z16 = j58 == j12;
                                                                        StringBuilder sb6 = new StringBuilder("Can't change playoutLimitUs from ");
                                                                        sb6.append(eVar.l);
                                                                        sb6.append(" to ");
                                                                        j14 = j12;
                                                                        sb6.append(j14);
                                                                        AbstractC1506a.b(sb6.toString(), z16);
                                                                    } else {
                                                                        j14 = j12;
                                                                    }
                                                                    eVar.l = j14;
                                                                }
                                                                if (!arrayList19.isEmpty()) {
                                                                    if (eVar.m.isEmpty()) {
                                                                        arrayList11 = arrayList19;
                                                                    } else {
                                                                        arrayList11 = arrayList19;
                                                                        boolean equals2 = eVar.m.equals(arrayList11);
                                                                        StringBuilder sb7 = new StringBuilder("Can't change snapTypes from ");
                                                                        ArrayList arrayList22 = eVar.m;
                                                                        StringBuilder sb8 = new StringBuilder();
                                                                        Iterator it4 = arrayList22.iterator();
                                                                        if (it4.hasNext()) {
                                                                            while (true) {
                                                                                sb8.append((CharSequence) it4.next());
                                                                                if (it4.hasNext()) {
                                                                                    sb8.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb7.append(sb8.toString());
                                                                        sb7.append(" to ");
                                                                        StringBuilder sb9 = new StringBuilder();
                                                                        Iterator it5 = arrayList11.iterator();
                                                                        if (it5.hasNext()) {
                                                                            while (true) {
                                                                                sb9.append((CharSequence) it5.next());
                                                                                if (it5.hasNext()) {
                                                                                    sb9.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb7.append(sb9.toString());
                                                                        AbstractC1506a.b(sb7.toString(), equals2);
                                                                    }
                                                                    eVar.m = arrayList11;
                                                                }
                                                                eVar.getClass();
                                                                if (!arrayList9.isEmpty()) {
                                                                    if (eVar.f3313n.isEmpty()) {
                                                                        arrayList10 = arrayList9;
                                                                    } else {
                                                                        arrayList10 = arrayList9;
                                                                        boolean equals3 = eVar.f3313n.equals(arrayList10);
                                                                        StringBuilder sb10 = new StringBuilder("Can't change restrictions from ");
                                                                        ArrayList arrayList23 = eVar.f3313n;
                                                                        StringBuilder sb11 = new StringBuilder();
                                                                        Iterator it6 = arrayList23.iterator();
                                                                        if (it6.hasNext()) {
                                                                            while (true) {
                                                                                sb11.append((CharSequence) it6.next());
                                                                                if (it6.hasNext()) {
                                                                                    sb11.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb10.append(sb11.toString());
                                                                        sb10.append(" to ");
                                                                        StringBuilder sb12 = new StringBuilder();
                                                                        Iterator it7 = arrayList10.iterator();
                                                                        if (it7.hasNext()) {
                                                                            while (true) {
                                                                                sb12.append((CharSequence) it7.next());
                                                                                if (it7.hasNext()) {
                                                                                    sb12.append((CharSequence) ", ");
                                                                                }
                                                                            }
                                                                        }
                                                                        sb10.append(sb12.toString());
                                                                        AbstractC1506a.b(sb10.toString(), equals3);
                                                                    }
                                                                    eVar.f3313n = arrayList10;
                                                                }
                                                                if (!arrayList8.isEmpty()) {
                                                                    for (int i46 = 0; i46 < arrayList8.size(); i46++) {
                                                                        d dVar2 = (d) arrayList8.get(i46);
                                                                        String str36 = dVar2.f3298a;
                                                                        HashMap hashMap6 = eVar.f3303b;
                                                                        d dVar3 = (d) hashMap6.get(str36);
                                                                        if (dVar3 != null) {
                                                                            boolean equals4 = dVar3.equals(dVar2);
                                                                            StringBuilder l = h.e.l("Can't change ", str36, " from ");
                                                                            l.append(dVar3.f3301d);
                                                                            l.append(StringUtils.SPACE);
                                                                            l.append(dVar3.f3300c);
                                                                            l.append(" to ");
                                                                            l.append(dVar2.f3301d);
                                                                            l.append(StringUtils.SPACE);
                                                                            l.append(dVar2.f3300c);
                                                                            AbstractC1506a.b(l.toString(), equals4);
                                                                        }
                                                                        hashMap6.put(str36, dVar2);
                                                                    }
                                                                }
                                                                if (bool != null) {
                                                                    Boolean bool3 = eVar.f3314o;
                                                                    if (bool3 != null) {
                                                                        AbstractC1506a.b("Can't change contentMayVary from " + eVar.f3314o + " to " + bool, bool3.equals(bool));
                                                                    }
                                                                    eVar.f3314o = bool;
                                                                }
                                                                if (str9 != null) {
                                                                    String str37 = eVar.f3315p;
                                                                    if (str37 != null) {
                                                                        AbstractC1506a.b("Can't change timelineOccupies from " + eVar.f3315p + " to " + str9, str37.equals(str9));
                                                                    }
                                                                    eVar.f3315p = str9;
                                                                }
                                                                if (str12 != null) {
                                                                    String str38 = eVar.f3316q;
                                                                    if (str38 != null) {
                                                                        AbstractC1506a.b("Can't change timelineStyle from " + eVar.f3316q + " to " + str12, str38.equals(str12));
                                                                    }
                                                                    eVar.f3316q = str12;
                                                                }
                                                                linkedHashMap.put(j46, eVar);
                                                            } else {
                                                                str10 = str24;
                                                            }
                                                            str24 = str10;
                                                            str11 = null;
                                                            arrayList8 = new ArrayList();
                                                            str12 = str11;
                                                            String substring3 = O5.substring(17);
                                                            matcher = f3411I0.matcher(substring3);
                                                            while (matcher.find()) {
                                                            }
                                                            arrayList9 = arrayList20;
                                                            j12 = j51;
                                                            bool = valueOf;
                                                            linkedHashMap = linkedHashMap3;
                                                            if (linkedHashMap.containsKey(j46)) {
                                                            }
                                                            if (parse == null) {
                                                            }
                                                            if (parse2 != null) {
                                                            }
                                                            if (j11 != -9223372036854775807L) {
                                                            }
                                                            j13 = M9;
                                                            if (j13 != -9223372036854775807L) {
                                                            }
                                                            if (j47 != -9223372036854775807L) {
                                                            }
                                                            if (j49 != -9223372036854775807L) {
                                                            }
                                                            if (!arrayList18.isEmpty()) {
                                                            }
                                                            if (f12) {
                                                            }
                                                            if (j50 != -9223372036854775807L) {
                                                            }
                                                            if (j12 != -9223372036854775807L) {
                                                            }
                                                            if (!arrayList19.isEmpty()) {
                                                            }
                                                            eVar.getClass();
                                                            if (!arrayList9.isEmpty()) {
                                                            }
                                                            if (!arrayList8.isEmpty()) {
                                                            }
                                                            if (bool != null) {
                                                            }
                                                            if (str9 != null) {
                                                            }
                                                            if (str12 != null) {
                                                            }
                                                            linkedHashMap.put(j46, eVar);
                                                        } else {
                                                            str7 = str25;
                                                        }
                                                        str25 = str7;
                                                        str8 = null;
                                                        str9 = str8;
                                                        i13 = i(O5, f3407G0, null, hashMap4);
                                                        if (i13 == null) {
                                                        }
                                                        str24 = str10;
                                                        str11 = null;
                                                        arrayList8 = new ArrayList();
                                                        str12 = str11;
                                                        String substring32 = O5.substring(17);
                                                        matcher = f3411I0.matcher(substring32);
                                                        while (matcher.find()) {
                                                        }
                                                        arrayList9 = arrayList20;
                                                        j12 = j51;
                                                        bool = valueOf;
                                                        linkedHashMap = linkedHashMap3;
                                                        if (linkedHashMap.containsKey(j46)) {
                                                        }
                                                        if (parse == null) {
                                                        }
                                                        if (parse2 != null) {
                                                        }
                                                        if (j11 != -9223372036854775807L) {
                                                        }
                                                        j13 = M9;
                                                        if (j13 != -9223372036854775807L) {
                                                        }
                                                        if (j47 != -9223372036854775807L) {
                                                        }
                                                        if (j49 != -9223372036854775807L) {
                                                        }
                                                        if (!arrayList18.isEmpty()) {
                                                        }
                                                        if (f12) {
                                                        }
                                                        if (j50 != -9223372036854775807L) {
                                                        }
                                                        if (j12 != -9223372036854775807L) {
                                                        }
                                                        if (!arrayList19.isEmpty()) {
                                                        }
                                                        eVar.getClass();
                                                        if (!arrayList9.isEmpty()) {
                                                        }
                                                        if (!arrayList8.isEmpty()) {
                                                        }
                                                        if (bool != null) {
                                                        }
                                                        if (str9 != null) {
                                                        }
                                                        if (str12 != null) {
                                                        }
                                                        linkedHashMap.put(j46, eVar);
                                                    } else {
                                                        iVar = iVar9;
                                                        str5 = str30;
                                                        str2 = str15;
                                                        hashMap3 = hashMap5;
                                                        arrayList6 = arrayList13;
                                                        arrayList7 = arrayList14;
                                                        arrayList5 = arrayList15;
                                                        treeMap = treeMap2;
                                                        linkedHashMap = linkedHashMap3;
                                                        if (!O5.startsWith("#")) {
                                                            String hexString3 = str17 == null ? null : str23 != null ? str23 : Long.toHexString(j23);
                                                            long j59 = j23 + 1;
                                                            String k2 = k(O5, hashMap4);
                                                            hashMap2 = hashMap3;
                                                            i iVar10 = (i) hashMap2.get(k2);
                                                            if (j28 == -1) {
                                                                iVar2 = iVar10;
                                                                j24 = 0;
                                                            } else {
                                                                if (z11 && iVar == null && iVar10 == null) {
                                                                    iVar10 = new i(k2, 0L, j24, null, null);
                                                                    hashMap2.put(k2, iVar10);
                                                                }
                                                                iVar2 = iVar10;
                                                            }
                                                            if (c1369l7 != null || treeMap.isEmpty()) {
                                                                str4 = str5;
                                                                i12 = 0;
                                                            } else {
                                                                i12 = 0;
                                                                C1368k[] c1368kArr3 = (C1368k[]) treeMap.values().toArray(new C1368k[0]);
                                                                str4 = str5;
                                                                C1369l c1369l10 = new C1369l(str4, true, c1368kArr3);
                                                                if (c1369l6 == null) {
                                                                    c1369l = b(str4, c1368kArr3);
                                                                    c1369l7 = c1369l10;
                                                                    iVar3 = iVar2;
                                                                    int i47 = i17;
                                                                    String str39 = str17;
                                                                    long j60 = j28;
                                                                    long j61 = j24;
                                                                    long j62 = j25;
                                                                    long j63 = j26;
                                                                    C1369l c1369l11 = c1369l7;
                                                                    i iVar11 = new i(k2, iVar == null ? iVar : iVar3, str16, j63, i47, j62, c1369l11, str39, hexString3, j61, j60, i19, arrayList7);
                                                                    i17 = i47;
                                                                    arrayList3 = arrayList6;
                                                                    arrayList3.add(iVar11);
                                                                    j21 = j62 + j63;
                                                                    arrayList4 = new ArrayList();
                                                                    j24 = j28 == -1 ? j61 + j60 : j61;
                                                                    j23 = j59;
                                                                    linkedHashMap2 = linkedHashMap;
                                                                    c1369l6 = c1369l;
                                                                    i16 = i12;
                                                                    i19 = i16;
                                                                    j25 = j21;
                                                                    c1369l7 = c1369l11;
                                                                    str17 = str39;
                                                                    j28 = -1;
                                                                    j26 = 0;
                                                                    iVar4 = iVar;
                                                                    kVar2 = kVar3;
                                                                    arrayList16 = arrayList2;
                                                                    str18 = str23;
                                                                    gVar2 = gVar3;
                                                                    str13 = str24;
                                                                    str15 = str2;
                                                                    str16 = str15;
                                                                    treeMap2 = treeMap;
                                                                    arrayList15 = arrayList5;
                                                                    oVar2 = oVar;
                                                                    lVar2 = lVar;
                                                                    arrayList14 = arrayList4;
                                                                    str19 = str4;
                                                                    arrayList13 = arrayList3;
                                                                    hashMap5 = hashMap2;
                                                                    str14 = str25;
                                                                } else {
                                                                    c1369l7 = c1369l10;
                                                                }
                                                            }
                                                            iVar3 = iVar2;
                                                            c1369l = c1369l6;
                                                            int i472 = i17;
                                                            String str392 = str17;
                                                            long j602 = j28;
                                                            long j612 = j24;
                                                            long j622 = j25;
                                                            long j632 = j26;
                                                            C1369l c1369l112 = c1369l7;
                                                            i iVar112 = new i(k2, iVar == null ? iVar : iVar3, str16, j632, i472, j622, c1369l112, str392, hexString3, j612, j602, i19, arrayList7);
                                                            i17 = i472;
                                                            arrayList3 = arrayList6;
                                                            arrayList3.add(iVar112);
                                                            j21 = j622 + j632;
                                                            arrayList4 = new ArrayList();
                                                            if (j28 == -1) {
                                                            }
                                                            j23 = j59;
                                                            linkedHashMap2 = linkedHashMap;
                                                            c1369l6 = c1369l;
                                                            i16 = i12;
                                                            i19 = i16;
                                                            j25 = j21;
                                                            c1369l7 = c1369l112;
                                                            str17 = str392;
                                                            j28 = -1;
                                                            j26 = 0;
                                                            iVar4 = iVar;
                                                            kVar2 = kVar3;
                                                            arrayList16 = arrayList2;
                                                            str18 = str23;
                                                            gVar2 = gVar3;
                                                            str13 = str24;
                                                            str15 = str2;
                                                            str16 = str15;
                                                            treeMap2 = treeMap;
                                                            arrayList15 = arrayList5;
                                                            oVar2 = oVar;
                                                            lVar2 = lVar;
                                                            arrayList14 = arrayList4;
                                                            str19 = str4;
                                                            arrayList13 = arrayList3;
                                                            hashMap5 = hashMap2;
                                                            str14 = str25;
                                                        }
                                                    }
                                                    str3 = str17;
                                                    arrayList4 = arrayList7;
                                                    j9 = j28;
                                                    j10 = j25;
                                                    i10 = i19;
                                                    hashMap2 = hashMap3;
                                                    arrayList3 = arrayList6;
                                                    str4 = str5;
                                                    i9 = 0;
                                                }
                                                str13 = str24;
                                                str14 = str25;
                                                i16 = 0;
                                                oVar2 = oVar;
                                            }
                                            str2 = str15;
                                            hashMap2 = hashMap5;
                                            arrayList3 = arrayList13;
                                            arrayList4 = arrayList14;
                                            arrayList5 = arrayList15;
                                            treeMap = treeMap2;
                                            i9 = i16;
                                            iVar = iVar4;
                                            str3 = str17;
                                            j9 = j28;
                                            j10 = j25;
                                            i10 = i19;
                                            str4 = str30;
                                            linkedHashMap = linkedHashMap3;
                                        }
                                        oVar2 = oVar;
                                        lVar2 = lVar;
                                        str19 = str30;
                                    }
                                }
                                oVar2 = oVar;
                                lVar2 = lVar;
                                linkedHashMap2 = linkedHashMap;
                                i16 = i9;
                                j25 = j10;
                                str17 = str3;
                                j28 = j9;
                                i19 = i10;
                                iVar4 = iVar;
                                kVar2 = kVar3;
                                arrayList16 = arrayList2;
                                str18 = str23;
                                gVar2 = gVar3;
                                str13 = str24;
                                str15 = str2;
                                treeMap2 = treeMap;
                                arrayList15 = arrayList5;
                                arrayList14 = arrayList4;
                                str19 = str4;
                                arrayList13 = arrayList3;
                                hashMap5 = hashMap2;
                                str14 = str25;
                            }
                            linkedHashMap2 = linkedHashMap3;
                            kVar2 = kVar3;
                            arrayList16 = arrayList2;
                            str18 = str23;
                            gVar2 = gVar3;
                            str13 = str24;
                            str14 = str25;
                        }
                    }
                }
                kVar2 = kVar3;
                arrayList16 = arrayList2;
            }
        }
        String str40 = str13;
        String str41 = str14;
        g gVar5 = gVar2;
        ArrayList arrayList24 = arrayList13;
        ArrayList arrayList25 = arrayList14;
        ArrayList arrayList26 = arrayList15;
        ArrayList arrayList27 = arrayList16;
        LinkedHashMap linkedHashMap4 = linkedHashMap2;
        k kVar4 = kVar2;
        HashMap hashMap7 = new HashMap();
        int i48 = i16;
        while (i48 < arrayList26.size()) {
            ArrayList arrayList28 = arrayList26;
            h hVar = (h) arrayList28.get(i48);
            long j64 = hVar.f3335b;
            if (j64 == -1) {
                j64 = (j22 + arrayList24.size()) - (arrayList25.isEmpty() ? 1L : 0L);
            }
            int i49 = hVar.f3336c;
            if (i49 == -1 && j29 != -9223372036854775807L) {
                i49 = (arrayList25.isEmpty() ? ((i) AbstractC1484t.j(arrayList24)).f3338z : arrayList25).size() - 1;
            }
            Uri uri3 = hVar.f3334a;
            hashMap7.put(uri3, new h(i49, j64, uri3));
            i48++;
            arrayList26 = arrayList28;
        }
        if (gVar5 != null) {
            arrayList25.add(gVar5);
        }
        ArrayList arrayList29 = new ArrayList();
        Iterator it8 = linkedHashMap4.values().iterator();
        while (it8.hasNext()) {
            e eVar2 = (e) it8.next();
            Uri uri4 = eVar2.f3305d;
            if ((uri4 == null && eVar2.f3304c != null) || (uri4 != null && eVar2.f3304c == null)) {
                long j65 = eVar2.f3306e;
                if (j65 != -9223372036854775807L) {
                    Uri uri5 = eVar2.f3304c;
                    long j66 = eVar2.f3307f;
                    long j67 = eVar2.f3308g;
                    long j68 = eVar2.f3309h;
                    ArrayList arrayList30 = eVar2.f3310i;
                    boolean z17 = eVar2.f3311j;
                    it = it8;
                    arrayList = arrayList24;
                    long j69 = eVar2.f3312k;
                    long j70 = eVar2.l;
                    hashMap = hashMap7;
                    ArrayList arrayList31 = eVar2.m;
                    ArrayList arrayList32 = eVar2.f3313n;
                    ArrayList arrayList33 = new ArrayList(eVar2.f3303b.values());
                    Boolean bool4 = eVar2.f3314o;
                    boolean z18 = bool4 == null || bool4.booleanValue();
                    String str42 = eVar2.f3315p;
                    String str43 = str42 != null ? str42 : str41;
                    String str44 = eVar2.f3316q;
                    fVar = new f(eVar2.f3302a, uri5, uri4, j65, j66, j67, j68, arrayList30, z17, j69, j70, arrayList31, arrayList32, arrayList33, z18, str43, str44 != null ? str44 : str40);
                    if (fVar == null) {
                        arrayList29.add(fVar);
                    }
                    it8 = it;
                    arrayList24 = arrayList;
                    hashMap7 = hashMap;
                }
            }
            hashMap = hashMap7;
            it = it8;
            arrayList = arrayList24;
            fVar = null;
            if (fVar == null) {
            }
            it8 = it;
            arrayList24 = arrayList;
            hashMap7 = hashMap;
        }
        return new l(i18, str, arrayList27, j19, z13, j30, z12, i21, j22, i20, j20, j29, z9, z10, j30 != 0, c1369l6, arrayList24, arrayList25, kVar4, hashMap7, arrayList29);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x022b, code lost:
    
        if (r0 > 0) goto L99;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0259  */
    /* JADX WARN: Type inference failed for: r38v3 */
    /* JADX WARN: Type inference failed for: r38v5 */
    /* JADX WARN: Type inference failed for: r38v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o e(s3.k kVar, String str) {
        int i9;
        String str2;
        char c3;
        ArrayList arrayList;
        n nVar;
        String str3;
        ArrayList arrayList2;
        int parseInt;
        String str4;
        n nVar2;
        String str5;
        n nVar3;
        HashMap hashMap;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i10;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i11;
        String str6;
        String str7;
        String u6;
        String i12;
        int i13;
        int i14;
        Uri y8;
        ArrayList arrayList9;
        String[] W7;
        String sb;
        String str8 = str;
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            boolean K8 = kVar.K();
            Pattern pattern = f3428a0;
            Pattern pattern2 = f3436f0;
            String str9 = ",";
            if (!K8) {
                ArrayList arrayList18 = arrayList11;
                ArrayList arrayList19 = arrayList12;
                ArrayList arrayList20 = arrayList13;
                boolean z10 = z8;
                ArrayList arrayList21 = arrayList15;
                ArrayList arrayList22 = arrayList16;
                ArrayList arrayList23 = arrayList17;
                ArrayList arrayList24 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i15 = 0;
                HashMap hashMap4 = hashMap2;
                while (i15 < arrayList10.size()) {
                    n nVar4 = (n) arrayList10.get(i15);
                    if (hashSet.add(nVar4.f3376a)) {
                        C1372o c1372o = nVar4.f3377b;
                        AbstractC1506a.i(c1372o.l == null);
                        ArrayList arrayList25 = (ArrayList) hashMap4.get(nVar4.f3376a);
                        arrayList25.getClass();
                        hashMap = hashMap4;
                        C1340C c1340c = new C1340C(new I0.t(null, arrayList25, null));
                        C1371n a2 = c1372o.a();
                        a2.f16930k = c1340c;
                        arrayList24.add(new n(nVar4.f3376a, new C1372o(a2), nVar4.f3378c, nVar4.f3379d, nVar4.f3380e, nVar4.f3381f));
                    } else {
                        hashMap = hashMap4;
                    }
                    i15++;
                    hashMap4 = hashMap;
                }
                int i16 = 0;
                C1372o c1372o2 = null;
                List list = null;
                while (i16 < arrayList21.size()) {
                    ArrayList arrayList26 = arrayList21;
                    String str10 = (String) arrayList26.get(i16);
                    String j9 = j(str10, f3437g0, hashMap3);
                    String j10 = j(str10, pattern2, hashMap3);
                    C1371n c1371n = new C1371n();
                    Pattern pattern3 = pattern2;
                    c1371n.f16920a = AbstractC1330t.d(j9, TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER, j10);
                    c1371n.f16921b = j10;
                    c1371n.l = AbstractC1341D.n("application/x-mpegURL");
                    boolean f9 = f(str10, f3441k0);
                    ?? r38 = f9;
                    if (f(str10, f3442l0)) {
                        r38 = (f9 ? 1 : 0) | 2;
                    }
                    c1371n.f16924e = f(str10, f3440j0) ? r38 | 4 : r38;
                    ArrayList arrayList27 = arrayList24;
                    String i17 = i(str10, f3438h0, null, hashMap3);
                    if (TextUtils.isEmpty(i17)) {
                        str2 = str9;
                        i9 = 0;
                    } else {
                        String str11 = AbstractC1527v.f17731a;
                        String[] split = i17.split(str9, -1);
                        i9 = AbstractC1527v.l(split, "public.accessibility.describes-video") ? 512 : 0;
                        str2 = str9;
                        if (AbstractC1527v.l(split, "public.accessibility.transcribes-spoken-dialog")) {
                            i9 |= 4096;
                        }
                        if (AbstractC1527v.l(split, "public.accessibility.describes-music-and-sound")) {
                            i9 |= 1024;
                        }
                        if (AbstractC1527v.l(split, "public.easy-to-read")) {
                            i9 |= 8192;
                        }
                    }
                    c1371n.f16925f = i9;
                    c1371n.f16923d = i(str10, f3434e0, null, hashMap3);
                    String i18 = i(str10, pattern, null, hashMap3);
                    Uri y9 = i18 == null ? null : AbstractC1506a.y(str8, i18);
                    C1340C c1340c2 = new C1340C(new I0.t(j9, Collections.EMPTY_LIST, j10));
                    String j11 = j(str10, f3431c0, hashMap3);
                    switch (j11.hashCode()) {
                        case -959297733:
                            if (j11.equals("SUBTITLES")) {
                                c3 = 0;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case -333210994:
                            if (j11.equals("CLOSED-CAPTIONS")) {
                                c3 = 1;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 62628790:
                            if (j11.equals("AUDIO")) {
                                c3 = 2;
                                break;
                            }
                            c3 = 65535;
                            break;
                        case 81665115:
                            if (j11.equals("VIDEO")) {
                                c3 = 3;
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
                            int i19 = 0;
                            while (true) {
                                if (i19 < arrayList10.size()) {
                                    nVar = (n) arrayList10.get(i19);
                                    if (!j9.equals(nVar.f3380e)) {
                                        i19++;
                                    }
                                } else {
                                    nVar = null;
                                }
                            }
                            if (nVar != null) {
                                String u9 = AbstractC1527v.u(3, nVar.f3377b.f16969k);
                                c1371n.f16929j = u9;
                                str3 = AbstractC1341D.d(u9);
                            } else {
                                str3 = null;
                            }
                            if (str3 == null) {
                                str3 = "text/vtt";
                            }
                            c1371n.m = AbstractC1341D.n(str3);
                            c1371n.f16930k = c1340c2;
                            if (y9 == null) {
                                arrayList = arrayList20;
                                AbstractC1506a.A("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            } else {
                                m mVar = new m(y9, new C1372o(c1371n), j10);
                                arrayList = arrayList20;
                                arrayList.add(mVar);
                                break;
                            }
                        case 1:
                            arrayList2 = arrayList19;
                            String j12 = j(str10, f3439i0, hashMap3);
                            if (j12.startsWith("CC")) {
                                parseInt = Integer.parseInt(j12.substring(2));
                                str4 = "application/cea-608";
                            } else {
                                parseInt = Integer.parseInt(j12.substring(7));
                                str4 = "application/cea-708";
                            }
                            if (list == null) {
                                list = new ArrayList();
                            }
                            c1371n.m = AbstractC1341D.n(str4);
                            c1371n.f16915J = parseInt;
                            list.add(new C1372o(c1371n));
                            arrayList19 = arrayList2;
                            arrayList = arrayList20;
                            break;
                        case 2:
                            int i20 = 0;
                            while (true) {
                                if (i20 < arrayList10.size()) {
                                    nVar2 = (n) arrayList10.get(i20);
                                    int i21 = i20;
                                    if (!j9.equals(nVar2.f3379d)) {
                                        i20 = i21 + 1;
                                    }
                                } else {
                                    nVar2 = null;
                                }
                            }
                            if (nVar2 != null) {
                                String u10 = AbstractC1527v.u(1, nVar2.f3377b.f16969k);
                                c1371n.f16929j = u10;
                                str5 = AbstractC1341D.d(u10);
                            } else {
                                str5 = null;
                            }
                            n nVar5 = nVar2;
                            String i22 = i(str10, f3454v, null, hashMap3);
                            if (i22 != null) {
                                String str12 = AbstractC1527v.f17731a;
                                c1371n.f16910E = Integer.parseInt(i22.split("/", 2)[0]);
                                if ("audio/eac3".equals(str5) && i22.endsWith("/JOC")) {
                                    c1371n.f16929j = "ec+3";
                                    str5 = "audio/eac3-joc";
                                }
                            }
                            c1371n.m = AbstractC1341D.n(str5);
                            if (y9 != null) {
                                c1371n.f16930k = c1340c2;
                                arrayList19.add(new m(y9, new C1372o(c1371n), j10));
                            } else {
                                arrayList2 = arrayList19;
                                if (nVar5 != null) {
                                    c1372o2 = new C1372o(c1371n);
                                    arrayList19 = arrayList2;
                                } else {
                                    arrayList19 = arrayList2;
                                }
                            }
                            arrayList = arrayList20;
                            break;
                        case 3:
                            int i23 = 0;
                            while (true) {
                                if (i23 < arrayList10.size()) {
                                    nVar3 = (n) arrayList10.get(i23);
                                    if (!j9.equals(nVar3.f3378c)) {
                                        i23++;
                                    }
                                } else {
                                    nVar3 = null;
                                }
                            }
                            if (nVar3 != null) {
                                C1372o c1372o3 = nVar3.f3377b;
                                String u11 = AbstractC1527v.u(2, c1372o3.f16969k);
                                c1371n.f16929j = u11;
                                c1371n.m = AbstractC1341D.n(AbstractC1341D.d(u11));
                                c1371n.f16937t = c1372o3.f16977u;
                                c1371n.f16938u = c1372o3.f16978v;
                                c1371n.f16941x = c1372o3.f16981y;
                            }
                            if (y9 != null) {
                                c1371n.f16930k = c1340c2;
                                arrayList18.add(new m(y9, new C1372o(c1371n), j10));
                            }
                            arrayList = arrayList20;
                            break;
                        default:
                            arrayList = arrayList20;
                            break;
                    }
                    i16++;
                    arrayList24 = arrayList27;
                    str8 = str;
                    arrayList20 = arrayList;
                    arrayList21 = arrayList26;
                    pattern2 = pattern3;
                    str9 = str2;
                }
                ArrayList arrayList28 = arrayList24;
                ArrayList arrayList29 = arrayList20;
                if (z9) {
                    list = Collections.EMPTY_LIST;
                }
                return new o(str, arrayList23, arrayList28, arrayList18, arrayList19, arrayList29, arrayList14, c1372o2, list, z10, hashMap3, arrayList22);
            }
            String O5 = kVar.O();
            boolean z11 = z8;
            if (O5.startsWith("#EXT")) {
                arrayList17.add(O5);
            }
            boolean startsWith = O5.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            if (O5.startsWith("#EXT-X-DEFINE")) {
                hashMap3.put(j(O5, pattern2, hashMap3), j(O5, f3446p0, hashMap3));
            } else if (O5.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                arrayList7 = arrayList11;
                arrayList6 = arrayList12;
                arrayList5 = arrayList13;
                arrayList8 = arrayList15;
                arrayList3 = arrayList16;
                arrayList4 = arrayList17;
                z8 = true;
                arrayList16 = arrayList3;
                arrayList17 = arrayList4;
                arrayList13 = arrayList5;
                arrayList12 = arrayList6;
                arrayList11 = arrayList7;
                arrayList15 = arrayList8;
            } else if (O5.startsWith("#EXT-X-MEDIA")) {
                arrayList15.add(O5);
            } else if (O5.startsWith("#EXT-X-SESSION-KEY")) {
                C1368k c9 = c(O5, i(O5, f3426Y, "identity", hashMap3), hashMap3);
                if (c9 != null) {
                    String j13 = j(O5, f3425X, hashMap3);
                    arrayList16.add(new C1369l(("SAMPLE-AES-CENC".equals(j13) || "SAMPLE-AES-CTR".equals(j13)) ? "cenc" : "cbcs", true, c9));
                }
            } else if (O5.startsWith("#EXT-X-STREAM-INF") || startsWith) {
                z9 |= O5.contains("CLOSED-CAPTIONS=NONE");
                int i24 = startsWith ? 16384 : 0;
                arrayList3 = arrayList16;
                int parseInt2 = Integer.parseInt(j(O5, f3452u, Collections.EMPTY_MAP));
                Matcher matcher = f3430c.matcher(O5);
                if (matcher.find()) {
                    arrayList4 = arrayList17;
                    String group = matcher.group(1);
                    group.getClass();
                    i10 = Integer.parseInt(group);
                } else {
                    arrayList4 = arrayList17;
                    i10 = -1;
                }
                arrayList5 = arrayList13;
                String i25 = i(O5, f3456w, null, hashMap3);
                arrayList6 = arrayList12;
                String i26 = i(O5, f3458x, null, hashMap3);
                arrayList7 = arrayList11;
                String i27 = i(O5, f3460y, null, hashMap3);
                if (i27 != null) {
                    String str13 = AbstractC1527v.f17731a;
                    String[] split2 = i27.split(",", 2)[0].split("/", -1);
                    str6 = split2[0];
                    if (split2.length > 1) {
                        str7 = split2[1];
                        arrayList8 = arrayList15;
                        i11 = 2;
                        u6 = AbstractC1527v.u(i11, i26);
                        if (AbstractC1341D.j(u6, str6) && (str6 == null || (i25 != null && str7 != null && ((!i25.equals("PQ") || str7.equals("db1p")) && ((!i25.equals("SDR") || str7.equals("db2g")) && (!i25.equals("HLG") || str7.startsWith("db4"))))))) {
                            if (str6 == null) {
                                str6 = u6;
                            }
                            W7 = AbstractC1527v.W(i26);
                            if (W7.length != 0) {
                                StringBuilder sb2 = new StringBuilder();
                                int length = W7.length;
                                int i28 = 0;
                                while (i28 < length) {
                                    String str14 = W7[i28];
                                    String[] strArr = W7;
                                    int i29 = length;
                                    if (2 != AbstractC1341D.h(AbstractC1341D.d(str14))) {
                                        if (sb2.length() > 0) {
                                            sb2.append(",");
                                        }
                                        sb2.append(str14);
                                    }
                                    i28++;
                                    length = i29;
                                    W7 = strArr;
                                }
                                if (sb2.length() > 0) {
                                    sb = sb2.toString();
                                    i26 = sb != null ? AbstractC1330t.d(str6, ",", sb) : str6;
                                }
                            }
                            sb = null;
                            if (sb != null) {
                            }
                        }
                        i12 = i(O5, f3462z, null, hashMap3);
                        if (i12 != null) {
                            String[] split3 = i12.split("x", -1);
                            i14 = Integer.parseInt(split3[0]);
                            i13 = Integer.parseInt(split3[1]);
                            if (i14 > 0) {
                            }
                        }
                        i13 = -1;
                        i14 = -1;
                        String i30 = i(O5, f3394A, null, hashMap3);
                        float parseFloat = i30 == null ? Float.parseFloat(i30) : -1.0f;
                        String i31 = i(O5, f3432d, null, hashMap3);
                        String i32 = i(O5, f3433e, null, hashMap3);
                        String i33 = i(O5, f3435f, null, hashMap3);
                        String i34 = i(O5, f3450t, null, hashMap3);
                        if (!startsWith) {
                            y8 = AbstractC1506a.y(str8, j(O5, pattern, hashMap3));
                        } else {
                            if (!kVar.K()) {
                                throw C1342E.b("#EXT-X-STREAM-INF must be followed by another line", null);
                            }
                            y8 = AbstractC1506a.y(str8, k(kVar.O(), hashMap3));
                        }
                        Uri uri = y8;
                        C1371n c1371n2 = new C1371n();
                        c1371n2.f16920a = Integer.toString(arrayList10.size());
                        c1371n2.l = AbstractC1341D.n("application/x-mpegURL");
                        c1371n2.f16929j = i26;
                        c1371n2.f16927h = i10;
                        c1371n2.f16928i = parseInt2;
                        c1371n2.f16937t = i14;
                        c1371n2.f16938u = i13;
                        c1371n2.f16941x = parseFloat;
                        c1371n2.f16925f = i24;
                        arrayList10.add(new n(uri, new C1372o(c1371n2), i31, i32, i33, i34));
                        arrayList9 = (ArrayList) hashMap2.get(uri);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            hashMap2.put(uri, arrayList9);
                        }
                        arrayList9.add(new I0.s(i10, parseInt2, i31, i32, i33, i34));
                        z8 = z11;
                        arrayList16 = arrayList3;
                        arrayList17 = arrayList4;
                        arrayList13 = arrayList5;
                        arrayList12 = arrayList6;
                        arrayList11 = arrayList7;
                        arrayList15 = arrayList8;
                    } else {
                        arrayList8 = arrayList15;
                        i11 = 2;
                    }
                } else {
                    arrayList8 = arrayList15;
                    i11 = 2;
                    str6 = null;
                }
                str7 = null;
                u6 = AbstractC1527v.u(i11, i26);
                if (AbstractC1341D.j(u6, str6)) {
                    if (str6 == null) {
                    }
                    W7 = AbstractC1527v.W(i26);
                    if (W7.length != 0) {
                    }
                    sb = null;
                    if (sb != null) {
                    }
                }
                i12 = i(O5, f3462z, null, hashMap3);
                if (i12 != null) {
                }
                i13 = -1;
                i14 = -1;
                String i302 = i(O5, f3394A, null, hashMap3);
                if (i302 == null) {
                }
                String i312 = i(O5, f3432d, null, hashMap3);
                String i322 = i(O5, f3433e, null, hashMap3);
                String i332 = i(O5, f3435f, null, hashMap3);
                String i342 = i(O5, f3450t, null, hashMap3);
                if (!startsWith) {
                }
                Uri uri2 = y8;
                C1371n c1371n22 = new C1371n();
                c1371n22.f16920a = Integer.toString(arrayList10.size());
                c1371n22.l = AbstractC1341D.n("application/x-mpegURL");
                c1371n22.f16929j = i26;
                c1371n22.f16927h = i10;
                c1371n22.f16928i = parseInt2;
                c1371n22.f16937t = i14;
                c1371n22.f16938u = i13;
                c1371n22.f16941x = parseFloat;
                c1371n22.f16925f = i24;
                arrayList10.add(new n(uri2, new C1372o(c1371n22), i312, i322, i332, i342));
                arrayList9 = (ArrayList) hashMap2.get(uri2);
                if (arrayList9 == null) {
                }
                arrayList9.add(new I0.s(i10, parseInt2, i312, i322, i332, i342));
                z8 = z11;
                arrayList16 = arrayList3;
                arrayList17 = arrayList4;
                arrayList13 = arrayList5;
                arrayList12 = arrayList6;
                arrayList11 = arrayList7;
                arrayList15 = arrayList8;
            }
            arrayList7 = arrayList11;
            arrayList6 = arrayList12;
            arrayList5 = arrayList13;
            arrayList8 = arrayList15;
            arrayList3 = arrayList16;
            arrayList4 = arrayList17;
            z8 = z11;
            arrayList16 = arrayList3;
            arrayList17 = arrayList4;
            arrayList13 = arrayList5;
            arrayList12 = arrayList6;
            arrayList11 = arrayList7;
            arrayList15 = arrayList8;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern, double d4) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return d4;
        }
        String group = matcher.group(1);
        group.getClass();
        return Double.parseDouble(group);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String group = matcher.group(1);
        group.getClass();
        return Long.parseLong(group);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : k(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) {
        String i9 = i(str, pattern, null, map);
        if (i9 != null) {
            return i9;
        }
        throw C1342E.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String k(String str, Map map) {
        Matcher matcher = f3409H0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String group = matcher.group(1);
            if (map.containsKey(group)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(group)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069 A[Catch: all -> 0x0096, LOOP:0: B:13:0x0069->B:38:0x0069, LOOP_START, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff A[Catch: all -> 0x0096, TRY_ENTER, TryCatch #0 {all -> 0x0096, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:13:0x0069, B:15:0x006f, B:18:0x007a, B:53:0x0082, B:20:0x0098, B:22:0x00a0, B:24:0x00a8, B:26:0x00b0, B:28:0x00b8, B:30:0x00c0, B:32:0x00c8, B:34:0x00d0, B:36:0x00d9, B:41:0x00dd, B:62:0x00ff, B:63:0x0105, B:67:0x0030, B:69:0x0036, B:74:0x003f, B:76:0x0048, B:81:0x0051, B:83:0x0057, B:85:0x005d, B:87:0x0062), top: B:2:0x000f }] */
    @Override // W0.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object D(Uri uri, A0.j jVar) {
        String trim;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jVar));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int read = bufferedReader.read();
            boolean z8 = false;
            if (read == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    read = bufferedReader.read();
                }
                if (z8) {
                    throw C1342E.b("Input does not start with the #EXTM3U header.", null);
                }
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        AbstractC1527v.g(bufferedReader);
                        throw C1342E.b("Failed to parse the playlist, could not identify any tags.", null);
                    }
                    trim = readLine.trim();
                    if (!trim.isEmpty()) {
                        if (!trim.startsWith("#EXT-X-STREAM-INF")) {
                            if (trim.startsWith("#EXT-X-TARGETDURATION") || trim.startsWith("#EXT-X-MEDIA-SEQUENCE") || trim.startsWith("#EXTINF") || trim.startsWith("#EXT-X-KEY") || trim.startsWith("#EXT-X-BYTERANGE") || trim.equals("#EXT-X-DISCONTINUITY") || trim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || trim.equals("#EXT-X-ENDLIST")) {
                                break;
                            }
                            arrayDeque.add(trim);
                        } else {
                            arrayDeque.add(trim);
                            return e(new s3.k(arrayDeque, bufferedReader), uri.toString());
                        }
                    }
                }
                arrayDeque.add(trim);
                return d(this.f3464a, this.f3465b, new s3.k(arrayDeque, bufferedReader), uri.toString());
            }
            while (read != -1 && Character.isWhitespace(read)) {
                read = bufferedReader.read();
            }
            int i9 = 0;
            while (true) {
                if (i9 >= 7) {
                    while (read != -1 && Character.isWhitespace(read) && !AbstractC1527v.I(read)) {
                        read = bufferedReader.read();
                    }
                    z8 = AbstractC1527v.I(read);
                } else {
                    if (read != "#EXTM3U".charAt(i9)) {
                        break;
                    }
                    read = bufferedReader.read();
                    i9++;
                }
            }
            if (z8) {
            }
        } finally {
            AbstractC1527v.g(bufferedReader);
        }
    }
}
