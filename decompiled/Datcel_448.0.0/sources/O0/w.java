package O0;

import a1.AbstractC0350b;
import a1.C0349a;
import a1.K;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.metadata.HttpHeaders;
import org.apache.tika.utils.StringUtils;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1364g;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;
import x4.i0;
import x4.n0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final l f4956a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f4957b;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x06f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w(o oVar, C0192c c0192c, Uri uri) {
        String str;
        char c3;
        String str2;
        C0191b c0191b;
        int i9;
        AbstractC1456Q abstractC1456Q;
        Object obj;
        int i10;
        n0 f9;
        char c9;
        int i11;
        boolean z8;
        boolean z9;
        boolean z10;
        Uri parse;
        AbstractC1456Q abstractC1456Q2 = c0192c.f4839i;
        AbstractC1506a.b("missing attribute control", abstractC1456Q2.containsKey("control"));
        C1371n c1371n = new C1371n();
        int i12 = c0192c.f4835e;
        if (i12 > 0) {
            c1371n.f16927h = i12;
        }
        C0191b c0191b2 = c0192c.f4840j;
        String str3 = c0191b2.f4828b;
        String w9 = s8.k.w(str3);
        w9.getClass();
        switch (w9.hashCode()) {
            case -1922091719:
                str = "audio/3gpp";
                if (w9.equals("MPEG4-GENERIC")) {
                    c3 = 0;
                    break;
                }
                c3 = 65535;
                break;
            case 2412:
                str = "audio/3gpp";
                if (w9.equals("L8")) {
                    c3 = 1;
                    break;
                }
                c3 = 65535;
                break;
            case 64593:
                str = "audio/3gpp";
                if (w9.equals("AC3")) {
                    c3 = 2;
                    break;
                }
                c3 = 65535;
                break;
            case 64934:
                str = "audio/3gpp";
                if (w9.equals("AMR")) {
                    c3 = 3;
                    break;
                }
                c3 = 65535;
                break;
            case 74609:
                str = "audio/3gpp";
                if (w9.equals("L16")) {
                    c3 = 4;
                    break;
                }
                c3 = 65535;
                break;
            case 85182:
                str = "audio/3gpp";
                if (w9.equals("VP8")) {
                    c3 = 5;
                    break;
                }
                c3 = 65535;
                break;
            case 85183:
                str = "audio/3gpp";
                if (w9.equals("VP9")) {
                    c3 = 6;
                    break;
                }
                c3 = 65535;
                break;
            case 2194728:
                str = "audio/3gpp";
                if (w9.equals("H264")) {
                    c3 = 7;
                    break;
                }
                c3 = 65535;
                break;
            case 2194729:
                str = "audio/3gpp";
                if (w9.equals("H265")) {
                    c3 = '\b';
                    break;
                }
                c3 = 65535;
                break;
            case 2433087:
                str = "audio/3gpp";
                if (w9.equals("OPUS")) {
                    c3 = '\t';
                    break;
                }
                c3 = 65535;
                break;
            case 2450119:
                str = "audio/3gpp";
                if (w9.equals("PCMA")) {
                    c3 = '\n';
                    break;
                }
                c3 = 65535;
                break;
            case 2450139:
                str = "audio/3gpp";
                if (w9.equals("PCMU")) {
                    c3 = 11;
                    break;
                }
                c3 = 65535;
                break;
            case 1061166827:
                str = "audio/3gpp";
                if (w9.equals("MP4A-LATM")) {
                    c3 = '\f';
                    break;
                }
                c3 = 65535;
                break;
            case 1934494802:
                str = "audio/3gpp";
                if (w9.equals("AMR-WB")) {
                    c3 = '\r';
                    break;
                }
                c3 = 65535;
                break;
            case 1959269366:
                str = "audio/3gpp";
                if (w9.equals("MP4V-ES")) {
                    c3 = 14;
                    break;
                }
                c3 = 65535;
                break;
            case 2137188397:
                str = "audio/3gpp";
                if (w9.equals("H263-1998")) {
                    c3 = 15;
                    break;
                }
                c3 = 65535;
                break;
            case 2137209252:
                str = "audio/3gpp";
                if (w9.equals("H263-2000")) {
                    c3 = 16;
                    break;
                }
                c3 = 65535;
                break;
            default:
                str = "audio/3gpp";
                c3 = 65535;
                break;
        }
        switch (c3) {
            case 0:
            case '\f':
                str2 = "audio/mp4a-latm";
                break;
            case 1:
            case 4:
                str2 = "audio/raw";
                break;
            case 2:
                str2 = "audio/ac3";
                break;
            case 3:
                str2 = str;
                break;
            case 5:
                str2 = "video/x-vnd.on2.vp8";
                break;
            case 6:
                str2 = "video/x-vnd.on2.vp9";
                break;
            case 7:
                str2 = "video/avc";
                break;
            case '\b':
                str2 = "video/hevc";
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                str2 = "audio/opus";
                break;
            case '\n':
                str2 = "audio/g711-alaw";
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                str2 = "audio/g711-mlaw";
                break;
            case '\r':
                str2 = "audio/amr-wb";
                break;
            case 14:
                str2 = "video/mp4v-es";
                break;
            case 15:
            case 16:
                str2 = "video/3gpp";
                break;
            default:
                throw new IllegalArgumentException(str3);
        }
        c1371n.m = AbstractC1341D.n(str2);
        boolean equals = "audio".equals(c0192c.f4831a);
        int i13 = c0191b2.f4829c;
        if (equals) {
            int i14 = c0191b2.f4830d;
            c0191b = c0191b2;
            i14 = i14 == -1 ? str2.equals("audio/ac3") ? 6 : 1 : i14;
            c1371n.f16911F = i13;
            c1371n.f16910E = i14;
            i9 = i14;
        } else {
            c0191b = c0191b2;
            i9 = -1;
        }
        String str4 = (String) abstractC1456Q2.get("fmtp");
        if (str4 == null) {
            f9 = n0.f17576t;
            abstractC1456Q = abstractC1456Q2;
            obj = "MP4A-LATM";
            i10 = i13;
        } else {
            String str5 = AbstractC1527v.f17731a;
            abstractC1456Q = abstractC1456Q2;
            obj = "MP4A-LATM";
            String[] split = str4.split(StringUtils.SPACE, 2);
            i10 = i13;
            AbstractC1506a.b(str4, split.length == 2);
            String[] split2 = split[1].split(";\\s?", 0);
            D0.k kVar = new D0.k(4, 14);
            int i15 = 0;
            for (int length = split2.length; i15 < length; length = length) {
                String[] strArr = split2;
                String[] split3 = strArr[i15].split("=", 2);
                kVar.o(split3[0], split3[1]);
                i15++;
                split2 = strArr;
            }
            f9 = kVar.f();
        }
        switch (str2.hashCode()) {
            case -1664118616:
                if (str2.equals("video/3gpp")) {
                    c9 = 5;
                    break;
                }
                c9 = 65535;
                break;
            case -1662541442:
                if (str2.equals("video/hevc")) {
                    c9 = 7;
                    break;
                }
                c9 = 65535;
                break;
            case -1606874997:
                if (str2.equals("audio/amr-wb")) {
                    c9 = 2;
                    break;
                }
                c9 = 65535;
                break;
            case -53558318:
                if (str2.equals("audio/mp4a-latm")) {
                    c9 = 0;
                    break;
                }
                c9 = 65535;
                break;
            case 187078296:
                if (str2.equals("audio/ac3")) {
                    c9 = 11;
                    break;
                }
                c9 = 65535;
                break;
            case 187094639:
                if (str2.equals("audio/raw")) {
                    c9 = '\n';
                    break;
                }
                c9 = 65535;
                break;
            case 1187890754:
                if (str2.equals("video/mp4v-es")) {
                    c9 = 4;
                    break;
                }
                c9 = 65535;
                break;
            case 1331836730:
                if (str2.equals("video/avc")) {
                    c9 = 6;
                    break;
                }
                c9 = 65535;
                break;
            case 1503095341:
                if (str2.equals(str)) {
                    c9 = 1;
                    break;
                }
                c9 = 65535;
                break;
            case 1504891608:
                if (str2.equals("audio/opus")) {
                    c9 = 3;
                    break;
                }
                c9 = 65535;
                break;
            case 1599127256:
                if (str2.equals("video/x-vnd.on2.vp8")) {
                    c9 = '\b';
                    break;
                }
                c9 = 65535;
                break;
            case 1599127257:
                if (str2.equals("video/x-vnd.on2.vp9")) {
                    c9 = '\t';
                    break;
                }
                c9 = 65535;
                break;
            case 1903231877:
                if (str2.equals("audio/g711-alaw")) {
                    c9 = '\f';
                    break;
                }
                c9 = 65535;
                break;
            case 1903589369:
                if (str2.equals("audio/g711-mlaw")) {
                    c9 = '\r';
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
                i11 = i10;
                AbstractC1506a.c(i9 != -1);
                AbstractC1506a.b("missing attribute fmtp", !f9.isEmpty());
                Object obj2 = obj;
                if (str3.equals(obj2)) {
                    AbstractC1506a.b("Only supports cpresent=0 in AAC audio.", f9.containsKey("cpresent") && ((String) f9.get("cpresent")).equals("0"));
                    String str6 = (String) f9.get("config");
                    if (str6 == null) {
                        throw new NullPointerException("AAC audio stream must include config fmtp parameter");
                    }
                    AbstractC1506a.b("Malformat MPEG4 config: ".concat(str6), str6.length() % 2 == 0);
                    byte[] s5 = AbstractC1527v.s(str6);
                    K k2 = new K(s5, s5.length);
                    z8 = true;
                    AbstractC1506a.b("Only supports audio mux version 0.", k2.i(1) == 0);
                    AbstractC1506a.b("Only supports allStreamsSameTimeFraming.", k2.i(1) == 1);
                    k2.t(6);
                    AbstractC1506a.b("Only supports one program.", k2.i(4) == 0);
                    AbstractC1506a.b("Only supports one numLayer.", k2.i(3) == 0);
                    z9 = false;
                    try {
                        C0349a r9 = AbstractC0350b.r(k2, false);
                        c1371n.f16911F = r9.f8284b;
                        c1371n.f16910E = r9.f8285c;
                        c1371n.f16929j = r9.f8283a;
                    } catch (C1342E e9) {
                        throw new IllegalArgumentException(e9);
                    }
                } else {
                    z8 = true;
                    z9 = false;
                }
                String str7 = (String) f9.get("profile-level-id");
                if (str7 == null && str3.equals(obj2)) {
                    str7 = "30";
                }
                AbstractC1506a.b("missing profile-level-id param", (str7 == null || str7.isEmpty()) ? z9 : z8);
                c1371n.f16929j = "mp4a.40." + str7;
                c1371n.f16933p = AbstractC1451L.H(AbstractC0350b.a(i11, i9));
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str8 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str8);
                if (!parse.isAbsolute()) {
                    parse = !TextUtils.isEmpty(oVar.b("Content-Base")) ? Uri.parse(oVar.b("Content-Base")) : !TextUtils.isEmpty(oVar.b(HttpHeaders.CONTENT_LOCATION)) ? Uri.parse(oVar.b(HttpHeaders.CONTENT_LOCATION)) : uri;
                    if (!str8.equals("*")) {
                        parse = parse.buildUpon().appendEncodedPath(str8).build();
                    }
                }
                this.f4957b = parse;
                return;
            case 1:
            case 2:
                i11 = i10;
                z8 = true;
                AbstractC1506a.b("Multi channel AMR is not currently supported.", i9 == 1);
                AbstractC1506a.b("fmtp parameters must include octet-align.", !f9.isEmpty());
                AbstractC1506a.b("Only octet aligned mode is currently supported.", f9.containsKey("octet-align"));
                AbstractC1506a.b("Interleaving mode is not currently supported.", !f9.containsKey("interleaving"));
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str82 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str82);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case 3:
                AbstractC1506a.c(i9 != -1);
                i11 = i10;
                AbstractC1506a.b("Invalid OPUS clock rate.", i11 == 48000);
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str822 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str822);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case 4:
                AbstractC1506a.c(!f9.isEmpty());
                String str9 = (String) f9.get("config");
                if (str9 != null) {
                    byte[] s9 = AbstractC1527v.s(str9);
                    c1371n.f16933p = AbstractC1451L.H(s9);
                    byte[] bArr = AbstractC1508c.f17675a;
                    C1521p c1521p = new C1521p(s9);
                    int i16 = 0;
                    while (true) {
                        int i17 = i16 + 3;
                        if (i17 >= s9.length) {
                            z10 = false;
                        } else if (c1521p.A() == 1 && (s9[i17] & 240) == 32) {
                            z10 = true;
                        } else {
                            c1521p.J(c1521p.f17718b - 2);
                            i16++;
                        }
                    }
                    AbstractC1506a.b("Invalid input: VOL not found.", z10);
                    K k8 = new K(s9, s9.length);
                    k8.t((i16 + 4) * 8);
                    k8.t(1);
                    k8.t(8);
                    if (k8.h()) {
                        k8.t(4);
                        k8.t(3);
                    }
                    if (k8.i(4) == 15) {
                        k8.t(8);
                        k8.t(8);
                    }
                    if (k8.h()) {
                        k8.t(2);
                        k8.t(1);
                        if (k8.h()) {
                            k8.t(79);
                        }
                    }
                    AbstractC1506a.b("Only supports rectangular video object layer shape.", k8.i(2) == 0);
                    AbstractC1506a.c(k8.h());
                    int i18 = k8.i(16);
                    AbstractC1506a.c(k8.h());
                    if (k8.h()) {
                        AbstractC1506a.c(i18 > 0);
                        int i19 = 0;
                        for (int i20 = i18 - 1; i20 > 0; i20 >>= 1) {
                            i19++;
                        }
                        k8.t(i19);
                    }
                    AbstractC1506a.c(k8.h());
                    int i21 = k8.i(13);
                    AbstractC1506a.c(k8.h());
                    int i22 = k8.i(13);
                    AbstractC1506a.c(k8.h());
                    k8.t(1);
                    Pair create = Pair.create(Integer.valueOf(i21), Integer.valueOf(i22));
                    c1371n.f16937t = ((Integer) create.first).intValue();
                    c1371n.f16938u = ((Integer) create.second).intValue();
                } else {
                    c1371n.f16937t = 352;
                    c1371n.f16938u = 288;
                }
                String str10 = (String) f9.get("profile-level-id");
                c1371n.f16929j = "mp4v.".concat(str10 == null ? "1" : str10);
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str8222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str8222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case 5:
                c1371n.f16937t = 352;
                c1371n.f16938u = 288;
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str82222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str82222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case 6:
                AbstractC1506a.b("missing attribute fmtp", !f9.isEmpty());
                AbstractC1506a.b("missing sprop parameter", f9.containsKey("sprop-parameter-sets"));
                String str11 = (String) f9.get("sprop-parameter-sets");
                str11.getClass();
                String str12 = AbstractC1527v.f17731a;
                String[] split4 = str11.split(",", -1);
                AbstractC1506a.b("empty sprop value", split4.length == 2);
                i0 I8 = AbstractC1451L.I(a(split4[0]), a(split4[1]));
                c1371n.f16933p = I8;
                byte[] bArr2 = (byte[]) I8.get(0);
                z0.n j9 = z0.o.j(bArr2, 4, bArr2.length);
                c1371n.f16943z = j9.f17951g;
                c1371n.f16938u = j9.f17950f;
                c1371n.f16937t = j9.f17949e;
                c1371n.f16908C = new C1364g(j9.f17958p, j9.f17959q, j9.f17960r, null, j9.f17952h + 8, j9.f17953i + 8);
                String str13 = (String) f9.get("profile-level-id");
                if (str13 != null) {
                    c1371n.f16929j = "avc1.".concat(str13);
                } else {
                    c1371n.f16929j = AbstractC1508c.a(j9.f17945a, j9.f17946b, j9.f17947c);
                }
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str822222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str822222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case 7:
                AbstractC1506a.b("missing attribute fmtp", !f9.isEmpty());
                if (f9.containsKey("sprop-max-don-diff")) {
                    String str14 = (String) f9.get("sprop-max-don-diff");
                    str14.getClass();
                    int parseInt = Integer.parseInt(str14);
                    AbstractC1506a.b("non-zero sprop-max-don-diff " + parseInt + " is not supported", parseInt == 0);
                }
                AbstractC1506a.b("missing sprop-vps parameter", f9.containsKey("sprop-vps"));
                String str15 = (String) f9.get("sprop-vps");
                str15.getClass();
                AbstractC1506a.b("missing sprop-sps parameter", f9.containsKey("sprop-sps"));
                String str16 = (String) f9.get("sprop-sps");
                str16.getClass();
                AbstractC1506a.b("missing sprop-pps parameter", f9.containsKey("sprop-pps"));
                String str17 = (String) f9.get("sprop-pps");
                str17.getClass();
                Object[] objArr = {a(str15), a(str16), a(str17)};
                AbstractC1484t.b(3, objArr);
                i0 B8 = AbstractC1451L.B(3, objArr);
                c1371n.f16933p = B8;
                byte[] bArr3 = (byte[]) B8.get(1);
                z0.k h9 = z0.o.h(bArr3, 4, bArr3.length, null);
                c1371n.f16943z = h9.f17937i;
                c1371n.f16938u = h9.f17934f;
                c1371n.f16937t = h9.f17933e;
                c1371n.f16908C = new C1364g(h9.f17939k, h9.l, h9.m, null, h9.f17931c + 8, h9.f17932d + 8);
                z0.h hVar = h9.f17930b;
                if (hVar != null) {
                    c1371n.f16929j = AbstractC1508c.b(hVar.f17916a, hVar.f17917b, hVar.f17918c, hVar.f17919d, hVar.f17920e, hVar.f17921f);
                }
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str8222222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str8222222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case '\b':
                c1371n.f16937t = 320;
                c1371n.f16938u = 240;
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str82222222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str82222222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                c1371n.f16937t = 320;
                c1371n.f16938u = 240;
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str822222222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str822222222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            case '\n':
                AbstractC1506a.c(str3.equals("L8") || str3.equals("L16"));
                c1371n.f16912G = str3.equals("L8") ? 3 : 268435456;
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str8222222222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str8222222222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
            default:
                i11 = i10;
                z8 = true;
                z9 = false;
                AbstractC1506a.c(i11 > 0 ? z8 : z9);
                this.f4956a = new l(new C1372o(c1371n), c0191b.f4827a, i11, f9, str3);
                String str82222222222 = (String) abstractC1456Q.get("control");
                parse = Uri.parse(str82222222222);
                if (!parse.isAbsolute()) {
                }
                this.f4957b = parse;
                return;
        }
    }

    public static byte[] a(String str) {
        byte[] decode = Base64.decode(str, 0);
        byte[] bArr = new byte[decode.length + 4];
        System.arraycopy(z0.o.f17962a, 0, bArr, 0, 4);
        System.arraycopy(decode, 0, bArr, 4, decode.length);
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w.class == obj.getClass()) {
            w wVar = (w) obj;
            if (this.f4956a.equals(wVar.f4956a) && this.f4957b.equals(wVar.f4957b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4957b.hashCode() + ((this.f4956a.hashCode() + 217) * 31);
    }
}
