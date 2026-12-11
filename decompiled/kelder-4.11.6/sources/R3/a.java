package R3;

import F2.C;
import O3.h;
import P2.f;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.text.latin.ModuleDescriptor;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class a implements h {

    /* renamed from: c, reason: collision with root package name */
    public static final a f2999c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f3000a = new AtomicReference();

    /* renamed from: b, reason: collision with root package name */
    public final String f3001b = "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";

    @Override // O3.h
    public final Executor a() {
        return null;
    }

    @Override // O3.h
    public final String b() {
        return this.f3001b;
    }

    @Override // O3.h
    public final String c() {
        return true != d() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    @Override // O3.h
    public final boolean d() {
        AtomicReference atomicReference = this.f3000a;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean z2 = f.a(K3.h.c().b(), ModuleDescriptor.MODULE_ID) > 0;
        atomicReference.set(Boolean.valueOf(z2));
        return z2;
    }

    @Override // O3.h
    public final int e() {
        return d() ? 24317 : 24306;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        ((a) obj).getClass();
        return C.l(null, null);
    }

    @Override // O3.h
    public final String f() {
        return true != d() ? "com.google.android.gms.vision.ocr" : ModuleDescriptor.MODULE_ID;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null});
    }
}
