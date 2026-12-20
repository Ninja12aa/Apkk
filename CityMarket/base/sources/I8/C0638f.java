package I8;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Locale;

/* JADX INFO: renamed from: I8.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0638f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f3046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P f3047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f3048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f3049d;

    public C0638f(Context context) {
        if (context != null) {
            this.f3048c = context.getApplicationContext();
        }
        this.f3046a = new P();
        this.f3047b = new P();
    }

    /* JADX WARN: Code duplicated, block: B:57:0x010f A[LOOP:0: B:3:0x0015->B:57:0x010f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x010d A[SYNTHETIC] */
    public final void a(int i10, String str) {
        P p10;
        String host;
        String string;
        boolean zMatches;
        String string2;
        StringBuilder sb2;
        W.a("Builder.setCollectURL(int type,String collectURL) is execute.TYPE : " + i10);
        String[] strArr = L.f2980a;
        boolean z10 = false;
        for (int i11 = 0; i11 < 16; i11++) {
            String str2 = strArr[i11];
            if (TextUtils.isEmpty(str)) {
                W.c("hmsSdk", "url is null");
                host = str;
            } else {
                host = null;
                try {
                    if (!URLUtil.isNetworkUrl(str) || str.toLowerCase(Locale.US).startsWith("http:")) {
                        W.b("hmsSdk", "url don't starts with https");
                    } else {
                        host = new URI(str).getHost();
                    }
                } catch (URISyntaxException e10) {
                    W.b("hmsSdk", "getHostByURI error : " + e10.getMessage());
                }
            }
            if (TextUtils.isEmpty(host) || TextUtils.isEmpty(str2)) {
                string = "url or whitelistHash is null";
            } else {
                if (TextUtils.isEmpty(host)) {
                    W.c("hmsSdk", "url is null");
                    string2 = host;
                } else {
                    String[] strArrSplit = host.split("\\.");
                    if (strArrSplit.length < 2) {
                        string2 = "";
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append(strArrSplit[strArrSplit.length - 2]);
                        stringBuffer.append(".");
                        stringBuffer.append(strArrSplit[strArrSplit.length - 1]);
                        string2 = stringBuffer.toString();
                    }
                }
                if (TextUtils.isEmpty(string2)) {
                    string = "get urlLastNStr is null";
                } else {
                    if (str2.equals(Q8.b.a(host))) {
                        zMatches = true;
                    } else if (str2.equals(Q8.b.a(string2))) {
                        try {
                            String strSubstring = host.substring(0, host.length() - string2.length());
                            zMatches = !strSubstring.endsWith(".") ? false : strSubstring.matches("^[A-Za-z0-9.-]+$");
                        } catch (IndexOutOfBoundsException e11) {
                            e = e11;
                            sb2 = new StringBuilder("IndexOutOfBoundsException");
                            sb2.append(e.getMessage());
                            string = sb2.toString();
                            W.b("hmsSdk", string);
                        } catch (Exception e12) {
                            e = e12;
                            sb2 = new StringBuilder("Exception : ");
                            sb2.append(e.getMessage());
                            string = sb2.toString();
                            W.b("hmsSdk", string);
                        }
                    }
                    if (zMatches) {
                        z10 = true;
                        break;
                    }
                }
            }
            W.b("hmsSdk", string);
            if (zMatches) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            str = "";
        }
        if (i10 == 0) {
            p10 = this.f3046a;
        } else {
            if (i10 != 1) {
                W.f("hmsSdk", "Builder.setCollectURL(int type,String collectURL): invalid type!");
                return;
            }
            p10 = this.f3047b;
        }
        p10.f2989a = str;
    }
}
