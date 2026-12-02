package androidx.compose.foundation.lazy;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.GridCells;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.exifinterface.media.ExifInterface;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.internal.ServerProtocol;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* compiled from: LazyGrid.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aX\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0002\u0010\u0012\u001aB\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2#\u0010\u0014\u001a\u001f\u0012\u001b\u0012\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0002\b\u0018\u0012\u0004\u0012\u00020\u00030\u00160\u0015H\u0003¢\u0006\u0002\u0010\u0019\u001a`\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0002\u0010\u001d\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 20\b\n\u0010!\u001a*\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020'\u0018\u00010\"¢\u0006\u0002\b\u001123\b\u0004\u0010(\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u0010*\u001a\u0093\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u001520\b\n\u0010!\u001a*\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020'\u0018\u00010\"¢\u0006\u0002\b\u001123\b\u0004\u0010(\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010\"¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u0010+\u001a½\u0001\u0010,\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 2E\b\n\u0010!\u001a?\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(.\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020'\u0018\u00010-¢\u0006\u0002\b\u00112H\b\u0004\u0010(\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(.\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u0010/\u001a½\u0001\u0010,\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0\u00152E\b\n\u0010!\u001a?\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(.\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020'\u0018\u00010-¢\u0006\u0002\b\u00112H\b\u0004\u0010(\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(.\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00010-¢\u0006\u0002\b\u0018¢\u0006\u0002\b\u0011H\u0087\bø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\u00100\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001¨\u00061"}, d2 = {"FixedLazyGrid", "", "nColumns", "", "modifier", "Landroidx/compose/ui/Modifier;", ServerProtocol.DIALOG_PARAM_STATE, "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyGridScope;", "Lkotlin/ExtensionFunctionType;", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ItemRow", "rowContent", "", "Lkotlin/Pair;", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ILandroidx/compose/foundation/layout/Arrangement$Horizontal;Ljava/util/List;Landroidx/compose/runtime/Composer;I)V", "LazyVerticalGrid", "cells", "Landroidx/compose/foundation/lazy/GridCells;", "(Landroidx/compose/foundation/lazy/GridCells;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", FirebaseAnalytics.Param.ITEMS, ExifInterface.GPS_DIRECTION_TRUE, "", "spans", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/LazyGridItemSpanScope;", "Lkotlin/ParameterName;", "name", "item", "Landroidx/compose/foundation/lazy/GridItemSpan;", "itemContent", "Landroidx/compose/foundation/lazy/LazyItemScope;", "(Landroidx/compose/foundation/lazy/LazyGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "Lkotlin/Function3;", FirebaseAnalytics.Param.INDEX, "(Landroidx/compose/foundation/lazy/LazyGridScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyGridScope;Ljava/util/List;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class LazyGridKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0073  */
    @ExperimentalFoundationApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LazyVerticalGrid(final GridCells cells, Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, Arrangement.Vertical vertical, Arrangement.Horizontal horizontal, final Function1<? super LazyGridScope, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        final LazyListState lazyListState2;
        int i4;
        PaddingValues paddingValues2;
        int i5;
        Arrangement.Vertical vertical2;
        int i6;
        Arrangement.Horizontal horizontal2;
        LazyListState lazyListState3;
        Modifier modifier3;
        LazyListState lazyListState4;
        Arrangement.Horizontal start;
        PaddingValues paddingValues3;
        Arrangement.Vertical vertical3;
        Composer composer2;
        final PaddingValues paddingValues4;
        final Arrangement.Vertical vertical4;
        final Arrangement.Horizontal horizontal3;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(cells, "cells");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(409765954);
        ComposerKt.sourceInformation(startRestartGroup, "C(LazyVerticalGrid)P(!1,4,5,2,6,3)57@2492L23:LazyGrid.kt#428nma");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(cells) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 896) != 0) {
                if ((i2 & 4) == 0) {
                    lazyListState2 = lazyListState;
                    if (startRestartGroup.changed(lazyListState2)) {
                        i8 = 256;
                        i3 |= i8;
                    }
                } else {
                    lazyListState2 = lazyListState;
                }
                i8 = 128;
                i3 |= i8;
            } else {
                lazyListState2 = lazyListState;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i & 7168) == 0) {
                paddingValues2 = paddingValues;
                i3 |= startRestartGroup.changed(paddingValues2) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= CpioConstants.C_ISBLK;
                } else if ((57344 & i) == 0) {
                    vertical2 = vertical;
                    i3 |= startRestartGroup.changed(vertical2) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((458752 & i) == 0) {
                        horizontal2 = horizontal;
                        i3 |= startRestartGroup.changed(horizontal2) ? 131072 : 65536;
                        if ((i2 & 64) == 0) {
                            i7 = (3670016 & i) == 0 ? startRestartGroup.changed(content) ? 1048576 : 524288 : 1572864;
                            if (((2995931 & i3) ^ 599186) == 0 || !startRestartGroup.getSkipping()) {
                                startRestartGroup.startDefaults();
                                if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                    Modifier.Companion companion = i9 == 0 ? Modifier.INSTANCE : modifier2;
                                    if ((i2 & 4) == 0) {
                                        lazyListState3 = LazyListStateKt.rememberLazyListState(0, 0, startRestartGroup, 0, 3);
                                        i3 &= -897;
                                    } else {
                                        lazyListState3 = lazyListState2;
                                    }
                                    if (i4 != 0) {
                                        paddingValues2 = PaddingKt.m406PaddingValues0680j_4(Dp.m3412constructorimpl(0));
                                    }
                                    if (i5 != 0) {
                                        vertical2 = Arrangement.INSTANCE.getTop();
                                    }
                                    if (i6 == 0) {
                                        modifier3 = companion;
                                        lazyListState4 = lazyListState3;
                                        start = Arrangement.INSTANCE.getStart();
                                        paddingValues3 = paddingValues2;
                                        vertical3 = vertical2;
                                        final int i10 = i3;
                                        startRestartGroup.endDefaults();
                                        if (!(cells instanceof GridCells.Fixed)) {
                                            startRestartGroup.startReplaceableGroup(409766381);
                                            ComposerKt.sourceInformation(startRestartGroup, "65@2813L341");
                                            FixedLazyGrid(((GridCells.Fixed) cells).getCount(), modifier3, lazyListState4, paddingValues3, vertical3, start, content, startRestartGroup, i10 & 4194288, 0);
                                            startRestartGroup.endReplaceableGroup();
                                            composer2 = startRestartGroup;
                                        } else if (cells instanceof GridCells.Adaptive) {
                                            startRestartGroup.startReplaceableGroup(409766768);
                                            ComposerKt.sourceInformation(startRestartGroup, "75@3200L507");
                                            final LazyListState lazyListState5 = lazyListState4;
                                            final PaddingValues paddingValues5 = paddingValues3;
                                            final Arrangement.Vertical vertical5 = vertical3;
                                            composer2 = startRestartGroup;
                                            final Arrangement.Horizontal horizontal4 = start;
                                            BoxWithConstraintsKt.BoxWithConstraints(modifier3, null, false, ComposableLambdaKt.composableLambda(composer2, -819893688, true, new Function3<BoxWithConstraintsScope, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$LazyVerticalGrid$1
                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(3);
                                                }

                                                @Override // kotlin.jvm.functions.Function3
                                                public /* bridge */ /* synthetic */ Unit invoke(BoxWithConstraintsScope boxWithConstraintsScope, Composer composer3, Integer num) {
                                                    invoke(boxWithConstraintsScope, composer3, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void invoke(BoxWithConstraintsScope BoxWithConstraints, Composer composer3, int i11) {
                                                    Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
                                                    ComposerKt.sourceInformation(composer3, "C79@3364L329:LazyGrid.kt#428nma");
                                                    if ((i11 & 14) == 0) {
                                                        i11 |= composer3.changed(BoxWithConstraints) ? 4 : 2;
                                                    }
                                                    if (((i11 & 91) ^ 18) != 0 || !composer3.getSkipping()) {
                                                        LazyGridKt.FixedLazyGrid(Math.max((int) (BoxWithConstraints.mo391getMaxWidthD9Ej5fM() / ((GridCells.Adaptive) GridCells.this).getMinSize()), 1), null, lazyListState5, paddingValues5, vertical5, horizontal4, content, composer3, i10 & 4194176, 2);
                                                    } else {
                                                        composer3.skipToGroupEnd();
                                                    }
                                                }
                                            }), composer2, ((i10 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                                            composer2.endReplaceableGroup();
                                        } else {
                                            composer2 = startRestartGroup;
                                            composer2.startReplaceableGroup(409767281);
                                            composer2.endReplaceableGroup();
                                        }
                                        modifier2 = modifier3;
                                        lazyListState2 = lazyListState4;
                                        paddingValues4 = paddingValues3;
                                        vertical4 = vertical3;
                                        horizontal3 = start;
                                    } else {
                                        modifier3 = companion;
                                        lazyListState4 = lazyListState3;
                                    }
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    if ((i2 & 4) != 0) {
                                        i3 &= -897;
                                    }
                                    modifier3 = modifier2;
                                    lazyListState4 = lazyListState2;
                                }
                                paddingValues3 = paddingValues2;
                                vertical3 = vertical2;
                                start = horizontal2;
                                final int i102 = i3;
                                startRestartGroup.endDefaults();
                                if (!(cells instanceof GridCells.Fixed)) {
                                }
                                modifier2 = modifier3;
                                lazyListState2 = lazyListState4;
                                paddingValues4 = paddingValues3;
                                vertical4 = vertical3;
                                horizontal3 = start;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                paddingValues4 = paddingValues2;
                                horizontal3 = horizontal2;
                                Arrangement.Vertical vertical6 = vertical2;
                                composer2 = startRestartGroup;
                                vertical4 = vertical6;
                            }
                            ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                return;
                            }
                            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$LazyVerticalGrid$2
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

                                public final void invoke(Composer composer3, int i11) {
                                    LazyGridKt.LazyVerticalGrid(GridCells.this, modifier2, lazyListState2, paddingValues4, vertical4, horizontal3, content, composer3, i | 1, i2);
                                }
                            });
                            return;
                        }
                        i3 |= i7;
                        if (((2995931 & i3) ^ 599186) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if ((i2 & 4) == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 == 0) {
                        }
                    }
                    horizontal2 = horizontal;
                    if ((i2 & 64) == 0) {
                    }
                    i3 |= i7;
                    if (((2995931 & i3) ^ 599186) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if ((i2 & 4) == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 == 0) {
                    }
                }
                vertical2 = vertical;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                horizontal2 = horizontal;
                if ((i2 & 64) == 0) {
                }
                i3 |= i7;
                if (((2995931 & i3) ^ 599186) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i9 == 0) {
                }
                if ((i2 & 4) == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 == 0) {
                }
            }
            paddingValues2 = paddingValues;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            vertical2 = vertical;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            horizontal2 = horizontal;
            if ((i2 & 64) == 0) {
            }
            i3 |= i7;
            if (((2995931 & i3) ^ 599186) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i9 == 0) {
            }
            if ((i2 & 4) == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 == 0) {
            }
        }
        modifier2 = modifier;
        if ((i & 896) != 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        paddingValues2 = paddingValues;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        vertical2 = vertical;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        horizontal2 = horizontal;
        if ((i2 & 64) == 0) {
        }
        i3 |= i7;
        if (((2995931 & i3) ^ 599186) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i9 == 0) {
        }
        if ((i2 & 4) == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 == 0) {
        }
    }

    public static /* synthetic */ void items$default(LazyGridScope lazyGridScope, List items, Function2 function2, Function4 itemContent, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.size(), function2 != null ? new LazyGridKt$items$1$1(function2, items) : null, ComposableLambdaKt.composableLambdaInstance(-985536268, true, new LazyGridKt$items$2(itemContent, items)));
    }

    @ExperimentalFoundationApi
    public static final <T> void items(LazyGridScope lazyGridScope, List<? extends T> items, Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> function2, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> itemContent) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.size(), function2 == null ? null : new LazyGridKt$items$1$1(function2, items), ComposableLambdaKt.composableLambdaInstance(-985536268, true, new LazyGridKt$items$2(itemContent, items)));
    }

    public static /* synthetic */ void itemsIndexed$default(LazyGridScope lazyGridScope, List items, Function3 function3, Function5 itemContent, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = null;
        }
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.size(), function3 != null ? new LazyGridKt$itemsIndexed$1$1(function3, items) : null, ComposableLambdaKt.composableLambdaInstance(-985534995, true, new LazyGridKt$itemsIndexed$2(itemContent, items)));
    }

    @ExperimentalFoundationApi
    public static final <T> void itemsIndexed(LazyGridScope lazyGridScope, List<? extends T> items, Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> function3, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> itemContent) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.size(), function3 == null ? null : new LazyGridKt$itemsIndexed$1$1(function3, items), ComposableLambdaKt.composableLambdaInstance(-985534995, true, new LazyGridKt$itemsIndexed$2(itemContent, items)));
    }

    public static /* synthetic */ void items$default(LazyGridScope lazyGridScope, Object[] items, Function2 function2, Function4 itemContent, int i, Object obj) {
        if ((i & 2) != 0) {
            function2 = null;
        }
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.length, function2 != null ? new LazyGridKt$items$3$1(function2, items) : null, ComposableLambdaKt.composableLambdaInstance(-985534956, true, new LazyGridKt$items$4(itemContent, items)));
    }

    @ExperimentalFoundationApi
    public static final <T> void items(LazyGridScope lazyGridScope, T[] items, Function2<? super LazyGridItemSpanScope, ? super T, GridItemSpan> function2, Function4<? super LazyItemScope, ? super T, ? super Composer, ? super Integer, Unit> itemContent) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.length, function2 == null ? null : new LazyGridKt$items$3$1(function2, items), ComposableLambdaKt.composableLambdaInstance(-985534956, true, new LazyGridKt$items$4(itemContent, items)));
    }

    public static /* synthetic */ void itemsIndexed$default(LazyGridScope lazyGridScope, Object[] items, Function3 function3, Function5 itemContent, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = null;
        }
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.length, function3 != null ? new LazyGridKt$itemsIndexed$3$1(function3, items) : null, ComposableLambdaKt.composableLambdaInstance(-985541871, true, new LazyGridKt$itemsIndexed$4(itemContent, items)));
    }

    @ExperimentalFoundationApi
    public static final <T> void itemsIndexed(LazyGridScope lazyGridScope, T[] items, Function3<? super LazyGridItemSpanScope, ? super Integer, ? super T, GridItemSpan> function3, Function5<? super LazyItemScope, ? super Integer, ? super T, ? super Composer, ? super Integer, Unit> itemContent) {
        Intrinsics.checkNotNullParameter(lazyGridScope, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(itemContent, "itemContent");
        lazyGridScope.items(items.length, function3 == null ? null : new LazyGridKt$itemsIndexed$3$1(function3, items), ComposableLambdaKt.composableLambdaInstance(-985541871, true, new LazyGridKt$itemsIndexed$4(itemContent, items)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0050  */
    @ExperimentalFoundationApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void FixedLazyGrid(final int i, Modifier modifier, final LazyListState lazyListState, final PaddingValues paddingValues, final Arrangement.Vertical vertical, final Arrangement.Horizontal horizontal, final Function1<? super LazyGridScope, Unit> function1, Composer composer, final int i2, final int i3) {
        final int i4;
        Modifier modifier2;
        int i5;
        boolean changed;
        Object rememberedValue;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        int i6;
        Composer startRestartGroup = composer.startRestartGroup(-901999209);
        ComposerKt.sourceInformation(startRestartGroup, "C(FixedLazyGrid)P(4,3,5,1,6,2)252@9308L736,247@9147L897:LazyGrid.kt#428nma");
        if ((i3 & 1) != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i4 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i7 = i3 & 2;
        if (i7 != 0) {
            i4 |= 48;
        } else if ((i2 & 112) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i3 & 4) == 0) {
                i4 |= 384;
            } else if ((i2 & 896) == 0) {
                i4 |= startRestartGroup.changed(lazyListState) ? 256 : 128;
                if ((i3 & 8) != 0) {
                    i4 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i2 & 7168) == 0) {
                    i4 |= startRestartGroup.changed(paddingValues) ? 2048 : 1024;
                }
                if ((i3 & 16) != 0) {
                    i4 |= CpioConstants.C_ISBLK;
                } else if ((i2 & 57344) == 0) {
                    i4 |= startRestartGroup.changed(vertical) ? 16384 : 8192;
                }
                if ((i3 & 32) != 0) {
                    i5 = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else {
                    if ((458752 & i2) == 0) {
                        i5 = startRestartGroup.changed(horizontal) ? 131072 : 65536;
                    }
                    if ((i3 & 64) != 0) {
                        i6 = (3670016 & i2) == 0 ? startRestartGroup.changed(function1) ? 1048576 : 524288 : 1572864;
                        if (((2995931 & i4) ^ 599186) == 0 || !startRestartGroup.getSkipping()) {
                            Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier2;
                            Integer valueOf = Integer.valueOf(i);
                            startRestartGroup.startReplaceableGroup(-3686095);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                            changed = startRestartGroup.changed(valueOf) | startRestartGroup.changed(function1) | startRestartGroup.changed(horizontal);
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1
                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                                        invoke2(lazyListScope);
                                        return Unit.INSTANCE;
                                    }

                                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2(LazyListScope LazyColumn) {
                                        int totalSize;
                                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                                        final LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl(i);
                                        function1.invoke(lazyGridScopeImpl);
                                        if (!lazyGridScopeImpl.getHasCustomSpans()) {
                                            totalSize = lazyGridScopeImpl.getTotalSize() == 0 ? 0 : ((lazyGridScopeImpl.getTotalSize() - 1) / i) + 1;
                                        } else {
                                            totalSize = lazyGridScopeImpl.getTotalSize();
                                        }
                                        final int i8 = i;
                                        final Arrangement.Horizontal horizontal2 = horizontal;
                                        final int i9 = i4;
                                        LazyListScope.DefaultImpls.items$default(LazyColumn, totalSize, null, ComposableLambdaKt.composableLambdaInstance(-985540832, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(4);
                                            }

                                            @Override // kotlin.jvm.functions.Function4
                                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer2, Integer num2) {
                                                invoke(lazyItemScope, num.intValue(), composer2, num2.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(LazyItemScope items, int i10, Composer composer2, int i11) {
                                                int i12;
                                                Intrinsics.checkNotNullParameter(items, "$this$items");
                                                ComposerKt.sourceInformation(composer2, "C267@9962L52:LazyGrid.kt#428nma");
                                                if ((i11 & 14) == 0) {
                                                    i12 = (composer2.changed(items) ? 4 : 2) | i11;
                                                } else {
                                                    i12 = i11;
                                                }
                                                if ((i11 & 112) == 0) {
                                                    i12 |= composer2.changed(i10) ? 32 : 16;
                                                }
                                                if (((i12 & 731) ^ Opcodes.I2C) != 0 || !composer2.getSkipping()) {
                                                    List<Pair<Function2<Composer, Integer, Unit>, Integer>> contentFor = LazyGridScopeImpl.this.contentFor(i10, items);
                                                    if (contentFor.isEmpty()) {
                                                        return;
                                                    }
                                                    int i13 = i8;
                                                    Arrangement.Horizontal horizontal3 = horizontal2;
                                                    int i14 = i9;
                                                    LazyGridKt.ItemRow(i13, horizontal3, contentFor, composer2, ((i14 >> 12) & 112) | (i14 & 14) | 512);
                                                    return;
                                                }
                                                composer2.skipToGroupEnd();
                                            }
                                        }), 2, null);
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            startRestartGroup.endReplaceableGroup();
                            LazyDslKt.LazyColumn(companion, lazyListState, paddingValues, false, vertical, null, null, (Function1) rememberedValue, startRestartGroup, ((i4 >> 3) & UcsErrorCode.KEYSTORE_ERROR) | (i4 & 57344), 104);
                            modifier3 = companion;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            modifier3 = modifier2;
                        }
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup == null) {
                            return;
                        }
                        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$2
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
                                LazyGridKt.FixedLazyGrid(i, modifier3, lazyListState, paddingValues, vertical, horizontal, function1, composer2, i2 | 1, i3);
                            }
                        });
                        return;
                    }
                    i4 |= i6;
                    if (((2995931 & i4) ^ 599186) == 0) {
                    }
                    if (i7 != 0) {
                    }
                    Integer valueOf2 = Integer.valueOf(i);
                    startRestartGroup.startReplaceableGroup(-3686095);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                    changed = startRestartGroup.changed(valueOf2) | startRestartGroup.changed(function1) | startRestartGroup.changed(horizontal);
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!changed) {
                    }
                    rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                            invoke2(lazyListScope);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(LazyListScope LazyColumn) {
                            int totalSize;
                            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                            final LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl(i);
                            function1.invoke(lazyGridScopeImpl);
                            if (!lazyGridScopeImpl.getHasCustomSpans()) {
                                totalSize = lazyGridScopeImpl.getTotalSize() == 0 ? 0 : ((lazyGridScopeImpl.getTotalSize() - 1) / i) + 1;
                            } else {
                                totalSize = lazyGridScopeImpl.getTotalSize();
                            }
                            final int i8 = i;
                            final Arrangement.Horizontal horizontal2 = horizontal;
                            final int i9 = i4;
                            LazyListScope.DefaultImpls.items$default(LazyColumn, totalSize, null, ComposableLambdaKt.composableLambdaInstance(-985540832, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(4);
                                }

                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer2, Integer num2) {
                                    invoke(lazyItemScope, num.intValue(), composer2, num2.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(LazyItemScope items, int i10, Composer composer2, int i11) {
                                    int i12;
                                    Intrinsics.checkNotNullParameter(items, "$this$items");
                                    ComposerKt.sourceInformation(composer2, "C267@9962L52:LazyGrid.kt#428nma");
                                    if ((i11 & 14) == 0) {
                                        i12 = (composer2.changed(items) ? 4 : 2) | i11;
                                    } else {
                                        i12 = i11;
                                    }
                                    if ((i11 & 112) == 0) {
                                        i12 |= composer2.changed(i10) ? 32 : 16;
                                    }
                                    if (((i12 & 731) ^ Opcodes.I2C) != 0 || !composer2.getSkipping()) {
                                        List<Pair<Function2<Composer, Integer, Unit>, Integer>> contentFor = LazyGridScopeImpl.this.contentFor(i10, items);
                                        if (contentFor.isEmpty()) {
                                            return;
                                        }
                                        int i13 = i8;
                                        Arrangement.Horizontal horizontal3 = horizontal2;
                                        int i14 = i9;
                                        LazyGridKt.ItemRow(i13, horizontal3, contentFor, composer2, ((i14 >> 12) & 112) | (i14 & 14) | 512);
                                        return;
                                    }
                                    composer2.skipToGroupEnd();
                                }
                            }), 2, null);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                    startRestartGroup.endReplaceableGroup();
                    LazyDslKt.LazyColumn(companion, lazyListState, paddingValues, false, vertical, null, null, (Function1) rememberedValue, startRestartGroup, ((i4 >> 3) & UcsErrorCode.KEYSTORE_ERROR) | (i4 & 57344), 104);
                    modifier3 = companion;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i4 |= i5;
                if ((i3 & 64) != 0) {
                }
                i4 |= i6;
                if (((2995931 & i4) ^ 599186) == 0) {
                }
                if (i7 != 0) {
                }
                Integer valueOf22 = Integer.valueOf(i);
                startRestartGroup.startReplaceableGroup(-3686095);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
                changed = startRestartGroup.changed(valueOf22) | startRestartGroup.changed(function1) | startRestartGroup.changed(horizontal);
                rememberedValue = startRestartGroup.rememberedValue();
                if (!changed) {
                }
                rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                        invoke2(lazyListScope);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(LazyListScope LazyColumn) {
                        int totalSize;
                        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                        final LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl(i);
                        function1.invoke(lazyGridScopeImpl);
                        if (!lazyGridScopeImpl.getHasCustomSpans()) {
                            totalSize = lazyGridScopeImpl.getTotalSize() == 0 ? 0 : ((lazyGridScopeImpl.getTotalSize() - 1) / i) + 1;
                        } else {
                            totalSize = lazyGridScopeImpl.getTotalSize();
                        }
                        final int i8 = i;
                        final Arrangement.Horizontal horizontal2 = horizontal;
                        final int i9 = i4;
                        LazyListScope.DefaultImpls.items$default(LazyColumn, totalSize, null, ComposableLambdaKt.composableLambdaInstance(-985540832, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(4);
                            }

                            @Override // kotlin.jvm.functions.Function4
                            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer2, Integer num2) {
                                invoke(lazyItemScope, num.intValue(), composer2, num2.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(LazyItemScope items, int i10, Composer composer2, int i11) {
                                int i12;
                                Intrinsics.checkNotNullParameter(items, "$this$items");
                                ComposerKt.sourceInformation(composer2, "C267@9962L52:LazyGrid.kt#428nma");
                                if ((i11 & 14) == 0) {
                                    i12 = (composer2.changed(items) ? 4 : 2) | i11;
                                } else {
                                    i12 = i11;
                                }
                                if ((i11 & 112) == 0) {
                                    i12 |= composer2.changed(i10) ? 32 : 16;
                                }
                                if (((i12 & 731) ^ Opcodes.I2C) != 0 || !composer2.getSkipping()) {
                                    List<Pair<Function2<Composer, Integer, Unit>, Integer>> contentFor = LazyGridScopeImpl.this.contentFor(i10, items);
                                    if (contentFor.isEmpty()) {
                                        return;
                                    }
                                    int i13 = i8;
                                    Arrangement.Horizontal horizontal3 = horizontal2;
                                    int i14 = i9;
                                    LazyGridKt.ItemRow(i13, horizontal3, contentFor, composer2, ((i14 >> 12) & 112) | (i14 & 14) | 512);
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), 2, null);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
                startRestartGroup.endReplaceableGroup();
                LazyDslKt.LazyColumn(companion, lazyListState, paddingValues, false, vertical, null, null, (Function1) rememberedValue, startRestartGroup, ((i4 >> 3) & UcsErrorCode.KEYSTORE_ERROR) | (i4 & 57344), 104);
                modifier3 = companion;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            if ((i3 & 8) != 0) {
            }
            if ((i3 & 16) != 0) {
            }
            if ((i3 & 32) != 0) {
            }
            i4 |= i5;
            if ((i3 & 64) != 0) {
            }
            i4 |= i6;
            if (((2995931 & i4) ^ 599186) == 0) {
            }
            if (i7 != 0) {
            }
            Integer valueOf222 = Integer.valueOf(i);
            startRestartGroup.startReplaceableGroup(-3686095);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
            changed = startRestartGroup.changed(valueOf222) | startRestartGroup.changed(function1) | startRestartGroup.changed(horizontal);
            rememberedValue = startRestartGroup.rememberedValue();
            if (!changed) {
            }
            rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                    invoke2(lazyListScope);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(LazyListScope LazyColumn) {
                    int totalSize;
                    Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                    final LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl(i);
                    function1.invoke(lazyGridScopeImpl);
                    if (!lazyGridScopeImpl.getHasCustomSpans()) {
                        totalSize = lazyGridScopeImpl.getTotalSize() == 0 ? 0 : ((lazyGridScopeImpl.getTotalSize() - 1) / i) + 1;
                    } else {
                        totalSize = lazyGridScopeImpl.getTotalSize();
                    }
                    final int i8 = i;
                    final Arrangement.Horizontal horizontal2 = horizontal;
                    final int i9 = i4;
                    LazyListScope.DefaultImpls.items$default(LazyColumn, totalSize, null, ComposableLambdaKt.composableLambdaInstance(-985540832, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4);
                        }

                        @Override // kotlin.jvm.functions.Function4
                        public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer2, Integer num2) {
                            invoke(lazyItemScope, num.intValue(), composer2, num2.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(LazyItemScope items, int i10, Composer composer2, int i11) {
                            int i12;
                            Intrinsics.checkNotNullParameter(items, "$this$items");
                            ComposerKt.sourceInformation(composer2, "C267@9962L52:LazyGrid.kt#428nma");
                            if ((i11 & 14) == 0) {
                                i12 = (composer2.changed(items) ? 4 : 2) | i11;
                            } else {
                                i12 = i11;
                            }
                            if ((i11 & 112) == 0) {
                                i12 |= composer2.changed(i10) ? 32 : 16;
                            }
                            if (((i12 & 731) ^ Opcodes.I2C) != 0 || !composer2.getSkipping()) {
                                List<Pair<Function2<Composer, Integer, Unit>, Integer>> contentFor = LazyGridScopeImpl.this.contentFor(i10, items);
                                if (contentFor.isEmpty()) {
                                    return;
                                }
                                int i13 = i8;
                                Arrangement.Horizontal horizontal3 = horizontal2;
                                int i14 = i9;
                                LazyGridKt.ItemRow(i13, horizontal3, contentFor, composer2, ((i14 >> 12) & 112) | (i14 & 14) | 512);
                                return;
                            }
                            composer2.skipToGroupEnd();
                        }
                    }), 2, null);
                }
            };
            startRestartGroup.updateRememberedValue(rememberedValue);
            startRestartGroup.endReplaceableGroup();
            LazyDslKt.LazyColumn(companion, lazyListState, paddingValues, false, vertical, null, null, (Function1) rememberedValue, startRestartGroup, ((i4 >> 3) & UcsErrorCode.KEYSTORE_ERROR) | (i4 & 57344), 104);
            modifier3 = companion;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        modifier2 = modifier;
        if ((i3 & 4) == 0) {
        }
        if ((i3 & 8) != 0) {
        }
        if ((i3 & 16) != 0) {
        }
        if ((i3 & 32) != 0) {
        }
        i4 |= i5;
        if ((i3 & 64) != 0) {
        }
        i4 |= i6;
        if (((2995931 & i4) ^ 599186) == 0) {
        }
        if (i7 != 0) {
        }
        Integer valueOf2222 = Integer.valueOf(i);
        startRestartGroup.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        changed = startRestartGroup.changed(valueOf2222) | startRestartGroup.changed(function1) | startRestartGroup.changed(horizontal);
        rememberedValue = startRestartGroup.rememberedValue();
        if (!changed) {
        }
        rememberedValue = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                invoke2(lazyListScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LazyListScope LazyColumn) {
                int totalSize;
                Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
                final LazyGridScopeImpl lazyGridScopeImpl = new LazyGridScopeImpl(i);
                function1.invoke(lazyGridScopeImpl);
                if (!lazyGridScopeImpl.getHasCustomSpans()) {
                    totalSize = lazyGridScopeImpl.getTotalSize() == 0 ? 0 : ((lazyGridScopeImpl.getTotalSize() - 1) / i) + 1;
                } else {
                    totalSize = lazyGridScopeImpl.getTotalSize();
                }
                final int i8 = i;
                final Arrangement.Horizontal horizontal2 = horizontal;
                final int i9 = i4;
                LazyListScope.DefaultImpls.items$default(LazyColumn, totalSize, null, ComposableLambdaKt.composableLambdaInstance(-985540832, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$FixedLazyGrid$1$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer2, Integer num2) {
                        invoke(lazyItemScope, num.intValue(), composer2, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(LazyItemScope items, int i10, Composer composer2, int i11) {
                        int i12;
                        Intrinsics.checkNotNullParameter(items, "$this$items");
                        ComposerKt.sourceInformation(composer2, "C267@9962L52:LazyGrid.kt#428nma");
                        if ((i11 & 14) == 0) {
                            i12 = (composer2.changed(items) ? 4 : 2) | i11;
                        } else {
                            i12 = i11;
                        }
                        if ((i11 & 112) == 0) {
                            i12 |= composer2.changed(i10) ? 32 : 16;
                        }
                        if (((i12 & 731) ^ Opcodes.I2C) != 0 || !composer2.getSkipping()) {
                            List<Pair<Function2<Composer, Integer, Unit>, Integer>> contentFor = LazyGridScopeImpl.this.contentFor(i10, items);
                            if (contentFor.isEmpty()) {
                                return;
                            }
                            int i13 = i8;
                            Arrangement.Horizontal horizontal3 = horizontal2;
                            int i14 = i9;
                            LazyGridKt.ItemRow(i13, horizontal3, contentFor, composer2, ((i14 >> 12) & 112) | (i14 & 14) | 512);
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                }), 2, null);
            }
        };
        startRestartGroup.updateRememberedValue(rememberedValue);
        startRestartGroup.endReplaceableGroup();
        LazyDslKt.LazyColumn(companion, lazyListState, paddingValues, false, vertical, null, null, (Function1) rememberedValue, startRestartGroup, ((i4 >> 3) & UcsErrorCode.KEYSTORE_ERROR) | (i4 & 57344), 104);
        modifier3 = companion;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ItemRow(final int i, final Arrangement.Horizontal horizontal, final List<? extends Pair<? extends Function2<? super Composer, ? super Integer, Unit>, Integer>> list, Composer composer, final int i2) {
        Composer startRestartGroup = composer.startRestartGroup(-506699774);
        ComposerKt.sourceInformation(startRestartGroup, "C(ItemRow)P(1)445@17372L1249:LazyGrid.kt#428nma");
        MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.foundation.lazy.LazyGridKt$ItemRow$2
            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list2, int i3) {
                return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list2, i3);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list2, int i3) {
                return MeasurePolicy.DefaultImpls.maxIntrinsicWidth(this, intrinsicMeasureScope, list2, i3);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list2, int i3) {
                return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list2, i3);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list2, int i3) {
                return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list2, i3);
            }

            @Override // androidx.compose.ui.layout.MeasurePolicy
            /* renamed from: measure-3p2s80s */
            public final MeasureResult mo55measure3p2s80s(MeasureScope Layout, List<? extends Measurable> measurables, long j) {
                Integer valueOf;
                Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                Intrinsics.checkNotNullParameter(measurables, "measurables");
                if (measurables.size() != list.size()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (measurables.isEmpty()) {
                    return MeasureScope.DefaultImpls.layout$default(Layout, Constraints.m3382getMinWidthimpl(j), Constraints.m3381getMinHeightimpl(j), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$ItemRow$2$measure$1
                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Placeable.PlacementScope layout) {
                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            invoke2(placementScope);
                            return Unit.INSTANCE;
                        }
                    }, 4, null);
                }
                final int i3 = Layout.mo320roundToPx0680j_4(horizontal.getSpacing());
                int i4 = 1;
                int max = Math.max(Constraints.m3380getMaxWidthimpl(j) - ((i - 1) * i3), 0) / i;
                int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j);
                int i5 = i;
                int max2 = Math.max((m3380getMaxWidthimpl - (max * i5)) - ((i5 - 1) * i3), 0);
                List<Pair<Function2<Composer, Integer, Unit>, Integer>> list2 = list;
                ArrayList arrayList = new ArrayList(measurables.size());
                int size = measurables.size();
                int i6 = 0;
                while (i6 < size) {
                    int i7 = i6 + 1;
                    Measurable measurable = measurables.get(i6);
                    int intValue = list2.get(i6).getSecond().intValue();
                    int min = Math.min(max2, intValue);
                    max2 -= min;
                    Placeable mo2835measureBRTryo0 = measurable.mo2835measureBRTryo0(Constraints.INSTANCE.m3390fixedWidthOenEA2s((intValue * max) + min + ((intValue - 1) * i3)));
                    if (mo2835measureBRTryo0 != null) {
                        arrayList.add(mo2835measureBRTryo0);
                    }
                    i6 = i7;
                }
                final ArrayList arrayList2 = arrayList;
                int m3380getMaxWidthimpl2 = Constraints.m3380getMaxWidthimpl(j);
                if (arrayList2.isEmpty()) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf(((Placeable) arrayList2.get(0)).getHeight());
                    int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                    if (1 <= lastIndex) {
                        while (true) {
                            int i8 = i4 + 1;
                            Integer valueOf2 = Integer.valueOf(((Placeable) arrayList2.get(i4)).getHeight());
                            if (valueOf2.compareTo(valueOf) > 0) {
                                valueOf = valueOf2;
                            }
                            if (i4 == lastIndex) {
                                break;
                            }
                            i4 = i8;
                        }
                    }
                }
                Intrinsics.checkNotNull(valueOf);
                return MeasureScope.DefaultImpls.layout$default(Layout, m3380getMaxWidthimpl2, valueOf.intValue(), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$ItemRow$2$measure$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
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
                        List<Placeable> list3 = arrayList2;
                        int i9 = i3;
                        int size2 = list3.size();
                        int i10 = 0;
                        int i11 = 0;
                        while (i10 < size2) {
                            int i12 = i10 + 1;
                            Placeable placeable = list3.get(i10);
                            Placeable.PlacementScope.place$default(layout, placeable, i11, 0, 0.0f, 4, null);
                            i11 += placeable.getWidth() + i9;
                            i10 = i12;
                        }
                    }
                }, 4, null);
            }
        };
        startRestartGroup.startReplaceableGroup(1376089394);
        ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
        Modifier.Companion companion = Modifier.INSTANCE;
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume = startRestartGroup.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        Density density = (Density) consume;
        ProvidableCompositionLocal<LayoutDirection> localLayoutDirection = CompositionLocalsKt.getLocalLayoutDirection();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume2 = startRestartGroup.consume(localLayoutDirection);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        LayoutDirection layoutDirection = (LayoutDirection) consume2;
        ProvidableCompositionLocal<ViewConfiguration> localViewConfiguration = CompositionLocalsKt.getLocalViewConfiguration();
        ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
        Object consume3 = startRestartGroup.consume(localViewConfiguration);
        ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
        ViewConfiguration viewConfiguration = (ViewConfiguration) consume3;
        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(companion);
        if (!(startRestartGroup.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        startRestartGroup.startReusableNode();
        if (startRestartGroup.getInserting()) {
            startRestartGroup.createNode(constructor);
        } else {
            startRestartGroup.useNode();
        }
        startRestartGroup.disableReusing();
        Composer m1115constructorimpl = Updater.m1115constructorimpl(startRestartGroup);
        Updater.m1122setimpl(m1115constructorimpl, measurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m1122setimpl(m1115constructorimpl, density, ComposeUiNode.INSTANCE.getSetDensity());
        Updater.m1122setimpl(m1115constructorimpl, layoutDirection, ComposeUiNode.INSTANCE.getSetLayoutDirection());
        Updater.m1122setimpl(m1115constructorimpl, viewConfiguration, ComposeUiNode.INSTANCE.getSetViewConfiguration());
        startRestartGroup.enableReusing();
        materializerOf.invoke(SkippableUpdater.m1106boximpl(SkippableUpdater.m1107constructorimpl(startRestartGroup)), startRestartGroup, 0);
        startRestartGroup.startReplaceableGroup(2058660585);
        startRestartGroup.startReplaceableGroup(-97970863);
        ComposerKt.sourceInformation(startRestartGroup, "C*447@17445L8:LazyGrid.kt#428nma");
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            list.get(i3).getFirst().invoke(startRestartGroup, 0);
        }
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endReplaceableGroup();
        startRestartGroup.endNode();
        startRestartGroup.endReplaceableGroup();
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyGridKt$ItemRow$3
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

            public final void invoke(Composer composer2, int i4) {
                LazyGridKt.ItemRow(i, horizontal, list, composer2, i2 | 1);
            }
        });
    }
}
