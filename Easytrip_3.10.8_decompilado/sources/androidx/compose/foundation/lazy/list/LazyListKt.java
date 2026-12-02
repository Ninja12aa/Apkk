package androidx.compose.foundation.lazy.list;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.AndroidOverScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.OverScrollController;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemsProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureResult;
import androidx.compose.foundation.lazy.layout.LazyLayoutPlaceable;
import androidx.compose.foundation.lazy.layout.LazyLayoutPlaceablesProvider;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchPolicy;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchPolicyKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutState;
import androidx.compose.foundation.lazy.layout.LazyLayoutStateKt;
import androidx.compose.foundation.lazy.layout.LazyMeasurePolicy;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.Ref;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.internal.ServerProtocol;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: LazyList.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0086\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0017\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00010\u0016¢\u0006\u0002\b\u0018H\u0001¢\u0006\u0002\u0010\u0019\u001a=\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010%\u001a\u0089\u0001\u0010&\u001a\u00020'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010.\u001a\u00020/H\u0003¢\u0006\u0002\u00100\u001a/\u00101\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020-0,2\u0006\u00102\u001a\u0002032\u0006\u0010\u001f\u001a\u00020 H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b4\u00105\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00066"}, d2 = {"LazyList", "", "modifier", "Landroidx/compose/ui/Modifier;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "isVertical", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;III)V", "refreshOverScrollInfo", "overScrollController", "Landroidx/compose/foundation/gestures/OverScrollController;", "result", "Landroidx/compose/foundation/lazy/list/LazyListMeasureResult;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "totalHorizontalPadding", "", "totalVerticalPadding", "refreshOverScrollInfo-L1NQ6kE", "(Landroidx/compose/foundation/gestures/OverScrollController;Landroidx/compose/foundation/lazy/list/LazyListMeasureResult;JII)V", "rememberLazyListMeasurePolicy", "Landroidx/compose/foundation/lazy/layout/LazyMeasurePolicy;", "stateOfItemsProvider", "Landroidx/compose/runtime/State;", "Landroidx/compose/foundation/lazy/list/LazyListItemsProvider;", "itemScope", "Landroidx/compose/ui/node/Ref;", "Landroidx/compose/foundation/lazy/list/LazyItemScopeImpl;", "placementAnimator", "Landroidx/compose/foundation/lazy/list/LazyListItemPlacementAnimator;", "(Landroidx/compose/runtime/State;Landroidx/compose/ui/node/Ref;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/gestures/OverScrollController;Landroidx/compose/foundation/layout/PaddingValues;ZZLandroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/lazy/list/LazyListItemPlacementAnimator;Landroidx/compose/runtime/Composer;III)Landroidx/compose/foundation/lazy/layout/LazyMeasurePolicy;", "update", "density", "Landroidx/compose/ui/unit/Density;", "update-3p2s80s", "(Landroidx/compose/ui/node/Ref;Landroidx/compose/ui/unit/Density;J)V", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyListKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyList(final Modifier modifier, final LazyListState state, final PaddingValues contentPadding, final boolean z, final boolean z2, final FlingBehavior flingBehavior, Alignment.Horizontal horizontal, Arrangement.Vertical vertical, Alignment.Vertical vertical2, Arrangement.Horizontal horizontal2, final Function1<? super LazyListScope, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Alignment.Horizontal horizontal3;
        int i7;
        Arrangement.Vertical vertical3;
        int i8;
        int i9;
        int i10;
        Object rememberedValue;
        Object rememberedValue2;
        boolean changed;
        Object rememberedValue3;
        LazyListItemsProvider value;
        boolean z3;
        Object consume;
        Composer composer2;
        Modifier scrollable;
        boolean changed2;
        Object rememberedValue4;
        final Alignment.Horizontal horizontal4;
        final Arrangement.Vertical vertical4;
        final Alignment.Vertical vertical5;
        final Arrangement.Horizontal horizontal5;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
        Intrinsics.checkNotNullParameter(flingBehavior, "flingBehavior");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1557877152);
        ComposerKt.sourceInformation(startRestartGroup, "C(LazyList)P(6,8,1,7,5,2,3,10,9,4)77@3634L30,79@3710L18,81@3761L55,83@3834L24,84@3887L92,89@4053L339,104@4421L34,*105@4477L25,143@6188L30,112@4709L1515:LazyList.kt#77c2e6");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 14) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= startRestartGroup.changed(state) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 896) == 0) {
            i4 |= startRestartGroup.changed(contentPadding) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
        } else if ((i & 7168) == 0) {
            i4 |= startRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= CpioConstants.C_ISBLK;
        } else if ((i & 57344) == 0) {
            i4 |= startRestartGroup.changed(z2) ? 16384 : 8192;
        }
        if ((i3 & 32) == 0) {
            if ((i & Opcodes.ASM7) == 0) {
                i5 = startRestartGroup.changed(flingBehavior) ? 131072 : 65536;
            }
            i6 = i3 & 64;
            if (i6 == 0) {
                i4 |= 1572864;
                horizontal3 = horizontal;
            } else {
                horizontal3 = horizontal;
                if ((i & 3670016) == 0) {
                    i4 |= startRestartGroup.changed(horizontal3) ? 1048576 : 524288;
                }
            }
            i7 = i3 & 128;
            if (i7 == 0) {
                i4 |= 12582912;
                vertical3 = vertical;
            } else {
                vertical3 = vertical;
                if ((i & 29360128) == 0) {
                    i4 |= startRestartGroup.changed(vertical3) ? 8388608 : 4194304;
                }
            }
            i8 = i3 & 256;
            if (i8 == 0) {
                i4 |= 100663296;
            } else if ((i & 234881024) == 0) {
                i4 |= startRestartGroup.changed(vertical2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
            }
            i9 = i3 & 512;
            if (i9 == 0) {
                i4 |= LZMA2Options.DICT_SIZE_MAX;
            } else if ((i & 1879048192) == 0) {
                i4 |= startRestartGroup.changed(horizontal2) ? 536870912 : 268435456;
            }
            if ((i3 & 1024) == 0) {
                i10 = i2 | 6;
            } else if ((i2 & 14) == 0) {
                i10 = i2 | (startRestartGroup.changed(content) ? 4 : 2);
            } else {
                i10 = i2;
            }
            if (((i4 & 1533916891) ^ 306783378) == 0 || ((i10 & 11) ^ 2) != 0 || !startRestartGroup.getSkipping()) {
                Alignment.Horizontal horizontal6 = i6 == 0 ? null : horizontal3;
                Arrangement.Vertical vertical6 = i7 == 0 ? null : vertical3;
                Alignment.Vertical vertical7 = i8 == 0 ? null : vertical2;
                Arrangement.Horizontal horizontal7 = i9 == 0 ? null : horizontal2;
                OverScrollController rememberOverScrollController = AndroidOverScrollKt.rememberOverScrollController(startRestartGroup, 0);
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Ref();
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                startRestartGroup.endReplaceableGroup();
                Ref ref = (Ref) rememberedValue;
                final State<LazyListItemsProvider> rememberStateOfItemsProvider = LazyListItemsProviderImplKt.rememberStateOfItemsProvider(state, content, ref, startRestartGroup, ((i10 << 3) & 112) | ((i4 >> 3) & 14) | (Ref.$stable << 6));
                startRestartGroup.startReplaceableGroup(-723524056);
                ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup));
                    startRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                    rememberedValue2 = compositionScopedCoroutineScopeCanceller;
                }
                startRestartGroup.endReplaceableGroup();
                CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).getCoroutineScope();
                startRestartGroup.endReplaceableGroup();
                Boolean valueOf = Boolean.valueOf(z2);
                startRestartGroup.startReplaceableGroup(-3686552);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
                changed = startRestartGroup.changed(valueOf) | startRestartGroup.changed(state);
                rememberedValue3 = startRestartGroup.rememberedValue();
                if (!changed || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = new LazyListItemPlacementAnimator(coroutineScope, z2);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                startRestartGroup.endReplaceableGroup();
                LazyListItemPlacementAnimator lazyListItemPlacementAnimator = (LazyListItemPlacementAnimator) rememberedValue3;
                state.setPlacementAnimator$foundation_release(lazyListItemPlacementAnimator);
                int i11 = i4 << 3;
                int i12 = i4 << 6;
                LazyMeasurePolicy rememberLazyListMeasurePolicy = rememberLazyListMeasurePolicy(rememberStateOfItemsProvider, ref, state, rememberOverScrollController, contentPadding, z, z2, horizontal6, vertical7, horizontal7, vertical6, lazyListItemPlacementAnimator, startRestartGroup, (i11 & 896) | (Ref.$stable << 3) | (i12 & 57344) | (i12 & Opcodes.ASM7) | (i12 & 3670016) | (i11 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), ((i4 >> 21) & 14) | 64, 0);
                state.setPrefetchPolicy$foundation_release(LazyLayoutPrefetchPolicyKt.rememberLazyLayoutPrefetchPolicy(startRestartGroup, 0));
                LazyLayoutState rememberLazyLayoutState = LazyLayoutStateKt.rememberLazyLayoutState(startRestartGroup, 0);
                state.setInnerState$foundation_release(rememberLazyLayoutState);
                Unit unit = Unit.INSTANCE;
                value = rememberStateOfItemsProvider.getValue();
                if (value.getItemsCount() > 0) {
                    state.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(value);
                }
                Modifier clipScrollableContainer = ScrollKt.clipScrollableContainer(LazySemanticsKt.lazyListSemantics(modifier, rememberStateOfItemsProvider, state, coroutineScope, z2, z), z2);
                Orientation orientation = !z2 ? Orientation.Vertical : Orientation.Horizontal;
                startRestartGroup.startReplaceableGroup(1557879940);
                ComposerKt.sourceInformation(startRestartGroup, "*129@5610L7");
                z3 = !z;
                ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                consume = startRestartGroup.consume(localLayoutDirection);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (consume == LayoutDirection.Rtl && !z2) {
                    z3 = z;
                }
                startRestartGroup.endReplaceableGroup();
                composer2 = startRestartGroup;
                scrollable = ScrollableKt.scrollable(clipScrollableContainer, state, orientation, rememberOverScrollController, (r17 & 8) != 0, (r17 & 16) != 0 ? false : z3, (r17 & 32) != 0 ? null : flingBehavior, (r17 & 64) != 0 ? null : state.getInternalInteractionSource());
                LazyLayoutPrefetchPolicy prefetchPolicy = state.getPrefetchPolicy();
                composer2.startReplaceableGroup(-3686930);
                ComposerKt.sourceInformation(composer2, "C(remember)P(1):Composables.kt#9igjgp");
                changed2 = composer2.changed(rememberStateOfItemsProvider);
                rememberedValue4 = composer2.rememberedValue();
                if (!changed2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = (Function0) new Function0<LazyLayoutItemsProvider>() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$LazyList$2$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        public final LazyLayoutItemsProvider invoke() {
                            return rememberStateOfItemsProvider.getValue();
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue4);
                }
                composer2.endReplaceableGroup();
                LazyLayoutKt.LazyLayout((Function0) rememberedValue4, scrollable, rememberLazyLayoutState, prefetchPolicy, rememberLazyListMeasurePolicy, composer2, 0, 0);
                horizontal4 = horizontal6;
                vertical4 = vertical6;
                vertical5 = vertical7;
                horizontal5 = horizontal7;
            } else {
                startRestartGroup.skipToGroupEnd();
                vertical5 = vertical2;
                horizontal5 = horizontal2;
                horizontal4 = horizontal3;
                vertical4 = vertical3;
                composer2 = startRestartGroup;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
                return;
            }
            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$LazyList$3
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    invoke(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer3, int i13) {
                    LazyListKt.LazyList(Modifier.this, state, contentPadding, z, z2, flingBehavior, horizontal4, vertical4, vertical5, horizontal5, content, composer3, i | 1, i2, i3);
                }
            });
            return;
        }
        i5 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        i4 |= i5;
        i6 = i3 & 64;
        if (i6 == 0) {
        }
        i7 = i3 & 128;
        if (i7 == 0) {
        }
        i8 = i3 & 256;
        if (i8 == 0) {
        }
        i9 = i3 & 512;
        if (i9 == 0) {
        }
        if ((i3 & 1024) == 0) {
        }
        if (((i4 & 1533916891) ^ 306783378) == 0) {
        }
        if (i6 == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 == 0) {
        }
        OverScrollController rememberOverScrollController2 = AndroidOverScrollKt.rememberOverScrollController(startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        Ref ref2 = (Ref) rememberedValue;
        final State<? extends LazyListItemsProvider> rememberStateOfItemsProvider2 = LazyListItemsProviderImplKt.rememberStateOfItemsProvider(state, content, ref2, startRestartGroup, ((i10 << 3) & 112) | ((i4 >> 3) & 14) | (Ref.$stable << 6));
        startRestartGroup.startReplaceableGroup(-723524056);
        ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue2 = startRestartGroup.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue2).getCoroutineScope();
        startRestartGroup.endReplaceableGroup();
        Boolean valueOf2 = Boolean.valueOf(z2);
        startRestartGroup.startReplaceableGroup(-3686552);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(valueOf2) | startRestartGroup.changed(state);
        rememberedValue3 = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue3 = new LazyListItemPlacementAnimator(coroutineScope2, z2);
        startRestartGroup.updateRememberedValue(rememberedValue3);
        startRestartGroup.endReplaceableGroup();
        LazyListItemPlacementAnimator lazyListItemPlacementAnimator2 = (LazyListItemPlacementAnimator) rememberedValue3;
        state.setPlacementAnimator$foundation_release(lazyListItemPlacementAnimator2);
        int i112 = i4 << 3;
        int i122 = i4 << 6;
        LazyMeasurePolicy rememberLazyListMeasurePolicy2 = rememberLazyListMeasurePolicy(rememberStateOfItemsProvider2, ref2, state, rememberOverScrollController2, contentPadding, z, z2, horizontal6, vertical7, horizontal7, vertical6, lazyListItemPlacementAnimator2, startRestartGroup, (i112 & 896) | (Ref.$stable << 3) | (i122 & 57344) | (i122 & Opcodes.ASM7) | (i122 & 3670016) | (i112 & 29360128) | (i4 & 234881024) | (i4 & 1879048192), ((i4 >> 21) & 14) | 64, 0);
        state.setPrefetchPolicy$foundation_release(LazyLayoutPrefetchPolicyKt.rememberLazyLayoutPrefetchPolicy(startRestartGroup, 0));
        LazyLayoutState rememberLazyLayoutState2 = LazyLayoutStateKt.rememberLazyLayoutState(startRestartGroup, 0);
        state.setInnerState$foundation_release(rememberLazyLayoutState2);
        Unit unit2 = Unit.INSTANCE;
        value = rememberStateOfItemsProvider2.getValue();
        if (value.getItemsCount() > 0) {
        }
        Modifier clipScrollableContainer2 = ScrollKt.clipScrollableContainer(LazySemanticsKt.lazyListSemantics(modifier, rememberStateOfItemsProvider2, state, coroutineScope2, z2, z), z2);
        Orientation orientation2 = !z2 ? Orientation.Vertical : Orientation.Horizontal;
        startRestartGroup.startReplaceableGroup(1557879940);
        ComposerKt.sourceInformation(startRestartGroup, "*129@5610L7");
        z3 = !z;
        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection2 = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        consume = startRestartGroup.consume(localLayoutDirection2);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        if (consume == LayoutDirection.Rtl) {
            z3 = z;
        }
        startRestartGroup.endReplaceableGroup();
        composer2 = startRestartGroup;
        scrollable = ScrollableKt.scrollable(clipScrollableContainer2, state, orientation2, rememberOverScrollController2, (r17 & 8) != 0, (r17 & 16) != 0 ? false : z3, (r17 & 32) != 0 ? null : flingBehavior, (r17 & 64) != 0 ? null : state.getInternalInteractionSource());
        LazyLayoutPrefetchPolicy prefetchPolicy2 = state.getPrefetchPolicy();
        composer2.startReplaceableGroup(-3686930);
        ComposerKt.sourceInformation(composer2, "C(remember)P(1):Composables.kt#9igjgp");
        changed2 = composer2.changed(rememberStateOfItemsProvider2);
        rememberedValue4 = composer2.rememberedValue();
        if (!changed2) {
        }
        rememberedValue4 = (Function0) new Function0<LazyLayoutItemsProvider>() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$LazyList$2$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final LazyLayoutItemsProvider invoke() {
                return rememberStateOfItemsProvider2.getValue();
            }
        };
        composer2.updateRememberedValue(rememberedValue4);
        composer2.endReplaceableGroup();
        LazyLayoutKt.LazyLayout((Function0) rememberedValue4, scrollable, rememberLazyLayoutState2, prefetchPolicy2, rememberLazyListMeasurePolicy2, composer2, 0, 0);
        horizontal4 = horizontal6;
        vertical4 = vertical6;
        vertical5 = vertical7;
        horizontal5 = horizontal7;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final LazyMeasurePolicy rememberLazyListMeasurePolicy(final State<? extends LazyListItemsProvider> state, final Ref<LazyItemScopeImpl> ref, final LazyListState lazyListState, final OverScrollController overScrollController, final PaddingValues paddingValues, final boolean z, final boolean z2, Alignment.Horizontal horizontal, Alignment.Vertical vertical, Arrangement.Horizontal horizontal2, Arrangement.Vertical vertical2, final LazyListItemPlacementAnimator lazyListItemPlacementAnimator, Composer composer, int i, int i2, int i3) {
        composer.startReplaceableGroup(208079303);
        ComposerKt.sourceInformation(composer, "C(rememberLazyListMeasurePolicy)P(9,4,8,5!1,7,3!1,10!1,11)173@7628L5234:LazyList.kt#77c2e6");
        final Alignment.Horizontal horizontal3 = (i3 & 128) != 0 ? null : horizontal;
        final Alignment.Vertical vertical3 = (i3 & 256) != 0 ? null : vertical;
        final Arrangement.Horizontal horizontal4 = (i3 & 512) != 0 ? null : horizontal2;
        final Arrangement.Vertical vertical4 = (i3 & 1024) != 0 ? null : vertical2;
        int i4 = 0;
        Object[] objArr = {lazyListState, overScrollController, paddingValues, Boolean.valueOf(z), Boolean.valueOf(z2), horizontal3, vertical3, horizontal4, vertical4, lazyListItemPlacementAnimator};
        composer.startReplaceableGroup(-3685570);
        ComposerKt.sourceInformation(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean z3 = false;
        while (i4 < 10) {
            Object obj = objArr[i4];
            i4++;
            z3 |= composer.changed(obj);
        }
        LazyMeasurePolicy rememberedValue = composer.rememberedValue();
        if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new LazyMeasurePolicy() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$rememberLazyListMeasurePolicy$1$1
                @Override // androidx.compose.foundation.lazy.layout.LazyMeasurePolicy
                /* renamed from: measure-3p2s80s */
                public final LazyLayoutMeasureResult mo490measure3p2s80s(final MeasureScope LazyMeasurePolicy, LazyLayoutPlaceablesProvider placeablesProvider, final long j) {
                    int i5;
                    float spacing;
                    int m3380getMaxWidthimpl;
                    Intrinsics.checkNotNullParameter(LazyMeasurePolicy, "$this$LazyMeasurePolicy");
                    Intrinsics.checkNotNullParameter(placeablesProvider, "placeablesProvider");
                    ScrollKt.m257assertNotNestingScrollableContainersK40F9xA(j, z2);
                    final int i6 = LazyMeasurePolicy.mo320roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, LazyMeasurePolicy.getLayoutDirection()));
                    int i7 = LazyMeasurePolicy.mo320roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, LazyMeasurePolicy.getLayoutDirection()));
                    final int i8 = LazyMeasurePolicy.mo320roundToPx0680j_4(paddingValues.getTop());
                    int i9 = LazyMeasurePolicy.mo320roundToPx0680j_4(paddingValues.getBottom());
                    final int i10 = i8 + i9;
                    final int i11 = i6 + i7;
                    boolean z4 = z2;
                    int i12 = z4 ? i10 : i11;
                    if (z4 && !z) {
                        i5 = i8;
                    } else if (z4 && z) {
                        i5 = i9;
                    } else {
                        i5 = (z4 || z) ? i7 : i6;
                    }
                    final int i13 = i12 - i5;
                    long m3396offsetNN6EwU = ConstraintsKt.m3396offsetNN6EwU(j, -i11, -i10);
                    LazyListItemsProvider value = state.getValue();
                    lazyListState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(value);
                    MeasureScope measureScope = LazyMeasurePolicy;
                    lazyListState.setDensity$foundation_release(measureScope);
                    LazyListKt.m518update3p2s80s(ref, measureScope, m3396offsetNN6EwU);
                    if (z2) {
                        Arrangement.Vertical vertical5 = vertical4;
                        if (vertical5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        spacing = vertical5.getSpacing();
                    } else {
                        Arrangement.Horizontal horizontal5 = horizontal4;
                        if (horizontal5 == null) {
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        spacing = horizontal5.getSpacing();
                    }
                    final int i14 = LazyMeasurePolicy.mo320roundToPx0680j_4(spacing);
                    final int itemsCount = value.getItemsCount();
                    final boolean z5 = z2;
                    final Alignment.Horizontal horizontal6 = horizontal3;
                    final Alignment.Vertical vertical6 = vertical3;
                    final boolean z6 = z;
                    final LazyListItemPlacementAnimator lazyListItemPlacementAnimator2 = lazyListItemPlacementAnimator;
                    final int i15 = i5;
                    LazyMeasuredItemProvider lazyMeasuredItemProvider = new LazyMeasuredItemProvider(m3396offsetNN6EwU, z5, value, placeablesProvider, new MeasuredItemFactory() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$rememberLazyListMeasurePolicy$1$1$measure$itemProvider$1
                        @Override // androidx.compose.foundation.lazy.list.MeasuredItemFactory
                        /* renamed from: createItem-8xJyyfI, reason: not valid java name */
                        public final LazyMeasuredItem mo519createItem8xJyyfI(int i16, Object key, LazyLayoutPlaceable[] placeables) {
                            Intrinsics.checkNotNullParameter(key, "key");
                            Intrinsics.checkNotNullParameter(placeables, "placeables");
                            return new LazyMeasuredItem(i16, placeables, z5, horizontal6, vertical6, LazyMeasurePolicy.getLayoutDirection(), z6, i15, i13, lazyListItemPlacementAnimator2, i16 == itemsCount + (-1) ? 0 : i14, IntOffsetKt.IntOffset(i6, i8), key, null);
                        }
                    }, null);
                    LazyLayoutPrefetchPolicy prefetchPolicy = lazyListState.getPrefetchPolicy();
                    if (prefetchPolicy != null) {
                        prefetchPolicy.m489setConstraintsBRTryo0(lazyMeasuredItemProvider.getChildConstraints());
                    }
                    if (z2) {
                        m3380getMaxWidthimpl = Constraints.m3379getMaxHeightimpl(j) - i10;
                    } else {
                        m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j) - i11;
                    }
                    LazyListMeasureResult m520measureLazyListwroFCeY = LazyListMeasureKt.m520measureLazyListwroFCeY(itemsCount, lazyMeasuredItemProvider, m3380getMaxWidthimpl, i5, i13, lazyListState.m484getFirstVisibleItemIndexNonObservableAUyieIw$foundation_release(), lazyListState.getFirstVisibleItemScrollOffsetNonObservable$foundation_release(), lazyListState.getScrollToBeConsumed(), m3396offsetNN6EwU, z2, value.getHeaderIndexes(), vertical4, horizontal4, z, measureScope, LazyMeasurePolicy.getLayoutDirection(), lazyListItemPlacementAnimator, new Function3<Integer, Integer, Function1<? super Placeable.PlacementScope, ? extends Unit>, MeasureResult>() { // from class: androidx.compose.foundation.lazy.list.LazyListKt$rememberLazyListMeasurePolicy$1$1$measure$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ MeasureResult invoke(Integer num, Integer num2, Function1<? super Placeable.PlacementScope, ? extends Unit> function1) {
                            return invoke(num.intValue(), num2.intValue(), (Function1<? super Placeable.PlacementScope, Unit>) function1);
                        }

                        public final MeasureResult invoke(int i16, int i17, Function1<? super Placeable.PlacementScope, Unit> placement) {
                            Intrinsics.checkNotNullParameter(placement, "placement");
                            return MeasureScope.this.layout(ConstraintsKt.m3394constrainWidthK40F9xA(j, i16 + i11), ConstraintsKt.m3393constrainHeightK40F9xA(j, i17 + i10), MapsKt.emptyMap(), placement);
                        }
                    });
                    LazyListState lazyListState2 = lazyListState;
                    OverScrollController overScrollController2 = overScrollController;
                    lazyListState2.applyMeasureResult$foundation_release(m520measureLazyListwroFCeY);
                    LazyListKt.m517refreshOverScrollInfoL1NQ6kE(overScrollController2, m520measureLazyListwroFCeY, j, i11, i10);
                    return m520measureLazyListwroFCeY.getLazyLayoutMeasureResult();
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        composer.endReplaceableGroup();
        LazyMeasurePolicy lazyMeasurePolicy = (LazyMeasurePolicy) rememberedValue;
        composer.endReplaceableGroup();
        return lazyMeasurePolicy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: update-3p2s80s, reason: not valid java name */
    public static final void m518update3p2s80s(Ref<LazyItemScopeImpl> ref, Density density, long j) {
        LazyItemScopeImpl value = ref.getValue();
        if (value != null && Intrinsics.areEqual(value.getDensity(), density) && Constraints.m3373equalsimpl0(value.m510getConstraintsmsEJaDk(), j)) {
            return;
        }
        ref.setValue(new LazyItemScopeImpl(density, j, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: refreshOverScrollInfo-L1NQ6kE, reason: not valid java name */
    public static final void m517refreshOverScrollInfoL1NQ6kE(OverScrollController overScrollController, LazyListMeasureResult lazyListMeasureResult, long j, int i, int i2) {
        boolean canScrollForward = lazyListMeasureResult.getCanScrollForward();
        LazyMeasuredItem firstVisibleItem = lazyListMeasureResult.getFirstVisibleItem();
        overScrollController.mo270refreshContainerInfoTmRCtEA(SizeKt.Size(ConstraintsKt.m3394constrainWidthK40F9xA(j, lazyListMeasureResult.getWidth() + i), ConstraintsKt.m3393constrainHeightK40F9xA(j, lazyListMeasureResult.getHeight() + i2)), canScrollForward || ((firstVisibleItem == null ? 0 : firstVisibleItem.getIndex()) != 0 || lazyListMeasureResult.getFirstVisibleItemScrollOffset() != 0));
    }
}
