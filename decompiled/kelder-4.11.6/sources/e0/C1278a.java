package e0;

import D.D;
import D.InterfaceC0070a0;
import D.InterfaceC0072b0;
import V.C0192h;
import androidx.camera.core.internal.compat.quirk.SurfaceProcessingQuirk;
import androidx.camera.video.internal.compat.quirk.VideoQualityQuirk;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: e0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1278a implements InterfaceC0070a0 {

    /* renamed from: V, reason: collision with root package name */
    public static final HashMap f8510V;

    /* renamed from: S, reason: collision with root package name */
    public final InterfaceC0070a0 f8511S;

    /* renamed from: T, reason: collision with root package name */
    public final D f8512T;

    /* renamed from: U, reason: collision with root package name */
    public final B.D f8513U;

    static {
        HashMap hashMap = new HashMap();
        f8510V = hashMap;
        hashMap.put(1, C0192h.f3349i);
        hashMap.put(8, C0192h.f3347g);
        hashMap.put(6, C0192h.f3346f);
        hashMap.put(5, C0192h.f3345e);
        hashMap.put(4, C0192h.f3344d);
        hashMap.put(0, C0192h.f3348h);
    }

    public C1278a(B.D d4, D d6, InterfaceC0070a0 interfaceC0070a0) {
        this.f8511S = interfaceC0070a0;
        this.f8512T = d6;
        this.f8513U = d4;
    }

    @Override // D.InterfaceC0070a0
    public final InterfaceC0072b0 b(int i5) {
        if (e(i5)) {
            return this.f8511S.b(i5);
        }
        return null;
    }

    @Override // D.InterfaceC0070a0
    public final boolean e(int i5) {
        if (!this.f8511S.e(i5)) {
            return false;
        }
        C0192h c0192h = (C0192h) f8510V.get(Integer.valueOf(i5));
        if (c0192h == null) {
            return true;
        }
        Iterator it = this.f8513U.d(VideoQualityQuirk.class).iterator();
        while (it.hasNext()) {
            VideoQualityQuirk videoQualityQuirk = (VideoQualityQuirk) it.next();
            if (videoQualityQuirk != null && videoQualityQuirk.d(this.f8512T, c0192h) && (!(videoQualityQuirk instanceof SurfaceProcessingQuirk) || !((SurfaceProcessingQuirk) videoQualityQuirk).a())) {
                return false;
            }
        }
        return true;
    }
}
