package androidx.compose.material;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.huawei.wisesecurity.ucs.common.exception.UcsErrorCode;
import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tukaani.xz.LZMA2Options;

/* compiled from: Card.kt */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¬\u0001\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001af\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u001aH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"Card", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "border", "Landroidx/compose/foundation/BorderStroke;", "elevation", "Landroidx/compose/ui/unit/Dp;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "indication", "Landroidx/compose/foundation/Indication;", "enabled", "", "onClickLabel", "", "role", "Landroidx/compose/ui/semantics/Role;", "content", "Landroidx/compose/runtime/Composable;", "Card-9VG74zQ", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/Indication;ZLjava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Card-F-jzlyU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJLandroidx/compose/foundation/BorderStroke;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "material_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes.dex */
public final class CardKt {
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ac  */
    /* renamed from: Card-F-jzlyU, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m792CardFjzlyU(Modifier modifier, Shape shape, long j, long j2, BorderStroke borderStroke, float f, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Shape shape2;
        long j3;
        long j4;
        BorderStroke borderStroke2;
        int i4;
        float f2;
        CornerBasedShape cornerBasedShape;
        Modifier modifier3;
        Shape shape3;
        float m3412constructorimpl;
        long j5;
        long j6;
        BorderStroke borderStroke3;
        final Shape shape4;
        final long j7;
        final long j8;
        final BorderStroke borderStroke4;
        final float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1541784673);
        ComposerKt.sourceInformation(startRestartGroup, "C(Card)P(5,6,0:c#ui.graphics.Color,3:c#ui.graphics.Color!1,4:c#ui.unit.Dp)58@2533L6,59@2591L6,60@2633L32,65@2771L218:Card.kt#jmzs0o");
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 14) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 112) == 0) {
            if ((i2 & 2) == 0) {
                shape2 = shape;
                if (startRestartGroup.changed(shape2)) {
                    i8 = 32;
                    i3 |= i8;
                }
            } else {
                shape2 = shape;
            }
            i8 = 16;
            i3 |= i8;
        } else {
            shape2 = shape;
        }
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j3 = j;
                if (startRestartGroup.changed(j3)) {
                    i7 = 256;
                    i3 |= i7;
                }
            } else {
                j3 = j;
            }
            i7 = 128;
            i3 |= i7;
        } else {
            j3 = j;
        }
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                j4 = j2;
                if (startRestartGroup.changed(j4)) {
                    i6 = 2048;
                    i3 |= i6;
                }
            } else {
                j4 = j2;
            }
            i6 = 1024;
            i3 |= i6;
        } else {
            j4 = j2;
        }
        int i10 = i2 & 16;
        if (i10 != 0) {
            i3 |= CpioConstants.C_ISBLK;
        } else if ((57344 & i) == 0) {
            borderStroke2 = borderStroke;
            i3 |= startRestartGroup.changed(borderStroke2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((458752 & i) == 0) {
                f2 = f;
                i3 |= startRestartGroup.changed(f2) ? 131072 : 65536;
                if ((i2 & 64) == 0) {
                    i5 = (3670016 & i) == 0 ? startRestartGroup.changed(content) ? 1048576 : 524288 : 1572864;
                    if (((2995931 & i3) ^ 599186) == 0 || !startRestartGroup.getSkipping()) {
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                            Modifier.Companion companion = i9 == 0 ? Modifier.INSTANCE : modifier2;
                            if ((i2 & 2) == 0) {
                                cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium();
                                i3 &= -113;
                            } else {
                                cornerBasedShape = shape2;
                            }
                            if ((i2 & 4) != 0) {
                                i3 &= -897;
                                j3 = MaterialTheme.INSTANCE.getColors(startRestartGroup, 6).m821getSurface0d7_KjU();
                            }
                            if ((i2 & 8) != 0) {
                                j4 = ColorsKt.m835contentColorForek8zF_U(j3, startRestartGroup, (i3 >> 6) & 14);
                                i3 &= -7169;
                            }
                            if (i10 != 0) {
                                borderStroke2 = null;
                            }
                            if (i4 == 0) {
                                modifier3 = companion;
                                shape3 = cornerBasedShape;
                                m3412constructorimpl = Dp.m3412constructorimpl(1);
                                j5 = j3;
                                j6 = j4;
                                borderStroke3 = borderStroke2;
                                startRestartGroup.endDefaults();
                                SurfaceKt.m1019SurfaceFjzlyU(modifier3, shape3, j5, j6, borderStroke3, m3412constructorimpl, content, startRestartGroup, i3 & 4194302, 0);
                                modifier2 = modifier3;
                                shape4 = shape3;
                                j7 = j5;
                                j8 = j6;
                                borderStroke4 = borderStroke3;
                                f3 = m3412constructorimpl;
                            } else {
                                modifier3 = companion;
                                shape3 = cornerBasedShape;
                            }
                        } else {
                            startRestartGroup.skipToGroupEnd();
                            if ((i2 & 2) != 0) {
                                i3 &= -113;
                            }
                            if ((i2 & 4) != 0) {
                                i3 &= -897;
                            }
                            if ((i2 & 8) != 0) {
                                i3 &= -7169;
                            }
                            modifier3 = modifier2;
                            shape3 = shape2;
                        }
                        j5 = j3;
                        j6 = j4;
                        borderStroke3 = borderStroke2;
                        m3412constructorimpl = f2;
                        startRestartGroup.endDefaults();
                        SurfaceKt.m1019SurfaceFjzlyU(modifier3, shape3, j5, j6, borderStroke3, m3412constructorimpl, content, startRestartGroup, i3 & 4194302, 0);
                        modifier2 = modifier3;
                        shape4 = shape3;
                        j7 = j5;
                        j8 = j6;
                        borderStroke4 = borderStroke3;
                        f3 = m3412constructorimpl;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        shape4 = shape2;
                        j7 = j3;
                        j8 = j4;
                        borderStroke4 = borderStroke2;
                        f3 = f2;
                    }
                    ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
                    if (endRestartGroup == null) {
                        return;
                    }
                    endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CardKt$Card$1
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

                        public final void invoke(Composer composer2, int i11) {
                            CardKt.m792CardFjzlyU(Modifier.this, shape4, j7, j8, borderStroke4, f3, content, composer2, i | 1, i2);
                        }
                    });
                    return;
                }
                i3 |= i5;
                if (((2995931 & i3) ^ 599186) == 0) {
                }
                startRestartGroup.startDefaults();
                if ((i & 1) != 0) {
                }
                if (i9 == 0) {
                }
                if ((i2 & 2) == 0) {
                }
                if ((i2 & 4) != 0) {
                }
                if ((i2 & 8) != 0) {
                }
                if (i10 != 0) {
                }
                if (i4 == 0) {
                }
            }
            f2 = f;
            if ((i2 & 64) == 0) {
            }
            i3 |= i5;
            if (((2995931 & i3) ^ 599186) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            if (i9 == 0) {
            }
            if ((i2 & 2) == 0) {
            }
            if ((i2 & 4) != 0) {
            }
            if ((i2 & 8) != 0) {
            }
            if (i10 != 0) {
            }
            if (i4 == 0) {
            }
        }
        borderStroke2 = borderStroke;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        f2 = f;
        if ((i2 & 64) == 0) {
        }
        i3 |= i5;
        if (((2995931 & i3) ^ 599186) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        if (i9 == 0) {
        }
        if ((i2 & 2) == 0) {
        }
        if ((i2 & 4) != 0) {
        }
        if ((i2 & 8) != 0) {
        }
        if (i10 != 0) {
        }
        if (i4 == 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021f  */
    @ExperimentalMaterialApi
    /* renamed from: Card-9VG74zQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m791Card9VG74zQ(final Function0<Unit> onClick, Modifier modifier, Shape shape, long j, long j2, BorderStroke borderStroke, float f, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, String str, Role role, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        final BorderStroke borderStroke2;
        int i6;
        final float f2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        CornerBasedShape cornerBasedShape;
        long j3;
        long j4;
        MutableInteractionSource mutableInteractionSource2;
        MutableInteractionSource mutableInteractionSource3;
        long j5;
        Indication indication2;
        Shape shape2;
        MutableInteractionSource mutableInteractionSource4;
        Role role2;
        Indication indication3;
        boolean z2;
        String str2;
        float f3;
        BorderStroke borderStroke3;
        long j6;
        long j7;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        final Shape shape3;
        final long j8;
        final long j9;
        final MutableInteractionSource mutableInteractionSource5;
        final Indication indication4;
        final boolean z3;
        final String str3;
        final Role role3;
        ScopeUpdateScope endRestartGroup;
        int i13;
        int i14;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1541787262);
        ComposerKt.sourceInformation(startRestartGroup, "C(Card)P(9,8,12,0:c#ui.graphics.Color,3:c#ui.graphics.Color!1,4:c#ui.unit.Dp,7,6,5,10,11:c#ui.semantics.Role)114@5147L6,115@5205L6,116@5247L32,119@5391L39,120@5478L7,126@5618L410:Card.kt#jmzs0o");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 14) == 0) {
            i4 = (startRestartGroup.changed(onClick) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        int i15 = i3 & 2;
        if (i15 != 0) {
            i4 |= 48;
        } else if ((i & 112) == 0) {
            i4 |= startRestartGroup.changed(modifier) ? 32 : 16;
            if ((i & 896) == 0) {
                if ((i3 & 4) == 0 && startRestartGroup.changed(shape)) {
                    i14 = 256;
                    i4 |= i14;
                }
                i14 = 128;
                i4 |= i14;
            }
            if ((i & 7168) == 0) {
                i4 |= ((i3 & 8) == 0 && startRestartGroup.changed(j)) ? 2048 : 1024;
            }
            if ((i & 57344) == 0) {
                i4 |= ((i3 & 16) == 0 && startRestartGroup.changed(j2)) ? 16384 : 8192;
            }
            i5 = i3 & 32;
            if (i5 == 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                borderStroke2 = borderStroke;
            } else {
                borderStroke2 = borderStroke;
                if ((i & Opcodes.ASM7) == 0) {
                    i4 |= startRestartGroup.changed(borderStroke2) ? 131072 : 65536;
                }
            }
            i6 = i3 & 64;
            if (i6 == 0) {
                i4 |= 1572864;
                f2 = f;
            } else {
                f2 = f;
                if ((i & 3670016) == 0) {
                    i4 |= startRestartGroup.changed(f2) ? 1048576 : 524288;
                }
            }
            i7 = i3 & 128;
            if (i7 == 0) {
                i4 |= 12582912;
            } else if ((29360128 & i) == 0) {
                i4 |= startRestartGroup.changed(mutableInteractionSource) ? 8388608 : 4194304;
                if ((i & 234881024) == 0) {
                    if ((i3 & 256) == 0 && startRestartGroup.changed(indication)) {
                        i13 = AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL;
                        i4 |= i13;
                    }
                    i13 = 33554432;
                    i4 |= i13;
                }
                i8 = i3 & 512;
                if (i8 != 0) {
                    i4 |= LZMA2Options.DICT_SIZE_MAX;
                } else if ((i & 1879048192) == 0) {
                    i4 |= startRestartGroup.changed(z) ? 536870912 : 268435456;
                }
                i9 = i3 & 1024;
                if (i9 != 0) {
                    i10 = i2 | 6;
                } else if ((i2 & 14) == 0) {
                    i10 = i2 | (startRestartGroup.changed(str) ? 4 : 2);
                } else {
                    i10 = i2;
                }
                i11 = i3 & 2048;
                if (i11 != 0) {
                    i10 |= 48;
                } else if ((i2 & 112) == 0) {
                    i10 |= startRestartGroup.changed(role) ? 32 : 16;
                }
                i12 = i10;
                if ((i3 & 4096) != 0) {
                    i12 |= 384;
                } else if ((i2 & 896) == 0) {
                    i12 |= startRestartGroup.changed(content) ? 256 : 128;
                }
                if (((1533916891 & i4) ^ 306783378) == 0 || ((i12 & 731) ^ Opcodes.I2C) != 0 || !startRestartGroup.getSkipping()) {
                    startRestartGroup.startDefaults();
                    if ((i & 1) != 0 || startRestartGroup.getDefaultsInvalid()) {
                        Modifier modifier4 = i15 != 0 ? Modifier.INSTANCE : modifier;
                        if ((i3 & 4) != 0) {
                            cornerBasedShape = MaterialTheme.INSTANCE.getShapes(startRestartGroup, 6).getMedium();
                            i4 &= -897;
                        } else {
                            cornerBasedShape = shape;
                        }
                        Shape shape4 = cornerBasedShape;
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                            j3 = MaterialTheme.INSTANCE.getColors(startRestartGroup, 6).m821getSurface0d7_KjU();
                        } else {
                            j3 = j;
                        }
                        if ((i3 & 16) != 0) {
                            j4 = ColorsKt.m835contentColorForek8zF_U(j3, startRestartGroup, (i4 >> 9) & 14);
                            i4 &= -57345;
                        } else {
                            j4 = j2;
                        }
                        BorderStroke borderStroke4 = i5 != 0 ? null : borderStroke;
                        if (i6 != 0) {
                            f2 = Dp.m3412constructorimpl(1);
                        }
                        if (i7 != 0) {
                            startRestartGroup.startReplaceableGroup(-3687241);
                            ComposerKt.sourceInformation(startRestartGroup, "C(remember):Composables.kt#9igjgp");
                            Object rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            startRestartGroup.endReplaceableGroup();
                            mutableInteractionSource2 = (MutableInteractionSource) rememberedValue;
                        } else {
                            mutableInteractionSource2 = mutableInteractionSource;
                        }
                        if ((i3 & 256) != 0) {
                            ProvidableCompositionLocal<Indication> localIndication = IndicationKt.getLocalIndication();
                            mutableInteractionSource3 = mutableInteractionSource2;
                            j5 = j3;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 103361330, "C:CompositionLocal.kt#9igjgp");
                            Object consume = startRestartGroup.consume(localIndication);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            indication2 = (Indication) consume;
                            i4 &= -234881025;
                        } else {
                            mutableInteractionSource3 = mutableInteractionSource2;
                            j5 = j3;
                            indication2 = indication;
                        }
                        boolean z4 = i8 != 0 ? true : z;
                        String str4 = i9 != 0 ? null : str;
                        shape2 = shape4;
                        mutableInteractionSource4 = mutableInteractionSource3;
                        if (i11 != 0) {
                            indication3 = indication2;
                            z2 = z4;
                            str2 = str4;
                            f3 = f2;
                            borderStroke3 = borderStroke4;
                            j6 = j4;
                            role2 = null;
                        } else {
                            role2 = role;
                            indication3 = indication2;
                            z2 = z4;
                            str2 = str4;
                            f3 = f2;
                            borderStroke3 = borderStroke4;
                            j6 = j4;
                        }
                        j7 = j5;
                        modifier2 = modifier4;
                    } else {
                        startRestartGroup.skipToGroupEnd();
                        if ((i3 & 4) != 0) {
                            i4 &= -897;
                        }
                        if ((i3 & 8) != 0) {
                            i4 &= -7169;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        if ((i3 & 256) != 0) {
                            i4 &= -234881025;
                        }
                        modifier2 = modifier;
                        shape2 = shape;
                        j7 = j;
                        j6 = j2;
                        mutableInteractionSource4 = mutableInteractionSource;
                        indication3 = indication;
                        z2 = z;
                        str2 = str;
                        role2 = role;
                        borderStroke3 = borderStroke2;
                        f3 = f2;
                    }
                    startRestartGroup.endDefaults();
                    composer2 = startRestartGroup;
                    SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape2, j7, j6, borderStroke3, f3, mutableInteractionSource4, indication3, z2, str2, role2, content, composer2, i4 & 2147483646, i12 & UcsErrorCode.KEYSTORE_ERROR, 0);
                    modifier3 = modifier2;
                    shape3 = shape2;
                    j8 = j7;
                    j9 = j6;
                    borderStroke2 = borderStroke3;
                    f2 = f3;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    indication4 = indication3;
                    z3 = z2;
                    str3 = str2;
                    role3 = role2;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    modifier3 = modifier;
                    shape3 = shape;
                    j8 = j;
                    j9 = j2;
                    indication4 = indication;
                    z3 = z;
                    str3 = str;
                    role3 = role;
                    composer2 = startRestartGroup;
                    mutableInteractionSource5 = mutableInteractionSource;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                    return;
                }
                endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.CardKt$Card$3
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

                    public final void invoke(Composer composer3, int i16) {
                        CardKt.m791Card9VG74zQ(onClick, modifier3, shape3, j8, j9, borderStroke2, f2, mutableInteractionSource5, indication4, z3, str3, role3, content, composer3, i | 1, i2, i3);
                    }
                });
                return;
            }
            if ((i & 234881024) == 0) {
            }
            i8 = i3 & 512;
            if (i8 != 0) {
            }
            i9 = i3 & 1024;
            if (i9 != 0) {
            }
            i11 = i3 & 2048;
            if (i11 != 0) {
            }
            i12 = i10;
            if ((i3 & 4096) != 0) {
            }
            if (((1533916891 & i4) ^ 306783378) == 0) {
            }
            startRestartGroup.startDefaults();
            if ((i & 1) != 0) {
            }
            Modifier modifier42 = i15 != 0 ? Modifier.INSTANCE : modifier;
            if ((i3 & 4) != 0) {
            }
            Shape shape42 = cornerBasedShape;
            if ((i3 & 8) != 0) {
            }
            if ((i3 & 16) != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if ((i3 & 256) != 0) {
            }
            if (i8 != 0) {
            }
            if (i9 != 0) {
            }
            shape2 = shape42;
            mutableInteractionSource4 = mutableInteractionSource3;
            if (i11 != 0) {
            }
            j7 = j5;
            modifier2 = modifier42;
            startRestartGroup.endDefaults();
            composer2 = startRestartGroup;
            SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape2, j7, j6, borderStroke3, f3, mutableInteractionSource4, indication3, z2, str2, role2, content, composer2, i4 & 2147483646, i12 & UcsErrorCode.KEYSTORE_ERROR, 0);
            modifier3 = modifier2;
            shape3 = shape2;
            j8 = j7;
            j9 = j6;
            borderStroke2 = borderStroke3;
            f2 = f3;
            mutableInteractionSource5 = mutableInteractionSource4;
            indication4 = indication3;
            z3 = z2;
            str3 = str2;
            role3 = role2;
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i & 896) == 0) {
        }
        if ((i & 7168) == 0) {
        }
        if ((i & 57344) == 0) {
        }
        i5 = i3 & 32;
        if (i5 == 0) {
        }
        i6 = i3 & 64;
        if (i6 == 0) {
        }
        i7 = i3 & 128;
        if (i7 == 0) {
        }
        if ((i & 234881024) == 0) {
        }
        i8 = i3 & 512;
        if (i8 != 0) {
        }
        i9 = i3 & 1024;
        if (i9 != 0) {
        }
        i11 = i3 & 2048;
        if (i11 != 0) {
        }
        i12 = i10;
        if ((i3 & 4096) != 0) {
        }
        if (((1533916891 & i4) ^ 306783378) == 0) {
        }
        startRestartGroup.startDefaults();
        if ((i & 1) != 0) {
        }
        Modifier modifier422 = i15 != 0 ? Modifier.INSTANCE : modifier;
        if ((i3 & 4) != 0) {
        }
        Shape shape422 = cornerBasedShape;
        if ((i3 & 8) != 0) {
        }
        if ((i3 & 16) != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (i7 != 0) {
        }
        if ((i3 & 256) != 0) {
        }
        if (i8 != 0) {
        }
        if (i9 != 0) {
        }
        shape2 = shape422;
        mutableInteractionSource4 = mutableInteractionSource3;
        if (i11 != 0) {
        }
        j7 = j5;
        modifier2 = modifier422;
        startRestartGroup.endDefaults();
        composer2 = startRestartGroup;
        SurfaceKt.m1017Surface9VG74zQ(onClick, modifier2, shape2, j7, j6, borderStroke3, f3, mutableInteractionSource4, indication3, z2, str2, role2, content, composer2, i4 & 2147483646, i12 & UcsErrorCode.KEYSTORE_ERROR, 0);
        modifier3 = modifier2;
        shape3 = shape2;
        j8 = j7;
        j9 = j6;
        borderStroke2 = borderStroke3;
        f2 = f3;
        mutableInteractionSource5 = mutableInteractionSource4;
        indication4 = indication3;
        z3 = z2;
        str3 = str2;
        role3 = role2;
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }
}
