package androidx.profileinstaller;

import F3.f;
import J0.g;
import J0.i;
import O0.b;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements b {
    @Override // O0.b
    public final List a() {
        return Collections.EMPTY_LIST;
    }

    @Override // O0.b
    public final Object b(Context context) {
        i.a(new g(this, context.getApplicationContext()));
        return new f(5);
    }
}
