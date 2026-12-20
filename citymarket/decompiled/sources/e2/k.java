package e2;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.places.Place;
import com.google.api.client.http.HttpStatusCodes;
import com.medallia.digital.mobilesdk.j3;
import e2.b;
import e2.e;
import e2.g;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import je.n;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.FileUtils;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
class k {

    /* renamed from: d, reason: collision with root package name */
    private int f26940d;

    /* renamed from: a, reason: collision with root package name */
    private e2.g f26937a = null;

    /* renamed from: b, reason: collision with root package name */
    private g.j0 f26938b = null;

    /* renamed from: c, reason: collision with root package name */
    private boolean f26939c = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f26941e = false;

    /* renamed from: f, reason: collision with root package name */
    private h f26942f = null;

    /* renamed from: g, reason: collision with root package name */
    private StringBuilder f26943g = null;

    /* renamed from: h, reason: collision with root package name */
    private boolean f26944h = false;

    /* renamed from: i, reason: collision with root package name */
    private StringBuilder f26945i = null;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f26946a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f26947b;

        static {
            int[] iArr = new int[g.values().length];
            f26947b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f26947b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f26947b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f26947b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f26947b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f26947b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f26947b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f26947b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f26947b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f26947b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f26947b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f26947b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f26947b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f26947b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f26947b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f26947b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f26947b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f26947b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f26947b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f26947b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f26947b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f26947b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f26947b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f26947b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f26947b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f26947b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f26947b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f26947b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f26947b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f26947b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f26947b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f26947b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f26947b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f26947b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f26947b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f26947b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f26947b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f26947b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f26947b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f26947b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f26947b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f26947b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f26947b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f26947b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f26947b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f26947b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f26947b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f26947b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f26947b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f26947b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f26947b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f26947b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f26947b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f26947b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f26947b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f26947b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f26947b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f26947b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f26947b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f26947b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f26947b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f26947b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f26947b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f26947b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f26947b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f26947b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f26947b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f26947b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f26947b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f26947b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f26947b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f26947b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f26947b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f26947b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f26947b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f26947b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f26947b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f26947b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f26947b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f26947b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f26947b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f26947b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f26947b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f26947b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f26947b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f26947b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f26947b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f26947b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f26947b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f26946a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f26946a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f26946a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f26946a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f26946a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f26946a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f26946a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f26946a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f26946a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f26946a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f26946a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f26946a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f26946a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f26946a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f26946a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f26946a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f26946a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f26946a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f26946a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f26946a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f26946a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f26946a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f26946a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f26946a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f26946a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f26946a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f26946a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f26946a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f26946a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f26946a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f26946a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private static final Map f26948a;

        static {
            HashMap hashMap = new HashMap(10);
            f26948a = hashMap;
            hashMap.put("none", e.a.none);
            hashMap.put("xMinYMin", e.a.xMinYMin);
            hashMap.put("xMidYMin", e.a.xMidYMin);
            hashMap.put("xMaxYMin", e.a.xMaxYMin);
            hashMap.put("xMinYMid", e.a.xMinYMid);
            hashMap.put("xMidYMid", e.a.xMidYMid);
            hashMap.put("xMaxYMid", e.a.xMaxYMid);
            hashMap.put("xMinYMax", e.a.xMinYMax);
            hashMap.put("xMidYMax", e.a.xMidYMax);
            hashMap.put("xMaxYMax", e.a.xMaxYMax);
        }

        static e.a a(String str) {
            return (e.a) f26948a.get(str);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private static final Map f26949a;

        static {
            HashMap hashMap = new HashMap(47);
            f26949a = hashMap;
            hashMap.put("aliceblue", -984833);
            hashMap.put("antiquewhite", -332841);
            hashMap.put("aqua", -16711681);
            hashMap.put("aquamarine", -8388652);
            hashMap.put("azure", -983041);
            hashMap.put("beige", -657956);
            hashMap.put("bisque", -6972);
            hashMap.put("black", -16777216);
            hashMap.put("blanchedalmond", -5171);
            hashMap.put("blue", -16776961);
            hashMap.put("blueviolet", -7722014);
            hashMap.put("brown", -5952982);
            hashMap.put("burlywood", -2180985);
            hashMap.put("cadetblue", -10510688);
            hashMap.put("chartreuse", -8388864);
            hashMap.put("chocolate", -2987746);
            hashMap.put("coral", -32944);
            hashMap.put("cornflowerblue", -10185235);
            hashMap.put("cornsilk", -1828);
            hashMap.put("crimson", -2354116);
            hashMap.put("cyan", -16711681);
            hashMap.put("darkblue", -16777077);
            hashMap.put("darkcyan", -16741493);
            hashMap.put("darkgoldenrod", -4684277);
            hashMap.put("darkgray", -5658199);
            hashMap.put("darkgreen", -16751616);
            hashMap.put("darkgrey", -5658199);
            hashMap.put("darkkhaki", -4343957);
            hashMap.put("darkmagenta", -7667573);
            hashMap.put("darkolivegreen", -11179217);
            hashMap.put("darkorange", -29696);
            hashMap.put("darkorchid", -6737204);
            hashMap.put("darkred", -7667712);
            hashMap.put("darksalmon", -1468806);
            hashMap.put("darkseagreen", -7357297);
            hashMap.put("darkslateblue", -12042869);
            hashMap.put("darkslategray", -13676721);
            hashMap.put("darkslategrey", -13676721);
            hashMap.put("darkturquoise", -16724271);
            hashMap.put("darkviolet", -7077677);
            hashMap.put("deeppink", -60269);
            hashMap.put("deepskyblue", -16728065);
            hashMap.put("dimgray", -9868951);
            hashMap.put("dimgrey", -9868951);
            hashMap.put("dodgerblue", -14774017);
            hashMap.put("firebrick", -5103070);
            hashMap.put("floralwhite", -1296);
            hashMap.put("forestgreen", -14513374);
            hashMap.put("fuchsia", -65281);
            hashMap.put("gainsboro", -2302756);
            hashMap.put("ghostwhite", -460545);
            hashMap.put("gold", -10496);
            hashMap.put("goldenrod", -2448096);
            hashMap.put("gray", -8355712);
            hashMap.put("green", -16744448);
            hashMap.put("greenyellow", -5374161);
            hashMap.put("grey", -8355712);
            hashMap.put("honeydew", -983056);
            hashMap.put("hotpink", -38476);
            hashMap.put("indianred", -3318692);
            hashMap.put("indigo", -11861886);
            hashMap.put("ivory", -16);
            hashMap.put("khaki", -989556);
            hashMap.put("lavender", -1644806);
            hashMap.put("lavenderblush", -3851);
            hashMap.put("lawngreen", -8586240);
            hashMap.put("lemonchiffon", -1331);
            hashMap.put("lightblue", -5383962);
            hashMap.put("lightcoral", -1015680);
            hashMap.put("lightcyan", -2031617);
            hashMap.put("lightgoldenrodyellow", -329006);
            hashMap.put("lightgray", -2894893);
            hashMap.put("lightgreen", -7278960);
            hashMap.put("lightgrey", -2894893);
            hashMap.put("lightpink", -18751);
            hashMap.put("lightsalmon", -24454);
            hashMap.put("lightseagreen", -14634326);
            hashMap.put("lightskyblue", -7876870);
            hashMap.put("lightslategray", -8943463);
            hashMap.put("lightslategrey", -8943463);
            hashMap.put("lightsteelblue", -5192482);
            hashMap.put("lightyellow", -32);
            hashMap.put("lime", -16711936);
            hashMap.put("limegreen", -13447886);
            hashMap.put("linen", -331546);
            hashMap.put("magenta", -65281);
            hashMap.put("maroon", -8388608);
            hashMap.put("mediumaquamarine", -10039894);
            hashMap.put("mediumblue", -16777011);
            hashMap.put("mediumorchid", -4565549);
            hashMap.put("mediumpurple", -7114533);
            hashMap.put("mediumseagreen", -12799119);
            hashMap.put("mediumslateblue", -8689426);
            hashMap.put("mediumspringgreen", -16713062);
            hashMap.put("mediumturquoise", -12004916);
            hashMap.put("mediumvioletred", -3730043);
            hashMap.put("midnightblue", -15132304);
            hashMap.put("mintcream", -655366);
            hashMap.put("mistyrose", -6943);
            hashMap.put("moccasin", -6987);
            hashMap.put("navajowhite", -8531);
            hashMap.put("navy", -16777088);
            hashMap.put("oldlace", -133658);
            hashMap.put("olive", -8355840);
            hashMap.put("olivedrab", -9728477);
            hashMap.put("orange", -23296);
            hashMap.put("orangered", -47872);
            hashMap.put("orchid", -2461482);
            hashMap.put("palegoldenrod", -1120086);
            hashMap.put("palegreen", -6751336);
            hashMap.put("paleturquoise", -5247250);
            hashMap.put("palevioletred", -2396013);
            hashMap.put("papayawhip", -4139);
            hashMap.put("peachpuff", -9543);
            hashMap.put("peru", -3308225);
            hashMap.put("pink", -16181);
            hashMap.put("plum", -2252579);
            hashMap.put("powderblue", -5185306);
            hashMap.put("purple", -8388480);
            hashMap.put("rebeccapurple", -10079335);
            hashMap.put("red", -65536);
            hashMap.put("rosybrown", -4419697);
            hashMap.put("royalblue", -12490271);
            hashMap.put("saddlebrown", -7650029);
            hashMap.put("salmon", -360334);
            hashMap.put("sandybrown", -744352);
            hashMap.put("seagreen", -13726889);
            hashMap.put("seashell", -2578);
            hashMap.put("sienna", -6270419);
            hashMap.put("silver", -4144960);
            hashMap.put("skyblue", -7876885);
            hashMap.put("slateblue", -9807155);
            hashMap.put("slategray", -9404272);
            hashMap.put("slategrey", -9404272);
            hashMap.put("snow", -1286);
            hashMap.put("springgreen", -16711809);
            hashMap.put("steelblue", -12156236);
            hashMap.put("tan", -2968436);
            hashMap.put("teal", -16744320);
            hashMap.put("thistle", -2572328);
            hashMap.put("tomato", -40121);
            hashMap.put("turquoise", -12525360);
            hashMap.put("violet", -1146130);
            hashMap.put("wheat", -663885);
            hashMap.put("white", -1);
            hashMap.put("whitesmoke", -657931);
            hashMap.put("yellow", -256);
            hashMap.put("yellowgreen", -6632142);
            hashMap.put("transparent", 0);
        }

        static Integer a(String str) {
            return (Integer) f26949a.get(str);
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        private static final Map f26950a;

        static {
            HashMap hashMap = new HashMap(9);
            f26950a = hashMap;
            g.d1 d1Var = g.d1.pt;
            hashMap.put("xx-small", new g.p(0.694f, d1Var));
            hashMap.put("x-small", new g.p(0.833f, d1Var));
            hashMap.put("small", new g.p(10.0f, d1Var));
            hashMap.put("medium", new g.p(12.0f, d1Var));
            hashMap.put("large", new g.p(14.4f, d1Var));
            hashMap.put("x-large", new g.p(17.3f, d1Var));
            hashMap.put("xx-large", new g.p(20.7f, d1Var));
            g.d1 d1Var2 = g.d1.percent;
            hashMap.put("smaller", new g.p(83.33f, d1Var2));
            hashMap.put("larger", new g.p(120.0f, d1Var2));
        }

        static g.p a(String str) {
            return (g.p) f26950a.get(str);
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private static final Map f26951a;

        static {
            HashMap hashMap = new HashMap(13);
            f26951a = hashMap;
            Integer valueOf = Integer.valueOf(HttpStatusCodes.STATUS_CODE_BAD_REQUEST);
            hashMap.put("normal", valueOf);
            hashMap.put("bold", 700);
            hashMap.put("bolder", 1);
            hashMap.put("lighter", -1);
            hashMap.put("100", 100);
            hashMap.put("200", Integer.valueOf(HttpStatusCodes.STATUS_CODE_OK));
            hashMap.put("300", Integer.valueOf(HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES));
            hashMap.put("400", valueOf);
            hashMap.put("500", 500);
            hashMap.put("600", 600);
            hashMap.put("700", 700);
            hashMap.put("800", 800);
            hashMap.put("900", 900);
        }

        static Integer a(String str) {
            return (Integer) f26951a.get(str);
        }
    }

    private class f extends ke.b {
        private f() {
        }

        @Override // le.a, je.c
        public void a() {
            k.this.o();
        }

        @Override // le.a, je.c
        public void b(String str, String str2) {
            k.this.r(str, k.this.x0(new i(str2)));
        }

        @Override // le.a, je.c
        public void c() {
            k.this.W0();
        }

        @Override // le.a, je.c
        public void d(char[] cArr, int i10, int i11) {
            k.this.c1(new String(cArr, i10, i11));
        }

        @Override // le.a, je.c
        public void l(String str, String str2, String str3, je.b bVar) {
            k.this.X0(str, str2, str3, bVar);
        }

        @Override // le.a, je.c
        public void u(String str, String str2, String str3) {
            k.this.p(str, str2, str3);
        }

        /* synthetic */ f(k kVar, a aVar) {
            this();
        }
    }

    private enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map O0 = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    O0.put("class", gVar);
                } else if (gVar != UNSUPPORTED) {
                    O0.put(gVar.name().replace('_', Soundex.SILENT_MARKER), gVar);
                }
            }
        }

        public static g a(String str) {
            g gVar = (g) O0.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    private enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;

        private static final Map G = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    G.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    G.put(hVar.name(), hVar);
                }
            }
        }

        public static h a(String str) {
            h hVar = (h) G.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    static class i {

        /* renamed from: a, reason: collision with root package name */
        String f27031a;

        /* renamed from: c, reason: collision with root package name */
        int f27033c;

        /* renamed from: b, reason: collision with root package name */
        int f27032b = 0;

        /* renamed from: d, reason: collision with root package name */
        private e2.d f27034d = new e2.d();

        i(String str) {
            this.f27033c = 0;
            String trim = str.trim();
            this.f27031a = trim;
            this.f27033c = trim.length();
        }

        void A() {
            while (true) {
                int i10 = this.f27032b;
                if (i10 >= this.f27033c || !k(this.f27031a.charAt(i10))) {
                    return;
                } else {
                    this.f27032b++;
                }
            }
        }

        int a() {
            int i10 = this.f27032b;
            int i11 = this.f27033c;
            if (i10 == i11) {
                return -1;
            }
            int i12 = i10 + 1;
            this.f27032b = i12;
            if (i12 < i11) {
                return this.f27031a.charAt(i12);
            }
            return -1;
        }

        String b() {
            int i10 = this.f27032b;
            while (!h() && !k(this.f27031a.charAt(this.f27032b))) {
                this.f27032b++;
            }
            String substring = this.f27031a.substring(i10, this.f27032b);
            this.f27032b = i10;
            return substring;
        }

        Boolean c(Object obj) {
            if (obj == null) {
                return null;
            }
            z();
            return m();
        }

        float d(float f10) {
            if (Float.isNaN(f10)) {
                return Float.NaN;
            }
            z();
            return n();
        }

        float e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            z();
            return n();
        }

        boolean f(char c10) {
            int i10 = this.f27032b;
            boolean z10 = i10 < this.f27033c && this.f27031a.charAt(i10) == c10;
            if (z10) {
                this.f27032b++;
            }
            return z10;
        }

        boolean g(String str) {
            int length = str.length();
            int i10 = this.f27032b;
            boolean z10 = i10 <= this.f27033c - length && this.f27031a.substring(i10, i10 + length).equals(str);
            if (z10) {
                this.f27032b += length;
            }
            return z10;
        }

        boolean h() {
            return this.f27032b == this.f27033c;
        }

        boolean i() {
            int i10 = this.f27032b;
            if (i10 == this.f27033c) {
                return false;
            }
            char charAt = this.f27031a.charAt(i10);
            return (charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z');
        }

        boolean j(int i10) {
            return i10 == 10 || i10 == 13;
        }

        boolean k(int i10) {
            return i10 == 32 || i10 == 10 || i10 == 13 || i10 == 9;
        }

        Integer l() {
            int i10 = this.f27032b;
            if (i10 == this.f27033c) {
                return null;
            }
            String str = this.f27031a;
            this.f27032b = i10 + 1;
            return Integer.valueOf(str.charAt(i10));
        }

        Boolean m() {
            int i10 = this.f27032b;
            if (i10 == this.f27033c) {
                return null;
            }
            char charAt = this.f27031a.charAt(i10);
            if (charAt != '0' && charAt != '1') {
                return null;
            }
            this.f27032b++;
            return Boolean.valueOf(charAt == '1');
        }

        float n() {
            float b10 = this.f27034d.b(this.f27031a, this.f27032b, this.f27033c);
            if (!Float.isNaN(b10)) {
                this.f27032b = this.f27034d.a();
            }
            return b10;
        }

        String o() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            int charAt = this.f27031a.charAt(i10);
            while (true) {
                if ((charAt < 97 || charAt > 122) && (charAt < 65 || charAt > 90)) {
                    break;
                }
                charAt = a();
            }
            int i11 = this.f27032b;
            while (k(charAt)) {
                charAt = a();
            }
            if (charAt == 40) {
                this.f27032b++;
                return this.f27031a.substring(i10, i11);
            }
            this.f27032b = i10;
            return null;
        }

        g.p p() {
            float n10 = n();
            if (Float.isNaN(n10)) {
                return null;
            }
            g.d1 v10 = v();
            return v10 == null ? new g.p(n10, g.d1.px) : new g.p(n10, v10);
        }

        String q() {
            int a10;
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            char charAt = this.f27031a.charAt(i10);
            if (charAt != '\'' && charAt != '\"') {
                return null;
            }
            do {
                a10 = a();
                if (a10 == -1) {
                    break;
                }
            } while (a10 != charAt);
            if (a10 == -1) {
                this.f27032b = i10;
                return null;
            }
            int i11 = this.f27032b;
            this.f27032b = i11 + 1;
            return this.f27031a.substring(i10 + 1, i11);
        }

        String r() {
            return t(PolyshapeWriter.KEY_SEPERATOR, false);
        }

        String s(char c10) {
            return t(c10, false);
        }

        String t(char c10, boolean z10) {
            if (h()) {
                return null;
            }
            char charAt = this.f27031a.charAt(this.f27032b);
            if ((!z10 && k(charAt)) || charAt == c10) {
                return null;
            }
            int i10 = this.f27032b;
            while (true) {
                int a10 = a();
                if (a10 == -1 || a10 == c10 || (!z10 && k(a10))) {
                    break;
                }
            }
            return this.f27031a.substring(i10, this.f27032b);
        }

        String u(char c10) {
            return t(c10, true);
        }

        g.d1 v() {
            if (h()) {
                return null;
            }
            if (this.f27031a.charAt(this.f27032b) == '%') {
                this.f27032b++;
                return g.d1.percent;
            }
            int i10 = this.f27032b;
            if (i10 > this.f27033c - 2) {
                return null;
            }
            try {
                g.d1 valueOf = g.d1.valueOf(this.f27031a.substring(i10, i10 + 2).toLowerCase(Locale.US));
                this.f27032b += 2;
                return valueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        String w() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            char charAt = this.f27031a.charAt(i10);
            if ((charAt < 'A' || charAt > 'Z') && (charAt < 'a' || charAt > 'z')) {
                this.f27032b = i10;
                return null;
            }
            while (true) {
                int a10 = a();
                if (a10 < 65 || a10 > 90) {
                    if (a10 < 97 || a10 > 122) {
                        break;
                    }
                }
            }
            return this.f27031a.substring(i10, this.f27032b);
        }

        float x() {
            z();
            float b10 = this.f27034d.b(this.f27031a, this.f27032b, this.f27033c);
            if (!Float.isNaN(b10)) {
                this.f27032b = this.f27034d.a();
            }
            return b10;
        }

        String y() {
            if (h()) {
                return null;
            }
            int i10 = this.f27032b;
            this.f27032b = this.f27033c;
            return this.f27031a.substring(i10);
        }

        boolean z() {
            A();
            int i10 = this.f27032b;
            if (i10 == this.f27033c || this.f27031a.charAt(i10) != ',') {
                return false;
            }
            this.f27032b++;
            A();
            return true;
        }
    }

    private class j implements je.b {

        /* renamed from: a, reason: collision with root package name */
        private XmlPullParser f27035a;

        public j(XmlPullParser xmlPullParser) {
            this.f27035a = xmlPullParser;
        }

        @Override // je.b
        public String a(int i10) {
            return this.f27035a.getAttributeName(i10);
        }

        @Override // je.b
        public String c(int i10) {
            String attributeName = this.f27035a.getAttributeName(i10);
            if (this.f27035a.getAttributePrefix(i10) == null) {
                return attributeName;
            }
            return this.f27035a.getAttributePrefix(i10) + ':' + attributeName;
        }

        @Override // je.b
        public String d(int i10) {
            return this.f27035a.getAttributeNamespace(i10);
        }

        @Override // je.b
        public String e(int i10) {
            return this.f27035a.getAttributeValue(i10);
        }

        @Override // je.b
        public int getLength() {
            return this.f27035a.getAttributeCount();
        }
    }

    k() {
    }

    private void A(g.d dVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case 12:
                    dVar.f26698o = o0(trim);
                    break;
                case 13:
                    dVar.f26699p = o0(trim);
                    break;
                case 14:
                    g.p o02 = o0(trim);
                    dVar.f26700q = o02;
                    if (o02.g()) {
                        throw new e2.j("Invalid <circle> element. r cannot be negative");
                    }
                    break;
            }
        }
    }

    private static Set A0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            hashSet.add(iVar.r());
            iVar.A();
        }
        return hashSet;
    }

    private void B(g.e eVar, je.b bVar) {
        Boolean bool;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            if (a.f26947b[g.a(bVar.a(i10)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(trim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(trim)) {
                        throw new e2.j("Invalid value for attribute clipPathUnits");
                    }
                    bool = Boolean.TRUE;
                }
                eVar.f26712p = bool;
            }
        }
    }

    private static g.p[] B0(String str) {
        g.p p10;
        i iVar = new i(str);
        iVar.A();
        if (iVar.h() || (p10 = iVar.p()) == null || p10.g()) {
            return null;
        }
        float a10 = p10.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(p10);
        while (!iVar.h()) {
            iVar.z();
            g.p p11 = iVar.p();
            if (p11 == null || p11.g()) {
                return null;
            }
            arrayList.add(p11);
            a10 += p11.a();
        }
        if (a10 == 0.0f) {
            return null;
        }
        return (g.p[]) arrayList.toArray(new g.p[arrayList.size()]);
    }

    private void C(g.g0 g0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case 21:
                    g0Var.h(z0(trim));
                    break;
                case 22:
                    g0Var.i(trim);
                    break;
                case 23:
                    g0Var.k(F0(trim));
                    break;
                case 24:
                    g0Var.d(A0(trim));
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    List i02 = i0(trim);
                    g0Var.f(i02 != null ? new HashSet(i02) : new HashSet(0));
                    break;
            }
        }
    }

    private static g.e0.c C0(String str) {
        if ("butt".equals(str)) {
            return g.e0.c.Butt;
        }
        if ("round".equals(str)) {
            return g.e0.c.Round;
        }
        if ("square".equals(str)) {
            return g.e0.c.Square;
        }
        return null;
    }

    private void D(g.l0 l0Var, je.b bVar) {
        Boolean bool;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String c10 = bVar.c(i10);
            if (c10.equals("id") || c10.equals("xml:id")) {
                l0Var.f26814c = bVar.e(i10).trim();
                return;
            }
            if (c10.equals("xml:space")) {
                String trim = bVar.e(i10).trim();
                if ("default".equals(trim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"preserve".equals(trim)) {
                        throw new e2.j("Invalid value for \"xml:space\" attribute: " + trim);
                    }
                    bool = Boolean.TRUE;
                }
                l0Var.f26815d = bool;
                return;
            }
        }
    }

    private static g.e0.d D0(String str) {
        if ("miter".equals(str)) {
            return g.e0.d.Miter;
        }
        if ("round".equals(str)) {
            return g.e0.d.Round;
        }
        if ("bevel".equals(str)) {
            return g.e0.d.Bevel;
        }
        return null;
    }

    private void E(g.i iVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case 10:
                    g.p o02 = o0(trim);
                    iVar.f26796q = o02;
                    if (o02.g()) {
                        throw new e2.j("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                case 11:
                    g.p o03 = o0(trim);
                    iVar.f26797r = o03;
                    if (o03.g()) {
                        throw new e2.j("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                case 12:
                    iVar.f26794o = o0(trim);
                    break;
                case 13:
                    iVar.f26795p = o0(trim);
                    break;
            }
        }
    }

    private static void E0(g.l0 l0Var, String str) {
        i iVar = new i(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String s10 = iVar.s(':');
            iVar.A();
            if (!iVar.f(':')) {
                return;
            }
            iVar.A();
            String u10 = iVar.u(';');
            if (u10 == null) {
                return;
            }
            iVar.A();
            if (iVar.h() || iVar.f(';')) {
                if (l0Var.f26817f == null) {
                    l0Var.f26817f = new g.e0();
                }
                S0(l0Var.f26817f, s10, u10);
                iVar.A();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void F(g.j jVar, je.b bVar) {
        Boolean bool;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 != 6) {
                switch (i11) {
                    case 32:
                        if ("objectBoundingBox".equals(trim)) {
                            bool = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(trim)) {
                                throw new e2.j("Invalid value for attribute gradientUnits");
                            }
                            bool = Boolean.TRUE;
                        }
                        jVar.f26804i = bool;
                        break;
                    case 33:
                        jVar.f26805j = J0(trim);
                        break;
                    case 34:
                        try {
                            jVar.f26806k = g.k.valueOf(trim);
                            break;
                        } catch (IllegalArgumentException unused) {
                            throw new e2.j("Invalid spreadMethod attribute. \"" + trim + "\" is not a valid value.");
                        }
                }
            } else if ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10))) {
                jVar.f26807l = trim;
            }
        }
    }

    private static Set F0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String r10 = iVar.r();
            int indexOf = r10.indexOf(45);
            if (indexOf != -1) {
                r10 = r10.substring(0, indexOf);
            }
            hashSet.add(new Locale(r10, "", "").getLanguage());
            iVar.A();
        }
        return hashSet;
    }

    private void G(g.o oVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                oVar.f26827q = o0(trim);
            } else if (i11 == 2) {
                oVar.f26828r = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                oVar.f26829s = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                oVar.f26830t = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                if (i11 == 7) {
                    w0(oVar, trim);
                }
            } else if ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10))) {
                oVar.f26826p = trim;
            }
        }
    }

    private static g.e0.f G0(String str) {
        str.hashCode();
        switch (str) {
            case "middle":
                return g.e0.f.Middle;
            case "end":
                return g.e0.f.End;
            case "start":
                return g.e0.f.Start;
            default:
                return null;
        }
    }

    private void H(g.q qVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case 15:
                    qVar.f26835o = o0(trim);
                    break;
                case 16:
                    qVar.f26836p = o0(trim);
                    break;
                case 17:
                    qVar.f26837q = o0(trim);
                    break;
                case 18:
                    qVar.f26838r = o0(trim);
                    break;
            }
        }
    }

    private static g.e0.EnumC0197g H0(String str) {
        str.hashCode();
        switch (str) {
            case "line-through":
                return g.e0.EnumC0197g.LineThrough;
            case "underline":
                return g.e0.EnumC0197g.Underline;
            case "none":
                return g.e0.EnumC0197g.None;
            case "blink":
                return g.e0.EnumC0197g.Blink;
            case "overline":
                return g.e0.EnumC0197g.Overline;
            default:
                return null;
        }
    }

    private void I(g.m0 m0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case 15:
                    m0Var.f26820m = o0(trim);
                    break;
                case 16:
                    m0Var.f26821n = o0(trim);
                    break;
                case 17:
                    m0Var.f26822o = o0(trim);
                    break;
                case 18:
                    m0Var.f26823p = o0(trim);
                    break;
            }
        }
    }

    private static g.e0.h I0(String str) {
        str.hashCode();
        if (str.equals("ltr")) {
            return g.e0.h.LTR;
        }
        if (str.equals("rtl")) {
            return g.e0.h.RTL;
        }
        return null;
    }

    private void J(g.r rVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            switch (a.f26947b[g.a(bVar.a(i10)).ordinal()]) {
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    rVar.f26845r = o0(trim);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    rVar.f26846s = o0(trim);
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    g.p o02 = o0(trim);
                    rVar.f26847t = o02;
                    if (o02.g()) {
                        throw new e2.j("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    g.p o03 = o0(trim);
                    rVar.f26848u = o03;
                    if (o03.g()) {
                        throw new e2.j("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    if (!"strokeWidth".equals(trim)) {
                        if (!"userSpaceOnUse".equals(trim)) {
                            throw new e2.j("Invalid value for attribute markerUnits");
                        }
                        rVar.f26844q = true;
                        break;
                    } else {
                        rVar.f26844q = false;
                        break;
                    }
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    rVar.f26849v = Float.valueOf("auto".equals(trim) ? Float.NaN : f0(trim));
                    break;
            }
        }
    }

    private Matrix J0(String str) {
        Matrix matrix = new Matrix();
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            String o10 = iVar.o();
            if (o10 == null) {
                throw new e2.j("Bad transform function encountered in transform list: " + str);
            }
            switch (o10) {
                case "matrix":
                    iVar.A();
                    float n10 = iVar.n();
                    iVar.z();
                    float n11 = iVar.n();
                    iVar.z();
                    float n12 = iVar.n();
                    iVar.z();
                    float n13 = iVar.n();
                    iVar.z();
                    float n14 = iVar.n();
                    iVar.z();
                    float n15 = iVar.n();
                    iVar.A();
                    if (!Float.isNaN(n15) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        Matrix matrix2 = new Matrix();
                        matrix2.setValues(new float[]{n10, n12, n14, n11, n13, n15, 0.0f, 0.0f, 1.0f});
                        matrix.preConcat(matrix2);
                        break;
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                    break;
                case "rotate":
                    iVar.A();
                    float n16 = iVar.n();
                    float x10 = iVar.x();
                    float x11 = iVar.x();
                    iVar.A();
                    if (Float.isNaN(n16) || !iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(x10)) {
                        matrix.preRotate(n16);
                        break;
                    } else if (!Float.isNaN(x11)) {
                        matrix.preRotate(n16, x10, x11);
                        break;
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                case "scale":
                    iVar.A();
                    float n17 = iVar.n();
                    float x12 = iVar.x();
                    iVar.A();
                    if (!Float.isNaN(n17) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        if (!Float.isNaN(x12)) {
                            matrix.preScale(n17, x12);
                            break;
                        } else {
                            matrix.preScale(n17, n17);
                            break;
                        }
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                    break;
                case "skewX":
                    iVar.A();
                    float n18 = iVar.n();
                    iVar.A();
                    if (!Float.isNaN(n18) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        matrix.preSkew((float) Math.tan(Math.toRadians(n18)), 0.0f);
                        break;
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                    break;
                case "skewY":
                    iVar.A();
                    float n19 = iVar.n();
                    iVar.A();
                    if (!Float.isNaN(n19) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(n19)));
                        break;
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                case "translate":
                    iVar.A();
                    float n20 = iVar.n();
                    float x13 = iVar.x();
                    iVar.A();
                    if (!Float.isNaN(n20) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                        if (!Float.isNaN(x13)) {
                            matrix.preTranslate(n20, x13);
                            break;
                        } else {
                            matrix.preTranslate(n20, 0.0f);
                            break;
                        }
                    } else {
                        throw new e2.j("Invalid transform list: " + str);
                    }
                    break;
                default:
                    throw new e2.j("Invalid transform list fn: " + o10 + ")");
            }
            if (iVar.h()) {
                return matrix;
            }
            iVar.z();
        }
        return matrix;
    }

    private void K(g.s sVar, je.b bVar) {
        Boolean bool;
        Boolean bool2;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                sVar.f26853q = o0(trim);
            } else if (i11 == 2) {
                sVar.f26854r = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                sVar.f26855s = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <mask> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                sVar.f26856t = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <mask> element. height cannot be negative");
                }
            } else if (i11 == 43) {
                if ("objectBoundingBox".equals(trim)) {
                    bool = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(trim)) {
                        throw new e2.j("Invalid value for attribute maskUnits");
                    }
                    bool = Boolean.TRUE;
                }
                sVar.f26851o = bool;
            } else if (i11 == 44) {
                if ("objectBoundingBox".equals(trim)) {
                    bool2 = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(trim)) {
                        throw new e2.j("Invalid value for attribute maskContentUnits");
                    }
                    bool2 = Boolean.TRUE;
                }
                sVar.f26852p = bool2;
            } else {
                continue;
            }
        }
    }

    private void K0(InputStream inputStream) {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            j9.g c10 = j9.g.c();
            c10.e("http://xml.org/sax/features/external-general-entities", false);
            c10.e("http://xml.org/sax/features/external-parameter-entities", false);
            n a10 = c10.d().a();
            f fVar = new f(this, null);
            a10.f(fVar);
            a10.b("http://xml.org/sax/properties/lexical-handler", fVar);
            a10.h(new je.h(inputStream));
        } catch (j9.e e10) {
            throw new e2.j("XML parser problem", e10);
        } catch (IOException e11) {
            throw new e2.j("Stream error", e11);
        } catch (je.j e12) {
            throw new e2.j("SVG parse error", e12);
        }
    }

    private void L(g.v vVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 8) {
                vVar.f26861o = u0(trim);
            } else if (i11 != 9) {
                continue;
            } else {
                Float valueOf = Float.valueOf(f0(trim));
                vVar.f26862p = valueOf;
                if (valueOf.floatValue() < 0.0f) {
                    throw new e2.j("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void L0(InputStream inputStream, boolean z10) {
        try {
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                j jVar = new j(newPullParser);
                newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                newPullParser.setInput(inputStream, null);
                for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.nextToken()) {
                    if (eventType == 0) {
                        W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + newPullParser.getText());
                        i iVar = new i(newPullParser.getText());
                        r(iVar.r(), x0(iVar));
                    } else if (eventType != 10) {
                        if (eventType == 2) {
                            String name = newPullParser.getName();
                            if (newPullParser.getPrefix() != null) {
                                name = newPullParser.getPrefix() + ':' + name;
                            }
                            X0(newPullParser.getNamespace(), newPullParser.getName(), name, jVar);
                        } else if (eventType == 3) {
                            String name2 = newPullParser.getName();
                            if (newPullParser.getPrefix() != null) {
                                name2 = newPullParser.getPrefix() + ':' + name2;
                            }
                            p(newPullParser.getNamespace(), newPullParser.getName(), name2);
                        } else if (eventType == 4) {
                            int[] iArr = new int[2];
                            e1(newPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                        } else if (eventType == 5) {
                            c1(newPullParser.getText());
                        }
                    } else if (z10 && this.f26937a.l() == null && newPullParser.getText().contains("<!ENTITY ")) {
                        try {
                            Log.d("SVGParser", "Switching to SAX parser to process entities");
                            inputStream.reset();
                            K0(inputStream);
                            return;
                        } catch (IOException unused) {
                            Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                            return;
                        }
                    }
                }
                o();
            } catch (IOException e10) {
                throw new e2.j("Stream error", e10);
            }
        } catch (XmlPullParserException e11) {
            throw new e2.j("XML parser problem", e11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ca, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void M(g.y yVar, je.b bVar) {
        Boolean bool;
        Boolean bool2;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                yVar.f26872t = o0(trim);
            } else if (i11 == 2) {
                yVar.f26873u = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                yVar.f26874v = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                yVar.f26875w = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                switch (i11) {
                    case Place.TYPE_FURNITURE_STORE /* 40 */:
                        if ("objectBoundingBox".equals(trim)) {
                            bool = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(trim)) {
                                throw new e2.j("Invalid value for attribute patternUnits");
                            }
                            bool = Boolean.TRUE;
                        }
                        yVar.f26869q = bool;
                        break;
                    case Place.TYPE_GAS_STATION /* 41 */:
                        if ("objectBoundingBox".equals(trim)) {
                            bool2 = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(trim)) {
                                throw new e2.j("Invalid value for attribute patternContentUnits");
                            }
                            bool2 = Boolean.TRUE;
                        }
                        yVar.f26870r = bool2;
                        break;
                    case Place.TYPE_GENERAL_CONTRACTOR /* 42 */:
                        yVar.f26871s = J0(trim);
                        break;
                }
            } else if ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10))) {
                yVar.f26876x = trim;
            }
        }
    }

    private static g.e0.i M0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return g.e0.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return g.e0.i.NonScalingStroke;
        }
        return null;
    }

    private void N(g.z zVar, je.b bVar, String str) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            if (g.a(bVar.a(i10)) == g.points) {
                i iVar = new i(bVar.e(i10));
                ArrayList arrayList = new ArrayList();
                iVar.A();
                while (!iVar.h()) {
                    float n10 = iVar.n();
                    if (Float.isNaN(n10)) {
                        throw new e2.j("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    iVar.z();
                    float n11 = iVar.n();
                    if (Float.isNaN(n11)) {
                        throw new e2.j("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    iVar.z();
                    arrayList.add(Float.valueOf(n10));
                    arrayList.add(Float.valueOf(n11));
                }
                zVar.f26877o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    zVar.f26877o[i11] = ((Float) it.next()).floatValue();
                    i11++;
                }
            }
        }
    }

    private static g.b N0(String str) {
        i iVar = new i(str);
        iVar.A();
        float n10 = iVar.n();
        iVar.z();
        float n11 = iVar.n();
        iVar.z();
        float n12 = iVar.n();
        iVar.z();
        float n13 = iVar.n();
        if (Float.isNaN(n10) || Float.isNaN(n11) || Float.isNaN(n12) || Float.isNaN(n13)) {
            throw new e2.j("Invalid viewBox definition - should have four numbers");
        }
        if (n12 < 0.0f) {
            throw new e2.j("Invalid viewBox. width cannot be negative");
        }
        if (n13 >= 0.0f) {
            return new g.b(n10, n11, n12, n13);
        }
        throw new e2.j("Invalid viewBox. height cannot be negative");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void O(g.q0 q0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 35) {
                q0Var.f26842p = o0(trim);
            } else if (i11 != 36) {
                switch (i11) {
                    case 12:
                        q0Var.f26839m = o0(trim);
                        break;
                    case 13:
                        q0Var.f26840n = o0(trim);
                        break;
                    case 14:
                        g.p o02 = o0(trim);
                        q0Var.f26841o = o02;
                        if (o02.g()) {
                            throw new e2.j("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                }
            } else {
                q0Var.f26843q = o0(trim);
            }
        }
    }

    private void O0(je.b bVar) {
        l("<path>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.v vVar = new g.v();
        vVar.f26824a = this.f26937a;
        vVar.f26825b = this.f26938b;
        D(vVar, bVar);
        S(vVar, bVar);
        W(vVar, bVar);
        C(vVar, bVar);
        L(vVar, bVar);
        this.f26938b.b(vVar);
    }

    private void P(g.b0 b0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                b0Var.f26686o = o0(trim);
            } else if (i11 == 2) {
                b0Var.f26687p = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                b0Var.f26688q = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <rect> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                b0Var.f26689r = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <rect> element. height cannot be negative");
                }
            } else if (i11 == 10) {
                g.p o04 = o0(trim);
                b0Var.f26690s = o04;
                if (o04.g()) {
                    throw new e2.j("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i11 != 11) {
                continue;
            } else {
                g.p o05 = o0(trim);
                b0Var.f26691t = o05;
                if (o05.g()) {
                    throw new e2.j("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void P0(je.b bVar) {
        l("<pattern>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.y yVar = new g.y();
        yVar.f26824a = this.f26937a;
        yVar.f26825b = this.f26938b;
        D(yVar, bVar);
        S(yVar, bVar);
        C(yVar, bVar);
        Y(yVar, bVar);
        M(yVar, bVar);
        this.f26938b.b(yVar);
        this.f26938b = yVar;
    }

    private void Q(g.f0 f0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                f0Var.f26782q = o0(trim);
            } else if (i11 == 2) {
                f0Var.f26783r = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                f0Var.f26784s = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <svg> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                f0Var.f26785t = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <svg> element. height cannot be negative");
                }
            } else if (i11 == 5) {
                f0Var.f26786u = trim;
            }
        }
    }

    private void Q0(je.b bVar) {
        l("<polygon>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.z a0Var = new g.a0();
        a0Var.f26824a = this.f26937a;
        a0Var.f26825b = this.f26938b;
        D(a0Var, bVar);
        S(a0Var, bVar);
        W(a0Var, bVar);
        C(a0Var, bVar);
        N(a0Var, bVar, "polygon");
        this.f26938b.b(a0Var);
    }

    private void R(g.d0 d0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            if (a.f26947b[g.a(bVar.a(i10)).ordinal()] == 37) {
                d0Var.f26701h = n0(trim);
            }
        }
    }

    private void R0(je.b bVar) {
        l("<polyline>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.z zVar = new g.z();
        zVar.f26824a = this.f26937a;
        zVar.f26825b = this.f26938b;
        D(zVar, bVar);
        S(zVar, bVar);
        W(zVar, bVar);
        C(zVar, bVar);
        N(zVar, bVar, "polyline");
        this.f26938b.b(zVar);
    }

    private void S(g.l0 l0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            if (trim.length() != 0) {
                int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
                if (i11 == 45) {
                    E0(l0Var, trim);
                } else if (i11 != 46) {
                    if (l0Var.f26816e == null) {
                        l0Var.f26816e = new g.e0();
                    }
                    S0(l0Var.f26816e, bVar.a(i10), bVar.e(i10).trim());
                } else {
                    l0Var.f26818g = e2.b.f(trim);
                }
            }
        }
    }

    static void S0(g.e0 e0Var, String str, String str2) {
        long j10;
        long j11;
        long j12;
        long j13;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            try {
                switch (a.f26947b[g.a(str).ordinal()]) {
                    case Place.TYPE_HEALTH /* 47 */:
                        g.o0 t02 = t0(str2);
                        e0Var.f26714b = t02;
                        if (t02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 1;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case 48:
                        g.e0.a e02 = e0(str2);
                        e0Var.f26715c = e02;
                        if (e02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 2;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_HOME_GOODS_STORE /* 49 */:
                        Float r02 = r0(str2);
                        e0Var.f26716d = r02;
                        if (r02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 4;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_HOSPITAL /* 50 */:
                        g.o0 t03 = t0(str2);
                        e0Var.f26717e = t03;
                        if (t03 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 8;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_INSURANCE_AGENCY /* 51 */:
                        Float r03 = r0(str2);
                        e0Var.f26718f = r03;
                        if (r03 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 16;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_JEWELRY_STORE /* 52 */:
                        e0Var.f26719g = o0(str2);
                        j12 = e0Var.f26713a;
                        j13 = 32;
                        e0Var.f26713a = j12 | j13;
                        break;
                    case Place.TYPE_LAUNDRY /* 53 */:
                        g.e0.c C0 = C0(str2);
                        e0Var.f26720h = C0;
                        if (C0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 64;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_LAWYER /* 54 */:
                        g.e0.d D0 = D0(str2);
                        e0Var.f26721i = D0;
                        if (D0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 128;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_LIBRARY /* 55 */:
                        e0Var.f26722j = Float.valueOf(f0(str2));
                        j12 = e0Var.f26713a;
                        j13 = 256;
                        e0Var.f26713a = j12 | j13;
                        break;
                    case Place.TYPE_LIQUOR_STORE /* 56 */:
                        j11 = 512;
                        if ("none".equals(str2)) {
                            e0Var.f26723k = null;
                        } else {
                            g.p[] B0 = B0(str2);
                            e0Var.f26723k = B0;
                            if (B0 == null) {
                            }
                        }
                        j10 = e0Var.f26713a;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_LOCAL_GOVERNMENT_OFFICE /* 57 */:
                        e0Var.f26724l = o0(str2);
                        j12 = e0Var.f26713a;
                        j13 = FileUtils.ONE_KB;
                        e0Var.f26713a = j12 | j13;
                        break;
                    case Place.TYPE_LOCKSMITH /* 58 */:
                        e0Var.f26725m = r0(str2);
                        j10 = e0Var.f26713a;
                        j11 = 2048;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_LODGING /* 59 */:
                        e0Var.f26726n = b0(str2);
                        j12 = e0Var.f26713a;
                        j13 = 4096;
                        e0Var.f26713a = j12 | j13;
                        break;
                    case Place.TYPE_MEAL_DELIVERY /* 60 */:
                        h0(e0Var, str2);
                        break;
                    case Place.TYPE_MEAL_TAKEAWAY /* 61 */:
                        List i02 = i0(str2);
                        e0Var.f26727o = i02;
                        if (i02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 8192;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_MOSQUE /* 62 */:
                        g.p j02 = j0(str2);
                        e0Var.f26728p = j02;
                        if (j02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 16384;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_MOVIE_RENTAL /* 63 */:
                        Integer l02 = l0(str2);
                        e0Var.f26729q = l02;
                        if (l02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 32768;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case 64:
                        g.e0.b k02 = k0(str2);
                        e0Var.f26730r = k02;
                        if (k02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 65536;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_MOVING_COMPANY /* 65 */:
                        g.e0.EnumC0197g H0 = H0(str2);
                        e0Var.f26731s = H0;
                        if (H0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 131072;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_MUSEUM /* 66 */:
                        g.e0.h I0 = I0(str2);
                        e0Var.f26732t = I0;
                        if (I0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 68719476736L;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_NIGHT_CLUB /* 67 */:
                        g.e0.f G0 = G0(str2);
                        e0Var.f26733u = G0;
                        if (G0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 262144;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_PAINTER /* 68 */:
                        Boolean s02 = s0(str2);
                        e0Var.f26734v = s02;
                        if (s02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 524288;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_PARK /* 69 */:
                        String m02 = m0(str2, str);
                        e0Var.f26736x = m02;
                        e0Var.f26737y = m02;
                        e0Var.f26738z = m02;
                        j10 = e0Var.f26713a;
                        j11 = 14680064;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_PARKING /* 70 */:
                        e0Var.f26736x = m0(str2, str);
                        j10 = e0Var.f26713a;
                        j11 = 2097152;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_PET_STORE /* 71 */:
                        e0Var.f26737y = m0(str2, str);
                        j10 = e0Var.f26713a;
                        j11 = 4194304;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_PHARMACY /* 72 */:
                        e0Var.f26738z = m0(str2, str);
                        j10 = e0Var.f26713a;
                        j11 = 8388608;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_PHYSIOTHERAPIST /* 73 */:
                        if (str2.indexOf(124) < 0) {
                            if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                                e0Var.A = Boolean.valueOf(!str2.equals("none"));
                                j10 = e0Var.f26713a;
                                j11 = 16777216;
                                e0Var.f26713a = j10 | j11;
                                break;
                            }
                        }
                        break;
                    case Place.TYPE_PLACE_OF_WORSHIP /* 74 */:
                        if (str2.indexOf(124) < 0) {
                            if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                                e0Var.B = Boolean.valueOf(str2.equals("visible"));
                                j10 = e0Var.f26713a;
                                j11 = 33554432;
                                e0Var.f26713a = j10 | j11;
                                break;
                            }
                        }
                        break;
                    case Place.TYPE_PLUMBER /* 75 */:
                        if (str2.equals("currentColor")) {
                            e0Var.C = g.C0198g.a();
                        } else {
                            e0Var.C = b0(str2);
                        }
                        j10 = e0Var.f26713a;
                        j11 = 67108864;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case 76:
                        e0Var.D = r0(str2);
                        j10 = e0Var.f26713a;
                        j11 = 134217728;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_POST_OFFICE /* 77 */:
                        g.c a02 = a0(str2);
                        e0Var.f26735w = a02;
                        if (a02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = FileUtils.ONE_MB;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_REAL_ESTATE_AGENCY /* 78 */:
                        e0Var.E = m0(str2, str);
                        j10 = e0Var.f26713a;
                        j11 = 268435456;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_RESTAURANT /* 79 */:
                        e0Var.F = e0(str2);
                        j10 = e0Var.f26713a;
                        j11 = 536870912;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_ROOFING_CONTRACTOR /* 80 */:
                        e0Var.G = m0(str2, str);
                        j10 = e0Var.f26713a;
                        j11 = FileUtils.ONE_GB;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_RV_PARK /* 81 */:
                        if (str2.equals("currentColor")) {
                            e0Var.H = g.C0198g.a();
                        } else {
                            e0Var.H = b0(str2);
                        }
                        j10 = e0Var.f26713a;
                        j11 = 2147483648L;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_SCHOOL /* 82 */:
                        e0Var.I = r0(str2);
                        j10 = e0Var.f26713a;
                        j11 = 4294967296L;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_SHOE_STORE /* 83 */:
                        if (str2.equals("currentColor")) {
                            e0Var.J = g.C0198g.a();
                        } else {
                            e0Var.J = b0(str2);
                        }
                        j10 = e0Var.f26713a;
                        j11 = 8589934592L;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_SHOPPING_MALL /* 84 */:
                        e0Var.K = r0(str2);
                        j10 = e0Var.f26713a;
                        j11 = 17179869184L;
                        e0Var.f26713a = j10 | j11;
                        break;
                    case Place.TYPE_SPA /* 85 */:
                        g.e0.i M0 = M0(str2);
                        e0Var.L = M0;
                        if (M0 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 34359738368L;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                    case Place.TYPE_STADIUM /* 86 */:
                        g.e0.e y02 = y0(str2);
                        e0Var.M = y02;
                        if (y02 != null) {
                            j10 = e0Var.f26713a;
                            j11 = 137438953472L;
                            e0Var.f26713a = j10 | j11;
                            break;
                        }
                        break;
                }
            } catch (e2.j unused) {
            }
        } catch (e2.j e10) {
            Log.w("SVGParser", e10.getMessage());
        }
    }

    private void T(g.u0 u0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            if (a.f26947b[g.a(bVar.a(i10)).ordinal()] == 6 && ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10)))) {
                u0Var.f26859o = trim;
            }
        }
    }

    private void T0(je.b bVar) {
        l("<radialGradient>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.q0 q0Var = new g.q0();
        q0Var.f26824a = this.f26937a;
        q0Var.f26825b = this.f26938b;
        D(q0Var, bVar);
        S(q0Var, bVar);
        F(q0Var, bVar);
        O(q0Var, bVar);
        this.f26938b.b(q0Var);
        this.f26938b = q0Var;
    }

    private void U(g.z0 z0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 != 6) {
                if (i11 == 39) {
                    z0Var.f26879p = o0(trim);
                }
            } else if ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10))) {
                z0Var.f26878o = trim;
            }
        }
    }

    private void U0(je.b bVar) {
        l("<rect>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.b0 b0Var = new g.b0();
        b0Var.f26824a = this.f26937a;
        b0Var.f26825b = this.f26938b;
        D(b0Var, bVar);
        S(b0Var, bVar);
        W(b0Var, bVar);
        C(b0Var, bVar);
        P(b0Var, bVar);
        this.f26938b.b(b0Var);
    }

    private void V(g.a1 a1Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                a1Var.f26678o = p0(trim);
            } else if (i11 == 2) {
                a1Var.f26679p = p0(trim);
            } else if (i11 == 19) {
                a1Var.f26680q = p0(trim);
            } else if (i11 == 20) {
                a1Var.f26681r = p0(trim);
            }
        }
    }

    private void V0(je.b bVar) {
        l("<solidColor>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.c0 c0Var = new g.c0();
        c0Var.f26824a = this.f26937a;
        c0Var.f26825b = this.f26938b;
        D(c0Var, bVar);
        S(c0Var, bVar);
        this.f26938b.b(c0Var);
        this.f26938b = c0Var;
    }

    private void W(g.n nVar, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            if (g.a(bVar.a(i10)) == g.transform) {
                nVar.j(J0(bVar.e(i10)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W0() {
        this.f26937a = new e2.g();
    }

    private void X(g.e1 e1Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 1) {
                e1Var.f26775q = o0(trim);
            } else if (i11 == 2) {
                e1Var.f26776r = o0(trim);
            } else if (i11 == 3) {
                g.p o02 = o0(trim);
                e1Var.f26777s = o02;
                if (o02.g()) {
                    throw new e2.j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                g.p o03 = o0(trim);
                e1Var.f26778t = o03;
                if (o03.g()) {
                    throw new e2.j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 == 6 && ("".equals(bVar.d(i10)) || "http://www.w3.org/1999/xlink".equals(bVar.d(i10)))) {
                e1Var.f26774p = trim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(String str, String str2, String str3, je.b bVar) {
        if (this.f26939c) {
            this.f26940d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h a10 = h.a(str2);
            switch (a.f26946a[a10.ordinal()]) {
                case 1:
                    a1(bVar);
                    break;
                case 2:
                case 3:
                    q(bVar);
                    break;
                case 4:
                    m(bVar);
                    break;
                case 5:
                    i1(bVar);
                    break;
                case 6:
                    O0(bVar);
                    break;
                case 7:
                    U0(bVar);
                    break;
                case 8:
                    i(bVar);
                    break;
                case 9:
                    n(bVar);
                    break;
                case 10:
                    v(bVar);
                    break;
                case 11:
                    R0(bVar);
                    break;
                case 12:
                    Q0(bVar);
                    break;
                case 13:
                    d1(bVar);
                    break;
                case 14:
                    h1(bVar);
                    break;
                case 15:
                    g1(bVar);
                    break;
                case 16:
                    k1(bVar);
                    break;
                case 17:
                    b1(bVar);
                    break;
                case 18:
                    x(bVar);
                    break;
                case 19:
                    w(bVar);
                    break;
                case 20:
                    T0(bVar);
                    break;
                case 21:
                    Y0(bVar);
                    break;
                case 22:
                case 23:
                    this.f26941e = true;
                    this.f26942f = a10;
                    break;
                case 24:
                    k(bVar);
                    break;
                case Place.TYPE_CLOTHING_STORE /* 25 */:
                    f1(bVar);
                    break;
                case Place.TYPE_CONVENIENCE_STORE /* 26 */:
                    P0(bVar);
                    break;
                case Place.TYPE_COURTHOUSE /* 27 */:
                    u(bVar);
                    break;
                case Place.TYPE_DENTIST /* 28 */:
                    j1(bVar);
                    break;
                case Place.TYPE_DEPARTMENT_STORE /* 29 */:
                    y(bVar);
                    break;
                case Place.TYPE_DOCTOR /* 30 */:
                    Z0(bVar);
                    break;
                case Place.TYPE_ELECTRICIAN /* 31 */:
                    V0(bVar);
                    break;
                default:
                    this.f26939c = true;
                    this.f26940d = 1;
                    break;
            }
        }
    }

    private void Y(g.r0 r0Var, je.b bVar) {
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 7) {
                w0(r0Var, trim);
            } else if (i11 == 87) {
                r0Var.f26850p = N0(trim);
            }
        }
    }

    private void Y0(je.b bVar) {
        l("<stop>", new Object[0]);
        g.j0 j0Var = this.f26938b;
        if (j0Var == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.j)) {
            throw new e2.j("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        g.d0 d0Var = new g.d0();
        d0Var.f26824a = this.f26937a;
        d0Var.f26825b = this.f26938b;
        D(d0Var, bVar);
        S(d0Var, bVar);
        R(d0Var, bVar);
        this.f26938b.b(d0Var);
        this.f26938b = d0Var;
    }

    private void Z(String str) {
        this.f26937a.a(new e2.b(b.f.screen, b.u.Document).d(str));
    }

    private void Z0(je.b bVar) {
        l("<style>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean z10 = true;
        for (int i10 = 0; i10 < bVar.getLength(); i10++) {
            String trim = bVar.e(i10).trim();
            int i11 = a.f26947b[g.a(bVar.a(i10)).ordinal()];
            if (i11 == 88) {
                z10 = trim.equals("text/css");
            } else if (i11 == 89) {
                str = trim;
            }
        }
        if (z10 && e2.b.b(str, b.f.screen)) {
            this.f26944h = true;
        } else {
            this.f26939c = true;
            this.f26940d = 1;
        }
    }

    private static g.c a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        i iVar = new i(str.substring(5));
        iVar.A();
        g.p q02 = q0(iVar);
        iVar.z();
        g.p q03 = q0(iVar);
        iVar.z();
        g.p q04 = q0(iVar);
        iVar.z();
        g.p q05 = q0(iVar);
        iVar.A();
        if (iVar.f(PolyshapeWriter.KEY_ARG_END) || iVar.h()) {
            return new g.c(q02, q03, q04, q05);
        }
        return null;
    }

    private void a1(je.b bVar) {
        l("<svg>", new Object[0]);
        g.f0 f0Var = new g.f0();
        f0Var.f26824a = this.f26937a;
        f0Var.f26825b = this.f26938b;
        D(f0Var, bVar);
        S(f0Var, bVar);
        C(f0Var, bVar);
        Y(f0Var, bVar);
        Q(f0Var, bVar);
        g.j0 j0Var = this.f26938b;
        if (j0Var == null) {
            this.f26937a.s(f0Var);
        } else {
            j0Var.b(f0Var);
        }
        this.f26938b = f0Var;
    }

    private static g.f b0(String str) {
        if (str.charAt(0) == '#') {
            e2.c b10 = e2.c.b(str, 1, str.length());
            if (b10 == null) {
                throw new e2.j("Bad hex colour value: " + str);
            }
            int a10 = b10.a();
            if (a10 == 4) {
                int d10 = b10.d();
                int i10 = d10 & 3840;
                int i11 = d10 & 240;
                int i12 = d10 & 15;
                return new g.f(i12 | (i10 << 8) | (-16777216) | (i10 << 12) | (i11 << 8) | (i11 << 4) | (i12 << 4));
            }
            if (a10 == 5) {
                int d11 = b10.d();
                int i13 = 61440 & d11;
                int i14 = d11 & 3840;
                int i15 = d11 & 240;
                int i16 = d11 & 15;
                return new g.f((i16 << 24) | (i16 << 28) | (i13 << 8) | (i13 << 4) | (i14 << 4) | i14 | i15 | (i15 >> 4));
            }
            if (a10 == 7) {
                return new g.f(b10.d() | (-16777216));
            }
            if (a10 == 9) {
                return new g.f((b10.d() >>> 8) | (b10.d() << 24));
            }
            throw new e2.j("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean startsWith = lowerCase.startsWith("rgba(");
        if (!startsWith && !lowerCase.startsWith("rgb(")) {
            boolean startsWith2 = lowerCase.startsWith("hsla(");
            if (!startsWith2 && !lowerCase.startsWith("hsl(")) {
                return c0(lowerCase);
            }
            i iVar = new i(str.substring(startsWith2 ? 5 : 4));
            iVar.A();
            float n10 = iVar.n();
            float d12 = iVar.d(n10);
            if (!Float.isNaN(d12)) {
                iVar.f('%');
            }
            float d13 = iVar.d(d12);
            if (!Float.isNaN(d13)) {
                iVar.f('%');
            }
            if (!startsWith2) {
                iVar.A();
                if (!Float.isNaN(d13) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                    return new g.f(s(n10, d12, d13) | (-16777216));
                }
                throw new e2.j("Bad hsl() colour value: " + str);
            }
            float d14 = iVar.d(d13);
            iVar.A();
            if (!Float.isNaN(d14) && iVar.f(PolyshapeWriter.KEY_ARG_END)) {
                return new g.f((j(d14 * 256.0f) << 24) | s(n10, d12, d13));
            }
            throw new e2.j("Bad hsla() colour value: " + str);
        }
        i iVar2 = new i(str.substring(startsWith ? 5 : 4));
        iVar2.A();
        float n11 = iVar2.n();
        if (!Float.isNaN(n11) && iVar2.f('%')) {
            n11 = (n11 * 256.0f) / 100.0f;
        }
        float d15 = iVar2.d(n11);
        if (!Float.isNaN(d15) && iVar2.f('%')) {
            d15 = (d15 * 256.0f) / 100.0f;
        }
        float d16 = iVar2.d(d15);
        if (!Float.isNaN(d16) && iVar2.f('%')) {
            d16 = (d16 * 256.0f) / 100.0f;
        }
        if (!startsWith) {
            iVar2.A();
            if (!Float.isNaN(d16) && iVar2.f(PolyshapeWriter.KEY_ARG_END)) {
                return new g.f((j(n11) << 16) | (-16777216) | (j(d15) << 8) | j(d16));
            }
            throw new e2.j("Bad rgb() colour value: " + str);
        }
        float d17 = iVar2.d(d16);
        iVar2.A();
        if (!Float.isNaN(d17) && iVar2.f(PolyshapeWriter.KEY_ARG_END)) {
            return new g.f((j(d17 * 256.0f) << 24) | (j(n11) << 16) | (j(d15) << 8) | j(d16));
        }
        throw new e2.j("Bad rgba() colour value: " + str);
    }

    private void b1(je.b bVar) {
        l("<symbol>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.r0 t0Var = new g.t0();
        t0Var.f26824a = this.f26937a;
        t0Var.f26825b = this.f26938b;
        D(t0Var, bVar);
        S(t0Var, bVar);
        C(t0Var, bVar);
        Y(t0Var, bVar);
        this.f26938b.b(t0Var);
        this.f26938b = t0Var;
    }

    private static g.f c0(String str) {
        Integer a10 = c.a(str);
        if (a10 != null) {
            return new g.f(a10.intValue());
        }
        throw new e2.j("Invalid colour keyword: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c1(String str) {
        StringBuilder sb2;
        if (this.f26939c) {
            return;
        }
        if (this.f26941e) {
            if (this.f26943g == null) {
                this.f26943g = new StringBuilder(str.length());
            }
            sb2 = this.f26943g;
        } else if (!this.f26944h) {
            if (this.f26938b instanceof g.y0) {
                h(str);
                return;
            }
            return;
        } else {
            if (this.f26945i == null) {
                this.f26945i = new StringBuilder(str.length());
            }
            sb2 = this.f26945i;
        }
        sb2.append(str);
    }

    private static g.o0 d0(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return g.f.f26780c;
        }
        if (str.equals("currentColor")) {
            return g.C0198g.a();
        }
        try {
            return b0(str);
        } catch (e2.j unused) {
            return null;
        }
    }

    private void d1(je.b bVar) {
        l("<text>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.w0 w0Var = new g.w0();
        w0Var.f26824a = this.f26937a;
        w0Var.f26825b = this.f26938b;
        D(w0Var, bVar);
        S(w0Var, bVar);
        W(w0Var, bVar);
        C(w0Var, bVar);
        V(w0Var, bVar);
        this.f26938b.b(w0Var);
        this.f26938b = w0Var;
    }

    private static g.e0.a e0(String str) {
        if ("nonzero".equals(str)) {
            return g.e0.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return g.e0.a.EvenOdd;
        }
        return null;
    }

    private void e1(char[] cArr, int i10, int i11) {
        StringBuilder sb2;
        if (this.f26939c) {
            return;
        }
        if (this.f26941e) {
            if (this.f26943g == null) {
                this.f26943g = new StringBuilder(i11);
            }
            sb2 = this.f26943g;
        } else if (!this.f26944h) {
            if (this.f26938b instanceof g.y0) {
                h(new String(cArr, i10, i11));
                return;
            }
            return;
        } else {
            if (this.f26945i == null) {
                this.f26945i = new StringBuilder(i11);
            }
            sb2 = this.f26945i;
        }
        sb2.append(cArr, i10, i11);
    }

    private static float f0(String str) {
        int length = str.length();
        if (length != 0) {
            return g0(str, 0, length);
        }
        throw new e2.j("Invalid float value (empty string)");
    }

    private void f1(je.b bVar) {
        l("<textPath>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.z0 z0Var = new g.z0();
        z0Var.f26824a = this.f26937a;
        z0Var.f26825b = this.f26938b;
        D(z0Var, bVar);
        S(z0Var, bVar);
        C(z0Var, bVar);
        U(z0Var, bVar);
        this.f26938b.b(z0Var);
        this.f26938b = z0Var;
        g.j0 j0Var = z0Var.f26825b;
        z0Var.o(j0Var instanceof g.b1 ? (g.b1) j0Var : ((g.x0) j0Var).g());
    }

    private static float g0(String str, int i10, int i11) {
        float b10 = new e2.d().b(str, i10, i11);
        if (!Float.isNaN(b10)) {
            return b10;
        }
        throw new e2.j("Invalid float value: " + str);
    }

    private void g1(je.b bVar) {
        l("<tref>", new Object[0]);
        g.j0 j0Var = this.f26938b;
        if (j0Var == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.y0)) {
            throw new e2.j("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        g.u0 u0Var = new g.u0();
        u0Var.f26824a = this.f26937a;
        u0Var.f26825b = this.f26938b;
        D(u0Var, bVar);
        S(u0Var, bVar);
        C(u0Var, bVar);
        T(u0Var, bVar);
        this.f26938b.b(u0Var);
        g.j0 j0Var2 = u0Var.f26825b;
        u0Var.o(j0Var2 instanceof g.b1 ? (g.b1) j0Var2 : ((g.x0) j0Var2).g());
    }

    private void h(String str) {
        g.h0 h0Var = (g.h0) this.f26938b;
        int size = h0Var.f26788i.size();
        g.n0 n0Var = size == 0 ? null : (g.n0) h0Var.f26788i.get(size - 1);
        if (!(n0Var instanceof g.c1)) {
            this.f26938b.b(new g.c1(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        g.c1 c1Var = (g.c1) n0Var;
        sb2.append(c1Var.f26696c);
        sb2.append(str);
        c1Var.f26696c = sb2.toString();
    }

    private static void h0(g.e0 e0Var, String str) {
        String s10;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            i iVar = new i(str);
            Integer num = null;
            g.e0.b bVar = null;
            String str2 = null;
            while (true) {
                s10 = iVar.s('/');
                iVar.A();
                if (s10 != null) {
                    if (num != null && bVar != null) {
                        break;
                    }
                    if (!s10.equals("normal") && (num != null || (num = e.a(s10)) == null)) {
                        if (bVar != null || (bVar = k0(s10)) == null) {
                            if (str2 != null || !s10.equals("small-caps")) {
                                break;
                            } else {
                                str2 = s10;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            g.p j02 = j0(s10);
            if (iVar.f('/')) {
                iVar.A();
                String r10 = iVar.r();
                if (r10 != null) {
                    try {
                        o0(r10);
                    } catch (e2.j unused) {
                        return;
                    }
                }
                iVar.A();
            }
            e0Var.f26727o = i0(iVar.y());
            e0Var.f26728p = j02;
            e0Var.f26729q = Integer.valueOf(num == null ? HttpStatusCodes.STATUS_CODE_BAD_REQUEST : num.intValue());
            if (bVar == null) {
                bVar = g.e0.b.Normal;
            }
            e0Var.f26730r = bVar;
            e0Var.f26713a |= 122880;
        }
    }

    private void h1(je.b bVar) {
        l("<tspan>", new Object[0]);
        g.j0 j0Var = this.f26938b;
        if (j0Var == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof g.y0)) {
            throw new e2.j("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        g.v0 v0Var = new g.v0();
        v0Var.f26824a = this.f26937a;
        v0Var.f26825b = this.f26938b;
        D(v0Var, bVar);
        S(v0Var, bVar);
        C(v0Var, bVar);
        V(v0Var, bVar);
        this.f26938b.b(v0Var);
        this.f26938b = v0Var;
        g.j0 j0Var2 = v0Var.f26825b;
        v0Var.o(j0Var2 instanceof g.b1 ? (g.b1) j0Var2 : ((g.x0) j0Var2).g());
    }

    private void i(je.b bVar) {
        l("<circle>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.d dVar = new g.d();
        dVar.f26824a = this.f26937a;
        dVar.f26825b = this.f26938b;
        D(dVar, bVar);
        S(dVar, bVar);
        W(dVar, bVar);
        C(dVar, bVar);
        A(dVar, bVar);
        this.f26938b.b(dVar);
    }

    private static List i0(String str) {
        i iVar = new i(str);
        ArrayList arrayList = null;
        do {
            String q10 = iVar.q();
            if (q10 == null) {
                q10 = iVar.u(',');
            }
            if (q10 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(q10);
            iVar.z();
        } while (!iVar.h());
        return arrayList;
    }

    private void i1(je.b bVar) {
        l("<use>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.e1 e1Var = new g.e1();
        e1Var.f26824a = this.f26937a;
        e1Var.f26825b = this.f26938b;
        D(e1Var, bVar);
        S(e1Var, bVar);
        W(e1Var, bVar);
        C(e1Var, bVar);
        X(e1Var, bVar);
        this.f26938b.b(e1Var);
        this.f26938b = e1Var;
    }

    private static int j(float f10) {
        if (f10 < 0.0f) {
            return 0;
        }
        return f10 > 255.0f ? j3.f23711c : Math.round(f10);
    }

    private static g.p j0(String str) {
        try {
            g.p a10 = d.a(str);
            return a10 == null ? o0(str) : a10;
        } catch (e2.j unused) {
            return null;
        }
    }

    private void j1(je.b bVar) {
        l("<view>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.r0 f1Var = new g.f1();
        f1Var.f26824a = this.f26937a;
        f1Var.f26825b = this.f26938b;
        D(f1Var, bVar);
        C(f1Var, bVar);
        Y(f1Var, bVar);
        this.f26938b.b(f1Var);
        this.f26938b = f1Var;
    }

    private void k(je.b bVar) {
        l("<clipPath>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.e eVar = new g.e();
        eVar.f26824a = this.f26937a;
        eVar.f26825b = this.f26938b;
        D(eVar, bVar);
        S(eVar, bVar);
        W(eVar, bVar);
        C(eVar, bVar);
        B(eVar, bVar);
        this.f26938b.b(eVar);
        this.f26938b = eVar;
    }

    private static g.e0.b k0(String str) {
        str.hashCode();
        switch (str) {
            case "oblique":
                return g.e0.b.Oblique;
            case "italic":
                return g.e0.b.Italic;
            case "normal":
                return g.e0.b.Normal;
            default:
                return null;
        }
    }

    private void k1(je.b bVar) {
        l("<switch>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.s0 s0Var = new g.s0();
        s0Var.f26824a = this.f26937a;
        s0Var.f26825b = this.f26938b;
        D(s0Var, bVar);
        S(s0Var, bVar);
        W(s0Var, bVar);
        C(s0Var, bVar);
        this.f26938b.b(s0Var);
        this.f26938b = s0Var;
    }

    private void l(String str, Object... objArr) {
    }

    private static Integer l0(String str) {
        return e.a(str);
    }

    private void m(je.b bVar) {
        l("<defs>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.h hVar = new g.h();
        hVar.f26824a = this.f26937a;
        hVar.f26825b = this.f26938b;
        D(hVar, bVar);
        S(hVar, bVar);
        W(hVar, bVar);
        this.f26938b.b(hVar);
        this.f26938b = hVar;
    }

    private static String m0(String str, String str2) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return (str.endsWith(")") ? str.substring(4, str.length() - 1) : str.substring(4)).trim();
        }
        return null;
    }

    private void n(je.b bVar) {
        l("<ellipse>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.i iVar = new g.i();
        iVar.f26824a = this.f26937a;
        iVar.f26825b = this.f26938b;
        D(iVar, bVar);
        S(iVar, bVar);
        W(iVar, bVar);
        C(iVar, bVar);
        E(iVar, bVar);
        this.f26938b.b(iVar);
    }

    private Float n0(String str) {
        if (str.length() == 0) {
            throw new e2.j("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z10 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z10 = false;
        }
        try {
            float g02 = g0(str, 0, length);
            float f10 = 100.0f;
            if (z10) {
                g02 /= 100.0f;
            }
            if (g02 < 0.0f) {
                f10 = 0.0f;
            } else if (g02 <= 100.0f) {
                f10 = g02;
            }
            return Float.valueOf(f10);
        } catch (NumberFormatException e10) {
            throw new e2.j("Invalid offset value in <stop>: " + str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
    }

    static g.p o0(String str) {
        if (str.length() == 0) {
            throw new e2.j("Invalid length value (empty string)");
        }
        int length = str.length();
        g.d1 d1Var = g.d1.px;
        char charAt = str.charAt(length - 1);
        if (charAt == '%') {
            length--;
            d1Var = g.d1.percent;
        } else if (length > 2 && Character.isLetter(charAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d1Var = g.d1.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new e2.j("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new g.p(g0(str, 0, length), d1Var);
        } catch (NumberFormatException e10) {
            throw new e2.j("Invalid length value: " + str, e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(String str, String str2, String str3) {
        if (this.f26939c) {
            int i10 = this.f26940d - 1;
            this.f26940d = i10;
            if (i10 == 0) {
                this.f26939c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i11 = a.f26946a[h.a(str2).ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 4 && i11 != 5 && i11 != 13 && i11 != 14) {
                switch (i11) {
                    case 22:
                    case 23:
                        this.f26941e = false;
                        StringBuilder sb2 = this.f26943g;
                        if (sb2 != null) {
                            h hVar = this.f26942f;
                            if (hVar == h.title) {
                                this.f26937a.t(sb2.toString());
                            } else if (hVar == h.desc) {
                                this.f26937a.r(sb2.toString());
                            }
                            this.f26943g.setLength(0);
                            break;
                        }
                        break;
                    case Place.TYPE_DOCTOR /* 30 */:
                        StringBuilder sb3 = this.f26945i;
                        if (sb3 != null) {
                            this.f26944h = false;
                            Z(sb3.toString());
                            this.f26945i.setLength(0);
                            break;
                        }
                        break;
                }
                return;
            }
            this.f26938b = ((g.n0) this.f26938b).f26825b;
        }
    }

    private static List p0(String str) {
        if (str.length() == 0) {
            throw new e2.j("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        i iVar = new i(str);
        iVar.A();
        while (!iVar.h()) {
            float n10 = iVar.n();
            if (Float.isNaN(n10)) {
                throw new e2.j("Invalid length list value: " + iVar.b());
            }
            g.d1 v10 = iVar.v();
            if (v10 == null) {
                v10 = g.d1.px;
            }
            arrayList.add(new g.p(n10, v10));
            iVar.z();
        }
        return arrayList;
    }

    private void q(je.b bVar) {
        l("<g>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.m mVar = new g.m();
        mVar.f26824a = this.f26937a;
        mVar.f26825b = this.f26938b;
        D(mVar, bVar);
        S(mVar, bVar);
        W(mVar, bVar);
        C(mVar, bVar);
        this.f26938b.b(mVar);
        this.f26938b = mVar;
    }

    private static g.p q0(i iVar) {
        return iVar.g("auto") ? new g.p(0.0f) : iVar.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(String str, Map map) {
        if (str.equals("xml-stylesheet")) {
            e2.g.h();
        }
    }

    private static Float r0(String str) {
        try {
            float f02 = f0(str);
            if (f02 < 0.0f) {
                f02 = 0.0f;
            } else if (f02 > 1.0f) {
                f02 = 1.0f;
            }
            return Float.valueOf(f02);
        } catch (e2.j unused) {
            return null;
        }
    }

    private static int s(float f10, float f11, float f12) {
        float f13 = f10 % 360.0f;
        if (f10 < 0.0f) {
            f13 += 360.0f;
        }
        float f14 = f13 / 60.0f;
        float f15 = f11 / 100.0f;
        float f16 = f12 / 100.0f;
        if (f15 < 0.0f) {
            f15 = 0.0f;
        } else if (f15 > 1.0f) {
            f15 = 1.0f;
        }
        float f17 = f16 >= 0.0f ? f16 > 1.0f ? 1.0f : f16 : 0.0f;
        float f18 = f17 <= 0.5f ? (f15 + 1.0f) * f17 : (f17 + f15) - (f15 * f17);
        float f19 = (f17 * 2.0f) - f18;
        return j(t(f19, f18, f14 - 2.0f) * 256.0f) | (j(t(f19, f18, f14 + 2.0f) * 256.0f) << 16) | (j(t(f19, f18, f14) * 256.0f) << 8);
    }

    private static Boolean s0(String str) {
        str.hashCode();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static float t(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            f13 = (f11 - f10) * f12;
        } else {
            if (f12 < 3.0f) {
                return f11;
            }
            if (f12 >= 4.0f) {
                return f10;
            }
            f13 = (f11 - f10) * (4.0f - f12);
        }
        return f13 + f10;
    }

    private static g.o0 t0(String str) {
        if (!str.startsWith("url(")) {
            return d0(str);
        }
        int indexOf = str.indexOf(")");
        if (indexOf == -1) {
            return new g.u(str.substring(4).trim(), null);
        }
        String trim = str.substring(4, indexOf).trim();
        String trim2 = str.substring(indexOf + 1).trim();
        return new g.u(trim, trim2.length() > 0 ? d0(trim2) : null);
    }

    private void u(je.b bVar) {
        l("<image>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.o oVar = new g.o();
        oVar.f26824a = this.f26937a;
        oVar.f26825b = this.f26938b;
        D(oVar, bVar);
        S(oVar, bVar);
        W(oVar, bVar);
        C(oVar, bVar);
        G(oVar, bVar);
        this.f26938b.b(oVar);
        this.f26938b = oVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0056, code lost:
    
        r0.append("Bad path coords for ");
        r0.append((char) r12);
        r0.append(" path segment");
        android.util.Log.e("SVGParser", r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01fd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static g.w u0(String str) {
        StringBuilder sb2;
        float n10;
        float d10;
        float d11;
        float f10;
        float f11;
        float f12;
        g.w wVar;
        float d12;
        float d13;
        i iVar = new i(str);
        g.w wVar2 = new g.w();
        if (iVar.h()) {
            return wVar2;
        }
        int intValue = iVar.l().intValue();
        int i10 = 109;
        if (intValue != 77 && intValue != 109) {
            return wVar2;
        }
        int i11 = intValue;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        while (true) {
            iVar.A();
            switch (i11) {
                case Place.TYPE_MOVING_COMPANY /* 65 */:
                case 97:
                    float n11 = iVar.n();
                    float d14 = iVar.d(n11);
                    float d15 = iVar.d(d14);
                    Boolean c10 = iVar.c(Float.valueOf(d15));
                    Boolean c11 = iVar.c(c10);
                    float e10 = iVar.e(c11);
                    float d16 = iVar.d(e10);
                    if (!Float.isNaN(d16) && n11 >= 0.0f && d14 >= 0.0f) {
                        if (i11 == 97) {
                            e10 += f13;
                            d16 += f15;
                        }
                        wVar2.d(n11, d14, d15, c10.booleanValue(), c11.booleanValue(), e10, d16);
                        f13 = e10;
                        f14 = f13;
                        f15 = d16;
                        f16 = f15;
                        iVar.z();
                        if (!iVar.h()) {
                            break;
                        } else {
                            if (iVar.i()) {
                                i11 = iVar.l().intValue();
                            }
                            i10 = 109;
                        }
                    }
                    break;
                case Place.TYPE_NIGHT_CLUB /* 67 */:
                case 99:
                    n10 = iVar.n();
                    float d17 = iVar.d(n10);
                    float d18 = iVar.d(d17);
                    float d19 = iVar.d(d18);
                    d10 = iVar.d(d19);
                    d11 = iVar.d(d10);
                    if (Float.isNaN(d11)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 99) {
                            d10 += f13;
                            d11 += f15;
                            n10 += f13;
                            d17 += f15;
                            d18 += f13;
                            d19 += f15;
                        }
                        f10 = d17;
                        f11 = d18;
                        f12 = d19;
                        wVar = wVar2;
                        wVar.c(n10, f10, f11, f12, d10, d11);
                        f14 = f11;
                        f13 = d10;
                        f16 = f12;
                        f15 = d11;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_PHARMACY /* 72 */:
                case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                    float n12 = iVar.n();
                    if (Float.isNaN(n12)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 104) {
                            n12 += f13;
                        }
                        f13 = n12;
                        wVar2.e(f13, f15);
                        f14 = f13;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case 76:
                case 108:
                    float n13 = iVar.n();
                    float d20 = iVar.d(n13);
                    if (Float.isNaN(d20)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 108) {
                            n13 += f13;
                            d20 += f15;
                        }
                        f13 = n13;
                        f15 = d20;
                        wVar2.e(f13, f15);
                        f14 = f13;
                        f16 = f15;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_POST_OFFICE /* 77 */:
                case 109:
                    float n14 = iVar.n();
                    float d21 = iVar.d(n14);
                    if (Float.isNaN(d21)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == i10 && !wVar2.i()) {
                            n14 += f13;
                            d21 += f15;
                        }
                        f13 = n14;
                        f15 = d21;
                        wVar2.b(f13, f15);
                        f14 = f13;
                        f17 = f14;
                        f16 = f15;
                        f18 = f16;
                        i11 = i11 != i10 ? 76 : 108;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_RV_PARK /* 81 */:
                case 113:
                    f14 = iVar.n();
                    f16 = iVar.d(f14);
                    d12 = iVar.d(f16);
                    d13 = iVar.d(d12);
                    if (Float.isNaN(d13)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 113) {
                            d12 += f13;
                            d13 += f15;
                            f14 += f13;
                            f16 += f15;
                        }
                        f13 = d12;
                        f15 = d13;
                        wVar2.a(f14, f16, f13, f15);
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_SHOE_STORE /* 83 */:
                case 115:
                    n10 = (f13 * 2.0f) - f14;
                    float f19 = (2.0f * f15) - f16;
                    float n15 = iVar.n();
                    float d22 = iVar.d(n15);
                    d10 = iVar.d(d22);
                    d11 = iVar.d(d10);
                    if (Float.isNaN(d11)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 115) {
                            d10 += f13;
                            d11 += f15;
                            n15 += f13;
                            d22 += f15;
                        }
                        f11 = n15;
                        f12 = d22;
                        wVar = wVar2;
                        f10 = f19;
                        wVar.c(n10, f10, f11, f12, d10, d11);
                        f14 = f11;
                        f13 = d10;
                        f16 = f12;
                        f15 = d11;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_SHOPPING_MALL /* 84 */:
                case 116:
                    f14 = (f13 * 2.0f) - f14;
                    f16 = (2.0f * f15) - f16;
                    d12 = iVar.n();
                    d13 = iVar.d(d12);
                    if (Float.isNaN(d13)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 116) {
                            d12 += f13;
                            d13 += f15;
                        }
                        f13 = d12;
                        f15 = d13;
                        wVar2.a(f14, f16, f13, f15);
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_STADIUM /* 86 */:
                case 118:
                    float n16 = iVar.n();
                    if (Float.isNaN(n16)) {
                        sb2 = new StringBuilder();
                        break;
                    } else {
                        if (i11 == 118) {
                            n16 += f15;
                        }
                        f15 = n16;
                        wVar2.e(f13, f15);
                        f16 = f15;
                        iVar.z();
                        if (!iVar.h()) {
                        }
                    }
                    break;
                case Place.TYPE_SYNAGOGUE /* 90 */:
                case 122:
                    wVar2.close();
                    f13 = f17;
                    f14 = f13;
                    f15 = f18;
                    f16 = f15;
                    iVar.z();
                    if (!iVar.h()) {
                    }
                    break;
            }
            return wVar2;
        }
    }

    private void v(je.b bVar) {
        l("<line>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.q qVar = new g.q();
        qVar.f26824a = this.f26937a;
        qVar.f26825b = this.f26938b;
        D(qVar, bVar);
        S(qVar, bVar);
        W(qVar, bVar);
        C(qVar, bVar);
        H(qVar, bVar);
        this.f26938b.b(qVar);
    }

    static e2.e v0(String str) {
        e.b bVar;
        i iVar = new i(str);
        iVar.A();
        String r10 = iVar.r();
        if ("defer".equals(r10)) {
            iVar.A();
            r10 = iVar.r();
        }
        e.a a10 = b.a(r10);
        iVar.A();
        if (iVar.h()) {
            bVar = null;
        } else {
            String r11 = iVar.r();
            r11.hashCode();
            if (r11.equals("meet")) {
                bVar = e.b.meet;
            } else {
                if (!r11.equals("slice")) {
                    throw new e2.j("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = e.b.slice;
            }
        }
        return new e2.e(a10, bVar);
    }

    private void w(je.b bVar) {
        l("<linearGradient>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.m0 m0Var = new g.m0();
        m0Var.f26824a = this.f26937a;
        m0Var.f26825b = this.f26938b;
        D(m0Var, bVar);
        S(m0Var, bVar);
        F(m0Var, bVar);
        I(m0Var, bVar);
        this.f26938b.b(m0Var);
        this.f26938b = m0Var;
    }

    private static void w0(g.p0 p0Var, String str) {
        p0Var.f26834o = v0(str);
    }

    private void x(je.b bVar) {
        l("<marker>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.r rVar = new g.r();
        rVar.f26824a = this.f26937a;
        rVar.f26825b = this.f26938b;
        D(rVar, bVar);
        S(rVar, bVar);
        C(rVar, bVar);
        Y(rVar, bVar);
        J(rVar, bVar);
        this.f26938b.b(rVar);
        this.f26938b = rVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map x0(i iVar) {
        HashMap hashMap = new HashMap();
        iVar.A();
        while (true) {
            String s10 = iVar.s('=');
            if (s10 == null) {
                return hashMap;
            }
            iVar.f('=');
            hashMap.put(s10, iVar.q());
            iVar.A();
        }
    }

    private void y(je.b bVar) {
        l("<mask>", new Object[0]);
        if (this.f26938b == null) {
            throw new e2.j("Invalid document. Root element must be <svg>");
        }
        g.s sVar = new g.s();
        sVar.f26824a = this.f26937a;
        sVar.f26825b = this.f26938b;
        D(sVar, bVar);
        S(sVar, bVar);
        C(sVar, bVar);
        K(sVar, bVar);
        this.f26938b.b(sVar);
        this.f26938b = sVar;
    }

    private static g.e0.e y0(String str) {
        str.hashCode();
        switch (str) {
            case "optimizeQuality":
                return g.e0.e.optimizeQuality;
            case "auto":
                return g.e0.e.auto;
            case "optimizeSpeed":
                return g.e0.e.optimizeSpeed;
            default:
                return null;
        }
    }

    private static Set z0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.h()) {
            String r10 = iVar.r();
            hashSet.add(r10.startsWith("http://www.w3.org/TR/SVG11/feature#") ? r10.substring(35) : "UNSUPPORTED");
            iVar.A();
        }
        return hashSet;
    }

    e2.g z(InputStream inputStream, boolean z10) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int read = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (read == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            L0(inputStream, z10);
            return this.f26937a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
