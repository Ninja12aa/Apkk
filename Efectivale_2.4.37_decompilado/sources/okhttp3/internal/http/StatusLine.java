package okhttp3.internal.http;

import a6.a0;
import a6.x;
import com.onesignal.OneSignalDbContract;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.text.l;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class StatusLine {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    public final int code;

    @JvmField
    @NotNull
    public final String message;

    @JvmField
    @NotNull
    public final x protocol;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final StatusLine get(@NotNull a0 a0Var) {
            h.f(a0Var, "response");
            return new StatusLine(a0Var.v0(), a0Var.B(), a0Var.f0());
        }

        @NotNull
        public final StatusLine parse(@NotNull String str) {
            x xVar;
            int i6;
            String str2;
            h.f(str, "statusLine");
            if (l.C(str, "HTTP/1.", false, 2, null)) {
                i6 = 9;
                if (str.length() >= 9 && str.charAt(8) == ' ') {
                    int charAt = str.charAt(7) - '0';
                    if (charAt != 0) {
                        if (charAt == 1) {
                            xVar = x.f388g;
                        } else {
                            throw new ProtocolException("Unexpected status line: " + str);
                        }
                    } else {
                        xVar = x.f387f;
                    }
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
            } else if (l.C(str, "ICY ", false, 2, null)) {
                xVar = x.f387f;
                i6 = 4;
            } else if (l.C(str, "SOURCETABLE ", false, 2, null)) {
                xVar = x.f388g;
                i6 = 12;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int i7 = i6 + 3;
            if (str.length() >= i7) {
                String substring = str.substring(i6, i7);
                h.e(substring, "substring(...)");
                Integer j6 = l.j(substring);
                if (j6 != null) {
                    int intValue = j6.intValue();
                    if (str.length() > i7) {
                        if (str.charAt(i7) == ' ') {
                            str2 = str.substring(i6 + 4);
                            h.e(str2, "substring(...)");
                        } else {
                            throw new ProtocolException("Unexpected status line: " + str);
                        }
                    } else {
                        str2 = "";
                    }
                    return new StatusLine(xVar, intValue, str2);
                }
                throw new ProtocolException("Unexpected status line: " + str);
            }
            throw new ProtocolException("Unexpected status line: " + str);
        }

        private Companion() {
        }
    }

    public StatusLine(@NotNull x xVar, int i6, @NotNull String str) {
        h.f(xVar, "protocol");
        h.f(str, OneSignalDbContract.NotificationTable.COLUMN_NAME_MESSAGE);
        this.protocol = xVar;
        this.code = i6;
        this.message = str;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.protocol == x.f387f) {
            sb.append("HTTP/1.0");
        } else {
            sb.append("HTTP/1.1");
        }
        sb.append(' ');
        sb.append(this.code);
        sb.append(' ');
        sb.append(this.message);
        return sb.toString();
    }
}
