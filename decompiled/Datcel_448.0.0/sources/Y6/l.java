package Y6;

import J5.B;
import android.os.Build;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8077a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8078b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8079c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8080d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8081e;

    /* renamed from: f, reason: collision with root package name */
    public final int f8082f;

    /* renamed from: g, reason: collision with root package name */
    public final m f8083g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f8084h;

    /* renamed from: i, reason: collision with root package name */
    public final String f8085i;

    /* renamed from: j, reason: collision with root package name */
    public final B f8086j;

    /* renamed from: k, reason: collision with root package name */
    public final String[] f8087k;
    public final l[] l;
    public final Locale[] m;

    public l(boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, int i9, m mVar, Integer num, String str, B b9, String[] strArr, l[] lVarArr, Locale[] localeArr) {
        this.f8077a = z8;
        this.f8078b = z9;
        this.f8079c = z10;
        this.f8080d = z11;
        this.f8081e = z12;
        this.f8082f = i9;
        this.f8083g = mVar;
        this.f8084h = num;
        this.f8085i = str;
        this.f8086j = b9;
        this.f8087k = strArr;
        this.l = lVarArr;
        this.m = localeArr;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0308, code lost:
    
        if (r9.equals("familyName") == false) goto L130;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [J5.B] */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [int] */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r37v1, types: [J5.B] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static l a(JSONObject jSONObject) {
        int i9;
        int i10;
        boolean z8;
        l[] lVarArr;
        int i11;
        Locale[] localeArr;
        String str;
        String str2;
        String str3;
        m mVar;
        String str4;
        char c3;
        String str5 = "creditCardExpirationMonth";
        String string = jSONObject.getString("inputAction");
        if (string == null) {
            throw new JSONException("Configuration JSON missing 'inputAction' property.");
        }
        int i12 = 4;
        if (jSONObject.isNull("fields")) {
            i9 = 3;
            i10 = 2;
            z8 = 1;
            lVarArr = null;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("fields");
            i9 = 3;
            int length = jSONArray.length();
            i10 = 2;
            l[] lVarArr2 = new l[length];
            z8 = 1;
            for (int i13 = 0; i13 < length; i13++) {
                lVarArr2[i13] = a(jSONArray.getJSONObject(i13));
            }
            lVarArr = lVarArr2;
        }
        int i14 = 0;
        switch (string.hashCode()) {
            case -737377923:
                if (string.equals("TextInputAction.done")) {
                    i11 = 0;
                    break;
                }
                i11 = -1;
                break;
            case -737089298:
                if (string.equals("TextInputAction.next")) {
                    i11 = z8;
                    break;
                }
                i11 = -1;
                break;
            case -737080013:
                if (string.equals("TextInputAction.none")) {
                    i11 = i10;
                    break;
                }
                i11 = -1;
                break;
            case -736940669:
                if (string.equals("TextInputAction.send")) {
                    i11 = i9;
                    break;
                }
                i11 = -1;
                break;
            case 469250275:
                if (string.equals("TextInputAction.search")) {
                    i11 = 4;
                    break;
                }
                i11 = -1;
                break;
            case 1241689507:
                if (string.equals("TextInputAction.go")) {
                    i11 = 5;
                    break;
                }
                i11 = -1;
                break;
            case 1539450297:
                if (string.equals("TextInputAction.newline")) {
                    i11 = 6;
                    break;
                }
                i11 = -1;
                break;
            case 2110497650:
                if (string.equals("TextInputAction.previous")) {
                    i11 = 7;
                    break;
                }
                i11 = -1;
                break;
            default:
                i11 = -1;
                break;
        }
        switch (i11) {
            case 0:
                i14 = 6;
                break;
            case 1:
                i14 = 5;
                break;
            case 2:
            case 6:
                i14 = Integer.valueOf((int) z8);
                break;
            case 3:
                i14 = 4;
                break;
            case 4:
                i14 = Integer.valueOf(i9);
                break;
            case 5:
                i14 = Integer.valueOf(i10);
                break;
            case 7:
                i14 = 7;
                break;
        }
        Integer num = i14;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray2 = jSONObject.isNull("contentCommitMimeTypes") ? null : jSONObject.getJSONArray("contentCommitMimeTypes");
        if (jSONArray2 != null) {
            for (int i15 = 0; i15 < jSONArray2.length(); i15++) {
                arrayList.add(jSONArray2.optString(i15));
            }
        }
        if (jSONObject.isNull("hintLocales")) {
            localeArr = null;
        } else {
            JSONArray jSONArray3 = jSONObject.getJSONArray("hintLocales");
            Locale[] localeArr2 = new Locale[jSONArray3.length()];
            for (int i16 = 0; i16 < jSONArray3.length(); i16++) {
                localeArr2[i16] = Locale.forLanguageTag(jSONArray3.optString(i16));
            }
            localeArr = localeArr2;
        }
        boolean optBoolean = jSONObject.optBoolean("obscureText");
        boolean optBoolean2 = jSONObject.optBoolean("autocorrect", z8);
        boolean optBoolean3 = jSONObject.optBoolean("enableSuggestions");
        boolean optBoolean4 = jSONObject.optBoolean("enableIMEPersonalizedLearning");
        boolean optBoolean5 = jSONObject.optBoolean("enableDeltaModel");
        String string2 = jSONObject.getString("textCapitalization");
        int[] e9 = B.j.e(4);
        int length2 = e9.length;
        int i17 = 0;
        while (i17 < length2) {
            int[] iArr = e9;
            int i18 = iArr[i17];
            int i19 = length2;
            if (i18 == 1) {
                str = "TextCapitalization.characters";
            } else if (i18 == i10) {
                str = "TextCapitalization.words";
            } else if (i18 == i9) {
                str = "TextCapitalization.sentences";
            } else {
                if (i18 != i12) {
                    throw null;
                }
                str = "TextCapitalization.none";
            }
            if (str.equals(string2)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("inputType");
                String string3 = jSONObject2.getString("name");
                int[] e10 = B.j.e(13);
                ArrayList arrayList2 = arrayList;
                int length3 = e10.length;
                int i20 = 0;
                while (i20 < length3) {
                    int i21 = length3;
                    int i22 = e10[i20];
                    switch (i22) {
                        case 1:
                            str2 = "TextInputType.text";
                            break;
                        case 2:
                            str2 = "TextInputType.datetime";
                            break;
                        case 3:
                            str2 = "TextInputType.name";
                            break;
                        case 4:
                            str2 = "TextInputType.address";
                            break;
                        case 5:
                            str2 = "TextInputType.number";
                            break;
                        case 6:
                            str2 = "TextInputType.phone";
                            break;
                        case 7:
                            str2 = "TextInputType.multiline";
                            break;
                        case 8:
                            str2 = "TextInputType.emailAddress";
                            break;
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            str2 = "TextInputType.url";
                            break;
                        case 10:
                            str2 = "TextInputType.visiblePassword";
                            break;
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            str2 = "TextInputType.none";
                            break;
                        case 12:
                            str2 = "TextInputType.webSearch";
                            break;
                        case 13:
                            str2 = "TextInputType.twitter";
                            break;
                        default:
                            throw null;
                    }
                    int i23 = i20;
                    if (str2.equals(string3)) {
                        boolean optBoolean6 = jSONObject2.optBoolean("signed", false);
                        String str6 = str5;
                        boolean optBoolean7 = jSONObject2.optBoolean("decimal", false);
                        m mVar2 = new m();
                        mVar2.f8088a = i22;
                        mVar2.f8089b = optBoolean6;
                        mVar2.f8090c = optBoolean7;
                        String string4 = jSONObject.isNull("actionLabel") ? null : jSONObject.getString("actionLabel");
                        if (jSONObject.isNull("autofill")) {
                            str3 = string4;
                            mVar = mVar2;
                        } else {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("autofill");
                            String string5 = jSONObject3.getString("uniqueIdentifier");
                            JSONArray jSONArray4 = jSONObject3.getJSONArray("hints");
                            String string6 = jSONObject3.isNull("hintText") ? null : jSONObject3.getString("hintText");
                            JSONObject jSONObject4 = jSONObject3.getJSONObject("editingValue");
                            String[] strArr = new String[jSONArray4.length()];
                            str3 = string4;
                            int i24 = 0;
                            while (i24 < jSONArray4.length()) {
                                String string7 = jSONArray4.getString(i24);
                                int i25 = i24;
                                m mVar3 = mVar2;
                                char c9 = 26;
                                if (Build.VERSION.SDK_INT >= 26) {
                                    string7.getClass();
                                    switch (string7.hashCode()) {
                                        case -2058889126:
                                            str4 = str6;
                                            if (string7.equals("birthdayYear")) {
                                                c9 = 0;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1917283616:
                                            str4 = str6;
                                            if (string7.equals("oneTimeCode")) {
                                                c9 = 1;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1844815832:
                                            str4 = str6;
                                            if (string7.equals(str4)) {
                                                c9 = 2;
                                                break;
                                            }
                                            c9 = 65535;
                                            break;
                                        case -1825589953:
                                            if (string7.equals("telephoneNumberNational")) {
                                                str4 = str6;
                                                c9 = 3;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1821235109:
                                            if (string7.equals("newPassword")) {
                                                str4 = str6;
                                                c9 = 4;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1757573738:
                                            if (string7.equals("creditCardSecurityCode")) {
                                                c9 = 5;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1682373820:
                                            if (string7.equals("creditCardExpirationDay")) {
                                                c9 = 6;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1658955742:
                                            if (string7.equals("fullStreetAddress")) {
                                                c9 = 7;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1567118045:
                                            if (string7.equals("telephoneNumberDevice")) {
                                                c3 = '\b';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1476752575:
                                            if (string7.equals("countryName")) {
                                                c3 = '\t';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1413737489:
                                            if (string7.equals("middleInitial")) {
                                                c3 = '\n';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1377792129:
                                            if (string7.equals("addressCity")) {
                                                c3 = 11;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1249512767:
                                            if (string7.equals("gender")) {
                                                c3 = '\f';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1186060294:
                                            if (string7.equals("postalAddressExtendedPostalCode")) {
                                                c9 = '\r';
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -1151034798:
                                            if (string7.equals("creditCardNumber")) {
                                                c3 = 14;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -835992323:
                                            if (string7.equals("namePrefix")) {
                                                c3 = 15;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -818219584:
                                            if (string7.equals("middleName")) {
                                                c3 = 16;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -747304516:
                                            if (string7.equals("nameSuffix")) {
                                                c3 = 17;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -613980922:
                                            if (string7.equals("creditCardExpirationDate")) {
                                                c3 = 18;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -613352043:
                                            if (string7.equals("creditCardExpirationYear")) {
                                                c3 = 19;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -549230602:
                                            if (string7.equals("telephoneNumberCountryCode")) {
                                                c3 = 20;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case -265713450:
                                            if (string7.equals("username")) {
                                                c3 = 21;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 3373707:
                                            if (string7.equals("name")) {
                                                c3 = 22;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 96619420:
                                            if (string7.equals("email")) {
                                                c3 = 23;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 253202685:
                                            if (string7.equals("addressState")) {
                                                c3 = 24;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 588174851:
                                            if (string7.equals("birthdayMonth")) {
                                                c3 = 25;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 798554127:
                                            break;
                                        case 892233837:
                                            if (string7.equals("telephoneNumber")) {
                                                c3 = 27;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 991032982:
                                            if (string7.equals("newUsername")) {
                                                c3 = 28;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 1069376125:
                                            if (string7.equals("birthday")) {
                                                c3 = 29;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 1216985755:
                                            if (string7.equals("password")) {
                                                c3 = 30;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 1469046696:
                                            if (string7.equals("givenName")) {
                                                c3 = 31;
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 1662667945:
                                            if (string7.equals("postalAddress")) {
                                                c3 = ' ';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 1921869058:
                                            if (string7.equals("postalAddressExtended")) {
                                                c3 = '!';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 2011152728:
                                            if (string7.equals("postalCode")) {
                                                c3 = '\"';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        case 2011773919:
                                            if (string7.equals("birthdayDay")) {
                                                c3 = '#';
                                                c9 = c3;
                                                str4 = str6;
                                                break;
                                            }
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                        default:
                                            str4 = str6;
                                            c9 = 65535;
                                            break;
                                    }
                                    switch (c9) {
                                        case 0:
                                            string7 = "birthDateYear";
                                            break;
                                        case 1:
                                            string7 = "smsOTPCode";
                                            break;
                                        case 2:
                                            string7 = str4;
                                            break;
                                        case 3:
                                            string7 = "phoneNational";
                                            break;
                                        case 4:
                                            string7 = "newPassword";
                                            break;
                                        case 5:
                                            string7 = "creditCardSecurityCode";
                                            break;
                                        case 6:
                                            string7 = "creditCardExpirationDay";
                                            break;
                                        case 7:
                                            string7 = "streetAddress";
                                            break;
                                        case '\b':
                                            string7 = "phoneNumberDevice";
                                            break;
                                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                            string7 = "addressCountry";
                                            break;
                                        case '\n':
                                            string7 = "personMiddleInitial";
                                            break;
                                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                            string7 = "addressLocality";
                                            break;
                                        case '\f':
                                            string7 = "gender";
                                            break;
                                        case '\r':
                                            string7 = "extendedPostalCode";
                                            break;
                                        case 14:
                                            string7 = "creditCardNumber";
                                            break;
                                        case 15:
                                            string7 = "personNamePrefix";
                                            break;
                                        case 16:
                                            string7 = "personMiddleName";
                                            break;
                                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                            string7 = "personNameSuffix";
                                            break;
                                        case 18:
                                            string7 = "creditCardExpirationDate";
                                            break;
                                        case 19:
                                            string7 = "creditCardExpirationYear";
                                            break;
                                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                            string7 = "phoneCountryCode";
                                            break;
                                        case 21:
                                            string7 = "username";
                                            break;
                                        case 22:
                                            string7 = "personName";
                                            break;
                                        case 23:
                                            string7 = "emailAddress";
                                            break;
                                        case 24:
                                            string7 = "addressRegion";
                                            break;
                                        case 25:
                                            string7 = "birthDateMonth";
                                            break;
                                        case 26:
                                            string7 = "personFamilyName";
                                            break;
                                        case 27:
                                            string7 = "phoneNumber";
                                            break;
                                        case 28:
                                            string7 = "newUsername";
                                            break;
                                        case 29:
                                            string7 = "birthDateFull";
                                            break;
                                        case 30:
                                            string7 = "password";
                                            break;
                                        case 31:
                                            string7 = "personGivenName";
                                            break;
                                        case ' ':
                                            string7 = "postalAddress";
                                            break;
                                        case '!':
                                            string7 = "extendedAddress";
                                            break;
                                        case '\"':
                                            string7 = "postalCode";
                                            break;
                                        case '#':
                                            string7 = "birthDateDay";
                                            break;
                                    }
                                } else {
                                    str4 = str6;
                                }
                                strArr[i25] = string7;
                                str6 = str4;
                                i24 = i25 + 1;
                                mVar2 = mVar3;
                            }
                            mVar = mVar2;
                            r18 = new B(string5, strArr, string6, n.a(jSONObject4));
                        }
                        return new l(optBoolean, optBoolean2, optBoolean3, optBoolean4, optBoolean5, i18, mVar, num, str3, r18, (String[]) arrayList2.toArray(new String[arrayList2.size()]), lVarArr, localeArr);
                    }
                    i20 = i23 + 1;
                    str5 = str5;
                    length3 = i21;
                }
                throw new NoSuchFieldException(U4.e.h("No such TextInputType: ", string3));
            }
            i17++;
            arrayList = arrayList;
            str5 = str5;
            e9 = iArr;
            length2 = i19;
            i12 = 4;
            i9 = 3;
            i10 = 2;
        }
        throw new NoSuchFieldException(U4.e.h("No such TextCapitalization: ", string2));
    }
}
