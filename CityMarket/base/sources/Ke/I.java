package Ke;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: StringJsonLexer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/I;", "LKe/a;", "", "source", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class I extends AbstractC0882a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f4459e;

    public I(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f4459e = source;
    }

    @Override // Ke.AbstractC0882a
    public boolean b() {
        int i10 = this.f4462a;
        if (i10 == -1) {
            return false;
        }
        while (true) {
            String str = this.f4459e;
            if (i10 >= str.length()) {
                this.f4462a = i10;
                return false;
            }
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f4462a = i10;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i10++;
        }
    }

    @Override // Ke.AbstractC0882a
    @NotNull
    public final String d() {
        g('\"');
        int i10 = this.f4462a;
        String source = this.f4459e;
        int iE = StringsKt.E(source, '\"', i10, false, 4);
        if (iE == -1) {
            j();
            String strC = C0883b.c((byte) 1);
            int i11 = this.f4462a;
            AbstractC0882a.n(this, androidx.camera.camera2.pipe.internal.j.n("Expected ", strC, ", but had '", (i11 == source.length() || i11 < 0) ? "EOF" : String.valueOf(source.charAt(i11)), "' instead"), i11, null, 4);
            throw null;
        }
        int i12 = i10;
        while (i12 < iE) {
            if (source.charAt(i12) == '\\') {
                int iT = this.f4462a;
                Intrinsics.checkNotNullParameter(source, "source");
                char cCharAt = source.charAt(i12);
                boolean z10 = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        this.f4465d.append((CharSequence) getF4459e(), iT, i12);
                        int iT2 = t(i12 + 1);
                        if (iT2 == -1) {
                            AbstractC0882a.n(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iA = iT2 + 1;
                        char cCharAt2 = source.charAt(iT2);
                        if (cCharAt2 == 'u') {
                            iA = a(iA, source);
                        } else {
                            char c10 = cCharAt2 < 'u' ? C0888g.f4475b[cCharAt2] : (char) 0;
                            if (c10 == 0) {
                                AbstractC0882a.n(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            this.f4465d.append(c10);
                        }
                        iT = t(iA);
                        if (iT == -1) {
                            AbstractC0882a.n(this, "Unexpected EOF", iT, null, 4);
                            throw null;
                        }
                    } else {
                        i12++;
                        if (i12 >= source.length()) {
                            this.f4465d.append((CharSequence) getF4459e(), iT, i12);
                            iT = t(i12);
                            if (iT == -1) {
                                AbstractC0882a.n(this, "Unexpected EOF", iT, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                        }
                        cCharAt = source.charAt(i12);
                    }
                    i12 = iT;
                    z10 = true;
                    cCharAt = source.charAt(i12);
                }
                String string = !z10 ? getF4459e().subSequence(iT, i12).toString() : l(iT, i12);
                this.f4462a = i12 + 1;
                return string;
            }
            i12++;
        }
        this.f4462a = iE + 1;
        String strSubstring = source.substring(i10, iE);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // Ke.AbstractC0882a
    public byte e() {
        String str;
        int i10 = this.f4462a;
        while (true) {
            str = this.f4459e;
            if (i10 == -1 || i10 >= str.length()) {
                break;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f4462a = i11;
                return C0883b.b(cCharAt);
            }
            i10 = i11;
        }
        this.f4462a = str.length();
        return (byte) 10;
    }

    @Override // Ke.AbstractC0882a
    public void g(char c10) {
        int i10 = this.f4462a;
        if (i10 == -1) {
            x(c10);
            throw null;
        }
        while (true) {
            String str = this.f4459e;
            if (i10 >= str.length()) {
                this.f4462a = -1;
                x(c10);
                throw null;
            }
            int i11 = i10 + 1;
            char cCharAt = str.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f4462a = i11;
                if (cCharAt == c10) {
                    return;
                }
                x(c10);
                throw null;
            }
            i10 = i11;
        }
    }

    @Override // Ke.AbstractC0882a
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getF4459e() {
        return this.f4459e;
    }

    @Override // Ke.AbstractC0882a
    @Nullable
    public final String q(@NotNull String keyToMatch, boolean z10) {
        Intrinsics.checkNotNullParameter(keyToMatch, "keyToMatch");
        int i10 = this.f4462a;
        try {
            if (e() != 6) {
                return null;
            }
            if (!Intrinsics.a(s(z10), keyToMatch)) {
                return null;
            }
            this.f4464c = null;
            if (e() != 5) {
                return null;
            }
            return s(z10);
        } finally {
            this.f4462a = i10;
            this.f4464c = null;
        }
    }

    @Override // Ke.AbstractC0882a
    public final int t(int i10) {
        if (i10 < this.f4459e.length()) {
            return i10;
        }
        return -1;
    }

    @Override // Ke.AbstractC0882a
    public int u() {
        char cCharAt;
        int i10 = this.f4462a;
        if (i10 == -1) {
            return i10;
        }
        while (true) {
            String str = this.f4459e;
            if (i10 >= str.length() || !((cCharAt = str.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i10++;
        }
        this.f4462a = i10;
        return i10;
    }
}
