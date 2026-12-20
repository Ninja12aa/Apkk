package p3;

import android.content.res.Resources;
import android.os.Build;
import android.util.TypedValue;
import com.genexus.android.core.externalobjects.DesignSystemAPI;
import com.google.api.client.http.HttpStatusCodes;
import java.io.Serializable;
import u3.g0;

/* loaded from: classes.dex */
public class n implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f32611a;

    /* renamed from: b, reason: collision with root package name */
    private Integer f32612b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f32613c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f32614d;

    /* renamed from: e, reason: collision with root package name */
    private Float f32615e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f32616f;

    /* renamed from: g, reason: collision with root package name */
    private p f32617g;

    private static final class a {
        /* JADX INFO: Access modifiers changed from: private */
        public static Integer c(Integer num) {
            String str;
            if (num.intValue() <= 150) {
                if (num.intValue() < 0) {
                    g0.f34465j.d(String.format("Numeric fontWeight '%d' is not supported. Defaulting to 'thin'.", num));
                }
                str = "thin";
            } else if (num.intValue() <= 250) {
                str = "extralight";
            } else if (num.intValue() <= 350) {
                str = DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT;
            } else if (num.intValue() <= 450) {
                str = "normal";
            } else if (num.intValue() <= 550) {
                str = "medium";
            } else if (num.intValue() <= 650) {
                str = "semibold";
            } else if (num.intValue() <= 750) {
                str = "bold";
            } else if (num.intValue() <= 850) {
                str = "extrabold";
            } else {
                if (num.intValue() > 999) {
                    g0.f34465j.d(String.format("Numeric fontWeight '%d' is not supported. Defaulting to 'black'.", num));
                }
                str = "black";
            }
            return d(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:11:0x00b7  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x00b0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Integer d(String str) {
            char c10;
            int i10;
            char c11;
            if (Build.VERSION.SDK_INT >= 29) {
                String lowerCase = str.toLowerCase();
                lowerCase.hashCode();
                switch (lowerCase.hashCode()) {
                    case -1383482894:
                        if (lowerCase.equals("bolder")) {
                            c11 = 0;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case -1078030475:
                        if (lowerCase.equals("medium")) {
                            c11 = 1;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case -1039745817:
                        if (lowerCase.equals("normal")) {
                            c11 = 2;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case -252885355:
                        if (lowerCase.equals("extrabold")) {
                            c11 = 3;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 0:
                        if (lowerCase.equals("")) {
                            c11 = 4;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 3029637:
                        if (lowerCase.equals("bold")) {
                            c11 = 5;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 3559065:
                        if (lowerCase.equals("thin")) {
                            c11 = 6;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 93818879:
                        if (lowerCase.equals("black")) {
                            c11 = 7;
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 102970646:
                        if (lowerCase.equals(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT)) {
                            c11 = '\b';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 170546243:
                        if (lowerCase.equals("lighter")) {
                            c11 = '\t';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 759540486:
                        if (lowerCase.equals("extralight")) {
                            c11 = '\n';
                            break;
                        }
                        c11 = 65535;
                        break;
                    case 1223860979:
                        if (lowerCase.equals("semibold")) {
                            c11 = 11;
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
                    case 3:
                        i10 = 800;
                        break;
                    case 1:
                        i10 = 500;
                        break;
                    case 2:
                    case 4:
                        i10 = HttpStatusCodes.STATUS_CODE_BAD_REQUEST;
                        break;
                    case 5:
                        i10 = 700;
                        break;
                    case 6:
                        i10 = 100;
                        break;
                    case 7:
                        i10 = 900;
                        break;
                    case '\b':
                        i10 = HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES;
                        break;
                    case '\t':
                    case '\n':
                        i10 = HttpStatusCodes.STATUS_CODE_OK;
                        break;
                    case 11:
                        i10 = 600;
                        break;
                    default:
                        return null;
                }
            } else {
                String lowerCase2 = str.toLowerCase();
                lowerCase2.hashCode();
                switch (lowerCase2.hashCode()) {
                    case -1383482894:
                        if (lowerCase2.equals("bolder")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1078030475:
                        if (lowerCase2.equals("medium")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1039745817:
                        if (lowerCase2.equals("normal")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -252885355:
                        if (lowerCase2.equals("extrabold")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 0:
                        if (lowerCase2.equals("")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 3029637:
                        if (lowerCase2.equals("bold")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 3559065:
                        if (lowerCase2.equals("thin")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 93818879:
                        if (lowerCase2.equals("black")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 102970646:
                        if (lowerCase2.equals(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT)) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 170546243:
                        if (lowerCase2.equals("lighter")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 759540486:
                        if (lowerCase2.equals("extralight")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1223860979:
                        if (lowerCase2.equals("semibold")) {
                            c10 = 11;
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
                    case 3:
                        break;
                    case 1:
                        break;
                    case 2:
                    case 4:
                        break;
                    case 5:
                        break;
                    case 6:
                        break;
                    case 7:
                        break;
                    case '\b':
                        break;
                    case '\t':
                    case '\n':
                        break;
                    case 11:
                        break;
                    default:
                        return null;
                }
            }
            return Integer.valueOf(i10);
        }
    }

    public n(r3.k kVar) {
        this.f32611a = null;
        this.f32612b = a.d("normal");
        this.f32613c = false;
        this.f32614d = 0;
        this.f32615e = null;
        this.f32616f = false;
        String k10 = kVar.k("font_category");
        if (x3.v.d(k10)) {
            l(k10);
        }
        String k11 = kVar.k("font_family");
        if (x3.v.d(k11)) {
            this.f32611a = k11;
        }
        String k12 = kVar.k("font_weight");
        this.f32612b = j(k12);
        String k13 = kVar.k("font_style");
        this.f32613c = d(k13);
        Integer i10 = i(k12, k13);
        if (i10 != null) {
            this.f32614d = i10;
        }
        Float j10 = g0.f34473r.j(kVar.k("font_size").replace("pt", "").replace("dip", ""));
        if (j10 != null) {
            this.f32615e = j10;
        }
        String k14 = kVar.k("text_decoration");
        if (x3.v.d(k14) && k14.equalsIgnoreCase("line-through")) {
            this.f32616f = true;
        }
        this.f32617g = new p(kVar);
    }

    private static String a(String str) {
        if (x3.v.d(str) && !str.equalsIgnoreCase("regular")) {
            if (str.equalsIgnoreCase("medium")) {
                return "sans-serif-medium";
            }
            if (str.equalsIgnoreCase("thin")) {
                return "sans-serif-thin";
            }
            if (str.equalsIgnoreCase(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT)) {
                return "sans-serif-light";
            }
            if (str.equalsIgnoreCase("condensed")) {
                return "sans-serif-condensed";
            }
        }
        return "sans-serif";
    }

    private static boolean d(String str) {
        return str.equalsIgnoreCase("italic");
    }

    private static Integer i(String str, String str2) {
        int i10;
        if (str.equalsIgnoreCase("bold") && str2.equalsIgnoreCase("italic")) {
            i10 = 3;
        } else if (str.equalsIgnoreCase("bold")) {
            i10 = 1;
        } else {
            if (!str2.equalsIgnoreCase("italic")) {
                return null;
            }
            i10 = 2;
        }
        return Integer.valueOf(i10);
    }

    private static Integer j(String str) {
        Integer o10;
        Integer d10 = a.d(str);
        if (d10 == null && (o10 = g0.f34473r.o(str)) != null) {
            d10 = a.c(o10);
        }
        if (d10 != null) {
            return d10;
        }
        g0.f34465j.c(String.format("Unknown fontWeight value: '%s'", str));
        return a.d("normal");
    }

    private void l(String str) {
        float f10;
        String a10;
        Float valueOf;
        String replace = str.replace(" ", "");
        if (replace.equalsIgnoreCase("Headline")) {
            this.f32611a = a(null);
            f10 = 24.0f;
        } else {
            if (!replace.equalsIgnoreCase("Subhead") && !replace.equalsIgnoreCase("Subheadline")) {
                if (replace.equalsIgnoreCase("Body") || replace.equalsIgnoreCase("Body1")) {
                    a10 = a(null);
                } else {
                    if (!replace.equalsIgnoreCase("Body2")) {
                        if (replace.equalsIgnoreCase("Caption") || replace.equalsIgnoreCase("Caption1") || replace.equalsIgnoreCase("Caption2") || replace.equalsIgnoreCase("Footnote")) {
                            this.f32611a = a(null);
                            f10 = 12.0f;
                        } else if (replace.equalsIgnoreCase("Display1")) {
                            this.f32611a = a(null);
                            f10 = 34.0f;
                        } else if (replace.equalsIgnoreCase("Display2")) {
                            this.f32611a = a(null);
                            f10 = 45.0f;
                        } else if (replace.equalsIgnoreCase("Display3")) {
                            this.f32611a = a(null);
                            f10 = 56.0f;
                        } else if (replace.equalsIgnoreCase("Display4")) {
                            this.f32611a = a(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT);
                            f10 = 112.0f;
                        } else if (replace.equalsIgnoreCase("Title")) {
                            this.f32611a = a("medium");
                            f10 = 20.0f;
                        } else if (!replace.equalsIgnoreCase("Menu") && !replace.equalsIgnoreCase("Button")) {
                            return;
                        }
                    }
                    a10 = a("medium");
                }
                this.f32611a = a10;
                valueOf = Float.valueOf(14.0f);
                this.f32615e = valueOf;
            }
            this.f32611a = a(null);
            f10 = 16.0f;
        }
        valueOf = Float.valueOf(f10);
        this.f32615e = valueOf;
    }

    public String b() {
        return this.f32611a;
    }

    public boolean c() {
        return this.f32613c;
    }

    public p e() {
        return this.f32617g;
    }

    public Integer f() {
        Float f10 = this.f32615e;
        if (f10 != null) {
            return Integer.valueOf((int) TypedValue.applyDimension(1, f10.floatValue(), Resources.getSystem().getDisplayMetrics()));
        }
        return null;
    }

    public Integer g() {
        return this.f32614d;
    }

    public Integer h() {
        return this.f32612b;
    }

    public boolean k() {
        return this.f32616f;
    }
}
