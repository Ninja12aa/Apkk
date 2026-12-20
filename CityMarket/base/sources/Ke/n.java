package Ke;

import Je.AbstractC0874a;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StreamingJsonDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/n;", "LHe/a;", "LKe/a;", "lexer", "LJe/a;", "json", "<init>", "(LKe/a;LJe/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n extends He.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AbstractC0882a f4484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Le.c f4485c;

    public n(@NotNull AbstractC0882a lexer, @NotNull AbstractC0874a json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.f4484b = lexer;
        this.f4485c = json.f4045b;
    }

    @Override // He.a, He.e
    public final short A() {
        AbstractC0882a abstractC0882a = this.f4484b;
        String strJ = abstractC0882a.j();
        try {
            return p174kotlin.text.t.f(strJ);
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'UShort' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // He.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Le.c getF4485c() {
        return this.f4485c;
    }

    @Override // He.c
    public final int l(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // He.a, He.e
    public final int o() {
        AbstractC0882a abstractC0882a = this.f4484b;
        String strJ = abstractC0882a.j();
        try {
            return p174kotlin.text.t.b(strJ);
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'UInt' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // He.a, He.e
    public final long u() {
        AbstractC0882a abstractC0882a = this.f4484b;
        String strJ = abstractC0882a.j();
        try {
            return p174kotlin.text.t.d(strJ);
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'ULong' for input '", strJ), 0, null, 6);
            throw null;
        }
    }

    @Override // He.a, He.e
    public final byte y() {
        AbstractC0882a abstractC0882a = this.f4484b;
        String strJ = abstractC0882a.j();
        try {
            return p174kotlin.text.t.a(strJ);
        } catch (IllegalArgumentException unused) {
            AbstractC0882a.n(abstractC0882a, Dc.a.j('\'', "Failed to parse type 'UByte' for input '", strJ), 0, null, 6);
            throw null;
        }
    }
}
