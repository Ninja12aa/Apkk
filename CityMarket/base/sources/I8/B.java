package I8;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.mlkit_common.z8;
import com.huawei.hms.hatool.d0;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<C0637e> f2953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2954e;

    public B(String str, String str2, String str3, List<C0637e> list, String str4) {
        this.f2950a = str;
        this.f2951b = str2;
        this.f2952c = str3;
        this.f2953d = list;
        this.f2954e = str4;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:116:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:120:0x032b  */
    /* JADX WARN: Code duplicated, block: B:121:0x032d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0334  */
    /* JADX WARN: Code duplicated, block: B:126:0x033a  */
    /* JADX WARN: Code duplicated, block: B:127:0x033c  */
    /* JADX WARN: Code duplicated, block: B:131:0x035d  */
    /* JADX WARN: Code duplicated, block: B:132:0x035f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0366  */
    /* JADX WARN: Code duplicated, block: B:136:0x036f  */
    /* JADX WARN: Code duplicated, block: B:138:0x0379  */
    /* JADX WARN: Code duplicated, block: B:139:0x037b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0382  */
    /* JADX WARN: Code duplicated, block: B:143:0x038a  */
    /* JADX WARN: Code duplicated, block: B:145:0x0398  */
    /* JADX WARN: Code duplicated, block: B:148:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:149:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:152:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:154:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:155:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:156:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:158:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:162:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:163:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:166:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:170:0x040c  */
    /* JADX WARN: Code duplicated, block: B:171:0x040f  */
    /* JADX WARN: Code duplicated, block: B:174:0x0421  */
    /* JADX WARN: Code duplicated, block: B:176:0x0424  */
    /* JADX WARN: Code duplicated, block: B:179:0x0428  */
    /* JADX WARN: Code duplicated, block: B:180:0x042b  */
    /* JADX WARN: Code duplicated, block: B:181:0x042e  */
    /* JADX WARN: Code duplicated, block: B:184:0x045b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0460  */
    /* JADX WARN: Code duplicated, block: B:197:0x049d  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:203:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:207:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:209:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:214:0x050b A[Catch: UnsupportedEncodingException -> 0x0522, JSONException -> 0x0529, TryCatch #6 {UnsupportedEncodingException -> 0x0522, JSONException -> 0x0529, blocks: (B:212:0x0505, B:214:0x050b, B:216:0x0515), top: B:238:0x0505 }] */
    /* JADX WARN: Code duplicated, block: B:216:0x0515 A[Catch: UnsupportedEncodingException -> 0x0522, JSONException -> 0x0529, TRY_LEAVE, TryCatch #6 {UnsupportedEncodingException -> 0x0522, JSONException -> 0x0529, blocks: (B:212:0x0505, B:214:0x050b, B:216:0x0515), top: B:238:0x0505 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0532  */
    /* JADX WARN: Code duplicated, block: B:225:0x0536  */
    /* JADX WARN: Code duplicated, block: B:227:0x054e  */
    /* JADX WARN: Code duplicated, block: B:238:0x0505 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0235  */
    /* JADX WARN: Instruction removed from duplicated block: B:200:0x04c8, please report this as an issue */
    public final void a() {
        String strReplace;
        String str;
        String str2;
        String strB;
        Object obj;
        String strE;
        Object obj2;
        Object obj3;
        String str3;
        Object obj4;
        boolean zIsEmpty;
        F.a aVar;
        C0650s c0650s;
        P pR;
        boolean z10;
        D d10;
        CharSequence charSequence;
        C0654w.a aVar2;
        String str4;
        String str5;
        C0649q c0649q;
        boolean zIsEmpty2;
        String str6;
        C0653v c0653v;
        P pR2;
        boolean z11;
        P pR3;
        String str7;
        P pR4;
        String str8;
        int i10;
        String str9;
        Context context;
        String strP;
        C c10;
        String strC;
        P pR5;
        String str10;
        String str11;
        List<C0637e> list;
        C0650s c0650s2;
        String str12;
        byte[] bArrI;
        byte[] bArr;
        r c0647o;
        C0636d c0636d;
        String str13;
        JSONObject jSONObjectA;
        String strA;
        String strA2;
        String str14 = this.f2950a;
        String str15 = this.f2951b;
        P pR6 = AbstractC0635c.r(str14, str15);
        String str16 = pR6 != null ? pR6.f2989a : "";
        if (TextUtils.isEmpty(str16)) {
            if (W.f3017a.b(4)) {
                String strN = androidx.camera.camera2.pipe.internal.j.n("No report address,TAG : ", str14, ",TYPE: ", str15, " ");
                W.f3017a.getClass();
                E.a(4, "hmsSdk", strN);
            }
            str2 = "";
        } else {
            if ("oper".equals(str15)) {
                str = "{url}/common/hmshioperqrt";
            } else if ("maint".equals(str15)) {
                str = "{url}/common/hmshimaintqrt";
            } else {
                if ("diffprivacy".equals(str15)) {
                    str = "{url}/common/common2";
                } else {
                    strReplace = "";
                }
                str2 = strReplace;
            }
            strReplace = str.replace("{url}", str16);
            str2 = strReplace;
        }
        if (!TextUtils.isEmpty(str2) || "preins".equals(str15)) {
            boolean zEquals = "_hms_config_tag".equals(str14);
            String str17 = this.f2954e;
            List<C0637e> list2 = this.f2953d;
            if (!zEquals && !"_openness_config_tag".equals(str14)) {
                if (C0639g.a(AbstractC0635c.s(), 5242880, "backup_event")) {
                    W.d("backup file reach max limited size, delete it");
                    C0642j.c(AbstractC0635c.s(), "backup_event", new String[0]);
                } else {
                    JSONArray jSONArray = new JSONArray();
                    Iterator<C0637e> it = list2.iterator();
                    while (it.hasNext()) {
                        try {
                            jSONArray.put(it.next().c());
                        } catch (JSONException unused) {
                            W.c("hmsSdk", "handleEvents: json error,Abandon this data");
                        }
                    }
                    String strF = AbstractC0635c.f(str14, str15, str17);
                    W.c("hmsSdk", "Update data cached into backup,spKey: " + strF);
                    C0642j.e(AbstractC0635c.s(), "backup_event", strF, jSONArray.toString());
                }
            }
            F.a aVar3 = F.f2965b.f2966a;
            long j10 = aVar3.f2969c;
            String str18 = Q.a().f3002a.f3077l;
            if (TextUtils.isEmpty(str18)) {
                strB = C0642j.b(AbstractC0635c.s(), "Privacy_MY", "public_key_version");
                Q.a().f3002a.f3077l = strB;
            } else {
                strB = str18;
            }
            if ("2.0".equals(strB)) {
                if ("maint".equals(str15)) {
                    strE = Q.a().f3002a.f3074i;
                    if (TextUtils.isEmpty(strE)) {
                        obj = "preins";
                        strE = R8.a.e("HiAnalytics_Sdk_Public_Sp_Key", C0642j.b(AbstractC0635c.s(), "Privacy_MY", "public_key_maint"));
                        Q.a().f3002a.f3074i = strE;
                    } else {
                        obj = "preins";
                    }
                } else {
                    obj = "preins";
                    strE = Q.a().f3002a.f3073h;
                    if (TextUtils.isEmpty(strE)) {
                        strE = R8.a.e("HiAnalytics_Sdk_Public_Sp_Key", C0642j.b(AbstractC0635c.s(), "Privacy_MY", "public_key_oper"));
                        Q.a().f3002a.f3073h = strE;
                    }
                }
                if (TextUtils.isEmpty(strE)) {
                    obj2 = "diffprivacy";
                    obj3 = "maint";
                    C0636d.f3033d.a(new C0656y(str14, str15));
                } else {
                    String strB2 = Q.a().f3002a.f3075j;
                    if (TextUtils.isEmpty(strB2)) {
                        strB2 = C0642j.b(AbstractC0635c.s(), "Privacy_MY", "public_key_time_interval");
                        Q.a().f3002a.f3075j = strB2;
                    }
                    String strB3 = Q.a().f3002a.f3076k;
                    if (TextUtils.isEmpty(strB3)) {
                        strB3 = C0642j.b(AbstractC0635c.s(), "Privacy_MY", "public_key_time_last");
                        Q.a().f3002a.f3076k = strB3;
                    }
                    if (TextUtils.isEmpty(strB2) || TextUtils.isEmpty(strB3)) {
                        obj2 = "diffprivacy";
                        obj3 = "maint";
                    } else {
                        try {
                            int i11 = Integer.parseInt(strB2);
                            obj2 = "diffprivacy";
                            obj3 = "maint";
                            if (System.currentTimeMillis() - Long.parseLong(strB3) <= i11) {
                                str3 = strE;
                            }
                        } catch (NumberFormatException e10) {
                            obj2 = "diffprivacy";
                            obj3 = "maint";
                            W.e("GetPublicKey", "checkCachePubKey NumberFormatException :" + e10.getMessage());
                        }
                    }
                    C0636d.f3033d.a(new C0656y(str14, str15));
                }
                if (str3 != null || str3.isEmpty()) {
                    obj4 = obj2;
                    W.e("WorkKeyHandler", "get rsa pubkey config error");
                } else {
                    F f10 = F.this;
                    if (j10 == 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String strC2 = S8.b.c(16);
                        obj4 = obj2;
                        try {
                            strA2 = z8.a(str3, strC2.getBytes("UTF-8"));
                        } catch (UnsupportedEncodingException unused2) {
                            W.c("hmsSdk", "Unsupported encoding exception,utf-8");
                            strA2 = "";
                        }
                        F.a aVar4 = f10.f2966a;
                        aVar4.f2969c = jCurrentTimeMillis;
                        aVar4.f2967a = strC2;
                        aVar4.f2968b = strA2;
                    } else {
                        obj4 = obj2;
                        if (System.currentTimeMillis() - j10 > 43200000) {
                            String strC3 = S8.b.c(16);
                            try {
                                strA = z8.a(str3, strC3.getBytes("UTF-8"));
                            } catch (UnsupportedEncodingException unused3) {
                                W.c("hmsSdk", "Unsupported encoding exception,utf-8");
                                strA = "";
                            }
                            F.a aVar5 = f10.f2966a;
                            aVar5.f2969c = j10;
                            aVar5.f2967a = strC3;
                            aVar5.f2968b = strA;
                        }
                    }
                }
                F f11 = F.f2965b;
                zIsEmpty = TextUtils.isEmpty(f11.f2966a.f2968b);
                aVar = f11.f2966a;
                if (zIsEmpty) {
                    W.f("hmsSdk", "event chifer is empty");
                    c0650s = null;
                } else {
                    c0650s = new C0650s(aVar.f2967a);
                }
                if (c0650s == null) {
                    list = list2;
                    c0650s2 = null;
                } else {
                    String str19 = aVar.f2968b;
                    C0646n c0646n = new C0646n();
                    c0646n.f2949f = str19;
                    c0646n.f2944a = AbstractC0635c.q();
                    c0646n.f2946c = str14;
                    c0646n.f2948e = str17;
                    StringBuffer stringBuffer = new StringBuffer("hmshi");
                    stringBuffer.append(str15);
                    stringBuffer.append("qrt");
                    c0646n.f2947d = stringBuffer.toString();
                    C0654w c0654wA = C0654w.a();
                    pR = AbstractC0635c.r(str14, str15);
                    if (pR != null) {
                        z10 = pR.f2997i;
                    } else {
                        z10 = true;
                    }
                    String strB4 = c0654wA.b(z10);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String strA3 = Q8.b.a(AbstractC0635c.q() + strB4 + jCurrentTimeMillis2);
                    c0646n.f2945b = String.valueOf(jCurrentTimeMillis2);
                    c0646n.f3056g = strA3;
                    c0650s.f3079b = c0646n;
                    d10 = new D();
                    C0654w.a().getClass();
                    if (AbstractC0635c.n(str14, str15) != null) {
                        charSequence = null;
                    } else {
                        charSequence = "";
                    }
                    if (TextUtils.isEmpty(charSequence)) {
                        W.a("getAndroidId(): to getConfigByType()");
                        AbstractC0635c.n(str14, str15);
                    } else {
                        String str20 = AbstractC0635c.n(str14, str15) != null ? null : "";
                        d10.f3008a = str20;
                        C0654w.a().getClass();
                        aVar2 = new C0654w.a(str14, str15);
                        if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                            str4 = null;
                        } else {
                            str4 = "";
                        }
                        if (TextUtils.isEmpty(str4)) {
                            if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                                str5 = null;
                            } else {
                                str5 = "";
                            }
                            if (TextUtils.isEmpty(str5)) {
                                c0649q = Q.a().f3002a;
                                if (TextUtils.isEmpty(c0649q.f3066a)) {
                                    c0649q.f3066a = J.b();
                                }
                                zIsEmpty2 = TextUtils.isEmpty(c0649q.f3066a);
                                if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                                    str6 = null;
                                } else {
                                    str6 = "";
                                }
                                if (!TextUtils.isEmpty(str6)) {
                                    aVar2.a();
                                    if (zIsEmpty2) {
                                        c0653v = new C0653v(d0.EMPTY, "");
                                    } else {
                                        c0653v = new C0653v(d0.EMPTY, "");
                                    }
                                } else if (zIsEmpty2) {
                                    c0653v = new C0653v(d0.UDID, Q8.b.a(str6));
                                } else {
                                    c0653v = new C0653v(d0.SN, str6);
                                }
                            } else {
                                c0653v = new C0653v(d0.IMEI, str5);
                            }
                        } else {
                            c0653v = new C0653v(d0.UDID, str4);
                        }
                        C0654w c0654wA2 = C0654w.a();
                        pR2 = AbstractC0635c.r(str14, str15);
                        if (pR2 != null) {
                            z11 = pR2.f2997i;
                        } else {
                            z11 = true;
                        }
                        d10.f2961f = c0654wA2.b(z11);
                        pR3 = AbstractC0635c.r(str14, str15);
                        if (pR3 != null) {
                            str7 = pR3.f2994f;
                        } else {
                            str7 = "";
                        }
                        d10.f2960e = str7;
                        C0654w.a().getClass();
                        pR4 = AbstractC0635c.r(str14, str15);
                        if (pR4 != null) {
                            str8 = pR4.f2990b;
                        } else {
                            str8 = "";
                        }
                        d10.f2962g = str8;
                        i10 = C0657z.f3099a[c0653v.f3091a.ordinal()];
                        str9 = c0653v.f3092b;
                        if (i10 != 1) {
                            d10.f2958c = str9;
                        } else if (i10 != 2) {
                            d10.f2957b = str9;
                        } else if (i10 == 3) {
                            d10.f2959d = str9;
                        }
                        c0650s.f3081d = d10;
                        Z z12 = new Z();
                        z12.f3003a = Q.a().f3002a.f3066a;
                        z12.f3004b = Q.a().f3002a.f3067b;
                        z12.f3005c = this.f2952c;
                        context = C0654w.a().f3094a;
                        if (!str15.equals("oper") || str15.equals(obj3) || str15.equals(obj4) || str15.equals(obj)) {
                            strP = AbstractC0635c.p(context, str14, str15);
                        } else {
                            W.f("hmsSdk", "getChannel(): Invalid type: ".concat(str15));
                            strP = "";
                        }
                        z12.f3006d = strP;
                        C0654w.a().getClass();
                        Q.a().getClass();
                        c10 = (C) Q.f3000b.get(str14);
                        if (c10 != null) {
                            c10.a(str15);
                        }
                        Pair pair = new Pair("", "");
                        z12.f3019f = (String) pair.first;
                        z12.f3020g = (String) pair.second;
                        strC = J.c("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id");
                        W.a("SystemPropertiesEx: get rom_ver: ".concat(strC));
                        if (TextUtils.isEmpty(strC)) {
                            strC = Build.DISPLAY;
                            W.c("hmsSdk", "SystemProperties: get rom_ver: " + strC);
                        }
                        z12.f3021h = strC;
                        C0654w.a().getClass();
                        pR5 = AbstractC0635c.r(str14, str15);
                        if (pR5 != null) {
                            str10 = pR5.f2991c;
                        } else {
                            str10 = "";
                        }
                        z12.f3007e = str10;
                        c0650s.f3080c = z12;
                        P pR7 = AbstractC0635c.r(str14, str15);
                        str11 = pR7 != null ? pR7.f2993e : "";
                        if (str11 != null) {
                            c0650s.f3082e = str11;
                        }
                        list = list2;
                        c0650s.f3078a = list;
                        c0650s2 = c0650s;
                    }
                    d10.f3008a = str20;
                    C0654w.a().getClass();
                    aVar2 = new C0654w.a(str14, str15);
                    if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                        str4 = null;
                    } else {
                        str4 = "";
                    }
                    if (TextUtils.isEmpty(str4)) {
                        c0653v = new C0653v(d0.UDID, str4);
                    } else {
                        if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                            str5 = null;
                        } else {
                            str5 = "";
                        }
                        if (TextUtils.isEmpty(str5)) {
                            c0653v = new C0653v(d0.IMEI, str5);
                        } else {
                            c0649q = Q.a().f3002a;
                            if (TextUtils.isEmpty(c0649q.f3066a)) {
                                c0649q.f3066a = J.b();
                            }
                            zIsEmpty2 = TextUtils.isEmpty(c0649q.f3066a);
                            if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                                str6 = null;
                            } else {
                                str6 = "";
                            }
                            if (!TextUtils.isEmpty(str6)) {
                                aVar2.a();
                                if (zIsEmpty2) {
                                    c0653v = new C0653v(d0.EMPTY, "");
                                } else {
                                    c0653v = new C0653v(d0.EMPTY, "");
                                }
                            } else if (zIsEmpty2) {
                                c0653v = new C0653v(d0.SN, str6);
                            } else {
                                c0653v = new C0653v(d0.UDID, Q8.b.a(str6));
                            }
                        }
                    }
                    C0654w c0654wA3 = C0654w.a();
                    pR2 = AbstractC0635c.r(str14, str15);
                    if (pR2 != null) {
                        z11 = pR2.f2997i;
                    } else {
                        z11 = true;
                    }
                    d10.f2961f = c0654wA3.b(z11);
                    pR3 = AbstractC0635c.r(str14, str15);
                    if (pR3 != null) {
                        str7 = pR3.f2994f;
                    } else {
                        str7 = "";
                    }
                    d10.f2960e = str7;
                    C0654w.a().getClass();
                    pR4 = AbstractC0635c.r(str14, str15);
                    if (pR4 != null) {
                        str8 = pR4.f2990b;
                    } else {
                        str8 = "";
                    }
                    d10.f2962g = str8;
                    i10 = C0657z.f3099a[c0653v.f3091a.ordinal()];
                    str9 = c0653v.f3092b;
                    if (i10 != 1) {
                        d10.f2958c = str9;
                    } else if (i10 != 2) {
                        d10.f2957b = str9;
                    } else if (i10 == 3) {
                        d10.f2959d = str9;
                    }
                    c0650s.f3081d = d10;
                    Z z13 = new Z();
                    z13.f3003a = Q.a().f3002a.f3066a;
                    z13.f3004b = Q.a().f3002a.f3067b;
                    z13.f3005c = this.f2952c;
                    context = C0654w.a().f3094a;
                    if (!str15.equals("oper")) {
                        strP = AbstractC0635c.p(context, str14, str15);
                    } else {
                        W.f("hmsSdk", "getChannel(): Invalid type: ".concat(str15));
                        strP = "";
                    }
                    z13.f3006d = strP;
                    C0654w.a().getClass();
                    Q.a().getClass();
                    c10 = (C) Q.f3000b.get(str14);
                    if (c10 != null) {
                        c10.a(str15);
                    }
                    Pair pair2 = new Pair("", "");
                    z13.f3019f = (String) pair2.first;
                    z13.f3020g = (String) pair2.second;
                    strC = J.c("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id");
                    W.a("SystemPropertiesEx: get rom_ver: ".concat(strC));
                    if (TextUtils.isEmpty(strC)) {
                        strC = Build.DISPLAY;
                        W.c("hmsSdk", "SystemProperties: get rom_ver: " + strC);
                    }
                    z13.f3021h = strC;
                    C0654w.a().getClass();
                    pR5 = AbstractC0635c.r(str14, str15);
                    if (pR5 != null) {
                        str10 = pR5.f2991c;
                    } else {
                        str10 = "";
                    }
                    z13.f3007e = str10;
                    c0650s.f3080c = z13;
                    P pR8 = AbstractC0635c.r(str14, str15);
                    if (pR8 != null) {
                    }
                    if (str11 != null) {
                        c0650s.f3082e = str11;
                    }
                    list = list2;
                    c0650s.f3078a = list;
                    c0650s2 = c0650s;
                }
                if (c0650s2 != null) {
                    try {
                        jSONObjectA = c0650s2.a();
                        if (jSONObjectA == null) {
                            W.e("hmsSdk", "uploadEvents is null");
                            bArrI = new byte[0];
                        } else {
                            bArrI = B8.h.i(jSONObjectA.toString().getBytes("UTF-8"));
                        }
                    } catch (UnsupportedEncodingException unused4) {
                        str12 = "sendData(): getBytes - Unsupported coding format!!";
                        W.e("hmsSdk", str12);
                        bArrI = new byte[0];
                    } catch (JSONException unused5) {
                        str12 = "uploadEvents to json error";
                        W.e("hmsSdk", str12);
                        bArrI = new byte[0];
                    }
                    bArr = bArrI;
                    if (bArr.length == 0) {
                        str13 = "request body is empty";
                    } else {
                        c0647o = new C0647o(bArr, str2, this.f2950a, this.f2951b, this.f2954e, this.f2953d);
                        c0636d = C0636d.f3032c;
                    }
                } else {
                    c0647o = new C0641i(list, str14, str17, str15);
                    c0636d = C0636d.f3031b;
                }
                c0636d.a(c0647o);
                return;
            }
            C0636d.f3033d.a(new C0656y(str14, str15));
            obj = "preins";
            obj2 = "diffprivacy";
            obj3 = "maint";
            str3 = null;
            if (str3 != null) {
                obj4 = obj2;
                W.e("WorkKeyHandler", "get rsa pubkey config error");
            } else {
                obj4 = obj2;
                W.e("WorkKeyHandler", "get rsa pubkey config error");
            }
            F f12 = F.f2965b;
            zIsEmpty = TextUtils.isEmpty(f12.f2966a.f2968b);
            aVar = f12.f2966a;
            if (zIsEmpty) {
                W.f("hmsSdk", "event chifer is empty");
                c0650s = null;
            } else {
                c0650s = new C0650s(aVar.f2967a);
            }
            if (c0650s == null) {
                list = list2;
                c0650s2 = null;
            } else {
                String str110 = aVar.f2968b;
                C0646n c0646n2 = new C0646n();
                c0646n2.f2949f = str110;
                c0646n2.f2944a = AbstractC0635c.q();
                c0646n2.f2946c = str14;
                c0646n2.f2948e = str17;
                StringBuffer stringBuffer2 = new StringBuffer("hmshi");
                stringBuffer2.append(str15);
                stringBuffer2.append("qrt");
                c0646n2.f2947d = stringBuffer2.toString();
                C0654w c0654wA4 = C0654w.a();
                pR = AbstractC0635c.r(str14, str15);
                if (pR != null) {
                    z10 = pR.f2997i;
                } else {
                    z10 = true;
                }
                String strB5 = c0654wA4.b(z10);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                String strA4 = Q8.b.a(AbstractC0635c.q() + strB5 + jCurrentTimeMillis3);
                c0646n2.f2945b = String.valueOf(jCurrentTimeMillis3);
                c0646n2.f3056g = strA4;
                c0650s.f3079b = c0646n2;
                d10 = new D();
                C0654w.a().getClass();
                if (AbstractC0635c.n(str14, str15) != null) {
                    charSequence = null;
                } else {
                    charSequence = "";
                }
                if (TextUtils.isEmpty(charSequence)) {
                    if (AbstractC0635c.n(str14, str15) != null) {
                    }
                    d10.f3008a = str20;
                    C0654w.a().getClass();
                    aVar2 = new C0654w.a(str14, str15);
                    if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                        str4 = null;
                    } else {
                        str4 = "";
                    }
                    if (TextUtils.isEmpty(str4)) {
                        c0653v = new C0653v(d0.UDID, str4);
                    } else {
                        if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                            str5 = null;
                        } else {
                            str5 = "";
                        }
                        if (TextUtils.isEmpty(str5)) {
                            c0653v = new C0653v(d0.IMEI, str5);
                        } else {
                            c0649q = Q.a().f3002a;
                            if (TextUtils.isEmpty(c0649q.f3066a)) {
                                c0649q.f3066a = J.b();
                            }
                            zIsEmpty2 = TextUtils.isEmpty(c0649q.f3066a);
                            if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                                str6 = null;
                            } else {
                                str6 = "";
                            }
                            if (!TextUtils.isEmpty(str6)) {
                                aVar2.a();
                                if (zIsEmpty2) {
                                    c0653v = new C0653v(d0.EMPTY, "");
                                } else {
                                    c0653v = new C0653v(d0.EMPTY, "");
                                }
                            } else if (zIsEmpty2) {
                                c0653v = new C0653v(d0.SN, str6);
                            } else {
                                c0653v = new C0653v(d0.UDID, Q8.b.a(str6));
                            }
                        }
                    }
                    C0654w c0654wA5 = C0654w.a();
                    pR2 = AbstractC0635c.r(str14, str15);
                    if (pR2 != null) {
                        z11 = pR2.f2997i;
                    } else {
                        z11 = true;
                    }
                    d10.f2961f = c0654wA5.b(z11);
                    pR3 = AbstractC0635c.r(str14, str15);
                    if (pR3 != null) {
                        str7 = pR3.f2994f;
                    } else {
                        str7 = "";
                    }
                    d10.f2960e = str7;
                    C0654w.a().getClass();
                    pR4 = AbstractC0635c.r(str14, str15);
                    if (pR4 != null) {
                        str8 = pR4.f2990b;
                    } else {
                        str8 = "";
                    }
                    d10.f2962g = str8;
                    i10 = C0657z.f3099a[c0653v.f3091a.ordinal()];
                    str9 = c0653v.f3092b;
                    if (i10 != 1) {
                        d10.f2958c = str9;
                    } else if (i10 != 2) {
                        d10.f2957b = str9;
                    } else if (i10 == 3) {
                        d10.f2959d = str9;
                    }
                    c0650s.f3081d = d10;
                    Z z14 = new Z();
                    z14.f3003a = Q.a().f3002a.f3066a;
                    z14.f3004b = Q.a().f3002a.f3067b;
                    z14.f3005c = this.f2952c;
                    context = C0654w.a().f3094a;
                    if (!str15.equals("oper")) {
                        strP = AbstractC0635c.p(context, str14, str15);
                    } else {
                        W.f("hmsSdk", "getChannel(): Invalid type: ".concat(str15));
                        strP = "";
                    }
                    z14.f3006d = strP;
                    C0654w.a().getClass();
                    Q.a().getClass();
                    c10 = (C) Q.f3000b.get(str14);
                    if (c10 != null) {
                        c10.a(str15);
                    }
                    Pair pair3 = new Pair("", "");
                    z14.f3019f = (String) pair3.first;
                    z14.f3020g = (String) pair3.second;
                    strC = J.c("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id");
                    W.a("SystemPropertiesEx: get rom_ver: ".concat(strC));
                    if (TextUtils.isEmpty(strC)) {
                        strC = Build.DISPLAY;
                        W.c("hmsSdk", "SystemProperties: get rom_ver: " + strC);
                    }
                    z14.f3021h = strC;
                    C0654w.a().getClass();
                    pR5 = AbstractC0635c.r(str14, str15);
                    if (pR5 != null) {
                        str10 = pR5.f2991c;
                    } else {
                        str10 = "";
                    }
                    z14.f3007e = str10;
                    c0650s.f3080c = z14;
                    P pR9 = AbstractC0635c.r(str14, str15);
                    if (pR9 != null) {
                    }
                    if (str11 != null) {
                        c0650s.f3082e = str11;
                    }
                    list = list2;
                    c0650s.f3078a = list;
                    c0650s2 = c0650s;
                } else {
                    W.a("getAndroidId(): to getConfigByType()");
                    AbstractC0635c.n(str14, str15);
                }
                d10.f3008a = str20;
                C0654w.a().getClass();
                aVar2 = new C0654w.a(str14, str15);
                if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                    str4 = null;
                } else {
                    str4 = "";
                }
                if (TextUtils.isEmpty(str4)) {
                    c0653v = new C0653v(d0.UDID, str4);
                } else {
                    if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                        str5 = null;
                    } else {
                        str5 = "";
                    }
                    if (TextUtils.isEmpty(str5)) {
                        c0653v = new C0653v(d0.IMEI, str5);
                    } else {
                        c0649q = Q.a().f3002a;
                        if (TextUtils.isEmpty(c0649q.f3066a)) {
                            c0649q.f3066a = J.b();
                        }
                        zIsEmpty2 = TextUtils.isEmpty(c0649q.f3066a);
                        if (AbstractC0635c.n(aVar2.f3095a, aVar2.f3096b) != null) {
                            str6 = null;
                        } else {
                            str6 = "";
                        }
                        if (!TextUtils.isEmpty(str6)) {
                            aVar2.a();
                            if (zIsEmpty2) {
                                c0653v = new C0653v(d0.EMPTY, "");
                            } else {
                                c0653v = new C0653v(d0.EMPTY, "");
                            }
                        } else if (zIsEmpty2) {
                            c0653v = new C0653v(d0.SN, str6);
                        } else {
                            c0653v = new C0653v(d0.UDID, Q8.b.a(str6));
                        }
                    }
                }
                C0654w c0654wA6 = C0654w.a();
                pR2 = AbstractC0635c.r(str14, str15);
                if (pR2 != null) {
                    z11 = pR2.f2997i;
                } else {
                    z11 = true;
                }
                d10.f2961f = c0654wA6.b(z11);
                pR3 = AbstractC0635c.r(str14, str15);
                if (pR3 != null) {
                    str7 = pR3.f2994f;
                } else {
                    str7 = "";
                }
                d10.f2960e = str7;
                C0654w.a().getClass();
                pR4 = AbstractC0635c.r(str14, str15);
                if (pR4 != null) {
                    str8 = pR4.f2990b;
                } else {
                    str8 = "";
                }
                d10.f2962g = str8;
                i10 = C0657z.f3099a[c0653v.f3091a.ordinal()];
                str9 = c0653v.f3092b;
                if (i10 != 1) {
                    d10.f2958c = str9;
                } else if (i10 != 2) {
                    d10.f2957b = str9;
                } else if (i10 == 3) {
                    d10.f2959d = str9;
                }
                c0650s.f3081d = d10;
                Z z15 = new Z();
                z15.f3003a = Q.a().f3002a.f3066a;
                z15.f3004b = Q.a().f3002a.f3067b;
                z15.f3005c = this.f2952c;
                context = C0654w.a().f3094a;
                if (!str15.equals("oper")) {
                    strP = AbstractC0635c.p(context, str14, str15);
                } else {
                    W.f("hmsSdk", "getChannel(): Invalid type: ".concat(str15));
                    strP = "";
                }
                z15.f3006d = strP;
                C0654w.a().getClass();
                Q.a().getClass();
                c10 = (C) Q.f3000b.get(str14);
                if (c10 != null) {
                    c10.a(str15);
                }
                Pair pair4 = new Pair("", "");
                z15.f3019f = (String) pair4.first;
                z15.f3020g = (String) pair4.second;
                strC = J.c("com.huawei.android.os.SystemPropertiesEx", "ro.huawei.build.display.id");
                W.a("SystemPropertiesEx: get rom_ver: ".concat(strC));
                if (TextUtils.isEmpty(strC)) {
                    strC = Build.DISPLAY;
                    W.c("hmsSdk", "SystemProperties: get rom_ver: " + strC);
                }
                z15.f3021h = strC;
                C0654w.a().getClass();
                pR5 = AbstractC0635c.r(str14, str15);
                if (pR5 != null) {
                    str10 = pR5.f2991c;
                } else {
                    str10 = "";
                }
                z15.f3007e = str10;
                c0650s.f3080c = z15;
                P pR10 = AbstractC0635c.r(str14, str15);
                if (pR10 != null) {
                }
                if (str11 != null) {
                    c0650s.f3082e = str11;
                }
                list = list2;
                c0650s.f3078a = list;
                c0650s2 = c0650s;
            }
            if (c0650s2 != null) {
                jSONObjectA = c0650s2.a();
                if (jSONObjectA == null) {
                    W.e("hmsSdk", "uploadEvents is null");
                    bArrI = new byte[0];
                } else {
                    bArrI = B8.h.i(jSONObjectA.toString().getBytes("UTF-8"));
                }
                bArr = bArrI;
                if (bArr.length == 0) {
                    str13 = "request body is empty";
                } else {
                    c0647o = new C0647o(bArr, str2, this.f2950a, this.f2951b, this.f2954e, this.f2953d);
                    c0636d = C0636d.f3032c;
                }
            } else {
                c0647o = new C0641i(list, str14, str17, str15);
                c0636d = C0636d.f3031b;
            }
            c0636d.a(c0647o);
            return;
        }
        str13 = "collectUrl is empty";
        W.e("hmsSdk", str13);
    }
}
