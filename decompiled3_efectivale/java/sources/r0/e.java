package r0;

import android.content.Context;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import java.security.MessageDigest;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class e implements Transformation {

    /* renamed from: b, reason: collision with root package name */
    private static final Transformation f14476b = new e();

    private e() {
    }

    public static e c() {
        return (e) f14476b;
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
    }

    @Override // com.bumptech.glide.load.Transformation
    public Resource b(Context context, Resource resource, int i6, int i7) {
        return resource;
    }
}
