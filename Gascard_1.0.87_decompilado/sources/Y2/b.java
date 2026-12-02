package Y2;

import A2.g;
import com.google.android.gms.common.api.Scope;
import io.sentry.protocol.User;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final g f5283a = new g(4);

    static {
        new Scope(1, "profile");
        new Scope(1, User.JsonKeys.EMAIL);
    }
}
