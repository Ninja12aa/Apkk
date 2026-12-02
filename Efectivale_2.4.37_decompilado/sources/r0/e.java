package r0;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e implements Transformation {

    /* renamed from: b, reason: collision with root package name */
    private static final Transformation f14479b = new e();

    private e() {
    }

    public static e c() {
        return (e) f14479b;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource b(Context context, Resource resource, int i6, int i7) {
        return resource;
    }
}
