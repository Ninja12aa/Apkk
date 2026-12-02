package com.google.accompanist.flowlayout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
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
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* compiled from: Flow.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001ap\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\n\u0010\u0010\u001a\u00060\tj\u0002`\n2\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0013H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001av\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\b\u0002\u0010\b\u001a\u00060\tj\u0002`\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\f\b\u0002\u0010\u0010\u001a\u00060\tj\u0002`\n2\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0013H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001av\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\b\u0002\u0010\b\u001a\u00060\tj\u0002`\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\f2\f\b\u0002\u0010\u0010\u001a\u00060\tj\u0002`\n2\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\u00010\u0012¢\u0006\u0002\b\u0013H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u0018*\n\u0010\u001b\"\u00020\t2\u00020\t\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, d2 = {"Flow", "", "modifier", "Landroidx/compose/ui/Modifier;", "orientation", "Lcom/google/accompanist/flowlayout/LayoutOrientation;", "mainAxisSize", "Lcom/google/accompanist/flowlayout/SizeMode;", "mainAxisAlignment", "Lcom/google/accompanist/flowlayout/MainAxisAlignment;", "Lcom/google/accompanist/flowlayout/FlowMainAxisAlignment;", "mainAxisSpacing", "Landroidx/compose/ui/unit/Dp;", "crossAxisAlignment", "Lcom/google/accompanist/flowlayout/FlowCrossAxisAlignment;", "crossAxisSpacing", "lastLineMainAxisAlignment", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "Flow-F4y8cZ0", "(Landroidx/compose/ui/Modifier;Lcom/google/accompanist/flowlayout/LayoutOrientation;Lcom/google/accompanist/flowlayout/SizeMode;Lcom/google/accompanist/flowlayout/MainAxisAlignment;FLcom/google/accompanist/flowlayout/FlowCrossAxisAlignment;FLcom/google/accompanist/flowlayout/MainAxisAlignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "FlowColumn", "FlowColumn-07r0xoM", "(Landroidx/compose/ui/Modifier;Lcom/google/accompanist/flowlayout/SizeMode;Lcom/google/accompanist/flowlayout/MainAxisAlignment;FLcom/google/accompanist/flowlayout/FlowCrossAxisAlignment;FLcom/google/accompanist/flowlayout/MainAxisAlignment;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "FlowRow", "FlowRow-07r0xoM", "FlowMainAxisAlignment", "flowlayout_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FlowKt {
    /* JADX WARN: Removed duplicated region for block: B:104:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0076  */
    /* renamed from: FlowRow-07r0xoM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m4252FlowRow07r0xoM(Modifier modifier, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, float f, FlowCrossAxisAlignment flowCrossAxisAlignment, float f2, MainAxisAlignment mainAxisAlignment2, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        SizeMode sizeMode2;
        int i4;
        MainAxisAlignment mainAxisAlignment3;
        int i5;
        float f3;
        int i6;
        FlowCrossAxisAlignment flowCrossAxisAlignment2;
        int i7;
        float f4;
        MainAxisAlignment mainAxisAlignment4;
        SizeMode sizeMode3;
        MainAxisAlignment mainAxisAlignment5;
        float f5;
        float f6;
        FlowCrossAxisAlignment flowCrossAxisAlignment3;
        Modifier modifier2;
        final SizeMode sizeMode4;
        final MainAxisAlignment mainAxisAlignment6;
        final float f7;
        final FlowCrossAxisAlignment flowCrossAxisAlignment4;
        final float f8;
        final MainAxisAlignment mainAxisAlignment7;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        int i8;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-426773229);
        ComposerKt.sourceInformation(startRestartGroup, "C(FlowRow)P(7,5,4,6:c#ui.unit.Dp,1,2:c#ui.unit.Dp,3)");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            sizeMode2 = sizeMode;
            i3 |= startRestartGroup.changed(sizeMode2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                mainAxisAlignment3 = mainAxisAlignment;
                i3 |= startRestartGroup.changed(mainAxisAlignment3) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    f3 = f;
                    i3 |= startRestartGroup.changed(f3) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((i & 57344) == 0) {
                        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                        i3 |= startRestartGroup.changed(flowCrossAxisAlignment2) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            f4 = f2;
                        } else {
                            f4 = f2;
                            if ((i & Opcodes.ASM7) == 0) {
                                i3 |= startRestartGroup.changed(f4) ? 131072 : 65536;
                            }
                        }
                        if ((i & 3670016) == 0) {
                            i3 |= ((i2 & 64) == 0 && startRestartGroup.changed(mainAxisAlignment2)) ? 1048576 : 524288;
                        }
                        if ((i2 & 128) == 0) {
                            i8 = (i & 29360128) == 0 ? startRestartGroup.changed(content) ? 8388608 : 4194304 : 12582912;
                            if (((23967451 & i3) ^ 4793490) == 0 || !startRestartGroup.getSkipping()) {
                                startRestartGroup.startDefaults();
                                if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                    Modifier.Companion companion = i9 == 0 ? Modifier.INSTANCE : modifier;
                                    SizeMode sizeMode5 = i10 == 0 ? SizeMode.Wrap : sizeMode2;
                                    if (i4 != 0) {
                                        mainAxisAlignment3 = MainAxisAlignment.Start;
                                    }
                                    if (i5 != 0) {
                                        f3 = Dp.m3412constructorimpl(0);
                                    }
                                    if (i6 != 0) {
                                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                                    }
                                    if (i7 != 0) {
                                        f4 = Dp.m3412constructorimpl(0);
                                    }
                                    if ((i2 & 64) == 0) {
                                        i3 &= -3670017;
                                        sizeMode3 = sizeMode5;
                                        mainAxisAlignment5 = mainAxisAlignment3;
                                        mainAxisAlignment4 = mainAxisAlignment5;
                                    } else {
                                        mainAxisAlignment4 = mainAxisAlignment2;
                                        sizeMode3 = sizeMode5;
                                        mainAxisAlignment5 = mainAxisAlignment3;
                                    }
                                    f5 = f3;
                                    f6 = f4;
                                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                    modifier2 = companion;
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i3 &= -3670017;
                                    }
                                    mainAxisAlignment4 = mainAxisAlignment2;
                                    sizeMode3 = sizeMode2;
                                    mainAxisAlignment5 = mainAxisAlignment3;
                                    f5 = f3;
                                    f6 = f4;
                                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                    modifier2 = modifier;
                                }
                                startRestartGroup.endDefaults();
                                LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
                                int i11 = (i3 & 14) | 48;
                                int i12 = i3 << 3;
                                int i13 = i11 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & Opcodes.ASM7) | (i12 & 3670016) | (i12 & 29360128) | (i12 & 234881024);
                                sizeMode4 = sizeMode3;
                                mainAxisAlignment6 = mainAxisAlignment5;
                                f7 = f5;
                                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                                f8 = f6;
                                mainAxisAlignment7 = mainAxisAlignment4;
                                m4250FlowF4y8cZ0(modifier2, layoutOrientation, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i13);
                                modifier3 = modifier2;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                modifier3 = modifier;
                                mainAxisAlignment7 = mainAxisAlignment2;
                                sizeMode4 = sizeMode2;
                                mainAxisAlignment6 = mainAxisAlignment3;
                                f7 = f3;
                                f8 = f4;
                                flowCrossAxisAlignment4 = flowCrossAxisAlignment2;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup != null) {
                                return;
                            }
                            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$FlowRow$1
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

                                public final void invoke(Composer composer2, int i14) {
                                    FlowKt.m4252FlowRow07r0xoM(Modifier.this, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, composer2, i | 1, i2);
                                }
                            });
                            return;
                        }
                        i3 |= i8;
                        if (((23967451 & i3) ^ 4793490) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i2 & 64) == 0) {
                        }
                        f5 = f3;
                        f6 = f4;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier2 = companion;
                        startRestartGroup.endDefaults();
                        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
                        int i112 = (i3 & 14) | 48;
                        int i122 = i3 << 3;
                        int i132 = i112 | (i122 & 896) | (i122 & 7168) | (57344 & i122) | (i122 & Opcodes.ASM7) | (i122 & 3670016) | (i122 & 29360128) | (i122 & 234881024);
                        sizeMode4 = sizeMode3;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f7 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f8 = f6;
                        mainAxisAlignment7 = mainAxisAlignment4;
                        m4250FlowF4y8cZ0(modifier2, layoutOrientation2, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i132);
                        modifier3 = modifier2;
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    if ((i & 3670016) == 0) {
                    }
                    if ((i2 & 128) == 0) {
                    }
                    i3 |= i8;
                    if (((23967451 & i3) ^ 4793490) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if ((i2 & 64) == 0) {
                    }
                    f5 = f3;
                    f6 = f4;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier2 = companion;
                    startRestartGroup.endDefaults();
                    LayoutOrientation layoutOrientation22 = LayoutOrientation.Horizontal;
                    int i1122 = (i3 & 14) | 48;
                    int i1222 = i3 << 3;
                    int i1322 = i1122 | (i1222 & 896) | (i1222 & 7168) | (57344 & i1222) | (i1222 & Opcodes.ASM7) | (i1222 & 3670016) | (i1222 & 29360128) | (i1222 & 234881024);
                    sizeMode4 = sizeMode3;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f7 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f8 = f6;
                    mainAxisAlignment7 = mainAxisAlignment4;
                    m4250FlowF4y8cZ0(modifier2, layoutOrientation22, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i1322);
                    modifier3 = modifier2;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                f3 = f;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                if ((i & 3670016) == 0) {
                }
                if ((i2 & 128) == 0) {
                }
                i3 |= i8;
                if (((23967451 & i3) ^ 4793490) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if (i7 != 0) {
                }
                if ((i2 & 64) == 0) {
                }
                f5 = f3;
                f6 = f4;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier2 = companion;
                startRestartGroup.endDefaults();
                LayoutOrientation layoutOrientation222 = LayoutOrientation.Horizontal;
                int i11222 = (i3 & 14) | 48;
                int i12222 = i3 << 3;
                int i13222 = i11222 | (i12222 & 896) | (i12222 & 7168) | (57344 & i12222) | (i12222 & Opcodes.ASM7) | (i12222 & 3670016) | (i12222 & 29360128) | (i12222 & 234881024);
                sizeMode4 = sizeMode3;
                mainAxisAlignment6 = mainAxisAlignment5;
                f7 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f8 = f6;
                mainAxisAlignment7 = mainAxisAlignment4;
                m4250FlowF4y8cZ0(modifier2, layoutOrientation222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i13222);
                modifier3 = modifier2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            mainAxisAlignment3 = mainAxisAlignment;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            f3 = f;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            if ((i & 3670016) == 0) {
            }
            if ((i2 & 128) == 0) {
            }
            i3 |= i8;
            if (((23967451 & i3) ^ 4793490) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if ((i2 & 64) == 0) {
            }
            f5 = f3;
            f6 = f4;
            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
            modifier2 = companion;
            startRestartGroup.endDefaults();
            LayoutOrientation layoutOrientation2222 = LayoutOrientation.Horizontal;
            int i112222 = (i3 & 14) | 48;
            int i122222 = i3 << 3;
            int i132222 = i112222 | (i122222 & 896) | (i122222 & 7168) | (57344 & i122222) | (i122222 & Opcodes.ASM7) | (i122222 & 3670016) | (i122222 & 29360128) | (i122222 & 234881024);
            sizeMode4 = sizeMode3;
            mainAxisAlignment6 = mainAxisAlignment5;
            f7 = f5;
            flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
            f8 = f6;
            mainAxisAlignment7 = mainAxisAlignment4;
            m4250FlowF4y8cZ0(modifier2, layoutOrientation2222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i132222);
            modifier3 = modifier2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        sizeMode2 = sizeMode;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        mainAxisAlignment3 = mainAxisAlignment;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        f3 = f;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        if ((i & 3670016) == 0) {
        }
        if ((i2 & 128) == 0) {
        }
        i3 |= i8;
        if (((23967451 & i3) ^ 4793490) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        f5 = f3;
        f6 = f4;
        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
        modifier2 = companion;
        startRestartGroup.endDefaults();
        LayoutOrientation layoutOrientation22222 = LayoutOrientation.Horizontal;
        int i1122222 = (i3 & 14) | 48;
        int i1222222 = i3 << 3;
        int i1322222 = i1122222 | (i1222222 & 896) | (i1222222 & 7168) | (57344 & i1222222) | (i1222222 & Opcodes.ASM7) | (i1222222 & 3670016) | (i1222222 & 29360128) | (i1222222 & 234881024);
        sizeMode4 = sizeMode3;
        mainAxisAlignment6 = mainAxisAlignment5;
        f7 = f5;
        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
        f8 = f6;
        mainAxisAlignment7 = mainAxisAlignment4;
        m4250FlowF4y8cZ0(modifier2, layoutOrientation22222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i1322222);
        modifier3 = modifier2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0076  */
    /* renamed from: FlowColumn-07r0xoM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m4251FlowColumn07r0xoM(Modifier modifier, SizeMode sizeMode, MainAxisAlignment mainAxisAlignment, float f, FlowCrossAxisAlignment flowCrossAxisAlignment, float f2, MainAxisAlignment mainAxisAlignment2, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        int i3;
        SizeMode sizeMode2;
        int i4;
        MainAxisAlignment mainAxisAlignment3;
        int i5;
        float f3;
        int i6;
        FlowCrossAxisAlignment flowCrossAxisAlignment2;
        int i7;
        float f4;
        MainAxisAlignment mainAxisAlignment4;
        SizeMode sizeMode3;
        MainAxisAlignment mainAxisAlignment5;
        float f5;
        float f6;
        FlowCrossAxisAlignment flowCrossAxisAlignment3;
        Modifier modifier2;
        final SizeMode sizeMode4;
        final MainAxisAlignment mainAxisAlignment6;
        final float f7;
        final FlowCrossAxisAlignment flowCrossAxisAlignment4;
        final float f8;
        final MainAxisAlignment mainAxisAlignment7;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        int i8;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1391954975);
        ComposerKt.sourceInformation(startRestartGroup, "C(FlowColumn)P(7,5,4,6:c#ui.unit.Dp,1,2:c#ui.unit.Dp,3)");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            sizeMode2 = sizeMode;
            i3 |= startRestartGroup.changed(sizeMode2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 896) == 0) {
                mainAxisAlignment3 = mainAxisAlignment;
                i3 |= startRestartGroup.changed(mainAxisAlignment3) ? 256 : 128;
                i5 = i2 & 8;
                if (i5 != 0) {
                    i3 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                } else if ((i & 7168) == 0) {
                    f3 = f;
                    i3 |= startRestartGroup.changed(f3) ? 2048 : 1024;
                    i6 = i2 & 16;
                    if (i6 == 0) {
                        i3 |= CpioConstants.C_ISBLK;
                    } else if ((i & 57344) == 0) {
                        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                        i3 |= startRestartGroup.changed(flowCrossAxisAlignment2) ? 16384 : 8192;
                        i7 = i2 & 32;
                        if (i7 != 0) {
                            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            f4 = f2;
                        } else {
                            f4 = f2;
                            if ((i & Opcodes.ASM7) == 0) {
                                i3 |= startRestartGroup.changed(f4) ? 131072 : 65536;
                            }
                        }
                        if ((i & 3670016) == 0) {
                            i3 |= ((i2 & 64) == 0 && startRestartGroup.changed(mainAxisAlignment2)) ? 1048576 : 524288;
                        }
                        if ((i2 & 128) == 0) {
                            i8 = (i & 29360128) == 0 ? startRestartGroup.changed(content) ? 8388608 : 4194304 : 12582912;
                            if (((23967451 & i3) ^ 4793490) == 0 || !startRestartGroup.getSkipping()) {
                                startRestartGroup.startDefaults();
                                if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                    Modifier.Companion companion = i9 == 0 ? Modifier.INSTANCE : modifier;
                                    SizeMode sizeMode5 = i10 == 0 ? SizeMode.Wrap : sizeMode2;
                                    if (i4 != 0) {
                                        mainAxisAlignment3 = MainAxisAlignment.Start;
                                    }
                                    if (i5 != 0) {
                                        f3 = Dp.m3412constructorimpl(0);
                                    }
                                    if (i6 != 0) {
                                        flowCrossAxisAlignment2 = FlowCrossAxisAlignment.Start;
                                    }
                                    if (i7 != 0) {
                                        f4 = Dp.m3412constructorimpl(0);
                                    }
                                    if ((i2 & 64) == 0) {
                                        i3 &= -3670017;
                                        sizeMode3 = sizeMode5;
                                        mainAxisAlignment5 = mainAxisAlignment3;
                                        mainAxisAlignment4 = mainAxisAlignment5;
                                    } else {
                                        mainAxisAlignment4 = mainAxisAlignment2;
                                        sizeMode3 = sizeMode5;
                                        mainAxisAlignment5 = mainAxisAlignment3;
                                    }
                                    f5 = f3;
                                    f6 = f4;
                                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                    modifier2 = companion;
                                } else {
                                    startRestartGroup.skipToGroupEnd();
                                    if ((i2 & 64) != 0) {
                                        i3 &= -3670017;
                                    }
                                    mainAxisAlignment4 = mainAxisAlignment2;
                                    sizeMode3 = sizeMode2;
                                    mainAxisAlignment5 = mainAxisAlignment3;
                                    f5 = f3;
                                    f6 = f4;
                                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                                    modifier2 = modifier;
                                }
                                startRestartGroup.endDefaults();
                                LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
                                int i11 = (i3 & 14) | 48;
                                int i12 = i3 << 3;
                                int i13 = i11 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (i12 & Opcodes.ASM7) | (i12 & 3670016) | (i12 & 29360128) | (i12 & 234881024);
                                sizeMode4 = sizeMode3;
                                mainAxisAlignment6 = mainAxisAlignment5;
                                f7 = f5;
                                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                                f8 = f6;
                                mainAxisAlignment7 = mainAxisAlignment4;
                                m4250FlowF4y8cZ0(modifier2, layoutOrientation, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i13);
                                modifier3 = modifier2;
                            } else {
                                startRestartGroup.skipToGroupEnd();
                                modifier3 = modifier;
                                mainAxisAlignment7 = mainAxisAlignment2;
                                sizeMode4 = sizeMode2;
                                mainAxisAlignment6 = mainAxisAlignment3;
                                f7 = f3;
                                f8 = f4;
                                flowCrossAxisAlignment4 = flowCrossAxisAlignment2;
                            }
                            endRestartGroup = startRestartGroup.endRestartGroup();
                            if (endRestartGroup != null) {
                                return;
                            }
                            endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$FlowColumn$1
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

                                public final void invoke(Composer composer2, int i14) {
                                    FlowKt.m4251FlowColumn07r0xoM(Modifier.this, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, composer2, i | 1, i2);
                                }
                            });
                            return;
                        }
                        i3 |= i8;
                        if (((23967451 & i3) ^ 4793490) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i4 != 0) {
                        }
                        if (i5 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if ((i2 & 64) == 0) {
                        }
                        f5 = f3;
                        f6 = f4;
                        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                        modifier2 = companion;
                        startRestartGroup.endDefaults();
                        LayoutOrientation layoutOrientation2 = LayoutOrientation.Vertical;
                        int i112 = (i3 & 14) | 48;
                        int i122 = i3 << 3;
                        int i132 = i112 | (i122 & 896) | (i122 & 7168) | (57344 & i122) | (i122 & Opcodes.ASM7) | (i122 & 3670016) | (i122 & 29360128) | (i122 & 234881024);
                        sizeMode4 = sizeMode3;
                        mainAxisAlignment6 = mainAxisAlignment5;
                        f7 = f5;
                        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                        f8 = f6;
                        mainAxisAlignment7 = mainAxisAlignment4;
                        m4250FlowF4y8cZ0(modifier2, layoutOrientation2, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i132);
                        modifier3 = modifier2;
                        endRestartGroup = startRestartGroup.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    i7 = i2 & 32;
                    if (i7 != 0) {
                    }
                    if ((i & 3670016) == 0) {
                    }
                    if ((i2 & 128) == 0) {
                    }
                    i3 |= i8;
                    if (((23967451 & i3) ^ 4793490) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if ((i2 & 64) == 0) {
                    }
                    f5 = f3;
                    f6 = f4;
                    flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                    modifier2 = companion;
                    startRestartGroup.endDefaults();
                    LayoutOrientation layoutOrientation22 = LayoutOrientation.Vertical;
                    int i1122 = (i3 & 14) | 48;
                    int i1222 = i3 << 3;
                    int i1322 = i1122 | (i1222 & 896) | (i1222 & 7168) | (57344 & i1222) | (i1222 & Opcodes.ASM7) | (i1222 & 3670016) | (i1222 & 29360128) | (i1222 & 234881024);
                    sizeMode4 = sizeMode3;
                    mainAxisAlignment6 = mainAxisAlignment5;
                    f7 = f5;
                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                    f8 = f6;
                    mainAxisAlignment7 = mainAxisAlignment4;
                    m4250FlowF4y8cZ0(modifier2, layoutOrientation22, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i1322);
                    modifier3 = modifier2;
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                f3 = f;
                i6 = i2 & 16;
                if (i6 == 0) {
                }
                flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                i7 = i2 & 32;
                if (i7 != 0) {
                }
                if ((i & 3670016) == 0) {
                }
                if ((i2 & 128) == 0) {
                }
                i3 |= i8;
                if (((23967451 & i3) ^ 4793490) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if (i7 != 0) {
                }
                if ((i2 & 64) == 0) {
                }
                f5 = f3;
                f6 = f4;
                flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
                modifier2 = companion;
                startRestartGroup.endDefaults();
                LayoutOrientation layoutOrientation222 = LayoutOrientation.Vertical;
                int i11222 = (i3 & 14) | 48;
                int i12222 = i3 << 3;
                int i13222 = i11222 | (i12222 & 896) | (i12222 & 7168) | (57344 & i12222) | (i12222 & Opcodes.ASM7) | (i12222 & 3670016) | (i12222 & 29360128) | (i12222 & 234881024);
                sizeMode4 = sizeMode3;
                mainAxisAlignment6 = mainAxisAlignment5;
                f7 = f5;
                flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                f8 = f6;
                mainAxisAlignment7 = mainAxisAlignment4;
                m4250FlowF4y8cZ0(modifier2, layoutOrientation222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i13222);
                modifier3 = modifier2;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            mainAxisAlignment3 = mainAxisAlignment;
            i5 = i2 & 8;
            if (i5 != 0) {
            }
            f3 = f;
            i6 = i2 & 16;
            if (i6 == 0) {
            }
            flowCrossAxisAlignment2 = flowCrossAxisAlignment;
            i7 = i2 & 32;
            if (i7 != 0) {
            }
            if ((i & 3670016) == 0) {
            }
            if ((i2 & 128) == 0) {
            }
            i3 |= i8;
            if (((23967451 & i3) ^ 4793490) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if ((i2 & 64) == 0) {
            }
            f5 = f3;
            f6 = f4;
            flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
            modifier2 = companion;
            startRestartGroup.endDefaults();
            LayoutOrientation layoutOrientation2222 = LayoutOrientation.Vertical;
            int i112222 = (i3 & 14) | 48;
            int i122222 = i3 << 3;
            int i132222 = i112222 | (i122222 & 896) | (i122222 & 7168) | (57344 & i122222) | (i122222 & Opcodes.ASM7) | (i122222 & 3670016) | (i122222 & 29360128) | (i122222 & 234881024);
            sizeMode4 = sizeMode3;
            mainAxisAlignment6 = mainAxisAlignment5;
            f7 = f5;
            flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
            f8 = f6;
            mainAxisAlignment7 = mainAxisAlignment4;
            m4250FlowF4y8cZ0(modifier2, layoutOrientation2222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i132222);
            modifier3 = modifier2;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        sizeMode2 = sizeMode;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        mainAxisAlignment3 = mainAxisAlignment;
        i5 = i2 & 8;
        if (i5 != 0) {
        }
        f3 = f;
        i6 = i2 & 16;
        if (i6 == 0) {
        }
        flowCrossAxisAlignment2 = flowCrossAxisAlignment;
        i7 = i2 & 32;
        if (i7 != 0) {
        }
        if ((i & 3670016) == 0) {
        }
        if ((i2 & 128) == 0) {
        }
        i3 |= i8;
        if (((23967451 & i3) ^ 4793490) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        f5 = f3;
        f6 = f4;
        flowCrossAxisAlignment3 = flowCrossAxisAlignment2;
        modifier2 = companion;
        startRestartGroup.endDefaults();
        LayoutOrientation layoutOrientation22222 = LayoutOrientation.Vertical;
        int i1122222 = (i3 & 14) | 48;
        int i1222222 = i3 << 3;
        int i1322222 = i1122222 | (i1222222 & 896) | (i1222222 & 7168) | (57344 & i1222222) | (i1222222 & Opcodes.ASM7) | (i1222222 & 3670016) | (i1222222 & 29360128) | (i1222222 & 234881024);
        sizeMode4 = sizeMode3;
        mainAxisAlignment6 = mainAxisAlignment5;
        f7 = f5;
        flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
        f8 = f6;
        mainAxisAlignment7 = mainAxisAlignment4;
        m4250FlowF4y8cZ0(modifier2, layoutOrientation22222, sizeMode4, mainAxisAlignment6, f7, flowCrossAxisAlignment4, f8, mainAxisAlignment7, content, startRestartGroup, i1322222);
        modifier3 = modifier2;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Flow-F4y8cZ0, reason: not valid java name */
    public static final void m4250FlowF4y8cZ0(final Modifier modifier, final LayoutOrientation layoutOrientation, final SizeMode sizeMode, final MainAxisAlignment mainAxisAlignment, final float f, final FlowCrossAxisAlignment flowCrossAxisAlignment, final float f2, final MainAxisAlignment mainAxisAlignment2, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer startRestartGroup = composer.startRestartGroup(1107216104);
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= startRestartGroup.changed(layoutOrientation) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= startRestartGroup.changed(sizeMode) ? 256 : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= startRestartGroup.changed(mainAxisAlignment) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= startRestartGroup.changed(f) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= startRestartGroup.changed(flowCrossAxisAlignment) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= startRestartGroup.changed(f2) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= startRestartGroup.changed(mainAxisAlignment2) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i2 |= startRestartGroup.changed(function2) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
        }
        if (((191739611 & i2) ^ 38347922) != 0 || !startRestartGroup.getSkipping()) {
            MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$1
                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i3) {
                    return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i3);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i3) {
                    return MeasurePolicy.DefaultImpls.maxIntrinsicWidth(this, intrinsicMeasureScope, list, i3);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i3) {
                    return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i3);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i3) {
                    return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i3);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* renamed from: measure-3p2s80s */
                public final MeasureResult mo55measure3p2s80s(final MeasureScope Layout, List<? extends Measurable> measurables, long j) {
                    long Constraints$default;
                    int max;
                    Ref.IntRef intRef;
                    Ref.IntRef intRef2;
                    ArrayList arrayList;
                    ArrayList arrayList2;
                    int Flow_F4y8cZ0$mainAxisSize;
                    int Flow_F4y8cZ0$crossAxisSize;
                    Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                    final ArrayList arrayList3 = new ArrayList();
                    final ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    Ref.IntRef intRef3 = new Ref.IntRef();
                    Ref.IntRef intRef4 = new Ref.IntRef();
                    ArrayList arrayList6 = new ArrayList();
                    Ref.IntRef intRef5 = new Ref.IntRef();
                    Ref.IntRef intRef6 = new Ref.IntRef();
                    OrientationIndependentConstraints orientationIndependentConstraints = new OrientationIndependentConstraints(j, LayoutOrientation.this, null);
                    if (LayoutOrientation.this == LayoutOrientation.Horizontal) {
                        Constraints$default = ConstraintsKt.Constraints$default(0, orientationIndependentConstraints.getMainAxisMax(), 0, 0, 13, null);
                    } else {
                        Constraints$default = ConstraintsKt.Constraints$default(0, 0, 0, orientationIndependentConstraints.getMainAxisMax(), 7, null);
                    }
                    long j2 = Constraints$default;
                    Iterator<? extends Measurable> it = measurables.iterator();
                    while (it.hasNext()) {
                        Placeable mo2835measureBRTryo0 = it.next().mo2835measureBRTryo0(j2);
                        long j3 = j2;
                        OrientationIndependentConstraints orientationIndependentConstraints2 = orientationIndependentConstraints;
                        Ref.IntRef intRef7 = intRef6;
                        if (measure_3p2s80s$canAddToCurrentSequence(arrayList6, intRef5, Layout, f, orientationIndependentConstraints, LayoutOrientation.this, mo2835measureBRTryo0)) {
                            intRef = intRef5;
                            intRef2 = intRef4;
                            arrayList = arrayList5;
                            arrayList2 = arrayList6;
                        } else {
                            intRef = intRef5;
                            ArrayList arrayList7 = arrayList5;
                            arrayList = arrayList5;
                            arrayList2 = arrayList6;
                            intRef2 = intRef4;
                            measure_3p2s80s$startNewSequence(arrayList3, intRef4, Layout, f2, arrayList6, arrayList4, intRef7, arrayList7, intRef3, intRef);
                        }
                        Ref.IntRef intRef8 = intRef;
                        if (!arrayList2.isEmpty()) {
                            intRef8.element += Layout.mo320roundToPx0680j_4(f);
                        }
                        arrayList2.add(mo2835measureBRTryo0);
                        int i3 = intRef8.element;
                        Flow_F4y8cZ0$mainAxisSize = FlowKt.Flow_F4y8cZ0$mainAxisSize(mo2835measureBRTryo0, LayoutOrientation.this);
                        intRef8.element = i3 + Flow_F4y8cZ0$mainAxisSize;
                        intRef6 = intRef7;
                        int i4 = intRef6.element;
                        Flow_F4y8cZ0$crossAxisSize = FlowKt.Flow_F4y8cZ0$crossAxisSize(mo2835measureBRTryo0, LayoutOrientation.this);
                        intRef6.element = Math.max(i4, Flow_F4y8cZ0$crossAxisSize);
                        intRef5 = intRef8;
                        arrayList6 = arrayList2;
                        arrayList5 = arrayList;
                        orientationIndependentConstraints = orientationIndependentConstraints2;
                        j2 = j3;
                        intRef4 = intRef2;
                    }
                    OrientationIndependentConstraints orientationIndependentConstraints3 = orientationIndependentConstraints;
                    Ref.IntRef intRef9 = intRef4;
                    final ArrayList arrayList8 = arrayList5;
                    Ref.IntRef intRef10 = intRef5;
                    ArrayList arrayList9 = arrayList6;
                    if (!arrayList9.isEmpty()) {
                        measure_3p2s80s$startNewSequence(arrayList3, intRef9, Layout, f2, arrayList9, arrayList4, intRef6, arrayList8, intRef3, intRef10);
                    }
                    if (orientationIndependentConstraints3.getMainAxisMax() != Integer.MAX_VALUE && sizeMode == SizeMode.Expand) {
                        max = orientationIndependentConstraints3.getMainAxisMax();
                    } else {
                        max = Math.max(intRef3.element, orientationIndependentConstraints3.getMainAxisMin());
                    }
                    final int i5 = max;
                    int max2 = Math.max(intRef9.element, orientationIndependentConstraints3.getCrossAxisMin());
                    int i6 = LayoutOrientation.this == LayoutOrientation.Horizontal ? i5 : max2;
                    int i7 = LayoutOrientation.this == LayoutOrientation.Horizontal ? max2 : i5;
                    final float f3 = f;
                    final MainAxisAlignment mainAxisAlignment3 = mainAxisAlignment;
                    final MainAxisAlignment mainAxisAlignment4 = mainAxisAlignment2;
                    final LayoutOrientation layoutOrientation2 = LayoutOrientation.this;
                    final FlowCrossAxisAlignment flowCrossAxisAlignment2 = flowCrossAxisAlignment;
                    return MeasureScope.DefaultImpls.layout$default(Layout, i6, i7, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$1$measure$1

                        /* compiled from: Flow.kt */
                        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                        /* loaded from: classes3.dex */
                        public /* synthetic */ class WhenMappings {
                            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                            static {
                                int[] iArr = new int[FlowCrossAxisAlignment.values().length];
                                iArr[FlowCrossAxisAlignment.Start.ordinal()] = 1;
                                iArr[FlowCrossAxisAlignment.End.ordinal()] = 2;
                                iArr[FlowCrossAxisAlignment.Center.ordinal()] = 3;
                                $EnumSwitchMapping$0 = iArr;
                            }
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            Arrangement.Vertical arrangement;
                            boolean z;
                            int i8;
                            List<Integer> list;
                            FlowCrossAxisAlignment flowCrossAxisAlignment3;
                            int i9;
                            List<Integer> list2;
                            int Flow_F4y8cZ0$crossAxisSize2;
                            int Flow_F4y8cZ0$crossAxisSize3;
                            int Flow_F4y8cZ0$mainAxisSize2;
                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                            List<List<Placeable>> list3 = arrayList3;
                            MeasureScope measureScope = Layout;
                            float f4 = f3;
                            MainAxisAlignment mainAxisAlignment5 = mainAxisAlignment3;
                            MainAxisAlignment mainAxisAlignment6 = mainAxisAlignment4;
                            LayoutOrientation layoutOrientation3 = layoutOrientation2;
                            int i10 = i5;
                            FlowCrossAxisAlignment flowCrossAxisAlignment4 = flowCrossAxisAlignment2;
                            List<Integer> list4 = arrayList4;
                            List<Integer> list5 = arrayList8;
                            int i11 = 0;
                            for (Object obj : list3) {
                                int i12 = i11 + 1;
                                if (i11 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                List list6 = (List) obj;
                                int size = list6.size();
                                int[] iArr = new int[size];
                                int i13 = 0;
                                while (i13 < size) {
                                    Flow_F4y8cZ0$mainAxisSize2 = FlowKt.Flow_F4y8cZ0$mainAxisSize((Placeable) list6.get(i13), layoutOrientation3);
                                    List<Integer> list7 = list5;
                                    iArr[i13] = Flow_F4y8cZ0$mainAxisSize2 + (i13 < CollectionsKt.getLastIndex(list6) ? measureScope.mo320roundToPx0680j_4(f4) : 0);
                                    i13++;
                                    list5 = list7;
                                }
                                List<Integer> list8 = list5;
                                if (i11 < CollectionsKt.getLastIndex(list3)) {
                                    arrangement = mainAxisAlignment5.getArrangement();
                                } else {
                                    arrangement = mainAxisAlignment6.getArrangement();
                                }
                                int[] iArr2 = new int[size];
                                for (int i14 = 0; i14 < size; i14++) {
                                    iArr2[i14] = 0;
                                }
                                arrangement.arrange(measureScope, i10, iArr, iArr2);
                                int i15 = 0;
                                for (Object obj2 : list6) {
                                    int i16 = i15 + 1;
                                    if (i15 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    Placeable placeable = (Placeable) obj2;
                                    int i17 = WhenMappings.$EnumSwitchMapping$0[flowCrossAxisAlignment4.ordinal()];
                                    if (i17 == 1) {
                                        z = false;
                                        i8 = 0;
                                    } else if (i17 == 2) {
                                        z = false;
                                        int intValue = list4.get(i11).intValue();
                                        Flow_F4y8cZ0$crossAxisSize2 = FlowKt.Flow_F4y8cZ0$crossAxisSize(placeable, layoutOrientation3);
                                        i8 = intValue - Flow_F4y8cZ0$crossAxisSize2;
                                    } else {
                                        if (i17 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        Alignment center = Alignment.INSTANCE.getCenter();
                                        long m3577getZeroYbymL2g = IntSize.INSTANCE.m3577getZeroYbymL2g();
                                        int intValue2 = list4.get(i11).intValue();
                                        Flow_F4y8cZ0$crossAxisSize3 = FlowKt.Flow_F4y8cZ0$crossAxisSize(placeable, layoutOrientation3);
                                        int i18 = intValue2 - Flow_F4y8cZ0$crossAxisSize3;
                                        z = false;
                                        i8 = IntOffset.m3531getYimpl(center.mo1134alignKFBX0sM(m3577getZeroYbymL2g, IntSizeKt.IntSize(0, i18), LayoutDirection.Ltr));
                                    }
                                    if (layoutOrientation3 == LayoutOrientation.Horizontal) {
                                        int i19 = iArr2[i15];
                                        List<Integer> list9 = list8;
                                        list = list4;
                                        flowCrossAxisAlignment3 = flowCrossAxisAlignment4;
                                        Placeable.PlacementScope.place$default(layout, placeable, i19, list9.get(i11).intValue() + i8, 0.0f, 4, null);
                                        i9 = i11;
                                        list2 = list9;
                                    } else {
                                        list = list4;
                                        int i20 = i11;
                                        List<Integer> list10 = list8;
                                        flowCrossAxisAlignment3 = flowCrossAxisAlignment4;
                                        i9 = i20;
                                        list2 = list10;
                                        Placeable.PlacementScope.place$default(layout, placeable, list10.get(i20).intValue() + i8, iArr2[i15], 0.0f, 4, null);
                                    }
                                    flowCrossAxisAlignment4 = flowCrossAxisAlignment3;
                                    i15 = i16;
                                    list4 = list;
                                    i11 = i9;
                                    list8 = list2;
                                }
                                i11 = i12;
                                list5 = list8;
                            }
                        }
                    }, 4, null);
                }

                private static final boolean measure_3p2s80s$canAddToCurrentSequence(List<Placeable> list, Ref.IntRef intRef, MeasureScope measureScope, float f3, OrientationIndependentConstraints orientationIndependentConstraints, LayoutOrientation layoutOrientation2, Placeable placeable) {
                    int Flow_F4y8cZ0$mainAxisSize;
                    if (!list.isEmpty()) {
                        int i3 = intRef.element + measureScope.mo320roundToPx0680j_4(f3);
                        Flow_F4y8cZ0$mainAxisSize = FlowKt.Flow_F4y8cZ0$mainAxisSize(placeable, layoutOrientation2);
                        if (i3 + Flow_F4y8cZ0$mainAxisSize > orientationIndependentConstraints.getMainAxisMax()) {
                            return false;
                        }
                    }
                    return true;
                }

                private static final void measure_3p2s80s$startNewSequence(List<List<Placeable>> list, Ref.IntRef intRef, MeasureScope measureScope, float f3, List<Placeable> list2, List<Integer> list3, Ref.IntRef intRef2, List<Integer> list4, Ref.IntRef intRef3, Ref.IntRef intRef4) {
                    List<List<Placeable>> list5 = list;
                    if (!list5.isEmpty()) {
                        intRef.element += measureScope.mo320roundToPx0680j_4(f3);
                    }
                    list5.add(CollectionsKt.toList(list2));
                    list3.add(Integer.valueOf(intRef2.element));
                    list4.add(Integer.valueOf(intRef.element));
                    intRef.element += intRef2.element;
                    intRef3.element = Math.max(intRef3.element, intRef4.element);
                    list2.clear();
                    intRef4.element = 0;
                    intRef2.element = 0;
                }
            };
            startRestartGroup.startReplaceableGroup(1376089394);
            ComposerKt.sourceInformation(startRestartGroup, "C(Layout)P(!1,2)72@2847L7,73@2902L7,74@2961L7,75@2973L460:Layout.kt#80mrfh");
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> materializerOf = LayoutKt.materializerOf(modifier);
            int i3 = (((((i2 << 3) & 112) | ((i2 >> 24) & 14)) << 9) & 7168) | 6;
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
            function2.invoke(startRestartGroup, Integer.valueOf((i3 >> 9) & 14));
            startRestartGroup.endReplaceableGroup();
            startRestartGroup.endNode();
            startRestartGroup.endReplaceableGroup();
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.google.accompanist.flowlayout.FlowKt$Flow$2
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
                FlowKt.m4250FlowF4y8cZ0(Modifier.this, layoutOrientation, sizeMode, mainAxisAlignment, f, flowCrossAxisAlignment, f2, mainAxisAlignment2, function2, composer2, i | 1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Flow_F4y8cZ0$mainAxisSize(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getWidth() : placeable.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Flow_F4y8cZ0$crossAxisSize(Placeable placeable, LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? placeable.getHeight() : placeable.getWidth();
    }
}
