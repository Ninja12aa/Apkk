package I8;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class X {

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a0 A[PHI: r3 r5 r6 r8
      0x00a0: PHI (r3v18 ??) = (r3v56 ??), (r3v57 ??), (r3v58 ??), (r3v59 ??), (r3v60 ??), (r3v61 ??), (r3v62 ??) binds: [B:43:0x009e, B:69:0x0104, B:63:0x00ec, B:51:0x00be, B:57:0x00d5, B:75:0x011c, B:81:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r5v17 ??) = (r5v21 ??), (r5v22 ??), (r5v23 ??), (r5v24 ??), (r5v25 ??), (r5v26 ??), (r5v27 ??) binds: [B:43:0x009e, B:69:0x0104, B:63:0x00ec, B:51:0x00be, B:57:0x00d5, B:75:0x011c, B:81:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r6v38 I8.H) = (r6v21 I8.H), (r6v24 I8.H), (r6v27 I8.H), (r6v30 I8.H), (r6v33 I8.H), (r6v36 I8.H), (r6v41 I8.H) binds: [B:43:0x009e, B:69:0x0104, B:63:0x00ec, B:51:0x00be, B:57:0x00d5, B:75:0x011c, B:81:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r8v26 ??) = (r8v37 ??), (r8v38 ??), (r8v39 ??), (r8v40 ??), (r8v41 ??), (r8v42 ??), (r8v43 ??) binds: [B:43:0x009e, B:69:0x0104, B:63:0x00ec, B:51:0x00be, B:57:0x00d5, B:75:0x011c, B:81:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x0142  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63 */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65 */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.io.BufferedOutputStream, java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v42, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52, types: [I8.H] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36, types: [java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static H a(String str, byte[] bArr, HashMap map) throws Throwable {
        ?? B10;
        ?? bufferedOutputStream;
        ?? r10;
        H h10;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        ?? r17;
        ?? r18;
        ?? r19;
        ?? r20;
        if (TextUtils.isEmpty(str)) {
            return new H(-100, "");
        }
        ?? r21 = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
         = 0;
        ?? r22 = 0;
        int responseCode = -102;
        try {
            try {
                B10 = b(str, bArr.length, map);
                try {
                    if (B10 == 0) {
                        H h11 = new H(-101, "");
                        if (B10 != 0) {
                            B8.h.h(B10);
                        }
                        B10 = h11;
                    } else {
                        map = B10.getOutputStream();
                        try {
                            bufferedOutputStream = new BufferedOutputStream(map);
                            try {
                                bufferedOutputStream.write(bArr);
                                bufferedOutputStream.flush();
                                responseCode = B10.getResponseCode();
                                H h12 = new H(responseCode, c(B10));
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                B8.h.h(B10);
                                B10 = h12;
                                r22 = h12;
                            } catch (a unused) {
                                r20 = B10;
                                W.f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                                h10 = new H(-101, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r20;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r20;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r20 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (SecurityException unused2) {
                                r15 = B10;
                                W.f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r15;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r15;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r15 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (ConnectException unused3) {
                                r14 = B10;
                                W.f("hmsSdk", "Network is unreachable or Connection refused");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r14;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r14;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r14 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (UnknownHostException unused4) {
                                r13 = B10;
                                W.f("hmsSdk", "No address associated with hostname or No network");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r13;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r13;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r13 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (SSLHandshakeException unused5) {
                                r12 = B10;
                                W.f("hmsSdk", "Chain validation failed,Certificate expired");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r12;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r12;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r12 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (SSLPeerUnverifiedException unused6) {
                                r11 = B10;
                                W.f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r11;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r11;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r11 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (IOException unused7) {
                                r10 = B10;
                                W.f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                                h10 = new H(responseCode, "");
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                r19 = r10;
                                r18 = bufferedOutputStream;
                                r17 = map;
                                r21 = r10;
                                r16 = bufferedOutputStream;
                                map = map;
                                if (r10 != 0) {
                                    B8.h.h(r19);
                                    r21 = r19;
                                    r16 = r18;
                                    map = r17;
                                }
                                return h10;
                            } catch (Throwable th) {
                                th = th;
                                B8.h.f(bufferedOutputStream);
                                B8.h.f(map);
                                if (B10 != 0) {
                                    B8.h.h(B10);
                                }
                                throw th;
                            }
                        } catch (a unused8) {
                            bufferedOutputStream = r22;
                            r20 = B10;
                            W.f("hmsSdk", "PostRequest(byte[]): No ssl socket factory set!");
                            h10 = new H(-101, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r20;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r20;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r20 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (SecurityException unused9) {
                            bufferedOutputStream = r22;
                            r15 = B10;
                            W.f("hmsSdk", "SecurityException with HttpClient. Please check INTERNET permission.");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r15;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r15;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r15 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (ConnectException unused10) {
                            bufferedOutputStream = r22;
                            r14 = B10;
                            W.f("hmsSdk", "Network is unreachable or Connection refused");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r14;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r14;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r14 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (UnknownHostException unused11) {
                            bufferedOutputStream = r22;
                            r13 = B10;
                            W.f("hmsSdk", "No address associated with hostname or No network");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r13;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r13;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r13 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (SSLHandshakeException unused12) {
                            bufferedOutputStream = r22;
                            r12 = B10;
                            W.f("hmsSdk", "Chain validation failed,Certificate expired");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r12;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r12;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r12 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (SSLPeerUnverifiedException unused13) {
                            bufferedOutputStream = r22;
                            r11 = B10;
                            W.f("hmsSdk", "Certificate has not been verified,Request is restricted!");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r11;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r11;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r11 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (IOException unused14) {
                            bufferedOutputStream = r22;
                            r10 = B10;
                            W.f("hmsSdk", "events PostRequest(byte[]): IOException occurred.");
                            h10 = new H(responseCode, "");
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            r19 = r10;
                            r18 = bufferedOutputStream;
                            r17 = map;
                            r21 = r10;
                            r16 = bufferedOutputStream;
                            map = map;
                            if (r10 != 0) {
                                B8.h.h(r19);
                                r21 = r19;
                                r16 = r18;
                                map = r17;
                            }
                            return h10;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedOutputStream = r22;
                            B8.h.f(bufferedOutputStream);
                            B8.h.f(map);
                            if (B10 != 0) {
                                B8.h.h(B10);
                            }
                            throw th;
                        }
                    }
                    return B10;
                } catch (a unused15) {
                    map = r22;
                } catch (SecurityException unused16) {
                    map = r22;
                } catch (ConnectException unused17) {
                    map = r22;
                } catch (UnknownHostException unused18) {
                    map = r22;
                } catch (SSLHandshakeException unused19) {
                    map = r22;
                } catch (SSLPeerUnverifiedException unused20) {
                    map = r22;
                } catch (IOException unused21) {
                    map = r22;
                } catch (Throwable th3) {
                    th = th3;
                    map = r22;
                }
            } catch (Throwable th4) {
                th = th4;
                B10 = r21;
                r22 = r16;
            }
        } catch (a unused22) {
            B10 = 0;
            map = 0;
        } catch (SecurityException unused23) {
            B10 = 0;
            map = 0;
        } catch (ConnectException unused24) {
            B10 = 0;
            map = 0;
        } catch (UnknownHostException unused25) {
            B10 = 0;
            map = 0;
        } catch (SSLHandshakeException unused26) {
            B10 = 0;
            map = 0;
        } catch (SSLPeerUnverifiedException unused27) {
            B10 = 0;
            map = 0;
        } catch (IOException unused28) {
            B10 = 0;
            map = 0;
        } catch (Throwable th5) {
            th = th5;
            B10 = 0;
            map = 0;
        }
    }

    public static HttpURLConnection b(String str, int i10, HashMap map) throws ProtocolException, a {
        String str2;
        T8.c cVarA = null;
        if (TextUtils.isEmpty(str)) {
            W.b("hmsSdk", "CreateConnection: invalid urlPath.");
            return null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                cVarA = T8.c.a(AbstractC0635c.s());
            } catch (IOException unused) {
                str2 = "getSocketFactory(): IO Exception!";
                W.f("hmsSdk", str2);
            } catch (IllegalAccessException unused2) {
                str2 = "getSocketFactory(): Illegal Access Exception ";
                W.f("hmsSdk", str2);
            } catch (KeyStoreException unused3) {
                str2 = "getSocketFactory(): Key Store exception";
                W.f("hmsSdk", str2);
            } catch (NoSuchAlgorithmException unused4) {
                str2 = "getSocketFactory(): Algorithm Exception!";
                W.f("hmsSdk", str2);
            } catch (GeneralSecurityException unused5) {
                str2 = "getSocketFactory(): General Security Exception";
                W.f("hmsSdk", str2);
            }
            if (cVarA == null) {
                throw new a("No ssl socket factory set");
            }
            httpsURLConnection.setSSLSocketFactory(cVarA);
            httpsURLConnection.setHostnameVerifier(new U8.a());
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(15000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        httpURLConnection.setRequestProperty("Content-Length", String.valueOf(i10));
        httpURLConnection.setRequestProperty("Connection", "close");
        if (map.size() < 1) {
            return httpURLConnection;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            if (str3 != null && !TextUtils.isEmpty(str3)) {
                httpURLConnection.setRequestProperty(str3, (String) entry.getValue());
            }
        }
        return httpURLConnection;
    }

    public static String c(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            return B8.h.b(inputStream);
        } catch (IOException unused) {
            W.f("hmsSdk", "When Response Content From Connection inputStream operation exception! " + httpURLConnection.getResponseCode());
            return "";
        } finally {
            B8.h.f(inputStream);
        }
    }
}
