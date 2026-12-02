package androidx.compose.foundation.gestures;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AndroidOverScroll.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010\u0012J7\u0010+\u001a\u00020'2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u000201H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020)2\u0006\u0010(\u001a\u00020)H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b5\u00106J/\u00107\u001a\u00020-2\u0006\u00108\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u000201H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b9\u0010:J\b\u0010;\u001a\u00020\u0015H\u0002J\b\u0010<\u001a\u00020'H\u0002J%\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bA\u0010BJ%\u0010C\u001a\u00020>2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bD\u0010BJ%\u0010E\u001a\u00020>2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bF\u0010BJ%\u0010G\u001a\u00020>2\u0006\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bH\u0010BJ%\u0010I\u001a\u00020'2\u0006\u0010J\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bK\u0010LJ\b\u0010M\u001a\u00020'H\u0016J\u001d\u0010N\u001a\u00020\u00152\u0006\u0010O\u001a\u00020-H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\bP\u0010QJ\b\u0010R\u001a\u00020\u0015H\u0016J \u0010S\u001a\u00020\u0015*\u00020T2\u0006\u0010U\u001a\u00020\t2\n\u0010V\u001a\u00060Wj\u0002`XH\u0002J \u0010Y\u001a\u00020\u0015*\u00020T2\u0006\u0010Z\u001a\u00020\t2\n\u0010V\u001a\u00060Wj\u0002`XH\u0002J\f\u0010[\u001a\u00020'*\u00020TH\u0016J \u0010\\\u001a\u00020\u0015*\u00020T2\u0006\u0010]\u001a\u00020\t2\n\u0010V\u001a\u00060Wj\u0002`XH\u0002J \u0010^\u001a\u00020\u0015*\u00020T2\u0006\u0010_\u001a\u00020\t2\n\u0010V\u001a\u00060Wj\u0002`XH\u0002R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R4\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00158B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006`"}, d2 = {"Landroidx/compose/foundation/gestures/AndroidEdgeEffectOverScrollController;", "Landroidx/compose/foundation/gestures/OverScrollController;", "context", "Landroid/content/Context;", "overScrollConfig", "Landroidx/compose/foundation/gestures/OverScrollConfiguration;", "(Landroid/content/Context;Landroidx/compose/foundation/gestures/OverScrollConfiguration;)V", "allEffects", "", "Landroid/widget/EdgeEffect;", "bottomEffect", "bottomEffectNegation", "<set-?>", "Landroidx/compose/ui/geometry/Size;", "containerSize", "getContainerSize-NH-jbRc", "()J", "setContainerSize-uvyYCjk", "(J)V", "containerSize$delegate", "Landroidx/compose/runtime/MutableState;", "", "isContentScrolls", "()Z", "setContentScrolls", "(Z)V", "isContentScrolls$delegate", "leftEffect", "leftEffectNegation", "getOverScrollConfig", "()Landroidx/compose/foundation/gestures/OverScrollConfiguration;", "redrawSignal", "Landroidx/compose/runtime/MutableState;", "", "rightEffect", "rightEffectNegation", "topEffect", "topEffectNegation", "consumePostFling", "", "velocity", "Landroidx/compose/ui/unit/Velocity;", "consumePostFling-TH1AsA0", "consumePostScroll", "initialDragDelta", "Landroidx/compose/ui/geometry/Offset;", "overScrollDelta", "pointerPosition", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "consumePostScroll-l7mfB5k", "(JJLandroidx/compose/ui/geometry/Offset;I)V", "consumePreFling", "consumePreFling-AH228Gc", "(J)J", "consumePreScroll", "scrollDelta", "consumePreScroll-A0NYTsA", "(JLandroidx/compose/ui/geometry/Offset;I)J", "ignoreOverscroll", "invalidateOverScroll", "pullBottom", "", "scroll", "displacement", "pullBottom-0a9Yr6o", "(JJ)F", "pullLeft", "pullLeft-0a9Yr6o", "pullRight", "pullRight-0a9Yr6o", "pullTop", "pullTop-0a9Yr6o", "refreshContainerInfo", "size", "refreshContainerInfo-TmRCtEA", "(JZ)V", "release", "releaseOppositeOverscroll", "delta", "releaseOppositeOverscroll-k-4lQ0M", "(J)Z", "stopOverscrollAnimation", "drawBottom", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "bottom", "canvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "drawLeft", ViewHierarchyConstants.DIMENSION_LEFT_KEY, "drawOverScroll", "drawRight", "right", "drawTop", ViewHierarchyConstants.DIMENSION_TOP_KEY, "foundation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AndroidEdgeEffectOverScrollController implements OverScrollController {
    private final List<EdgeEffect> allEffects;
    private final EdgeEffect bottomEffect;
    private final EdgeEffect bottomEffectNegation;

    /* renamed from: containerSize$delegate, reason: from kotlin metadata */
    private final MutableState containerSize;

    /* renamed from: isContentScrolls$delegate, reason: from kotlin metadata */
    private final MutableState isContentScrolls;
    private final EdgeEffect leftEffect;
    private final EdgeEffect leftEffectNegation;
    private final OverScrollConfiguration overScrollConfig;
    private final MutableState<Integer> redrawSignal;
    private final EdgeEffect rightEffect;
    private final EdgeEffect rightEffectNegation;
    private final EdgeEffect topEffect;
    private final EdgeEffect topEffectNegation;

    public AndroidEdgeEffectOverScrollController(Context context, OverScrollConfiguration overScrollConfig) {
        MutableState<Integer> mutableStateOf$default;
        MutableState mutableStateOf$default2;
        MutableState mutableStateOf$default3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(overScrollConfig, "overScrollConfig");
        this.overScrollConfig = overScrollConfig;
        EdgeEffect create = EdgeEffectCompat.INSTANCE.create(context, null);
        this.topEffect = create;
        EdgeEffect create2 = EdgeEffectCompat.INSTANCE.create(context, null);
        this.bottomEffect = create2;
        EdgeEffect create3 = EdgeEffectCompat.INSTANCE.create(context, null);
        this.leftEffect = create3;
        EdgeEffect create4 = EdgeEffectCompat.INSTANCE.create(context, null);
        this.rightEffect = create4;
        List<EdgeEffect> listOf = CollectionsKt.listOf((Object[]) new EdgeEffect[]{create3, create, create4, create2});
        this.allEffects = listOf;
        this.topEffectNegation = EdgeEffectCompat.INSTANCE.create(context, null);
        this.bottomEffectNegation = EdgeEffectCompat.INSTANCE.create(context, null);
        this.leftEffectNegation = EdgeEffectCompat.INSTANCE.create(context, null);
        this.rightEffectNegation = EdgeEffectCompat.INSTANCE.create(context, null);
        int size = listOf.size();
        for (int i = 0; i < size; i++) {
            listOf.get(i).setColor(ColorKt.m1524toArgb8_81llA(getOverScrollConfig().getGlowColor()));
        }
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
        this.redrawSignal = mutableStateOf$default;
        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Size.m1273boximpl(Size.INSTANCE.m1294getZeroNHjbRc()), null, 2, null);
        this.containerSize = mutableStateOf$default2;
        mutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this.isContentScrolls = mutableStateOf$default3;
    }

    public final OverScrollConfiguration getOverScrollConfig() {
        return this.overScrollConfig;
    }

    private final void invalidateOverScroll() {
        MutableState<Integer> mutableState = this.redrawSignal;
        mutableState.setValue(Integer.valueOf(mutableState.getValue().intValue() + 1));
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    public void release() {
        if (ignoreOverscroll()) {
            return;
        }
        List<EdgeEffect> list = this.allEffects;
        int size = list.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            int i2 = i + 1;
            EdgeEffect edgeEffect = list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
            i = i2;
        }
        if (z) {
            invalidateOverScroll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    @Override // androidx.compose.foundation.gestures.OverScrollController
    /* renamed from: consumePreScroll-A0NYTsA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo269consumePreScrollA0NYTsA(long scrollDelta, Offset pointerPosition, int source) {
        float m263pullTop0a9Yr6o;
        long Offset;
        float m261pullLeft0a9Yr6o;
        if (ignoreOverscroll() || !NestedScrollSource.m2644equalsimpl0(source, NestedScrollSource.INSTANCE.m2649getDragWNlRxjI())) {
            return Offset.INSTANCE.m1232getZeroF1C5BW0();
        }
        long m1295getCenteruvyYCjk = pointerPosition == null ? SizeKt.m1295getCenteruvyYCjk(m259getContainerSizeNHjbRc()) : pointerPosition.getPackedValue();
        float f = 0.0f;
        if (Offset.m1217getYimpl(scrollDelta) != 0.0f) {
            if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
                m263pullTop0a9Yr6o = m263pullTop0a9Yr6o(scrollDelta, m1295getCenteruvyYCjk);
                if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) == 0.0f) {
                    this.topEffect.onRelease();
                }
            } else if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) != 0.0f) {
                m263pullTop0a9Yr6o = m260pullBottom0a9Yr6o(scrollDelta, m1295getCenteruvyYCjk);
                if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
                    this.bottomEffect.onRelease();
                }
            }
            if (Offset.m1216getXimpl(scrollDelta) != 0.0f) {
                if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) != 0.0f) {
                    m261pullLeft0a9Yr6o = m261pullLeft0a9Yr6o(scrollDelta, m1295getCenteruvyYCjk);
                    if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) == 0.0f) {
                        this.leftEffect.onRelease();
                    }
                } else if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) != 0.0f) {
                    m261pullLeft0a9Yr6o = m262pullRight0a9Yr6o(scrollDelta, m1295getCenteruvyYCjk);
                    if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) == 0.0f) {
                        this.rightEffect.onRelease();
                    }
                }
                f = m261pullLeft0a9Yr6o;
            }
            Offset = OffsetKt.Offset(f, m263pullTop0a9Yr6o);
            if (!Offset.m1213equalsimpl0(Offset, Offset.INSTANCE.m1232getZeroF1C5BW0())) {
                invalidateOverScroll();
            }
            return Offset;
        }
        m263pullTop0a9Yr6o = 0.0f;
        if (Offset.m1216getXimpl(scrollDelta) != 0.0f) {
        }
        Offset = OffsetKt.Offset(f, m263pullTop0a9Yr6o);
        if (!Offset.m1213equalsimpl0(Offset, Offset.INSTANCE.m1232getZeroF1C5BW0())) {
        }
        return Offset;
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    /* renamed from: consumePostScroll-l7mfB5k, reason: not valid java name */
    public void mo267consumePostScrolll7mfB5k(long initialDragDelta, long overScrollDelta, Offset pointerPosition, int source) {
        boolean z;
        if (ignoreOverscroll()) {
            return;
        }
        if (NestedScrollSource.m2644equalsimpl0(source, NestedScrollSource.INSTANCE.m2649getDragWNlRxjI())) {
            long m1295getCenteruvyYCjk = pointerPosition == null ? SizeKt.m1295getCenteruvyYCjk(m259getContainerSizeNHjbRc()) : pointerPosition.getPackedValue();
            if (Offset.m1216getXimpl(overScrollDelta) > 0.0f) {
                m261pullLeft0a9Yr6o(overScrollDelta, m1295getCenteruvyYCjk);
            } else if (Offset.m1216getXimpl(overScrollDelta) < 0.0f) {
                m262pullRight0a9Yr6o(overScrollDelta, m1295getCenteruvyYCjk);
            }
            if (Offset.m1217getYimpl(overScrollDelta) > 0.0f) {
                m263pullTop0a9Yr6o(overScrollDelta, m1295getCenteruvyYCjk);
            } else if (Offset.m1217getYimpl(overScrollDelta) < 0.0f) {
                m260pullBottom0a9Yr6o(overScrollDelta, m1295getCenteruvyYCjk);
            }
            z = !Offset.m1213equalsimpl0(overScrollDelta, Offset.INSTANCE.m1232getZeroF1C5BW0());
        } else {
            z = false;
        }
        if (m264releaseOppositeOverscrollk4lQ0M(initialDragDelta) || z) {
            invalidateOverScroll();
        }
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    /* renamed from: consumePreFling-AH228Gc, reason: not valid java name */
    public long mo268consumePreFlingAH228Gc(long velocity) {
        float f;
        if (ignoreOverscroll()) {
            return Velocity.INSTANCE.m3648getZero9UxMQ8M();
        }
        float f2 = 0.0f;
        if (Velocity.m3637getXimpl(velocity) > 0.0f && EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) != 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.leftEffect, MathKt.roundToInt(Velocity.m3637getXimpl(velocity)));
            f = Velocity.m3637getXimpl(velocity);
        } else if (Velocity.m3637getXimpl(velocity) >= 0.0f || EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) == 0.0f) {
            f = 0.0f;
        } else {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.rightEffect, -MathKt.roundToInt(Velocity.m3637getXimpl(velocity)));
            f = Velocity.m3637getXimpl(velocity);
        }
        if (Velocity.m3638getYimpl(velocity) > 0.0f && EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.topEffect, MathKt.roundToInt(Velocity.m3638getYimpl(velocity)));
            f2 = Velocity.m3638getYimpl(velocity);
        } else if (Velocity.m3638getYimpl(velocity) < 0.0f && EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) != 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.bottomEffect, -MathKt.roundToInt(Velocity.m3638getYimpl(velocity)));
            f2 = Velocity.m3638getYimpl(velocity);
        }
        long Velocity = VelocityKt.Velocity(f, f2);
        if (!Velocity.m3636equalsimpl0(Velocity, Velocity.INSTANCE.m3648getZero9UxMQ8M())) {
            invalidateOverScroll();
        }
        return Velocity;
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    /* renamed from: consumePostFling-TH1AsA0, reason: not valid java name */
    public void mo266consumePostFlingTH1AsA0(long velocity) {
        if (ignoreOverscroll()) {
            return;
        }
        if (Velocity.m3637getXimpl(velocity) > 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.leftEffect, MathKt.roundToInt(Velocity.m3637getXimpl(velocity)));
        } else if (Velocity.m3637getXimpl(velocity) < 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.rightEffect, -MathKt.roundToInt(Velocity.m3637getXimpl(velocity)));
        }
        if (Velocity.m3638getYimpl(velocity) > 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.topEffect, MathKt.roundToInt(Velocity.m3638getYimpl(velocity)));
        } else if (Velocity.m3638getYimpl(velocity) < 0.0f) {
            EdgeEffectCompat.INSTANCE.onAbsorbCompat(this.bottomEffect, -MathKt.roundToInt(Velocity.m3638getYimpl(velocity)));
        }
        if (Velocity.m3636equalsimpl0(velocity, Velocity.INSTANCE.m3648getZero9UxMQ8M())) {
            return;
        }
        invalidateOverScroll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: getContainerSize-NH-jbRc, reason: not valid java name */
    private final long m259getContainerSizeNHjbRc() {
        return ((Size) this.containerSize.getValue()).getPackedValue();
    }

    /* renamed from: setContainerSize-uvyYCjk, reason: not valid java name */
    private final void m265setContainerSizeuvyYCjk(long j) {
        this.containerSize.setValue(Size.m1273boximpl(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isContentScrolls() {
        return ((Boolean) this.isContentScrolls.getValue()).booleanValue();
    }

    private final void setContentScrolls(boolean z) {
        this.isContentScrolls.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    /* renamed from: refreshContainerInfo-TmRCtEA, reason: not valid java name */
    public void mo270refreshContainerInfoTmRCtEA(long size, boolean isContentScrolls) {
        boolean m1281equalsimpl0 = Size.m1281equalsimpl0(size, m259getContainerSizeNHjbRc());
        boolean z = isContentScrolls() != isContentScrolls;
        m265setContainerSizeuvyYCjk(size);
        setContentScrolls(isContentScrolls);
        if (!m1281equalsimpl0) {
            this.topEffect.setSize(MathKt.roundToInt(Size.m1285getWidthimpl(size)), MathKt.roundToInt(Size.m1282getHeightimpl(size)));
            this.bottomEffect.setSize(MathKt.roundToInt(Size.m1285getWidthimpl(size)), MathKt.roundToInt(Size.m1282getHeightimpl(size)));
            this.leftEffect.setSize(MathKt.roundToInt(Size.m1282getHeightimpl(size)), MathKt.roundToInt(Size.m1285getWidthimpl(size)));
            this.rightEffect.setSize(MathKt.roundToInt(Size.m1282getHeightimpl(size)), MathKt.roundToInt(Size.m1285getWidthimpl(size)));
            this.topEffectNegation.setSize(MathKt.roundToInt(Size.m1285getWidthimpl(size)), MathKt.roundToInt(Size.m1282getHeightimpl(size)));
            this.bottomEffectNegation.setSize(MathKt.roundToInt(Size.m1285getWidthimpl(size)), MathKt.roundToInt(Size.m1282getHeightimpl(size)));
            this.leftEffectNegation.setSize(MathKt.roundToInt(Size.m1282getHeightimpl(size)), MathKt.roundToInt(Size.m1285getWidthimpl(size)));
            this.rightEffectNegation.setSize(MathKt.roundToInt(Size.m1282getHeightimpl(size)), MathKt.roundToInt(Size.m1285getWidthimpl(size)));
        }
        if (z || !m1281equalsimpl0) {
            release();
        }
    }

    private final boolean drawLeft(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-Size.m1282getHeightimpl(m259getContainerSizeNHjbRc()), drawScope.mo326toPx0680j_4(this.overScrollConfig.getDrawPadding().mo423calculateLeftPaddingu2uoSUM(drawScope.getLayoutDirection())));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    private final boolean drawTop(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.translate(0.0f, drawScope.mo326toPx0680j_4(this.overScrollConfig.getDrawPadding().getTop()));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    private final boolean drawRight(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        int roundToInt = MathKt.roundToInt(Size.m1285getWidthimpl(m259getContainerSizeNHjbRc()));
        float mo424calculateRightPaddingu2uoSUM = this.overScrollConfig.getDrawPadding().mo424calculateRightPaddingu2uoSUM(drawScope.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-roundToInt) + drawScope.mo326toPx0680j_4(mo424calculateRightPaddingu2uoSUM));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    private final boolean drawBottom(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int save = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-Size.m1285getWidthimpl(m259getContainerSizeNHjbRc()), (-Size.m1282getHeightimpl(m259getContainerSizeNHjbRc())) + drawScope.mo326toPx0680j_4(this.overScrollConfig.getDrawPadding().getBottom()));
        boolean draw = edgeEffect.draw(canvas);
        canvas.restoreToCount(save);
        return draw;
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    public boolean stopOverscrollAnimation() {
        boolean z;
        long m1295getCenteruvyYCjk = SizeKt.m1295getCenteruvyYCjk(m259getContainerSizeNHjbRc());
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect) == 0.0f) {
            z = false;
        } else {
            m261pullLeft0a9Yr6o(Offset.INSTANCE.m1232getZeroF1C5BW0(), m1295getCenteruvyYCjk);
            z = true;
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect) != 0.0f) {
            m262pullRight0a9Yr6o(Offset.INSTANCE.m1232getZeroF1C5BW0(), m1295getCenteruvyYCjk);
            z = true;
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect) != 0.0f) {
            m263pullTop0a9Yr6o(Offset.INSTANCE.m1232getZeroF1C5BW0(), m1295getCenteruvyYCjk);
            z = true;
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect) == 0.0f) {
            return z;
        }
        m260pullBottom0a9Yr6o(Offset.INSTANCE.m1232getZeroF1C5BW0(), m1295getCenteruvyYCjk);
        return true;
    }

    /* renamed from: releaseOppositeOverscroll-k-4lQ0M, reason: not valid java name */
    private final boolean m264releaseOppositeOverscrollk4lQ0M(long delta) {
        boolean z;
        if (this.leftEffect.isFinished() || Offset.m1216getXimpl(delta) >= 0.0f) {
            z = false;
        } else {
            this.leftEffect.onRelease();
            z = this.leftEffect.isFinished();
        }
        if (!this.rightEffect.isFinished() && Offset.m1216getXimpl(delta) > 0.0f) {
            this.rightEffect.onRelease();
            z = z || this.rightEffect.isFinished();
        }
        if (!this.topEffect.isFinished() && Offset.m1217getYimpl(delta) < 0.0f) {
            this.topEffect.onRelease();
            z = z || this.topEffect.isFinished();
        }
        if (this.bottomEffect.isFinished() || Offset.m1217getYimpl(delta) <= 0.0f) {
            return z;
        }
        this.bottomEffect.onRelease();
        return z || this.bottomEffect.isFinished();
    }

    /* renamed from: pullTop-0a9Yr6o, reason: not valid java name */
    private final float m263pullTop0a9Yr6o(long scroll, long displacement) {
        float m1216getXimpl = Offset.m1216getXimpl(displacement) / Size.m1285getWidthimpl(m259getContainerSizeNHjbRc());
        return EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.topEffect, Offset.m1217getYimpl(scroll) / Size.m1282getHeightimpl(m259getContainerSizeNHjbRc()), m1216getXimpl) * Size.m1282getHeightimpl(m259getContainerSizeNHjbRc());
    }

    /* renamed from: pullBottom-0a9Yr6o, reason: not valid java name */
    private final float m260pullBottom0a9Yr6o(long scroll, long displacement) {
        return (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.bottomEffect, -(Offset.m1217getYimpl(scroll) / Size.m1282getHeightimpl(m259getContainerSizeNHjbRc())), 1 - (Offset.m1216getXimpl(displacement) / Size.m1285getWidthimpl(m259getContainerSizeNHjbRc())))) * Size.m1282getHeightimpl(m259getContainerSizeNHjbRc());
    }

    /* renamed from: pullLeft-0a9Yr6o, reason: not valid java name */
    private final float m261pullLeft0a9Yr6o(long scroll, long displacement) {
        return EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.leftEffect, Offset.m1216getXimpl(scroll) / Size.m1285getWidthimpl(m259getContainerSizeNHjbRc()), 1 - (Offset.m1217getYimpl(displacement) / Size.m1282getHeightimpl(m259getContainerSizeNHjbRc()))) * Size.m1285getWidthimpl(m259getContainerSizeNHjbRc());
    }

    /* renamed from: pullRight-0a9Yr6o, reason: not valid java name */
    private final float m262pullRight0a9Yr6o(long scroll, long displacement) {
        return (-EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.rightEffect, -(Offset.m1216getXimpl(scroll) / Size.m1285getWidthimpl(m259getContainerSizeNHjbRc())), Offset.m1217getYimpl(displacement) / Size.m1282getHeightimpl(m259getContainerSizeNHjbRc()))) * Size.m1285getWidthimpl(m259getContainerSizeNHjbRc());
    }

    private final boolean ignoreOverscroll() {
        return (this.overScrollConfig.getForceShowAlways() || isContentScrolls()) ? false : true;
    }

    @Override // androidx.compose.foundation.gestures.OverScrollController
    public void drawOverScroll(DrawScope drawScope) {
        boolean z;
        Intrinsics.checkNotNullParameter(drawScope, "<this>");
        androidx.compose.ui.graphics.Canvas canvas = drawScope.getDrawContext().getCanvas();
        this.redrawSignal.getValue();
        if (ignoreOverscroll()) {
            return;
        }
        Canvas nativeCanvas = AndroidCanvas_androidKt.getNativeCanvas(canvas);
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffectNegation) != 0.0f) {
            drawRight(drawScope, this.leftEffectNegation, nativeCanvas);
            this.leftEffectNegation.finish();
        }
        if (this.leftEffect.isFinished()) {
            z = false;
        } else {
            z = drawLeft(drawScope, this.leftEffect, nativeCanvas);
            EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.leftEffectNegation, EdgeEffectCompat.INSTANCE.getDistanceCompat(this.leftEffect), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffectNegation) != 0.0f) {
            drawBottom(drawScope, this.topEffectNegation, nativeCanvas);
            this.topEffectNegation.finish();
        }
        if (!this.topEffect.isFinished()) {
            z = drawTop(drawScope, this.topEffect, nativeCanvas) || z;
            EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.topEffectNegation, EdgeEffectCompat.INSTANCE.getDistanceCompat(this.topEffect), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffectNegation) != 0.0f) {
            drawLeft(drawScope, this.rightEffectNegation, nativeCanvas);
            this.rightEffectNegation.finish();
        }
        if (!this.rightEffect.isFinished()) {
            z = drawRight(drawScope, this.rightEffect, nativeCanvas) || z;
            EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.rightEffectNegation, EdgeEffectCompat.INSTANCE.getDistanceCompat(this.rightEffect), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffectNegation) != 0.0f) {
            drawTop(drawScope, this.bottomEffectNegation, nativeCanvas);
            this.bottomEffectNegation.finish();
        }
        if (!this.bottomEffect.isFinished()) {
            boolean z2 = drawBottom(drawScope, this.bottomEffect, nativeCanvas) || z;
            EdgeEffectCompat.INSTANCE.onPullDistanceCompat(this.bottomEffectNegation, EdgeEffectCompat.INSTANCE.getDistanceCompat(this.bottomEffect), 0.0f);
            z = z2;
        }
        if (z) {
            invalidateOverScroll();
        }
    }
}
