package Q7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: Q7.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0221e {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5559b = AtomicIntegerFieldUpdater.newUpdater(C0221e.class, "notCompletedCount$volatile");

    /* renamed from: a, reason: collision with root package name */
    public final H[] f5560a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    public C0221e(H[] hArr) {
        this.f5560a = hArr;
        this.notCompletedCount$volatile = hArr.length;
    }
}
