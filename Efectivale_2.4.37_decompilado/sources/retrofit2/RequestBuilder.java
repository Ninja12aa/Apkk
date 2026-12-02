package retrofit2;

import a6.o;
import a6.t;
import a6.u;
import a6.v;
import a6.w;
import a6.y;
import a6.z;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okio.BufferedSink;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class RequestBuilder {
    private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
    private final u baseUrl;

    @Nullable
    private z body;

    @Nullable
    private v contentType;

    @Nullable
    private o.a formBuilder;
    private final boolean hasBody;
    private final t.a headersBuilder;
    private final String method;

    @Nullable
    private w.a multipartBuilder;

    @Nullable
    private String relativeUrl;
    private final y.a requestBuilder = new y.a();

    @Nullable
    private u.a urlBuilder;
    private static final char[] HEX_DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class ContentTypeOverridingRequestBody extends z {
        private final v contentType;
        private final z delegate;

        ContentTypeOverridingRequestBody(z zVar, v vVar) {
            this.delegate = zVar;
            this.contentType = vVar;
        }

        @Override // a6.z
        public long contentLength() {
            return this.delegate.contentLength();
        }

        @Override // a6.z
        public v contentType() {
            return this.contentType;
        }

        @Override // a6.z
        public void writeTo(BufferedSink bufferedSink) {
            this.delegate.writeTo(bufferedSink);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public RequestBuilder(String str, u uVar, @Nullable String str2, @Nullable t tVar, @Nullable v vVar, boolean z6, boolean z7, boolean z8) {
        this.method = str;
        this.baseUrl = uVar;
        this.relativeUrl = str2;
        this.contentType = vVar;
        this.hasBody = z6;
        if (tVar != null) {
            this.headersBuilder = tVar.d();
        } else {
            this.headersBuilder = new t.a();
        }
        if (z7) {
            this.formBuilder = new o.a();
        } else if (z8) {
            w.a aVar = new w.a();
            this.multipartBuilder = aVar;
            aVar.d(w.f371k);
        }
    }

    private static String canonicalizeForPath(String str, boolean z6) {
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            int codePointAt = str.codePointAt(i6);
            if (codePointAt >= 32 && codePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePointAt) == -1 && (z6 || (codePointAt != 47 && codePointAt != 37))) {
                i6 += Character.charCount(codePointAt);
            } else {
                okio.e eVar = new okio.e();
                eVar.N(str, 0, i6);
                canonicalizeForPath(eVar, str, i6, length, z6);
                return eVar.w0();
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addFormField(String str, String str2, boolean z6) {
        if (z6) {
            this.formBuilder.b(str, str2);
        } else {
            this.formBuilder.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addHeader(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            try {
                this.contentType = v.e(str2);
                return;
            } catch (IllegalArgumentException e6) {
                throw new IllegalArgumentException("Malformed content type: " + str2, e6);
            }
        }
        this.headersBuilder.a(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addHeaders(t tVar) {
        this.headersBuilder.b(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addPart(t tVar, z zVar) {
        this.multipartBuilder.a(tVar, zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addPathParam(String str, String str2, boolean z6) {
        if (this.relativeUrl != null) {
            String canonicalizeForPath = canonicalizeForPath(str2, z6);
            String replace = this.relativeUrl.replace("{" + str + "}", canonicalizeForPath);
            if (!PATH_TRAVERSAL.matcher(replace).matches()) {
                this.relativeUrl = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addQueryParam(String str, @Nullable String str2, boolean z6) {
        String str3 = this.relativeUrl;
        if (str3 != null) {
            u.a k6 = this.baseUrl.k(str3);
            this.urlBuilder = k6;
            if (k6 != null) {
                this.relativeUrl = null;
            } else {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        if (z6) {
            this.urlBuilder.a(str, str2);
        } else {
            this.urlBuilder.b(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void addTag(Class<T> cls, @Nullable T t6) {
        this.requestBuilder.o(cls, t6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public y.a get() {
        u p6;
        u.a aVar = this.urlBuilder;
        if (aVar != null) {
            p6 = aVar.c();
        } else {
            p6 = this.baseUrl.p(this.relativeUrl);
            if (p6 == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.baseUrl + ", Relative: " + this.relativeUrl);
            }
        }
        z zVar = this.body;
        if (zVar == null) {
            o.a aVar2 = this.formBuilder;
            if (aVar2 != null) {
                zVar = aVar2.c();
            } else {
                w.a aVar3 = this.multipartBuilder;
                if (aVar3 != null) {
                    zVar = aVar3.c();
                } else if (this.hasBody) {
                    zVar = z.create((v) null, new byte[0]);
                }
            }
        }
        v vVar = this.contentType;
        if (vVar != null) {
            if (zVar != null) {
                zVar = new ContentTypeOverridingRequestBody(zVar, vVar);
            } else {
                this.headersBuilder.a("Content-Type", vVar.toString());
            }
        }
        return this.requestBuilder.q(p6).l(this.headersBuilder.e()).m(this.method, zVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setBody(z zVar) {
        this.body = zVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setRelativeUrl(Object obj) {
        this.relativeUrl = obj.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addPart(w.c cVar) {
        this.multipartBuilder.b(cVar);
    }

    private static void canonicalizeForPath(okio.e eVar, String str, int i6, int i7, boolean z6) {
        okio.e eVar2 = null;
        while (i6 < i7) {
            int codePointAt = str.codePointAt(i6);
            if (!z6 || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt >= 32 && codePointAt < 127 && PATH_SEGMENT_ALWAYS_ENCODE_SET.indexOf(codePointAt) == -1 && (z6 || (codePointAt != 47 && codePointAt != 37))) {
                    eVar.n(codePointAt);
                } else {
                    if (eVar2 == null) {
                        eVar2 = new okio.e();
                    }
                    eVar2.n(codePointAt);
                    while (!eVar2.u()) {
                        byte readByte = eVar2.readByte();
                        eVar.writeByte(37);
                        char[] cArr = HEX_DIGITS;
                        eVar.writeByte(cArr[((readByte & 255) >> 4) & 15]);
                        eVar.writeByte(cArr[readByte & 15]);
                    }
                }
            }
            i6 += Character.charCount(codePointAt);
        }
    }
}
