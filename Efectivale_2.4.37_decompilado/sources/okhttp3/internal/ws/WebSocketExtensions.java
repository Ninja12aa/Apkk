package okhttp3.internal.ws;

import a6.k;
import a6.t;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.text.l;
import okhttp3.internal._UtilCommonKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@IgnoreJRERequirement
/* loaded from: classes.dex */
public final class WebSocketExtensions {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";

    @JvmField
    @Nullable
    public final Integer clientMaxWindowBits;

    @JvmField
    public final boolean clientNoContextTakeover;

    @JvmField
    public final boolean perMessageDeflate;

    @JvmField
    @Nullable
    public final Integer serverMaxWindowBits;

    @JvmField
    public final boolean serverNoContextTakeover;

    @JvmField
    public final boolean unknownValues;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final WebSocketExtensions parse(@NotNull t tVar) {
            String str;
            h.f(tVar, "responseHeaders");
            int size = tVar.size();
            boolean z6 = false;
            Integer num = null;
            boolean z7 = false;
            Integer num2 = null;
            boolean z8 = false;
            boolean z9 = false;
            for (int i6 = 0; i6 < size; i6++) {
                if (l.r(tVar.c(i6), WebSocketExtensions.HEADER_WEB_SOCKET_EXTENSION, true)) {
                    String f6 = tVar.f(i6);
                    int i7 = 0;
                    while (i7 < f6.length()) {
                        int i8 = i7;
                        int delimiterOffset$default = _UtilCommonKt.delimiterOffset$default(f6, ',', i8, 0, 4, (Object) null);
                        int delimiterOffset = _UtilCommonKt.delimiterOffset(f6, ';', i8, delimiterOffset$default);
                        String trimSubstring = _UtilCommonKt.trimSubstring(f6, i8, delimiterOffset);
                        int i9 = delimiterOffset + 1;
                        if (l.r(trimSubstring, "permessage-deflate", true)) {
                            if (!z6) {
                                z9 = true;
                                while (i9 < delimiterOffset$default) {
                                    int delimiterOffset2 = _UtilCommonKt.delimiterOffset(f6, ';', i9, delimiterOffset$default);
                                    int delimiterOffset3 = _UtilCommonKt.delimiterOffset(f6, '=', i9, delimiterOffset2);
                                    String trimSubstring2 = _UtilCommonKt.trimSubstring(f6, i9, delimiterOffset3);
                                    if (delimiterOffset3 < delimiterOffset2) {
                                        str = l.k0(_UtilCommonKt.trimSubstring(f6, delimiterOffset3 + 1, delimiterOffset2), "\"");
                                    } else {
                                        str = null;
                                    }
                                    int i10 = delimiterOffset2 + 1;
                                    if (l.r(trimSubstring2, "client_max_window_bits", true)) {
                                        if (num != null) {
                                            z9 = true;
                                        }
                                        if (str != null) {
                                            num = l.j(str);
                                        } else {
                                            num = null;
                                        }
                                        if (num == null) {
                                            i9 = i10;
                                        } else {
                                            i9 = i10;
                                        }
                                    } else if (l.r(trimSubstring2, "client_no_context_takeover", true)) {
                                        if (z7) {
                                            z9 = true;
                                        }
                                        if (str != null) {
                                            z9 = true;
                                        }
                                        i9 = i10;
                                        z7 = true;
                                    } else {
                                        if (l.r(trimSubstring2, "server_max_window_bits", true)) {
                                            if (num2 != null) {
                                                z9 = true;
                                            }
                                            if (str != null) {
                                                num2 = l.j(str);
                                            } else {
                                                num2 = null;
                                            }
                                            if (num2 != null) {
                                                i9 = i10;
                                            }
                                        } else if (l.r(trimSubstring2, "server_no_context_takeover", true)) {
                                            if (z8) {
                                                z9 = true;
                                            }
                                            if (str != null) {
                                                z9 = true;
                                            }
                                            i9 = i10;
                                            z8 = true;
                                        }
                                        i9 = i10;
                                    }
                                }
                                i7 = i9;
                                z6 = true;
                            }
                            z9 = true;
                        } else {
                            i7 = i9;
                            z9 = true;
                        }
                    }
                }
            }
            return new WebSocketExtensions(z6, num, z7, num2, z8, z9);
        }

        private Companion() {
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions webSocketExtensions, boolean z6, Integer num, boolean z7, Integer num2, boolean z8, boolean z9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = webSocketExtensions.perMessageDeflate;
        }
        if ((i6 & 2) != 0) {
            num = webSocketExtensions.clientMaxWindowBits;
        }
        if ((i6 & 4) != 0) {
            z7 = webSocketExtensions.clientNoContextTakeover;
        }
        if ((i6 & 8) != 0) {
            num2 = webSocketExtensions.serverMaxWindowBits;
        }
        if ((i6 & 16) != 0) {
            z8 = webSocketExtensions.serverNoContextTakeover;
        }
        if ((i6 & 32) != 0) {
            z9 = webSocketExtensions.unknownValues;
        }
        boolean z10 = z8;
        boolean z11 = z9;
        return webSocketExtensions.copy(z6, num, z7, num2, z10, z11);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    @Nullable
    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    @Nullable
    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    @NotNull
    public final WebSocketExtensions copy(boolean z6, @Nullable Integer num, boolean z7, @Nullable Integer num2, boolean z8, boolean z9) {
        return new WebSocketExtensions(z6, num, z7, num2, z8, z9);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        if (this.perMessageDeflate == webSocketExtensions.perMessageDeflate && h.a(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && h.a(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int a7 = k.a(this.perMessageDeflate) * 31;
        Integer num = this.clientMaxWindowBits;
        int i6 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int a8 = (((a7 + hashCode) * 31) + k.a(this.clientNoContextTakeover)) * 31;
        Integer num2 = this.serverMaxWindowBits;
        if (num2 != null) {
            i6 = num2.hashCode();
        }
        return ((((a8 + i6) * 31) + k.a(this.serverNoContextTakeover)) * 31) + k.a(this.unknownValues);
    }

    public final boolean noContextTakeover(boolean z6) {
        if (z6) {
            return this.clientNoContextTakeover;
        }
        return this.serverNoContextTakeover;
    }

    @NotNull
    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }

    public WebSocketExtensions(boolean z6, @Nullable Integer num, boolean z7, @Nullable Integer num2, boolean z8, boolean z9) {
        this.perMessageDeflate = z6;
        this.clientMaxWindowBits = num;
        this.clientNoContextTakeover = z7;
        this.serverMaxWindowBits = num2;
        this.serverNoContextTakeover = z8;
        this.unknownValues = z9;
    }

    public /* synthetic */ WebSocketExtensions(boolean z6, Integer num, boolean z7, Integer num2, boolean z8, boolean z9, int i6, f fVar) {
        this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? null : num, (i6 & 4) != 0 ? false : z7, (i6 & 8) != 0 ? null : num2, (i6 & 16) != 0 ? false : z8, (i6 & 32) != 0 ? false : z9);
    }
}
