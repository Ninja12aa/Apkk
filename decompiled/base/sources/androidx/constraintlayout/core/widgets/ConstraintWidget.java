package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ConstraintWidget {
    public static float DEFAULT_BIAS = 0.5f;
    public WidgetFrame frame;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public boolean[] isTerminalWidget;
    protected ArrayList mAnchors;
    private boolean mAnimated;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    public float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    private boolean mHasBaseline;
    int mHeight;
    private int mHeightOverride;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    public HorizontalWidgetRun mHorizontalRun;
    private boolean mHorizontalSolvingPass;
    boolean mHorizontalWrapVisited;
    private boolean mInPlaceholder;
    private boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    private boolean mOptimizeWrapO;
    private boolean mOptimizeWrapOnResolved;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    private boolean mResolvedHorizontal;
    public int[] mResolvedMatchConstraintDefault;
    private boolean mResolvedVertical;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    public VerticalWidgetRun mVerticalRun;
    private boolean mVerticalSolvingPass;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    private int mWidthOverride;
    private int mWrapBehaviorInParent;
    protected int mX;
    protected int mY;
    public boolean measured;
    public WidgetRun[] run;
    public String stringId;
    public ChainRun verticalChainRun;
    public int verticalGroup;

    /* loaded from: classes.dex */
    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public WidgetRun getRun(int i) {
        if (i == 0) {
            return this.mHorizontalRun;
        }
        if (i == 1) {
            return this.mVerticalRun;
        }
        return null;
    }

    public void setFinalFrame(int i, int i2, int i3, int i4, int i5, int i6) {
        setFrame(i, i2, i3, i4);
        setBaselineDistance(i5);
        if (i6 == 0) {
            this.mResolvedHorizontal = true;
            this.mResolvedVertical = false;
        } else if (i6 == 1) {
            this.mResolvedHorizontal = false;
            this.mResolvedVertical = true;
        } else if (i6 == 2) {
            this.mResolvedHorizontal = true;
            this.mResolvedVertical = true;
        } else {
            this.mResolvedHorizontal = false;
            this.mResolvedVertical = false;
        }
    }

    public void setFinalLeft(int i) {
        this.mLeft.setFinalValue(i);
        this.mX = i;
    }

    public void setFinalTop(int i) {
        this.mTop.setFinalValue(i);
        this.mY = i;
    }

    public void resetSolvingPassFlag() {
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.mHorizontalSolvingPass;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.mVerticalSolvingPass;
    }

    public void markHorizontalSolvingPassDone() {
        this.mHorizontalSolvingPass = true;
    }

    public void markVerticalSolvingPassDone() {
        this.mVerticalSolvingPass = true;
    }

    public void setFinalHorizontal(int i, int i2) {
        if (this.mResolvedHorizontal) {
            return;
        }
        this.mLeft.setFinalValue(i);
        this.mRight.setFinalValue(i2);
        this.mX = i;
        this.mWidth = i2 - i;
        this.mResolvedHorizontal = true;
    }

    public void setFinalVertical(int i, int i2) {
        if (this.mResolvedVertical) {
            return;
        }
        this.mTop.setFinalValue(i);
        this.mBottom.setFinalValue(i2);
        this.mY = i;
        this.mHeight = i2 - i;
        if (this.mHasBaseline) {
            this.mBaseline.setFinalValue(i + this.mBaselineDistance);
        }
        this.mResolvedVertical = true;
    }

    public void setFinalBaseline(int i) {
        if (this.mHasBaseline) {
            int i2 = i - this.mBaselineDistance;
            int i3 = this.mHeight + i2;
            this.mY = i2;
            this.mTop.setFinalValue(i2);
            this.mBottom.setFinalValue(i3);
            this.mBaseline.setFinalValue(i);
            this.mResolvedVertical = true;
        }
    }

    public boolean isResolvedHorizontally() {
        if (this.mResolvedHorizontal) {
            return true;
        }
        return this.mLeft.hasFinalValue() && this.mRight.hasFinalValue();
    }

    public boolean isResolvedVertically() {
        if (this.mResolvedVertical) {
            return true;
        }
        return this.mTop.hasFinalValue() && this.mBottom.hasFinalValue();
    }

    public void resetFinalResolution() {
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        int size = this.mAnchors.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.mAnchors.get(i)).resetFinalResolution();
        }
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public boolean hasDependencies() {
        int size = this.mAnchors.size();
        for (int i = 0; i < size; i++) {
            if (((ConstraintAnchor) this.mAnchors.get(i)).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDanglingDimension(int i) {
        if (i == 0) {
            return (this.mLeft.mTarget != null ? 1 : 0) + (this.mRight.mTarget != null ? 1 : 0) < 2;
        }
        return ((this.mTop.mTarget != null ? 1 : 0) + (this.mBottom.mTarget != null ? 1 : 0)) + (this.mBaseline.mTarget != null ? 1 : 0) < 2;
    }

    public boolean hasResolvedTargets(int i, int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.mLeft.mTarget;
            return constraintAnchor3 != null && constraintAnchor3.hasFinalValue() && (constraintAnchor2 = this.mRight.mTarget) != null && constraintAnchor2.hasFinalValue() && (this.mRight.mTarget.getFinalValue() - this.mRight.getMargin()) - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin()) >= i2;
        }
        ConstraintAnchor constraintAnchor4 = this.mTop.mTarget;
        if (constraintAnchor4 != null && constraintAnchor4.hasFinalValue() && (constraintAnchor = this.mBottom.mTarget) != null && constraintAnchor.hasFinalValue() && (this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin()) - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin()) >= i2) {
            return true;
        }
        return false;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtualLayout;
    }

    public void setInVirtualLayout(boolean z) {
        this.mInVirtualLayout = z;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public void setMaxWidth(int i) {
        this.mMaxDimension[0] = i;
    }

    public void setMaxHeight(int i) {
        this.mMaxDimension[1] = i;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public void setHasBaseline(boolean z) {
        this.mHasBaseline = z;
    }

    public boolean getHasBaseline() {
        return this.mHasBaseline;
    }

    public boolean isInPlaceholder() {
        return this.mInPlaceholder;
    }

    public void setInPlaceholder(boolean z) {
        this.mInPlaceholder = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setInBarrier(int i, boolean z) {
        this.mIsInBarrier[i] = z;
    }

    public boolean isInBarrier(int i) {
        return this.mIsInBarrier[i];
    }

    public void setMeasureRequested(boolean z) {
        this.mMeasureRequested = z;
    }

    public boolean isMeasureRequested() {
        return this.mMeasureRequested && this.mVisibility != 8;
    }

    public void setWrapBehaviorInParent(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.mWrapBehaviorInParent = i;
    }

    public int getWrapBehaviorInParent() {
        return this.mWrapBehaviorInParent;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public void setLastMeasureSpec(int i, int i2) {
        this.mLastHorizontalMeasureSpec = i;
        this.mLastVerticalMeasureSpec = i2;
        setMeasureRequested(false);
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = Float.NaN;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtualLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
        int[] iArr2 = this.mResolvedMatchConstraintDefault;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    private void serializeAnchor(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(constraintAnchor.mGoneMargin);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeCircle(StringBuilder sb, ConstraintAnchor constraintAnchor, float f) {
        if (constraintAnchor.mTarget == null || Float.isNaN(f)) {
            return;
        }
        sb.append("circle : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(f);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, String str2, String str3) {
        if (str3.equals(str2)) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(str2);
        sb.append(",\n");
    }

    private void serializeDimensionRatio(StringBuilder sb, String str, float f, int i) {
        if (f == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f);
        sb.append(",");
        sb.append(i);
        sb.append("");
        sb.append("],\n");
    }

    private void serializeSize(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "size", i, Integer.MIN_VALUE);
        serializeAttribute(sb, "min", i2, 0);
        serializeAttribute(sb, "max", i3, Integer.MAX_VALUE);
        serializeAttribute(sb, "matchMin", i5, 0);
        serializeAttribute(sb, "matchDef", i6, 0);
        serializeAttribute(sb, "matchPercent", i6, 1);
        serializeAttribute(sb, "matchConstraintPercent", f, 1.0f);
        serializeAttribute(sb, "weight", f2, 1.0f);
        serializeAttribute(sb, "override", i4, 1);
        sb.append("},\n");
    }

    public StringBuilder serialize(StringBuilder sb) {
        sb.append("{\n");
        serializeAnchor(sb, "left", this.mLeft);
        serializeAnchor(sb, "top", this.mTop);
        serializeAnchor(sb, "right", this.mRight);
        serializeAnchor(sb, "bottom", this.mBottom);
        serializeAnchor(sb, "baseline", this.mBaseline);
        serializeAnchor(sb, "centerX", this.mCenterX);
        serializeAnchor(sb, "centerY", this.mCenterY);
        serializeCircle(sb, this.mCenter, this.mCircleConstraintAngle);
        serializeSize(sb, "width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        serializeSize(sb, "height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        sb.append("}\n");
        return sb;
    }

    public boolean oppositeDimensionDependsOn(int i) {
        char c = i == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public boolean hasDimensionOverride() {
        return (this.mWidthOverride == -1 && this.mHeightOverride == -1) ? false : true;
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    public ConstraintWidget(String str) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mX = 0;
        this.mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(str);
    }

    public ConstraintWidget(int i, int i2, int i3, int i4) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.mHorizontalRun = null;
        this.mVerticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.mOptimizeWrapO = false;
        this.mOptimizeWrapOnResolved = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.mResolvedHorizontal = false;
        this.mResolvedVertical = false;
        this.mHorizontalSolvingPass = false;
        this.mVerticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = Float.NaN;
        this.mHasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f;
        this.mVerticalBiasPercent = f;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mAnimated = false;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.mX = i;
        this.mY = i2;
        this.mWidth = i3;
        this.mHeight = i4;
        addAnchors();
    }

    public ConstraintWidget(String str, int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4);
        setDebugName(str);
    }

    public ConstraintWidget(int i, int i2) {
        this(0, 0, i, i2);
    }

    public void ensureWidgetRuns() {
        if (this.mHorizontalRun == null) {
            this.mHorizontalRun = new HorizontalWidgetRun(this);
        }
        if (this.mVerticalRun == null) {
            this.mVerticalRun = new VerticalWidgetRun(this);
        }
    }

    public ConstraintWidget(String str, int i, int i2) {
        this(i, i2);
        setDebugName(str);
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    public void setWidthWrapContent(boolean z) {
        this.mIsWidthWrapContent = z;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public void setHeightWrapContent(boolean z) {
        this.mIsHeightWrapContent = z;
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        immediateConnect(type, constraintWidget, type, i, 0);
        this.mCircleConstraintAngle = f;
    }

    public String getType() {
        return this.mType;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVisibility(int i) {
        this.mVisibility = i;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public void setAnimated(boolean z) {
        this.mAnimated = z;
    }

    public boolean isAnimated() {
        return this.mAnimated;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable createObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable createObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable createObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable createObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        createObjectVariable.setName(str + ".left");
        createObjectVariable2.setName(str + ".top");
        createObjectVariable3.setName(str + ".right");
        createObjectVariable4.setName(str + ".bottom");
        linearSystem.createObjectVariable(this.mBaseline).setName(str + ".baseline");
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.mType != null) {
            str = "type: " + this.mType + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.mDebugName != null) {
            str2 = "id: " + this.mDebugName + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.mX);
        sb.append(", ");
        sb.append(this.mY);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        sb.append(this.mHeight);
        sb.append(")");
        return sb.toString();
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
            return ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.mX;
        }
        return this.mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        if (constraintWidget != null && (constraintWidget instanceof ConstraintWidgetContainer)) {
            return ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.mY;
        }
        return this.mY;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getOptimizerWrapWidth() {
        int i = this.mWidth;
        int i2 = 0;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            i2 = Math.max(this.mMatchConstraintMinWidth, i);
        } else {
            int i3 = this.mMatchConstraintMinWidth;
            if (i3 > 0) {
                this.mWidth = i3;
                i2 = i3;
            }
        }
        int i4 = this.mMatchConstraintMaxWidth;
        return (i4 <= 0 || i4 >= i2) ? i2 : i4;
    }

    public int getOptimizerWrapHeight() {
        int i = this.mHeight;
        if (this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.mMatchConstraintDefaultHeight == 1) {
                i = Math.max(this.mMatchConstraintMinHeight, i);
            } else {
                i = this.mMatchConstraintMinHeight;
                if (i > 0) {
                    this.mHeight = i;
                } else {
                    i = 0;
                }
            }
            int i2 = this.mMatchConstraintMaxHeight;
            if (i2 > 0 && i2 < i) {
                return i2;
            }
        }
        return i;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public int getLength(int i) {
        if (i == 0) {
            return getWidth();
        }
        if (i == 1) {
            return getHeight();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getRootX() {
        return this.mX + this.mOffsetX;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getRootY() {
        return this.mY + this.mOffsetY;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getLeft() {
        return getX();
    }

    public int getTop() {
        return getY();
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i = constraintAnchor != null ? constraintAnchor.mMargin : 0;
        ConstraintAnchor constraintAnchor2 = this.mRight;
        return constraintAnchor2 != null ? i + constraintAnchor2.mMargin : i;
    }

    public int getVerticalMargin() {
        int i = this.mLeft != null ? this.mTop.mMargin : 0;
        return this.mRight != null ? i + this.mBottom.mMargin : i;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public float getBiasPercent(int i) {
        if (i == 0) {
            return this.mHorizontalBiasPercent;
        }
        if (i == 1) {
            return this.mVerticalBiasPercent;
        }
        return -1.0f;
    }

    public boolean hasBaseline() {
        return this.mHasBaseline;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public void setX(int i) {
        this.mX = i;
    }

    public void setY(int i) {
        this.mY = i;
    }

    public void setOrigin(int i, int i2) {
        this.mX = i;
        this.mY = i2;
    }

    public void setOffset(int i, int i2) {
        this.mOffsetX = i;
        this.mOffsetY = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public void setGoneMargin(ConstraintAnchor.Type type, int i) {
        int i2 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[type.ordinal()];
        if (i2 == 1) {
            this.mLeft.mGoneMargin = i;
            return;
        }
        if (i2 == 2) {
            this.mTop.mGoneMargin = i;
            return;
        }
        if (i2 == 3) {
            this.mRight.mGoneMargin = i;
        } else if (i2 == 4) {
            this.mBottom.mGoneMargin = i;
        } else {
            if (i2 != 5) {
                return;
            }
            this.mBaseline.mGoneMargin = i;
        }
    }

    public void setWidth(int i) {
        this.mWidth = i;
        int i2 = this.mMinWidth;
        if (i < i2) {
            this.mWidth = i2;
        }
    }

    public void setHeight(int i) {
        this.mHeight = i;
        int i2 = this.mMinHeight;
        if (i < i2) {
            this.mHeight = i2;
        }
    }

    public void setLength(int i, int i2) {
        if (i2 == 0) {
            setWidth(i);
        } else if (i2 == 1) {
            setHeight(i);
        }
    }

    public void setHorizontalMatchStyle(int i, int i2, int i3, float f) {
        this.mMatchConstraintDefaultWidth = i;
        this.mMatchConstraintMinWidth = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.mMatchConstraintMaxWidth = i3;
        this.mMatchConstraintPercentWidth = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.mMatchConstraintDefaultWidth = 2;
    }

    public void setVerticalMatchStyle(int i, int i2, int i3, float f) {
        this.mMatchConstraintDefaultHeight = i;
        this.mMatchConstraintMinHeight = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.mMatchConstraintMaxHeight = i3;
        this.mMatchConstraintPercentHeight = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.mMatchConstraintDefaultHeight = 2;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0086 -> B:31:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String str) {
        float f;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.mDimensionRatio = 0.0f;
            return;
        }
        int length = str.length();
        int indexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (indexOf > 0 && indexOf < length - 1) {
            String substring = str.substring(0, indexOf);
            if (!substring.equalsIgnoreCase("W")) {
                i2 = substring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = indexOf + 1;
        }
        int indexOf2 = str.indexOf(58);
        if (indexOf2 >= 0 && indexOf2 < length - 1) {
            String substring2 = str.substring(i2, indexOf2);
            String substring3 = str.substring(indexOf2 + 1);
            if (substring2.length() > 0 && substring3.length() > 0) {
                float parseFloat = Float.parseFloat(substring2);
                float parseFloat2 = Float.parseFloat(substring3);
                if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                    if (i3 == 1) {
                        f = Math.abs(parseFloat2 / parseFloat);
                    } else {
                        f = Math.abs(parseFloat / parseFloat2);
                    }
                }
            }
            f = i;
        } else {
            String substring4 = str.substring(i2);
            if (substring4.length() > 0) {
                f = Float.parseFloat(substring4);
            }
            f = i;
        }
        i = (f > i ? 1 : (f == i ? 0 : -1));
        if (i > 0) {
            this.mDimensionRatio = f;
            this.mDimensionRatioSide = i3;
        }
    }

    public void setDimensionRatio(float f, int i) {
        this.mDimensionRatio = f;
        this.mDimensionRatioSide = i;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public void setHorizontalBiasPercent(float f) {
        this.mHorizontalBiasPercent = f;
    }

    public void setVerticalBiasPercent(float f) {
        this.mVerticalBiasPercent = f;
    }

    public void setMinWidth(int i) {
        if (i < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i;
        }
    }

    public void setMinHeight(int i) {
        if (i < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i;
        }
    }

    public void setDimension(int i, int i2) {
        this.mWidth = i;
        int i3 = this.mMinWidth;
        if (i < i3) {
            this.mWidth = i3;
        }
        this.mHeight = i2;
        int i4 = this.mMinHeight;
        if (i2 < i4) {
            this.mHeight = i4;
        }
    }

    public void setFrame(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.mX = i;
        this.mY = i2;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i7 < (i6 = this.mWidth)) {
            i7 = i6;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i8 < (i5 = this.mHeight)) {
            i8 = i5;
        }
        this.mWidth = i7;
        this.mHeight = i8;
        int i9 = this.mMinHeight;
        if (i8 < i9) {
            this.mHeight = i9;
        }
        int i10 = this.mMinWidth;
        if (i7 < i10) {
            this.mWidth = i10;
        }
        int i11 = this.mMatchConstraintMaxWidth;
        if (i11 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mWidth = Math.min(this.mWidth, i11);
        }
        int i12 = this.mMatchConstraintMaxHeight;
        if (i12 > 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mHeight = Math.min(this.mHeight, i12);
        }
        int i13 = this.mWidth;
        if (i7 != i13) {
            this.mWidthOverride = i13;
        }
        int i14 = this.mHeight;
        if (i8 != i14) {
            this.mHeightOverride = i14;
        }
    }

    public void setFrame(int i, int i2, int i3) {
        if (i3 == 0) {
            setHorizontalDimension(i, i2);
        } else if (i3 == 1) {
            setVerticalDimension(i, i2);
        }
    }

    public void setHorizontalDimension(int i, int i2) {
        this.mX = i;
        int i3 = i2 - i;
        this.mWidth = i3;
        int i4 = this.mMinWidth;
        if (i3 < i4) {
            this.mWidth = i4;
        }
    }

    public void setVerticalDimension(int i, int i2) {
        this.mY = i;
        int i3 = i2 - i;
        this.mHeight = i3;
        int i4 = this.mMinHeight;
        if (i3 < i4) {
            this.mHeight = i4;
        }
    }

    public void setBaselineDistance(int i) {
        this.mBaselineDistance = i;
        this.mHasBaseline = i > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i) {
        if (i >= 0) {
            this.mContainerItemSkip = i;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public void setHorizontalWeight(float f) {
        this.mWeight[0] = f;
    }

    public void setVerticalWeight(float f) {
        this.mWeight[1] = f;
    }

    public void setHorizontalChainStyle(int i) {
        this.mHorizontalChainStyle = i;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public void setVerticalChainStyle(int i) {
        this.mVerticalChainStyle = i;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void immediateConnect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i, i2, true);
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i);
        }
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor anchor = getAnchor(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor anchor2 = getAnchor(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor anchor3 = getAnchor(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor anchor4 = getAnchor(type9);
                boolean z2 = true;
                if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                    connect(type6, constraintWidget, type6, 0);
                    connect(type7, constraintWidget, type7, 0);
                    z = true;
                } else {
                    z = false;
                }
                if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                    connect(type8, constraintWidget, type8, 0);
                    connect(type9, constraintWidget, type9, 0);
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    getAnchor(type5).connect(constraintWidget.getAnchor(type5), 0);
                    return;
                }
                if (z) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    getAnchor(type10).connect(constraintWidget.getAnchor(type10), 0);
                    return;
                } else {
                    if (z2) {
                        ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                        getAnchor(type11).connect(constraintWidget.getAnchor(type11), 0);
                        return;
                    }
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 == type12 || type2 == ConstraintAnchor.Type.RIGHT) {
                connect(type12, constraintWidget, type2, 0);
                connect(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                return;
            }
            ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
            if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                connect(type13, constraintWidget, type2, 0);
                connect(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                return;
            }
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor anchor5 = getAnchor(type4);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(type2);
            ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(type14).connect(anchor6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(type2);
            getAnchor(type3).connect(anchor8, 0);
            getAnchor(ConstraintAnchor.Type.BOTTOM).connect(anchor8, 0);
            getAnchor(type15).connect(anchor8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            getAnchor(type16).connect(constraintWidget.getAnchor(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            getAnchor(type17).connect(constraintWidget.getAnchor(type17), 0);
            getAnchor(type14).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            getAnchor(type18).connect(constraintWidget.getAnchor(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            getAnchor(type19).connect(constraintWidget.getAnchor(type19), 0);
            getAnchor(type15).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(type);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(type2);
        if (anchor9.isValidConnection(anchor10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor anchor11 = getAnchor(ConstraintAnchor.Type.TOP);
                ConstraintAnchor anchor12 = getAnchor(ConstraintAnchor.Type.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor anchor13 = getAnchor(type20);
                if (anchor13 != null) {
                    anchor13.reset();
                }
                ConstraintAnchor anchor14 = getAnchor(type5);
                if (anchor14.getTarget() != anchor10) {
                    anchor14.reset();
                }
                ConstraintAnchor opposite = getAnchor(type).getOpposite();
                ConstraintAnchor anchor15 = getAnchor(type15);
                if (anchor15.isConnected()) {
                    opposite.reset();
                    anchor15.reset();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor anchor16 = getAnchor(type5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(type).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(type14);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i);
        }
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() != null && (getParent() instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        ConstraintAnchor anchor = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor anchor3 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor anchor4 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor anchor5 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor anchor6 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (constraintAnchor == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor || constraintAnchor == anchor2) {
            if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor5.reset();
            }
        } else if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
            anchor5.reset();
        }
        constraintAnchor.reset();
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent != null && (parent instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        int size = this.mAnchors.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.mAnchors.get(i)).reset();
        }
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public DimensionBehaviour getDimensionBehaviour(int i) {
        if (i == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public ConstraintWidget getPreviousChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i != 0) {
            if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mLeft;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public ConstraintWidget getNextChainMember(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i != 0) {
            if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mBottom;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    private boolean isChainHead(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return (constraintAnchor4 == null || constraintAnchor4.mTarget == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i2 + 1]).mTarget) == null || constraintAnchor2.mTarget != constraintAnchor) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r13 != 3) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:221:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0215  */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addToSolver(LinearSystem linearSystem, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        Metrics metrics;
        boolean z5;
        boolean z6;
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z7;
        int i10;
        boolean z8;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        SolverVariable solverVariable3;
        boolean z13;
        SolverVariable solverVariable4;
        DimensionBehaviour dimensionBehaviour3;
        boolean z14;
        DimensionBehaviour dimensionBehaviour4;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        int i11;
        boolean z15;
        boolean z16;
        boolean z17;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        SolverVariable solverVariable9;
        int i12;
        ?? r13;
        int i13;
        int i14;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariable10;
        SolverVariable solverVariable11;
        LinearSystem linearSystem2;
        Metrics metrics2;
        VerticalWidgetRun verticalWidgetRun;
        DependencyNode dependencyNode;
        ConstraintWidget constraintWidget4;
        boolean z18;
        boolean z19;
        HorizontalWidgetRun horizontalWidgetRun;
        DependencyNode dependencyNode2;
        int i15;
        int i16;
        int i17;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        DependencyNode dependencyNode3;
        boolean[] zArr;
        LinearSystem linearSystem3 = linearSystem;
        SolverVariable createObjectVariable = linearSystem3.createObjectVariable(this.mLeft);
        SolverVariable createObjectVariable2 = linearSystem3.createObjectVariable(this.mRight);
        SolverVariable createObjectVariable3 = linearSystem3.createObjectVariable(this.mTop);
        SolverVariable createObjectVariable4 = linearSystem3.createObjectVariable(this.mBottom);
        SolverVariable createObjectVariable5 = linearSystem3.createObjectVariable(this.mBaseline);
        ConstraintWidget constraintWidget5 = this.mParent;
        if (constraintWidget5 != null) {
            z3 = constraintWidget5 != null && constraintWidget5.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            z2 = constraintWidget5 != null && constraintWidget5.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
            int i18 = this.mWrapBehaviorInParent;
            if (i18 == 1) {
                z2 = false;
            } else if (i18 == 2) {
                z3 = false;
            }
            if (this.mVisibility == 8 && !this.mAnimated && !hasDependencies()) {
                zArr = this.mIsInBarrier;
                if (!zArr[0] && !zArr[1]) {
                    return;
                }
            }
            z4 = this.mResolvedHorizontal;
            if (!z4 || this.mResolvedVertical) {
                if (z4) {
                    linearSystem3.addEquality(createObjectVariable, this.mX);
                    linearSystem3.addEquality(createObjectVariable2, this.mX + this.mWidth);
                    if (z3 && (constraintWidget2 = this.mParent) != null) {
                        if (this.mOptimizeWrapOnResolved) {
                            ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                            constraintWidgetContainer.addHorizontalWrapMinVariable(this.mLeft);
                            constraintWidgetContainer.addHorizontalWrapMaxVariable(this.mRight);
                        } else {
                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget2.mRight), createObjectVariable2, 0, 5);
                        }
                    }
                }
                if (this.mResolvedVertical) {
                    linearSystem3.addEquality(createObjectVariable3, this.mY);
                    linearSystem3.addEquality(createObjectVariable4, this.mY + this.mHeight);
                    if (this.mBaseline.hasDependents()) {
                        linearSystem3.addEquality(createObjectVariable5, this.mY + this.mBaselineDistance);
                    }
                    if (z2 && (constraintWidget = this.mParent) != null) {
                        if (this.mOptimizeWrapOnResolved) {
                            ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                            constraintWidgetContainer2.addVerticalWrapMinVariable(this.mTop);
                            constraintWidgetContainer2.addVerticalWrapMaxVariable(this.mBottom);
                        } else {
                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget.mBottom), createObjectVariable4, 0, 5);
                        }
                    }
                }
                if (this.mResolvedHorizontal && this.mResolvedVertical) {
                    this.mResolvedHorizontal = false;
                    this.mResolvedVertical = false;
                    return;
                }
            }
            metrics = LinearSystem.sMetrics;
            if (metrics != null) {
                metrics.widgets++;
            }
            if (z && (horizontalWidgetRun2 = this.mHorizontalRun) != null && (verticalWidgetRun2 = this.mVerticalRun) != null) {
                dependencyNode3 = horizontalWidgetRun2.start;
                if (dependencyNode3.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                    if (metrics != null) {
                        metrics.graphSolved++;
                    }
                    linearSystem3.addEquality(createObjectVariable, dependencyNode3.value);
                    linearSystem3.addEquality(createObjectVariable2, this.mHorizontalRun.end.value);
                    linearSystem3.addEquality(createObjectVariable3, this.mVerticalRun.start.value);
                    linearSystem3.addEquality(createObjectVariable4, this.mVerticalRun.end.value);
                    linearSystem3.addEquality(createObjectVariable5, this.mVerticalRun.baseline.value);
                    if (this.mParent != null) {
                        if (z3 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), createObjectVariable2, 0, 8);
                        }
                        if (z2 && this.isTerminalWidget[1] && !isInVerticalChain()) {
                            linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), createObjectVariable4, 0, 8);
                        }
                    }
                    this.mResolvedHorizontal = false;
                    this.mResolvedVertical = false;
                    return;
                }
            }
            if (metrics != null) {
                metrics.linearSolved++;
            }
            if (this.mParent == null) {
                if (isChainHead(0)) {
                    ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                    z5 = true;
                    i17 = 1;
                } else {
                    z5 = isInHorizontalChain();
                    i17 = 1;
                }
                if (isChainHead(i17)) {
                    ((ConstraintWidgetContainer) this.mParent).addChain(this, i17);
                    z6 = true;
                } else {
                    z6 = isInVerticalChain();
                }
                if (!z5 && z3 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                    linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), createObjectVariable2, 0, 1);
                }
                if (!z6 && z2 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                    linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mBottom), createObjectVariable4, 0, 1);
                }
            } else {
                z5 = false;
                z6 = false;
            }
            i = this.mWidth;
            i2 = this.mMinWidth;
            if (i >= i2) {
                i2 = i;
            }
            i3 = this.mHeight;
            i4 = this.mMinHeight;
            if (i3 >= i4) {
                i4 = i3;
            }
            DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
            DimensionBehaviour dimensionBehaviour6 = DimensionBehaviour.MATCH_CONSTRAINT;
            boolean z20 = dimensionBehaviour5 == dimensionBehaviour6;
            DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr[1];
            boolean z21 = z5;
            boolean z22 = dimensionBehaviour7 == dimensionBehaviour6;
            boolean z23 = z6;
            int i19 = this.mDimensionRatioSide;
            this.mResolvedDimensionRatioSide = i19;
            int i20 = i4;
            f = this.mDimensionRatio;
            this.mResolvedDimensionRatio = f;
            int i21 = this.mMatchConstraintDefaultWidth;
            int i22 = this.mMatchConstraintDefaultHeight;
            if (f <= 0.0f) {
                i5 = i2;
                if (this.mVisibility != 8) {
                    i7 = (dimensionBehaviour5 == dimensionBehaviour6 && i21 == 0) ? 3 : i21;
                    int i23 = (dimensionBehaviour7 == dimensionBehaviour6 && i22 == 0) ? 3 : i22;
                    if (dimensionBehaviour5 == dimensionBehaviour6 && dimensionBehaviour7 == dimensionBehaviour6) {
                        solverVariable = createObjectVariable2;
                        i16 = 3;
                        if (i7 == 3 && i23 == 3) {
                            setupDimensionRatio(z3, z2, z20, z22);
                            solverVariable2 = createObjectVariable4;
                            i6 = i20;
                            z7 = true;
                            i8 = i23;
                            i9 = i5;
                            int[] iArr = this.mResolvedMatchConstraintDefault;
                            iArr[0] = i7;
                            iArr[1] = i8;
                            this.mResolvedHasRatio = z7;
                            if (z7) {
                                i10 = -1;
                            } else {
                                int i24 = this.mResolvedDimensionRatioSide;
                                i10 = -1;
                                if (i24 == 0 || i24 == -1) {
                                    z8 = true;
                                    boolean z24 = !z7 && ((i15 = this.mResolvedDimensionRatioSide) == 1 || i15 == i10);
                                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                                    if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                                        z9 = z8;
                                        z10 = false;
                                    } else {
                                        z9 = z8;
                                        z10 = true;
                                    }
                                    if (z10) {
                                        i9 = 0;
                                    }
                                    z11 = !this.mCenter.isConnected();
                                    boolean[] zArr2 = this.mIsInBarrier;
                                    z12 = zArr2[0];
                                    boolean z25 = zArr2[1];
                                    if (this.mHorizontalResolution != 2 && !this.mResolvedHorizontal) {
                                        if (z && (horizontalWidgetRun = this.mHorizontalRun) != null) {
                                            dependencyNode2 = horizontalWidgetRun.start;
                                            if (dependencyNode2.resolved && horizontalWidgetRun.end.resolved) {
                                                if (z) {
                                                    linearSystem3.addEquality(createObjectVariable, dependencyNode2.value);
                                                    SolverVariable solverVariable12 = solverVariable;
                                                    linearSystem3.addEquality(solverVariable12, this.mHorizontalRun.end.value);
                                                    if (this.mParent != null && z3 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                                                        linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(this.mParent.mRight), solverVariable12, 0, 8);
                                                    }
                                                    solverVariable3 = createObjectVariable;
                                                    z13 = z7;
                                                    solverVariable4 = solverVariable2;
                                                    dimensionBehaviour3 = dimensionBehaviour6;
                                                    z14 = z2;
                                                    dimensionBehaviour4 = dimensionBehaviour2;
                                                    solverVariable = solverVariable12;
                                                    z17 = z3;
                                                    solverVariable6 = createObjectVariable3;
                                                    solverVariable5 = createObjectVariable5;
                                                    z16 = z21;
                                                    z15 = z23;
                                                    i11 = i7;
                                                    if (z && (verticalWidgetRun = this.mVerticalRun) != null) {
                                                        dependencyNode = verticalWidgetRun.start;
                                                        if (dependencyNode.resolved && verticalWidgetRun.end.resolved) {
                                                            int i25 = dependencyNode.value;
                                                            solverVariable7 = solverVariable6;
                                                            linearSystem3.addEquality(solverVariable7, i25);
                                                            solverVariable8 = solverVariable4;
                                                            linearSystem3.addEquality(solverVariable8, this.mVerticalRun.end.value);
                                                            solverVariable9 = solverVariable5;
                                                            linearSystem3.addEquality(solverVariable9, this.mVerticalRun.baseline.value);
                                                            constraintWidget4 = this.mParent;
                                                            if (constraintWidget4 == null && !z15 && z14) {
                                                                z18 = true;
                                                                z19 = true;
                                                                if (this.isTerminalWidget[1]) {
                                                                    i12 = 0;
                                                                    i13 = 8;
                                                                    linearSystem3.addGreaterThan(linearSystem3.createObjectVariable(constraintWidget4.mBottom), solverVariable8, 0, 8);
                                                                    i14 = i12;
                                                                    r13 = z19;
                                                                    if ((this.mVerticalResolution == 2 ? i12 : i14) != 0 || this.mResolvedVertical) {
                                                                        constraintWidget3 = this;
                                                                        solverVariable10 = solverVariable7;
                                                                        solverVariable11 = solverVariable8;
                                                                    } else {
                                                                        boolean z26 = (this.mListDimensionBehaviors[r13] == dimensionBehaviour4 && (this instanceof ConstraintWidgetContainer)) ? r13 : i12;
                                                                        int i26 = z26 ? i12 : i6;
                                                                        ConstraintWidget constraintWidget6 = this.mParent;
                                                                        SolverVariable createObjectVariable6 = constraintWidget6 != null ? linearSystem3.createObjectVariable(constraintWidget6.mBottom) : null;
                                                                        ConstraintWidget constraintWidget7 = this.mParent;
                                                                        SolverVariable createObjectVariable7 = constraintWidget7 != null ? linearSystem3.createObjectVariable(constraintWidget7.mTop) : null;
                                                                        if (this.mBaselineDistance > 0 || this.mVisibility == i13) {
                                                                            ConstraintAnchor constraintAnchor = this.mBaseline;
                                                                            if (constraintAnchor.mTarget != null) {
                                                                                linearSystem3.addEquality(solverVariable9, solverVariable7, getBaselineDistance(), i13);
                                                                                linearSystem3.addEquality(solverVariable9, linearSystem3.createObjectVariable(this.mBaseline.mTarget), this.mBaseline.getMargin(), i13);
                                                                                if (z14) {
                                                                                    linearSystem3.addGreaterThan(createObjectVariable6, linearSystem3.createObjectVariable(this.mBottom), i12, 5);
                                                                                }
                                                                                z11 = i12;
                                                                            } else if (this.mVisibility == i13) {
                                                                                linearSystem3.addEquality(solverVariable9, solverVariable7, constraintAnchor.getMargin(), i13);
                                                                            } else {
                                                                                linearSystem3.addEquality(solverVariable9, solverVariable7, getBaselineDistance(), i13);
                                                                            }
                                                                        }
                                                                        boolean z27 = this.isTerminalWidget[r13];
                                                                        DimensionBehaviour[] dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                                                                        int i27 = i12;
                                                                        boolean z28 = r13;
                                                                        solverVariable10 = solverVariable7;
                                                                        solverVariable11 = solverVariable8;
                                                                        applyConstraints(linearSystem, false, z14, z17, z27, createObjectVariable7, createObjectVariable6, dimensionBehaviourArr2[r13], z26, this.mTop, this.mBottom, this.mY, i26, this.mMinHeight, this.mMaxDimension[z28 ? 1 : 0], this.mVerticalBiasPercent, z24, dimensionBehaviourArr2[i27] == dimensionBehaviour3 ? z28 ? 1 : 0 : i27, z15, z16, z25, i8, i11, this.mMatchConstraintMinHeight, this.mMatchConstraintMaxHeight, this.mMatchConstraintPercentHeight, z11);
                                                                        constraintWidget3 = this;
                                                                    }
                                                                    if (z13) {
                                                                        if (constraintWidget3.mResolvedDimensionRatioSide == 1) {
                                                                            linearSystem.addRatio(solverVariable11, solverVariable10, solverVariable, solverVariable3, constraintWidget3.mResolvedDimensionRatio, 8);
                                                                        } else {
                                                                            linearSystem.addRatio(solverVariable, solverVariable3, solverVariable11, solverVariable10, constraintWidget3.mResolvedDimensionRatio, 8);
                                                                            linearSystem2 = linearSystem;
                                                                            if (constraintWidget3.mCenter.isConnected()) {
                                                                                linearSystem2.addCenterPoint(constraintWidget3, constraintWidget3.mCenter.getTarget().getOwner(), (float) Math.toRadians(constraintWidget3.mCircleConstraintAngle + 90.0f), constraintWidget3.mCenter.getMargin());
                                                                            }
                                                                            constraintWidget3.mResolvedHorizontal = false;
                                                                            constraintWidget3.mResolvedVertical = false;
                                                                            metrics2 = LinearSystem.sMetrics;
                                                                            if (metrics2 == null) {
                                                                                metrics2.mEquations = linearSystem2.getNumEquations();
                                                                                LinearSystem.sMetrics.mVariables = linearSystem2.getNumVariables();
                                                                                return;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    linearSystem2 = linearSystem;
                                                                    if (constraintWidget3.mCenter.isConnected()) {
                                                                    }
                                                                    constraintWidget3.mResolvedHorizontal = false;
                                                                    constraintWidget3.mResolvedVertical = false;
                                                                    metrics2 = LinearSystem.sMetrics;
                                                                    if (metrics2 == null) {
                                                                    }
                                                                } else {
                                                                    i12 = 0;
                                                                }
                                                            } else {
                                                                i12 = 0;
                                                                z18 = true;
                                                            }
                                                            i13 = 8;
                                                            z19 = z18;
                                                            i14 = i12;
                                                            r13 = z19;
                                                            if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                                            }
                                                            constraintWidget3 = this;
                                                            solverVariable10 = solverVariable7;
                                                            solverVariable11 = solverVariable8;
                                                            if (z13) {
                                                            }
                                                            linearSystem2 = linearSystem;
                                                            if (constraintWidget3.mCenter.isConnected()) {
                                                            }
                                                            constraintWidget3.mResolvedHorizontal = false;
                                                            constraintWidget3.mResolvedVertical = false;
                                                            metrics2 = LinearSystem.sMetrics;
                                                            if (metrics2 == null) {
                                                            }
                                                        }
                                                    }
                                                    solverVariable7 = solverVariable6;
                                                    solverVariable8 = solverVariable4;
                                                    solverVariable9 = solverVariable5;
                                                    i12 = 0;
                                                    r13 = 1;
                                                    i13 = 8;
                                                    i14 = 1;
                                                    if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                                    }
                                                    constraintWidget3 = this;
                                                    solverVariable10 = solverVariable7;
                                                    solverVariable11 = solverVariable8;
                                                    if (z13) {
                                                    }
                                                    linearSystem2 = linearSystem;
                                                    if (constraintWidget3.mCenter.isConnected()) {
                                                    }
                                                    constraintWidget3.mResolvedHorizontal = false;
                                                    constraintWidget3.mResolvedVertical = false;
                                                    metrics2 = LinearSystem.sMetrics;
                                                    if (metrics2 == null) {
                                                    }
                                                }
                                            }
                                        }
                                        SolverVariable solverVariable13 = solverVariable;
                                        ConstraintWidget constraintWidget8 = this.mParent;
                                        SolverVariable createObjectVariable8 = constraintWidget8 == null ? linearSystem3.createObjectVariable(constraintWidget8.mRight) : null;
                                        ConstraintWidget constraintWidget9 = this.mParent;
                                        SolverVariable createObjectVariable9 = constraintWidget9 == null ? linearSystem3.createObjectVariable(constraintWidget9.mLeft) : null;
                                        boolean z29 = this.isTerminalWidget[0];
                                        DimensionBehaviour[] dimensionBehaviourArr3 = this.mListDimensionBehaviors;
                                        DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr3[0];
                                        ConstraintAnchor constraintAnchor2 = this.mLeft;
                                        i11 = i7;
                                        ConstraintAnchor constraintAnchor3 = this.mRight;
                                        z13 = z7;
                                        z17 = z3;
                                        int i28 = this.mX;
                                        boolean z30 = z9;
                                        SolverVariable solverVariable14 = createObjectVariable9;
                                        int i29 = this.mMinWidth;
                                        int i30 = this.mMaxDimension[0];
                                        float f2 = this.mHorizontalBiasPercent;
                                        boolean z31 = dimensionBehaviourArr3[1] != dimensionBehaviour6;
                                        solverVariable3 = createObjectVariable;
                                        solverVariable4 = solverVariable2;
                                        dimensionBehaviour3 = dimensionBehaviour6;
                                        z14 = z2;
                                        solverVariable5 = createObjectVariable5;
                                        z16 = z21;
                                        z15 = z23;
                                        dimensionBehaviour4 = dimensionBehaviour2;
                                        solverVariable = solverVariable13;
                                        solverVariable6 = createObjectVariable3;
                                        linearSystem3 = linearSystem;
                                        applyConstraints(linearSystem3, true, z17, z14, z29, solverVariable14, createObjectVariable8, dimensionBehaviour8, z10, constraintAnchor2, constraintAnchor3, i28, i9, i29, i30, f2, z30, z31, z16, z15, z12, i11, i8, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z11);
                                        if (z) {
                                            dependencyNode = verticalWidgetRun.start;
                                            if (dependencyNode.resolved) {
                                                int i252 = dependencyNode.value;
                                                solverVariable7 = solverVariable6;
                                                linearSystem3.addEquality(solverVariable7, i252);
                                                solverVariable8 = solverVariable4;
                                                linearSystem3.addEquality(solverVariable8, this.mVerticalRun.end.value);
                                                solverVariable9 = solverVariable5;
                                                linearSystem3.addEquality(solverVariable9, this.mVerticalRun.baseline.value);
                                                constraintWidget4 = this.mParent;
                                                if (constraintWidget4 == null) {
                                                }
                                                i12 = 0;
                                                z18 = true;
                                                i13 = 8;
                                                z19 = z18;
                                                i14 = i12;
                                                r13 = z19;
                                                if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                                }
                                                constraintWidget3 = this;
                                                solverVariable10 = solverVariable7;
                                                solverVariable11 = solverVariable8;
                                                if (z13) {
                                                }
                                                linearSystem2 = linearSystem;
                                                if (constraintWidget3.mCenter.isConnected()) {
                                                }
                                                constraintWidget3.mResolvedHorizontal = false;
                                                constraintWidget3.mResolvedVertical = false;
                                                metrics2 = LinearSystem.sMetrics;
                                                if (metrics2 == null) {
                                                }
                                            }
                                        }
                                        solverVariable7 = solverVariable6;
                                        solverVariable8 = solverVariable4;
                                        solverVariable9 = solverVariable5;
                                        i12 = 0;
                                        r13 = 1;
                                        i13 = 8;
                                        i14 = 1;
                                        if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                        }
                                        constraintWidget3 = this;
                                        solverVariable10 = solverVariable7;
                                        solverVariable11 = solverVariable8;
                                        if (z13) {
                                        }
                                        linearSystem2 = linearSystem;
                                        if (constraintWidget3.mCenter.isConnected()) {
                                        }
                                        constraintWidget3.mResolvedHorizontal = false;
                                        constraintWidget3.mResolvedVertical = false;
                                        metrics2 = LinearSystem.sMetrics;
                                        if (metrics2 == null) {
                                        }
                                    }
                                    solverVariable3 = createObjectVariable;
                                    z13 = z7;
                                    solverVariable4 = solverVariable2;
                                    dimensionBehaviour3 = dimensionBehaviour6;
                                    z14 = z2;
                                    dimensionBehaviour4 = dimensionBehaviour2;
                                    z17 = z3;
                                    solverVariable6 = createObjectVariable3;
                                    solverVariable5 = createObjectVariable5;
                                    z16 = z21;
                                    z15 = z23;
                                    i11 = i7;
                                    if (z) {
                                    }
                                    solverVariable7 = solverVariable6;
                                    solverVariable8 = solverVariable4;
                                    solverVariable9 = solverVariable5;
                                    i12 = 0;
                                    r13 = 1;
                                    i13 = 8;
                                    i14 = 1;
                                    if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                    }
                                    constraintWidget3 = this;
                                    solverVariable10 = solverVariable7;
                                    solverVariable11 = solverVariable8;
                                    if (z13) {
                                    }
                                    linearSystem2 = linearSystem;
                                    if (constraintWidget3.mCenter.isConnected()) {
                                    }
                                    constraintWidget3.mResolvedHorizontal = false;
                                    constraintWidget3.mResolvedVertical = false;
                                    metrics2 = LinearSystem.sMetrics;
                                    if (metrics2 == null) {
                                    }
                                }
                            }
                            z8 = false;
                            if (z7) {
                            }
                            dimensionBehaviour = this.mListDimensionBehaviors[0];
                            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                            if (dimensionBehaviour == dimensionBehaviour2) {
                            }
                            z9 = z8;
                            z10 = false;
                            if (z10) {
                            }
                            z11 = !this.mCenter.isConnected();
                            boolean[] zArr22 = this.mIsInBarrier;
                            z12 = zArr22[0];
                            boolean z252 = zArr22[1];
                            if (this.mHorizontalResolution != 2) {
                                if (z) {
                                    dependencyNode2 = horizontalWidgetRun.start;
                                    if (dependencyNode2.resolved) {
                                        if (z) {
                                        }
                                    }
                                }
                                SolverVariable solverVariable132 = solverVariable;
                                ConstraintWidget constraintWidget82 = this.mParent;
                                if (constraintWidget82 == null) {
                                }
                                ConstraintWidget constraintWidget92 = this.mParent;
                                if (constraintWidget92 == null) {
                                }
                                boolean z292 = this.isTerminalWidget[0];
                                DimensionBehaviour[] dimensionBehaviourArr32 = this.mListDimensionBehaviors;
                                DimensionBehaviour dimensionBehaviour82 = dimensionBehaviourArr32[0];
                                ConstraintAnchor constraintAnchor22 = this.mLeft;
                                i11 = i7;
                                ConstraintAnchor constraintAnchor32 = this.mRight;
                                z13 = z7;
                                z17 = z3;
                                int i282 = this.mX;
                                boolean z302 = z9;
                                SolverVariable solverVariable142 = createObjectVariable9;
                                int i292 = this.mMinWidth;
                                int i302 = this.mMaxDimension[0];
                                float f22 = this.mHorizontalBiasPercent;
                                if (dimensionBehaviourArr32[1] != dimensionBehaviour6) {
                                }
                                solverVariable3 = createObjectVariable;
                                solverVariable4 = solverVariable2;
                                dimensionBehaviour3 = dimensionBehaviour6;
                                z14 = z2;
                                solverVariable5 = createObjectVariable5;
                                z16 = z21;
                                z15 = z23;
                                dimensionBehaviour4 = dimensionBehaviour2;
                                solverVariable = solverVariable132;
                                solverVariable6 = createObjectVariable3;
                                linearSystem3 = linearSystem;
                                applyConstraints(linearSystem3, true, z17, z14, z292, solverVariable142, createObjectVariable8, dimensionBehaviour82, z10, constraintAnchor22, constraintAnchor32, i282, i9, i292, i302, f22, z302, z31, z16, z15, z12, i11, i8, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z11);
                                if (z) {
                                }
                                solverVariable7 = solverVariable6;
                                solverVariable8 = solverVariable4;
                                solverVariable9 = solverVariable5;
                                i12 = 0;
                                r13 = 1;
                                i13 = 8;
                                i14 = 1;
                                if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                                }
                                constraintWidget3 = this;
                                solverVariable10 = solverVariable7;
                                solverVariable11 = solverVariable8;
                                if (z13) {
                                }
                                linearSystem2 = linearSystem;
                                if (constraintWidget3.mCenter.isConnected()) {
                                }
                                constraintWidget3.mResolvedHorizontal = false;
                                constraintWidget3.mResolvedVertical = false;
                                metrics2 = LinearSystem.sMetrics;
                                if (metrics2 == null) {
                                }
                            }
                            solverVariable3 = createObjectVariable;
                            z13 = z7;
                            solverVariable4 = solverVariable2;
                            dimensionBehaviour3 = dimensionBehaviour6;
                            z14 = z2;
                            dimensionBehaviour4 = dimensionBehaviour2;
                            z17 = z3;
                            solverVariable6 = createObjectVariable3;
                            solverVariable5 = createObjectVariable5;
                            z16 = z21;
                            z15 = z23;
                            i11 = i7;
                            if (z) {
                            }
                            solverVariable7 = solverVariable6;
                            solverVariable8 = solverVariable4;
                            solverVariable9 = solverVariable5;
                            i12 = 0;
                            r13 = 1;
                            i13 = 8;
                            i14 = 1;
                            if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                            }
                            constraintWidget3 = this;
                            solverVariable10 = solverVariable7;
                            solverVariable11 = solverVariable8;
                            if (z13) {
                            }
                            linearSystem2 = linearSystem;
                            if (constraintWidget3.mCenter.isConnected()) {
                            }
                            constraintWidget3.mResolvedHorizontal = false;
                            constraintWidget3.mResolvedVertical = false;
                            metrics2 = LinearSystem.sMetrics;
                            if (metrics2 == null) {
                            }
                        }
                    } else {
                        solverVariable = createObjectVariable2;
                        i16 = 3;
                    }
                    if (dimensionBehaviour5 == dimensionBehaviour6 && i7 == i16) {
                        this.mResolvedDimensionRatioSide = 0;
                        int i31 = (int) (i3 * f);
                        if (dimensionBehaviour7 != dimensionBehaviour6) {
                            i7 = 4;
                            solverVariable2 = createObjectVariable4;
                            i6 = i20;
                            i8 = i23;
                            i9 = i31;
                            z7 = false;
                        } else {
                            solverVariable2 = createObjectVariable4;
                            i6 = i20;
                            i8 = i23;
                            i9 = i31;
                            z7 = true;
                        }
                    } else {
                        if (dimensionBehaviour7 == dimensionBehaviour6 && i23 == i16) {
                            this.mResolvedDimensionRatioSide = 1;
                            if (i19 == -1) {
                                this.mResolvedDimensionRatio = 1.0f / f;
                            }
                            i6 = (int) (this.mResolvedDimensionRatio * i);
                            if (dimensionBehaviour5 != dimensionBehaviour6) {
                                solverVariable2 = createObjectVariable4;
                                i9 = i5;
                                z7 = false;
                                i8 = 4;
                            } else {
                                solverVariable2 = createObjectVariable4;
                                z7 = true;
                                i8 = i23;
                                i9 = i5;
                            }
                        }
                        solverVariable2 = createObjectVariable4;
                        i6 = i20;
                        z7 = true;
                        i8 = i23;
                        i9 = i5;
                    }
                    int[] iArr2 = this.mResolvedMatchConstraintDefault;
                    iArr2[0] = i7;
                    iArr2[1] = i8;
                    this.mResolvedHasRatio = z7;
                    if (z7) {
                    }
                    z8 = false;
                    if (z7) {
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                    }
                    z9 = z8;
                    z10 = false;
                    if (z10) {
                    }
                    z11 = !this.mCenter.isConnected();
                    boolean[] zArr222 = this.mIsInBarrier;
                    z12 = zArr222[0];
                    boolean z2522 = zArr222[1];
                    if (this.mHorizontalResolution != 2) {
                    }
                    solverVariable3 = createObjectVariable;
                    z13 = z7;
                    solverVariable4 = solverVariable2;
                    dimensionBehaviour3 = dimensionBehaviour6;
                    z14 = z2;
                    dimensionBehaviour4 = dimensionBehaviour2;
                    z17 = z3;
                    solverVariable6 = createObjectVariable3;
                    solverVariable5 = createObjectVariable5;
                    z16 = z21;
                    z15 = z23;
                    i11 = i7;
                    if (z) {
                    }
                    solverVariable7 = solverVariable6;
                    solverVariable8 = solverVariable4;
                    solverVariable9 = solverVariable5;
                    i12 = 0;
                    r13 = 1;
                    i13 = 8;
                    i14 = 1;
                    if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
                    }
                    constraintWidget3 = this;
                    solverVariable10 = solverVariable7;
                    solverVariable11 = solverVariable8;
                    if (z13) {
                    }
                    linearSystem2 = linearSystem;
                    if (constraintWidget3.mCenter.isConnected()) {
                    }
                    constraintWidget3.mResolvedHorizontal = false;
                    constraintWidget3.mResolvedVertical = false;
                    metrics2 = LinearSystem.sMetrics;
                    if (metrics2 == null) {
                    }
                }
            } else {
                i5 = i2;
            }
            solverVariable = createObjectVariable2;
            solverVariable2 = createObjectVariable4;
            i6 = i20;
            i7 = i21;
            i8 = i22;
            i9 = i5;
            z7 = false;
            int[] iArr22 = this.mResolvedMatchConstraintDefault;
            iArr22[0] = i7;
            iArr22[1] = i8;
            this.mResolvedHasRatio = z7;
            if (z7) {
            }
            z8 = false;
            if (z7) {
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
            }
            z9 = z8;
            z10 = false;
            if (z10) {
            }
            z11 = !this.mCenter.isConnected();
            boolean[] zArr2222 = this.mIsInBarrier;
            z12 = zArr2222[0];
            boolean z25222 = zArr2222[1];
            if (this.mHorizontalResolution != 2) {
            }
            solverVariable3 = createObjectVariable;
            z13 = z7;
            solverVariable4 = solverVariable2;
            dimensionBehaviour3 = dimensionBehaviour6;
            z14 = z2;
            dimensionBehaviour4 = dimensionBehaviour2;
            z17 = z3;
            solverVariable6 = createObjectVariable3;
            solverVariable5 = createObjectVariable5;
            z16 = z21;
            z15 = z23;
            i11 = i7;
            if (z) {
            }
            solverVariable7 = solverVariable6;
            solverVariable8 = solverVariable4;
            solverVariable9 = solverVariable5;
            i12 = 0;
            r13 = 1;
            i13 = 8;
            i14 = 1;
            if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
            }
            constraintWidget3 = this;
            solverVariable10 = solverVariable7;
            solverVariable11 = solverVariable8;
            if (z13) {
            }
            linearSystem2 = linearSystem;
            if (constraintWidget3.mCenter.isConnected()) {
            }
            constraintWidget3.mResolvedHorizontal = false;
            constraintWidget3.mResolvedVertical = false;
            metrics2 = LinearSystem.sMetrics;
            if (metrics2 == null) {
            }
        }
        z2 = false;
        z3 = false;
        if (this.mVisibility == 8) {
            zArr = this.mIsInBarrier;
            if (!zArr[0]) {
                return;
            }
        }
        z4 = this.mResolvedHorizontal;
        if (!z4) {
        }
        if (z4) {
        }
        if (this.mResolvedVertical) {
        }
        if (this.mResolvedHorizontal) {
            this.mResolvedHorizontal = false;
            this.mResolvedVertical = false;
            return;
        }
        metrics = LinearSystem.sMetrics;
        if (metrics != null) {
        }
        if (z) {
            dependencyNode3 = horizontalWidgetRun2.start;
            if (dependencyNode3.resolved) {
                if (metrics != null) {
                }
                linearSystem3.addEquality(createObjectVariable, dependencyNode3.value);
                linearSystem3.addEquality(createObjectVariable2, this.mHorizontalRun.end.value);
                linearSystem3.addEquality(createObjectVariable3, this.mVerticalRun.start.value);
                linearSystem3.addEquality(createObjectVariable4, this.mVerticalRun.end.value);
                linearSystem3.addEquality(createObjectVariable5, this.mVerticalRun.baseline.value);
                if (this.mParent != null) {
                }
                this.mResolvedHorizontal = false;
                this.mResolvedVertical = false;
                return;
            }
        }
        if (metrics != null) {
        }
        if (this.mParent == null) {
        }
        i = this.mWidth;
        i2 = this.mMinWidth;
        if (i >= i2) {
        }
        i3 = this.mHeight;
        i4 = this.mMinHeight;
        if (i3 >= i4) {
        }
        DimensionBehaviour[] dimensionBehaviourArr4 = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour52 = dimensionBehaviourArr4[0];
        DimensionBehaviour dimensionBehaviour62 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (dimensionBehaviour52 == dimensionBehaviour62) {
        }
        DimensionBehaviour dimensionBehaviour72 = dimensionBehaviourArr4[1];
        boolean z212 = z5;
        if (dimensionBehaviour72 == dimensionBehaviour62) {
        }
        boolean z232 = z6;
        int i192 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i192;
        int i202 = i4;
        f = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f;
        int i212 = this.mMatchConstraintDefaultWidth;
        int i222 = this.mMatchConstraintDefaultHeight;
        if (f <= 0.0f) {
        }
        solverVariable = createObjectVariable2;
        solverVariable2 = createObjectVariable4;
        i6 = i202;
        i7 = i212;
        i8 = i222;
        i9 = i5;
        z7 = false;
        int[] iArr222 = this.mResolvedMatchConstraintDefault;
        iArr222[0] = i7;
        iArr222[1] = i8;
        this.mResolvedHasRatio = z7;
        if (z7) {
        }
        z8 = false;
        if (z7) {
        }
        dimensionBehaviour = this.mListDimensionBehaviors[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
        }
        z9 = z8;
        z10 = false;
        if (z10) {
        }
        z11 = !this.mCenter.isConnected();
        boolean[] zArr22222 = this.mIsInBarrier;
        z12 = zArr22222[0];
        boolean z252222 = zArr22222[1];
        if (this.mHorizontalResolution != 2) {
        }
        solverVariable3 = createObjectVariable;
        z13 = z7;
        solverVariable4 = solverVariable2;
        dimensionBehaviour3 = dimensionBehaviour62;
        z14 = z2;
        dimensionBehaviour4 = dimensionBehaviour2;
        z17 = z3;
        solverVariable6 = createObjectVariable3;
        solverVariable5 = createObjectVariable5;
        z16 = z212;
        z15 = z232;
        i11 = i7;
        if (z) {
        }
        solverVariable7 = solverVariable6;
        solverVariable8 = solverVariable4;
        solverVariable9 = solverVariable5;
        i12 = 0;
        r13 = 1;
        i13 = 8;
        i14 = 1;
        if ((this.mVerticalResolution == 2 ? i12 : i14) != 0) {
        }
        constraintWidget3 = this;
        solverVariable10 = solverVariable7;
        solverVariable11 = solverVariable8;
        if (z13) {
        }
        linearSystem2 = linearSystem;
        if (constraintWidget3.mCenter.isConnected()) {
        }
        constraintWidget3.mResolvedHorizontal = false;
        constraintWidget3.mResolvedVertical = false;
        metrics2 = LinearSystem.sMetrics;
        if (metrics2 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean addFirst() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    public void setupDimensionRatio(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.mResolvedDimensionRatioSide == -1) {
            if (z3 && !z4) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z3 && z4) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide == -1) {
                    this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                }
            }
        }
        if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (this.mResolvedDimensionRatioSide == -1) {
            int i = this.mMatchConstraintMinWidth;
            if (i > 0 && this.mMatchConstraintMinHeight == 0) {
                this.mResolvedDimensionRatioSide = 0;
            } else {
                if (i != 0 || this.mMatchConstraintMinHeight <= 0) {
                    return;
                }
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x04d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void applyConstraints(LinearSystem linearSystem, boolean z, boolean z2, boolean z3, boolean z4, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z5, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        int i9;
        boolean z15;
        int i10;
        int i11;
        SolverVariable solverVariable3;
        int i12;
        SolverVariable solverVariable4;
        boolean z16;
        boolean z17;
        int i13;
        int i14;
        SolverVariable createObjectVariable;
        SolverVariable createObjectVariable2;
        boolean z18;
        ConstraintAnchor constraintAnchor3;
        SolverVariable solverVariable5;
        SolverVariable solverVariable6;
        SolverVariable solverVariable7;
        SolverVariable solverVariable8;
        int i15;
        int i16;
        int i17;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        SolverVariable solverVariable9;
        SolverVariable solverVariable10;
        SolverVariable solverVariable11;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        boolean z23;
        int i18;
        int i19;
        boolean z24;
        int i20;
        int i21;
        ConstraintWidget constraintWidget4;
        int i22;
        boolean z25;
        int i23;
        int i24;
        boolean z26;
        int i25;
        boolean z27;
        ConstraintWidget constraintWidget5;
        int i26;
        ConstraintWidget constraintWidget6;
        LinearSystem linearSystem2 = linearSystem;
        SolverVariable createObjectVariable3 = linearSystem2.createObjectVariable(constraintAnchor);
        SolverVariable createObjectVariable4 = linearSystem2.createObjectVariable(constraintAnchor2);
        SolverVariable createObjectVariable5 = linearSystem2.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable createObjectVariable6 = linearSystem2.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            LinearSystem.getMetrics().nonresolvedWidgets++;
        }
        boolean isConnected = constraintAnchor.isConnected();
        boolean isConnected2 = constraintAnchor2.isConnected();
        boolean isConnected3 = this.mCenter.isConnected();
        int i27 = isConnected2 ? (isConnected ? 1 : 0) + 1 : isConnected ? 1 : 0;
        if (isConnected3) {
            i27++;
        }
        int i28 = z6 ? 3 : i5;
        int ordinal = dimensionBehaviour.ordinal();
        boolean z28 = (ordinal == 0 || ordinal == 1 || ordinal != 2 || i28 == 4) ? false : true;
        int i29 = this.mWidthOverride;
        if (i29 == -1 || !z) {
            i29 = i2;
            z12 = z28;
        } else {
            this.mWidthOverride = -1;
            z12 = false;
        }
        int i30 = this.mHeightOverride;
        if (i30 == -1 || z) {
            z13 = z12;
        } else {
            this.mHeightOverride = -1;
            i29 = i30;
            z13 = false;
        }
        int i31 = i29;
        if (this.mVisibility == 8) {
            z14 = false;
            i9 = 0;
        } else {
            z14 = z13;
            i9 = i31;
        }
        if (z11) {
            if (!isConnected && !isConnected2 && !isConnected3) {
                linearSystem2.addEquality(createObjectVariable3, i);
            } else if (isConnected && !isConnected2) {
                z15 = z14;
                i10 = 8;
                linearSystem2.addEquality(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), 8);
            }
            z15 = z14;
            i10 = 8;
        } else {
            z15 = z14;
            i10 = 8;
        }
        if (!z15) {
            if (z5) {
                linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, 0, 3);
                if (i3 > 0) {
                    linearSystem2.addGreaterThan(createObjectVariable4, createObjectVariable3, i3, 8);
                }
                if (i4 < Integer.MAX_VALUE) {
                    linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i4, 8);
                }
            } else {
                linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i9, i10);
            }
            i14 = i8;
            solverVariable3 = createObjectVariable4;
            i12 = i27;
            solverVariable4 = createObjectVariable6;
            z16 = z15;
            z17 = z4;
            i13 = i7;
        } else if (i27 == 2 || z6 || !(i28 == 1 || i28 == 0)) {
            int i32 = i7 == -2 ? i9 : i7;
            int i33 = i8 == -2 ? i9 : i8;
            if (i9 > 0 && i28 != 1) {
                i9 = 0;
            }
            if (i32 > 0) {
                linearSystem2.addGreaterThan(createObjectVariable4, createObjectVariable3, i32, 8);
                i9 = Math.max(i9, i32);
            }
            if (i33 > 0) {
                if (!z2 || i28 != 1) {
                    linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i33, 8);
                }
                i9 = Math.min(i9, i33);
            }
            if (i28 == 1) {
                if (z2) {
                    linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i9, 8);
                } else if (z8) {
                    linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i9, 5);
                    linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i9, 8);
                } else {
                    linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, i9, 5);
                    linearSystem2.addLowerThan(createObjectVariable4, createObjectVariable3, i9, 8);
                }
                solverVariable3 = createObjectVariable4;
                solverVariable4 = createObjectVariable6;
                z16 = z15;
                z17 = z4;
                i13 = i32;
                i14 = i33;
                i12 = i27;
            } else {
                if (i28 == 2) {
                    ConstraintAnchor.Type type = constraintAnchor.getType();
                    ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
                    if (type == type2 || constraintAnchor.getType() == ConstraintAnchor.Type.BOTTOM) {
                        createObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(type2));
                        createObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        createObjectVariable = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                        createObjectVariable2 = linearSystem2.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                    }
                    SolverVariable solverVariable12 = createObjectVariable2;
                    solverVariable3 = createObjectVariable4;
                    i11 = i33;
                    i12 = i27;
                    solverVariable4 = createObjectVariable6;
                    linearSystem2.addConstraint(linearSystem2.createRow().createRowDimensionRatio(solverVariable3, createObjectVariable3, solverVariable12, createObjectVariable, f2));
                    if (z2) {
                        z15 = false;
                    }
                    z17 = z4;
                    z16 = z15;
                } else {
                    i11 = i33;
                    solverVariable3 = createObjectVariable4;
                    i12 = i27;
                    solverVariable4 = createObjectVariable6;
                    z16 = z15;
                    z17 = true;
                }
                i13 = i32;
                i14 = i11;
            }
        } else {
            int max = Math.max(i7, i9);
            if (i8 > 0) {
                max = Math.min(i8, max);
            }
            linearSystem2.addEquality(createObjectVariable4, createObjectVariable3, max, 8);
            i13 = i7;
            i14 = i8;
            solverVariable3 = createObjectVariable4;
            i12 = i27;
            solverVariable4 = createObjectVariable6;
            z16 = false;
            z17 = z4;
        }
        if (!z11 || z8) {
            if (i12 < 2 && z2 && z17) {
                linearSystem2.addGreaterThan(createObjectVariable3, solverVariable, 0, 8);
                boolean z29 = z || this.mBaseline.mTarget == null;
                if (z || (constraintAnchor3 = this.mBaseline.mTarget) == null) {
                    z18 = z29;
                } else {
                    ConstraintWidget constraintWidget7 = constraintAnchor3.mOwner;
                    if (constraintWidget7.mDimensionRatio != 0.0f) {
                        DimensionBehaviour[] dimensionBehaviourArr = constraintWidget7.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[1] == dimensionBehaviour3) {
                            z18 = true;
                        }
                    }
                    z18 = false;
                }
                if (z18) {
                    linearSystem2.addGreaterThan(solverVariable2, solverVariable3, 0, 8);
                    return;
                }
                return;
            }
            return;
        }
        if (isConnected || isConnected2 || isConnected3) {
            if (isConnected && !isConnected2) {
                SolverVariable solverVariable13 = solverVariable4;
                i26 = (z2 && (constraintAnchor.mTarget.mOwner instanceof Barrier)) ? 8 : 5;
                solverVariable10 = solverVariable13;
                z23 = z2;
                if (z23) {
                }
            } else if (!isConnected && isConnected2) {
                linearSystem2.addEquality(solverVariable3, solverVariable4, -constraintAnchor2.getMargin(), 8);
                if (z2) {
                    if (this.mOptimizeWrapO && createObjectVariable3.isFinalValue && (constraintWidget5 = this.mParent) != null) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget5;
                        if (z) {
                            constraintWidgetContainer.addHorizontalWrapMinVariable(constraintAnchor);
                        } else {
                            constraintWidgetContainer.addVerticalWrapMinVariable(constraintAnchor);
                        }
                    } else {
                        i20 = 5;
                        linearSystem2.addGreaterThan(createObjectVariable3, solverVariable, 0, 5);
                        solverVariable10 = solverVariable4;
                        z23 = z2;
                        i26 = i20;
                        if (z23) {
                        }
                    }
                }
            } else if (isConnected && isConnected2) {
                ConstraintWidget constraintWidget8 = constraintAnchor.mTarget.mOwner;
                ConstraintWidget constraintWidget9 = constraintAnchor2.mTarget.mOwner;
                ConstraintWidget parent = getParent();
                int i34 = 6;
                if (z16) {
                    if (i28 == 0) {
                        if (i14 != 0 || i13 != 0) {
                            z26 = false;
                            i25 = 5;
                            i16 = 5;
                            z27 = true;
                            z20 = true;
                        } else if (createObjectVariable5.isFinalValue && solverVariable4.isFinalValue) {
                            linearSystem2.addEquality(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), 8);
                            linearSystem2.addEquality(solverVariable3, solverVariable4, -constraintAnchor2.getMargin(), 8);
                            return;
                        } else {
                            z27 = false;
                            z20 = false;
                            i25 = 8;
                            i16 = 8;
                            z26 = true;
                        }
                        if ((constraintWidget8 instanceof Barrier) || (constraintWidget9 instanceof Barrier)) {
                            solverVariable5 = createObjectVariable3;
                            solverVariable6 = solverVariable4;
                            z21 = z26;
                            i16 = 4;
                        } else {
                            solverVariable5 = createObjectVariable3;
                            solverVariable6 = solverVariable4;
                            z21 = z26;
                        }
                        solverVariable8 = solverVariable2;
                        z19 = z27;
                        i17 = i25;
                        solverVariable7 = createObjectVariable5;
                        i15 = 6;
                    } else {
                        if (i28 == 2) {
                            if ((constraintWidget8 instanceof Barrier) || (constraintWidget9 instanceof Barrier)) {
                                solverVariable5 = createObjectVariable3;
                                solverVariable6 = solverVariable4;
                                solverVariable7 = createObjectVariable5;
                                i15 = 6;
                                i16 = 4;
                            } else {
                                solverVariable5 = createObjectVariable3;
                                solverVariable6 = solverVariable4;
                                solverVariable7 = createObjectVariable5;
                                i15 = 6;
                                i16 = 5;
                            }
                            i17 = 5;
                        } else if (i28 == 1) {
                            solverVariable5 = createObjectVariable3;
                            solverVariable6 = solverVariable4;
                            solverVariable7 = createObjectVariable5;
                            i15 = 6;
                            i16 = 4;
                            i17 = 8;
                        } else if (i28 == 3) {
                            if (this.mResolvedDimensionRatioSide == -1) {
                                if (z9) {
                                    linearSystem2 = linearSystem;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = solverVariable4;
                                    solverVariable7 = createObjectVariable5;
                                    i15 = z2 ? 5 : 4;
                                } else {
                                    linearSystem2 = linearSystem;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = solverVariable4;
                                    solverVariable7 = createObjectVariable5;
                                    i15 = 8;
                                }
                                i16 = 5;
                                i17 = 8;
                            } else {
                                if (z6) {
                                    if (i6 == 2 || i6 == 1) {
                                        i23 = 5;
                                        i24 = 4;
                                    } else {
                                        i23 = 8;
                                        i24 = 5;
                                    }
                                    i17 = i23;
                                    i16 = i24;
                                    solverVariable5 = createObjectVariable3;
                                    solverVariable6 = solverVariable4;
                                    solverVariable7 = createObjectVariable5;
                                    i15 = 6;
                                } else {
                                    if (i14 > 0) {
                                        linearSystem2 = linearSystem;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = solverVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 6;
                                        i16 = 5;
                                    } else if (i14 != 0 || i13 != 0) {
                                        linearSystem2 = linearSystem;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = solverVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 6;
                                        i16 = 4;
                                    } else if (z9) {
                                        i17 = (constraintWidget8 == parent || constraintWidget9 == parent) ? 5 : 4;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = solverVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 6;
                                        i16 = 4;
                                    } else {
                                        linearSystem2 = linearSystem;
                                        solverVariable5 = createObjectVariable3;
                                        solverVariable6 = solverVariable4;
                                        solverVariable7 = createObjectVariable5;
                                        i15 = 6;
                                        i16 = 8;
                                    }
                                    i17 = 5;
                                }
                                z19 = true;
                                z20 = true;
                                z21 = true;
                                linearSystem2 = linearSystem;
                                solverVariable8 = solverVariable2;
                            }
                            z19 = true;
                            z20 = true;
                            z21 = true;
                            solverVariable8 = solverVariable2;
                        } else {
                            linearSystem2 = linearSystem;
                            solverVariable5 = createObjectVariable3;
                            solverVariable6 = solverVariable4;
                            solverVariable7 = createObjectVariable5;
                            i15 = 6;
                            i16 = 4;
                            i17 = 5;
                            z19 = false;
                            z20 = false;
                            z21 = false;
                            solverVariable8 = solverVariable2;
                        }
                        z19 = true;
                        z20 = true;
                        z21 = false;
                        solverVariable8 = solverVariable2;
                    }
                } else {
                    if (createObjectVariable5.isFinalValue && solverVariable4.isFinalValue) {
                        SolverVariable solverVariable14 = solverVariable4;
                        linearSystem.addCentering(createObjectVariable3, createObjectVariable5, constraintAnchor.getMargin(), f, solverVariable14, solverVariable3, constraintAnchor2.getMargin(), 8);
                        if (z2 && z17) {
                            int margin = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                            if (solverVariable14 != solverVariable2) {
                                linearSystem.addGreaterThan(solverVariable2, solverVariable3, margin, 5);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    linearSystem2 = linearSystem;
                    solverVariable5 = createObjectVariable3;
                    solverVariable6 = solverVariable4;
                    solverVariable7 = createObjectVariable5;
                    solverVariable8 = solverVariable2;
                    i15 = 6;
                    i16 = 4;
                    i17 = 5;
                    z19 = true;
                    z20 = true;
                    z21 = false;
                }
                if (z20 && solverVariable7 == solverVariable6 && constraintWidget8 != parent) {
                    z20 = false;
                    z22 = false;
                } else {
                    z22 = true;
                }
                if (z19) {
                    if (z16 || z7 || z9 || solverVariable7 != solverVariable || solverVariable6 != solverVariable8) {
                        constraintWidget4 = parent;
                        i22 = i15;
                        z25 = z2;
                    } else {
                        constraintWidget4 = parent;
                        i22 = 8;
                        z25 = false;
                        i17 = 8;
                        z22 = false;
                    }
                    solverVariable11 = solverVariable;
                    constraintWidget = constraintWidget8;
                    z2 = z25;
                    constraintWidget3 = constraintWidget4;
                    constraintWidget2 = constraintWidget9;
                    SolverVariable solverVariable15 = solverVariable3;
                    linearSystem2.addCentering(solverVariable5, solverVariable7, constraintAnchor.getMargin(), f, solverVariable6, solverVariable15, constraintAnchor2.getMargin(), i22);
                    SolverVariable solverVariable16 = solverVariable6;
                    solverVariable9 = solverVariable5;
                    solverVariable10 = solverVariable16;
                    solverVariable3 = solverVariable15;
                } else {
                    SolverVariable solverVariable17 = solverVariable6;
                    solverVariable9 = solverVariable5;
                    solverVariable10 = solverVariable17;
                    solverVariable11 = solverVariable;
                    constraintWidget = constraintWidget8;
                    constraintWidget2 = constraintWidget9;
                    constraintWidget3 = parent;
                }
                z23 = z2;
                if (this.mVisibility != 8 || constraintAnchor2.hasDependents()) {
                    if (z20) {
                        int i35 = (!z23 || solverVariable7 == solverVariable10 || z16 || !((constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier))) ? i17 : 6;
                        linearSystem2.addGreaterThan(solverVariable9, solverVariable7, constraintAnchor.getMargin(), i35);
                        linearSystem2.addLowerThan(solverVariable3, solverVariable10, -constraintAnchor2.getMargin(), i35);
                        i17 = i35;
                    }
                    if (!z23 || !z10 || (constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier) || constraintWidget2 == constraintWidget3) {
                        i18 = i16;
                        i19 = i17;
                        z24 = z22;
                    } else {
                        i18 = 6;
                        i19 = 6;
                        z24 = true;
                    }
                    if (z24) {
                        if (z21 && (!z9 || z3)) {
                            if (constraintWidget != constraintWidget3 && constraintWidget2 != constraintWidget3) {
                                i34 = i18;
                            }
                            if ((constraintWidget instanceof Guideline) || (constraintWidget2 instanceof Guideline)) {
                                i34 = 5;
                            }
                            if ((constraintWidget instanceof Barrier) || (constraintWidget2 instanceof Barrier)) {
                                i34 = 5;
                            }
                            i18 = Math.max(z9 ? 5 : i34, i18);
                        }
                        if (z23) {
                            i18 = Math.min(i19, i18);
                            if (z6 && !z9 && (constraintWidget == constraintWidget3 || constraintWidget2 == constraintWidget3)) {
                                i21 = 4;
                                linearSystem2.addEquality(solverVariable9, solverVariable7, constraintAnchor.getMargin(), i21);
                                linearSystem2.addEquality(solverVariable3, solverVariable10, -constraintAnchor2.getMargin(), i21);
                            }
                        }
                        i21 = i18;
                        linearSystem2.addEquality(solverVariable9, solverVariable7, constraintAnchor.getMargin(), i21);
                        linearSystem2.addEquality(solverVariable3, solverVariable10, -constraintAnchor2.getMargin(), i21);
                    }
                    if (z23) {
                        int margin2 = solverVariable11 == solverVariable7 ? constraintAnchor.getMargin() : 0;
                        if (solverVariable7 != solverVariable11) {
                            linearSystem2.addGreaterThan(solverVariable9, solverVariable11, margin2, 5);
                        }
                    }
                    if (z23 && z16 && i3 == 0 && i13 == 0) {
                        if (z16 && i28 == 3) {
                            linearSystem2.addGreaterThan(solverVariable3, solverVariable9, 0, 8);
                        } else {
                            i20 = 5;
                            linearSystem2.addGreaterThan(solverVariable3, solverVariable9, 0, 5);
                            i26 = i20;
                            if (z23 && z17) {
                                int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                if (solverVariable10 != solverVariable2) {
                                    if (this.mOptimizeWrapO && solverVariable3.isFinalValue && (constraintWidget6 = this.mParent) != null) {
                                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget6;
                                        if (z) {
                                            constraintWidgetContainer2.addHorizontalWrapMaxVariable(constraintAnchor2);
                                            return;
                                        } else {
                                            constraintWidgetContainer2.addVerticalWrapMaxVariable(constraintAnchor2);
                                            return;
                                        }
                                    }
                                    linearSystem2.addGreaterThan(solverVariable2, solverVariable3, margin3, i26);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    i20 = 5;
                    i26 = i20;
                    if (z23) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
        }
        solverVariable10 = solverVariable4;
        i20 = 5;
        z23 = z2;
        i26 = i20;
        if (z23) {
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = linearSystem.getObjectVariableValue(this.mBottom);
        if (z && (horizontalWidgetRun = this.mHorizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z && (verticalWidgetRun = this.mVerticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        int[] iArr3 = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr3, iArr3.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.mHasBaseline = constraintWidget.mHasBaseline;
        this.mInPlaceholder = constraintWidget.mInPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        this.mParent = this.mParent == null ? null : hashMap.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.mX = constraintWidget.mX;
        this.mY = constraintWidget.mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mAnimated = constraintWidget.mAnimated;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.mNextChainWidget;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.mNextChainWidget;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget2 == null ? null : hashMap.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.mVerticalNextWidget;
        this.mVerticalNextWidget = constraintWidget3 != null ? hashMap.get(constraintWidget3) : null;
    }

    public void updateFromRuns(boolean z, boolean z2) {
        int i;
        int i2;
        boolean isResolved = z & this.mHorizontalRun.isResolved();
        boolean isResolved2 = z2 & this.mVerticalRun.isResolved();
        HorizontalWidgetRun horizontalWidgetRun = this.mHorizontalRun;
        int i3 = horizontalWidgetRun.start.value;
        VerticalWidgetRun verticalWidgetRun = this.mVerticalRun;
        int i4 = verticalWidgetRun.start.value;
        int i5 = horizontalWidgetRun.end.value;
        int i6 = verticalWidgetRun.end.value;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (isResolved) {
            this.mX = i3;
        }
        if (isResolved2) {
            this.mY = i4;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (isResolved) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED && i8 < (i2 = this.mWidth)) {
                i8 = i2;
            }
            this.mWidth = i8;
            int i10 = this.mMinWidth;
            if (i8 < i10) {
                this.mWidth = i10;
            }
        }
        if (isResolved2) {
            if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED && i9 < (i = this.mHeight)) {
                i9 = i;
            }
            this.mHeight = i9;
            int i11 = this.mMinHeight;
            if (i9 < i11) {
                this.mHeight = i11;
            }
        }
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.checkMatchParent(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
        }
        if (i == 0) {
            HashSet<ConstraintAnchor> dependents = this.mLeft.getDependents();
            if (dependents != null) {
                Iterator<ConstraintAnchor> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
            }
            HashSet<ConstraintAnchor> dependents2 = this.mRight.getDependents();
            if (dependents2 != null) {
                Iterator<ConstraintAnchor> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> dependents3 = this.mTop.getDependents();
        if (dependents3 != null) {
            Iterator<ConstraintAnchor> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> dependents4 = this.mBottom.getDependents();
        if (dependents4 != null) {
            Iterator<ConstraintAnchor> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet<ConstraintAnchor> dependents5 = this.mBaseline.getDependents();
        if (dependents5 != null) {
            Iterator<ConstraintAnchor> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
    }

    public void getSceneString(StringBuilder sb) {
        sb.append("  " + this.stringId + ":{\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("    actualWidth:");
        sb2.append(this.mWidth);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.mHeight);
        sb.append("\n");
        sb.append("    actualLeft:" + this.mX);
        sb.append("\n");
        sb.append("    actualTop:" + this.mY);
        sb.append("\n");
        getSceneString(sb, "left", this.mLeft);
        getSceneString(sb, "top", this.mTop);
        getSceneString(sb, "right", this.mRight);
        getSceneString(sb, "bottom", this.mBottom);
        getSceneString(sb, "baseline", this.mBaseline);
        getSceneString(sb, "centerX", this.mCenterX);
        getSceneString(sb, "centerY", this.mCenterY);
        getSceneString(sb, "    width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mListDimensionBehaviors[0], this.mWeight[0]);
        getSceneString(sb, "    height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mListDimensionBehaviors[1], this.mWeight[1]);
        serializeDimensionRatio(sb, "    dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb, "    horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "    verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "    horizontalChainStyle", this.mHorizontalChainStyle, 0);
        serializeAttribute(sb, "    verticalChainStyle", this.mVerticalChainStyle, 0);
        sb.append("  }");
    }

    private void getSceneString(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, DimensionBehaviour dimensionBehaviour, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "      behavior", dimensionBehaviour.toString(), DimensionBehaviour.FIXED.toString());
        serializeAttribute(sb, "      size", i, 0);
        serializeAttribute(sb, "      min", i2, 0);
        serializeAttribute(sb, "      max", i3, Integer.MAX_VALUE);
        serializeAttribute(sb, "      matchMin", i5, 0);
        serializeAttribute(sb, "      matchDef", i6, 0);
        serializeAttribute(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    private void getSceneString(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("'");
        if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE || constraintAnchor.mMargin != 0) {
            sb.append(",");
            sb.append(constraintAnchor.mMargin);
            if (constraintAnchor.mGoneMargin != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(constraintAnchor.mGoneMargin);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }
}
