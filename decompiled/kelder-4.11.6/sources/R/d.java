package R;

import androidx.camera.extensions.impl.ExtensionVersionImpl;

/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public static ExtensionVersionImpl f2972c;

    /* renamed from: b, reason: collision with root package name */
    public final a f2973b;

    public d() {
        if (f2972c == null) {
            f2972c = new ExtensionVersionImpl();
        }
        ExtensionVersionImpl extensionVersionImpl = f2972c;
        b bVar = b.f2970b;
        a b2 = a.b(extensionVersionImpl.checkApiVersion(bVar.f2971a.toString()));
        if (b2 != null && bVar.f2971a.f2966S == b2.f2966S) {
            this.f2973b = b2;
        }
        B5.a.b("ExtenderVersion", "Selected vendor runtime: " + this.f2973b);
    }

    @Override // R.e
    public final a a() {
        return this.f2973b;
    }
}
