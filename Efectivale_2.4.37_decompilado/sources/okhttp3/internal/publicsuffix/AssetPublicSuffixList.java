package okhttp3.internal.publicsuffix;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import okhttp3.internal.platform.PlatformRegistry;
import okio.Source;
import okio.j0;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class AssetPublicSuffixList extends BasePublicSuffixList {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final String PUBLIC_SUFFIX_RESOURCE = "PublicSuffixDatabase.list";

    @NotNull
    private final String path;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final String getPUBLIC_SUFFIX_RESOURCE() {
            return AssetPublicSuffixList.PUBLIC_SUFFIX_RESOURCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AssetPublicSuffixList() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public Source listSource() {
        AssetManager assetManager;
        Context applicationContext = PlatformRegistry.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            assetManager = applicationContext.getAssets();
        } else {
            assetManager = null;
        }
        if (assetManager == null) {
            if (Build.FINGERPRINT == null) {
                throw new IOException("Platform applicationContext not initialized. Possibly running Android unit test without Robolectric. Android tests should run with Robolectric and call OkHttp.initialize before test");
            }
            throw new IOException("Platform applicationContext not initialized. Startup Initializer possibly disabled, call OkHttp.initialize before test.");
        }
        InputStream open = assetManager.open(getPath());
        h.e(open, "open(...)");
        return j0.i(open);
    }

    public AssetPublicSuffixList(@NotNull String str) {
        h.f(str, "path");
        this.path = str;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public String getPath() {
        return this.path;
    }

    public /* synthetic */ AssetPublicSuffixList(String str, int i6, f fVar) {
        this((i6 & 1) != 0 ? PUBLIC_SUFFIX_RESOURCE : str);
    }
}
