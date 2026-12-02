package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import com.facebook.internal.ServerProtocol;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* compiled from: LazyLayout.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000eH\u0001¢\u0006\u0002\u0010\u000f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"MaxItemsToRetainForReuse", "", "LazyLayout", "", "itemsProvider", "Lkotlin/Function0;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemsProvider;", "modifier", "Landroidx/compose/ui/Modifier;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/compose/foundation/lazy/layout/LazyLayoutState;", "prefetchPolicy", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchPolicy;", "measurePolicy", "Landroidx/compose/foundation/lazy/layout/LazyMeasurePolicy;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/layout/LazyLayoutState;Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchPolicy;Landroidx/compose/foundation/lazy/layout/LazyMeasurePolicy;Landroidx/compose/runtime/Composer;II)V", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyLayoutKt {
    private static final int MaxItemsToRetainForReuse = 2;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyLayout(final Function0<? extends LazyLayoutItemsProvider> itemsProvider, Modifier modifier, LazyLayoutState lazyLayoutState, LazyLayoutPrefetchPolicy lazyLayoutPrefetchPolicy, final LazyMeasurePolicy measurePolicy, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        LazyLayoutState lazyLayoutState2;
        int i4;
        LazyLayoutPrefetchPolicy lazyLayoutPrefetchPolicy2;
        Modifier.Companion companion;
        int i5;
        final LazyLayoutState lazyLayoutState3;
        LazyLayoutPrefetchPolicy lazyLayoutPrefetchPolicy3;
        Object rememberedValue;
        final LazyLayoutState lazyLayoutState4;
        final Modifier modifier3;
        final LazyLayoutPrefetchPolicy lazyLayoutPrefetchPolicy4;
        int i6;
        Intrinsics.checkNotNullParameter(itemsProvider, "itemsProvider");
        Intrinsics.checkNotNullParameter(measurePolicy, "measurePolicy");
        Composer startRestartGroup = composer.startRestartGroup(617315508);
        ComposerKt.sourceInformation(startRestartGroup, "C(LazyLayout)P(!1,2,4,3)32@1176L25,37@1367L33,38@1433L60,43@1626L667:LazyLayout.kt#wow0x6");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(itemsProvider) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 896) != 0) {
                if ((i2 & 4) == 0) {
                    lazyLayoutState2 = lazyLayoutState;
                    if (startRestartGroup.changed(lazyLayoutState2)) {
                        i6 = 256;
                        i3 |= i6;
                    }
                } else {
                    lazyLayoutState2 = lazyLayoutState;
                }
                i6 = 128;
                i3 |= i6;
            } else {
                lazyLayoutState2 = lazyLayoutState;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i & 7168) == 0) {
                lazyLayoutPrefetchPolicy2 = lazyLayoutPrefetchPolicy;
                i3 |= startRestartGroup.changed(lazyLayoutPrefetchPolicy2) ? 2048 : 1024;
                if ((i2 & 16) != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((57344 & i) == 0) {
                    i3 |= startRestartGroup.changed(measurePolicy) ? 16384 : 8192;
                }
                if (((46811 & i3) ^ 9362) == 0 || !startRestartGroup.getSkipping()) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                        companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                            lazyLayoutState2 = LazyLayoutStateKt.rememberLazyLayoutState(startRestartGroup, 0);
                        }
                        if (i4 != 0) {
                            lazyLayoutPrefetchPolicy3 = null;
                        } else {
                            i5 = i3;
                            lazyLayoutState3 = lazyLayoutState2;
                            lazyLayoutPrefetchPolicy3 = lazyLayoutPrefetchPolicy2;
                            startRestartGroup.endDefaults();
                            lazyLayoutState3.setItemsProvider$foundation_release(itemsProvider);
                            final LazyLayoutItemContentFactory rememberItemContentFactory = LazyLayoutItemContentFactoryKt.rememberItemContentFactory(lazyLayoutState3, startRestartGroup, (i5 >> 6) & 14);
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new SubcomposeLayoutState(2);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            startRestartGroup.endReplaceableGroup();
                            SubcomposeLayoutState subcomposeLayoutState = (SubcomposeLayoutState) rememberedValue;
                            startRestartGroup.startReplaceableGroup(617315976);
                            ComposerKt.sourceInformation(startRestartGroup, "*40@1528L86");
                            if (lazyLayoutPrefetchPolicy3 != null) {
                                LazyLayoutPrefetcher_androidKt.LazyLayoutPrefetcher(lazyLayoutPrefetchPolicy3, lazyLayoutState3, rememberItemContentFactory, subcomposeLayoutState, startRestartGroup, ((i5 >> 3) & 112) | ((i5 >> 9) & 14) | 512 | (SubcomposeLayoutState.$stable << 9));
                            }
                            startRestartGroup.endReplaceableGroup();
                            SubcomposeLayoutKt.SubcomposeLayout(subcomposeLayoutState, companion.then(lazyLayoutState3.getRemeasurementModifier()), new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2
                                /* JADX INFO: Access modifiers changed from: package-private */
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                                    return m486invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                                }

                                /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                                public final MeasureResult m486invoke0kLqBqw(SubcomposeMeasureScope SubcomposeLayout, long j) {
                                    Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                                    LazyLayoutItemContentFactory.this.m485onBeforeMeasure0kLqBqw(SubcomposeLayout, j);
                                    LazyLayoutPlaceablesProvider lazyLayoutPlaceablesProvider = new LazyLayoutPlaceablesProvider(lazyLayoutState3.getItemsProvider$foundation_release().invoke(), LazyLayoutItemContentFactory.this, SubcomposeLayout);
                                    LazyLayoutMeasureResult mo490measure3p2s80s = measurePolicy.mo490measure3p2s80s(SubcomposeLayout, lazyLayoutPlaceablesProvider, j);
                                    LazyLayoutOnPostMeasureListener onPostMeasureListener = lazyLayoutState3.getOnPostMeasureListener();
                                    if (onPostMeasureListener != null) {
                                        onPostMeasureListener.onPostMeasure(mo490measure3p2s80s, lazyLayoutPlaceablesProvider);
                                    }
                                    lazyLayoutState3.getLayoutInfoState$foundation_release().setValue(mo490measure3p2s80s);
                                    lazyLayoutState3.setLayoutInfoNonObservable$foundation_release(mo490measure3p2s80s);
                                    return mo490measure3p2s80s;
                                }
                            }, startRestartGroup, SubcomposeLayoutState.$stable, 0);
                            lazyLayoutState4 = lazyLayoutState3;
                            modifier3 = companion;
                            lazyLayoutPrefetchPolicy4 = lazyLayoutPrefetchPolicy3;
                        }
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i2 & 4) != 0) {
                            i3 &= -897;
                        }
                        companion = modifier2;
                        lazyLayoutPrefetchPolicy3 = lazyLayoutPrefetchPolicy2;
                    }
                    i5 = i3;
                    lazyLayoutState3 = lazyLayoutState2;
                    startRestartGroup.endDefaults();
                    lazyLayoutState3.setItemsProvider$foundation_release(itemsProvider);
                    final LazyLayoutItemContentFactory rememberItemContentFactory2 = LazyLayoutItemContentFactoryKt.rememberItemContentFactory(lazyLayoutState3, startRestartGroup, (i5 >> 6) & 14);
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    SubcomposeLayoutState subcomposeLayoutState2 = (SubcomposeLayoutState) rememberedValue;
                    startRestartGroup.startReplaceableGroup(617315976);
                    ComposerKt.sourceInformation(startRestartGroup, "*40@1528L86");
                    if (lazyLayoutPrefetchPolicy3 != null) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    SubcomposeLayoutKt.SubcomposeLayout(subcomposeLayoutState2, companion.then(lazyLayoutState3.getRemeasurementModifier()), new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$2
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                            return m486invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                        }

                        /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                        public final MeasureResult m486invoke0kLqBqw(SubcomposeMeasureScope SubcomposeLayout, long j) {
                            Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                            LazyLayoutItemContentFactory.this.m485onBeforeMeasure0kLqBqw(SubcomposeLayout, j);
                            LazyLayoutPlaceablesProvider lazyLayoutPlaceablesProvider = new LazyLayoutPlaceablesProvider(lazyLayoutState3.getItemsProvider$foundation_release().invoke(), LazyLayoutItemContentFactory.this, SubcomposeLayout);
                            LazyLayoutMeasureResult mo490measure3p2s80s = measurePolicy.mo490measure3p2s80s(SubcomposeLayout, lazyLayoutPlaceablesProvider, j);
                            LazyLayoutOnPostMeasureListener onPostMeasureListener = lazyLayoutState3.getOnPostMeasureListener();
                            if (onPostMeasureListener != null) {
                                onPostMeasureListener.onPostMeasure(mo490measure3p2s80s, lazyLayoutPlaceablesProvider);
                            }
                            lazyLayoutState3.getLayoutInfoState$foundation_release().setValue(mo490measure3p2s80s);
                            lazyLayoutState3.setLayoutInfoNonObservable$foundation_release(mo490measure3p2s80s);
                            return mo490measure3p2s80s;
                        }
                    }, startRestartGroup, SubcomposeLayoutState.$stable, 0);
                    lazyLayoutState4 = lazyLayoutState3;
                    modifier3 = companion;
                    lazyLayoutPrefetchPolicy4 = lazyLayoutPrefetchPolicy3;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    lazyLayoutState4 = lazyLayoutState2;
                    lazyLayoutPrefetchPolicy4 = lazyLayoutPrefetchPolicy2;
                }
                ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                }
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutKt$LazyLayout$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i8) {
                        LazyLayoutKt.LazyLayout(itemsProvider, modifier3, lazyLayoutState4, lazyLayoutPrefetchPolicy4, measurePolicy, composer2, i | 1, i2);
                    }
                });
                return;
            }
            lazyLayoutPrefetchPolicy2 = lazyLayoutPrefetchPolicy;
            if ((i2 & 16) != 0) {
            }
            if (((46811 & i3) ^ 9362) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i7 != 0) {
            }
            if ((i2 & 4) != 0) {
            }
            if (i4 != 0) {
            }
        }
        modifier2 = modifier;
        if ((i & 896) != 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        lazyLayoutPrefetchPolicy2 = lazyLayoutPrefetchPolicy;
        if ((i2 & 16) != 0) {
        }
        if (((46811 & i3) ^ 9362) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 4) != 0) {
        }
        if (i4 != 0) {
        }
    }
}
