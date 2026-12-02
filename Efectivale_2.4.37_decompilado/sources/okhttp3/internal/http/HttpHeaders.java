package okhttp3.internal.http;

import a6.a0;
import a6.t;
import a6.u;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.c0;
import kotlin.jvm.JvmName;
import kotlin.text.l;
import okhttp3.CookieJar;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.platform.Platform;
import okio.e;
import okio.f;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@JvmName
/* loaded from: classes.dex */
public final class HttpHeaders {

    @NotNull
    private static final f QUOTED_STRING_DELIMITERS;

    @NotNull
    private static final f TOKEN_DELIMITERS;

    static {
        f.a aVar = f.f14177g;
        QUOTED_STRING_DELIMITERS = aVar.d("\"\\");
        TOKEN_DELIMITERS = aVar.d("\t ,=");
    }

    @Deprecated
    public static final boolean hasBody(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        return promisesBody(a0Var);
    }

    @NotNull
    public static final List<a6.f> parseChallenges(@NotNull t tVar, @NotNull String str) {
        h.f(tVar, "<this>");
        h.f(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = tVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (l.r(str, tVar.c(i6), true)) {
                try {
                    readChallengeHeader(new e().H(tVar.f(i6)), arrayList);
                } catch (EOFException e6) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e6);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        if (h.a(a0Var.x0().i(), "HEAD")) {
            return false;
        }
        int B = a0Var.B();
        if (((B >= 100 && B < 200) || B == 204 || B == 304) && _UtilJvmKt.headersContentLength(a0Var) == -1 && !l.r("chunked", a0.W(a0Var, "Transfer-Encoding", null, 2, null), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bc, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00bc, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void readChallengeHeader(e eVar, List<a6.f> list) {
        String readToken;
        int skipAll;
        String readToken2;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    skipCommasAndWhitespace(eVar);
                    str = readToken(eVar);
                    if (str == null) {
                        return;
                    }
                }
                boolean skipCommasAndWhitespace = skipCommasAndWhitespace(eVar);
                readToken = readToken(eVar);
                if (readToken == null) {
                    if (eVar.u()) {
                        list.add(new a6.f(str, c0.d()));
                        return;
                    }
                    return;
                }
                skipAll = _UtilCommonKt.skipAll(eVar, (byte) 61);
                boolean skipCommasAndWhitespace2 = skipCommasAndWhitespace(eVar);
                if (skipCommasAndWhitespace || (!skipCommasAndWhitespace2 && !eVar.u())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int skipAll2 = skipAll + _UtilCommonKt.skipAll(eVar, (byte) 61);
                    while (true) {
                        if (readToken == null) {
                            readToken = readToken(eVar);
                            if (!skipCommasAndWhitespace(eVar)) {
                                skipAll2 = _UtilCommonKt.skipAll(eVar, (byte) 61);
                            }
                        }
                        if (skipAll2 != 0) {
                            if (skipAll2 <= 1 && !skipCommasAndWhitespace(eVar)) {
                                if (startsWith(eVar, (byte) 34)) {
                                    readToken2 = readQuotedString(eVar);
                                } else {
                                    readToken2 = readToken(eVar);
                                }
                                if (readToken2 != null && ((String) linkedHashMap.put(readToken, readToken2)) == null) {
                                    if (!skipCommasAndWhitespace(eVar) && !eVar.u()) {
                                        return;
                                    } else {
                                        readToken = null;
                                    }
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                    }
                    list.add(new a6.f(str, linkedHashMap));
                    str = readToken;
                }
            }
            Map singletonMap = Collections.singletonMap(null, readToken + l.u("=", skipAll));
            h.e(singletonMap, "singletonMap(...)");
            list.add(new a6.f(str, singletonMap));
        }
    }

    private static final String readQuotedString(e eVar) {
        if (eVar.readByte() == 34) {
            e eVar2 = new e();
            while (true) {
                long T = eVar.T(QUOTED_STRING_DELIMITERS);
                if (T == -1) {
                    return null;
                }
                if (eVar.R(T) == 34) {
                    eVar2.write(eVar, T);
                    eVar.readByte();
                    return eVar2.w0();
                }
                if (eVar.size() == T + 1) {
                    return null;
                }
                eVar2.write(eVar, T);
                eVar.readByte();
                eVar2.write(eVar, 1L);
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    private static final String readToken(e eVar) {
        long T = eVar.T(TOKEN_DELIMITERS);
        if (T == -1) {
            T = eVar.size();
        }
        if (T != 0) {
            return eVar.f(T);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull CookieJar cookieJar, @NotNull u uVar, @NotNull t tVar) {
        h.f(cookieJar, "<this>");
        h.f(uVar, "url");
        h.f(tVar, "headers");
        if (cookieJar != CookieJar.f14047b) {
            List e6 = a6.l.f297k.e(uVar, tVar);
            if (e6.isEmpty()) {
                return;
            }
            cookieJar.a(uVar, e6);
        }
    }

    private static final boolean skipCommasAndWhitespace(e eVar) {
        boolean z6 = false;
        while (!eVar.u()) {
            byte R = eVar.R(0L);
            if (R == 44) {
                eVar.readByte();
                z6 = true;
            } else {
                if (R != 32 && R != 9) {
                    break;
                }
                eVar.readByte();
            }
        }
        return z6;
    }

    private static final boolean startsWith(e eVar, byte b7) {
        if (!eVar.u() && eVar.R(0L) == b7) {
            return true;
        }
        return false;
    }
}
