package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeLayoutKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: Scaffold.kt */
@Metadata(d1 = {"\u0000x\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¢\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0013\b\u0002\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0002\b\u00102\u0013\b\u0002\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00192 \b\u0002\u0010\u001a\u001a\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0013¢\u0006\u0002\b\u0010¢\u0006\u0002\b\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0002\b\u0010H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*\u001a\u008a\u0001\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u00172\u0011\u0010\u000e\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\t0\u0013¢\u0006\u0002\b\u00102\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\u0011\u0010/\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u00102\u0011\u0010\u0011\u001a\r\u0012\u0004\u0012\u00020\t0\u000f¢\u0006\u0002\b\u0010H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101\u001a!\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u00020\u0014H\u0007¢\u0006\u0002\u00106\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\"\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u00067"}, d2 = {"FabSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "LocalFabPlacement", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material/FabPlacement;", "getLocalFabPlacement", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "Scaffold", "", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material/ScaffoldState;", "topBar", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "bottomBar", "snackbarHost", "Lkotlin/Function1;", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "isFloatingActionButtonDocked", "", "drawerContent", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "drawerGesturesEnabled", "drawerShape", "Landroidx/compose/ui/graphics/Shape;", "drawerElevation", "drawerBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "Scaffold-27mzLpw", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material/ScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "ScaffoldLayout", "isFabDocked", "fabPosition", "snackbar", "fab", "ScaffoldLayout-MDYNRJg", "(ZILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "rememberScaffoldState", "drawerState", "Landroidx/compose/material/DrawerState;", "snackbarHostState", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/ScaffoldState;", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ScaffoldKt {
    private static final ProvidableCompositionLocal<FabPlacement> LocalFabPlacement = CompositionLocalKt.staticCompositionLocalOf(new Function0<FabPlacement>() { // from class: androidx.compose.material.ScaffoldKt$LocalFabPlacement$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FabPlacement invoke() {
            return null;
        }
    });
    private static final float FabSpacing = Dp.m3412constructorimpl(16);

    public static final ScaffoldState rememberScaffoldState(DrawerState drawerState, SnackbarHostState snackbarHostState, Composer composer, int i, int i2) {
        composer.startReplaceableGroup(-1962071859);
        ComposerKt.sourceInformation(composer, "C(rememberScaffoldState)62@2223L39,63@2307L32,64@2359L62:Scaffold.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            drawerState = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i2 & 2) != 0) {
            composer.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new SnackbarHostState();
                composer.updateRememberedValue(rememberedValue);
            }
            composer.endReplaceableGroup();
            snackbarHostState = (SnackbarHostState) rememberedValue;
        }
        composer.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(composer, "C(remember):Composables.kt#9igjgp");
        Object rememberedValue2 = composer.rememberedValue();
        if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new ScaffoldState(drawerState, snackbarHostState);
            composer.updateRememberedValue(rememberedValue2);
        }
        composer.endReplaceableGroup();
        ScaffoldState scaffoldState = (ScaffoldState) rememberedValue2;
        composer.endReplaceableGroup();
        return scaffoldState;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01bd, code lost:
    
        if (r0.changed(r53) == false) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01d7, code lost:
    
        if (r0.changed(r55) == false) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x023f  */
    /* renamed from: Scaffold-27mzLpw, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m992Scaffold27mzLpw(Modifier modifier, ScaffoldState scaffoldState, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function23, int i, boolean z, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, boolean z2, Shape shape, float f, long j, long j2, long j3, long j4, long j5, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        long j6;
        Modifier modifier2;
        ScaffoldState scaffoldState2;
        Function2<? super Composer, ? super Integer, Unit> m843getLambda1$material_release;
        Function2<? super Composer, ? super Integer, Unit> m844getLambda2$material_release;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> m845getLambda3$material_release;
        Function2<? super Composer, ? super Integer, Unit> m846getLambda4$material_release;
        boolean z3;
        CornerBasedShape cornerBasedShape;
        Shape shape2;
        boolean z4;
        int i16;
        long j7;
        long j8;
        long j9;
        int i17;
        long j10;
        long j11;
        boolean z5;
        long j12;
        long j13;
        int i18;
        long j14;
        final Modifier modifier3;
        ScaffoldState scaffoldState3;
        Shape shape3;
        long j15;
        float f2;
        int i19;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function33;
        ScaffoldState scaffoldState4;
        final ScaffoldState scaffoldState5;
        final Function2<? super Composer, ? super Integer, Unit> function25;
        final int i20;
        final float f3;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function34;
        final boolean z6;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final Shape shape4;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function35;
        final boolean z7;
        ScopeUpdateScope endRestartGroup;
        int i21;
        int i22;
        int i23;
        int i24;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1013849884);
        ComposerKt.sourceInformation(startRestartGroup, "C(Scaffold)P(14,15,17,1,16,11,12:c#material.FabPosition,13,5,8,10,7:c#ui.unit.Dp,4:c#ui.graphics.Color,6:c#ui.graphics.Color,9:c#ui.graphics.Color,0:c#ui.graphics.Color,3:c#ui.graphics.Color)159@7060L23,168@7570L6,170@7685L6,171@7733L38,172@7818L10,173@7873L6,174@7918L32:Scaffold.kt#jmzs0o");
        int i25 = i4 & 1;
        if (i25 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i5 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            if ((i4 & 2) == 0 && startRestartGroup.changed(scaffoldState)) {
                i24 = 32;
                i5 |= i24;
            }
            i24 = 16;
            i5 |= i24;
        }
        int i26 = i4 & 4;
        if (i26 != 0) {
            i5 |= 384;
        } else if ((i2 & 896) == 0) {
            i5 |= startRestartGroup.changed(function2) ? 256 : 128;
            i6 = i4 & 8;
            int i27 = 2048;
            if (i6 == 0) {
                i5 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i5 |= startRestartGroup.changed(function22) ? 2048 : 1024;
                i7 = i4 & 16;
                int i28 = 16384;
                if (i7 != 0) {
                    i5 |= CpioConstants.C_ISBLK;
                } else if ((i2 & 57344) == 0) {
                    i5 |= startRestartGroup.changed(function3) ? 16384 : 8192;
                }
                i8 = i4 & 32;
                if (i8 != 0) {
                    i5 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    function24 = function23;
                } else {
                    function24 = function23;
                    if ((i2 & Opcodes.ASM7) == 0) {
                        i5 |= startRestartGroup.changed(function24) ? 131072 : 65536;
                    }
                }
                i9 = i4 & 64;
                if (i9 != 0) {
                    i5 |= 1572864;
                    i10 = i;
                } else {
                    i10 = i;
                    if ((i2 & 3670016) == 0) {
                        i5 |= startRestartGroup.changed(i10) ? 1048576 : 524288;
                    }
                }
                i11 = i4 & 128;
                if (i11 != 0) {
                    i5 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i5 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    i5 |= 100663296;
                } else if ((i2 & 234881024) == 0) {
                    i5 |= startRestartGroup.changed(function32) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i13 = i4 & 512;
                if (i13 != 0) {
                    i5 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i2 & 1879048192) == 0) {
                    i5 |= startRestartGroup.changed(z2) ? 536870912 : 268435456;
                }
                if ((i3 & 14) == 0) {
                    if ((i4 & 1024) == 0 && startRestartGroup.changed(shape)) {
                        i23 = 4;
                        i14 = i3 | i23;
                    }
                    i23 = 2;
                    i14 = i3 | i23;
                } else {
                    i14 = i3;
                }
                i15 = i4 & 2048;
                if (i15 != 0) {
                    i14 |= 48;
                } else if ((i3 & 112) == 0) {
                    i14 |= startRestartGroup.changed(f) ? 32 : 16;
                }
                if ((i3 & 896) == 0) {
                    if ((i4 & 4096) == 0 && startRestartGroup.changed(j)) {
                        i22 = 256;
                        i14 |= i22;
                    }
                    i22 = 128;
                    i14 |= i22;
                }
                if ((i3 & 7168) == 0) {
                    if ((i4 & 8192) != 0) {
                    }
                    i27 = 1024;
                    i14 |= i27;
                }
                if ((i3 & 57344) == 0) {
                    if ((i4 & 16384) != 0) {
                    }
                    i28 = 8192;
                    i14 |= i28;
                }
                if ((i3 & Opcodes.ASM7) == 0) {
                    i14 |= ((i4 & 32768) == 0 && startRestartGroup.changed(j4)) ? 131072 : 65536;
                }
                if ((i3 & 3670016) == 0) {
                    j6 = j5;
                    i14 |= ((i4 & 65536) == 0 && startRestartGroup.changed(j6)) ? 1048576 : 524288;
                } else {
                    j6 = j5;
                }
                if ((i4 & 131072) == 0) {
                    i21 = (i3 & 29360128) == 0 ? startRestartGroup.changed(content) ? 8388608 : 4194304 : 12582912;
                    if (((i5 & 1533916891) ^ 306783378) == 0 || ((i14 & 23967451) ^ 4793490) != 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i25 == 0 ? Modifier.INSTANCE : modifier;
                            if ((i4 & 2) == 0) {
                                modifier2 = companion;
                                scaffoldState2 = rememberScaffoldState(null, null, startRestartGroup, 0, 3);
                                i5 &= -113;
                            } else {
                                modifier2 = companion;
                                scaffoldState2 = scaffoldState;
                            }
                            m843getLambda1$material_release = i26 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m843getLambda1$material_release() : function2;
                            m844getLambda2$material_release = i6 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m844getLambda2$material_release() : function22;
                            m845getLambda3$material_release = i7 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m845getLambda3$material_release() : function3;
                            m846getLambda4$material_release = i8 == 0 ? ComposableSingletons$ScaffoldKt.INSTANCE.m846getLambda4$material_release() : function23;
                            if (i9 != 0) {
                                i10 = FabPosition.INSTANCE.m905getEnd5ygKITE();
                            }
                            z3 = i11 == 0 ? false : z;
                            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function36 = i12 == 0 ? null : function32;
                            boolean z8 = i13 == 0 ? true : z2;
                            ScaffoldState scaffoldState6 = scaffoldState2;
                            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37 = function36;
                            if ((i4 & 1024) == 0) {
                                cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getLarge();
                                i14 &= -15;
                            } else {
                                cornerBasedShape = shape;
                            }
                            int i29 = i14;
                            float m862getElevationD9Ej5fM = i15 == 0 ? DrawerDefaults.INSTANCE.m862getElevationD9Ej5fM() : f;
                            if ((i4 & 4096) == 0) {
                                shape2 = cornerBasedShape;
                                boolean z9 = z8;
                                i16 = i29 & (-897);
                                j7 = MaterialTheme.INSTANCE.getColors(startRestartGroup, 6).m821getSurface0d7_KjU();
                                z4 = z9;
                            } else {
                                shape2 = cornerBasedShape;
                                z4 = z8;
                                i16 = i29;
                                j7 = j;
                            }
                            float f4 = m862getElevationD9Ej5fM;
                            if ((i4 & 8192) == 0) {
                                j8 = ColorsKt.m835contentColorForek8zF_U(j7, startRestartGroup, (i16 >> 6) & 14);
                                i16 &= -7169;
                            } else {
                                j8 = j2;
                            }
                            if ((i4 & 16384) == 0) {
                                j9 = j7;
                                i17 = 6;
                                j10 = DrawerDefaults.INSTANCE.getScrimColor(startRestartGroup, 6);
                                i16 &= -57345;
                            } else {
                                j9 = j7;
                                i17 = 6;
                                j10 = j3;
                            }
                            if ((32768 & i4) == 0) {
                                j11 = MaterialTheme.INSTANCE.getColors(startRestartGroup, i17).m810getBackground0d7_KjU();
                                i16 &= -458753;
                            } else {
                                j11 = j4;
                            }
                            if ((i4 & 65536) == 0) {
                                long m835contentColorForek8zF_U = ColorsKt.m835contentColorForek8zF_U(j11, startRestartGroup, (i16 >> 15) & 14);
                                i16 &= -3670017;
                                z5 = z4;
                                j13 = j11;
                                i18 = i5;
                                j12 = m835contentColorForek8zF_U;
                                modifier3 = modifier2;
                                scaffoldState3 = scaffoldState6;
                                shape3 = shape2;
                                j14 = j10;
                            } else {
                                z5 = z4;
                                j12 = j5;
                                j13 = j11;
                                i18 = i5;
                                j14 = j10;
                                modifier3 = modifier2;
                                scaffoldState3 = scaffoldState6;
                                shape3 = shape2;
                            }
                            j15 = j8;
                            f2 = f4;
                            i19 = i16;
                            function33 = function37;
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i4 & 2) != 0) {
                                i5 &= -113;
                            }
                            if ((i4 & 1024) != 0) {
                                i14 &= -15;
                            }
                            int i30 = i14;
                            if ((i4 & 4096) != 0) {
                                i30 &= -897;
                            }
                            if ((i4 & 8192) != 0) {
                                i30 &= -7169;
                            }
                            if ((i4 & 16384) != 0) {
                                i30 &= -57345;
                            }
                            if ((32768 & i4) != 0) {
                                i30 &= -458753;
                            }
                            if ((i4 & 65536) != 0) {
                                i30 &= -3670017;
                            }
                            scaffoldState3 = scaffoldState;
                            m843getLambda1$material_release = function2;
                            m844getLambda2$material_release = function22;
                            z3 = z;
                            function33 = function32;
                            z5 = z2;
                            f2 = f;
                            j9 = j;
                            j15 = j2;
                            j14 = j3;
                            j13 = j4;
                            j12 = j5;
                            i19 = i30;
                            i18 = i5;
                            m846getLambda4$material_release = function24;
                            modifier3 = modifier;
                            m845getLambda3$material_release = function3;
                            shape3 = shape;
                        }
                        startRestartGroup.endDefaults();
                        final long j16 = j13;
                        final long j17 = j12;
                        final int i31 = i19;
                        final boolean z10 = z3;
                        final int i32 = i10;
                        final Function2<? super Composer, ? super Integer, Unit> function28 = m843getLambda1$material_release;
                        final Function2<? super Composer, ? super Integer, Unit> function29 = m846getLambda4$material_release;
                        final Function2<? super Composer, ? super Integer, Unit> function210 = m844getLambda2$material_release;
                        final int i33 = i18;
                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function38 = m845getLambda3$material_release;
                        final ScaffoldState scaffoldState7 = scaffoldState3;
                        Function2<? super Composer, ? super Integer, Unit> function211 = m843getLambda1$material_release;
                        Function2<? super Composer, ? super Integer, Unit> function212 = m844getLambda2$material_release;
                        final ComposableLambda composableLambda = ComposableLambdaKt.composableLambda(startRestartGroup, -819889681, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
                            /* JADX INFO: Access modifiers changed from: package-private */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(3);
                            }

                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer2, Integer num) {
                                invoke(modifier4, composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Modifier childModifier, Composer composer2, int i34) {
                                int i35;
                                Intrinsics.checkNotNullParameter(childModifier, "childModifier");
                                ComposerKt.sourceInformation(composer2, "C178@8070L525:Scaffold.kt#jmzs0o");
                                if ((i34 & 14) == 0) {
                                    i35 = i34 | (composer2.changed(childModifier) ? 4 : 2);
                                } else {
                                    i35 = i34;
                                }
                                if (((i35 & 91) ^ 18) != 0 || !composer2.getSkipping()) {
                                    long j18 = j16;
                                    long j19 = j17;
                                    final boolean z11 = z10;
                                    final int i36 = i32;
                                    final Function2<Composer, Integer, Unit> function213 = function28;
                                    final Function3<PaddingValues, Composer, Integer, Unit> function39 = content;
                                    final Function2<Composer, Integer, Unit> function214 = function29;
                                    final Function2<Composer, Integer, Unit> function215 = function210;
                                    final int i37 = i33;
                                    final int i38 = i31;
                                    final Function3<SnackbarHostState, Composer, Integer, Unit> function310 = function38;
                                    final ScaffoldState scaffoldState8 = scaffoldState7;
                                    ComposableLambda composableLambda2 = ComposableLambdaKt.composableLambda(composer2, -819889840, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.1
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

                                        public final void invoke(Composer composer3, int i39) {
                                            ComposerKt.sourceInformation(composer3, "C179@8172L413:Scaffold.kt#jmzs0o");
                                            if (((i39 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                                boolean z12 = z11;
                                                int i40 = i36;
                                                Function2<Composer, Integer, Unit> function216 = function213;
                                                Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                                final Function3<SnackbarHostState, Composer, Integer, Unit> function312 = function310;
                                                final ScaffoldState scaffoldState9 = scaffoldState8;
                                                final int i41 = i37;
                                                ComposableLambda composableLambda3 = ComposableLambdaKt.composableLambda(composer3, -819902883, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.1.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    /* JADX WARN: Multi-variable type inference failed */
                                                    {
                                                        super(2);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function2
                                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                        invoke(composer4, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void invoke(Composer composer4, int i42) {
                                                        ComposerKt.sourceInformation(composer4, "C185@8425L45:Scaffold.kt#jmzs0o");
                                                        if (((i42 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                                                            composer4.skipToGroupEnd();
                                                        } else {
                                                            function312.invoke(scaffoldState9.getSnackbarHostState(), composer4, Integer.valueOf((i41 >> 9) & 112));
                                                        }
                                                    }
                                                });
                                                Function2<Composer, Integer, Unit> function217 = function214;
                                                Function2<Composer, Integer, Unit> function218 = function215;
                                                int i42 = i37;
                                                ScaffoldKt.m993ScaffoldLayoutMDYNRJg(z12, i40, function216, function311, composableLambda3, function217, function218, composer3, ((i42 >> 21) & 14) | CpioConstants.C_ISBLK | ((i42 >> 15) & 112) | (i42 & 896) | ((i38 >> 12) & 7168) | (458752 & i42) | ((i42 << 9) & 3670016));
                                                return;
                                            }
                                            composer3.skipToGroupEnd();
                                        }
                                    });
                                    int i39 = 1572864 | (i35 & 14);
                                    int i40 = i31;
                                    SurfaceKt.m1019SurfaceFjzlyU(childModifier, (Shape) null, j18, j19, (BorderStroke) null, 0.0f, composableLambda2, composer2, i39 | ((i40 >> 9) & 896) | ((i40 >> 9) & 7168), 50);
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        });
                        if (function33 == null) {
                            startRestartGroup.startReplaceableGroup(-1013848226);
                            ComposerKt.sourceInformation(startRestartGroup, "194@8644L487");
                            scaffoldState4 = scaffoldState3;
                            int i34 = i19 << 12;
                            DrawerKt.m866ModalDrawerGs3lGvM(function33, modifier3, scaffoldState3.getDrawerState(), z5, shape3, f2, j9, j15, j14, ComposableLambdaKt.composableLambda(startRestartGroup, -819903232, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$1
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

                                public final void invoke(Composer composer2, int i35) {
                                    ComposerKt.sourceInformation(composer2, "C204@9104L15:Scaffold.kt#jmzs0o");
                                    if (((i35 & 11) ^ 2) == 0 && composer2.getSkipping()) {
                                        composer2.skipToGroupEnd();
                                    } else {
                                        composableLambda.invoke(Modifier.INSTANCE, composer2, 54);
                                    }
                                }
                            }), startRestartGroup, ((i18 >> 24) & 14) | LZMA2Options.DICT_SIZE_MAX | ((i18 << 3) & 112) | ((i18 >> 18) & 7168) | (i34 & 57344) | (i34 & Opcodes.ASM7) | (i34 & 3670016) | (i34 & 29360128) | (i34 & 234881024), 0);
                            startRestartGroup.endReplaceableGroup();
                        } else {
                            scaffoldState4 = scaffoldState3;
                            startRestartGroup.startReplaceableGroup(-1013847717);
                            ComposerKt.sourceInformation(startRestartGroup, "207@9153L15");
                            composableLambda.invoke(modifier3, startRestartGroup, Integer.valueOf((i18 & 14) | 48));
                            startRestartGroup.endReplaceableGroup();
                        }
                        scaffoldState5 = scaffoldState4;
                        function25 = m846getLambda4$material_release;
                        i20 = i10;
                        f3 = f2;
                        function34 = function33;
                        z6 = z5;
                        function26 = function211;
                        function27 = function212;
                        boolean z11 = z3;
                        shape4 = shape3;
                        function35 = m845getLambda3$material_release;
                        z7 = z11;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        modifier3 = modifier;
                        scaffoldState5 = scaffoldState;
                        function26 = function2;
                        function27 = function22;
                        function35 = function3;
                        function34 = function32;
                        shape4 = shape;
                        f3 = f;
                        j9 = j;
                        j15 = j2;
                        j14 = j3;
                        j13 = j4;
                        j12 = j6;
                        function25 = function24;
                        i20 = i10;
                        z7 = z;
                        z6 = z2;
                    }
                    endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup != null) {
                        return;
                    }
                    final long j18 = j9;
                    final long j19 = j15;
                    final long j20 = j14;
                    final long j21 = j13;
                    final long j22 = j12;
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$2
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

                        public final void invoke(Composer composer2, int i35) {
                            ScaffoldKt.m992Scaffold27mzLpw(Modifier.this, scaffoldState5, function26, function27, function35, function25, i20, z7, function34, z6, shape4, f3, j18, j19, j20, j21, j22, content, composer2, i2 | 1, i3, i4);
                        }
                    });
                    return;
                }
                i14 |= i21;
                if (((i5 & 1533916891) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i25 == 0) {
                }
                if ((i4 & 2) == 0) {
                }
                if (i26 == 0) {
                }
                if (i6 == 0) {
                }
                if (i7 == 0) {
                }
                if (i8 == 0) {
                }
                if (i9 != 0) {
                }
                if (i11 == 0) {
                }
                if (i12 == 0) {
                }
                if (i13 == 0) {
                }
                ScaffoldState scaffoldState62 = scaffoldState2;
                Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function372 = function36;
                if ((i4 & 1024) == 0) {
                }
                int i292 = i14;
                if (i15 == 0) {
                }
                if ((i4 & 4096) == 0) {
                }
                float f42 = m862getElevationD9Ej5fM;
                if ((i4 & 8192) == 0) {
                }
                if ((i4 & 16384) == 0) {
                }
                if ((32768 & i4) == 0) {
                }
                if ((i4 & 65536) == 0) {
                }
                j15 = j8;
                f2 = f42;
                i19 = i16;
                function33 = function372;
                startRestartGroup.endDefaults();
                final long j162 = j13;
                final long j172 = j12;
                final int i312 = i19;
                final boolean z102 = z3;
                final int i322 = i10;
                final Function2<? super Composer, ? super Integer, Unit> function282 = m843getLambda1$material_release;
                final Function2<? super Composer, ? super Integer, Unit> function292 = m846getLambda4$material_release;
                final Function2<? super Composer, ? super Integer, Unit> function2102 = m844getLambda2$material_release;
                final int i332 = i18;
                final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function382 = m845getLambda3$material_release;
                final ScaffoldState scaffoldState72 = scaffoldState3;
                Function2<? super Composer, ? super Integer, Unit> function2112 = m843getLambda1$material_release;
                Function2<? super Composer, ? super Integer, Unit> function2122 = m844getLambda2$material_release;
                final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> composableLambda2 = ComposableLambdaKt.composableLambda(startRestartGroup, -819889681, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer2, Integer num) {
                        invoke(modifier4, composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Modifier childModifier, Composer composer2, int i342) {
                        int i35;
                        Intrinsics.checkNotNullParameter(childModifier, "childModifier");
                        ComposerKt.sourceInformation(composer2, "C178@8070L525:Scaffold.kt#jmzs0o");
                        if ((i342 & 14) == 0) {
                            i35 = i342 | (composer2.changed(childModifier) ? 4 : 2);
                        } else {
                            i35 = i342;
                        }
                        if (((i35 & 91) ^ 18) != 0 || !composer2.getSkipping()) {
                            long j182 = j162;
                            long j192 = j172;
                            final boolean z112 = z102;
                            final int i36 = i322;
                            final Function2<? super Composer, ? super Integer, Unit> function213 = function282;
                            final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function39 = content;
                            final Function2<? super Composer, ? super Integer, Unit> function214 = function292;
                            final Function2<? super Composer, ? super Integer, Unit> function215 = function2102;
                            final int i37 = i332;
                            final int i38 = i312;
                            final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function310 = function382;
                            final ScaffoldState scaffoldState8 = scaffoldState72;
                            ComposableLambda composableLambda22 = ComposableLambdaKt.composableLambda(composer2, -819889840, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.1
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

                                public final void invoke(Composer composer3, int i39) {
                                    ComposerKt.sourceInformation(composer3, "C179@8172L413:Scaffold.kt#jmzs0o");
                                    if (((i39 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                        boolean z12 = z112;
                                        int i40 = i36;
                                        Function2<Composer, Integer, Unit> function216 = function213;
                                        Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function312 = function310;
                                        final ScaffoldState scaffoldState9 = scaffoldState8;
                                        final int i41 = i37;
                                        ComposableLambda composableLambda3 = ComposableLambdaKt.composableLambda(composer3, -819902883, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.1.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            {
                                                super(2);
                                            }

                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                invoke(composer4, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer4, int i42) {
                                                ComposerKt.sourceInformation(composer4, "C185@8425L45:Scaffold.kt#jmzs0o");
                                                if (((i42 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                                                    composer4.skipToGroupEnd();
                                                } else {
                                                    function312.invoke(scaffoldState9.getSnackbarHostState(), composer4, Integer.valueOf((i41 >> 9) & 112));
                                                }
                                            }
                                        });
                                        Function2<Composer, Integer, Unit> function217 = function214;
                                        Function2<Composer, Integer, Unit> function218 = function215;
                                        int i42 = i37;
                                        ScaffoldKt.m993ScaffoldLayoutMDYNRJg(z12, i40, function216, function311, composableLambda3, function217, function218, composer3, ((i42 >> 21) & 14) | CpioConstants.C_ISBLK | ((i42 >> 15) & 112) | (i42 & 896) | ((i38 >> 12) & 7168) | (458752 & i42) | ((i42 << 9) & 3670016));
                                        return;
                                    }
                                    composer3.skipToGroupEnd();
                                }
                            });
                            int i39 = 1572864 | (i35 & 14);
                            int i40 = i312;
                            SurfaceKt.m1019SurfaceFjzlyU(childModifier, (Shape) null, j182, j192, (BorderStroke) null, 0.0f, composableLambda22, composer2, i39 | ((i40 >> 9) & 896) | ((i40 >> 9) & 7168), 50);
                            return;
                        }
                        composer2.skipToGroupEnd();
                    }
                });
                if (function33 == null) {
                }
                scaffoldState5 = scaffoldState4;
                function25 = m846getLambda4$material_release;
                i20 = i10;
                f3 = f2;
                function34 = function33;
                z6 = z5;
                function26 = function2112;
                function27 = function2122;
                boolean z112 = z3;
                shape4 = shape3;
                function35 = m845getLambda3$material_release;
                z7 = z112;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i7 = i4 & 16;
            int i282 = 16384;
            if (i7 != 0) {
            }
            i8 = i4 & 32;
            if (i8 != 0) {
            }
            i9 = i4 & 64;
            if (i9 != 0) {
            }
            i11 = i4 & 128;
            if (i11 != 0) {
            }
            i12 = i4 & 256;
            if (i12 != 0) {
            }
            i13 = i4 & 512;
            if (i13 != 0) {
            }
            if ((i3 & 14) == 0) {
            }
            i15 = i4 & 2048;
            if (i15 != 0) {
            }
            if ((i3 & 896) == 0) {
            }
            if ((i3 & 7168) == 0) {
            }
            if ((i3 & 57344) == 0) {
            }
            if ((i3 & Opcodes.ASM7) == 0) {
            }
            if ((i3 & 3670016) == 0) {
            }
            if ((i4 & 131072) == 0) {
            }
            i14 |= i21;
            if (((i5 & 1533916891) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i25 == 0) {
            }
            if ((i4 & 2) == 0) {
            }
            if (i26 == 0) {
            }
            if (i6 == 0) {
            }
            if (i7 == 0) {
            }
            if (i8 == 0) {
            }
            if (i9 != 0) {
            }
            if (i11 == 0) {
            }
            if (i12 == 0) {
            }
            if (i13 == 0) {
            }
            ScaffoldState scaffoldState622 = scaffoldState2;
            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3722 = function36;
            if ((i4 & 1024) == 0) {
            }
            int i2922 = i14;
            if (i15 == 0) {
            }
            if ((i4 & 4096) == 0) {
            }
            float f422 = m862getElevationD9Ej5fM;
            if ((i4 & 8192) == 0) {
            }
            if ((i4 & 16384) == 0) {
            }
            if ((32768 & i4) == 0) {
            }
            if ((i4 & 65536) == 0) {
            }
            j15 = j8;
            f2 = f422;
            i19 = i16;
            function33 = function3722;
            startRestartGroup.endDefaults();
            final long j1622 = j13;
            final long j1722 = j12;
            final int i3122 = i19;
            final boolean z1022 = z3;
            final int i3222 = i10;
            final Function2<? super Composer, ? super Integer, Unit> function2822 = m843getLambda1$material_release;
            final Function2<? super Composer, ? super Integer, Unit> function2922 = m846getLambda4$material_release;
            final Function2<? super Composer, ? super Integer, Unit> function21022 = m844getLambda2$material_release;
            final int i3322 = i18;
            final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3822 = m845getLambda3$material_release;
            final ScaffoldState scaffoldState722 = scaffoldState3;
            Function2<? super Composer, ? super Integer, Unit> function21122 = m843getLambda1$material_release;
            Function2<? super Composer, ? super Integer, Unit> function21222 = m844getLambda2$material_release;
            final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> composableLambda22 = ComposableLambdaKt.composableLambda(startRestartGroup, -819889681, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer2, Integer num) {
                    invoke(modifier4, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Modifier childModifier, Composer composer2, int i342) {
                    int i35;
                    Intrinsics.checkNotNullParameter(childModifier, "childModifier");
                    ComposerKt.sourceInformation(composer2, "C178@8070L525:Scaffold.kt#jmzs0o");
                    if ((i342 & 14) == 0) {
                        i35 = i342 | (composer2.changed(childModifier) ? 4 : 2);
                    } else {
                        i35 = i342;
                    }
                    if (((i35 & 91) ^ 18) != 0 || !composer2.getSkipping()) {
                        long j182 = j1622;
                        long j192 = j1722;
                        final boolean z1122 = z1022;
                        final int i36 = i3222;
                        final Function2<? super Composer, ? super Integer, Unit> function213 = function2822;
                        final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function39 = content;
                        final Function2<? super Composer, ? super Integer, Unit> function214 = function2922;
                        final Function2<? super Composer, ? super Integer, Unit> function215 = function21022;
                        final int i37 = i3322;
                        final int i38 = i3122;
                        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function310 = function3822;
                        final ScaffoldState scaffoldState8 = scaffoldState722;
                        ComposableLambda composableLambda222 = ComposableLambdaKt.composableLambda(composer2, -819889840, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.1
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

                            public final void invoke(Composer composer3, int i39) {
                                ComposerKt.sourceInformation(composer3, "C179@8172L413:Scaffold.kt#jmzs0o");
                                if (((i39 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                    boolean z12 = z1122;
                                    int i40 = i36;
                                    Function2<Composer, Integer, Unit> function216 = function213;
                                    Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                    final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function312 = function310;
                                    final ScaffoldState scaffoldState9 = scaffoldState8;
                                    final int i41 = i37;
                                    ComposableLambda composableLambda3 = ComposableLambdaKt.composableLambda(composer3, -819902883, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.1.1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(2);
                                        }

                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                            invoke(composer4, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer4, int i42) {
                                            ComposerKt.sourceInformation(composer4, "C185@8425L45:Scaffold.kt#jmzs0o");
                                            if (((i42 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                                                composer4.skipToGroupEnd();
                                            } else {
                                                function312.invoke(scaffoldState9.getSnackbarHostState(), composer4, Integer.valueOf((i41 >> 9) & 112));
                                            }
                                        }
                                    });
                                    Function2<Composer, Integer, Unit> function217 = function214;
                                    Function2<Composer, Integer, Unit> function218 = function215;
                                    int i42 = i37;
                                    ScaffoldKt.m993ScaffoldLayoutMDYNRJg(z12, i40, function216, function311, composableLambda3, function217, function218, composer3, ((i42 >> 21) & 14) | CpioConstants.C_ISBLK | ((i42 >> 15) & 112) | (i42 & 896) | ((i38 >> 12) & 7168) | (458752 & i42) | ((i42 << 9) & 3670016));
                                    return;
                                }
                                composer3.skipToGroupEnd();
                            }
                        });
                        int i39 = 1572864 | (i35 & 14);
                        int i40 = i3122;
                        SurfaceKt.m1019SurfaceFjzlyU(childModifier, (Shape) null, j182, j192, (BorderStroke) null, 0.0f, composableLambda222, composer2, i39 | ((i40 >> 9) & 896) | ((i40 >> 9) & 7168), 50);
                        return;
                    }
                    composer2.skipToGroupEnd();
                }
            });
            if (function33 == null) {
            }
            scaffoldState5 = scaffoldState4;
            function25 = m846getLambda4$material_release;
            i20 = i10;
            f3 = f2;
            function34 = function33;
            z6 = z5;
            function26 = function21122;
            function27 = function21222;
            boolean z1122 = z3;
            shape4 = shape3;
            function35 = m845getLambda3$material_release;
            z7 = z1122;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i6 = i4 & 8;
        int i272 = 2048;
        if (i6 == 0) {
        }
        i7 = i4 & 16;
        int i2822 = 16384;
        if (i7 != 0) {
        }
        i8 = i4 & 32;
        if (i8 != 0) {
        }
        i9 = i4 & 64;
        if (i9 != 0) {
        }
        i11 = i4 & 128;
        if (i11 != 0) {
        }
        i12 = i4 & 256;
        if (i12 != 0) {
        }
        i13 = i4 & 512;
        if (i13 != 0) {
        }
        if ((i3 & 14) == 0) {
        }
        i15 = i4 & 2048;
        if (i15 != 0) {
        }
        if ((i3 & 896) == 0) {
        }
        if ((i3 & 7168) == 0) {
        }
        if ((i3 & 57344) == 0) {
        }
        if ((i3 & Opcodes.ASM7) == 0) {
        }
        if ((i3 & 3670016) == 0) {
        }
        if ((i4 & 131072) == 0) {
        }
        i14 |= i21;
        if (((i5 & 1533916891) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i25 == 0) {
        }
        if ((i4 & 2) == 0) {
        }
        if (i26 == 0) {
        }
        if (i6 == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 == 0) {
        }
        if (i9 != 0) {
        }
        if (i11 == 0) {
        }
        if (i12 == 0) {
        }
        if (i13 == 0) {
        }
        ScaffoldState scaffoldState6222 = scaffoldState2;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37222 = function36;
        if ((i4 & 1024) == 0) {
        }
        int i29222 = i14;
        if (i15 == 0) {
        }
        if ((i4 & 4096) == 0) {
        }
        float f4222 = m862getElevationD9Ej5fM;
        if ((i4 & 8192) == 0) {
        }
        if ((i4 & 16384) == 0) {
        }
        if ((32768 & i4) == 0) {
        }
        if ((i4 & 65536) == 0) {
        }
        j15 = j8;
        f2 = f4222;
        i19 = i16;
        function33 = function37222;
        startRestartGroup.endDefaults();
        final long j16222 = j13;
        final long j17222 = j12;
        final int i31222 = i19;
        final boolean z10222 = z3;
        final int i32222 = i10;
        final Function2<? super Composer, ? super Integer, Unit> function28222 = m843getLambda1$material_release;
        final Function2<? super Composer, ? super Integer, Unit> function29222 = m846getLambda4$material_release;
        final Function2<? super Composer, ? super Integer, Unit> function210222 = m844getLambda2$material_release;
        final int i33222 = i18;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function38222 = m845getLambda3$material_release;
        final ScaffoldState scaffoldState7222 = scaffoldState3;
        Function2<? super Composer, ? super Integer, Unit> function211222 = m843getLambda1$material_release;
        Function2<? super Composer, ? super Integer, Unit> function212222 = m844getLambda2$material_release;
        final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> composableLambda222 = ComposableLambdaKt.composableLambda(startRestartGroup, -819889681, true, new Function3<Modifier, Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier4, Composer composer2, Integer num) {
                invoke(modifier4, composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Modifier childModifier, Composer composer2, int i342) {
                int i35;
                Intrinsics.checkNotNullParameter(childModifier, "childModifier");
                ComposerKt.sourceInformation(composer2, "C178@8070L525:Scaffold.kt#jmzs0o");
                if ((i342 & 14) == 0) {
                    i35 = i342 | (composer2.changed(childModifier) ? 4 : 2);
                } else {
                    i35 = i342;
                }
                if (((i35 & 91) ^ 18) != 0 || !composer2.getSkipping()) {
                    long j182 = j16222;
                    long j192 = j17222;
                    final boolean z11222 = z10222;
                    final int i36 = i32222;
                    final Function2<? super Composer, ? super Integer, Unit> function213 = function28222;
                    final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function39 = content;
                    final Function2<? super Composer, ? super Integer, Unit> function214 = function29222;
                    final Function2<? super Composer, ? super Integer, Unit> function215 = function210222;
                    final int i37 = i33222;
                    final int i38 = i31222;
                    final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function310 = function38222;
                    final ScaffoldState scaffoldState8 = scaffoldState7222;
                    ComposableLambda composableLambda2222 = ComposableLambdaKt.composableLambda(composer2, -819889840, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$Scaffold$child$1.1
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

                        public final void invoke(Composer composer3, int i39) {
                            ComposerKt.sourceInformation(composer3, "C179@8172L413:Scaffold.kt#jmzs0o");
                            if (((i39 & 11) ^ 2) != 0 || !composer3.getSkipping()) {
                                boolean z12 = z11222;
                                int i40 = i36;
                                Function2<Composer, Integer, Unit> function216 = function213;
                                Function3<PaddingValues, Composer, Integer, Unit> function311 = function39;
                                final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function312 = function310;
                                final ScaffoldState scaffoldState9 = scaffoldState8;
                                final int i41 = i37;
                                ComposableLambda composableLambda3 = ComposableLambdaKt.composableLambda(composer3, -819902883, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt.Scaffold.child.1.1.1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                        invoke(composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer4, int i42) {
                                        ComposerKt.sourceInformation(composer4, "C185@8425L45:Scaffold.kt#jmzs0o");
                                        if (((i42 & 11) ^ 2) == 0 && composer4.getSkipping()) {
                                            composer4.skipToGroupEnd();
                                        } else {
                                            function312.invoke(scaffoldState9.getSnackbarHostState(), composer4, Integer.valueOf((i41 >> 9) & 112));
                                        }
                                    }
                                });
                                Function2<Composer, Integer, Unit> function217 = function214;
                                Function2<Composer, Integer, Unit> function218 = function215;
                                int i42 = i37;
                                ScaffoldKt.m993ScaffoldLayoutMDYNRJg(z12, i40, function216, function311, composableLambda3, function217, function218, composer3, ((i42 >> 21) & 14) | CpioConstants.C_ISBLK | ((i42 >> 15) & 112) | (i42 & 896) | ((i38 >> 12) & 7168) | (458752 & i42) | ((i42 << 9) & 3670016));
                                return;
                            }
                            composer3.skipToGroupEnd();
                        }
                    });
                    int i39 = 1572864 | (i35 & 14);
                    int i40 = i31222;
                    SurfaceKt.m1019SurfaceFjzlyU(childModifier, (Shape) null, j182, j192, (BorderStroke) null, 0.0f, composableLambda2222, composer2, i39 | ((i40 >> 9) & 896) | ((i40 >> 9) & 7168), 50);
                    return;
                }
                composer2.skipToGroupEnd();
            }
        });
        if (function33 == null) {
        }
        scaffoldState5 = scaffoldState4;
        function25 = m846getLambda4$material_release;
        i20 = i10;
        f3 = f2;
        function34 = function33;
        z6 = z5;
        function26 = function211222;
        function27 = function212222;
        boolean z11222 = z3;
        shape4 = shape3;
        function35 = m845getLambda3$material_release;
        z7 = z11222;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ScaffoldLayout-MDYNRJg, reason: not valid java name */
    public static final void m993ScaffoldLayoutMDYNRJg(final boolean z, final int i, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i2) {
        int i3;
        int i4;
        int i5;
        Composer startRestartGroup = composer.startRestartGroup(-2103106784);
        ComposerKt.sourceInformation(startRestartGroup, "C(ScaffoldLayout)P(4,3:c#material.FabPosition,6,1,5,2)234@10158L4498,234@10141L4515:Scaffold.kt#jmzs0o");
        if ((i2 & 14) == 0) {
            i3 = (startRestartGroup.changed(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= startRestartGroup.changed(function2) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= startRestartGroup.changed(function3) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= startRestartGroup.changed(function22) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= startRestartGroup.changed(function23) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= startRestartGroup.changed(function24) ? 1048576 : 524288;
        }
        final int i6 = i3;
        if (((i6 & 2995931) ^ 599186) != 0 || !startRestartGroup.getSkipping()) {
            Object[] objArr = {function2, function22, function23, FabPosition.m897boximpl(i), Boolean.valueOf(z), function24, function3};
            startRestartGroup.startReplaceableGroup(-3685570);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember)P(1):Composables.kt#9igjgp");
            int i7 = 0;
            boolean z2 = false;
            while (i7 < 7) {
                Object obj = objArr[i7];
                i7++;
                z2 |= startRestartGroup.changed(obj);
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                i4 = 1;
                i5 = 0;
                rememberedValue = (Function2) new Function2<SubcomposeMeasureScope, Constraints, MeasureResult>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ MeasureResult invoke(SubcomposeMeasureScope subcomposeMeasureScope, Constraints constraints) {
                        return m995invoke0kLqBqw(subcomposeMeasureScope, constraints.getValue());
                    }

                    /* renamed from: invoke-0kLqBqw, reason: not valid java name */
                    public final MeasureResult m995invoke0kLqBqw(final SubcomposeMeasureScope SubcomposeLayout, long j) {
                        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
                        final int m3380getMaxWidthimpl = Constraints.m3380getMaxWidthimpl(j);
                        final int m3379getMaxHeightimpl = Constraints.m3379getMaxHeightimpl(j);
                        final long m3371copyZbe2FdA$default = Constraints.m3371copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
                        final Function2<Composer, Integer, Unit> function25 = function2;
                        final Function2<Composer, Integer, Unit> function26 = function22;
                        final Function2<Composer, Integer, Unit> function27 = function23;
                        final int i8 = i;
                        final boolean z3 = z;
                        final Function2<Composer, Integer, Unit> function28 = function24;
                        final int i9 = i6;
                        final Function3<PaddingValues, Composer, Integer, Unit> function32 = function3;
                        return MeasureScope.DefaultImpls.layout$default(SubcomposeLayout, m3380getMaxWidthimpl, m3379getMaxHeightimpl, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1.1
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
                                Object obj2;
                                Object obj3;
                                final FabPlacement fabPlacement;
                                Object obj4;
                                int height;
                                float f;
                                int i10;
                                int height2;
                                Integer valueOf;
                                float f2;
                                int i11;
                                Object obj5;
                                Object obj6;
                                int i12;
                                float f3;
                                float f4;
                                Intrinsics.checkNotNullParameter(layout, "$this$layout");
                                List<Measurable> subcompose = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.TopBar, function25);
                                long j2 = m3371copyZbe2FdA$default;
                                ArrayList arrayList = new ArrayList(subcompose.size());
                                int size = subcompose.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    arrayList.add(subcompose.get(i13).mo2835measureBRTryo0(j2));
                                }
                                ArrayList arrayList2 = arrayList;
                                if (arrayList2.isEmpty()) {
                                    obj2 = null;
                                } else {
                                    obj2 = arrayList2.get(0);
                                    int height3 = ((Placeable) obj2).getHeight();
                                    int lastIndex = CollectionsKt.getLastIndex(arrayList2);
                                    if (1 <= lastIndex) {
                                        int i14 = 1;
                                        while (true) {
                                            int i15 = i14 + 1;
                                            Object obj7 = arrayList2.get(i14);
                                            int height4 = ((Placeable) obj7).getHeight();
                                            if (height3 < height4) {
                                                obj2 = obj7;
                                                height3 = height4;
                                            }
                                            if (i14 == lastIndex) {
                                                break;
                                            } else {
                                                i14 = i15;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable = (Placeable) obj2;
                                int height5 = placeable == null ? 0 : placeable.getHeight();
                                List<Measurable> subcompose2 = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.Snackbar, function26);
                                long j3 = m3371copyZbe2FdA$default;
                                ArrayList arrayList3 = new ArrayList(subcompose2.size());
                                int size2 = subcompose2.size();
                                for (int i16 = 0; i16 < size2; i16++) {
                                    arrayList3.add(subcompose2.get(i16).mo2835measureBRTryo0(j3));
                                }
                                ArrayList arrayList4 = arrayList3;
                                if (arrayList4.isEmpty()) {
                                    obj3 = null;
                                } else {
                                    obj3 = arrayList4.get(0);
                                    int height6 = ((Placeable) obj3).getHeight();
                                    int lastIndex2 = CollectionsKt.getLastIndex(arrayList4);
                                    if (1 <= lastIndex2) {
                                        int i17 = 1;
                                        while (true) {
                                            int i18 = i17 + 1;
                                            Object obj8 = arrayList4.get(i17);
                                            int height7 = ((Placeable) obj8).getHeight();
                                            if (height6 < height7) {
                                                obj3 = obj8;
                                                height6 = height7;
                                            }
                                            if (i17 == lastIndex2) {
                                                break;
                                            } else {
                                                i17 = i18;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable2 = (Placeable) obj3;
                                int height8 = placeable2 == null ? 0 : placeable2.getHeight();
                                List<Measurable> subcompose3 = SubcomposeMeasureScope.this.subcompose(ScaffoldLayoutContent.Fab, function27);
                                long j4 = m3371copyZbe2FdA$default;
                                ArrayList arrayList5 = new ArrayList();
                                Iterator<T> it = subcompose3.iterator();
                                while (it.hasNext()) {
                                    Placeable mo2835measureBRTryo0 = ((Measurable) it.next()).mo2835measureBRTryo0(j4);
                                    if (mo2835measureBRTryo0.getHeight() == 0 || mo2835measureBRTryo0.getWidth() == 0) {
                                        mo2835measureBRTryo0 = null;
                                    }
                                    if (mo2835measureBRTryo0 != null) {
                                        arrayList5.add(mo2835measureBRTryo0);
                                    }
                                }
                                ArrayList arrayList6 = arrayList5;
                                if (arrayList6.isEmpty()) {
                                    fabPlacement = null;
                                } else {
                                    if (arrayList6.isEmpty()) {
                                        obj5 = null;
                                    } else {
                                        obj5 = arrayList6.get(0);
                                        int width = ((Placeable) obj5).getWidth();
                                        int lastIndex3 = CollectionsKt.getLastIndex(arrayList6);
                                        if (1 <= lastIndex3) {
                                            int i19 = 1;
                                            while (true) {
                                                int i20 = i19 + 1;
                                                Object obj9 = arrayList6.get(i19);
                                                int width2 = ((Placeable) obj9).getWidth();
                                                if (width < width2) {
                                                    width = width2;
                                                    obj5 = obj9;
                                                }
                                                if (i19 == lastIndex3) {
                                                    break;
                                                } else {
                                                    i19 = i20;
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(obj5);
                                    int width3 = ((Placeable) obj5).getWidth();
                                    if (arrayList6.isEmpty()) {
                                        obj6 = null;
                                    } else {
                                        obj6 = arrayList6.get(0);
                                        int height9 = ((Placeable) obj6).getHeight();
                                        int lastIndex4 = CollectionsKt.getLastIndex(arrayList6);
                                        if (1 <= lastIndex4) {
                                            int i21 = 1;
                                            while (true) {
                                                int i22 = i21 + 1;
                                                Object obj10 = arrayList6.get(i21);
                                                int height10 = ((Placeable) obj10).getHeight();
                                                if (height9 < height10) {
                                                    height9 = height10;
                                                    obj6 = obj10;
                                                }
                                                if (i21 == lastIndex4) {
                                                    break;
                                                } else {
                                                    i21 = i22;
                                                }
                                            }
                                        }
                                    }
                                    Intrinsics.checkNotNull(obj6);
                                    int height11 = ((Placeable) obj6).getHeight();
                                    if (FabPosition.m900equalsimpl0(i8, FabPosition.INSTANCE.m905getEnd5ygKITE())) {
                                        if (SubcomposeMeasureScope.this.getLayoutDirection() == LayoutDirection.Ltr) {
                                            int i23 = m3380getMaxWidthimpl;
                                            SubcomposeMeasureScope subcomposeMeasureScope = SubcomposeMeasureScope.this;
                                            f4 = ScaffoldKt.FabSpacing;
                                            i12 = (i23 - subcomposeMeasureScope.mo320roundToPx0680j_4(f4)) - width3;
                                        } else {
                                            SubcomposeMeasureScope subcomposeMeasureScope2 = SubcomposeMeasureScope.this;
                                            f3 = ScaffoldKt.FabSpacing;
                                            i12 = subcomposeMeasureScope2.mo320roundToPx0680j_4(f3);
                                        }
                                    } else {
                                        i12 = (m3380getMaxWidthimpl - width3) / 2;
                                    }
                                    fabPlacement = new FabPlacement(z3, i12, width3, height11);
                                }
                                SubcomposeMeasureScope subcomposeMeasureScope3 = SubcomposeMeasureScope.this;
                                ScaffoldLayoutContent scaffoldLayoutContent = ScaffoldLayoutContent.BottomBar;
                                final Function2<Composer, Integer, Unit> function29 = function28;
                                final int i24 = i9;
                                List<Measurable> subcompose4 = subcomposeMeasureScope3.subcompose(scaffoldLayoutContent, ComposableLambdaKt.composableLambdaInstance(-985538854, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1$1$bottomBarPlaceables$1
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

                                    public final void invoke(Composer composer2, int i25) {
                                        ComposerKt.sourceInformation(composer2, "C283@12203L144:Scaffold.kt#jmzs0o");
                                        if (((i25 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{ScaffoldKt.getLocalFabPlacement().provides(FabPlacement.this)}, function29, composer2, ((i24 >> 15) & 112) | 8);
                                        } else {
                                            composer2.skipToGroupEnd();
                                        }
                                    }
                                }));
                                long j5 = m3371copyZbe2FdA$default;
                                ArrayList arrayList7 = new ArrayList(subcompose4.size());
                                int size3 = subcompose4.size();
                                for (int i25 = 0; i25 < size3; i25++) {
                                    arrayList7.add(subcompose4.get(i25).mo2835measureBRTryo0(j5));
                                }
                                ArrayList arrayList8 = arrayList7;
                                if (arrayList8.isEmpty()) {
                                    obj4 = null;
                                } else {
                                    obj4 = arrayList8.get(0);
                                    int height12 = ((Placeable) obj4).getHeight();
                                    int lastIndex5 = CollectionsKt.getLastIndex(arrayList8);
                                    if (1 <= lastIndex5) {
                                        int i26 = 1;
                                        while (true) {
                                            int i27 = i26 + 1;
                                            Object obj11 = arrayList8.get(i26);
                                            int height13 = ((Placeable) obj11).getHeight();
                                            if (height12 < height13) {
                                                height12 = height13;
                                                obj4 = obj11;
                                            }
                                            if (i26 == lastIndex5) {
                                                break;
                                            } else {
                                                i26 = i27;
                                            }
                                        }
                                    }
                                }
                                Placeable placeable3 = (Placeable) obj4;
                                final int height14 = placeable3 == null ? 0 : placeable3.getHeight();
                                if (fabPlacement == null) {
                                    valueOf = null;
                                } else {
                                    SubcomposeMeasureScope subcomposeMeasureScope4 = SubcomposeMeasureScope.this;
                                    boolean z4 = z3;
                                    if (height14 == 0) {
                                        height = fabPlacement.getHeight();
                                        f2 = ScaffoldKt.FabSpacing;
                                        i10 = subcomposeMeasureScope4.mo320roundToPx0680j_4(f2);
                                    } else if (z4) {
                                        height2 = height14 + (fabPlacement.getHeight() / 2);
                                        valueOf = Integer.valueOf(height2);
                                    } else {
                                        height = fabPlacement.getHeight() + height14;
                                        f = ScaffoldKt.FabSpacing;
                                        i10 = subcomposeMeasureScope4.mo320roundToPx0680j_4(f);
                                    }
                                    height2 = height + i10;
                                    valueOf = Integer.valueOf(height2);
                                }
                                if (height8 != 0) {
                                    i11 = height8 + (valueOf == null ? height14 : valueOf.intValue());
                                } else {
                                    i11 = 0;
                                }
                                int i28 = m3379getMaxHeightimpl - height5;
                                SubcomposeMeasureScope subcomposeMeasureScope5 = SubcomposeMeasureScope.this;
                                ScaffoldLayoutContent scaffoldLayoutContent2 = ScaffoldLayoutContent.MainContent;
                                final SubcomposeMeasureScope subcomposeMeasureScope6 = SubcomposeMeasureScope.this;
                                final Function3<PaddingValues, Composer, Integer, Unit> function33 = function32;
                                final int i29 = i9;
                                List<Measurable> subcompose5 = subcomposeMeasureScope5.subcompose(scaffoldLayoutContent2, ComposableLambdaKt.composableLambdaInstance(-985545322, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$1$1$1$bodyContentPlaceables$1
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

                                    public final void invoke(Composer composer2, int i30) {
                                        ComposerKt.sourceInformation(composer2, "C315@13625L21:Scaffold.kt#jmzs0o");
                                        if (((i30 & 11) ^ 2) != 0 || !composer2.getSkipping()) {
                                            function33.invoke(PaddingKt.m410PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, SubcomposeMeasureScope.this.mo323toDpu2uoSUM(height14), 7, null), composer2, Integer.valueOf((i29 >> 6) & 112));
                                        } else {
                                            composer2.skipToGroupEnd();
                                        }
                                    }
                                }));
                                long j6 = m3371copyZbe2FdA$default;
                                ArrayList arrayList9 = new ArrayList(subcompose5.size());
                                int size4 = subcompose5.size();
                                int i30 = 0;
                                while (i30 < size4) {
                                    arrayList9.add(subcompose5.get(i30).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j6, 0, 0, 0, i28, 7, null)));
                                    i30++;
                                    subcompose5 = subcompose5;
                                    j6 = j6;
                                }
                                ArrayList arrayList10 = arrayList9;
                                int i31 = 0;
                                for (int size5 = arrayList10.size(); i31 < size5; size5 = size5) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList10.get(i31), 0, height5, 0.0f, 4, null);
                                    i31++;
                                    arrayList10 = arrayList10;
                                }
                                int size6 = arrayList2.size();
                                for (int i32 = 0; i32 < size6; i32++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList2.get(i32), 0, 0, 0.0f, 4, null);
                                }
                                int i33 = m3379getMaxHeightimpl;
                                int size7 = arrayList4.size();
                                for (int i34 = 0; i34 < size7; i34++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList4.get(i34), 0, i33 - i11, 0.0f, 4, null);
                                }
                                int i35 = m3379getMaxHeightimpl;
                                int size8 = arrayList8.size();
                                for (int i36 = 0; i36 < size8; i36++) {
                                    Placeable.PlacementScope.place$default(layout, (Placeable) arrayList8.get(i36), 0, i35 - height14, 0.0f, 4, null);
                                }
                                if (fabPlacement == null) {
                                    return;
                                }
                                int i37 = m3379getMaxHeightimpl;
                                int size9 = arrayList6.size();
                                for (int i38 = 0; i38 < size9; i38++) {
                                    Placeable placeable4 = (Placeable) arrayList6.get(i38);
                                    int left = fabPlacement.getLeft();
                                    Intrinsics.checkNotNull(valueOf);
                                    Placeable.PlacementScope.place$default(layout, placeable4, left, i37 - valueOf.intValue(), 0.0f, 4, null);
                                }
                                Unit unit = Unit.INSTANCE;
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }, 4, null);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            } else {
                i4 = 1;
                i5 = 0;
            }
            startRestartGroup.endReplaceableGroup();
            SubcomposeLayoutKt.SubcomposeLayout(null, (Function2) rememberedValue, startRestartGroup, i5, i4);
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ScaffoldKt$ScaffoldLayout$2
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
                ScaffoldKt.m993ScaffoldLayoutMDYNRJg(z, i, function2, function3, function22, function23, function24, composer2, i2 | 1);
            }
        });
    }

    public static final ProvidableCompositionLocal<FabPlacement> getLocalFabPlacement() {
        return LocalFabPlacement;
    }
}
