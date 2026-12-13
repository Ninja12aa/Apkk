package x4;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e0 implements w4.h, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f17545a;

    public e0() {
        AbstractC1484t.d(2, "expectedValuesPerKey");
        this.f17545a = 2;
    }

    @Override // w4.h
    public final Object get() {
        return new ArrayList(this.f17545a);
    }
}
