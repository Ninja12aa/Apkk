package X2;

import java.net.HttpURLConnection;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class J {
    public static ArrayList a(AbstractList requests, HttpURLConnection httpURLConnection, H1.q qVar) {
        kotlin.jvm.internal.l.f(requests, "requests");
        ArrayList arrayList = new ArrayList(G4.m.i(requests, 10));
        Iterator it = requests.iterator();
        while (it.hasNext()) {
            arrayList.add(new H1.I((H1.F) it.next(), httpURLConnection, new H1.t(qVar)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2 A[Catch: JSONException -> 0x0119, TryCatch #0 {JSONException -> 0x0119, blocks: (B:5:0x0017, B:7:0x001d, B:9:0x0027, B:11:0x002b, B:14:0x0038, B:16:0x0043, B:18:0x004d, B:20:0x0057, B:22:0x005f, B:24:0x0065, B:26:0x006f, B:28:0x0079, B:32:0x00e2, B:67:0x008c, B:70:0x0099, B:72:0x00a2, B:76:0x00b8, B:82:0x00f8, B:84:0x0100, B:85:0x0106), top: B:4:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static H1.I b(H1.F r24, java.net.HttpURLConnection r25, java.lang.Object r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X2.J.b(H1.F, java.net.HttpURLConnection, java.lang.Object, java.lang.Object):H1.I");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList c(java.io.InputStream r11, java.net.HttpURLConnection r12, H1.H r13) {
        /*
            r0 = 1
            java.lang.String r1 = "requests"
            kotlin.jvm.internal.l.f(r13, r1)
            java.lang.String r11 = N1.K.G(r11)
            L3.a r1 = N1.A.f2570c
            H1.K r1 = H1.K.f1862T
            int r2 = r11.length()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r11}
            java.lang.String r3 = "Response (raw)\n  Size: %d\n  Response:\n%s\n"
            java.lang.String r4 = "Response"
            L3.a.r(r1, r4, r3, r2)
            org.json.JSONTokener r1 = new org.json.JSONTokener
            r1.<init>(r11)
            java.lang.Object r1 = r1.nextValue()
            java.lang.String r2 = "resultObject"
            kotlin.jvm.internal.l.e(r1, r2)
            java.util.ArrayList r2 = r13.f1851U
            int r2 = r2.size()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r5 = 0
            if (r2 != r0) goto L7e
            java.lang.Object r6 = r13.get(r5)
            H1.F r6 = (H1.F) r6
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            r7.<init>()     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            java.lang.String r8 = "body"
            r7.put(r8, r1)     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            int r8 = r12.getResponseCode()     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            java.lang.String r9 = "code"
            r7.put(r9, r8)     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            org.json.JSONArray r8 = new org.json.JSONArray     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            r8.<init>()     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            r8.put(r7)     // Catch: java.io.IOException -> L5f org.json.JSONException -> L61
            goto L7f
        L5f:
            r7 = move-exception
            goto L63
        L61:
            r7 = move-exception
            goto L71
        L63:
            H1.I r8 = new H1.I
            H1.t r9 = new H1.t
            r9.<init>(r7)
            r8.<init>(r6, r12, r9)
            r3.add(r8)
            goto L7e
        L71:
            H1.I r8 = new H1.I
            H1.t r9 = new H1.t
            r9.<init>(r7)
            r8.<init>(r6, r12, r9)
            r3.add(r8)
        L7e:
            r8 = r1
        L7f:
            boolean r6 = r8 instanceof org.json.JSONArray
            if (r6 == 0) goto Le5
            r6 = r8
            org.json.JSONArray r6 = (org.json.JSONArray) r6
            int r7 = r6.length()
            if (r7 != r2) goto Le5
            int r2 = r6.length()
        L90:
            if (r5 >= r2) goto Lcd
            java.lang.Object r6 = r13.get(r5)
            H1.F r6 = (H1.F) r6
            r7 = r8
            org.json.JSONArray r7 = (org.json.JSONArray) r7     // Catch: H1.q -> Lac org.json.JSONException -> Lae
            java.lang.Object r7 = r7.get(r5)     // Catch: H1.q -> Lac org.json.JSONException -> Lae
            java.lang.String r9 = "obj"
            kotlin.jvm.internal.l.e(r7, r9)     // Catch: H1.q -> Lac org.json.JSONException -> Lae
            H1.I r7 = b(r6, r12, r7, r1)     // Catch: H1.q -> Lac org.json.JSONException -> Lae
            r3.add(r7)     // Catch: H1.q -> Lac org.json.JSONException -> Lae
            goto Lcb
        Lac:
            r7 = move-exception
            goto Lb0
        Lae:
            r7 = move-exception
            goto Lbe
        Lb0:
            H1.I r9 = new H1.I
            H1.t r10 = new H1.t
            r10.<init>(r7)
            r9.<init>(r6, r12, r10)
            r3.add(r9)
            goto Lcb
        Lbe:
            H1.I r9 = new H1.I
            H1.t r10 = new H1.t
            r10.<init>(r7)
            r9.<init>(r6, r12, r10)
            r3.add(r9)
        Lcb:
            int r5 = r5 + r0
            goto L90
        Lcd:
            L3.a r12 = N1.A.f2570c
            H1.K r12 = H1.K.f1861S
            int r11 = r11.length()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.String r13 = r13.f1850T
            java.lang.Object[] r11 = new java.lang.Object[]{r13, r11, r3}
            java.lang.String r13 = "Response\n  Id: %s\n  Size: %d\n  Responses:\n%s\n"
            L3.a.r(r12, r4, r13, r11)
            return r3
        Le5:
            H1.q r11 = new H1.q
            java.lang.String r12 = "Unexpected number of results"
            r11.<init>(r12)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: X2.J.c(java.io.InputStream, java.net.HttpURLConnection, H1.H):java.util.ArrayList");
    }
}
