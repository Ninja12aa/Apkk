package androidx.camera.camera2.impl;

import A.InterfaceC0516a;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: State3AControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000bB!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/camera/camera2/impl/E0;", "Landroidx/camera/camera2/impl/R0;", "Landroidx/camera/camera2/impl/e1$a;", "Landroidx/camera/camera2/impl/q;", "cameraProperties", "LA/a;", "aeModeDisabler", "Landroidx/camera/camera2/impl/m1;", "threads", "<init>", "(Landroidx/camera/camera2/impl/q;LA/a;Landroidx/camera/camera2/impl/m1;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E0 implements R0, e1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC1334q f11739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC0516a f11740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final m1 f11741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f11742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public UseCaseCameraRequestControl f11743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayList f11744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f11745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11746h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11747i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f11748j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public Integer f11749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Integer f11750l;

    /* JADX INFO: compiled from: State3AControl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/camera/camera2/impl/E0$a;", "", "", "flashMode", "template", "", "tryExternalFlashAeMode", "preferredAeMode", "preferredFocusMode", "<init>", "(IIZLjava/lang/Integer;Ljava/lang/Integer;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f11753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public final Integer f11754d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        public final Integer f11755e;

        public a(int i10, int i11, boolean z10, @Nullable Integer num, @Nullable Integer num2) {
            this.f11751a = i10;
            this.f11752b = i11;
            this.f11753c = z10;
            this.f11754d = num;
            this.f11755e = num2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11751a == aVar.f11751a && this.f11752b == aVar.f11752b && this.f11753c == aVar.f11753c && Intrinsics.a(this.f11754d, aVar.f11754d) && Intrinsics.a(this.f11755e, aVar.f11755e);
        }

        public final int hashCode() {
            int iF = p183l7.h.f(p183l7.h.e(this.f11752b, Integer.hashCode(this.f11751a) * 31, 31), 31, this.f11753c);
            Integer num = this.f11754d;
            int iHashCode = (iF + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f11755e;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "StateSnapshot(flashMode=" + this.f11751a + ", template=" + this.f11752b + ", tryExternalFlashAeMode=" + this.f11753c + ", preferredAeMode=" + this.f11754d + ", preferredFocusMode=" + this.f11755e + ')';
        }
    }

    public E0(@NotNull InterfaceC1334q cameraProperties, @NotNull InterfaceC0516a aeModeDisabler, @NotNull m1 threads) {
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        Intrinsics.checkNotNullParameter(aeModeDisabler, "aeModeDisabler");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f11739a = cameraProperties;
        this.f11740b = aeModeDisabler;
        this.f11741c = threads;
        this.f11742d = new Object();
        this.f11744f = new ArrayList();
        this.f11746h = 2;
        this.f11747i = 1;
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void a(@Nullable UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f11743e = useCaseCameraRequestControl;
        g();
    }

    @Override // androidx.camera.camera2.impl.e1.a
    public final void b(@NotNull LinkedHashSet runningUseCases) {
        Intrinsics.checkNotNullParameter(runningUseCases, "runningUseCases");
        C3279g.e(this.f11741c.f12275f, null, null, new F0(null, CollectionsKt.l0(runningUseCases), this), 3);
    }

    @Override // androidx.camera.camera2.impl.R0
    public final void c() {
        synchronized (this.f11742d) {
            this.f11748j = false;
            this.f11749k = null;
            this.f11750l = null;
            this.f11746h = 2;
            this.f11747i = 1;
            Unit unit = Unit.f31176a;
        }
        g();
    }

    public final void d(Exception exc) {
        List listI0;
        synchronized (this.f11742d) {
            listI0 = CollectionsKt.i0(this.f11744f);
            this.f11744f.clear();
        }
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            ((InterfaceC3302s) it.next()).S(exc);
        }
    }

    public final int e(int i10, boolean z10, Integer num) {
        int iA;
        if (num != null) {
            iA = num.intValue();
        } else if (i10 != 0) {
            iA = i10 != 1 ? 1 : 3;
        } else {
            iA = this.f11740b.a();
        }
        if (z10 && C1330o.e(this.f11739a.getF12302c())) {
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "State3AControl.invalidate: trying external flash AE mode.");
            }
            iA = 5;
        }
        String str2 = C1306c.f12063a;
        if (androidx.camera.core.h0.e(3, "CXCP")) {
            Log.d(C1306c.f12063a, "State3AControl.getFinalPreferredAeMode: preferAeMode = " + iA);
        }
        return iA;
    }

    public final int f() {
        int iD;
        synchronized (this.f11742d) {
            iD = C1330o.d(this.f11739a.getF12302c(), e(this.f11746h, this.f11748j, this.f11749k));
        }
        return iD;
    }

    public final C3304t g() {
        C3304t c3304tB = C3279g.b();
        p174kotlin.jvm.internal.H h10 = new p174kotlin.jvm.internal.H();
        synchronized (this.f11742d) {
            this.f11744f.add(c3304tB);
            long j10 = this.f11745g + 1;
            this.f11745g = j10;
            h10.f31219a = j10;
            Unit unit = Unit.f31176a;
        }
        C3279g.e(this.f11741c.f12275f, null, null, new G0(null, this, h10), 3);
        return c3304tB;
    }
}
