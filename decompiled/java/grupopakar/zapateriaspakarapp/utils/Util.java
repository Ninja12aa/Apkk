package com.grupopakar.zapateriaspakarapp.utils;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.autofill.HintConstants;
import androidx.camera.video.AudioStats;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import androidx.navigation.compose.NavHostControllerKt;
import com.google.android.gms.actions.SearchIntents;
import com.grupopakar.zapateriaspakarapp.dto.InvoiceDTO;
import com.grupopakar.zapateriaspakarapp.dto.JwtHeader;
import com.grupopakar.zapateriaspakarapp.dto.JwtPayload;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
import com.grupopakar.zapateriaspakarapp.dto.StoreDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserAddressDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserGeneralDTO;
import com.grupopakar.zapateriaspakarapp.dto.UserRegistrationDTO;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import com.grupopakar.zapateriaspakarapp.enums.TypeError;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.HttpStatusCode;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.util.Base64Kt;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import korlibs.crypto.HMAC;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.uuid.Uuid;
import kotlinx.datetime.Clock;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.InstantJvmKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* compiled from: Util.kt */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0010\u001a\u00020\r*\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\rJ\u0012\u0010\u0013\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J+\u0010\u0017\u001a\u00020\u0014*\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0002J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\rJ(\u0010&\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011H\u0002J\f\u0010,\u001a\u00020\u0011*\u00020\u0011H\u0002J*\u0010-\u001a\b\u0012\u0004\u0012\u00020/0.2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.2\u0006\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0011J\u0006\u00103\u001a\u00020\rJ\u0010\u00103\u001a\u00020\r2\b\b\u0002\u00104\u001a\u00020\u0007J\u001a\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020\u00072\b\b\u0002\u00108\u001a\u000209J\u001a\u0010:\u001a\u00020;2\b\b\u0002\u00107\u001a\u00020\u00072\b\b\u0002\u0010<\u001a\u000209J\n\u0010=\u001a\u00020\r*\u00020\rJ\u000e\u0010>\u001a\u00020\r2\u0006\u0010?\u001a\u00020\u0007J\f\u0010@\u001a\u00020\r*\u00020\rH\u0002J\u000e\u0010A\u001a\u0002092\u0006\u0010B\u001a\u00020\rJ\u001a\u0010C\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010E\u001a\u00020\rJ\u001a\u0010F\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010G\u001a\u00020HJ\"\u0010I\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u000209J*\u0010M\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010N\u001a\u00020\r2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\rJ\"\u0010Q\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010R\u001a\u00020S2\u0006\u0010P\u001a\u00020\rJ\u001a\u0010T\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\r0D2\u0006\u0010U\u001a\u00020VJ\u000e\u0010W\u001a\u00020\r2\u0006\u0010X\u001a\u00020\rJ\u0017\u0010Y\u001a\u0004\u0018\u00010Z2\u0006\u0010[\u001a\u00020\\H\u0007¢\u0006\u0002\u0010]J\u0016\u0010^\u001a\u00020\u001b2\u0006\u0010_\u001a\u00020`H\u0086@¢\u0006\u0002\u0010aJ\u000e\u0010b\u001a\u00020\r2\u0006\u0010c\u001a\u00020\rJ\u000e\u0010d\u001a\u00020\r2\u0006\u0010e\u001a\u00020\rJ\u0010\u0010f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u0007H\u0002R\u000e\u0010+\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000¨\u0006h²\u0006\f\u0010i\u001a\u0004\u0018\u00010jX\u008a\u0084\u0002"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/Util;", "", "<init>", "()V", "getAnchoScreen", "Landroidx/compose/ui/unit/Dp;", "fraccion", "", "getAnchoScreen-DwT6o7Y", "(ILandroidx/compose/runtime/Composer;II)F", "hexToColor", "Landroidx/compose/ui/graphics/Color;", "hex", "", "hexToColor-vNxB06k", "(Ljava/lang/String;)J", "toPrecio", "", "moneda", "shimmerEffect", "Landroidx/compose/ui/Modifier;", "alpha", "", "onClick", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "catchErrorBody", "Lcom/grupopakar/zapateriaspakarapp/dto/MessageDTO;", "errorMessage", "handleErrorResponse", "", "response", "Lio/ktor/client/statement/HttpResponse;", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateToken", "calculateDistance", "lat1", "lon1", "lat2", "lon2", "PI", "toRadians", "sortByDistance", "", "Lcom/grupopakar/zapateriaspakarapp/dto/StoreDTO;", "stores", "userLat", "userLon", "getDateTime", "daysToAdd", "slideFadeIn", "Landroidx/compose/animation/EnterTransition;", "duration", "fromLeft", "", "slideFadeOut", "Landroidx/compose/animation/ExitTransition;", "toLeft", "formatDate", "getRespuestaChat", "numeroPregunta", "single", "isEmailValid", "email", "validatePassword", "Lkotlin/Pair;", HintConstants.AUTOFILL_HINT_PASSWORD, "validateAddress", "direccion", "Lcom/grupopakar/zapateriaspakarapp/dto/UserAddressDTO;", "validateInvoiceDTO", "invoice", "Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "accepPrivacy", "validateChangePass", "passOld", "passNew", "passConfirm", "validateUserRegistration", "userRegistration", "Lcom/grupopakar/zapateriaspakarapp/dto/UserRegistrationDTO;", "validarCampos", "clienteGenerales", "Lcom/grupopakar/zapateriaspakarapp/dto/UserGeneralDTO;", "formatQuerySearch", SearchIntents.EXTRA_QUERY, "rememberCurrentScreen", "Lcom/grupopakar/zapateriaspakarapp/enums/Screen;", "navController", "Landroidx/navigation/NavHostController;", "(Landroidx/navigation/NavHostController;Landroidx/compose/runtime/Composer;I)Lcom/grupopakar/zapateriaspakarapp/enums/Screen;", "cleanDataStorePurchase", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "(Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createJwt", "user", "sanitizeInputText", "input", "mapStyledCodePointToAscii", "codePoint", "composeApp_release", "currentEntry", "Landroidx/navigation/NavBackStackEntry;"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Util {
    public static final int $stable = 0;
    public static final Util INSTANCE = new Util();
    private static final double PI = 3.1416d;

    private final int mapStyledCodePointToAscii(int codePoint) {
        int i;
        if (119808 <= codePoint && codePoint < 119834) {
            i = 119743;
        } else if (119860 <= codePoint && codePoint < 119886) {
            i = 119795;
        } else if (119912 <= codePoint && codePoint < 119938) {
            i = 119847;
        } else if (119964 <= codePoint && codePoint < 119990) {
            i = 119899;
        } else if (120016 <= codePoint && codePoint < 120042) {
            i = 119951;
        } else if (120068 <= codePoint && codePoint < 120094) {
            i = 120003;
        } else if (120120 <= codePoint && codePoint < 120146) {
            i = 120055;
        } else if (120172 <= codePoint && codePoint < 120198) {
            i = 120107;
        } else if (120224 <= codePoint && codePoint < 120250) {
            i = 120159;
        } else if (120276 <= codePoint && codePoint < 120302) {
            i = 120211;
        } else if (120328 <= codePoint && codePoint < 120354) {
            i = 120263;
        } else if (120380 <= codePoint && codePoint < 120406) {
            i = 120315;
        } else if (120432 <= codePoint && codePoint < 120458) {
            i = 120367;
        } else if (119834 <= codePoint && codePoint < 119860) {
            i = 119737;
        } else if (119886 <= codePoint && codePoint < 119912) {
            i = 119789;
        } else if (119938 <= codePoint && codePoint < 119964) {
            i = 119841;
        } else if (119990 <= codePoint && codePoint < 120016) {
            i = 119893;
        } else if (120042 <= codePoint && codePoint < 120068) {
            i = 119945;
        } else if (120094 <= codePoint && codePoint < 120120) {
            i = 119997;
        } else if (120146 <= codePoint && codePoint < 120172) {
            i = 120049;
        } else if (120198 <= codePoint && codePoint < 120224) {
            i = 120101;
        } else if (120250 <= codePoint && codePoint < 120276) {
            i = 120153;
        } else if (120302 <= codePoint && codePoint < 120328) {
            i = 120205;
        } else if (120354 <= codePoint && codePoint < 120380) {
            i = 120257;
        } else if (120406 <= codePoint && codePoint < 120432) {
            i = 120309;
        } else if (120458 <= codePoint && codePoint < 120484) {
            i = 120361;
        } else if (120782 <= codePoint && codePoint < 120792) {
            i = 120734;
        } else if (120792 <= codePoint && codePoint < 120802) {
            i = 120744;
        } else if (120802 <= codePoint && codePoint < 120812) {
            i = 120754;
        } else if (120812 <= codePoint && codePoint < 120822) {
            i = 120764;
        } else if (120822 <= codePoint && codePoint < 120832) {
            i = 120774;
        } else {
            if (9398 <= codePoint && codePoint < 9424) {
                return codePoint - 9333;
            }
            if (9424 <= codePoint && codePoint < 9450) {
                return codePoint - 9327;
            }
            if (9312 <= codePoint && codePoint < 9321) {
                return codePoint - 9263;
            }
            if (65281 > codePoint || codePoint >= 65375) {
                if (codePoint != 8450) {
                    if (codePoint == 8461) {
                        return 72;
                    }
                    if (codePoint == 8469) {
                        return 78;
                    }
                    int i2 = 80;
                    if (codePoint != 8464) {
                        if (codePoint == 8465) {
                            return 73;
                        }
                        if (codePoint == 8466) {
                            return 76;
                        }
                        if (codePoint == 8467) {
                            return AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR;
                        }
                        if (codePoint != 8472 && codePoint != 8473) {
                            if (codePoint == 8474) {
                                return 81;
                            }
                            i2 = 82;
                            if (codePoint != 8475 && codePoint != 8476 && codePoint != 8477) {
                                if (codePoint == 8484 || codePoint == 8488) {
                                    return 90;
                                }
                                if (codePoint == 8492) {
                                    return 66;
                                }
                                if (codePoint != 8493) {
                                    if (codePoint == 8496) {
                                        return 69;
                                    }
                                    if (codePoint == 8497) {
                                        return 70;
                                    }
                                    if (codePoint == 8499) {
                                        return 77;
                                    }
                                    if (codePoint == 8500) {
                                        return 111;
                                    }
                                    return codePoint;
                                }
                            }
                        }
                    }
                    return i2;
                }
                return 67;
            }
            i = 65248;
        }
        return codePoint - i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int slideFadeIn$lambda$9(boolean z, int i) {
        return z ? -i : i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int slideFadeOut$lambda$10(boolean z, int i) {
        return z ? -i : i;
    }

    private final double toRadians(double d) {
        return d * 0.017453333333333335d;
    }

    private Util() {
    }

    /* renamed from: getAnchoScreen-DwT6o7Y, reason: not valid java name */
    public final float m8590getAnchoScreenDwT6o7Y(int i, Composer composer, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = 1;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(257321888, i2, -1, "com.grupopakar.zapateriaspakarapp.utils.Util.getAnchoScreen (Util.kt:61)");
        }
        ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localDensity);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ProvidableCompositionLocal<WindowInfo> localWindowInfo = CompositionLocalsKt.getLocalWindowInfo();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume2 = composer.consume(localWindowInfo);
        ComposerKt.sourceInformationMarkerEnd(composer);
        float mo692toDpu2uoSUM = ((Density) consume).mo692toDpu2uoSUM(((int) (((WindowInfo) consume2).mo6131getContainerSizeYbymL2g() >> 32)) / i);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mo692toDpu2uoSUM;
    }

    /* renamed from: hexToColor-vNxB06k, reason: not valid java name */
    public final long m8591hexToColorvNxB06k(String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        String removePrefix = StringsKt.removePrefix(hex, (CharSequence) "#");
        if (removePrefix.length() != 6 && removePrefix.length() != 8) {
            throw new IllegalArgumentException(Strings.lb_color_requ.toString());
        }
        long parseLong = Long.parseLong(removePrefix, CharsKt.checkRadix(16));
        if (removePrefix.length() == 6) {
            return ColorKt.Color((int) (4278190080L | parseLong));
        }
        return ColorKt.Color((int) parseLong);
    }

    public static /* synthetic */ String toPrecio$default(Util util, double d, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "$";
        }
        return util.toPrecio(d, str);
    }

    public final String toPrecio(double d, String moneda) {
        Intrinsics.checkNotNullParameter(moneda, "moneda");
        List split$default = StringsKt.split$default((CharSequence) String.valueOf(d), new String[]{"."}, false, 0, 6, (Object) null);
        return moneda + ServerSentEventKt.SPACE + StringsKt.reversed((CharSequence) CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.reversed((CharSequence) split$default.get(0)).toString(), 3), ",", null, null, 0, null, null, 62, null)).toString() + "." + (split$default.size() > 1 ? StringsKt.take(StringsKt.padEnd((String) split$default.get(1), 2, '0'), 2) : "00");
    }

    public final Modifier shimmerEffect(Modifier modifier, final float f) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier shimmerEffect$lambda$2;
                shimmerEffect$lambda$2 = Util.shimmerEffect$lambda$2(f, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return shimmerEffect$lambda$2;
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier shimmerEffect$lambda$2(float f, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(826310798);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(826310798, i, -1, "com.grupopakar.zapateriaspakarapp.utils.Util.shimmerEffect.<anonymous> (Util.kt:93)");
        }
        Modifier background$default = BackgroundKt.background$default(composed, Brush.Companion.m4301linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4340boximpl(Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8378getGray10d7_KjU(), f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4340boximpl(Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8378getGray10d7_KjU(), f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m4340boximpl(Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8378getGray10d7_KjU(), f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(8)), 0.0f, 4, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return background$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier onClick$lambda$4(MutableInteractionSource mutableInteractionSource, Function0 function0, Modifier composed, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composed, "$this$composed");
        composer.startReplaceGroup(1408418976);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1408418976, i, -1, "com.grupopakar.zapateriaspakarapp.utils.Util.onClick.<anonymous> (Util.kt:110)");
        }
        Modifier m585clickableO2vRcR0$default = ClickableKt.m585clickableO2vRcR0$default(composed, mutableInteractionSource, UtilComposeKt.m8387rippleOrFallbackImplementation9IZ8Weo(false, 0.0f, 0L, composer, 0, 7), false, null, null, function0, 28, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return m585clickableO2vRcR0$default;
    }

    private final MessageDTO catchErrorBody(String errorMessage) {
        String str;
        try {
            MatchResult find$default = Regex.find$default(new Regex("\\{.*\\}"), errorMessage == null ? "" : errorMessage, 0, 2, null);
            if (find$default == null || (str = find$default.getValue()) == null) {
                str = "";
            }
            if (str.length() > 0) {
                Json.Companion companion = Json.INSTANCE;
                companion.getSerializersModule();
                return (MessageDTO) companion.decodeFromString(MessageDTO.INSTANCE.serializer(), str);
            }
            if (errorMessage != null) {
                return new MessageDTO(errorMessage);
            }
            return new MessageDTO("");
        } catch (Exception unused) {
            return new MessageDTO("");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c1, code lost:
    
        if (r4 != null) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleErrorResponse(HttpResponse httpResponse, Continuation<?> continuation) {
        Util$handleErrorResponse$1 util$handleErrorResponse$1;
        Object obj;
        int i;
        MessageDTO catchErrorBody;
        HttpStatusCode status;
        TypeError typeError;
        String descripcion;
        String mensaje;
        if (continuation instanceof Util$handleErrorResponse$1) {
            util$handleErrorResponse$1 = (Util$handleErrorResponse$1) continuation;
            if ((util$handleErrorResponse$1.label & Integer.MIN_VALUE) != 0) {
                util$handleErrorResponse$1.label -= Integer.MIN_VALUE;
                obj = util$handleErrorResponse$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = util$handleErrorResponse$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    util$handleErrorResponse$1.L$0 = httpResponse;
                    util$handleErrorResponse$1.label = 1;
                    obj = HttpResponseKt.bodyAsText$default(httpResponse, null, util$handleErrorResponse$1, 1, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    httpResponse = (HttpResponse) util$handleErrorResponse$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (StringsKt.isBlank((String) obj)) {
                    obj = null;
                }
                String str = (String) obj;
                catchErrorBody = str == null ? INSTANCE.catchErrorBody(str) : null;
                status = httpResponse.getStatus();
                if (!Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getBadRequest())) {
                    typeError = TypeError.PETICION_ERROR;
                } else if (Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getUnauthorized())) {
                    typeError = TypeError.NO_AUTORIZADO;
                } else if (Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getNotFound())) {
                    typeError = TypeError.NO_ENCONTRADO;
                } else if (Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getNotAcceptable())) {
                    typeError = TypeError.NO_ACEPTABLE;
                } else {
                    typeError = Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getServiceUnavailable()) ? TypeError.NO_DISPONIBLE : TypeError.DESCONOCIDO;
                }
                if (catchErrorBody != null && (mensaje = catchErrorBody.getMensaje()) != null) {
                    descripcion = StringsKt.isBlank(mensaje) ? null : mensaje;
                }
                descripcion = typeError.getDescripcion();
                throw new Exception(descripcion);
            }
        }
        util$handleErrorResponse$1 = new Util$handleErrorResponse$1(this, continuation);
        obj = util$handleErrorResponse$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = util$handleErrorResponse$1.label;
        if (i != 0) {
        }
        if (StringsKt.isBlank((String) obj)) {
        }
        String str2 = (String) obj;
        if (str2 == null) {
        }
        status = httpResponse.getStatus();
        if (!Intrinsics.areEqual(status, HttpStatusCode.INSTANCE.getBadRequest())) {
        }
        if (catchErrorBody != null) {
            if (StringsKt.isBlank(mensaje)) {
            }
        }
        descripcion = typeError.getDescripcion();
        throw new Exception(descripcion);
    }

    public final String generateToken() {
        return Uuid.INSTANCE.random().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double radians = toRadians(lat2 - lat1);
        double radians2 = toRadians(lon2 - lon1);
        double d = 2;
        double pow = Math.pow(Math.sin(radians / d), d) + (Math.cos(toRadians(lat1)) * Math.cos(toRadians(lat2)) * Math.pow(Math.sin(radians2 / d), d));
        return d * Math.atan2(Math.sqrt(pow), Math.sqrt(1 - pow)) * 6371.0d;
    }

    public final List<StoreDTO> sortByDistance(List<StoreDTO> stores, final double userLat, final double userLon) {
        Intrinsics.checkNotNullParameter(stores, "stores");
        return CollectionsKt.sortedWith(stores, new Comparator() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$sortByDistance$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                double calculateDistance;
                double calculateDistance2;
                StoreDTO storeDTO = (StoreDTO) t;
                calculateDistance = Util.INSTANCE.calculateDistance(userLat, userLon, storeDTO.getLatitud(), storeDTO.getLongitud());
                Double valueOf = Double.valueOf(calculateDistance);
                StoreDTO storeDTO2 = (StoreDTO) t2;
                calculateDistance2 = Util.INSTANCE.calculateDistance(userLat, userLon, storeDTO2.getLatitud(), storeDTO2.getLongitud());
                return ComparisonsKt.compareValues(valueOf, Double.valueOf(calculateDistance2));
            }
        });
    }

    public final String getDateTime() {
        LocalDateTime localDateTime = TimeZoneKt.toLocalDateTime(Clock.System.INSTANCE.now(), TimeZone.INSTANCE.of("America/Mexico_City"));
        return localDateTime.getYear() + "-" + single(String.valueOf(localDateTime.getMonthNumber())) + "-" + single(String.valueOf(localDateTime.getDayOfMonth())) + ServerSentEventKt.SPACE + localDateTime.getHour() + ServerSentEventKt.COLON + localDateTime.getMinute() + ServerSentEventKt.COLON + localDateTime.getSecond() + "." + (localDateTime.getNanosecond() / 1000000);
    }

    public static /* synthetic */ String getDateTime$default(Util util, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return util.getDateTime(i);
    }

    public final String getDateTime(int daysToAdd) {
        LocalDateTime localDateTime = TimeZoneKt.toLocalDateTime(InstantJvmKt.plus(Clock.System.INSTANCE.now(), daysToAdd, (DateTimeUnit) DateTimeUnit.INSTANCE.getDAY(), (TimeZone) TimeZone.INSTANCE.getUTC()), TimeZone.INSTANCE.of("America/Mexico_City"));
        return localDateTime.getDayOfMonth() + "/" + single(String.valueOf(localDateTime.getMonthNumber())) + "/" + single(String.valueOf(localDateTime.getYear())) + ServerSentEventKt.SPACE;
    }

    public static /* synthetic */ EnterTransition slideFadeIn$default(Util util, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 300;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return util.slideFadeIn(i, z);
    }

    public final EnterTransition slideFadeIn(int duration, final boolean fromLeft) {
        return EnterExitTransitionKt.slideInHorizontally(AnimationSpecKt.tween$default(duration, 0, null, 6, null), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int slideFadeIn$lambda$9;
                slideFadeIn$lambda$9 = Util.slideFadeIn$lambda$9(fromLeft, ((Integer) obj).intValue());
                return Integer.valueOf(slideFadeIn$lambda$9);
            }
        }).plus(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(duration, 0, null, 6, null), 0.0f, 2, null));
    }

    public static /* synthetic */ ExitTransition slideFadeOut$default(Util util, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 300;
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return util.slideFadeOut(i, z);
    }

    public final ExitTransition slideFadeOut(int duration, final boolean toLeft) {
        return EnterExitTransitionKt.slideOutHorizontally(AnimationSpecKt.tween$default(duration, 0, null, 6, null), new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int slideFadeOut$lambda$10;
                slideFadeOut$lambda$10 = Util.slideFadeOut$lambda$10(toLeft, ((Integer) obj).intValue());
                return Integer.valueOf(slideFadeOut$lambda$10);
            }
        }).plus(EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(duration, 0, null, 6, null), 0.0f, 2, null));
    }

    public final String formatDate(String str) {
        String str2;
        Integer intOrNull;
        Pair pair;
        Intrinsics.checkNotNullParameter(str, "<this>");
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{ServerSentEventKt.SPACE}, false, 2, 2, (Object) null);
        String str3 = (String) CollectionsKt.getOrNull(split$default, 0);
        if (str3 == null || (str2 = (String) CollectionsKt.getOrNull(split$default, 1)) == null) {
            return "";
        }
        List split$default2 = StringsKt.split$default((CharSequence) str3, new String[]{"-"}, false, 0, 6, (Object) null);
        if (split$default2.size() != 3) {
            return "";
        }
        String str4 = (String) split$default2.get(0);
        String str5 = (String) split$default2.get(1);
        String str6 = (String) split$default2.get(2);
        List split$default3 = StringsKt.split$default((CharSequence) str2, new String[]{ServerSentEventKt.COLON}, false, 0, 6, (Object) null);
        if (split$default3.size() < 2 || (intOrNull = StringsKt.toIntOrNull((String) split$default3.get(0))) == null) {
            return "";
        }
        int intValue = intOrNull.intValue();
        String str7 = (String) split$default3.get(1);
        if (intValue == 0) {
            pair = TuplesKt.to(12, "AM");
        } else {
            pair = (1 > intValue || intValue >= 12) ? intValue == 12 ? TuplesKt.to(12, "PM") : TuplesKt.to(Integer.valueOf(intValue - 12), "PM") : TuplesKt.to(Integer.valueOf(intValue), "AM");
        }
        return str6 + "/" + str5 + "/" + str4 + ServerSentEventKt.SPACE + StringsKt.padStart(String.valueOf(((Number) pair.component1()).intValue()), 2, '0') + ServerSentEventKt.COLON + str7 + ServerSentEventKt.SPACE + ((String) pair.component2());
    }

    public final String getRespuestaChat(int numeroPregunta) {
        switch (numeroPregunta) {
            case 1:
                return Strings.response_1;
            case 2:
                return Strings.response_2;
            case 3:
                return Strings.response_3;
            case 4:
                return Strings.response_4;
            case 5:
                return Strings.response_5;
            case 6:
                return Strings.response_6;
            case 7:
                return Strings.response_7;
            case 8:
                return Strings.response_8;
            case 9:
                return Strings.response_9;
            default:
                return Strings.response_10;
        }
    }

    private final String single(String str) {
        return str.length() < 2 ? "0" + str : str;
    }

    public final boolean isEmailValid(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        return new Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$").matches(email);
    }

    public final Pair<Boolean, String> validatePassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        String str = password;
        if (StringsKt.isBlank(str)) {
            return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_VACIO);
        }
        if (password.length() < 8) {
            return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_CORTO);
        }
        for (int i = 0; i < str.length(); i++) {
            if (Character.isUpperCase(str.charAt(i))) {
                for (int i2 = 0; i2 < str.length(); i2++) {
                    if (Character.isLowerCase(str.charAt(i2))) {
                        for (int i3 = 0; i3 < str.length(); i3++) {
                            if (Character.isDigit(str.charAt(i3))) {
                                return TuplesKt.to(true, "");
                            }
                        }
                        return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_NUMERO);
                    }
                }
                return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_MINUSCULA);
            }
        }
        return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_MAYUSCULA);
    }

    public final Pair<Boolean, String> validateAddress(UserAddressDTO direccion) {
        Intrinsics.checkNotNullParameter(direccion, "direccion");
        if (StringsKt.isBlank(direccion.getNombreCompleto())) {
            return TuplesKt.to(false, Strings.mensaje_nombre);
        }
        if (!StringsKt.isBlank(direccion.getTelefono()) && direccion.getTelefono().length() == 10) {
            String telefono = direccion.getTelefono();
            for (int i = 0; i < telefono.length(); i++) {
                if (!Character.isDigit(telefono.charAt(i))) {
                    return TuplesKt.to(false, Strings.mensaje_telefono_promo);
                }
            }
            if (StringsKt.isBlank(direccion.getCodigoPostal())) {
                return TuplesKt.to(false, Strings.mensaje_cp);
            }
            if (direccion.getCodigoPostal().length() != 5) {
                return TuplesKt.to(false, Strings.mensaje_cp_invalido);
            }
            if (StringsKt.isBlank(direccion.getColonia())) {
                return TuplesKt.to(false, Strings.mensaje_colonia);
            }
            if (StringsKt.isBlank(direccion.getEstado())) {
                return TuplesKt.to(false, Strings.mensaje_estado);
            }
            if (StringsKt.isBlank(direccion.getCalle())) {
                return TuplesKt.to(false, Strings.mensaje_calle);
            }
            if (StringsKt.isBlank(direccion.getReferencia())) {
                return TuplesKt.to(false, Strings.mensaje_referencia);
            }
            if (StringsKt.isBlank(direccion.getEntreCalles())) {
                return TuplesKt.to(false, Strings.mensaje_entrecalles);
            }
            if (StringsKt.isBlank(direccion.getAlias())) {
                return TuplesKt.to(false, Strings.mensaje_alias);
            }
            if (StringsKt.isBlank(direccion.getNumExt())) {
                return TuplesKt.to(false, Strings.mensaje_num_exterior);
            }
            if (!direccion.getSn() && StringsKt.isBlank(direccion.getNumInt())) {
                return TuplesKt.to(false, Strings.mensaje_numeros);
            }
            if (!direccion.getCasa() && !direccion.getTrabajo() && !direccion.getOtro()) {
                return TuplesKt.to(false, Strings.mensaje_tipo_domicilio);
            }
            return TuplesKt.to(true, "");
        }
        return TuplesKt.to(false, Strings.mensaje_telefono_promo);
    }

    public final Pair<Boolean, String> validateInvoiceDTO(InvoiceDTO invoice, boolean accepPrivacy) {
        Intrinsics.checkNotNullParameter(invoice, "invoice");
        if (StringsKt.isBlank(invoice.getRazonSocial())) {
            return TuplesKt.to(false, Strings.mensaje_razon_social);
        }
        if (StringsKt.isBlank(invoice.getRfc())) {
            return TuplesKt.to(false, Strings.mensaje_rfc);
        }
        if (StringsKt.isBlank(invoice.getUsoCFDI())) {
            return TuplesKt.to(false, Strings.mensaje_cfdi);
        }
        if (StringsKt.isBlank(invoice.getRegimenFsical())) {
            return TuplesKt.to(false, Strings.mensaje_regimen_fiscal);
        }
        if (StringsKt.isBlank(invoice.getCorreo())) {
            return TuplesKt.to(false, Strings.mensaje_correo);
        }
        if (StringsKt.isBlank(invoice.getTelefono())) {
            return TuplesKt.to(false, Strings.mensaje_telefono);
        }
        if (StringsKt.isBlank(invoice.getNumeroPedido())) {
            return TuplesKt.to(false, Strings.mensaje_numero_pedido);
        }
        if (StringsKt.isBlank(invoice.getBase64())) {
            return TuplesKt.to(false, Strings.mensaje_base64);
        }
        if (StringsKt.isBlank(invoice.getCalle())) {
            return TuplesKt.to(false, Strings.mensaje_calle);
        }
        if (StringsKt.isBlank(invoice.getNumCalle())) {
            return TuplesKt.to(false, Strings.mensaje_num_calle);
        }
        if (StringsKt.isBlank(invoice.getCp())) {
            return TuplesKt.to(false, Strings.mensaje_cp);
        }
        if (StringsKt.isBlank(invoice.getColonia())) {
            return TuplesKt.to(false, Strings.mensaje_colonia);
        }
        if (StringsKt.isBlank(invoice.getCiudad())) {
            return TuplesKt.to(false, Strings.mensaje_ciudad);
        }
        if (StringsKt.isBlank(invoice.getEstado())) {
            return TuplesKt.to(false, Strings.mensaje_estado);
        }
        if (!accepPrivacy) {
            return TuplesKt.to(false, Strings.mensaje_politicas_acepta);
        }
        return TuplesKt.to(true, "");
    }

    public final Pair<Boolean, String> validateChangePass(String passOld, String passNew, String passConfirm) {
        Intrinsics.checkNotNullParameter(passOld, "passOld");
        Intrinsics.checkNotNullParameter(passNew, "passNew");
        Intrinsics.checkNotNullParameter(passConfirm, "passConfirm");
        Pair<Boolean, String> validatePassword = validatePassword(passNew);
        boolean booleanValue = validatePassword.component1().booleanValue();
        String component2 = validatePassword.component2();
        if (StringsKt.isBlank(passOld)) {
            return TuplesKt.to(false, Strings.mensaje_pass_vacia);
        }
        if (StringsKt.isBlank(passNew)) {
            return TuplesKt.to(false, Strings.mensaje_pass_nueva_vacia);
        }
        if (StringsKt.isBlank(passConfirm)) {
            return TuplesKt.to(false, Strings.mensaje_pass_confirma_vacia);
        }
        if (booleanValue) {
            return !Intrinsics.areEqual(passNew, passConfirm) ? TuplesKt.to(false, Strings.mensaje_password_no_coincide) : TuplesKt.to(true, "");
        }
        return TuplesKt.to(false, component2);
    }

    public final Pair<Boolean, String> validateUserRegistration(UserRegistrationDTO userRegistration, String passConfirm) {
        Intrinsics.checkNotNullParameter(userRegistration, "userRegistration");
        Intrinsics.checkNotNullParameter(passConfirm, "passConfirm");
        Pair<Boolean, String> validatePassword = validatePassword(userRegistration.getPassword());
        boolean booleanValue = validatePassword.component1().booleanValue();
        String component2 = validatePassword.component2();
        if (StringsKt.isBlank(userRegistration.getNombre())) {
            return TuplesKt.to(false, Strings.mensaje_nombre_vacio);
        }
        if (StringsKt.isBlank(userRegistration.getApellido())) {
            return TuplesKt.to(false, Strings.mensaje_apellido_vacio);
        }
        if (StringsKt.isBlank(userRegistration.getCorreo())) {
            return TuplesKt.to(false, Strings.mensaje_correo_vacio_info);
        }
        if (!isEmailValid(StringsKt.trim((CharSequence) userRegistration.getCorreo()).toString())) {
            return TuplesKt.to(false, Strings.mensaje_correo_invalido);
        }
        if (!StringsKt.isBlank(userRegistration.getTelefono()) && userRegistration.getTelefono().length() == 10) {
            String telefono = userRegistration.getTelefono();
            for (int i = 0; i < telefono.length(); i++) {
                if (!Character.isDigit(telefono.charAt(i))) {
                    return TuplesKt.to(false, Strings.mensaje_telefono_promo);
                }
            }
            if (!StringsKt.isBlank(userRegistration.getFechaNacimiento()) && !Intrinsics.areEqual(userRegistration.getFechaNacimiento(), "aaaa-mm-dd")) {
                if (StringsKt.isBlank(userRegistration.getPassword())) {
                    return TuplesKt.to(false, Strings.MENSAJE_PASSWORD_VACIO);
                }
                if (booleanValue) {
                    return StringsKt.isBlank(passConfirm) ? TuplesKt.to(false, Strings.mensaje_pass_confirma_vacia) : !Intrinsics.areEqual(userRegistration.getPassword(), passConfirm) ? TuplesKt.to(false, Strings.mensaje_password_no_coincide) : TuplesKt.to(true, "");
                }
                return TuplesKt.to(false, component2);
            }
            return TuplesKt.to(false, Strings.mensaje_fecha_nac_vacia);
        }
        return TuplesKt.to(false, Strings.mensaje_telefono_promo);
    }

    public final Pair<Boolean, String> validarCampos(UserGeneralDTO clienteGenerales) {
        Intrinsics.checkNotNullParameter(clienteGenerales, "clienteGenerales");
        if (StringsKt.isBlank(clienteGenerales.getNombre())) {
            return TuplesKt.to(false, Strings.mensaje_nombre_vacio);
        }
        if (StringsKt.isBlank(clienteGenerales.getApellido())) {
            return TuplesKt.to(false, Strings.mensaje_apellido_vacio);
        }
        if (StringsKt.isBlank(clienteGenerales.getGenero())) {
            return TuplesKt.to(false, Strings.mensaje_select_genero);
        }
        if (StringsKt.isBlank(clienteGenerales.getFechaNacimiento())) {
            return TuplesKt.to(false, Strings.mensaje_fecha_nac_vacia);
        }
        if (clienteGenerales.getFechaNacimiento().length() < 8) {
            return TuplesKt.to(false, Strings.mensaje_fecha_invalida);
        }
        if (!StringsKt.isBlank(clienteGenerales.getTelefonoPrincipal()) && clienteGenerales.getTelefonoPrincipal().length() == 10) {
            String telefonoPrincipal = clienteGenerales.getTelefonoPrincipal();
            for (int i = 0; i < telefonoPrincipal.length(); i++) {
                if (!Character.isDigit(telefonoPrincipal.charAt(i))) {
                    return TuplesKt.to(false, Strings.mensaje_telefono_promo);
                }
            }
            String codigoPostal = clienteGenerales.getCodigoPostal();
            if (codigoPostal == null || codigoPostal.length() == 0) {
                return TuplesKt.to(false, Strings.mensaje_cp_vacio);
            }
            return TuplesKt.to(true, "");
        }
        return TuplesKt.to(false, Strings.mensaje_telefono_promo);
    }

    public final String formatQuerySearch(String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        Set of = SetsKt.setOf((Object[]) new String[]{"para", "color", "de", "marca", "modelo"});
        List<String> split = new Regex("\\s+").split(query, 0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : split) {
            String lowerCase = ((String) obj).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!of.contains(lowerCase)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ",", null, null, 0, null, null, 62, null);
    }

    public final Screen rememberCurrentScreen(NavHostController navController, Composer composer, int i) {
        NavDestination destination;
        String navDestination;
        String substringAfterLast$default;
        String substringBefore$default;
        Intrinsics.checkNotNullParameter(navController, "navController");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1791922687, i, -1, "com.grupopakar.zapateriaspakarapp.utils.Util.rememberCurrentScreen (Util.kt:406)");
        }
        State<NavBackStackEntry> currentBackStackEntryAsState = NavHostControllerKt.currentBackStackEntryAsState(navController, composer, i & 14);
        boolean changed = composer.changed(rememberCurrentScreen$lambda$18(currentBackStackEntryAsState));
        Object rememberedValue = composer.rememberedValue();
        Object obj = null;
        if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
            NavBackStackEntry rememberCurrentScreen$lambda$18 = rememberCurrentScreen$lambda$18(currentBackStackEntryAsState);
            rememberedValue = (rememberCurrentScreen$lambda$18 == null || (destination = rememberCurrentScreen$lambda$18.getDestination()) == null || (navDestination = destination.toString()) == null || (substringAfterLast$default = StringsKt.substringAfterLast$default(navDestination, ".", (String) null, 2, (Object) null)) == null || (substringBefore$default = StringsKt.substringBefore$default(substringAfterLast$default, "/", (String) null, 2, (Object) null)) == null) ? null : StringsKt.substringBefore$default(substringBefore$default, "?", (String) null, 2, (Object) null);
            composer.updateRememberedValue(rememberedValue);
        }
        String str = (String) rememberedValue;
        boolean changed2 = composer.changed(str);
        Object rememberedValue2 = composer.rememberedValue();
        if (changed2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
            Iterator<E> it = Screen.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((Screen) next).getRoute().getSimpleName(), str)) {
                    obj = next;
                    break;
                }
            }
            rememberedValue2 = (Screen) obj;
            composer.updateRememberedValue(rememberedValue2);
        }
        Screen screen = (Screen) rememberedValue2;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return screen;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object cleanDataStorePurchase(DataStoreManager dataStoreManager, Continuation<? super Unit> continuation) {
        Util$cleanDataStorePurchase$1 util$cleanDataStorePurchase$1;
        int i;
        if (continuation instanceof Util$cleanDataStorePurchase$1) {
            util$cleanDataStorePurchase$1 = (Util$cleanDataStorePurchase$1) continuation;
            if ((util$cleanDataStorePurchase$1.label & Integer.MIN_VALUE) != 0) {
                util$cleanDataStorePurchase$1.label -= Integer.MIN_VALUE;
                Object obj = util$cleanDataStorePurchase$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = util$cleanDataStorePurchase$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (PurchaseModel.INSTANCE.getIdOrderPurchaseNow().length() > 0) {
                        util$cleanDataStorePurchase$1.L$0 = dataStoreManager;
                        util$cleanDataStorePurchase$1.label = 1;
                        if (dataStoreManager.resetDataPurchase(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        util$cleanDataStorePurchase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                        util$cleanDataStorePurchase$1.label = 2;
                        if (dataStoreManager.resetDataSendStoreNow(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                        }
                        return Unit.INSTANCE;
                    }
                    if (PurchaseModel.INSTANCE.getIdOrderPurchase().length() <= 0) {
                        return Unit.INSTANCE;
                    }
                    if (PurchaseModel.INSTANCE.getQtyBag() > 0) {
                        Integer boxInt = Boxing.boxInt(0);
                        Double boxDouble = Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE);
                        util$cleanDataStorePurchase$1.L$0 = dataStoreManager;
                        util$cleanDataStorePurchase$1.label = 3;
                        if (dataStoreManager.setDataBag(boxInt, boxDouble, Strings.accion_clear, util$cleanDataStorePurchase$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    util$cleanDataStorePurchase$1.L$0 = dataStoreManager;
                    util$cleanDataStorePurchase$1.label = 4;
                    if (dataStoreManager.resetDataPurchase(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                    }
                    util$cleanDataStorePurchase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                    util$cleanDataStorePurchase$1.label = 5;
                    if (dataStoreManager.resetDataSendStore(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                    }
                } else {
                    if (i == 1) {
                        dataStoreManager = (DataStoreManager) util$cleanDataStorePurchase$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        util$cleanDataStorePurchase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                        util$cleanDataStorePurchase$1.label = 2;
                        if (dataStoreManager.resetDataSendStoreNow(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    if (i == 3) {
                        dataStoreManager = (DataStoreManager) util$cleanDataStorePurchase$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        util$cleanDataStorePurchase$1.L$0 = dataStoreManager;
                        util$cleanDataStorePurchase$1.label = 4;
                        if (dataStoreManager.resetDataPurchase(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        util$cleanDataStorePurchase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                        util$cleanDataStorePurchase$1.label = 5;
                        if (dataStoreManager.resetDataSendStore(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                        }
                    } else if (i == 4) {
                        dataStoreManager = (DataStoreManager) util$cleanDataStorePurchase$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        util$cleanDataStorePurchase$1.L$0 = SpillingKt.nullOutSpilledVariable(dataStoreManager);
                        util$cleanDataStorePurchase$1.label = 5;
                        if (dataStoreManager.resetDataSendStore(util$cleanDataStorePurchase$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                }
                return Unit.INSTANCE;
            }
        }
        util$cleanDataStorePurchase$1 = new Util$cleanDataStorePurchase$1(this, continuation);
        Object obj2 = util$cleanDataStorePurchase$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = util$cleanDataStorePurchase$1.label;
        if (i != 0) {
        }
        return Unit.INSTANCE;
    }

    public final String createJwt(String user) {
        Intrinsics.checkNotNullParameter(user, "user");
        byte[] decodeBase64Bytes = Base64Kt.decodeBase64Bytes("664a3c4e66432123225e3f37515b4e2c493574543f48724b755a7b4723");
        Json Json$default = JsonKt.Json$default(null, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit createJwt$lambda$22;
                createJwt$lambda$22 = Util.createJwt$lambda$22((JsonBuilder) obj);
                return createJwt$lambda$22;
            }
        }, 1, null);
        long epochSeconds = Clock.System.INSTANCE.now().getEpochSeconds();
        String encodeToString = Json$default.encodeToString(JwtHeader.INSTANCE.serializer(), new JwtHeader((String) null, (String) null, 3, (DefaultConstructorMarker) null));
        String encodeToString2 = Json$default.encodeToString(JwtPayload.INSTANCE.serializer(), new JwtPayload(user, epochSeconds, epochSeconds + 28800));
        String str = korlibs.crypto.encoding.Base64Kt.getBase64Url(StringsKt.encodeToByteArray(encodeToString)) + "." + korlibs.crypto.encoding.Base64Kt.getBase64Url(StringsKt.encodeToByteArray(encodeToString2));
        return str + "." + HMAC.INSTANCE.hmacSHA256(decodeBase64Bytes, StringsKt.encodeToByteArray(str)).getBase64Url();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit createJwt$lambda$22(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }

    public final String sanitizeInputText(String input) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb = new StringBuilder();
        int i4 = 0;
        while (i4 < input.length()) {
            char charAt = input.charAt(i4);
            if (Character.isHighSurrogate(charAt) && (i3 = i4 + 1) < input.length() && Character.isLowSurrogate(input.charAt(i3))) {
                int charAt2 = ((charAt - 55296) << 10) + (input.charAt(i3) - CharCompanionObject.MIN_LOW_SURROGATE) + 65536;
                i = 2;
                i2 = charAt2;
            } else {
                i = 1;
                i2 = charAt;
            }
            int mapStyledCodePointToAscii = mapStyledCodePointToAscii(i2);
            if (mapStyledCodePointToAscii > 65535) {
                int i5 = mapStyledCodePointToAscii - 65536;
                sb.append((char) ((i5 >> 10) + 55296)).append((char) ((i5 & 1023) + 56320));
            } else {
                sb.append((char) mapStyledCodePointToAscii);
            }
            i4 += i;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return new Regex("[^\\x20-\\x7EáéíóúÁÉÍÓÚñÑüÜ]").replace(sb2, "");
    }

    public final Modifier onClick(Modifier modifier, final MutableInteractionSource mutableInteractionSource, final Function0<Unit> onClick, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        if ((i2 & 1) != 0) {
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(rememberedValue);
            }
            mutableInteractionSource = (MutableInteractionSource) rememberedValue;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-814093608, i, -1, "com.grupopakar.zapateriaspakarapp.utils.Util.onClick (Util.kt:109)");
        }
        Modifier composed$default = ComposedModifierKt.composed$default(modifier, null, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.utils.Util$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Modifier onClick$lambda$4;
                onClick$lambda$4 = Util.onClick$lambda$4(MutableInteractionSource.this, onClick, (Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
                return onClick$lambda$4;
            }
        }, 1, null);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return composed$default;
    }

    private static final NavBackStackEntry rememberCurrentScreen$lambda$18(State<NavBackStackEntry> state) {
        return state.getValue();
    }
}
