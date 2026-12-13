package K0;

import C0.u0;
import L0.k;
import L0.l;
import android.content.Context;
import android.os.Build;
import com.google.crypto.tink.internal.r;
import v0.AbstractC1341D;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class b implements k {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4028a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007a, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(C1372o c1372o) {
        String str = c1372o.f16970n;
        if (str == null || !AbstractC1341D.k(str)) {
            return u0.A(0, 0, 0, 0);
        }
        String str2 = AbstractC1527v.f17731a;
        String str3 = c1372o.f16970n;
        str3.getClass();
        switch (str3) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return u0.A(4, 0, 0, 0);
        }
        return u0.A(1, 0, 0, 0);
    }

    @Override // L0.k
    public l A(r rVar) {
        Context context;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 < 31 && ((context = this.f4028a) == null || i9 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            return new i4.e(9).A(rVar);
        }
        int h9 = AbstractC1341D.h(((C1372o) rVar.f10778c).f16970n);
        AbstractC1506a.r("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + AbstractC1527v.D(h9));
        return new A0.l(15, new L0.c(h9, 0), new L0.c(h9, 1)).A(rVar);
    }
}
