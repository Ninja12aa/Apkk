package O2;

import M1.C0153z;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class L8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC0261k6 f2482a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f2483b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J8 f2484c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f2485d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M8 f2486e;

    public L8(M8 m8, EnumC0261k6 enumC0261k6, float f2, J8 j8, float f6) {
        this.f2482a = enumC0261k6;
        this.f2483b = f2;
        this.f2484c = j8;
        this.f2485d = f6;
        this.f2486e = m8;
    }

    public final void a(Throwable th) {
        C0153z c0153z = M8.f2499s;
        String str = "Unable to set zoom to " + this.f2485d;
        if (Log.isLoggable(c0153z.f2105a, 5)) {
            Log.w("AutoZoom", c0153z.c(str), th);
        }
        this.f2486e.f2501b.set(false);
    }
}
