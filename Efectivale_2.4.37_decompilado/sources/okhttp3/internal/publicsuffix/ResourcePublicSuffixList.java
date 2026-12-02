package okhttp3.internal.publicsuffix;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import okio.Source;
import okio.j;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class ResourcePublicSuffixList extends BasePublicSuffixList {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public static final o0 PUBLIC_SUFFIX_RESOURCE = o0.a.e(o0.f14208e, "okhttp3/internal/publicsuffix/" + PublicSuffixDatabase.class.getSimpleName() + ".list", false, 1, null);

    @NotNull
    private final j fileSystem;

    @NotNull
    private final o0 path;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ResourcePublicSuffixList() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final j getFileSystem() {
        return this.fileSystem;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public Source listSource() {
        return this.fileSystem.source(getPath());
    }

    public ResourcePublicSuffixList(@NotNull o0 o0Var, @NotNull j jVar) {
        h.f(o0Var, "path");
        h.f(jVar, "fileSystem");
        this.path = o0Var;
        this.fileSystem = jVar;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public o0 getPath() {
        return this.path;
    }

    public /* synthetic */ ResourcePublicSuffixList(o0 o0Var, j jVar, int i6, f fVar) {
        this((i6 & 1) != 0 ? PUBLIC_SUFFIX_RESOURCE : o0Var, (i6 & 2) != 0 ? j.RESOURCES : jVar);
    }
}
