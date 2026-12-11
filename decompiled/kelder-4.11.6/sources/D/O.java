package D;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class O {

    /* renamed from: i, reason: collision with root package name */
    public static final C0073c f950i = new C0073c("camerax.core.captureConfig.rotation", Integer.TYPE, null);
    public static final C0073c j = new C0073c("camerax.core.captureConfig.jpegQuality", Integer.class, null);

    /* renamed from: k, reason: collision with root package name */
    public static final C0073c f951k = new C0073c("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f952a;

    /* renamed from: b, reason: collision with root package name */
    public final C0111v0 f953b;

    /* renamed from: c, reason: collision with root package name */
    public final int f954c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f955d;

    /* renamed from: e, reason: collision with root package name */
    public final List f956e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f957f;

    /* renamed from: g, reason: collision with root package name */
    public final V0 f958g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC0110v f959h;

    public O(ArrayList arrayList, C0111v0 c0111v0, int i5, boolean z2, ArrayList arrayList2, boolean z6, V0 v02, InterfaceC0110v interfaceC0110v) {
        this.f952a = arrayList;
        this.f953b = c0111v0;
        this.f954c = i5;
        this.f956e = Collections.unmodifiableList(arrayList2);
        this.f957f = z6;
        this.f958g = v02;
        this.f959h = interfaceC0110v;
        this.f955d = z2;
    }

    public final int a() {
        Object obj = this.f958g.f1006a.get("CAPTURE_CONFIG_ID_KEY");
        if (obj == null) {
            return -1;
        }
        return ((Integer) obj).intValue();
    }

    public final int b() {
        Object obj = 0;
        try {
            obj = this.f953b.f(a1.f1047B);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) obj;
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int c() {
        Object obj = 0;
        try {
            obj = this.f953b.f(a1.f1048C);
        } catch (IllegalArgumentException unused) {
        }
        Integer num = (Integer) obj;
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
