package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList widgets;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        super(constraintWidget);
        this.widgets = new ArrayList();
        this.orientation = i;
        build();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) this.widgets.get(i)).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.widgets.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = j + r4.start.margin + ((WidgetRun) this.widgets.get(i)).getWrapDimension() + r4.end.margin;
        }
        return j;
    }

    private void build() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
        while (true) {
            ConstraintWidget constraintWidget3 = previousChainMember;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget;
        this.widgets.add(constraintWidget.getRun(this.orientation));
        ConstraintWidget nextChainMember = constraintWidget.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            this.widgets.add(nextChainMember.getRun(this.orientation));
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            WidgetRun widgetRun = (WidgetRun) it.next();
            int i = this.orientation;
            if (i == 0) {
                widgetRun.widget.horizontalChainRun = this;
            } else if (i == 1) {
                widgetRun.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl() && this.widgets.size() > 1) {
            ArrayList arrayList = this.widgets;
            this.widget = ((WidgetRun) arrayList.get(arrayList.size() - 1)).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void clear() {
        this.runGroup = null;
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x0400, code lost:
    
        r7 = r7 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e9  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void update(Dependency dependency) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        float f;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float f2;
        boolean z2;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (this.start.resolved && this.end.resolved) {
            ConstraintWidget parent = this.widget.getParent();
            boolean isRtl = parent instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) parent).isRtl() : false;
            int i17 = this.end.value - this.start.value;
            int size = this.widgets.size();
            int i18 = 0;
            while (true) {
                i = -1;
                i2 = 8;
                if (i18 >= size) {
                    i18 = -1;
                    break;
                } else if (((WidgetRun) this.widgets.get(i18)).widget.getVisibility() != 8) {
                    break;
                } else {
                    i18++;
                }
            }
            int i19 = size - 1;
            int i20 = i19;
            while (true) {
                if (i20 < 0) {
                    break;
                }
                if (((WidgetRun) this.widgets.get(i20)).widget.getVisibility() != 8) {
                    i = i20;
                    break;
                }
                i20--;
            }
            int i21 = 0;
            while (i21 < 2) {
                int i22 = 0;
                i4 = 0;
                i5 = 0;
                int i23 = 0;
                f = 0.0f;
                while (i22 < size) {
                    WidgetRun widgetRun = (WidgetRun) this.widgets.get(i22);
                    if (widgetRun.widget.getVisibility() != i2) {
                        i23++;
                        if (i22 > 0 && i22 >= i18) {
                            i4 += widgetRun.start.margin;
                        }
                        DimensionDependency dimensionDependency = widgetRun.dimension;
                        int i24 = dimensionDependency.value;
                        boolean z3 = widgetRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z3) {
                            int i25 = this.orientation;
                            if (i25 == 0 && !widgetRun.widget.horizontalRun.dimension.resolved) {
                                return;
                            }
                            if (i25 == 1 && !widgetRun.widget.verticalRun.dimension.resolved) {
                                return;
                            } else {
                                i15 = i24;
                            }
                        } else {
                            i15 = i24;
                            if (widgetRun.matchConstraintsType == 1 && i21 == 0) {
                                i16 = dimensionDependency.wrapValue;
                                i5++;
                            } else if (dimensionDependency.resolved) {
                                i16 = i15;
                            }
                            z3 = true;
                            if (z3) {
                                i5++;
                                float f3 = widgetRun.widget.mWeight[this.orientation];
                                if (f3 >= 0.0f) {
                                    f += f3;
                                }
                            } else {
                                i4 += i16;
                            }
                            if (i22 < i19 && i22 < i) {
                                i4 += -widgetRun.end.margin;
                            }
                        }
                        i16 = i15;
                        if (z3) {
                        }
                        if (i22 < i19) {
                            i4 += -widgetRun.end.margin;
                        }
                    }
                    i22++;
                    i2 = 8;
                }
                if (i4 < i17 || i5 == 0) {
                    i3 = i23;
                    break;
                } else {
                    i21++;
                    i2 = 8;
                }
            }
            i3 = 0;
            i4 = 0;
            i5 = 0;
            f = 0.0f;
            int i26 = this.start.value;
            if (isRtl) {
                i26 = this.end.value;
            }
            if (i4 > i17) {
                i26 = isRtl ? i26 + ((int) (((i4 - i17) / 2.0f) + 0.5f)) : i26 - ((int) (((i4 - i17) / 2.0f) + 0.5f));
            }
            if (i5 > 0) {
                float f4 = i17 - i4;
                int i27 = (int) ((f4 / i5) + 0.5f);
                int i28 = 0;
                int i29 = 0;
                while (i28 < size) {
                    WidgetRun widgetRun2 = (WidgetRun) this.widgets.get(i28);
                    int i30 = i27;
                    int i31 = i4;
                    if (widgetRun2.widget.getVisibility() != 8 && widgetRun2.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.dimension;
                        if (!dimensionDependency2.resolved) {
                            if (f > 0.0f) {
                                i10 = i26;
                                i11 = (int) (((widgetRun2.widget.mWeight[this.orientation] * f4) / f) + 0.5f);
                            } else {
                                i10 = i26;
                                i11 = i30;
                            }
                            if (this.orientation == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.widget;
                                f2 = f4;
                                i13 = constraintWidget.mMatchConstraintMaxWidth;
                                i12 = constraintWidget.mMatchConstraintMinWidth;
                                z2 = isRtl;
                            } else {
                                f2 = f4;
                                ConstraintWidget constraintWidget2 = widgetRun2.widget;
                                int i32 = constraintWidget2.mMatchConstraintMaxHeight;
                                z2 = isRtl;
                                i12 = constraintWidget2.mMatchConstraintMinHeight;
                                i13 = i32;
                            }
                            i14 = i3;
                            int max = Math.max(i12, widgetRun2.matchConstraintsType == 1 ? Math.min(i11, dimensionDependency2.wrapValue) : i11);
                            if (i13 > 0) {
                                max = Math.min(i13, max);
                            }
                            if (max != i11) {
                                i29++;
                                i11 = max;
                            }
                            widgetRun2.dimension.resolve(i11);
                            i28++;
                            i27 = i30;
                            i4 = i31;
                            i26 = i10;
                            f4 = f2;
                            isRtl = z2;
                            i3 = i14;
                        }
                    }
                    z2 = isRtl;
                    i14 = i3;
                    i10 = i26;
                    f2 = f4;
                    i28++;
                    i27 = i30;
                    i4 = i31;
                    i26 = i10;
                    f4 = f2;
                    isRtl = z2;
                    i3 = i14;
                }
                z = isRtl;
                i6 = i3;
                i7 = i26;
                int i33 = i4;
                if (i29 > 0) {
                    i5 -= i29;
                    i4 = 0;
                    for (int i34 = 0; i34 < size; i34++) {
                        WidgetRun widgetRun3 = (WidgetRun) this.widgets.get(i34);
                        if (widgetRun3.widget.getVisibility() != 8) {
                            if (i34 > 0 && i34 >= i18) {
                                i4 += widgetRun3.start.margin;
                            }
                            i4 += widgetRun3.dimension.value;
                            if (i34 < i19 && i34 < i) {
                                i4 += -widgetRun3.end.margin;
                            }
                        }
                    }
                } else {
                    i4 = i33;
                }
                i8 = 2;
                if (this.chainStyle == 2 && i29 == 0) {
                    this.chainStyle = 0;
                }
            } else {
                z = isRtl;
                i6 = i3;
                i7 = i26;
                i8 = 2;
            }
            if (i4 > i17) {
                this.chainStyle = i8;
            }
            if (i6 > 0 && i5 == 0 && i18 == i) {
                this.chainStyle = i8;
            }
            int i35 = this.chainStyle;
            if (i35 == 1) {
                int i36 = i6;
                if (i36 > 1) {
                    i9 = (i17 - i4) / (i36 - 1);
                } else {
                    i9 = i36 == 1 ? (i17 - i4) / 2 : 0;
                }
                if (i5 > 0) {
                    i9 = 0;
                }
                int i37 = i7;
                for (int i38 = 0; i38 < size; i38++) {
                    WidgetRun widgetRun4 = (WidgetRun) this.widgets.get(z ? size - (i38 + 1) : i38);
                    if (widgetRun4.widget.getVisibility() == 8) {
                        widgetRun4.start.resolve(i37);
                        widgetRun4.end.resolve(i37);
                    } else {
                        if (i38 > 0) {
                            i37 = z ? i37 - i9 : i37 + i9;
                        }
                        if (i38 > 0 && i38 >= i18) {
                            if (z) {
                                i37 -= widgetRun4.start.margin;
                            } else {
                                i37 += widgetRun4.start.margin;
                            }
                        }
                        if (z) {
                            widgetRun4.end.resolve(i37);
                        } else {
                            widgetRun4.start.resolve(i37);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.dimension;
                        int i39 = dimensionDependency3.value;
                        if (widgetRun4.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.matchConstraintsType == 1) {
                            i39 = dimensionDependency3.wrapValue;
                        }
                        i37 = z ? i37 - i39 : i37 + i39;
                        if (z) {
                            widgetRun4.start.resolve(i37);
                        } else {
                            widgetRun4.end.resolve(i37);
                        }
                        widgetRun4.resolved = true;
                        if (i38 < i19 && i38 < i) {
                            if (z) {
                                i37 -= -widgetRun4.end.margin;
                            } else {
                                i37 += -widgetRun4.end.margin;
                            }
                        }
                    }
                }
                return;
            }
            int i40 = i6;
            if (i35 == 0) {
                int i41 = (i17 - i4) / (i40 + 1);
                if (i5 > 0) {
                    i41 = 0;
                }
                int i42 = i7;
                for (int i43 = 0; i43 < size; i43++) {
                    WidgetRun widgetRun5 = (WidgetRun) this.widgets.get(z ? size - (i43 + 1) : i43);
                    if (widgetRun5.widget.getVisibility() == 8) {
                        widgetRun5.start.resolve(i42);
                        widgetRun5.end.resolve(i42);
                    } else {
                        int i44 = z ? i42 - i41 : i42 + i41;
                        if (i43 > 0 && i43 >= i18) {
                            if (z) {
                                i44 -= widgetRun5.start.margin;
                            } else {
                                i44 += widgetRun5.start.margin;
                            }
                        }
                        if (z) {
                            widgetRun5.end.resolve(i44);
                        } else {
                            widgetRun5.start.resolve(i44);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.dimension;
                        int i45 = dimensionDependency4.value;
                        if (widgetRun5.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.matchConstraintsType == 1) {
                            i45 = Math.min(i45, dimensionDependency4.wrapValue);
                        }
                        i42 = z ? i44 - i45 : i44 + i45;
                        if (z) {
                            widgetRun5.start.resolve(i42);
                        } else {
                            widgetRun5.end.resolve(i42);
                        }
                        if (i43 < i19 && i43 < i) {
                            if (z) {
                                i42 -= -widgetRun5.end.margin;
                            } else {
                                i42 += -widgetRun5.end.margin;
                            }
                        }
                    }
                }
                return;
            }
            if (i35 == 2) {
                float horizontalBiasPercent = this.orientation == 0 ? this.widget.getHorizontalBiasPercent() : this.widget.getVerticalBiasPercent();
                if (z) {
                    horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                }
                int i46 = (int) (((i17 - i4) * horizontalBiasPercent) + 0.5f);
                if (i46 < 0 || i5 > 0) {
                    i46 = 0;
                }
                int i47 = z ? i7 - i46 : i7 + i46;
                for (int i48 = 0; i48 < size; i48++) {
                    WidgetRun widgetRun6 = (WidgetRun) this.widgets.get(z ? size - (i48 + 1) : i48);
                    if (widgetRun6.widget.getVisibility() == 8) {
                        widgetRun6.start.resolve(i47);
                        widgetRun6.end.resolve(i47);
                    } else {
                        if (i48 > 0 && i48 >= i18) {
                            if (z) {
                                i47 -= widgetRun6.start.margin;
                            } else {
                                i47 += widgetRun6.start.margin;
                            }
                        }
                        if (z) {
                            widgetRun6.end.resolve(i47);
                        } else {
                            widgetRun6.start.resolve(i47);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.dimension;
                        int i49 = dimensionDependency5.value;
                        if (widgetRun6.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.matchConstraintsType == 1) {
                            i49 = dimensionDependency5.wrapValue;
                        }
                        i47 += i49;
                        if (z) {
                            widgetRun6.start.resolve(i47);
                        } else {
                            widgetRun6.end.resolve(i47);
                        }
                        if (i48 < i19 && i48 < i) {
                            if (z) {
                                i47 -= -widgetRun6.end.margin;
                            } else {
                                i47 += -widgetRun6.end.margin;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            ((WidgetRun) this.widgets.get(i)).applyToWidget();
        }
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i = 0; i < this.widgets.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.widgets.get(i);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void apply() {
        Iterator it = this.widgets.iterator();
        while (it.hasNext()) {
            ((WidgetRun) it.next()).apply();
        }
        int size = this.widgets.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.widgets.get(0)).widget;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.widgets.get(size - 1)).widget;
        if (this.orientation == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                addTarget(this.start, target, margin);
            }
            DependencyNode target2 = getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                addTarget(this.end, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                addTarget(this.start, target3, margin3);
            }
            DependencyNode target4 = getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                addTarget(this.end, target4, -margin4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }
}
