package H;

import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class S {

    /* renamed from: h, reason: collision with root package name */
    public static final C0075g f1217h = new C0075g("camerax.core.captureConfig.rotation", Integer.TYPE, null);

    /* renamed from: i, reason: collision with root package name */
    public static final C0075g f1218i = new C0075g("camerax.core.captureConfig.jpegQuality", Integer.class, null);
    public static final C0075g j = new C0075g("camerax.core.captureConfig.resolvedFrameRate", Range.class, null);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1219a;

    /* renamed from: b, reason: collision with root package name */
    public final C0099s0 f1220b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1221c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1222d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f1223e;

    /* renamed from: f, reason: collision with root package name */
    public final R0 f1224f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC0104v f1225g;

    public S(ArrayList arrayList, C0099s0 c0099s0, int i6, ArrayList arrayList2, boolean z3, R0 r02, InterfaceC0104v interfaceC0104v) {
        this.f1219a = arrayList;
        this.f1220b = c0099s0;
        this.f1221c = i6;
        this.f1222d = Collections.unmodifiableList(arrayList2);
        this.f1223e = z3;
        this.f1224f = r02;
        this.f1225g = interfaceC0104v;
    }

    public final Range a() {
        Range range = (Range) this.f1220b.h(j, C0085l.f1337h);
        Objects.requireNonNull(range);
        return range;
    }

    public final int b() {
        Integer num = (Integer) this.f1220b.h(W0.f1241E, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    public final int c() {
        Integer num = (Integer) this.f1220b.h(W0.f1242F, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }
}
