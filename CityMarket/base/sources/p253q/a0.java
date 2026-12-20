package p253q;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: TintContextWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends ContextWrapper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f34741b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f34742a;

    private a0(@NonNull Context context) {
        super(context);
        int i10 = g0.f34771c;
        this.f34742a = new c0(this, context.getResources());
    }

    public static void a(@NonNull Context context) {
        if ((context instanceof a0) || (context.getResources() instanceof c0) || (context.getResources() instanceof g0)) {
            return;
        }
        int i10 = g0.f34771c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return this.f34742a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        return this.f34742a;
    }
}
