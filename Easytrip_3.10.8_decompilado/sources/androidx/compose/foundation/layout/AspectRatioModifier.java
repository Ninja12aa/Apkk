package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: AspectRatio.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B.\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\fJ\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0019\u0010\u0018\u001a\u00020\u0019*\u00020\u001aH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001c\u0010\u001d\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015H\u0016J\u001c\u0010\"\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0015H\u0016J)\u0010$\u001a\u00020%*\u00020&2\u0006\u0010\u001f\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001aH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*J\u001c\u0010+\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015H\u0016J\u001c\u0010,\u001a\u00020\u0015*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0015H\u0016J#\u0010-\u001a\u00020\u0019*\u00020\u001a2\b\b\u0002\u0010.\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b/\u00100J#\u00101\u001a\u00020\u0019*\u00020\u001a2\b\b\u0002\u0010.\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b2\u00100J#\u00103\u001a\u00020\u0019*\u00020\u001a2\b\b\u0002\u0010.\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b4\u00100J#\u00105\u001a\u00020\u0019*\u00020\u001a2\b\b\u0002\u0010.\u001a\u00020\u0006H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b6\u00100R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00067"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(FZLkotlin/jvm/functions/Function1;)V", "getAspectRatio", "()F", "getMatchHeightConstraintsFirst", "()Z", "equals", "other", "", "hashCode", "", "toString", "", "findSize", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/Constraints;", "findSize-ToXhtMw", "(J)J", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", ViewHierarchyConstants.DIMENSION_WIDTH_KEY, "maxIntrinsicWidth", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "tryMaxHeight", "enforceConstraints", "tryMaxHeight-JN-0ABg", "(JZ)J", "tryMaxWidth", "tryMaxWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "foundation-layout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
final class AspectRatioModifier extends InspectorValueInfo implements LayoutModifier {
    private final float aspectRatio;
    private final boolean matchHeightConstraintsFirst;

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public boolean all(Function1<? super Modifier.Element, Boolean> function1) {
        return LayoutModifier.DefaultImpls.all(this, function1);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public boolean any(Function1<? super Modifier.Element, Boolean> function1) {
        return LayoutModifier.DefaultImpls.any(this, function1);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public <R> R foldIn(R r, Function2<? super R, ? super Modifier.Element, ? extends R> function2) {
        return (R) LayoutModifier.DefaultImpls.foldIn(this, r, function2);
    }

    @Override // androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public <R> R foldOut(R r, Function2<? super Modifier.Element, ? super R, ? extends R> function2) {
        return (R) LayoutModifier.DefaultImpls.foldOut(this, r, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public Modifier then(Modifier modifier) {
        return LayoutModifier.DefaultImpls.then(this, modifier);
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AspectRatioModifier(float f, boolean z, Function1<? super InspectorInfo, Unit> inspectorInfo) {
        super(inspectorInfo);
        Intrinsics.checkNotNullParameter(inspectorInfo, "inspectorInfo");
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
        if (f > 0.0f) {
            return;
        }
        throw new IllegalArgumentException(("aspectRatio " + getAspectRatio() + " must be > 0").toString());
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo70measure3p2s80s(MeasureScope receiver, Measurable measurable, long j) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        long m379findSizeToXhtMw = m379findSizeToXhtMw(j);
        if (!IntSize.m3570equalsimpl0(m379findSizeToXhtMw, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m3388fixedJhjzzOo(IntSize.m3572getWidthimpl(m379findSizeToXhtMw), IntSize.m3571getHeightimpl(m379findSizeToXhtMw));
        }
        final Placeable mo2835measureBRTryo0 = measurable.mo2835measureBRTryo0(j);
        return MeasureScope.DefaultImpls.layout$default(receiver, mo2835measureBRTryo0.getWidth(), mo2835measureBRTryo0.getHeight(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AspectRatioModifier$measure$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Placeable.PlacementScope layout) {
                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                Placeable.PlacementScope.placeRelative$default(layout, Placeable.this, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i * this.aspectRatio);
        }
        return measurable.minIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i * this.aspectRatio);
        }
        return measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i / this.aspectRatio);
        }
        return measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable measurable, int i) {
        Intrinsics.checkNotNullParameter(intrinsicMeasureScope, "<this>");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        if (i != Integer.MAX_VALUE) {
            return MathKt.roundToInt(i / this.aspectRatio);
        }
        return measurable.maxIntrinsicHeight(i);
    }

    /* renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m379findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long m383tryMaxWidthJN0ABg$default = m383tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m383tryMaxWidthJN0ABg$default, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m383tryMaxWidthJN0ABg$default;
            }
            long m381tryMaxHeightJN0ABg$default = m381tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m381tryMaxHeightJN0ABg$default, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m381tryMaxHeightJN0ABg$default;
            }
            long m387tryMinWidthJN0ABg$default = m387tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m387tryMinWidthJN0ABg$default, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m387tryMinWidthJN0ABg$default;
            }
            long m385tryMinHeightJN0ABg$default = m385tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m385tryMinHeightJN0ABg$default, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m385tryMinHeightJN0ABg$default;
            }
            long m382tryMaxWidthJN0ABg = m382tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m382tryMaxWidthJN0ABg, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m382tryMaxWidthJN0ABg;
            }
            long m380tryMaxHeightJN0ABg = m380tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m380tryMaxHeightJN0ABg, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m380tryMaxHeightJN0ABg;
            }
            long m386tryMinWidthJN0ABg = m386tryMinWidthJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m386tryMinWidthJN0ABg, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m386tryMinWidthJN0ABg;
            }
            long m384tryMinHeightJN0ABg = m384tryMinHeightJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m384tryMinHeightJN0ABg, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m384tryMinHeightJN0ABg;
            }
        } else {
            long m381tryMaxHeightJN0ABg$default2 = m381tryMaxHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m381tryMaxHeightJN0ABg$default2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m381tryMaxHeightJN0ABg$default2;
            }
            long m383tryMaxWidthJN0ABg$default2 = m383tryMaxWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m383tryMaxWidthJN0ABg$default2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m383tryMaxWidthJN0ABg$default2;
            }
            long m385tryMinHeightJN0ABg$default2 = m385tryMinHeightJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m385tryMinHeightJN0ABg$default2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m385tryMinHeightJN0ABg$default2;
            }
            long m387tryMinWidthJN0ABg$default2 = m387tryMinWidthJN0ABg$default(this, j, false, 1, null);
            if (!IntSize.m3570equalsimpl0(m387tryMinWidthJN0ABg$default2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m387tryMinWidthJN0ABg$default2;
            }
            long m380tryMaxHeightJN0ABg2 = m380tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m380tryMaxHeightJN0ABg2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m380tryMaxHeightJN0ABg2;
            }
            long m382tryMaxWidthJN0ABg2 = m382tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m382tryMaxWidthJN0ABg2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m382tryMaxWidthJN0ABg2;
            }
            long m384tryMinHeightJN0ABg2 = m384tryMinHeightJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m384tryMinHeightJN0ABg2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m384tryMinHeightJN0ABg2;
            }
            long m386tryMinWidthJN0ABg2 = m386tryMinWidthJN0ABg(j, false);
            if (!IntSize.m3570equalsimpl0(m386tryMinWidthJN0ABg2, IntSize.INSTANCE.m3577getZeroYbymL2g())) {
                return m386tryMinWidthJN0ABg2;
            }
        }
        return IntSize.INSTANCE.m3577getZeroYbymL2g();
    }

    /* renamed from: tryMaxWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m383tryMaxWidthJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioModifier.m382tryMaxWidthJN0ABg(j, z);
    }

    /* renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m382tryMaxWidthJN0ABg(long j, boolean z) {
        int roundToInt;
        int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j);
        if (m3380getMaxWidthimpl != Integer.MAX_VALUE && (roundToInt = MathKt.roundToInt(m3380getMaxWidthimpl / this.aspectRatio)) > 0) {
            long IntSize = IntSizeKt.IntSize(m3380getMaxWidthimpl, roundToInt);
            if (!z || ConstraintsKt.m3395isSatisfiedBy4WqzIAM(j, IntSize)) {
                return IntSize;
            }
        }
        return IntSize.INSTANCE.m3577getZeroYbymL2g();
    }

    /* renamed from: tryMaxHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m381tryMaxHeightJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioModifier.m380tryMaxHeightJN0ABg(j, z);
    }

    /* renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m380tryMaxHeightJN0ABg(long j, boolean z) {
        int roundToInt;
        int m3379getMaxHeightimpl = Constraints.m3379getMaxHeightimpl(j);
        if (m3379getMaxHeightimpl != Integer.MAX_VALUE && (roundToInt = MathKt.roundToInt(m3379getMaxHeightimpl * this.aspectRatio)) > 0) {
            long IntSize = IntSizeKt.IntSize(roundToInt, m3379getMaxHeightimpl);
            if (!z || ConstraintsKt.m3395isSatisfiedBy4WqzIAM(j, IntSize)) {
                return IntSize;
            }
        }
        return IntSize.INSTANCE.m3577getZeroYbymL2g();
    }

    /* renamed from: tryMinWidth-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m387tryMinWidthJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioModifier.m386tryMinWidthJN0ABg(j, z);
    }

    /* renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m386tryMinWidthJN0ABg(long j, boolean z) {
        int m3382getMinWidthimpl = Constraints.m3382getMinWidthimpl(j);
        int roundToInt = MathKt.roundToInt(m3382getMinWidthimpl / this.aspectRatio);
        if (roundToInt > 0) {
            long IntSize = IntSizeKt.IntSize(m3382getMinWidthimpl, roundToInt);
            if (!z || ConstraintsKt.m3395isSatisfiedBy4WqzIAM(j, IntSize)) {
                return IntSize;
            }
        }
        return IntSize.INSTANCE.m3577getZeroYbymL2g();
    }

    /* renamed from: tryMinHeight-JN-0ABg$default, reason: not valid java name */
    static /* synthetic */ long m385tryMinHeightJN0ABg$default(AspectRatioModifier aspectRatioModifier, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return aspectRatioModifier.m384tryMinHeightJN0ABg(j, z);
    }

    /* renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m384tryMinHeightJN0ABg(long j, boolean z) {
        int m3381getMinHeightimpl = Constraints.m3381getMinHeightimpl(j);
        int roundToInt = MathKt.roundToInt(m3381getMinHeightimpl * this.aspectRatio);
        if (roundToInt > 0) {
            long IntSize = IntSizeKt.IntSize(roundToInt, m3381getMinHeightimpl);
            if (!z || ConstraintsKt.m3395isSatisfiedBy4WqzIAM(j, IntSize)) {
                return IntSize;
            }
        }
        return IntSize.INSTANCE.m3577getZeroYbymL2g();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        AspectRatioModifier aspectRatioModifier = other instanceof AspectRatioModifier ? (AspectRatioModifier) other : null;
        if (aspectRatioModifier == null) {
            return false;
        }
        return this.aspectRatio == aspectRatioModifier.aspectRatio && this.matchHeightConstraintsFirst == ((AspectRatioModifier) other).matchHeightConstraintsFirst;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.aspectRatio) * 31) + UByte$$ExternalSyntheticBackport0.m(this.matchHeightConstraintsFirst);
    }

    public String toString() {
        return "AspectRatioModifier(aspectRatio=" + this.aspectRatio + ')';
    }
}
