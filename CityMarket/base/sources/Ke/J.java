package Ke;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: CommentLexers.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LKe/J;", "LKe/I;", "", "source", "<init>", "(Ljava/lang/String;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class J extends I {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(@NotNull String source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // Ke.I, Ke.AbstractC0882a
    public final boolean b() {
        char cCharAt;
        int iU = u();
        String str = this.f4459e;
        return (iU >= str.length() || iU == -1 || (cCharAt = str.charAt(iU)) == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
    }

    @Override // Ke.I, Ke.AbstractC0882a
    public final byte e() {
        int iU = u();
        String str = this.f4459e;
        if (iU >= str.length() || iU == -1) {
            return (byte) 10;
        }
        this.f4462a = iU + 1;
        return C0883b.b(str.charAt(iU));
    }

    @Override // Ke.I, Ke.AbstractC0882a
    public final void g(char c10) {
        int iU = u();
        String str = this.f4459e;
        if (iU >= str.length() || iU == -1) {
            this.f4462a = -1;
            x(c10);
            throw null;
        }
        char cCharAt = str.charAt(iU);
        this.f4462a = iU + 1;
        if (cCharAt == c10) {
            return;
        }
        x(c10);
        throw null;
    }

    @Override // Ke.AbstractC0882a
    public final byte r() {
        int iU = u();
        String str = this.f4459e;
        if (iU >= str.length() || iU == -1) {
            return (byte) 10;
        }
        this.f4462a = iU;
        return C0883b.b(str.charAt(iU));
    }

    @Override // Ke.I, Ke.AbstractC0882a
    public final int u() {
        int i10;
        int iE = this.f4462a;
        if (iE == -1) {
            return iE;
        }
        while (true) {
            String str = this.f4459e;
            if (iE >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(iE);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iE + 1) >= str.length()) {
                    break;
                }
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '*') {
                    int iF = StringsKt.F(str, "*/", iE + 2, false, 4);
                    if (iF == -1) {
                        this.f4462a = str.length();
                        AbstractC0882a.n(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    iE = iF + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iE = StringsKt.E(str, '\n', iE + 2, false, 4);
                    if (iE == -1) {
                        iE = str.length();
                    }
                }
            }
            iE++;
        }
        this.f4462a = iE;
        return iE;
    }
}
