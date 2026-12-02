package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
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
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.huawei.wisesecurity.kfs.constant.KfsConstant;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: BottomSheetScaffold.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aá\u0002\u0010\u0003\u001a\u00020\u00042\u001c\u0010\u0005\u001a\u0018\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\b¢\u0006\u0002\b\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0015\b\u0002\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\b2\u0019\b\u0002\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\b2\u0015\b\u0002\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00012\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00012 \b\u0002\u0010\u001e\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0002\b\b¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00162\b\b\u0002\u0010 \u001a\u00020\u00182\b\b\u0002\u0010!\u001a\u00020\u00012\b\b\u0002\u0010\"\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\u001b2\b\b\u0002\u0010&\u001a\u00020\u001b2\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0002\b\bH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b)\u0010*\u001aw\u0010+\u001a\u00020\u00042\u0011\u0010,\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\b2\u0011\u0010-\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\b2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\b2\u0011\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010\u0013\u001a\u00020\u0014H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b1\u00102\u001a+\u00103\u001a\u00020\r2\b\b\u0002\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u00108\u001a\u00020\u0011H\u0007¢\u0006\u0002\u00109\u001a;\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020<2\u000e\b\u0002\u0010=\u001a\b\u0012\u0004\u0012\u0002000>2\u0014\b\u0002\u0010?\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u00160\u0006H\u0007¢\u0006\u0002\u0010@\"\u0013\u0010\u0000\u001a\u00020\u0001X\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006A"}, d2 = {"FabEndSpacing", "Landroidx/compose/ui/unit/Dp;", "F", "BottomSheetScaffold", "", "sheetContent", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "scaffoldState", "Landroidx/compose/material/BottomSheetScaffoldState;", "topBar", "Lkotlin/Function0;", "snackbarHost", "Landroidx/compose/material/SnackbarHostState;", "floatingActionButton", "floatingActionButtonPosition", "Landroidx/compose/material/FabPosition;", "sheetGesturesEnabled", "", "sheetShape", "Landroidx/compose/ui/graphics/Shape;", "sheetElevation", "sheetBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "sheetContentColor", "sheetPeekHeight", "drawerContent", "drawerGesturesEnabled", "drawerShape", "drawerElevation", "drawerBackgroundColor", "drawerContentColor", "drawerScrimColor", "backgroundColor", "contentColor", "content", "Landroidx/compose/foundation/layout/PaddingValues;", "BottomSheetScaffold-bGncdBI", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Landroidx/compose/material/BottomSheetScaffoldState;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;IZLandroidx/compose/ui/graphics/Shape;FJJFLkotlin/jvm/functions/Function3;ZLandroidx/compose/ui/graphics/Shape;FJJJJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;IIII)V", "BottomSheetScaffoldStack", SDKConstants.PARAM_A2U_BODY, "bottomSheet", "bottomSheetOffset", "Landroidx/compose/runtime/State;", "", "BottomSheetScaffoldStack-SlNgfk0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/State;ILandroidx/compose/runtime/Composer;I)V", "rememberBottomSheetScaffoldState", "drawerState", "Landroidx/compose/material/DrawerState;", "bottomSheetState", "Landroidx/compose/material/BottomSheetState;", "snackbarHostState", "(Landroidx/compose/material/DrawerState;Landroidx/compose/material/BottomSheetState;Landroidx/compose/material/SnackbarHostState;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetScaffoldState;", "rememberBottomSheetState", "initialValue", "Landroidx/compose/material/BottomSheetValue;", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "confirmStateChange", "(Landroidx/compose/material/BottomSheetValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material/BottomSheetState;", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BottomSheetScaffoldKt {
    private static final float FabEndSpacing = Dp.m3412constructorimpl(16);

    /* renamed from: access$BottomSheetScaffoldStack-SlNgfk0 */
    public static final /* synthetic */ void m774access$BottomSheetScaffoldStackSlNgfk0(Function2 function2, Function2 function22, Function2 function23, Function2 function24, State state, int i, Composer composer, int i2) {
        m773BottomSheetScaffoldStackSlNgfk0(function2, function22, function23, function24, state, i, composer, i2);
    }

    @ExperimentalMaterialApi
    public static final BottomSheetState rememberBottomSheetState(final BottomSheetValue initialValue, final AnimationSpec<Float> animationSpec, final Function1<? super BottomSheetValue, Boolean> function1, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        composer.startReplaceableGroup(1877845424);
        ComposerKt.sourceInformation(composer, "C(rememberBottomSheetState)P(2)156@5647L371:BottomSheetScaffold.kt#jmzs0o");
        if ((i2 & 2) != 0) {
            animationSpec = SwipeableDefaults.INSTANCE.getAnimationSpec();
        }
        if ((i2 & 4) != 0) {
            function1 = new Function1<BottomSheetValue, Boolean>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$rememberBottomSheetState$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(BottomSheetValue it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return true;
                }
            };
        }
        BottomSheetState bottomSheetState = (BottomSheetState) RememberSaveableKt.m1130rememberSaveable(new Object[]{animationSpec}, (Saver) BottomSheetState.INSTANCE.Saver(animationSpec, function1), (String) null, (Function0) new Function0<BottomSheetState>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$rememberBottomSheetState$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final BottomSheetState invoke() {
                return new BottomSheetState(BottomSheetValue.this, animationSpec, function1);
            }
        }, composer, 72, 4);
        composer.endReplaceableGroup();
        return bottomSheetState;
    }

    @ExperimentalMaterialApi
    public static final BottomSheetScaffoldState rememberBottomSheetScaffoldState(DrawerState drawerState, BottomSheetState bottomSheetState, SnackbarHostState snackbarHostState, Composer composer, int i, int i2) {
        composer.startReplaceableGroup(1807566285);
        ComposerKt.sourceInformation(composer, "C(rememberBottomSheetScaffoldState)P(1)196@6892L39,197@6974L52,198@7071L32,200@7145L248:BottomSheetScaffold.kt#jmzs0o");
        if ((i2 & 1) != 0) {
            drawerState = DrawerKt.rememberDrawerState(DrawerValue.Closed, null, composer, 6, 2);
        }
        if ((i2 & 2) != 0) {
            bottomSheetState = rememberBottomSheetState(BottomSheetValue.Collapsed, null, null, composer, 6, 6);
        }
        if ((i2 & 4) != 0) {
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
        composer.startReplaceableGroup(-3686095);
        ComposerKt.sourceInformation(composer, "C(remember)P(1,2,3):Composables.kt#9igjgp");
        boolean changed = composer.changed(drawerState) | composer.changed(bottomSheetState) | composer.changed(snackbarHostState);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            rememberedValue2 = new BottomSheetScaffoldState(drawerState, bottomSheetState, snackbarHostState);
            composer.updateRememberedValue(rememberedValue2);
        }
        composer.endReplaceableGroup();
        BottomSheetScaffoldState bottomSheetScaffoldState = (BottomSheetScaffoldState) rememberedValue2;
        composer.endReplaceableGroup();
        return bottomSheetScaffoldState;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04ab  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0260  */
    @ExperimentalMaterialApi
    /* renamed from: BottomSheetScaffold-bGncdBI */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m772BottomSheetScaffoldbGncdBI(final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> sheetContent, Modifier modifier, BottomSheetScaffoldState bottomSheetScaffoldState, Function2<? super Composer, ? super Integer, Unit> function2, Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function22, int i, boolean z, Shape shape, float f, long j, long j2, float f2, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function32, boolean z2, Shape shape2, float f3, long j3, long j4, long j5, long j6, long j7, final Function3<? super PaddingValues, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i2, final int i3, final int i4, final int i5) {
        int i6;
        BottomSheetScaffoldState bottomSheetScaffoldState2;
        int i7;
        int i8;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function33;
        int i9;
        int i10;
        int i11;
        int i12;
        Shape shape3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        long j8;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        BottomSheetScaffoldState bottomSheetScaffoldState3;
        CornerBasedShape cornerBasedShape;
        int i29;
        BottomSheetScaffoldState bottomSheetScaffoldState4;
        long j9;
        long j10;
        CornerBasedShape cornerBasedShape2;
        float f4;
        long j11;
        Function2<? super Composer, ? super Integer, Unit> function23;
        long j12;
        long j13;
        int i30;
        long j14;
        long j15;
        int i31;
        Shape shape4;
        float f5;
        long j16;
        long j17;
        BottomSheetScaffoldState bottomSheetScaffoldState5;
        long j18;
        Function2<? super Composer, ? super Integer, Unit> function24;
        int i32;
        boolean z3;
        Shape shape5;
        float f6;
        Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function34;
        float f7;
        long j19;
        Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function35;
        boolean z4;
        Function2<? super Composer, ? super Integer, Unit> function25;
        long j20;
        long j21;
        long j22;
        Modifier modifier2;
        Object rememberedValue;
        Composer composer2;
        final Modifier modifier3;
        final BottomSheetScaffoldState bottomSheetScaffoldState6;
        final Function2<? super Composer, ? super Integer, Unit> function26;
        final Function3<? super SnackbarHostState, ? super Composer, ? super Integer, Unit> function36;
        final Function2<? super Composer, ? super Integer, Unit> function27;
        final int i33;
        final boolean z5;
        final Shape shape6;
        final float f8;
        final long j23;
        final long j24;
        final float f9;
        final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function37;
        final boolean z6;
        final Shape shape7;
        final float f10;
        final long j25;
        final long j26;
        final long j27;
        final long j28;
        final long j29;
        ScopeUpdateScope endRestartGroup;
        int i34;
        int i35;
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1207988588);
        ComposerKt.sourceInformation(startRestartGroup, "C(BottomSheetScaffold)P(15,12,13,22,21,10,11:c#material.FabPosition,18,20,17:c#ui.unit.Dp,14:c#ui.graphics.Color,16:c#ui.graphics.Color,19:c#ui.unit.Dp,4,7,9,6:c#ui.unit.Dp,3:c#ui.graphics.Color,5:c#ui.graphics.Color,8:c#ui.graphics.Color,0:c#ui.graphics.Color,2:c#ui.graphics.Color)261@10736L34,267@11105L6,269@11236L6,270@11283L37,274@11540L6,276@11655L6,277@11703L38,278@11788L10,279@11843L6,280@11888L32,283@11991L24,284@12020L3903:BottomSheetScaffold.kt#jmzs0o");
        if ((i5 & 1) != 0) {
            i6 = i2 | 6;
        } else if ((i2 & 14) == 0) {
            i6 = (startRestartGroup.changed(sheetContent) ? 4 : 2) | i2;
        } else {
            i6 = i2;
        }
        int i36 = i5 & 2;
        if (i36 != 0) {
            i6 |= 48;
        } else if ((i2 & 112) == 0) {
            i6 |= startRestartGroup.changed(modifier) ? 32 : 16;
            if ((i2 & 896) != 0) {
                if ((i5 & 4) == 0) {
                    bottomSheetScaffoldState2 = bottomSheetScaffoldState;
                    if (startRestartGroup.changed(bottomSheetScaffoldState2)) {
                        i35 = 256;
                        i6 |= i35;
                    }
                } else {
                    bottomSheetScaffoldState2 = bottomSheetScaffoldState;
                }
                i35 = 128;
                i6 |= i35;
            } else {
                bottomSheetScaffoldState2 = bottomSheetScaffoldState;
            }
            i7 = i5 & 8;
            if (i7 == 0) {
                i6 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
            } else if ((i2 & 7168) == 0) {
                i6 |= startRestartGroup.changed(function2) ? 2048 : 1024;
                i8 = i5 & 16;
                if (i8 != 0) {
                    i6 |= CpioConstants.C_ISBLK;
                    function33 = function3;
                } else {
                    function33 = function3;
                    if ((i2 & 57344) == 0) {
                        i6 |= startRestartGroup.changed(function33) ? 16384 : 8192;
                    }
                }
                i9 = i5 & 32;
                if (i9 != 0) {
                    i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & Opcodes.ASM7) == 0) {
                    i6 |= startRestartGroup.changed(function22) ? 131072 : 65536;
                }
                i10 = i5 & 64;
                if (i10 != 0) {
                    i6 |= 1572864;
                } else if ((i2 & 3670016) == 0) {
                    i6 |= startRestartGroup.changed(i) ? 1048576 : 524288;
                }
                i11 = i5 & 128;
                if (i11 != 0) {
                    i6 |= 12582912;
                } else if ((i2 & 29360128) == 0) {
                    i12 = i11;
                    i6 |= startRestartGroup.changed(z) ? 8388608 : 4194304;
                    if ((i2 & 234881024) != 0) {
                        if ((i5 & 256) == 0) {
                            shape3 = shape;
                            if (startRestartGroup.changed(shape3)) {
                                i34 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                                i6 |= i34;
                            }
                        } else {
                            shape3 = shape;
                        }
                        i34 = 33554432;
                        i6 |= i34;
                    } else {
                        shape3 = shape;
                    }
                    i13 = i5 & 512;
                    if (i13 == 0) {
                        i6 |= LZMA2Options.DICT_SIZE_MAX;
                    } else if ((i2 & 1879048192) == 0) {
                        i14 = i13;
                        i6 |= startRestartGroup.changed(f) ? 536870912 : 268435456;
                        if ((i3 & 14) == 0) {
                            i15 = i3 | (((i5 & 1024) == 0 && startRestartGroup.changed(j)) ? 4 : 2);
                        } else {
                            i15 = i3;
                        }
                        if ((i3 & 112) == 0) {
                            i15 |= ((i5 & 2048) == 0 && startRestartGroup.changed(j2)) ? 32 : 16;
                        }
                        int i37 = i15;
                        i16 = i5 & 4096;
                        if (i16 != 0) {
                            i37 |= 384;
                        } else if ((i3 & 896) == 0) {
                            i37 |= startRestartGroup.changed(f2) ? 256 : 128;
                            i17 = i5 & 8192;
                            if (i17 == 0) {
                                i37 |= KfsConstant.KFS_RSA_KEY_LEN_3072;
                            } else if ((i3 & 7168) == 0) {
                                i37 |= startRestartGroup.changed(function32) ? 2048 : 1024;
                                i18 = i5 & 16384;
                                if (i18 != 0) {
                                    i37 |= CpioConstants.C_ISBLK;
                                } else if ((i3 & 57344) == 0) {
                                    i19 = i18;
                                    i37 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                                    if ((i3 & Opcodes.ASM7) == 0) {
                                        i37 |= ((i5 & 32768) == 0 && startRestartGroup.changed(shape2)) ? 131072 : 65536;
                                    }
                                    i20 = i5 & 65536;
                                    if (i20 == 0) {
                                        i37 |= 1572864;
                                    } else if ((i3 & 3670016) == 0) {
                                        i37 |= startRestartGroup.changed(f3) ? 1048576 : 524288;
                                    }
                                    if ((i3 & 29360128) == 0) {
                                        i37 |= ((i5 & 131072) == 0 && startRestartGroup.changed(j3)) ? 8388608 : 4194304;
                                    }
                                    if ((i3 & 234881024) == 0) {
                                        i37 |= ((i5 & 262144) == 0 && startRestartGroup.changed(j4)) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                                    }
                                    if ((i3 & 1879048192) == 0) {
                                        i37 |= ((i5 & 524288) == 0 && startRestartGroup.changed(j5)) ? 536870912 : 268435456;
                                    }
                                    i21 = i37;
                                    if ((i4 & 14) != 0) {
                                        i22 = i4 | (((i5 & 1048576) == 0 && startRestartGroup.changed(j6)) ? 4 : 2);
                                    } else {
                                        i22 = i4;
                                    }
                                    if ((i4 & 112) != 0) {
                                        j8 = j7;
                                        i22 |= ((i5 & 2097152) == 0 && startRestartGroup.changed(j8)) ? 32 : 16;
                                    } else {
                                        j8 = j7;
                                    }
                                    if ((i5 & 4194304) == 0) {
                                        i22 |= 384;
                                    } else if ((i4 & 896) == 0) {
                                        i22 |= startRestartGroup.changed(content) ? 256 : 128;
                                    }
                                    if (((1533916891 & i6) ^ 306783378) == 0 || ((i21 & 1533916891) ^ 306783378) != 0 || ((i22 & 731) ^ Opcodes.I2C) != 0 || !startRestartGroup.getSkipping()) {
                                        startRestartGroup.startDefaults();
                                        if ((i2 & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                                            Modifier modifier4 = i36 == 0 ? Modifier.INSTANCE : modifier;
                                            if ((i5 & 4) == 0) {
                                                i23 = i22;
                                                i24 = i19;
                                                i25 = i14;
                                                i26 = i17;
                                                i27 = i12;
                                                i28 = i16;
                                                bottomSheetScaffoldState3 = rememberBottomSheetScaffoldState(null, null, null, startRestartGroup, 0, 7);
                                                i6 &= -897;
                                            } else {
                                                i23 = i22;
                                                i24 = i19;
                                                i25 = i14;
                                                i26 = i17;
                                                i27 = i12;
                                                i28 = i16;
                                                bottomSheetScaffoldState3 = bottomSheetScaffoldState2;
                                            }
                                            Function2<? super Composer, ? super Integer, Unit> function28 = i7 == 0 ? null : function2;
                                            if (i8 != 0) {
                                                function33 = ComposableSingletons$BottomSheetScaffoldKt.INSTANCE.m842getLambda1$material_release();
                                            }
                                            Function2<? super Composer, ? super Integer, Unit> function29 = i9 == 0 ? null : function22;
                                            int m905getEnd5ygKITE = i10 == 0 ? FabPosition.INSTANCE.m905getEnd5ygKITE() : i;
                                            boolean z7 = i27 == 0 ? true : z;
                                            if ((i5 & 256) == 0) {
                                                cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getLarge();
                                                i6 &= -234881025;
                                            } else {
                                                cornerBasedShape = shape;
                                            }
                                            float m770getSheetElevationD9Ej5fM = i25 == 0 ? BottomSheetScaffoldDefaults.INSTANCE.m770getSheetElevationD9Ej5fM() : f;
                                            if ((i5 & 1024) == 0) {
                                                i29 = i6;
                                                i21 &= -15;
                                                bottomSheetScaffoldState4 = bottomSheetScaffoldState3;
                                                j9 = MaterialTheme.INSTANCE.getColors(startRestartGroup, 6).m821getSurface0d7_KjU();
                                            } else {
                                                i29 = i6;
                                                bottomSheetScaffoldState4 = bottomSheetScaffoldState3;
                                                j9 = j;
                                            }
                                            if ((i5 & 2048) == 0) {
                                                j10 = ColorsKt.m835contentColorForek8zF_U(j9, startRestartGroup, i21 & 14);
                                                i21 &= -113;
                                            } else {
                                                j10 = j2;
                                            }
                                            float m771getSheetPeekHeightD9Ej5fM = i28 == 0 ? BottomSheetScaffoldDefaults.INSTANCE.m771getSheetPeekHeightD9Ej5fM() : f2;
                                            Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function38 = i26 == 0 ? null : function32;
                                            boolean z8 = i24 == 0 ? true : z2;
                                            long j30 = j9;
                                            if ((i5 & 32768) == 0) {
                                                cornerBasedShape2 = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getLarge();
                                                i21 &= -458753;
                                            } else {
                                                cornerBasedShape2 = shape2;
                                            }
                                            float m862getElevationD9Ej5fM = i20 == 0 ? DrawerDefaults.INSTANCE.m862getElevationD9Ej5fM() : f3;
                                            Shape shape8 = cornerBasedShape2;
                                            if ((i5 & 131072) == 0) {
                                                f4 = m862getElevationD9Ej5fM;
                                                j11 = MaterialTheme.INSTANCE.getColors(startRestartGroup, 6).m821getSurface0d7_KjU();
                                                i21 &= -29360129;
                                            } else {
                                                f4 = m862getElevationD9Ej5fM;
                                                j11 = j3;
                                            }
                                            if ((i5 & 262144) == 0) {
                                                function23 = function28;
                                                j12 = ColorsKt.m835contentColorForek8zF_U(j11, startRestartGroup, (i21 >> 21) & 14);
                                                i21 &= -234881025;
                                            } else {
                                                function23 = function28;
                                                j12 = j4;
                                            }
                                            if ((i5 & 524288) == 0) {
                                                j13 = j11;
                                                i30 = 6;
                                                j14 = DrawerDefaults.INSTANCE.getScrimColor(startRestartGroup, 6);
                                                i21 &= -1879048193;
                                            } else {
                                                j13 = j11;
                                                i30 = 6;
                                                j14 = j5;
                                            }
                                            long j31 = j14;
                                            if ((i5 & 1048576) == 0) {
                                                j15 = MaterialTheme.INSTANCE.getColors(startRestartGroup, i30).m810getBackground0d7_KjU();
                                                i23 &= -15;
                                            } else {
                                                j15 = j6;
                                            }
                                            if ((2097152 & i5) == 0) {
                                                long m835contentColorForek8zF_U = ColorsKt.m835contentColorForek8zF_U(j15, startRestartGroup, i23 & 14);
                                                i31 = i29;
                                                shape4 = shape8;
                                                f5 = f4;
                                                j16 = j31;
                                                bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                                                j18 = j15;
                                                i23 &= -113;
                                                function24 = function29;
                                                i32 = m905getEnd5ygKITE;
                                                z3 = z7;
                                                shape5 = cornerBasedShape;
                                                f6 = m771getSheetPeekHeightD9Ej5fM;
                                                function34 = function33;
                                                f7 = m770getSheetElevationD9Ej5fM;
                                                j19 = j10;
                                                function35 = function38;
                                                z4 = z8;
                                                function25 = function23;
                                                j17 = m835contentColorForek8zF_U;
                                            } else {
                                                i31 = i29;
                                                shape4 = shape8;
                                                f5 = f4;
                                                j16 = j31;
                                                j17 = j7;
                                                bottomSheetScaffoldState5 = bottomSheetScaffoldState4;
                                                j18 = j15;
                                                function24 = function29;
                                                i32 = m905getEnd5ygKITE;
                                                z3 = z7;
                                                shape5 = cornerBasedShape;
                                                f6 = m771getSheetPeekHeightD9Ej5fM;
                                                function34 = function33;
                                                f7 = m770getSheetElevationD9Ej5fM;
                                                j19 = j10;
                                                function35 = function38;
                                                z4 = z8;
                                                function25 = function23;
                                            }
                                            j20 = j13;
                                            j21 = j30;
                                            j22 = j12;
                                            modifier2 = modifier4;
                                        } else {
                                            startRestartGroup.skipToGroupEnd();
                                            if ((i5 & 4) != 0) {
                                                i6 &= -897;
                                            }
                                            if ((i5 & 256) != 0) {
                                                i6 &= -234881025;
                                            }
                                            if ((i5 & 1024) != 0) {
                                                i21 &= -15;
                                            }
                                            if ((i5 & 2048) != 0) {
                                                i21 &= -113;
                                            }
                                            if ((32768 & i5) != 0) {
                                                i21 &= -458753;
                                            }
                                            if ((i5 & 131072) != 0) {
                                                i21 &= -29360129;
                                            }
                                            if ((262144 & i5) != 0) {
                                                i21 &= -234881025;
                                            }
                                            if ((i5 & 524288) != 0) {
                                                i21 &= -1879048193;
                                            }
                                            if ((i5 & 1048576) != 0) {
                                                i22 &= -15;
                                            }
                                            if ((2097152 & i5) != 0) {
                                                modifier2 = modifier;
                                                function25 = function2;
                                                function24 = function22;
                                                i32 = i;
                                                z3 = z;
                                                f7 = f;
                                                j21 = j;
                                                j19 = j2;
                                                f6 = f2;
                                                function35 = function32;
                                                z4 = z2;
                                                shape4 = shape2;
                                                f5 = f3;
                                                j20 = j3;
                                                j22 = j4;
                                                j16 = j5;
                                                j18 = j6;
                                                j17 = j7;
                                                i31 = i6;
                                                i23 = i22 & (-113);
                                                shape5 = shape3;
                                            } else {
                                                modifier2 = modifier;
                                                function25 = function2;
                                                function24 = function22;
                                                i32 = i;
                                                z3 = z;
                                                f7 = f;
                                                j21 = j;
                                                j19 = j2;
                                                f6 = f2;
                                                function35 = function32;
                                                z4 = z2;
                                                shape4 = shape2;
                                                f5 = f3;
                                                j20 = j3;
                                                j22 = j4;
                                                j16 = j5;
                                                j18 = j6;
                                                j17 = j7;
                                                i31 = i6;
                                                shape5 = shape3;
                                                i23 = i22;
                                            }
                                            bottomSheetScaffoldState5 = bottomSheetScaffoldState2;
                                            function34 = function33;
                                        }
                                        startRestartGroup.endDefaults();
                                        startRestartGroup.startReplaceableGroup(-723524056);
                                        ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                                        startRestartGroup.startReplaceableGroup(-3687241);
                                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                        rememberedValue = startRestartGroup.rememberedValue();
                                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                            CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup));
                                            startRestartGroup.updateRememberedValue(compositionScopedCoroutineScopeCanceller);
                                            rememberedValue = compositionScopedCoroutineScopeCanceller;
                                        }
                                        startRestartGroup.endReplaceableGroup();
                                        CoroutineScope coroutineScope = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                                        startRestartGroup.endReplaceableGroup();
                                        composer2 = startRestartGroup;
                                        BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                                        modifier3 = modifier2;
                                        bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                                        function26 = function25;
                                        function36 = function34;
                                        function27 = function24;
                                        i33 = i32;
                                        z5 = z3;
                                        shape6 = shape5;
                                        f8 = f7;
                                        j23 = j21;
                                        j24 = j19;
                                        f9 = f6;
                                        function37 = function35;
                                        z6 = z4;
                                        shape7 = shape4;
                                        f10 = f5;
                                        j25 = j20;
                                        j26 = j22;
                                        j27 = j16;
                                        j28 = j18;
                                        j29 = j17;
                                    } else {
                                        startRestartGroup.skipToGroupEnd();
                                        function26 = function2;
                                        f8 = f;
                                        j23 = j;
                                        j24 = j2;
                                        function37 = function32;
                                        z6 = z2;
                                        shape7 = shape2;
                                        f10 = f3;
                                        j25 = j3;
                                        j26 = j4;
                                        j27 = j5;
                                        j28 = j6;
                                        shape6 = shape3;
                                        j29 = j8;
                                        composer2 = startRestartGroup;
                                        bottomSheetScaffoldState6 = bottomSheetScaffoldState2;
                                        function36 = function33;
                                        modifier3 = modifier;
                                        function27 = function22;
                                        i33 = i;
                                        z5 = z;
                                        f9 = f2;
                                    }
                                    endRestartGroup = composer2.endRestartGroup();
                                    if (endRestartGroup != null) {
                                        return;
                                    }
                                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffold$2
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

                                        public final void invoke(Composer composer3, int i38) {
                                            BottomSheetScaffoldKt.m772BottomSheetScaffoldbGncdBI(sheetContent, modifier3, bottomSheetScaffoldState6, function26, function36, function27, i33, z5, shape6, f8, j23, j24, f9, function37, z6, shape7, f10, j25, j26, j27, j28, j29, content, composer3, i2 | 1, i3, i4, i5);
                                        }
                                    });
                                    return;
                                }
                                i19 = i18;
                                if ((i3 & Opcodes.ASM7) == 0) {
                                }
                                i20 = i5 & 65536;
                                if (i20 == 0) {
                                }
                                if ((i3 & 29360128) == 0) {
                                }
                                if ((i3 & 234881024) == 0) {
                                }
                                if ((i3 & 1879048192) == 0) {
                                }
                                i21 = i37;
                                if ((i4 & 14) != 0) {
                                }
                                if ((i4 & 112) != 0) {
                                }
                                if ((i5 & 4194304) == 0) {
                                }
                                if (((1533916891 & i6) ^ 306783378) == 0) {
                                }
                                startRestartGroup.startDefaults();
                                if ((i2 & 1) != 0) {
                                }
                                if (i36 == 0) {
                                }
                                if ((i5 & 4) == 0) {
                                }
                                if (i7 == 0) {
                                }
                                if (i8 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i10 == 0) {
                                }
                                if (i27 == 0) {
                                }
                                if ((i5 & 256) == 0) {
                                }
                                if (i25 == 0) {
                                }
                                if ((i5 & 1024) == 0) {
                                }
                                if ((i5 & 2048) == 0) {
                                }
                                if (i28 == 0) {
                                }
                                if (i26 == 0) {
                                }
                                if (i24 == 0) {
                                }
                                long j302 = j9;
                                if ((i5 & 32768) == 0) {
                                }
                                if (i20 == 0) {
                                }
                                Shape shape82 = cornerBasedShape2;
                                if ((i5 & 131072) == 0) {
                                }
                                if ((i5 & 262144) == 0) {
                                }
                                if ((i5 & 524288) == 0) {
                                }
                                long j312 = j14;
                                if ((i5 & 1048576) == 0) {
                                }
                                if ((2097152 & i5) == 0) {
                                }
                                j20 = j13;
                                j21 = j302;
                                j22 = j12;
                                modifier2 = modifier4;
                                startRestartGroup.endDefaults();
                                startRestartGroup.startReplaceableGroup(-723524056);
                                ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                                startRestartGroup.startReplaceableGroup(-3687241);
                                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                                rememberedValue = startRestartGroup.rememberedValue();
                                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                }
                                startRestartGroup.endReplaceableGroup();
                                CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                                startRestartGroup.endReplaceableGroup();
                                composer2 = startRestartGroup;
                                BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope2, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                                modifier3 = modifier2;
                                bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                                function26 = function25;
                                function36 = function34;
                                function27 = function24;
                                i33 = i32;
                                z5 = z3;
                                shape6 = shape5;
                                f8 = f7;
                                j23 = j21;
                                j24 = j19;
                                f9 = f6;
                                function37 = function35;
                                z6 = z4;
                                shape7 = shape4;
                                f10 = f5;
                                j25 = j20;
                                j26 = j22;
                                j27 = j16;
                                j28 = j18;
                                j29 = j17;
                                endRestartGroup = composer2.endRestartGroup();
                                if (endRestartGroup != null) {
                                }
                            }
                            i18 = i5 & 16384;
                            if (i18 != 0) {
                            }
                            i19 = i18;
                            if ((i3 & Opcodes.ASM7) == 0) {
                            }
                            i20 = i5 & 65536;
                            if (i20 == 0) {
                            }
                            if ((i3 & 29360128) == 0) {
                            }
                            if ((i3 & 234881024) == 0) {
                            }
                            if ((i3 & 1879048192) == 0) {
                            }
                            i21 = i37;
                            if ((i4 & 14) != 0) {
                            }
                            if ((i4 & 112) != 0) {
                            }
                            if ((i5 & 4194304) == 0) {
                            }
                            if (((1533916891 & i6) ^ 306783378) == 0) {
                            }
                            startRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                            }
                            if (i36 == 0) {
                            }
                            if ((i5 & 4) == 0) {
                            }
                            if (i7 == 0) {
                            }
                            if (i8 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i10 == 0) {
                            }
                            if (i27 == 0) {
                            }
                            if ((i5 & 256) == 0) {
                            }
                            if (i25 == 0) {
                            }
                            if ((i5 & 1024) == 0) {
                            }
                            if ((i5 & 2048) == 0) {
                            }
                            if (i28 == 0) {
                            }
                            if (i26 == 0) {
                            }
                            if (i24 == 0) {
                            }
                            long j3022 = j9;
                            if ((i5 & 32768) == 0) {
                            }
                            if (i20 == 0) {
                            }
                            Shape shape822 = cornerBasedShape2;
                            if ((i5 & 131072) == 0) {
                            }
                            if ((i5 & 262144) == 0) {
                            }
                            if ((i5 & 524288) == 0) {
                            }
                            long j3122 = j14;
                            if ((i5 & 1048576) == 0) {
                            }
                            if ((2097152 & i5) == 0) {
                            }
                            j20 = j13;
                            j21 = j3022;
                            j22 = j12;
                            modifier2 = modifier4;
                            startRestartGroup.endDefaults();
                            startRestartGroup.startReplaceableGroup(-723524056);
                            ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            }
                            startRestartGroup.endReplaceableGroup();
                            CoroutineScope coroutineScope22 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                            startRestartGroup.endReplaceableGroup();
                            composer2 = startRestartGroup;
                            BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope22, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                            modifier3 = modifier2;
                            bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                            function26 = function25;
                            function36 = function34;
                            function27 = function24;
                            i33 = i32;
                            z5 = z3;
                            shape6 = shape5;
                            f8 = f7;
                            j23 = j21;
                            j24 = j19;
                            f9 = f6;
                            function37 = function35;
                            z6 = z4;
                            shape7 = shape4;
                            f10 = f5;
                            j25 = j20;
                            j26 = j22;
                            j27 = j16;
                            j28 = j18;
                            j29 = j17;
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup != null) {
                            }
                        }
                        i17 = i5 & 8192;
                        if (i17 == 0) {
                        }
                        i18 = i5 & 16384;
                        if (i18 != 0) {
                        }
                        i19 = i18;
                        if ((i3 & Opcodes.ASM7) == 0) {
                        }
                        i20 = i5 & 65536;
                        if (i20 == 0) {
                        }
                        if ((i3 & 29360128) == 0) {
                        }
                        if ((i3 & 234881024) == 0) {
                        }
                        if ((i3 & 1879048192) == 0) {
                        }
                        i21 = i37;
                        if ((i4 & 14) != 0) {
                        }
                        if ((i4 & 112) != 0) {
                        }
                        if ((i5 & 4194304) == 0) {
                        }
                        if (((1533916891 & i6) ^ 306783378) == 0) {
                        }
                        startRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                        }
                        if (i36 == 0) {
                        }
                        if ((i5 & 4) == 0) {
                        }
                        if (i7 == 0) {
                        }
                        if (i8 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i10 == 0) {
                        }
                        if (i27 == 0) {
                        }
                        if ((i5 & 256) == 0) {
                        }
                        if (i25 == 0) {
                        }
                        if ((i5 & 1024) == 0) {
                        }
                        if ((i5 & 2048) == 0) {
                        }
                        if (i28 == 0) {
                        }
                        if (i26 == 0) {
                        }
                        if (i24 == 0) {
                        }
                        long j30222 = j9;
                        if ((i5 & 32768) == 0) {
                        }
                        if (i20 == 0) {
                        }
                        Shape shape8222 = cornerBasedShape2;
                        if ((i5 & 131072) == 0) {
                        }
                        if ((i5 & 262144) == 0) {
                        }
                        if ((i5 & 524288) == 0) {
                        }
                        long j31222 = j14;
                        if ((i5 & 1048576) == 0) {
                        }
                        if ((2097152 & i5) == 0) {
                        }
                        j20 = j13;
                        j21 = j30222;
                        j22 = j12;
                        modifier2 = modifier4;
                        startRestartGroup.endDefaults();
                        startRestartGroup.startReplaceableGroup(-723524056);
                        ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                        startRestartGroup.startReplaceableGroup(-3687241);
                        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                        rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        startRestartGroup.endReplaceableGroup();
                        CoroutineScope coroutineScope222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                        startRestartGroup.endReplaceableGroup();
                        composer2 = startRestartGroup;
                        BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope222, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                        modifier3 = modifier2;
                        bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                        function26 = function25;
                        function36 = function34;
                        function27 = function24;
                        i33 = i32;
                        z5 = z3;
                        shape6 = shape5;
                        f8 = f7;
                        j23 = j21;
                        j24 = j19;
                        f9 = f6;
                        function37 = function35;
                        z6 = z4;
                        shape7 = shape4;
                        f10 = f5;
                        j25 = j20;
                        j26 = j22;
                        j27 = j16;
                        j28 = j18;
                        j29 = j17;
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup != null) {
                        }
                    }
                    i14 = i13;
                    if ((i3 & 14) == 0) {
                    }
                    if ((i3 & 112) == 0) {
                    }
                    int i372 = i15;
                    i16 = i5 & 4096;
                    if (i16 != 0) {
                    }
                    i17 = i5 & 8192;
                    if (i17 == 0) {
                    }
                    i18 = i5 & 16384;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    if ((i3 & Opcodes.ASM7) == 0) {
                    }
                    i20 = i5 & 65536;
                    if (i20 == 0) {
                    }
                    if ((i3 & 29360128) == 0) {
                    }
                    if ((i3 & 234881024) == 0) {
                    }
                    if ((i3 & 1879048192) == 0) {
                    }
                    i21 = i372;
                    if ((i4 & 14) != 0) {
                    }
                    if ((i4 & 112) != 0) {
                    }
                    if ((i5 & 4194304) == 0) {
                    }
                    if (((1533916891 & i6) ^ 306783378) == 0) {
                    }
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                    }
                    if (i36 == 0) {
                    }
                    if ((i5 & 4) == 0) {
                    }
                    if (i7 == 0) {
                    }
                    if (i8 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i10 == 0) {
                    }
                    if (i27 == 0) {
                    }
                    if ((i5 & 256) == 0) {
                    }
                    if (i25 == 0) {
                    }
                    if ((i5 & 1024) == 0) {
                    }
                    if ((i5 & 2048) == 0) {
                    }
                    if (i28 == 0) {
                    }
                    if (i26 == 0) {
                    }
                    if (i24 == 0) {
                    }
                    long j302222 = j9;
                    if ((i5 & 32768) == 0) {
                    }
                    if (i20 == 0) {
                    }
                    Shape shape82222 = cornerBasedShape2;
                    if ((i5 & 131072) == 0) {
                    }
                    if ((i5 & 262144) == 0) {
                    }
                    if ((i5 & 524288) == 0) {
                    }
                    long j312222 = j14;
                    if ((i5 & 1048576) == 0) {
                    }
                    if ((2097152 & i5) == 0) {
                    }
                    j20 = j13;
                    j21 = j302222;
                    j22 = j12;
                    modifier2 = modifier4;
                    startRestartGroup.endDefaults();
                    startRestartGroup.startReplaceableGroup(-723524056);
                    ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                    startRestartGroup.startReplaceableGroup(-3687241);
                    ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    startRestartGroup.endReplaceableGroup();
                    CoroutineScope coroutineScope2222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                    startRestartGroup.endReplaceableGroup();
                    composer2 = startRestartGroup;
                    BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope2222, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                    modifier3 = modifier2;
                    bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                    function26 = function25;
                    function36 = function34;
                    function27 = function24;
                    i33 = i32;
                    z5 = z3;
                    shape6 = shape5;
                    f8 = f7;
                    j23 = j21;
                    j24 = j19;
                    f9 = f6;
                    function37 = function35;
                    z6 = z4;
                    shape7 = shape4;
                    f10 = f5;
                    j25 = j20;
                    j26 = j22;
                    j27 = j16;
                    j28 = j18;
                    j29 = j17;
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup != null) {
                    }
                }
                i12 = i11;
                if ((i2 & 234881024) != 0) {
                }
                i13 = i5 & 512;
                if (i13 == 0) {
                }
                i14 = i13;
                if ((i3 & 14) == 0) {
                }
                if ((i3 & 112) == 0) {
                }
                int i3722 = i15;
                i16 = i5 & 4096;
                if (i16 != 0) {
                }
                i17 = i5 & 8192;
                if (i17 == 0) {
                }
                i18 = i5 & 16384;
                if (i18 != 0) {
                }
                i19 = i18;
                if ((i3 & Opcodes.ASM7) == 0) {
                }
                i20 = i5 & 65536;
                if (i20 == 0) {
                }
                if ((i3 & 29360128) == 0) {
                }
                if ((i3 & 234881024) == 0) {
                }
                if ((i3 & 1879048192) == 0) {
                }
                i21 = i3722;
                if ((i4 & 14) != 0) {
                }
                if ((i4 & 112) != 0) {
                }
                if ((i5 & 4194304) == 0) {
                }
                if (((1533916891 & i6) ^ 306783378) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                }
                if (i36 == 0) {
                }
                if ((i5 & 4) == 0) {
                }
                if (i7 == 0) {
                }
                if (i8 != 0) {
                }
                if (i9 == 0) {
                }
                if (i10 == 0) {
                }
                if (i27 == 0) {
                }
                if ((i5 & 256) == 0) {
                }
                if (i25 == 0) {
                }
                if ((i5 & 1024) == 0) {
                }
                if ((i5 & 2048) == 0) {
                }
                if (i28 == 0) {
                }
                if (i26 == 0) {
                }
                if (i24 == 0) {
                }
                long j3022222 = j9;
                if ((i5 & 32768) == 0) {
                }
                if (i20 == 0) {
                }
                Shape shape822222 = cornerBasedShape2;
                if ((i5 & 131072) == 0) {
                }
                if ((i5 & 262144) == 0) {
                }
                if ((i5 & 524288) == 0) {
                }
                long j3122222 = j14;
                if ((i5 & 1048576) == 0) {
                }
                if ((2097152 & i5) == 0) {
                }
                j20 = j13;
                j21 = j3022222;
                j22 = j12;
                modifier2 = modifier4;
                startRestartGroup.endDefaults();
                startRestartGroup.startReplaceableGroup(-723524056);
                ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
                startRestartGroup.startReplaceableGroup(-3687241);
                ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                startRestartGroup.endReplaceableGroup();
                CoroutineScope coroutineScope22222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
                startRestartGroup.endReplaceableGroup();
                composer2 = startRestartGroup;
                BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope22222, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
                modifier3 = modifier2;
                bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
                function26 = function25;
                function36 = function34;
                function27 = function24;
                i33 = i32;
                z5 = z3;
                shape6 = shape5;
                f8 = f7;
                j23 = j21;
                j24 = j19;
                f9 = f6;
                function37 = function35;
                z6 = z4;
                shape7 = shape4;
                f10 = f5;
                j25 = j20;
                j26 = j22;
                j27 = j16;
                j28 = j18;
                j29 = j17;
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                }
            }
            i8 = i5 & 16;
            if (i8 != 0) {
            }
            i9 = i5 & 32;
            if (i9 != 0) {
            }
            i10 = i5 & 64;
            if (i10 != 0) {
            }
            i11 = i5 & 128;
            if (i11 != 0) {
            }
            i12 = i11;
            if ((i2 & 234881024) != 0) {
            }
            i13 = i5 & 512;
            if (i13 == 0) {
            }
            i14 = i13;
            if ((i3 & 14) == 0) {
            }
            if ((i3 & 112) == 0) {
            }
            int i37222 = i15;
            i16 = i5 & 4096;
            if (i16 != 0) {
            }
            i17 = i5 & 8192;
            if (i17 == 0) {
            }
            i18 = i5 & 16384;
            if (i18 != 0) {
            }
            i19 = i18;
            if ((i3 & Opcodes.ASM7) == 0) {
            }
            i20 = i5 & 65536;
            if (i20 == 0) {
            }
            if ((i3 & 29360128) == 0) {
            }
            if ((i3 & 234881024) == 0) {
            }
            if ((i3 & 1879048192) == 0) {
            }
            i21 = i37222;
            if ((i4 & 14) != 0) {
            }
            if ((i4 & 112) != 0) {
            }
            if ((i5 & 4194304) == 0) {
            }
            if (((1533916891 & i6) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
            }
            if (i36 == 0) {
            }
            if ((i5 & 4) == 0) {
            }
            if (i7 == 0) {
            }
            if (i8 != 0) {
            }
            if (i9 == 0) {
            }
            if (i10 == 0) {
            }
            if (i27 == 0) {
            }
            if ((i5 & 256) == 0) {
            }
            if (i25 == 0) {
            }
            if ((i5 & 1024) == 0) {
            }
            if ((i5 & 2048) == 0) {
            }
            if (i28 == 0) {
            }
            if (i26 == 0) {
            }
            if (i24 == 0) {
            }
            long j30222222 = j9;
            if ((i5 & 32768) == 0) {
            }
            if (i20 == 0) {
            }
            Shape shape8222222 = cornerBasedShape2;
            if ((i5 & 131072) == 0) {
            }
            if ((i5 & 262144) == 0) {
            }
            if ((i5 & 524288) == 0) {
            }
            long j31222222 = j14;
            if ((i5 & 1048576) == 0) {
            }
            if ((2097152 & i5) == 0) {
            }
            j20 = j13;
            j21 = j30222222;
            j22 = j12;
            modifier2 = modifier4;
            startRestartGroup.endDefaults();
            startRestartGroup.startReplaceableGroup(-723524056);
            ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
            startRestartGroup.startReplaceableGroup(-3687241);
            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
            rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            }
            startRestartGroup.endReplaceableGroup();
            CoroutineScope coroutineScope222222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
            startRestartGroup.endReplaceableGroup();
            composer2 = startRestartGroup;
            BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope222222, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
            modifier3 = modifier2;
            bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
            function26 = function25;
            function36 = function34;
            function27 = function24;
            i33 = i32;
            z5 = z3;
            shape6 = shape5;
            f8 = f7;
            j23 = j21;
            j24 = j19;
            f9 = f6;
            function37 = function35;
            z6 = z4;
            shape7 = shape4;
            f10 = f5;
            j25 = j20;
            j26 = j22;
            j27 = j16;
            j28 = j18;
            j29 = j17;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        if ((i2 & 896) != 0) {
        }
        i7 = i5 & 8;
        if (i7 == 0) {
        }
        i8 = i5 & 16;
        if (i8 != 0) {
        }
        i9 = i5 & 32;
        if (i9 != 0) {
        }
        i10 = i5 & 64;
        if (i10 != 0) {
        }
        i11 = i5 & 128;
        if (i11 != 0) {
        }
        i12 = i11;
        if ((i2 & 234881024) != 0) {
        }
        i13 = i5 & 512;
        if (i13 == 0) {
        }
        i14 = i13;
        if ((i3 & 14) == 0) {
        }
        if ((i3 & 112) == 0) {
        }
        int i372222 = i15;
        i16 = i5 & 4096;
        if (i16 != 0) {
        }
        i17 = i5 & 8192;
        if (i17 == 0) {
        }
        i18 = i5 & 16384;
        if (i18 != 0) {
        }
        i19 = i18;
        if ((i3 & Opcodes.ASM7) == 0) {
        }
        i20 = i5 & 65536;
        if (i20 == 0) {
        }
        if ((i3 & 29360128) == 0) {
        }
        if ((i3 & 234881024) == 0) {
        }
        if ((i3 & 1879048192) == 0) {
        }
        i21 = i372222;
        if ((i4 & 14) != 0) {
        }
        if ((i4 & 112) != 0) {
        }
        if ((i5 & 4194304) == 0) {
        }
        if (((1533916891 & i6) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i2 & 1) != 0) {
        }
        if (i36 == 0) {
        }
        if ((i5 & 4) == 0) {
        }
        if (i7 == 0) {
        }
        if (i8 != 0) {
        }
        if (i9 == 0) {
        }
        if (i10 == 0) {
        }
        if (i27 == 0) {
        }
        if ((i5 & 256) == 0) {
        }
        if (i25 == 0) {
        }
        if ((i5 & 1024) == 0) {
        }
        if ((i5 & 2048) == 0) {
        }
        if (i28 == 0) {
        }
        if (i26 == 0) {
        }
        if (i24 == 0) {
        }
        long j302222222 = j9;
        if ((i5 & 32768) == 0) {
        }
        if (i20 == 0) {
        }
        Shape shape82222222 = cornerBasedShape2;
        if ((i5 & 131072) == 0) {
        }
        if ((i5 & 262144) == 0) {
        }
        if ((i5 & 524288) == 0) {
        }
        long j312222222 = j14;
        if ((i5 & 1048576) == 0) {
        }
        if ((2097152 & i5) == 0) {
        }
        j20 = j13;
        j21 = j302222222;
        j22 = j12;
        modifier2 = modifier4;
        startRestartGroup.endDefaults();
        startRestartGroup.startReplaceableGroup(-723524056);
        ComposerKt.sourceInformation(startRestartGroup, "C(rememberCoroutineScope)475@19849L144:Effects.kt#9igjgp");
        startRestartGroup.startReplaceableGroup(-3687241);
        ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
        rememberedValue = startRestartGroup.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
        }
        startRestartGroup.endReplaceableGroup();
        CoroutineScope coroutineScope2222222 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
        startRestartGroup.endReplaceableGroup();
        composer2 = startRestartGroup;
        BoxWithConstraintsKt.BoxWithConstraints(modifier2, null, false, ComposableLambdaKt.composableLambda(composer2, -819902049, true, new BottomSheetScaffoldKt$BottomSheetScaffold$1(bottomSheetScaffoldState5, z3, function35, z4, shape4, f5, j20, j22, j16, i21, f6, coroutineScope2222222, i32, i31, j18, j17, i23, function25, content, shape5, j21, j19, f7, sheetContent, function24, function34)), composer2, ((i31 >> 3) & 14) | KfsConstant.KFS_RSA_KEY_LEN_3072, 6);
        modifier3 = modifier2;
        bottomSheetScaffoldState6 = bottomSheetScaffoldState5;
        function26 = function25;
        function36 = function34;
        function27 = function24;
        i33 = i32;
        z5 = z3;
        shape6 = shape5;
        f8 = f7;
        j23 = j21;
        j24 = j19;
        f9 = f6;
        function37 = function35;
        z6 = z4;
        shape7 = shape4;
        f10 = f5;
        j25 = j20;
        j26 = j22;
        j27 = j16;
        j28 = j18;
        j29 = j17;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* renamed from: BottomSheetScaffoldStack-SlNgfk0 */
    public static final void m773BottomSheetScaffoldStackSlNgfk0(final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final State<Float> state, final int i, Composer composer, final int i2) {
        int i3;
        Composer startRestartGroup = composer.startRestartGroup(1491542599);
        ComposerKt.sourceInformation(startRestartGroup, "C(BottomSheetScaffoldStack)P(!2,3,5!,4:c#material.FabPosition)390@16235L1315:BottomSheetScaffold.kt#jmzs0o");
        if ((i2 & 14) == 0) {
            i3 = (startRestartGroup.changed(function2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= startRestartGroup.changed(function22) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= startRestartGroup.changed(function23) ? 256 : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= startRestartGroup.changed(function24) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= startRestartGroup.changed(state) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= startRestartGroup.changed(i) ? 131072 : 65536;
        }
        if (((374491 & i3) ^ 74898) != 0 || !startRestartGroup.getSkipping()) {
            MeasurePolicy measurePolicy = new MeasurePolicy() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldStack$2
                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i4) {
                    return MeasurePolicy.DefaultImpls.maxIntrinsicHeight(this, intrinsicMeasureScope, list, i4);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i4) {
                    return MeasurePolicy.DefaultImpls.maxIntrinsicWidth(this, intrinsicMeasureScope, list, i4);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i4) {
                    return MeasurePolicy.DefaultImpls.minIntrinsicHeight(this, intrinsicMeasureScope, list, i4);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i4) {
                    return MeasurePolicy.DefaultImpls.minIntrinsicWidth(this, intrinsicMeasureScope, list, i4);
                }

                @Override // androidx.compose.ui.layout.MeasurePolicy
                /* renamed from: measure-3p2s80s */
                public final MeasureResult mo55measure3p2s80s(final MeasureScope Layout, final List<? extends Measurable> measurables, final long j) {
                    Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
                    Intrinsics.checkNotNullParameter(measurables, "measurables");
                    final Placeable mo2835measureBRTryo0 = ((Measurable) CollectionsKt.first((List) measurables)).mo2835measureBRTryo0(j);
                    int width = mo2835measureBRTryo0.getWidth();
                    int height = mo2835measureBRTryo0.getHeight();
                    final State<Float> state2 = state;
                    final int i4 = i;
                    return MeasureScope.DefaultImpls.layout$default(Layout, width, height, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldStack$2$measure$1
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
                            float f;
                            int i5;
                            Intrinsics.checkNotNullParameter(layout, "$this$layout");
                            Placeable.PlacementScope.placeRelative$default(layout, Placeable.this, 0, 0, 0.0f, 4, null);
                            List drop = CollectionsKt.drop(measurables, 1);
                            long j2 = j;
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(drop, 10));
                            Iterator it = drop.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((Measurable) it.next()).mo2835measureBRTryo0(Constraints.m3371copyZbe2FdA$default(j2, 0, 0, 0, 0, 10, null)));
                            }
                            ArrayList arrayList2 = arrayList;
                            Placeable placeable = (Placeable) arrayList2.get(0);
                            Placeable placeable2 = (Placeable) arrayList2.get(1);
                            Placeable placeable3 = (Placeable) arrayList2.get(2);
                            int roundToInt = MathKt.roundToInt(state2.getValue().floatValue());
                            Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, roundToInt, 0.0f, 4, null);
                            if (FabPosition.m900equalsimpl0(i4, FabPosition.INSTANCE.m904getCenter5ygKITE())) {
                                i5 = (Placeable.this.getWidth() - placeable2.getWidth()) / 2;
                            } else {
                                int width2 = Placeable.this.getWidth() - placeable2.getWidth();
                                MeasureScope measureScope = Layout;
                                f = BottomSheetScaffoldKt.FabEndSpacing;
                                i5 = width2 - measureScope.mo320roundToPx0680j_4(f);
                            }
                            Placeable.PlacementScope.placeRelative$default(layout, placeable2, i5, roundToInt - (placeable2.getHeight() / 2), 0.0f, 4, null);
                            Placeable.PlacementScope.placeRelative$default(layout, placeable3, (Placeable.this.getWidth() - placeable3.getWidth()) / 2, Placeable.this.getHeight() - placeable3.getHeight(), 0.0f, 4, null);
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
            startRestartGroup.startReplaceableGroup(-526644304);
            ComposerKt.sourceInformation(startRestartGroup, "C392@16275L6,393@16294L13,394@16320L22,395@16355L14:BottomSheetScaffold.kt#jmzs0o");
            function2.invoke(startRestartGroup, Integer.valueOf(i3 & 14));
            function22.invoke(startRestartGroup, Integer.valueOf((i3 >> 3) & 14));
            function23.invoke(startRestartGroup, Integer.valueOf((i3 >> 6) & 14));
            function24.invoke(startRestartGroup, Integer.valueOf((i3 >> 9) & 14));
            startRestartGroup.endReplaceableGroup();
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
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.BottomSheetScaffoldKt$BottomSheetScaffoldStack$3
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
                BottomSheetScaffoldKt.m773BottomSheetScaffoldStackSlNgfk0(function2, function22, function23, function24, state, i, composer2, i2 | 1);
            }
        });
    }
}
