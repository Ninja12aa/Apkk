package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Header {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public static final okio.f PSEUDO_PREFIX;

    @JvmField
    @NotNull
    public static final okio.f RESPONSE_STATUS;

    @NotNull
    public static final String RESPONSE_STATUS_UTF8 = ":status";

    @JvmField
    @NotNull
    public static final okio.f TARGET_AUTHORITY;

    @NotNull
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";

    @JvmField
    @NotNull
    public static final okio.f TARGET_METHOD;

    @NotNull
    public static final String TARGET_METHOD_UTF8 = ":method";

    @JvmField
    @NotNull
    public static final okio.f TARGET_PATH;

    @NotNull
    public static final String TARGET_PATH_UTF8 = ":path";

    @JvmField
    @NotNull
    public static final okio.f TARGET_SCHEME;

    @NotNull
    public static final String TARGET_SCHEME_UTF8 = ":scheme";

    @JvmField
    public final int hpackSize;

    @JvmField
    @NotNull
    public final okio.f name;

    @JvmField
    @NotNull
    public final okio.f value;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f.a aVar = okio.f.f14177g;
        PSEUDO_PREFIX = aVar.d(":");
        RESPONSE_STATUS = aVar.d(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = aVar.d(TARGET_METHOD_UTF8);
        TARGET_PATH = aVar.d(TARGET_PATH_UTF8);
        TARGET_SCHEME = aVar.d(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = aVar.d(TARGET_AUTHORITY_UTF8);
    }

    public Header(@NotNull okio.f fVar, @NotNull okio.f fVar2) {
        s5.h.f(fVar, "name");
        s5.h.f(fVar2, "value");
        this.name = fVar;
        this.value = fVar2;
        this.hpackSize = fVar.z() + 32 + fVar2.z();
    }

    public static /* synthetic */ Header copy$default(Header header, okio.f fVar, okio.f fVar2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            fVar = header.name;
        }
        if ((i6 & 2) != 0) {
            fVar2 = header.value;
        }
        return header.copy(fVar, fVar2);
    }

    @NotNull
    public final okio.f component1() {
        return this.name;
    }

    @NotNull
    public final okio.f component2() {
        return this.value;
    }

    @NotNull
    public final Header copy(@NotNull okio.f fVar, @NotNull okio.f fVar2) {
        s5.h.f(fVar, "name");
        s5.h.f(fVar2, "value");
        return new Header(fVar, fVar2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        if (s5.h.a(this.name, header.name) && s5.h.a(this.value, header.value)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name.F() + ": " + this.value.F();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Header(@NotNull String str, @NotNull String str2) {
        this(r0.d(str), r0.d(str2));
        s5.h.f(str, "name");
        s5.h.f(str2, "value");
        f.a aVar = okio.f.f14177g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@NotNull okio.f fVar, @NotNull String str) {
        this(fVar, okio.f.f14177g.d(str));
        s5.h.f(fVar, "name");
        s5.h.f(str, "value");
    }
}
