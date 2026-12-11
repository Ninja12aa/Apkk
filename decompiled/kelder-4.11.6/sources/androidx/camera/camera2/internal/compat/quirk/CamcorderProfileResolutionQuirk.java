package androidx.camera.camera2.internal.compat.quirk;

import B5.a;
import D.InterfaceC0119z0;
import android.util.Size;
import g3.J1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import v.C1800i;

/* loaded from: classes.dex */
public class CamcorderProfileResolutionQuirk implements InterfaceC0119z0 {

    /* renamed from: a, reason: collision with root package name */
    public final J1 f5510a;

    /* renamed from: b, reason: collision with root package name */
    public List f5511b = null;

    public CamcorderProfileResolutionQuirk(C1800i c1800i) {
        this.f5510a = c1800i.b();
    }

    public final ArrayList e() {
        if (this.f5511b == null) {
            Size[] g2 = this.f5510a.g(34);
            this.f5511b = g2 != null ? Arrays.asList((Size[]) g2.clone()) : Collections.EMPTY_LIST;
            a.b("CamcorderProfileResolutionQuirk", "mSupportedResolutions = " + this.f5511b);
        }
        return new ArrayList(this.f5511b);
    }
}
