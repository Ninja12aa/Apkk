package com.grupopakar.zapateriaspakarapp.ui.components;

import android.content.Context;
import androidx.camera.video.AudioStats;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LocationOnKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.twotone.KeyboardArrowDownKt;
import androidx.compose.material.icons.twotone.KeyboardArrowUpKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
import androidx.compose.material3.ExposedDropdownMenuBoxScope;
import androidx.compose.material3.ExposedDropdownMenuDefaults;
import androidx.compose.material3.ExposedDropdownMenu_androidKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MenuAnchorType;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.profileinstaller.ProfileVerifier;
import androidx.webkit.ProxyConfig;
import coil3.compose.AsyncImagePainter;
import coil3.compose.SingletonAsyncImagePainterKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.messaging.ServiceStarter;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import io.ktor.http.ContentDisposition;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDate;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.jetbrains.compose.resources.DrawableResource;
import org.jetbrains.compose.resources.ImageResourcesKt;
import org.slf4j.Marker;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: Components.kt */
@Metadata(d1 = {"\u0000¸\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001aY\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\u0015\u001a7\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u001bH\u0007¢\u0006\u0002\u0010\u001c\u001aK\u0010\u001d\u001a\u00020\u00012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\u0006\u0010 \u001a\u00020\u00142\b\b\u0002\u0010!\u001a\u00020\u00142\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010#H\u0007¢\u0006\u0002\u0010$\u001aK\u0010%\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010(\u001a\u0018\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u00010#¢\u0006\u0002\b*¢\u0006\u0002\b+H\u0007¢\u0006\u0004\b,\u0010-\u001a1\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u00103\u001a\u001d\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020\tH\u0007¢\u0006\u0002\u00107\u001a%\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010;\u001a%\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020\u00142\u0006\u0010:\u001a\u00020<2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010=\u001a_\u0010>\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u00106\u001a\u00020\t2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010C\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010D\u001a1\u0010E\u001a\u00020\u00012\f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u00106\u001a\u00020\tH\u0007¢\u0006\u0002\u0010F\u001a\u0081\u0001\u0010G\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010H\u001a\u00020<2\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010J\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010K\u001a\u00020\u000b2\b\b\u0002\u0010L\u001a\u00020\u000b2\b\b\u0002\u0010M\u001a\u00020\t2\b\b\u0002\u0010N\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0004\bO\u0010P\u001a3\u0010Q\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010R\u001a3\u0010Q\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0004\u001a\u00020<2\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010S\u001a\u0015\u0010T\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010U\u001a\u001f\u0010V\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010W\u001a\u00020\u000bH\u0007¢\u0006\u0004\bX\u0010Y\u001a7\u0010Z\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010[\u001a7\u0010Z\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020<2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0006\u001a\u00020\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0002\u0010\\\u001ak\u0010]\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010^\u001a\u00020\u000b2\b\b\u0002\u0010_\u001a\u00020\u00142\b\b\u0002\u0010`\u001a\u00020\u000b2\b\b\u0002\u0010a\u001a\u00020\u00142\b\b\u0002\u0010b\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0004\bc\u0010d\u001a!\u0010e\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\bf\u0010g\u001aQ\u0010h\u001a\u00020\u00012\u0006\u0010i\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u00142\u0006\u0010k\u001a\u00020\u00142\u0006\u0010l\u001a\u00020\u00142\f\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0014\u0010n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010o\u0012\u0004\u0012\u00020\u00010#H\u0007¢\u0006\u0002\u0010p\u001aÛ\u0001\u0010q\u001a\u00020\u00012\b\b\u0002\u0010r\u001a\u00020\u00032\u0006\u0010s\u001a\u00020\u00142\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010#2\b\b\u0002\u0010!\u001a\u00020\u00142\u0015\b\u0002\u0010\u0004\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e¢\u0006\u0002\b*2\b\b\u0002\u0010u\u001a\u00020v2\b\b\u0002\u0010w\u001a\u00020\u00032\b\b\u0002\u0010x\u001a\u00020\u00032\b\b\u0002\u0010y\u001a\u00020\u00032\u000e\b\u0002\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\b\b\u0002\u0010I\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010{\u001a\u00020\t2\b\b\u0002\u0010|\u001a\u00020\u00032\b\b\u0002\u0010}\u001a\u00020~2\u000b\b\u0002\u0010\u007f\u001a\u0005\u0018\u00010\u0080\u00012\n\b\u0002\u0010\u0081\u0001\u001a\u00030\u0082\u0001H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a?\u0010\u0085\u0001\u001a\u00020\u00012\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\r\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\r\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0003\u0010\u008a\u0001\u001a-\u0010\u008b\u0001\u001a\u00020\u00012\u0007\u0010\u008c\u0001\u001a\u00020\t2\u0013\u0010\u008d\u0001\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010#H\u0007¢\u0006\u0003\u0010\u008e\u0001\u001a4\u0010\u008f\u0001\u001a\u00020\u00012\u0007\u0010\u0090\u0001\u001a\u00020\u00142\b\b\u0002\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eH\u0007¢\u0006\u0003\u0010\u0091\u0001\u001a#\u0010\u0092\u0001\u001a\u00020\u00012\b\u0010\u0093\u0001\u001a\u00030\u0087\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0003\u0010\u0094\u0001\u001a\u0018\u0010\u0095\u0001\u001a\u00020\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u0003H\u0007¢\u0006\u0003\u0010\u0097\u0001\u001a,\u0010\u0098\u0001\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\t\b\u0002\u0010\u0099\u0001\u001a\u00020\u00142\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0003\u0010\u009a\u0001\u001a6\u0010\u009b\u0001\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00072\t\b\u0002\u0010\u009c\u0001\u001a\u00020\u000b2\r\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001\u001aB\u0010 \u0001\u001a\u00020\u00012\r\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\u001f2\b\b\u0002\u0010\u0006\u001a\u00020\u00072\t\b\u0002\u0010¢\u0001\u001a\u00020o2\r\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007¢\u0006\u0003\u0010¤\u0001\u001a\"\u0010¥\u0001\u001a\u00020\u00012\u0007\u0010\u0099\u0001\u001a\u00020\u00142\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0003\u0010¦\u0001¨\u0006§\u0001²\u0006\u000b\u0010¨\u0001\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010©\u0001\u001a\u00030ª\u0001X\u008a\u0084\u0002²\u0006\u0012\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\u00180¬\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u000b\u0010\u00ad\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010®\u0001\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u000b\u0010¯\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010°\u0001\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\u000b\u0010±\u0001\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\u000b\u0010²\u0001\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\f\u0010\u0093\u0001\u001a\u00030\u0087\u0001X\u008a\u008e\u0002²\u0006\u000b\u0010³\u0001\u001a\u00020\tX\u008a\u008e\u0002²\u0006\u000b\u0010´\u0001\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u000b\u0010µ\u0001\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"ButtonRounted", "", "animated", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "modifier", "Landroidx/compose/ui/Modifier;", ContentDisposition.Parameters.Size, "", "colorIcon", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "onClick", "Lkotlin/Function0;", "ButtonRounted-nBX6wN0", "(ZLandroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/Modifier;IJJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SectionDesplegable", "expanded", "texto", "", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PriceSelector", "minPrecio", "", "maxPrecio", "onRangeChange", "Lkotlin/Function2;", "(FFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Spinner", "items", "", "selectedItem", "placeholder", "onItemSelected", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "CardContainer", "contentAlignment", "Landroidx/compose/ui/Alignment;", "content", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "CardContainer-cf5BqRc", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Alignment;JLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "LocationBar", "dataStoreManager", "Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;", "navigateLogin", "navigateAddressSelect", "(Lcom/grupopakar/zapateriaspakarapp/utils/DataStoreManager;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RouteBar", "ruta", "cantidad", "(Ljava/lang/String;ILandroidx/compose/runtime/Composer;I)V", "EmptyScreenMessage", "mensaje", "icono", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "Lorg/jetbrains/compose/resources/DrawableResource;", "(Ljava/lang/String;Lorg/jetbrains/compose/resources/DrawableResource;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "AddBolsaBar", "clickAdd", "clickDel", "addBolsa", "purchaseNow", "showPayNow", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "CounterControl", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/Composer;I)V", "ButtonApp", "iconDR", "showIcon", "showIconDR", "fondo", "textColor", "rounded", "paddin", "ButtonApp-QPuc2h0", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Lorg/jetbrains/compose/resources/DrawableResource;ZZLandroidx/compose/ui/Modifier;JJIILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "NavigateButton", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lorg/jetbrains/compose/resources/DrawableResource;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "EnvioGratis", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "CintilloCard", "colorTxt", "CintilloCard-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "TxClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "(Lorg/jetbrains/compose/resources/DrawableResource;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TxsClick", "colortx", "texto2", "colortx2", "textClicable", "colortxClicable", "TxsClick-F3jc4pk", "(Landroidx/compose/ui/graphics/vector/ImageVector;JLjava/lang/String;JLjava/lang/String;JLjava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FrameTx", "FrameTx-iJQMabo", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "CalendarField", "showDatePicker", "dd", "mm", "aaaa", "onDismiss", "onDateSelected", "", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "InputTxOutline", "enabled", "value", "onValueChange", "inputType", "Landroidx/compose/ui/text/input/KeyboardType;", "isPassword", "isDateInput", "isCamera", "onCameraClick", "maxLength", "onlyUppercase", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "InputTxOutline-3o8ze2Q", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function2;IZZZLkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;IZILandroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/runtime/Composer;III)V", "TotalCard", "subtotal", "", "onVaciar", "onPagar", "(DLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "RatingStars", "initialRating", "onRatingSelected", "(ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "LoadImage", ImagesContract.URL, "(Ljava/lang/String;ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ProgressBarSendFree", NotificationCompat.CATEGORY_PROGRESS, "(DLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "AnimatedTypingDots", "showWriting", "(ZLandroidx/compose/runtime/Composer;I)V", "ProgressBar", "text", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILandroidx/compose/runtime/Composer;II)V", "ButtonBack", "color", "action", "ButtonBack-3IgeMak", "(Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SearchbarAutoScroll", "texts", "intervalMillis", "navigateSearch", "(Ljava/util/List;Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "ContainerUrlWV", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "clicked", "zoom", "Landroidx/compose/ui/unit/Dp;", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "idStoreSaved", "cpSaved", "addressVisibility", "showPass", "animatedSubtotal", "animatedTotal", "selectedRating", "dots", "index"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComponentsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddBolsaBar$lambda$64(Modifier modifier, Function0 function0, Function0 function02, int i, Function0 function03, Function0 function04, boolean z, int i2, int i3, Composer composer, int i4) {
        AddBolsaBar(modifier, function0, function02, i, function03, function04, z, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AnimatedTypingDots$lambda$169(boolean z, int i, Composer composer, int i2) {
        AnimatedTypingDots(z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonApp_QPuc2h0$lambda$75(String str, ImageVector imageVector, DrawableResource drawableResource, boolean z, boolean z2, Modifier modifier, long j, long j2, int i, int i2, Function0 function0, int i3, int i4, int i5, Composer composer, int i6) {
        m8431ButtonAppQPuc2h0(str, imageVector, drawableResource, z, z2, modifier, j, j2, i, i2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4), i5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonBack_3IgeMak$lambda$174(Modifier modifier, long j, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8432ButtonBack3IgeMak(modifier, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonRounted_nBX6wN0$lambda$7(boolean z, ImageVector imageVector, Modifier modifier, int i, long j, long j2, Function0 function0, int i2, int i3, Composer composer, int i4) {
        m8433ButtonRountednBX6wN0(z, imageVector, modifier, i, j, j2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CalendarField$lambda$112(boolean z, String str, String str2, String str3, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        CalendarField(z, str, str2, str3, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardContainer_cf5BqRc$lambda$38(Modifier modifier, Alignment alignment, long j, Function3 function3, int i, int i2, Composer composer, int i3) {
        m8434CardContainercf5BqRc(modifier, alignment, j, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CintilloCard_RPmYEkk$lambda$89(String str, long j, int i, Composer composer, int i2) {
        m8435CintilloCardRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ContainerUrlWV$lambda$189(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ContainerUrlWV(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CounterControl$lambda$71(Function0 function0, Function0 function02, int i, int i2, Composer composer, int i3) {
        CounterControl(function0, function02, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyScreenMessage$lambda$53(String str, ImageVector imageVector, Modifier modifier, int i, Composer composer, int i2) {
        EmptyScreenMessage(str, imageVector, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyScreenMessage$lambda$56(String str, DrawableResource drawableResource, Modifier modifier, int i, Composer composer, int i2) {
        EmptyScreenMessage(str, drawableResource, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnvioGratis$lambda$87(String str, int i, Composer composer, int i2) {
        EnvioGratis(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FrameTx_iJQMabo$lambda$105(String str, long j, int i, int i2, Composer composer, int i3) {
        m8436FrameTxiJQMabo(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$131(boolean z, String str, Function1 function1, String str2, Function2 function2, int i, boolean z2, boolean z3, boolean z4, Function0 function0, boolean z5, Modifier modifier, int i2, boolean z6, int i3, KeyboardActions keyboardActions, VisualTransformation visualTransformation, int i4, int i5, int i6, Composer composer, int i7) {
        m8437InputTxOutline3o8ze2Q(z, str, function1, str2, function2, i, z2, z3, z4, function0, z5, modifier, i2, z6, i3, keyboardActions, visualTransformation, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1), RecomposeScopeImplKt.updateChangedFlags(i5), i6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadImage$lambda$158(String str, int i, Function0 function0, int i2, int i3, Composer composer, int i4) {
        LoadImage(str, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationBar$lambda$48(DataStoreManager dataStoreManager, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        LocationBar(dataStoreManager, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigateButton$lambda$80(Modifier modifier, Function0 function0, ImageVector imageVector, String str, int i, Composer composer, int i2) {
        NavigateButton(modifier, (Function0<Unit>) function0, imageVector, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigateButton$lambda$85(Modifier modifier, Function0 function0, DrawableResource drawableResource, String str, int i, Composer composer, int i2) {
        NavigateButton(modifier, (Function0<Unit>) function0, drawableResource, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSelector$lambda$18(float f, float f2, Function2 function2, int i, Composer composer, int i2) {
        PriceSelector(f, f2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressBar$lambda$172(Modifier modifier, String str, int i, int i2, int i3, Composer composer, int i4) {
        ProgressBar(modifier, str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressBarSendFree$lambda$164(double d, Modifier modifier, int i, int i2, Composer composer, int i3) {
        ProgressBarSendFree(d, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RatingStars$lambda$154(int i, Function1 function1, int i2, Composer composer, int i3) {
        RatingStars(i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RouteBar$lambda$50(String str, int i, int i2, Composer composer, int i3) {
        RouteBar(str, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$181(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$182(int i) {
        return -i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchbarAutoScroll$lambda$186(List list, Modifier modifier, long j, Function0 function0, int i, int i2, Composer composer, int i3) {
        SearchbarAutoScroll(list, modifier, j, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionDesplegable$lambda$11(boolean z, String str, Function0 function0, int i, Composer composer, int i2) {
        SectionDesplegable(z, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$36(List list, String str, String str2, Modifier modifier, Function1 function1, int i, int i2, Composer composer, int i3) {
        Spinner(list, str, str2, modifier, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalCard$lambda$147(double d, Function0 function0, Function0 function02, Modifier modifier, int i, Composer composer, int i2) {
        TotalCard(d, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$94(ImageVector imageVector, String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        TxClick(imageVector, str, modifier, (Function0<Unit>) function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$99(DrawableResource drawableResource, String str, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        TxClick(drawableResource, str, modifier, (Function0<Unit>) function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxsClick_F3jc4pk$lambda$104(ImageVector imageVector, long j, String str, long j2, String str2, long j3, String str3, long j4, Function0 function0, int i, int i2, Composer composer, int i3) {
        m8438TxsClickF3jc4pk(imageVector, j, str, j2, str2, j3, str3, j4, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00aa  */
    /* renamed from: ButtonRounted-nBX6wN0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8433ButtonRountednBX6wN0(boolean z, ImageVector imageVector, Modifier modifier, int i, long j, long j2, final Function0<Unit> onClick, Composer composer, final int i2, final int i3) {
        boolean z2;
        int i4;
        ImageVector imageVector2;
        Modifier modifier2;
        int i5;
        int i6;
        int i7;
        int i8;
        long j3;
        final ImageVector imageVector3;
        final Modifier modifier3;
        final int i9;
        final long j4;
        ScopeUpdateScope endRestartGroup;
        long m8377getGray00d7_KjU;
        Object rememberedValue;
        final MutableState mutableState;
        boolean z3;
        float m7297constructorimpl;
        ComponentsKt$ButtonRounted$1$1 rememberedValue2;
        float m7297constructorimpl2;
        boolean z4;
        Object rememberedValue3;
        int i10;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1901523434);
        int i11 = i3 & 1;
        if (i11 != 0) {
            i4 = i2 | 6;
            z2 = z;
        } else if ((i2 & 6) == 0) {
            z2 = z;
            i4 = (startRestartGroup.changed(z2) ? 4 : 2) | i2;
        } else {
            z2 = z;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) == 0) {
                imageVector2 = imageVector;
                if (startRestartGroup.changed(imageVector2)) {
                    i10 = 32;
                    i4 |= i10;
                }
            } else {
                imageVector2 = imageVector;
            }
            i10 = 16;
            i4 |= i10;
        } else {
            imageVector2 = imageVector;
        }
        int i12 = i3 & 4;
        if (i12 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            modifier2 = modifier;
            i4 |= startRestartGroup.changed(modifier2) ? 256 : 128;
            i5 = i3 & 8;
            if (i5 == 0) {
                i4 |= 3072;
            } else if ((i2 & 3072) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 2048 : 1024;
                i7 = i3 & 16;
                if (i7 != 0) {
                    i4 |= 24576;
                } else if ((i2 & 24576) == 0) {
                    i4 |= startRestartGroup.changed(j) ? 16384 : 8192;
                }
                i8 = i3 & 32;
                if (i8 != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i4 |= startRestartGroup.changed(j2) ? 131072 : 65536;
                }
                if ((i2 & 1572864) == 0) {
                    i4 |= startRestartGroup.changedInstance(onClick) ? 1048576 : 524288;
                }
                if (startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i2 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                        }
                        j3 = j;
                    } else {
                        if (i11 != 0) {
                            z2 = false;
                        }
                        if ((i3 & 2) != 0) {
                            i4 &= -113;
                            imageVector2 = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                        }
                        if (i12 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            i6 = 50;
                        }
                        j3 = i7 != 0 ? ColorsApp.INSTANCE.m8380getGray30d7_KjU() : j;
                        if (i8 != 0) {
                            m8377getGray00d7_KjU = ColorsApp.INSTANCE.m8377getGray00d7_KjU();
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1901523434, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ButtonRounted (Components.kt:133)");
                            }
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            mutableState = (MutableState) rememberedValue;
                            if (!ButtonRounted_nBX6wN0$lambda$1(mutableState)) {
                                z3 = z2;
                                m7297constructorimpl = Dp.m7297constructorimpl((float) (i6 * 1.2d));
                            } else {
                                z3 = z2;
                                m7297constructorimpl = Dp.m7297constructorimpl(i6);
                            }
                            State<Dp> m442animateDpAsStateAjpBEmI = AnimateAsStateKt.m442animateDpAsStateAjpBEmI(m7297constructorimpl, AnimationSpecKt.spring$default(0.5f, 0.0f, null, 6, null), null, null, startRestartGroup, 48, 12);
                            Boolean valueOf = Boolean.valueOf(ButtonRounted_nBX6wN0$lambda$1(mutableState));
                            rememberedValue2 = startRestartGroup.rememberedValue();
                            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue2 = new ComponentsKt$ButtonRounted$1$1(mutableState, null);
                                startRestartGroup.updateRememberedValue(rememberedValue2);
                            }
                            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                            Util util = Util.INSTANCE;
                            if (!z3) {
                                m7297constructorimpl2 = ButtonRounted_nBX6wN0$lambda$3(m442animateDpAsStateAjpBEmI);
                            } else {
                                m7297constructorimpl2 = Dp.m7297constructorimpl(i6);
                            }
                            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(modifier2, m7297constructorimpl2), Dp.m7297constructorimpl(4)), RoundedCornerShapeKt.getCircleShape()), m8377getGray00d7_KjU, null, 2, null);
                            z4 = (3670016 & i4) == 1048576;
                            rememberedValue3 = startRestartGroup.rememberedValue();
                            if (!z4 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda30
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ButtonRounted_nBX6wN0$lambda$6$lambda$5;
                                        ButtonRounted_nBX6wN0$lambda$6$lambda$5 = ComponentsKt.ButtonRounted_nBX6wN0$lambda$6$lambda$5(Function0.this, mutableState);
                                        return ButtonRounted_nBX6wN0$lambda$6$lambda$5;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue3);
                            }
                            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue3, startRestartGroup, 3072, 1), Dp.m7297constructorimpl(8));
                            int i13 = i4 >> 3;
                            IconKt.m2260Iconww6aTOc(imageVector2, (String) null, m1044padding3ABfNKs, j3, startRestartGroup, (i13 & 7168) | (i13 & 14) | 48, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            imageVector3 = imageVector2;
                            modifier3 = modifier2;
                            z2 = z3;
                            i9 = i6;
                            j4 = m8377getGray00d7_KjU;
                        }
                    }
                    m8377getGray00d7_KjU = j2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    mutableState = (MutableState) rememberedValue;
                    if (!ButtonRounted_nBX6wN0$lambda$1(mutableState)) {
                    }
                    State<Dp> m442animateDpAsStateAjpBEmI2 = AnimateAsStateKt.m442animateDpAsStateAjpBEmI(m7297constructorimpl, AnimationSpecKt.spring$default(0.5f, 0.0f, null, 6, null), null, null, startRestartGroup, 48, 12);
                    Boolean valueOf2 = Boolean.valueOf(ButtonRounted_nBX6wN0$lambda$1(mutableState));
                    rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    }
                    EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 0);
                    Util util2 = Util.INSTANCE;
                    if (!z3) {
                    }
                    Modifier m553backgroundbw27NRU$default2 = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(modifier2, m7297constructorimpl2), Dp.m7297constructorimpl(4)), RoundedCornerShapeKt.getCircleShape()), m8377getGray00d7_KjU, null, 2, null);
                    if ((3670016 & i4) == 1048576) {
                    }
                    rememberedValue3 = startRestartGroup.rememberedValue();
                    if (!z4) {
                    }
                    rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ButtonRounted_nBX6wN0$lambda$6$lambda$5;
                            ButtonRounted_nBX6wN0$lambda$6$lambda$5 = ComponentsKt.ButtonRounted_nBX6wN0$lambda$6$lambda$5(Function0.this, mutableState);
                            return ButtonRounted_nBX6wN0$lambda$6$lambda$5;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                    Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(util2.onClick(m553backgroundbw27NRU$default2, null, (Function0) rememberedValue3, startRestartGroup, 3072, 1), Dp.m7297constructorimpl(8));
                    int i132 = i4 >> 3;
                    IconKt.m2260Iconww6aTOc(imageVector2, (String) null, m1044padding3ABfNKs2, j3, startRestartGroup, (i132 & 7168) | (i132 & 14) | 48, 0);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    imageVector3 = imageVector2;
                    modifier3 = modifier2;
                    z2 = z3;
                    i9 = i6;
                    j4 = m8377getGray00d7_KjU;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    j3 = j;
                    imageVector3 = imageVector2;
                    modifier3 = modifier2;
                    i9 = i6;
                    j4 = j2;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final boolean z5 = z2;
                    final long j5 = j3;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ButtonRounted_nBX6wN0$lambda$7;
                            ButtonRounted_nBX6wN0$lambda$7 = ComponentsKt.ButtonRounted_nBX6wN0$lambda$7(z5, imageVector3, modifier3, i9, j5, j4, onClick, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return ButtonRounted_nBX6wN0$lambda$7;
                        }
                    });
                    return;
                }
                return;
            }
            i6 = i;
            i7 = i3 & 16;
            if (i7 != 0) {
            }
            i8 = i3 & 32;
            if (i8 != 0) {
            }
            if ((i2 & 1572864) == 0) {
            }
            if (startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 == 0) {
        }
        i6 = i;
        i7 = i3 & 16;
        if (i7 != 0) {
        }
        i8 = i3 & 32;
        if (i8 != 0) {
        }
        if ((i2 & 1572864) == 0) {
        }
        if (startRestartGroup.shouldExecute((i4 & 599187) != 599186, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean ButtonRounted_nBX6wN0$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ButtonRounted_nBX6wN0$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonRounted_nBX6wN0$lambda$6$lambda$5(Function0 function0, MutableState mutableState) {
        ButtonRounted_nBX6wN0$lambda$2(mutableState, true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void SectionDesplegable(final boolean z, final String texto, final Function0<Unit> onClick, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(974984687);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(texto) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(974984687, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SectionDesplegable (Components.kt:163)");
            }
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
            boolean z2 = (i3 & 896) == 256;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit SectionDesplegable$lambda$9$lambda$8;
                        SectionDesplegable$lambda$9$lambda$8 = ComponentsKt.SectionDesplegable$lambda$9$lambda$8(Function0.this);
                        return SectionDesplegable$lambda$9$lambda$8;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier onClick2 = util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3078, 1);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), startRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 4;
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(texto, rowScopeInstance.align(RowScope.weight$default(rowScopeInstance, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 1.0f, false, 2, null), Alignment.INSTANCE.getCenterVertically()), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 >> 3) & 14, 0, 131068);
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
            Icons.TwoTone twoTone = Icons.TwoTone.INSTANCE;
            IconKt.m2260Iconww6aTOc(z ? KeyboardArrowUpKt.getKeyboardArrowUp(twoTone) : KeyboardArrowDownKt.getKeyboardArrowDown(twoTone), (String) null, m1044padding3ABfNKs, 0L, composer2, 432, 8);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda44
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SectionDesplegable$lambda$11;
                    SectionDesplegable$lambda$11 = ComponentsKt.SectionDesplegable$lambda$11(z, texto, onClick, i, (Composer) obj, ((Integer) obj2).intValue());
                    return SectionDesplegable$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionDesplegable$lambda$9$lambda$8(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void PriceSelector(final float f, final float f2, final Function2<? super Float, ? super Float, Unit> onRangeChange, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(onRangeChange, "onRangeChange");
        Composer startRestartGroup = composer.startRestartGroup(-1091826203);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(f2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onRangeChange) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1091826203, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.PriceSelector (Components.kt:185)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(RangesKt.rangeTo(f, f2), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1044padding3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ClosedFloatingPointRange<Float> PriceSelector$lambda$13 = PriceSelector$lambda$13(mutableState);
            ClosedFloatingPointRange<Float> rangeTo = RangesKt.rangeTo(f, f2);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            SliderColors m2605colorsq0g_0yA = SliderDefaults.INSTANCE.m2605colorsq0g_0yA(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 3126, 6, PointerIconCompat.TYPE_NO_DROP);
            boolean z = (i3 & 896) == 256;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (z || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit PriceSelector$lambda$17$lambda$16$lambda$15;
                        PriceSelector$lambda$17$lambda$16$lambda$15 = ComponentsKt.PriceSelector$lambda$17$lambda$16$lambda$15(Function2.this, mutableState, (ClosedFloatingPointRange) obj);
                        return PriceSelector$lambda$17$lambda$16$lambda$15;
                    }
                };
                composer3 = startRestartGroup;
                composer3.updateRememberedValue(rememberedValue2);
            } else {
                composer3 = startRestartGroup;
            }
            composer2 = composer3;
            SliderKt.RangeSlider(PriceSelector$lambda$13, (Function1) rememberedValue2, fillMaxWidth$default, false, rangeTo, 100, null, m2605colorsq0g_0yA, composer3, 196992, 72);
            TextKt.m2803Text4IGK_g("Precio:  " + PriceSelector$lambda$13(mutableState).getStart() + " - " + PriceSelector$lambda$13(mutableState).getEndInclusive(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 0, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PriceSelector$lambda$18;
                    PriceSelector$lambda$18 = ComponentsKt.PriceSelector$lambda$18(f, f2, onRangeChange, i, (Composer) obj, ((Integer) obj2).intValue());
                    return PriceSelector$lambda$18;
                }
            });
        }
    }

    private static final ClosedFloatingPointRange<Float> PriceSelector$lambda$13(MutableState<ClosedFloatingPointRange<Float>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PriceSelector$lambda$17$lambda$16$lambda$15(Function2 function2, MutableState mutableState, ClosedFloatingPointRange newRange) {
        Intrinsics.checkNotNullParameter(newRange, "newRange");
        mutableState.setValue(newRange);
        function2.invoke(newRange.getStart(), newRange.getEndInclusive());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void Spinner(final List<String> items, final String selectedItem, String str, Modifier modifier, final Function1<? super String, Unit> onItemSelected, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        Modifier modifier2;
        int i5;
        Composer composer2;
        final String str3;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        Intrinsics.checkNotNullParameter(onItemSelected, "onItemSelected");
        Composer startRestartGroup = composer.startRestartGroup(104179758);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(items) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(selectedItem) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            str2 = str;
            i3 |= startRestartGroup.changed(str2) ? 256 : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= startRestartGroup.changed(modifier2) ? 2048 : 1024;
                if ((i & 24576) == 0) {
                    i3 |= startRestartGroup.changedInstance(onItemSelected) ? 16384 : 8192;
                }
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    str3 = str2;
                    modifier3 = modifier2;
                } else {
                    String str4 = i6 != 0 ? Strings.lb_select_opcion : str2;
                    Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(104179758, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner (Components.kt:219)");
                    }
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    final MutableState mutableState = (MutableState) rememberedValue;
                    boolean Spinner$lambda$20 = Spinner$lambda$20(mutableState);
                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                Unit Spinner$lambda$23$lambda$22;
                                Spinner$lambda$23$lambda$22 = ComponentsKt.Spinner$lambda$23$lambda$22(MutableState.this, ((Boolean) obj).booleanValue());
                                return Spinner$lambda$23$lambda$22;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    final String str5 = str4;
                    composer2 = startRestartGroup;
                    ExposedDropdownMenu_androidKt.ExposedDropdownMenuBox(Spinner$lambda$20, (Function1) rememberedValue2, modifier4, ComposableLambdaKt.rememberComposableLambda(67905604, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit Spinner$lambda$35;
                            Spinner$lambda$35 = ComponentsKt.Spinner$lambda$35(selectedItem, str5, mutableState, items, onItemSelected, (ExposedDropdownMenuBoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            return Spinner$lambda$35;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ((i5 >> 3) & 896) | 3120, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str4;
                    modifier3 = modifier4;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit Spinner$lambda$36;
                            Spinner$lambda$36 = ComponentsKt.Spinner$lambda$36(items, selectedItem, str3, modifier3, onItemSelected, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return Spinner$lambda$36;
                        }
                    });
                    return;
                }
                return;
            }
            modifier2 = modifier;
            if ((i & 24576) == 0) {
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str2 = str;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        modifier2 = modifier;
        if ((i & 24576) == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 9363) != 9362, i5 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    private static final boolean Spinner$lambda$20(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void Spinner$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$23$lambda$22(MutableState mutableState, boolean z) {
        Spinner$lambda$21(mutableState, !Spinner$lambda$20(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$25$lambda$24(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$26(String str, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(251493470, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner.<anonymous>.<anonymous> (Components.kt:231)");
            }
            TextKt.m2803Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$27(MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1187978309, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner.<anonymous>.<anonymous> (Components.kt:233)");
            }
            ExposedDropdownMenuDefaults.INSTANCE.TrailingIcon(Spinner$lambda$20(mutableState), null, composer, ExposedDropdownMenuDefaults.$stable << 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35(String str, final String str2, final MutableState mutableState, final List list, final Function1 function1, ExposedDropdownMenuBoxScope ExposedDropdownMenuBox, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(ExposedDropdownMenuBox, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composer.changed(ExposedDropdownMenuBox) : composer.changedInstance(ExposedDropdownMenuBox) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(67905604, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner.<anonymous> (Components.kt:227)");
            }
            Modifier mo2193menuAnchorfsE2BvY = ExposedDropdownMenuBox.mo2193menuAnchorfsE2BvY(Modifier.INSTANCE, MenuAnchorType.INSTANCE.m2334getPrimaryEditableMg6Rgbw(), true);
            TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            int i3 = i2;
            TextFieldColors m2784colors0hiis_0 = textFieldDefaults.m2784colors0hiis_0(0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), m8385getWhite0d7_KjU, m8385getWhite0d7_KjU2, 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, null, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 102457344, 14352816, 27648, 0, 3072, 2122081935, 4095);
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda63
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit Spinner$lambda$35$lambda$25$lambda$24;
                        Spinner$lambda$35$lambda$25$lambda$24 = ComponentsKt.Spinner$lambda$35$lambda$25$lambda$24((String) obj);
                        return Spinner$lambda$35$lambda$25$lambda$24;
                    }
                };
                composer2 = composer;
                composer2.updateRememberedValue(rememberedValue);
            } else {
                composer2 = composer;
            }
            OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) rememberedValue, mo2193menuAnchorfsE2BvY, false, true, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(251493470, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda64
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spinner$lambda$35$lambda$26;
                    Spinner$lambda$35$lambda$26 = ComponentsKt.Spinner$lambda$35$lambda$26(str2, (Composer) obj, ((Integer) obj2).intValue());
                    return Spinner$lambda$35$lambda$26;
                }
            }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1187978309, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit Spinner$lambda$35$lambda$27;
                    Spinner$lambda$35$lambda$27 = ComponentsKt.Spinner$lambda$35$lambda$27(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                    return Spinner$lambda$35$lambda$27;
                }
            }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, m2784colors0hiis_0, composer, 806903856, 0, 0, 4193704);
            boolean Spinner$lambda$20 = Spinner$lambda$20(mutableState);
            RoundedCornerShape m1338RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(16));
            long m8385getWhite0d7_KjU3 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit Spinner$lambda$35$lambda$29$lambda$28;
                        Spinner$lambda$35$lambda$29$lambda$28 = ComponentsKt.Spinner$lambda$35$lambda$29$lambda$28(MutableState.this);
                        return Spinner$lambda$35$lambda$29$lambda$28;
                    }
                };
                composer3 = composer;
                composer3.updateRememberedValue(rememberedValue2);
            } else {
                composer3 = composer;
            }
            ExposedDropdownMenuBox.m2191ExposedDropdownMenuvNxi1II(Spinner$lambda$20, (Function0) rememberedValue2, null, null, false, m1338RoundedCornerShape0680j_4, m8385getWhite0d7_KjU3, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1562369282, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda68
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit Spinner$lambda$35$lambda$34;
                    Spinner$lambda$35$lambda$34 = ComponentsKt.Spinner$lambda$35$lambda$34(list, function1, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return Spinner$lambda$35$lambda$34;
                }
            }, composer3, 54), composer, 1572912, (ExposedDropdownMenuBoxScope.$stable << 3) | 6 | ((i3 << 3) & 112), 924);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$29$lambda$28(MutableState mutableState) {
        Spinner$lambda$21(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$34(List list, final Function1 function1, final MutableState mutableState, ColumnScope ExposedDropdownMenu, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ExposedDropdownMenu, "$this$ExposedDropdownMenu");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1562369282, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner.<anonymous>.<anonymous> (Components.kt:257)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final String str = (String) it.next();
                ComposableLambda rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-87940222, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit Spinner$lambda$35$lambda$34$lambda$33$lambda$30;
                        Spinner$lambda$35$lambda$34$lambda$33$lambda$30 = ComponentsKt.Spinner$lambda$35$lambda$34$lambda$33$lambda$30(str, (Composer) obj, ((Integer) obj2).intValue());
                        return Spinner$lambda$35$lambda$34$lambda$33$lambda$30;
                    }
                }, composer, 54);
                boolean changed = composer.changed(function1) | composer.changed(str);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit Spinner$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                            Spinner$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31 = ComponentsKt.Spinner$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1.this, str, mutableState);
                            return Spinner$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                AndroidMenu_androidKt.DropdownMenuItem(rememberComposableLambda, (Function0) rememberedValue, null, null, null, false, null, null, null, composer, 6, 508);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$34$lambda$33$lambda$30(String str, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-87940222, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.Spinner.<anonymous>.<anonymous>.<anonymous>.<anonymous> (Components.kt:259)");
            }
            TextKt.m2803Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Spinner$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(Function1 function1, String str, MutableState mutableState) {
        function1.invoke(str);
        Spinner$lambda$21(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0053  */
    /* renamed from: CardContainer-cf5BqRc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8434CardContainercf5BqRc(Modifier modifier, Alignment alignment, long j, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Alignment alignment2;
        int i4;
        long j2;
        Modifier.Companion companion;
        final long j3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(1493420643);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            alignment2 = alignment;
            i3 |= startRestartGroup.changed(alignment2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                j2 = j;
                i3 |= startRestartGroup.changed(j2) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changedInstance(content) ? 2048 : 1024;
                }
                if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    companion = modifier2;
                    j3 = j2;
                } else {
                    companion = i5 != 0 ? Modifier.INSTANCE : modifier2;
                    if (i6 != 0) {
                        alignment2 = Alignment.INSTANCE.getCenter();
                    }
                    long m8385getWhite0d7_KjU = i4 != 0 ? ColorsApp.INSTANCE.m8385getWhite0d7_KjU() : j2;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1493420643, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CardContainer (Components.kt:276)");
                    }
                    float f = 8;
                    Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(ShadowKt.m3985shadows4CzXII$default(PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(f)), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f))), m8385getWhite0d7_KjU, null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(alignment2, false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                    Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    content.invoke(BoxScopeInstance.INSTANCE, startRestartGroup, Integer.valueOf(6 | ((i3 >> 6) & 112)));
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    j3 = m8385getWhite0d7_KjU;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final Modifier modifier3 = companion;
                    final Alignment alignment3 = alignment2;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda57
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit CardContainer_cf5BqRc$lambda$38;
                            CardContainer_cf5BqRc$lambda$38 = ComponentsKt.CardContainer_cf5BqRc$lambda$38(Modifier.this, alignment3, j3, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return CardContainer_cf5BqRc$lambda$38;
                        }
                    });
                    return;
                }
                return;
            }
            j2 = j;
            if ((i & 3072) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        alignment2 = alignment;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        j2 = j;
        if ((i & 3072) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    public static final void LocationBar(final DataStoreManager dataStoreManager, final Function0<Unit> navigateLogin, final Function0<Unit> navigateAddressSelect, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(dataStoreManager, "dataStoreManager");
        Intrinsics.checkNotNullParameter(navigateLogin, "navigateLogin");
        Intrinsics.checkNotNullParameter(navigateAddressSelect, "navigateAddressSelect");
        Composer startRestartGroup = composer.startRestartGroup(-1254314529);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(dataStoreManager) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateLogin) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(navigateAddressSelect) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1254314529, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.LocationBar (Components.kt:296)");
            }
            State collectAsState = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getADDRESS_STORE(), ""), "", null, startRestartGroup, 48, 2);
            State collectAsState2 = SnapshotStateKt.collectAsState(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getCP(), ""), "", null, startRestartGroup, 48, 2);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            String LocationBar$lambda$39 = LocationBar$lambda$39(collectAsState);
            String LocationBar$lambda$40 = LocationBar$lambda$40(collectAsState2);
            boolean changed = startRestartGroup.changed(collectAsState) | startRestartGroup.changed(collectAsState2);
            ComponentsKt$LocationBar$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ComponentsKt$LocationBar$1$1(collectAsState, collectAsState2, mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(LocationBar$lambda$39, LocationBar$lambda$40, (Function2) rememberedValue2, startRestartGroup, 0);
            Util util = Util.INSTANCE;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null);
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit LocationBar$lambda$46$lambda$45;
                        LocationBar$lambda$46$lambda$45 = ComponentsKt.LocationBar$lambda$46$lambda$45(Function0.this, navigateAddressSelect);
                        return LocationBar$lambda$46$lambda$45;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            float f = 4;
            Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(util.onClick(m553backgroundbw27NRU$default, null, rememberedValue3, startRestartGroup, 3078, 1), Dp.m7297constructorimpl(16), Dp.m7297constructorimpl(f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            IconKt.m2260Iconww6aTOc(LocationOnKt.getLocationOn(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(20)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), startRestartGroup, 3504, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(LocationBar$lambda$42(mutableState), PaddingKt.m1046paddingVpY3zN4$default(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f), 0.0f, 2, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer2, 384, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit LocationBar$lambda$48;
                    LocationBar$lambda$48 = ComponentsKt.LocationBar$lambda$48(DataStoreManager.this, navigateLogin, navigateAddressSelect, i, (Composer) obj, ((Integer) obj2).intValue());
                    return LocationBar$lambda$48;
                }
            });
        }
    }

    private static final String LocationBar$lambda$42(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LocationBar$lambda$46$lambda$45(Function0 function0, Function0 function02) {
        if (UserModel.INSTANCE.getIdUser().length() == 0) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void RouteBar(final String ruta, final int i, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(ruta, "ruta");
        Composer startRestartGroup = composer.startRestartGroup(-911831779);
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(ruta) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changed(i) ? 32 : 16;
        }
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-911831779, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.RouteBar (Components.kt:333)");
            }
            float f = 8;
            Modifier m1046paddingVpY3zN4$default = PaddingKt.m1046paddingVpY3zN4$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1046paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(ruta + " / " + i + " articulos", PaddingKt.m1047paddingqDBjuR0(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(12), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer2, 384, 1572864, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RouteBar$lambda$50;
                    RouteBar$lambda$50 = ComponentsKt.RouteBar$lambda$50(ruta, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RouteBar$lambda$50;
                }
            });
        }
    }

    public static final void EmptyScreenMessage(final String mensaje, final ImageVector icono, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        Intrinsics.checkNotNullParameter(icono, "icono");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-470466899);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mensaje) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(icono) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-470466899, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.EmptyScreenMessage (Components.kt:348)");
            }
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier wrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentSize$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            IconKt.m2260Iconww6aTOc(icono, (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(80)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), startRestartGroup, ((i3 >> 3) & 14) | 3504, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(mensaje, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 432, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyScreenMessage$lambda$53;
                    EmptyScreenMessage$lambda$53 = ComponentsKt.EmptyScreenMessage$lambda$53(mensaje, icono, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyScreenMessage$lambda$53;
                }
            });
        }
    }

    public static final void EmptyScreenMessage(final String mensaje, final DrawableResource icono, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(mensaje, "mensaje");
        Intrinsics.checkNotNullParameter(icono, "icono");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(714606753);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(mensaje) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(icono) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(714606753, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.EmptyScreenMessage (Components.kt:369)");
            }
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier wrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentSize$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(icono, startRestartGroup, (i3 >> 3) & 14), (String) null, SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(80)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), startRestartGroup, 3504, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(mensaje, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 432, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EmptyScreenMessage$lambda$56;
                    EmptyScreenMessage$lambda$56 = ComponentsKt.EmptyScreenMessage$lambda$56(mensaje, icono, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return EmptyScreenMessage$lambda$56;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void AddBolsaBar(final Modifier modifier, final Function0<Unit> clickAdd, final Function0<Unit> clickDel, final int i, final Function0<Unit> addBolsa, final Function0<Unit> purchaseNow, boolean z, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(clickAdd, "clickAdd");
        Intrinsics.checkNotNullParameter(clickDel, "clickDel");
        Intrinsics.checkNotNullParameter(addBolsa, "addBolsa");
        Intrinsics.checkNotNullParameter(purchaseNow, "purchaseNow");
        Composer startRestartGroup = composer.startRestartGroup(400793070);
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= startRestartGroup.changedInstance(clickAdd) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= startRestartGroup.changedInstance(clickDel) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= startRestartGroup.changed(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= startRestartGroup.changedInstance(addBolsa) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= startRestartGroup.changedInstance(purchaseNow) ? 131072 : 65536;
        }
        int i6 = i3 & 64;
        if (i6 != 0) {
            i4 |= 1572864;
        } else if ((1572864 & i2) == 0) {
            i4 |= startRestartGroup.changed(z) ? 1048576 : 524288;
            i5 = i4;
            if (startRestartGroup.shouldExecute((599187 & i5) == 599186, i5 & 1)) {
                startRestartGroup.skipToGroupEnd();
                z2 = z;
            } else {
                z2 = i6 != 0 ? true : z;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(400793070, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.AddBolsaBar (Components.kt:398)");
                }
                float f = 16;
                Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), null, false, 3, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 0.0f, 0.0f, 12, null));
                Unit unit = Unit.INSTANCE;
                ComponentsKt$AddBolsaBar$1$1 rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new PointerInputEventHandler() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$AddBolsaBar$1$1

                        /* compiled from: Components.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                        @DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$AddBolsaBar$1$1$1", f = "Components.kt", i = {0}, l = {411}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope"}, s = {"L$0"})
                        /* renamed from: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$AddBolsaBar$1$1$1, reason: invalid class name */
                        static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
                            private /* synthetic */ Object L$0;
                            int label;

                            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                                anonymousClass1.L$0 = obj;
                                return anonymousClass1;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.label;
                                if (i != 0 && i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                do {
                                    this.L$0 = awaitPointerEventScope;
                                    this.label = 1;
                                } while (AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, this, 1, null) != coroutine_suspended);
                                return coroutine_suspended;
                            }
                        }

                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            Object awaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(null), continuation);
                            return awaitPointerEventScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitPointerEventScope : Unit.INSTANCE;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m552backgroundbw27NRU, unit, (PointerInputEventHandler) rememberedValue);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, pointerInput);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                float f2 = 8;
                TextKt.m2803Text4IGK_g(Strings.lb_cantidad, PaddingKt.m1047paddingqDBjuR0(modifier, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(0)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 6, 0, 131068);
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(f2));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1044padding3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                CounterControl(clickAdd, clickDel, i, startRestartGroup, (i5 >> 3) & 1022);
                SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), startRestartGroup, 6);
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                boolean z3 = (i5 & 57344) == 16384;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (z3 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit AddBolsaBar$lambda$63$lambda$60$lambda$59$lambda$58;
                            AddBolsaBar$lambda$63$lambda$60$lambda$59$lambda$58 = ComponentsKt.AddBolsaBar$lambda$63$lambda$60$lambda$59$lambda$58(Function0.this);
                            return AddBolsaBar$lambda$63$lambda$60$lambda$59$lambda$58;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                m8431ButtonAppQPuc2h0(Strings.accion_add_bolsa, null, null, false, false, weight$default, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU, 0, 0, (Function0) rememberedValue2, startRestartGroup, 14155782, 0, 798);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (z2) {
                    startRestartGroup.startReplaceGroup(791025756);
                    Modifier m1048paddingqDBjuR0$default = PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f2), 0.0f, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 2, null);
                    long m8373getBlackPrimary0d7_KjU2 = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
                    long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
                    boolean z4 = (i5 & 458752) == 131072;
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (z4 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda46
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit AddBolsaBar$lambda$63$lambda$62$lambda$61;
                                AddBolsaBar$lambda$63$lambda$62$lambda$61 = ComponentsKt.AddBolsaBar$lambda$63$lambda$62$lambda$61(Function0.this);
                                return AddBolsaBar$lambda$63$lambda$62$lambda$61;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    m8431ButtonAppQPuc2h0(Strings.accion_comprar_ahora, null, null, false, false, m1048paddingqDBjuR0$default, m8373getBlackPrimary0d7_KjU2, m8385getWhite0d7_KjU2, 0, 0, (Function0) rememberedValue3, startRestartGroup, 14352390, 0, 798);
                } else {
                    startRestartGroup.startReplaceGroup(775383466);
                }
                startRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final boolean z5 = z2;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit AddBolsaBar$lambda$64;
                        AddBolsaBar$lambda$64 = ComponentsKt.AddBolsaBar$lambda$64(Modifier.this, clickAdd, clickDel, i, addBolsa, purchaseNow, z5, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        return AddBolsaBar$lambda$64;
                    }
                });
                return;
            }
            return;
        }
        i5 = i4;
        if (startRestartGroup.shouldExecute((599187 & i5) == 599186, i5 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddBolsaBar$lambda$63$lambda$60$lambda$59$lambda$58(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddBolsaBar$lambda$63$lambda$62$lambda$61(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void CounterControl(final Function0<Unit> clickAdd, final Function0<Unit> clickDel, final int i, Composer composer, final int i2) {
        int i3;
        Composer composer2;
        Intrinsics.checkNotNullParameter(clickAdd, "clickAdd");
        Intrinsics.checkNotNullParameter(clickDel, "clickDel");
        Composer startRestartGroup = composer.startRestartGroup(1306570887);
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(clickAdd) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(clickDel) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changed(i) ? 256 : 128;
        }
        int i4 = i3;
        if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1306570887, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CounterControl (Components.kt:439)");
            }
            Modifier wrapContentWidth$default = SizeKt.wrapContentWidth$default(BorderKt.border$default(Modifier.INSTANCE, BorderStrokeKt.m580BorderStrokecXLIe8U(Dp.m7297constructorimpl(1), ColorsApp.INSTANCE.m8378getGray10d7_KjU()), null, 2, null), null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier wrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            boolean z = (i4 & 112) == 32;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CounterControl$lambda$70$lambda$66$lambda$65;
                        CounterControl$lambda$70$lambda$66$lambda$65 = ComponentsKt.CounterControl$lambda$70$lambda$66$lambda$65(Function0.this);
                        return CounterControl$lambda$70$lambda$66$lambda$65;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            m8431ButtonAppQPuc2h0("-", null, null, false, false, wrapContentSize$default, m8385getWhite0d7_KjU, m8373getBlackPrimary0d7_KjU, 0, 0, (Function0) rememberedValue, startRestartGroup, 14352390, 0, 798);
            Modifier align = rowScopeInstance.align(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), Alignment.INSTANCE.getCenterVertically());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, align);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(String.valueOf(i), PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 48, 0, 131068);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier wrapContentSize$default2 = SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null);
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            long m8373getBlackPrimary0d7_KjU2 = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            boolean z2 = (i4 & 14) == 4;
            Object rememberedValue2 = composer2.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CounterControl$lambda$70$lambda$69$lambda$68;
                        CounterControl$lambda$70$lambda$69$lambda$68 = ComponentsKt.CounterControl$lambda$70$lambda$69$lambda$68(Function0.this);
                        return CounterControl$lambda$70$lambda$69$lambda$68;
                    }
                };
                composer2.updateRememberedValue(rememberedValue2);
            }
            m8431ButtonAppQPuc2h0(Marker.ANY_NON_NULL_MARKER, null, null, false, false, wrapContentSize$default2, m8385getWhite0d7_KjU2, m8373getBlackPrimary0d7_KjU2, 0, 0, (Function0) rememberedValue2, composer2, 14352390, 0, 798);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CounterControl$lambda$71;
                    CounterControl$lambda$71 = ComponentsKt.CounterControl$lambda$71(Function0.this, clickDel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return CounterControl$lambda$71;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CounterControl$lambda$70$lambda$66$lambda$65(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CounterControl$lambda$70$lambda$69$lambda$68(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0441  */
    /* renamed from: ButtonApp-QPuc2h0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8431ButtonAppQPuc2h0(String str, ImageVector imageVector, DrawableResource drawableResource, boolean z, boolean z2, Modifier modifier, long j, long j2, int i, int i2, final Function0<Unit> onClick, Composer composer, final int i3, final int i4, final int i5) {
        int i6;
        boolean z3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        String str2;
        ImageVector imageVector2;
        final DrawableResource drawableResource2;
        final boolean z4;
        final Modifier modifier2;
        long j3;
        long j4;
        final int i14;
        final boolean z5;
        final int i15;
        ScopeUpdateScope endRestartGroup;
        String str3;
        DrawableResource drawableResource3;
        boolean z6;
        Modifier.Companion companion;
        int i16;
        int i17;
        long j5;
        int i18;
        boolean z7;
        Object rememberedValue;
        int currentCompositeKeyHash;
        Composer m3792constructorimpl;
        int i19;
        int i20;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-737106442);
        int i21 = i5 & 1;
        if (i21 != 0) {
            i6 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i6 = (startRestartGroup.changed(str) ? 4 : 2) | i3;
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            if ((i5 & 2) == 0 && startRestartGroup.changed(imageVector)) {
                i20 = 32;
                i6 |= i20;
            }
            i20 = 16;
            i6 |= i20;
        }
        if ((i3 & 384) == 0) {
            if ((i5 & 4) == 0 && startRestartGroup.changed(drawableResource)) {
                i19 = 256;
                i6 |= i19;
            }
            i19 = 128;
            i6 |= i19;
        }
        int i22 = i5 & 8;
        if (i22 != 0) {
            i6 |= 3072;
        } else if ((i3 & 3072) == 0) {
            z3 = z;
            i6 |= startRestartGroup.changed(z3) ? 2048 : 1024;
            i7 = i5 & 16;
            if (i7 == 0) {
                i6 |= 24576;
            } else if ((i3 & 24576) == 0) {
                i6 |= startRestartGroup.changed(z2) ? 16384 : 8192;
                i8 = i5 & 32;
                if (i8 != 0) {
                    i6 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i3 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i6 |= startRestartGroup.changed(modifier) ? 131072 : 65536;
                }
                i9 = i5 & 64;
                if (i9 != 0) {
                    i6 |= 1572864;
                } else if ((i3 & 1572864) == 0) {
                    i6 |= startRestartGroup.changed(j) ? 1048576 : 524288;
                }
                i10 = i5 & 128;
                if (i10 != 0) {
                    i6 |= 12582912;
                } else if ((i3 & 12582912) == 0) {
                    i6 |= startRestartGroup.changed(j2) ? 8388608 : 4194304;
                }
                i11 = i5 & 256;
                if (i11 != 0) {
                    i6 |= 100663296;
                } else if ((i3 & 100663296) == 0) {
                    i6 |= startRestartGroup.changed(i) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i12 = i5 & 512;
                if (i12 != 0) {
                    i6 |= 805306368;
                } else if ((i3 & 805306368) == 0) {
                    i6 |= startRestartGroup.changed(i2) ? 536870912 : 268435456;
                }
                if ((i4 & 6) == 0) {
                    i13 = i4 | (startRestartGroup.changedInstance(onClick) ? 4 : 2);
                } else {
                    i13 = i4;
                }
                if (startRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i13 & 3) != 2, i6 & 1)) {
                    startRestartGroup.startDefaults();
                    if ((i3 & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                        startRestartGroup.skipToGroupEnd();
                        if ((i5 & 2) != 0) {
                            i6 &= -113;
                        }
                        if ((i5 & 4) != 0) {
                            i6 &= -897;
                        }
                        str3 = str;
                        imageVector2 = imageVector;
                        drawableResource3 = drawableResource;
                        z6 = z2;
                        companion = modifier;
                        j5 = j;
                        j4 = j2;
                        i16 = i;
                        i17 = i6;
                    } else {
                        str3 = i21 != 0 ? Strings.desc_boton : str;
                        if ((i5 & 2) != 0) {
                            imageVector2 = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                            i6 &= -113;
                        } else {
                            imageVector2 = imageVector;
                        }
                        if ((i5 & 4) != 0) {
                            drawableResource3 = Drawable0_commonMainKt.getIcon_star(Res.drawable.INSTANCE);
                            i6 &= -897;
                        } else {
                            drawableResource3 = drawableResource;
                        }
                        if (i22 != 0) {
                            z3 = false;
                        }
                        z6 = i7 != 0 ? false : z2;
                        companion = i8 != 0 ? Modifier.INSTANCE : modifier;
                        long m8380getGray30d7_KjU = i9 != 0 ? ColorsApp.INSTANCE.m8380getGray30d7_KjU() : j;
                        long m8385getWhite0d7_KjU = i10 != 0 ? ColorsApp.INSTANCE.m8385getWhite0d7_KjU() : j2;
                        i16 = i11 != 0 ? 0 : i;
                        i17 = i6;
                        if (i12 != 0) {
                            j5 = m8380getGray30d7_KjU;
                            j4 = m8385getWhite0d7_KjU;
                            i18 = 16;
                            startRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-737106442, i17, i13, "com.grupopakar.zapateriaspakarapp.ui.components.ButtonApp (Components.kt:474)");
                            }
                            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            Util util = Util.INSTANCE;
                            String str4 = str3;
                            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(companion, RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(i16))), j5, null, 2, null);
                            int i23 = i16;
                            z7 = (i13 & 14) == 4;
                            rememberedValue = startRestartGroup.rememberedValue();
                            if (!z7 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        Unit ButtonApp_QPuc2h0$lambda$73$lambda$72;
                                        ButtonApp_QPuc2h0$lambda$73$lambda$72 = ComponentsKt.ButtonApp_QPuc2h0$lambda$73$lambda$72(Function0.this);
                                        return ButtonApp_QPuc2h0$lambda$73$lambda$72;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                            }
                            Modifier onClick2 = util.onClick(m553backgroundbw27NRU$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, startRestartGroup, 54);
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                            currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, onClick2);
                            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                            long j6 = j5;
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            startRestartGroup.startReusableNode();
                            if (!startRestartGroup.getInserting()) {
                                startRestartGroup.createNode(constructor);
                            } else {
                                startRestartGroup.useNode();
                            }
                            m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                            }
                            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            if (z3) {
                                if (z6) {
                                    startRestartGroup.startReplaceGroup(11690721);
                                    float f = 8;
                                    IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(drawableResource3, startRestartGroup, (i17 >> 6) & 14), (String) null, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f)), j4, startRestartGroup, ((i17 >> 12) & 7168) | 432, 0);
                                } else {
                                    startRestartGroup.startReplaceGroup(-6017936);
                                }
                                startRestartGroup.endReplaceGroup();
                            } else {
                                startRestartGroup.startReplaceGroup(11446224);
                                float f2 = 8;
                                IconKt.m2260Iconww6aTOc(imageVector2, (String) null, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f2)), j4, startRestartGroup, ((i17 >> 3) & 14) | 432 | ((i17 >> 12) & 7168), 0);
                                startRestartGroup.endReplaceGroup();
                            }
                            TextKt.m2803Text4IGK_g(str4, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(i18)), j4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, (i17 & 14) | ((i17 >> 15) & 896), 0, 130552);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            startRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            str2 = str4;
                            drawableResource2 = drawableResource3;
                            z4 = z6;
                            z5 = z3;
                            i15 = i23;
                            j3 = j6;
                            Modifier modifier3 = companion;
                            i14 = i18;
                            modifier2 = modifier3;
                        } else {
                            j5 = m8380getGray30d7_KjU;
                            j4 = m8385getWhite0d7_KjU;
                        }
                    }
                    i18 = i2;
                    startRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Util util2 = Util.INSTANCE;
                    String str42 = str3;
                    Modifier m553backgroundbw27NRU$default2 = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(companion, RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(i16))), j5, null, 2, null);
                    int i232 = i16;
                    if ((i13 & 14) == 4) {
                    }
                    rememberedValue = startRestartGroup.rememberedValue();
                    if (!z7) {
                    }
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit ButtonApp_QPuc2h0$lambda$73$lambda$72;
                            ButtonApp_QPuc2h0$lambda$73$lambda$72 = ComponentsKt.ButtonApp_QPuc2h0$lambda$73$lambda$72(Function0.this);
                            return ButtonApp_QPuc2h0$lambda$73$lambda$72;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                    Modifier onClick22 = util2.onClick(m553backgroundbw27NRU$default2, null, (Function0) rememberedValue, startRestartGroup, 3072, 1);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(center2, centerVertically2, startRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, onClick22);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    long j62 = j5;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    }
                    startRestartGroup.startReusableNode();
                    if (!startRestartGroup.getInserting()) {
                    }
                    m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                    Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!m3792constructorimpl.getInserting()) {
                    }
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash2);
                    Updater.m3799setimpl(m3792constructorimpl, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    if (z3) {
                    }
                    TextKt.m2803Text4IGK_g(str42, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(i18)), j4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, (i17 & 14) | ((i17 >> 15) & 896), 0, 130552);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                    }
                    str2 = str42;
                    drawableResource2 = drawableResource3;
                    z4 = z6;
                    z5 = z3;
                    i15 = i232;
                    j3 = j62;
                    Modifier modifier32 = companion;
                    i14 = i18;
                    modifier2 = modifier32;
                } else {
                    startRestartGroup.skipToGroupEnd();
                    str2 = str;
                    imageVector2 = imageVector;
                    drawableResource2 = drawableResource;
                    z4 = z2;
                    modifier2 = modifier;
                    j3 = j;
                    j4 = j2;
                    i14 = i2;
                    z5 = z3;
                    i15 = i;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final String str5 = str2;
                    final ImageVector imageVector3 = imageVector2;
                    final long j7 = j3;
                    final long j8 = j4;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ButtonApp_QPuc2h0$lambda$75;
                            ButtonApp_QPuc2h0$lambda$75 = ComponentsKt.ButtonApp_QPuc2h0$lambda$75(str5, imageVector3, drawableResource2, z5, z4, modifier2, j7, j8, i15, i14, onClick, i3, i4, i5, (Composer) obj, ((Integer) obj2).intValue());
                            return ButtonApp_QPuc2h0$lambda$75;
                        }
                    });
                    return;
                }
                return;
            }
            i8 = i5 & 32;
            if (i8 != 0) {
            }
            i9 = i5 & 64;
            if (i9 != 0) {
            }
            i10 = i5 & 128;
            if (i10 != 0) {
            }
            i11 = i5 & 256;
            if (i11 != 0) {
            }
            i12 = i5 & 512;
            if (i12 != 0) {
            }
            if ((i4 & 6) == 0) {
            }
            if (startRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i13 & 3) != 2, i6 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        z3 = z;
        i7 = i5 & 16;
        if (i7 == 0) {
        }
        i8 = i5 & 32;
        if (i8 != 0) {
        }
        i9 = i5 & 64;
        if (i9 != 0) {
        }
        i10 = i5 & 128;
        if (i10 != 0) {
        }
        i11 = i5 & 256;
        if (i11 != 0) {
        }
        i12 = i5 & 512;
        if (i12 != 0) {
        }
        if ((i4 & 6) == 0) {
        }
        if (startRestartGroup.shouldExecute((i6 & 306783379) == 306783378 || (i13 & 3) != 2, i6 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonApp_QPuc2h0$lambda$73$lambda$72(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void NavigateButton(final Modifier modifier, final Function0<Unit> onClick, final ImageVector icon, final String texto, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(texto, "texto");
        Composer startRestartGroup = composer.startRestartGroup(-189304982);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(texto) ? 2048 : 1024;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-189304982, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigateButton (Components.kt:513)");
            }
            Util util = Util.INSTANCE;
            float f = 8;
            Modifier m3985shadows4CzXII$default = ShadowKt.m3985shadows4CzXII$default(PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(4)), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null);
            boolean z = (i3 & 112) == 32;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit NavigateButton$lambda$77$lambda$76;
                        NavigateButton$lambda$77$lambda$76 = ComponentsKt.NavigateButton$lambda$77$lambda$76(Function0.this);
                        return NavigateButton$lambda$77$lambda$76;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ShadowKt.m3985shadows4CzXII$default(util.onClick(m3985shadows4CzXII$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1), Dp.m7297constructorimpl(0), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0.0f, 1, null), null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentHeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f2 = 24;
            IconKt.m2260Iconww6aTOc(icon, (String) null, columnScopeInstance.align(SizeKt.m1077height3ABfNKs(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), Dp.m7297constructorimpl(f2)), Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), startRestartGroup, ((i3 >> 6) & 14) | 3120, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(texto, columnScopeInstance.align(SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null), Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 9) & 14) | 384, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda66
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigateButton$lambda$80;
                    NavigateButton$lambda$80 = ComponentsKt.NavigateButton$lambda$80(Modifier.this, onClick, icon, texto, i, (Composer) obj, ((Integer) obj2).intValue());
                    return NavigateButton$lambda$80;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigateButton$lambda$77$lambda$76(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void NavigateButton(final Modifier modifier, final Function0<Unit> onClick, final DrawableResource icon, final String texto, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(texto, "texto");
        Composer startRestartGroup = composer.startRestartGroup(1429920184);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(texto) ? 2048 : 1024;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1429920184, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.NavigateButton (Components.kt:551)");
            }
            Util util = Util.INSTANCE;
            float f = 8;
            Modifier m3985shadows4CzXII$default = ShadowKt.m3985shadows4CzXII$default(PaddingKt.m1044padding3ABfNKs(SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), null, false, 3, null), Dp.m7297constructorimpl(4)), Dp.m7297constructorimpl(f), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null);
            boolean z = (i3 & 112) == 32;
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit NavigateButton$lambda$82$lambda$81;
                        NavigateButton$lambda$82$lambda$81 = ComponentsKt.NavigateButton$lambda$82$lambda$81(Function0.this);
                        return NavigateButton$lambda$82$lambda$81;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ShadowKt.m3985shadows4CzXII$default(util.onClick(m3985shadows4CzXII$default, null, (Function0) rememberedValue, startRestartGroup, 3072, 1), Dp.m7297constructorimpl(0), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)), false, 0L, 0L, 28, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier wrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 0.0f, 1, null), null, false, 3, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, wrapContentHeight$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f2 = 24;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(icon, startRestartGroup, (i3 >> 6) & 14), (String) null, columnScopeInstance.align(SizeKt.m1077height3ABfNKs(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), Dp.m7297constructorimpl(f2)), Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), startRestartGroup, 3120, 0);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(texto, columnScopeInstance.align(SizeKt.wrapContentWidth$default(Modifier.INSTANCE, null, false, 3, null), Alignment.INSTANCE.getCenterHorizontally()), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 9) & 14) | 384, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit NavigateButton$lambda$85;
                    NavigateButton$lambda$85 = ComponentsKt.NavigateButton$lambda$85(Modifier.this, onClick, icon, texto, i, (Composer) obj, ((Integer) obj2).intValue());
                    return NavigateButton$lambda$85;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NavigateButton$lambda$82$lambda$81(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void EnvioGratis(final String texto, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Composer startRestartGroup = composer.startRestartGroup(-1247070139);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(texto) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1247070139, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.EnvioGratis (Components.kt:585)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 4;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE), startRestartGroup, 0), (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(28)), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), startRestartGroup, 3504, 0);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), startRestartGroup, 6);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(texto, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i2 & 14) | 432, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit EnvioGratis$lambda$87;
                    EnvioGratis$lambda$87 = ComponentsKt.EnvioGratis$lambda$87(texto, i, (Composer) obj, ((Integer) obj2).intValue());
                    return EnvioGratis$lambda$87;
                }
            });
        }
    }

    /* renamed from: CintilloCard-RPmYEkk, reason: not valid java name */
    public static final void m8435CintilloCardRPmYEkk(final String texto, final long j, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Composer startRestartGroup = composer.startRestartGroup(1087325593);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(texto) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1087325593, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CintilloCard (Components.kt:603)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 4;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_local_shipping(Res.drawable.INSTANCE), startRestartGroup, 0), (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(28)), Dp.m7297constructorimpl(f)), j, startRestartGroup, ((i3 << 6) & 7168) | 432, 0);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), startRestartGroup, 6);
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(texto, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 48 | ((i3 << 3) & 896), 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CintilloCard_RPmYEkk$lambda$89;
                    CintilloCard_RPmYEkk$lambda$89 = ComponentsKt.CintilloCard_RPmYEkk$lambda$89(texto, j, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CintilloCard_RPmYEkk$lambda$89;
                }
            });
        }
    }

    public static final void TxClick(final ImageVector imageVector, final String texto, Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-341931401);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && startRestartGroup.changed(imageVector)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(texto) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    imageVector = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                    i3 &= -15;
                }
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-341931401, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxClick (Components.kt:626)");
            }
            m8434CardContainercf5BqRc(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), 0L, ComposableLambdaKt.rememberComposableLambda(79337219, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TxClick$lambda$93;
                    TxClick$lambda$93 = ComponentsKt.TxClick$lambda$93(Function0.this, imageVector, texto, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TxClick$lambda$93;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        final ImageVector imageVector2 = imageVector;
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TxClick$lambda$94;
                    TxClick$lambda$94 = ComponentsKt.TxClick$lambda$94(ImageVector.this, texto, modifier2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TxClick$lambda$94;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$93(final Function0 function0, ImageVector imageVector, String str, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(79337219, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxClick.<anonymous> (Components.kt:628)");
            }
            Util util = Util.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null);
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TxClick$lambda$93$lambda$91$lambda$90;
                        TxClick$lambda$93$lambda$91$lambda$90 = ComponentsKt.TxClick$lambda$93$lambda$91$lambda$90(Function0.this);
                        return TxClick$lambda$93$lambda$91$lambda$90;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier onClick = util.onClick(fillMaxWidth$default, null, (Function0) rememberedValue, composer, 3078, 1);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, onClick);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 8;
            IconKt.m2260Iconww6aTOc(imageVector, (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(32)), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), composer, 3504, 0);
            TextKt.m2803Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f)), 1.0f, false, 2, null), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$93$lambda$91$lambda$90(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void TxClick(final DrawableResource drawableResource, final String texto, Modifier modifier, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-115530583);
        if ((i & 6) == 0) {
            i3 = (((i2 & 1) == 0 && startRestartGroup.changed(drawableResource)) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(texto) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(onClick) ? 2048 : 1024;
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.startDefaults();
            if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                if ((i2 & 1) != 0) {
                    drawableResource = Drawable0_commonMainKt.getIcon_star(Res.drawable.INSTANCE);
                    i3 &= -15;
                }
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
            } else {
                startRestartGroup.skipToGroupEnd();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            }
            startRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-115530583, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxClick (Components.kt:655)");
            }
            m8434CardContainercf5BqRc(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Alignment.INSTANCE.getCenterStart(), 0L, ComposableLambdaKt.rememberComposableLambda(-1701900387, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit TxClick$lambda$98;
                    TxClick$lambda$98 = ComponentsKt.TxClick$lambda$98(Function0.this, drawableResource, texto, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return TxClick$lambda$98;
                }
            }, startRestartGroup, 54), startRestartGroup, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        final DrawableResource drawableResource2 = drawableResource;
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TxClick$lambda$99;
                    TxClick$lambda$99 = ComponentsKt.TxClick$lambda$99(DrawableResource.this, texto, modifier2, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return TxClick$lambda$99;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$98(final Function0 function0, DrawableResource drawableResource, String str, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1701900387, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxClick.<anonymous> (Components.kt:657)");
            }
            Util util = Util.INSTANCE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null);
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TxClick$lambda$98$lambda$96$lambda$95;
                        TxClick$lambda$98$lambda$96$lambda$95 = ComponentsKt.TxClick$lambda$98$lambda$96$lambda$95(Function0.this);
                        return TxClick$lambda$98$lambda$96$lambda$95;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Modifier onClick = util.onClick(fillMaxWidth$default, null, (Function0) rememberedValue, composer, 3078, 1);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, onClick);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 8;
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(drawableResource, composer, 0), (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(32)), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), composer, 3504, 0);
            TextKt.m2803Text4IGK_g(str, RowScope.weight$default(rowScopeInstance, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f)), 1.0f, false, 2, null), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 384, 0, 131064);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxClick$lambda$98$lambda$96$lambda$95(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e0  */
    /* renamed from: TxsClick-F3jc4pk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8438TxsClickF3jc4pk(ImageVector imageVector, long j, final String texto, long j2, String str, long j3, String str2, long j4, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        long j5;
        int i5;
        String str3;
        int i6;
        int i7;
        int i8;
        Composer composer2;
        final ImageVector imageVector2;
        long j6;
        final long j7;
        final long j8;
        final String str4;
        final long j9;
        final String str5;
        ScopeUpdateScope endRestartGroup;
        ImageVector imageVector3;
        long j10;
        ImageVector imageVector4;
        String str6;
        String str7;
        long j11;
        long j12;
        int i9;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(1423825157);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0 && startRestartGroup.changed(imageVector)) {
                i9 = 4;
                i3 = i9 | i;
            }
            i9 = 2;
            i3 = i9 | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(j) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(texto) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 3072) == 0) {
                j5 = j2;
                i3 |= startRestartGroup.changed(j5) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    str3 = str;
                    i3 |= startRestartGroup.changed(str3) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        i3 |= startRestartGroup.changed(j3) ? 131072 : 65536;
                    }
                    i7 = i2 & 64;
                    if (i7 == 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        i3 |= startRestartGroup.changed(str2) ? 1048576 : 524288;
                    }
                    i8 = i2 & 128;
                    if (i8 == 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        i3 |= startRestartGroup.changed(j4) ? 8388608 : 4194304;
                    }
                    if ((i & 100663296) == 0) {
                        i3 |= startRestartGroup.changedInstance(onClick) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                    }
                    if (!startRestartGroup.shouldExecute((i3 & 38347923) == 38347922, i3 & 1)) {
                        startRestartGroup.startDefaults();
                        if ((i & 1) != 0 && !startRestartGroup.getDefaultsInvalid()) {
                            startRestartGroup.skipToGroupEnd();
                            if ((i2 & 1) != 0) {
                                i3 &= -15;
                            }
                            imageVector4 = imageVector;
                            j6 = j;
                            j11 = j3;
                            str6 = str2;
                            j10 = j4;
                            j12 = j5;
                        } else {
                            if ((i2 & 1) != 0) {
                                imageVector3 = InfoKt.getInfo(Icons.INSTANCE.getDefault());
                                i3 &= -15;
                            } else {
                                imageVector3 = imageVector;
                            }
                            long m8380getGray30d7_KjU = i10 != 0 ? ColorsApp.INSTANCE.m8380getGray30d7_KjU() : j;
                            long m8380getGray30d7_KjU2 = i4 != 0 ? ColorsApp.INSTANCE.m8380getGray30d7_KjU() : j5;
                            if (i5 != 0) {
                                str3 = "";
                            }
                            long m8375getBluePrimary0d7_KjU = i6 != 0 ? ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU() : j3;
                            String str8 = i7 == 0 ? str2 : "";
                            if (i8 == 0) {
                                j10 = j4;
                                imageVector4 = imageVector3;
                                str6 = str8;
                                str7 = str3;
                                j11 = m8375getBluePrimary0d7_KjU;
                                j6 = m8380getGray30d7_KjU;
                                j12 = m8380getGray30d7_KjU2;
                                startRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1423825157, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxsClick (Components.kt:689)");
                                }
                                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                                Alignment centerStart = Alignment.INSTANCE.getCenterStart();
                                final ImageVector imageVector5 = imageVector4;
                                final long j13 = j6;
                                final long j14 = j12;
                                final String str9 = str7;
                                final long j15 = j11;
                                final String str10 = str6;
                                final long j16 = j10;
                                Function3 function3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        Unit TxsClick_F3jc4pk$lambda$103;
                                        TxsClick_F3jc4pk$lambda$103 = ComponentsKt.TxsClick_F3jc4pk$lambda$103(ImageVector.this, j13, texto, j14, str9, j15, str10, onClick, j16, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                        return TxsClick_F3jc4pk$lambda$103;
                                    }
                                };
                                composer2 = startRestartGroup;
                                m8434CardContainercf5BqRc(fillMaxWidth$default, centerStart, 0L, ComposableLambdaKt.rememberComposableLambda(-307599215, true, function3, composer2, 54), composer2, 3126, 4);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                imageVector2 = imageVector4;
                                j8 = j12;
                                str4 = str7;
                                j9 = j11;
                                str5 = str6;
                                j7 = j10;
                            } else {
                                imageVector4 = imageVector3;
                                str6 = str8;
                                j11 = m8375getBluePrimary0d7_KjU;
                                j10 = ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU();
                                j6 = m8380getGray30d7_KjU;
                                j12 = m8380getGray30d7_KjU2;
                            }
                        }
                        str7 = str3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment centerStart2 = Alignment.INSTANCE.getCenterStart();
                        final ImageVector imageVector52 = imageVector4;
                        final long j132 = j6;
                        final long j142 = j12;
                        final String str92 = str7;
                        final long j152 = j11;
                        final String str102 = str6;
                        final long j162 = j10;
                        Function3 function32 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit TxsClick_F3jc4pk$lambda$103;
                                TxsClick_F3jc4pk$lambda$103 = ComponentsKt.TxsClick_F3jc4pk$lambda$103(ImageVector.this, j132, texto, j142, str92, j152, str102, onClick, j162, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return TxsClick_F3jc4pk$lambda$103;
                            }
                        };
                        composer2 = startRestartGroup;
                        m8434CardContainercf5BqRc(fillMaxWidth$default2, centerStart2, 0L, ComposableLambdaKt.rememberComposableLambda(-307599215, true, function32, composer2, 54), composer2, 3126, 4);
                        if (ComposerKt.isTraceInProgress()) {
                        }
                        imageVector2 = imageVector4;
                        j8 = j12;
                        str4 = str7;
                        j9 = j11;
                        str5 = str6;
                        j7 = j10;
                    } else {
                        composer2 = startRestartGroup;
                        composer2.skipToGroupEnd();
                        imageVector2 = imageVector;
                        j6 = j;
                        j7 = j4;
                        j8 = j5;
                        str4 = str3;
                        j9 = j3;
                        str5 = str2;
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                        final long j17 = j6;
                        endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                Unit TxsClick_F3jc4pk$lambda$104;
                                TxsClick_F3jc4pk$lambda$104 = ComponentsKt.TxsClick_F3jc4pk$lambda$104(ImageVector.this, j17, texto, j8, str4, j9, str5, j7, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                return TxsClick_F3jc4pk$lambda$104;
                            }
                        });
                        return;
                    }
                    return;
                }
                str3 = str;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                i7 = i2 & 64;
                if (i7 == 0) {
                }
                i8 = i2 & 128;
                if (i8 == 0) {
                }
                if ((i & 100663296) == 0) {
                }
                if (!startRestartGroup.shouldExecute((i3 & 38347923) == 38347922, i3 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            j5 = j2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            str3 = str;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            i7 = i2 & 64;
            if (i7 == 0) {
            }
            i8 = i2 & 128;
            if (i8 == 0) {
            }
            if ((i & 100663296) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 38347923) == 38347922, i3 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        if ((i & 384) == 0) {
        }
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        j5 = j2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        str3 = str;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        i7 = i2 & 64;
        if (i7 == 0) {
        }
        i8 = i2 & 128;
        if (i8 == 0) {
        }
        if ((i & 100663296) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 38347923) == 38347922, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxsClick_F3jc4pk$lambda$103(ImageVector imageVector, long j, String str, long j2, String str2, long j3, String str3, final Function0 function0, long j4, BoxScope CardContainer, Composer composer, int i) {
        Composer composer2;
        int i2;
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-307599215, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TxsClick.<anonymous> (Components.kt:691)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(Modifier.INSTANCE, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null), 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            float f = 8;
            IconKt.m2260Iconww6aTOc(imageVector, (String) null, PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(32)), Dp.m7297constructorimpl(f)), j, composer, 432, 0);
            float f2 = 0;
            TextKt.m2803Text4IGK_g(str, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f)), j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 48, 0, 131064);
            if (str2.length() > 0) {
                composer.startReplaceGroup(-406024649);
                TextKt.m2803Text4IGK_g(str2, RowScope.weight$default(rowScopeInstance, PaddingKt.m1047paddingqDBjuR0(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f)), 1.0f, false, 2, null), j3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7186getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 130552);
                composer.endReplaceGroup();
                composer2 = composer;
                i2 = -430057523;
            } else {
                composer2 = composer;
                i2 = -430057523;
                composer2.startReplaceGroup(-430057523);
                composer.endReplaceGroup();
            }
            if (str3.length() > 0) {
                composer2.startReplaceGroup(-405671249);
                Util util = Util.INSTANCE;
                Modifier weight$default = RowScope.weight$default(rowScopeInstance, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f)), 1.0f, false, 2, null);
                boolean changed = composer2.changed(function0);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit TxsClick_F3jc4pk$lambda$103$lambda$102$lambda$101$lambda$100;
                            TxsClick_F3jc4pk$lambda$103$lambda$102$lambda$101$lambda$100 = ComponentsKt.TxsClick_F3jc4pk$lambda$103$lambda$102$lambda$101$lambda$100(Function0.this);
                            return TxsClick_F3jc4pk$lambda$103$lambda$102$lambda$101$lambda$100;
                        }
                    };
                    composer2.updateRememberedValue(rememberedValue);
                }
                TextKt.m2803Text4IGK_g(str3, util.onClick(weight$default, null, (Function0) rememberedValue, composer, 3072, 1), j4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 0, 130552);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(i2);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TxsClick_F3jc4pk$lambda$103$lambda$102$lambda$101$lambda$100(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0049  */
    /* renamed from: FrameTx-iJQMabo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8436FrameTxiJQMabo(final String texto, long j, Composer composer, final int i, final int i2) {
        int i3;
        long j2;
        int i4;
        Composer composer2;
        final long j3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(texto, "texto");
        Composer startRestartGroup = composer.startRestartGroup(1439033094);
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changed(texto) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            j2 = j;
            i3 |= startRestartGroup.changed(j2) ? 32 : 16;
            i4 = i3;
            if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                j3 = j2;
            } else {
                long m8385getWhite0d7_KjU = i5 != 0 ? ColorsApp.INSTANCE.m8385getWhite0d7_KjU() : j2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1439033094, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.FrameTx (Components.kt:735)");
                }
                composer2 = startRestartGroup;
                TextKt.m2803Text4IGK_g(texto, PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.wrapContentSize$default(Modifier.INSTANCE, null, false, 3, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(12))), m8385getWhite0d7_KjU, null, 2, null), Dp.m7297constructorimpl(4)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i4 & 14) | 3456, 0, 131056);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                j3 = m8385getWhite0d7_KjU;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit FrameTx_iJQMabo$lambda$105;
                        FrameTx_iJQMabo$lambda$105 = ComponentsKt.FrameTx_iJQMabo$lambda$105(texto, j3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return FrameTx_iJQMabo$lambda$105;
                    }
                });
                return;
            }
            return;
        }
        j2 = j;
        i4 = i3;
        if (startRestartGroup.shouldExecute((i4 & 19) == 18, i4 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    public static final void CalendarField(final boolean z, final String dd, final String mm, final String aaaa, final Function0<Unit> onDismiss, final Function1<? super Long, Unit> onDateSelected, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(dd, "dd");
        Intrinsics.checkNotNullParameter(mm, "mm");
        Intrinsics.checkNotNullParameter(aaaa, "aaaa");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onDateSelected, "onDateSelected");
        Composer startRestartGroup = composer.startRestartGroup(-456334367);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(dd) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(mm) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(aaaa) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changedInstance(onDismiss) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(onDateSelected) ? 131072 : 65536;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-456334367, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CalendarField (Components.kt:754)");
            }
            boolean z2 = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                Long l = null;
                try {
                    if (dd.length() > 0 && mm.length() > 0 && aaaa.length() > 0) {
                        l = Long.valueOf(TimeZoneKt.atStartOfDayIn(new LocalDate(Integer.parseInt(aaaa), Integer.parseInt(mm), Integer.parseInt(dd)), TimeZone.INSTANCE.getUTC()).toEpochMilliseconds());
                    }
                } catch (Exception unused) {
                }
                rememberedValue = l;
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final DatePickerState m2142rememberDatePickerStateEU0dCGE = DatePickerKt.m2142rememberDatePickerStateEU0dCGE((Long) rememberedValue, null, null, 0, null, startRestartGroup, 0, 30);
            if (z) {
                startRestartGroup.startReplaceGroup(-1084891083);
                DatePickerDialog_androidKt.m2134DatePickerDialogGmEhDVc(onDismiss, ComposableLambdaKt.rememberComposableLambda(-1506774764, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CalendarField$lambda$109;
                        CalendarField$lambda$109 = ComponentsKt.CalendarField$lambda$109(Function1.this, m2142rememberDatePickerStateEU0dCGE, (Composer) obj, ((Integer) obj2).intValue());
                        return CalendarField$lambda$109;
                    }
                }, startRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-900999982, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit CalendarField$lambda$110;
                        CalendarField$lambda$110 = ComponentsKt.CalendarField$lambda$110(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                        return CalendarField$lambda$110;
                    }
                }, startRestartGroup, 54), null, 0.0f, ColorsApp.INSTANCE.getDatePickerColors(startRestartGroup, 6), null, ComposableLambdaKt.rememberComposableLambda(1373772957, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit CalendarField$lambda$111;
                        CalendarField$lambda$111 = ComponentsKt.CalendarField$lambda$111(DatePickerState.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return CalendarField$lambda$111;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 12) & 14) | 100666416, 180);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(-1110691391);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda42
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit CalendarField$lambda$112;
                    CalendarField$lambda$112 = ComponentsKt.CalendarField$lambda$112(z, dd, mm, aaaa, onDismiss, onDateSelected, i, (Composer) obj, ((Integer) obj2).intValue());
                    return CalendarField$lambda$112;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CalendarField$lambda$109$lambda$108$lambda$107(Function1 function1, DatePickerState datePickerState) {
        function1.invoke(datePickerState.getSelectedDateMillis());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CalendarField$lambda$110(Function0 function0, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-900999982, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CalendarField.<anonymous> (Components.kt:782)");
            }
            ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ComponentsKt.INSTANCE.m8440getLambda$1602831435$composeApp_release(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CalendarField$lambda$111(DatePickerState datePickerState, ColumnScope DatePickerDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1373772957, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CalendarField.<anonymous> (Components.kt:788)");
            }
            DatePickerKt.DatePicker(datePickerState, null, null, null, null, false, ColorsApp.INSTANCE.getDatePickerColors(composer, 6), composer, 0, 62);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021c  */
    /* renamed from: InputTxOutline-3o8ze2Q, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8437InputTxOutline3o8ze2Q(boolean z, final String value, final Function1<? super String, Unit> onValueChange, String str, Function2<? super Composer, ? super Integer, Unit> function2, int i, boolean z2, boolean z3, boolean z4, Function0<Unit> function0, boolean z5, Modifier modifier, int i2, boolean z6, int i3, KeyboardActions keyboardActions, VisualTransformation visualTransformation, Composer composer, final int i4, final int i5, final int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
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
        Composer composer2;
        final boolean z7;
        final String str2;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        final int i23;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        final Function0<Unit> function02;
        final boolean z11;
        final Modifier modifier2;
        final int i24;
        final boolean z12;
        final int i25;
        final KeyboardActions keyboardActions2;
        final VisualTransformation visualTransformation2;
        ScopeUpdateScope endRestartGroup;
        final Function0<Unit> function03;
        boolean z13;
        VisualTransformation visualTransformation3;
        ComposableLambda composableLambda;
        ComposableLambda rememberComposableLambda;
        KeyboardActions keyboardActions3;
        boolean z14;
        Object rememberedValue;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Composer startRestartGroup = composer.startRestartGroup(-1466594228);
        int i26 = i6 & 1;
        if (i26 != 0) {
            i7 = i4 | 6;
        } else if ((i4 & 6) == 0) {
            i7 = (startRestartGroup.changed(z) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= startRestartGroup.changed(value) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= startRestartGroup.changedInstance(onValueChange) ? 256 : 128;
        }
        int i27 = i6 & 8;
        if (i27 != 0) {
            i7 |= 3072;
        } else if ((i4 & 3072) == 0) {
            i7 |= startRestartGroup.changed(str) ? 2048 : 1024;
            i8 = i6 & 16;
            if (i8 == 0) {
                i7 |= 24576;
            } else if ((i4 & 24576) == 0) {
                i7 |= startRestartGroup.changedInstance(function2) ? 16384 : 8192;
                i9 = i6 & 32;
                if (i9 != 0) {
                    i7 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i4 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    i7 |= startRestartGroup.changed(i) ? 131072 : 65536;
                }
                i10 = i6 & 64;
                if (i10 != 0) {
                    i7 |= 1572864;
                } else if ((i4 & 1572864) == 0) {
                    i7 |= startRestartGroup.changed(z2) ? 1048576 : 524288;
                }
                i11 = i6 & 128;
                if (i11 != 0) {
                    i7 |= 12582912;
                } else if ((i4 & 12582912) == 0) {
                    i7 |= startRestartGroup.changed(z3) ? 8388608 : 4194304;
                }
                i12 = i6 & 256;
                if (i12 != 0) {
                    i7 |= 100663296;
                } else if ((i4 & 100663296) == 0) {
                    i7 |= startRestartGroup.changed(z4) ? AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL : 33554432;
                }
                i13 = i6 & 512;
                if (i13 != 0) {
                    i7 |= 805306368;
                } else if ((i4 & 805306368) == 0) {
                    i7 |= startRestartGroup.changedInstance(function0) ? 536870912 : 268435456;
                }
                i14 = i6 & 1024;
                if (i14 != 0) {
                    i15 = i5 | 6;
                } else if ((i5 & 6) == 0) {
                    i15 = i5 | (startRestartGroup.changed(z5) ? 4 : 2);
                } else {
                    i15 = i5;
                }
                i16 = i6 & 2048;
                if (i16 != 0) {
                    i15 |= 48;
                } else if ((i5 & 48) == 0) {
                    i15 |= startRestartGroup.changed(modifier) ? 32 : 16;
                }
                i17 = i15;
                i18 = i6 & 4096;
                if (i18 != 0) {
                    i17 |= 384;
                } else if ((i5 & 384) == 0) {
                    i17 |= startRestartGroup.changed(i2) ? 256 : 128;
                    i19 = i6 & 8192;
                    if (i19 == 0) {
                        i17 |= 3072;
                    } else if ((i5 & 3072) == 0) {
                        i17 |= startRestartGroup.changed(z6) ? 2048 : 1024;
                        i20 = i6 & 16384;
                        if (i20 != 0) {
                            i17 |= 24576;
                        } else if ((i5 & 24576) == 0) {
                            i17 |= startRestartGroup.changed(i3) ? 16384 : 8192;
                            i21 = i6 & 32768;
                            if (i21 == 0) {
                                i17 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                            } else if ((i5 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                                i17 |= startRestartGroup.changed(keyboardActions) ? 131072 : 65536;
                            }
                            i22 = i6 & 65536;
                            if (i22 == 0) {
                                i17 |= 1572864;
                            } else if ((i5 & 1572864) == 0) {
                                i17 |= startRestartGroup.changed(visualTransformation) ? 1048576 : 524288;
                            }
                            if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
                                composer2 = startRestartGroup;
                                composer2.skipToGroupEnd();
                                z7 = z;
                                str2 = str;
                                function22 = function2;
                                i23 = i;
                                z8 = z2;
                                z9 = z3;
                                z10 = z4;
                                function02 = function0;
                                z11 = z5;
                                modifier2 = modifier;
                                i24 = i2;
                                z12 = z6;
                                i25 = i3;
                                keyboardActions2 = keyboardActions;
                                visualTransformation2 = visualTransformation;
                            } else {
                                boolean z15 = i26 != 0 ? true : z;
                                final String str3 = i27 != 0 ? "" : str;
                                Function2<? super Composer, ? super Integer, Unit> function23 = i8 != 0 ? null : function2;
                                int m7001getTextPjHm6EE = i9 != 0 ? KeyboardType.INSTANCE.m7001getTextPjHm6EE() : i;
                                boolean z16 = i10 != 0 ? false : z2;
                                boolean z17 = i11 != 0 ? false : z3;
                                boolean z18 = i12 != 0 ? false : z4;
                                if (i13 != 0) {
                                    Object rememberedValue2 = startRestartGroup.rememberedValue();
                                    if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda70
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                Unit unit;
                                                unit = Unit.INSTANCE;
                                                return unit;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue2);
                                    }
                                    function03 = (Function0) rememberedValue2;
                                } else {
                                    function03 = function0;
                                }
                                boolean z19 = i14 != 0 ? true : z5;
                                Modifier modifier3 = i16 != 0 ? Modifier.INSTANCE : modifier;
                                final int i28 = i18 != 0 ? Integer.MAX_VALUE : i2;
                                final boolean z20 = i19 != 0 ? false : z6;
                                int m6941getDoneeUduSuo = i20 != 0 ? ImeAction.INSTANCE.m6941getDoneeUduSuo() : i3;
                                KeyboardActions keyboardActions4 = i21 != 0 ? null : keyboardActions;
                                VisualTransformation none = i22 != 0 ? VisualTransformation.INSTANCE.getNone() : visualTransformation;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1466594228, i7, i17, "com.grupopakar.zapateriaspakarapp.ui.components.InputTxOutline (Components.kt:812)");
                                }
                                Object rememberedValue3 = startRestartGroup.rememberedValue();
                                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                                    startRestartGroup.updateRememberedValue(rememberedValue3);
                                }
                                final MutableState mutableState = (MutableState) rememberedValue3;
                                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                                Object consume = startRestartGroup.consume(localFocusManager);
                                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                                final FocusManager focusManager = (FocusManager) consume;
                                if (!z16 || InputTxOutline_3o8ze2Q$lambda$116(mutableState)) {
                                    z13 = false;
                                    visualTransformation3 = none;
                                } else {
                                    z13 = false;
                                    visualTransformation3 = new PasswordVisualTransformation((char) 0, 1, null);
                                }
                                if (z16) {
                                    startRestartGroup.startReplaceGroup(1394686581);
                                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1142480976, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda71
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InputTxOutline_3o8ze2Q$lambda$120;
                                            InputTxOutline_3o8ze2Q$lambda$120 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$120(MutableState.this, (Composer) obj, ((Integer) obj2).intValue());
                                            return InputTxOutline_3o8ze2Q$lambda$120;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else if (z18) {
                                    startRestartGroup.startReplaceGroup(1395056690);
                                    rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(580819687, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda72
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InputTxOutline_3o8ze2Q$lambda$123;
                                            InputTxOutline_3o8ze2Q$lambda$123 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$123(Function0.this, (Composer) obj, ((Integer) obj2).intValue());
                                            return InputTxOutline_3o8ze2Q$lambda$123;
                                        }
                                    }, startRestartGroup, 54);
                                    startRestartGroup.endReplaceGroup();
                                } else {
                                    startRestartGroup.startReplaceGroup(1395355281);
                                    startRestartGroup.endReplaceGroup();
                                    composableLambda = null;
                                    Function2<? super Composer, ? super Integer, Unit> function24 = (z19 || function23 == null) ? null : function23;
                                    TextFieldColors m2784colors0hiis_0 = TextFieldDefaults.INSTANCE.m2784colors0hiis_0(0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, null, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 102457344, 14352816, 27648, 0, 3072, 2122081935, 4095);
                                    KeyboardOptions m1376copyINvB4aQ$default = KeyboardOptions.m1376copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, !z17 ? KeyboardType.INSTANCE.m6997getNumberPjHm6EE() : m7001getTextPjHm6EE, m6941getDoneeUduSuo, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (Object) null);
                                    if (keyboardActions4 != null) {
                                        startRestartGroup.startReplaceGroup(-647674487);
                                        boolean changedInstance = startRestartGroup.changedInstance(focusManager);
                                        Object rememberedValue4 = startRestartGroup.rememberedValue();
                                        if (changedInstance || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda73
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    Unit InputTxOutline_3o8ze2Q$lambda$125$lambda$124;
                                                    InputTxOutline_3o8ze2Q$lambda$125$lambda$124 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$125$lambda$124(FocusManager.this, (KeyboardActionScope) obj);
                                                    return InputTxOutline_3o8ze2Q$lambda$125$lambda$124;
                                                }
                                            };
                                            startRestartGroup.updateRememberedValue(rememberedValue4);
                                        }
                                        Function1 function1 = (Function1) rememberedValue4;
                                        boolean changedInstance2 = startRestartGroup.changedInstance(focusManager);
                                        Object rememberedValue5 = startRestartGroup.rememberedValue();
                                        if (changedInstance2 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                                            rememberedValue5 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda74
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj) {
                                                    Unit InputTxOutline_3o8ze2Q$lambda$127$lambda$126;
                                                    InputTxOutline_3o8ze2Q$lambda$127$lambda$126 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$127$lambda$126(FocusManager.this, (KeyboardActionScope) obj);
                                                    return InputTxOutline_3o8ze2Q$lambda$127$lambda$126;
                                                }
                                            };
                                            startRestartGroup.updateRememberedValue(rememberedValue5);
                                        }
                                        KeyboardActions keyboardActions5 = new KeyboardActions(function1, null, (Function1) rememberedValue5, null, null, null, 58, null);
                                        startRestartGroup.endReplaceGroup();
                                        keyboardActions3 = keyboardActions5;
                                    } else {
                                        startRestartGroup.startReplaceGroup(-647675076);
                                        startRestartGroup.endReplaceGroup();
                                        keyboardActions3 = keyboardActions4;
                                    }
                                    boolean z21 = ((i17 & 7168) != 2048 ? true : z13) | ((i17 & 896) != 256 ? true : z13);
                                    if ((i7 & 896) == 256) {
                                        z13 = true;
                                    }
                                    z14 = z21 | z13;
                                    rememberedValue = startRestartGroup.rememberedValue();
                                    if (!z14 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                                        rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda75
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                Unit InputTxOutline_3o8ze2Q$lambda$129$lambda$128;
                                                InputTxOutline_3o8ze2Q$lambda$129$lambda$128 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$129$lambda$128(i28, z20, onValueChange, (String) obj);
                                                return InputTxOutline_3o8ze2Q$lambda$129$lambda$128;
                                            }
                                        };
                                        startRestartGroup.updateRememberedValue(rememberedValue);
                                    }
                                    boolean z22 = z20;
                                    composer2 = startRestartGroup;
                                    Function0<Unit> function04 = function03;
                                    String str4 = str3;
                                    int i29 = i28;
                                    OutlinedTextFieldKt.OutlinedTextField(value, (Function1<? super String, Unit>) rememberedValue, modifier3, z15, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1419980134, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda76
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            Unit InputTxOutline_3o8ze2Q$lambda$130;
                                            InputTxOutline_3o8ze2Q$lambda$130 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$130(str3, (Composer) obj, ((Integer) obj2).intValue());
                                            return InputTxOutline_3o8ze2Q$lambda$130;
                                        }
                                    }, startRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, function24, (Function2<? super Composer, ? super Integer, Unit>) composableLambda, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, visualTransformation3, m1376copyINvB4aQ$default, keyboardActions3, true, 0, 0, (MutableInteractionSource) null, (Shape) null, m2784colors0hiis_0, composer2, ((i7 >> 3) & 14) | 1597440 | ((i17 << 3) & 896) | ((i7 << 9) & 7168), 12582912, 0, 3947680);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                    z12 = z22;
                                    function02 = function04;
                                    str2 = str4;
                                    i24 = i29;
                                    z7 = z15;
                                    function22 = function23;
                                    i23 = m7001getTextPjHm6EE;
                                    z8 = z16;
                                    z9 = z17;
                                    z10 = z18;
                                    z11 = z19;
                                    modifier2 = modifier3;
                                    i25 = m6941getDoneeUduSuo;
                                    keyboardActions2 = keyboardActions4;
                                    visualTransformation2 = none;
                                }
                                composableLambda = rememberComposableLambda;
                                if (z19) {
                                }
                                TextFieldColors m2784colors0hiis_02 = TextFieldDefaults.INSTANCE.m2784colors0hiis_0(0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, null, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, startRestartGroup, 102457344, 14352816, 27648, 0, 3072, 2122081935, 4095);
                                KeyboardOptions m1376copyINvB4aQ$default2 = KeyboardOptions.m1376copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, !z17 ? KeyboardType.INSTANCE.m6997getNumberPjHm6EE() : m7001getTextPjHm6EE, m6941getDoneeUduSuo, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 115, (Object) null);
                                if (keyboardActions4 != null) {
                                }
                                if ((i17 & 896) != 256) {
                                }
                                boolean z212 = ((i17 & 7168) != 2048 ? true : z13) | ((i17 & 896) != 256 ? true : z13);
                                if ((i7 & 896) == 256) {
                                }
                                z14 = z212 | z13;
                                rememberedValue = startRestartGroup.rememberedValue();
                                if (!z14) {
                                }
                                rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda75
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        Unit InputTxOutline_3o8ze2Q$lambda$129$lambda$128;
                                        InputTxOutline_3o8ze2Q$lambda$129$lambda$128 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$129$lambda$128(i28, z20, onValueChange, (String) obj);
                                        return InputTxOutline_3o8ze2Q$lambda$129$lambda$128;
                                    }
                                };
                                startRestartGroup.updateRememberedValue(rememberedValue);
                                boolean z222 = z20;
                                composer2 = startRestartGroup;
                                Function0<Unit> function042 = function03;
                                String str42 = str3;
                                int i292 = i28;
                                OutlinedTextFieldKt.OutlinedTextField(value, (Function1<? super String, Unit>) rememberedValue, modifier3, z15, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1419980134, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda76
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit InputTxOutline_3o8ze2Q$lambda$130;
                                        InputTxOutline_3o8ze2Q$lambda$130 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$130(str3, (Composer) obj, ((Integer) obj2).intValue());
                                        return InputTxOutline_3o8ze2Q$lambda$130;
                                    }
                                }, startRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, function24, (Function2<? super Composer, ? super Integer, Unit>) composableLambda, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, visualTransformation3, m1376copyINvB4aQ$default2, keyboardActions3, true, 0, 0, (MutableInteractionSource) null, (Shape) null, m2784colors0hiis_02, composer2, ((i7 >> 3) & 14) | 1597440 | ((i17 << 3) & 896) | ((i7 << 9) & 7168), 12582912, 0, 3947680);
                                if (ComposerKt.isTraceInProgress()) {
                                }
                                z12 = z222;
                                function02 = function042;
                                str2 = str42;
                                i24 = i292;
                                z7 = z15;
                                function22 = function23;
                                i23 = m7001getTextPjHm6EE;
                                z8 = z16;
                                z9 = z17;
                                z10 = z18;
                                z11 = z19;
                                modifier2 = modifier3;
                                i25 = m6941getDoneeUduSuo;
                                keyboardActions2 = keyboardActions4;
                                visualTransformation2 = none;
                            }
                            endRestartGroup = composer2.endRestartGroup();
                            if (endRestartGroup == null) {
                                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda78
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        Unit InputTxOutline_3o8ze2Q$lambda$131;
                                        InputTxOutline_3o8ze2Q$lambda$131 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$131(z7, value, onValueChange, str2, function22, i23, z8, z9, z10, function02, z11, modifier2, i24, z12, i25, keyboardActions2, visualTransformation2, i4, i5, i6, (Composer) obj, ((Integer) obj2).intValue());
                                        return InputTxOutline_3o8ze2Q$lambda$131;
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i21 = i6 & 32768;
                        if (i21 == 0) {
                        }
                        i22 = i6 & 65536;
                        if (i22 == 0) {
                        }
                        if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
                        }
                        endRestartGroup = composer2.endRestartGroup();
                        if (endRestartGroup == null) {
                        }
                    }
                    i20 = i6 & 16384;
                    if (i20 != 0) {
                    }
                    i21 = i6 & 32768;
                    if (i21 == 0) {
                    }
                    i22 = i6 & 65536;
                    if (i22 == 0) {
                    }
                    if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
                    }
                    endRestartGroup = composer2.endRestartGroup();
                    if (endRestartGroup == null) {
                    }
                }
                i19 = i6 & 8192;
                if (i19 == 0) {
                }
                i20 = i6 & 16384;
                if (i20 != 0) {
                }
                i21 = i6 & 32768;
                if (i21 == 0) {
                }
                i22 = i6 & 65536;
                if (i22 == 0) {
                }
                if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup == null) {
                }
            }
            i9 = i6 & 32;
            if (i9 != 0) {
            }
            i10 = i6 & 64;
            if (i10 != 0) {
            }
            i11 = i6 & 128;
            if (i11 != 0) {
            }
            i12 = i6 & 256;
            if (i12 != 0) {
            }
            i13 = i6 & 512;
            if (i13 != 0) {
            }
            i14 = i6 & 1024;
            if (i14 != 0) {
            }
            i16 = i6 & 2048;
            if (i16 != 0) {
            }
            i17 = i15;
            i18 = i6 & 4096;
            if (i18 != 0) {
            }
            i19 = i6 & 8192;
            if (i19 == 0) {
            }
            i20 = i6 & 16384;
            if (i20 != 0) {
            }
            i21 = i6 & 32768;
            if (i21 == 0) {
            }
            i22 = i6 & 65536;
            if (i22 == 0) {
            }
            if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
            }
        }
        i8 = i6 & 16;
        if (i8 == 0) {
        }
        i9 = i6 & 32;
        if (i9 != 0) {
        }
        i10 = i6 & 64;
        if (i10 != 0) {
        }
        i11 = i6 & 128;
        if (i11 != 0) {
        }
        i12 = i6 & 256;
        if (i12 != 0) {
        }
        i13 = i6 & 512;
        if (i13 != 0) {
        }
        i14 = i6 & 1024;
        if (i14 != 0) {
        }
        i16 = i6 & 2048;
        if (i16 != 0) {
        }
        i17 = i15;
        i18 = i6 & 4096;
        if (i18 != 0) {
        }
        i19 = i6 & 8192;
        if (i19 == 0) {
        }
        i20 = i6 & 16384;
        if (i20 != 0) {
        }
        i21 = i6 & 32768;
        if (i21 == 0) {
        }
        i22 = i6 & 65536;
        if (i22 == 0) {
        }
        if (startRestartGroup.shouldExecute((i7 & 306783379) == 306783378 || (599187 & i17) != 599186, i7 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final boolean InputTxOutline_3o8ze2Q$lambda$116(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void InputTxOutline_3o8ze2Q$lambda$117(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$120(final MutableState mutableState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1142480976, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.InputTxOutline.<anonymous> (Components.kt:824)");
            }
            Painter painterResource = ImageResourcesKt.painterResource(InputTxOutline_3o8ze2Q$lambda$116(mutableState) ? Drawable0_commonMainKt.getIcon_visibility_off(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getIcon_visibility(Res.drawable.INSTANCE), composer, 0);
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InputTxOutline_3o8ze2Q$lambda$120$lambda$119$lambda$118;
                        InputTxOutline_3o8ze2Q$lambda$120$lambda$119$lambda$118 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$120$lambda$119$lambda$118(MutableState.this);
                        return InputTxOutline_3o8ze2Q$lambda$120$lambda$119$lambda$118;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            IconKt.m2259Iconww6aTOc(painterResource, (String) null, util.onClick(companion, null, (Function0) rememberedValue, composer, 3462, 1), 0L, composer, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$120$lambda$119$lambda$118(MutableState mutableState) {
        InputTxOutline_3o8ze2Q$lambda$117(mutableState, !InputTxOutline_3o8ze2Q$lambda$116(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$123(final Function0 function0, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(580819687, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.InputTxOutline.<anonymous> (Components.kt:835)");
            }
            Painter painterResource = ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_camera(Res.drawable.INSTANCE), composer, 0);
            Util util = Util.INSTANCE;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean changed = composer.changed(function0);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit InputTxOutline_3o8ze2Q$lambda$123$lambda$122$lambda$121;
                        InputTxOutline_3o8ze2Q$lambda$123$lambda$122$lambda$121 = ComponentsKt.InputTxOutline_3o8ze2Q$lambda$123$lambda$122$lambda$121(Function0.this);
                        return InputTxOutline_3o8ze2Q$lambda$123$lambda$122$lambda$121;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            IconKt.m2259Iconww6aTOc(painterResource, (String) null, util.onClick(companion, null, (Function0) rememberedValue, composer, 3078, 1), 0L, composer, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$123$lambda$122$lambda$121(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$129$lambda$128(int i, boolean z, Function1 function1, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (newValue.length() > i) {
            newValue = StringsKt.take(newValue, i);
        }
        if (z) {
            newValue = newValue.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(newValue, "toUpperCase(...)");
        }
        function1.invoke(Util.INSTANCE.sanitizeInputText(newValue));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$130(String str, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1419980134, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.InputTxOutline.<anonymous> (Components.kt:864)");
            }
            TextKt.m2803Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7233getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 3120, 120830);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$127$lambda$126(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        focusManager.mo4006moveFocus3ESFkO8(FocusDirection.INSTANCE.m3997getDowndhqQ8s());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InputTxOutline_3o8ze2Q$lambda$125$lambda$124(FocusManager focusManager, KeyboardActionScope KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        FocusManager.clearFocus$default(focusManager, false, 1, null);
        return Unit.INSTANCE;
    }

    public static final void TotalCard(final double d, final Function0<Unit> onVaciar, final Function0<Unit> onPagar, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        String str;
        String str2;
        String str3;
        boolean z;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        float f;
        String str9;
        Composer composer3;
        Intrinsics.checkNotNullParameter(onVaciar, "onVaciar");
        Intrinsics.checkNotNullParameter(onPagar, "onPagar");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-1126790927);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(d) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onVaciar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(onPagar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126790927, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.TotalCard (Components.kt:897)");
            }
            double d2 = (PurchaseModel.INSTANCE.getTypeSend().length() <= 0 || !Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio) || d >= 500.0d) ? d : d + 70.0d;
            State<Float> animateFloatAsState = AnimateAsStateKt.animateFloatAsState((float) d, AnimationSpecKt.tween$default(ServiceStarter.ERROR_UNKNOWN, 0, null, 6, null), 0.0f, null, null, startRestartGroup, 48, 28);
            double d3 = d2;
            State<Float> animateFloatAsState2 = AnimateAsStateKt.animateFloatAsState((float) d3, AnimationSpecKt.tween$default(ServiceStarter.ERROR_UNKNOWN, 0, null, 6, null), 0.0f, null, null, startRestartGroup, 48, 28);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            MutableState mutableState = (MutableState) rememberedValue;
            Double valueOf = Double.valueOf(d);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            ComponentsKt$TotalCard$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
            if (z2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new ComponentsKt$TotalCard$1$1(d, mutableState, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, i4);
            float f2 = 16;
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 0.0f, 0.0f, 12, null)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), startRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m553backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (PurchaseModel.INSTANCE.getTypeSend().length() > 0 && Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                startRestartGroup.startReplaceGroup(1876167623);
                if (d < 500.0d) {
                    startRestartGroup.startReplaceGroup(1876159749);
                    float f3 = 8;
                    str4 = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                    str5 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    str6 = "C101@5232L9:Row.kt#2w3rfo";
                    ProgressBarSendFree(TotalCard$lambda$135(mutableState), PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, Dp.m7297constructorimpl(f3), Dp.m7297constructorimpl(f3), Dp.m7297constructorimpl(f3), 0.0f, 8, null), startRestartGroup, 0, 0);
                    TextKt.m2803Text4IGK_g(StringsKt.replace$default(Strings.lb_add_envio_gratis, "%s", Util.toPrecio$default(Util.INSTANCE, 500.0d - d, null, 1, null), false, 4, (Object) null), PaddingKt.m1044padding3ABfNKs(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f3), 0.0f, 2, null), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f3))), ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), null, 2, null), Dp.m7297constructorimpl(f3)), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 384, 0, 130552);
                    startRestartGroup.endReplaceGroup();
                    startRestartGroup = startRestartGroup;
                } else {
                    str4 = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                    str5 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                    str6 = "C101@5232L9:Row.kt#2w3rfo";
                    startRestartGroup.startReplaceGroup(1844913051);
                    startRestartGroup.endReplaceGroup();
                }
                float f4 = 8;
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f4));
                String str10 = str4;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, str10);
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), startRestartGroup, 0);
                String str11 = str5;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, str11);
                int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1044padding3ABfNKs);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor2);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                    m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                    m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                }
                Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                String str12 = str6;
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, str12);
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                if (d >= d3) {
                    startRestartGroup.startReplaceGroup(-351327489);
                    str7 = str11;
                    str8 = str10;
                    f = f4;
                    str9 = str12;
                    z = true;
                    composer3 = startRestartGroup;
                    TextKt.m2803Text4IGK_g(Strings.lb_compra_envio_gratis, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 438, 0, 130552);
                    composer3.endReplaceGroup();
                } else {
                    str7 = str11;
                    str8 = str10;
                    f = f4;
                    str9 = str12;
                    composer3 = startRestartGroup;
                    z = true;
                    startRestartGroup.startReplaceGroup(-351029548);
                    TextKt.m2803Text4IGK_g(Strings.lb_costo_envio, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7186getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 390, 0, 130552);
                    TextKt.m2803Text4IGK_g(Util.toPrecio$default(Util.INSTANCE, 70.0d, null, 1, null), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer3, 196992, 0, 130520);
                    composer3.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Modifier m1044padding3ABfNKs2 = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f));
                composer2 = composer3;
                String str13 = str8;
                ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str13);
                MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
                String str14 = str7;
                ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str14);
                int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs2);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor3);
                } else {
                    composer2.useNode();
                }
                Composer m3792constructorimpl3 = Updater.m3792constructorimpl(composer2);
                Updater.m3799setimpl(m3792constructorimpl3, rowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl3.getInserting() || !Intrinsics.areEqual(m3792constructorimpl3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                    m3792constructorimpl3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                    m3792constructorimpl3.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
                }
                Updater.m3799setimpl(m3792constructorimpl3, materializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                str3 = str9;
                ComposerKt.sourceInformationMarkerStart(composer2, -407735110, str3);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                str2 = str14;
                str = str13;
                TextKt.m2803Text4IGK_g(Strings.lb_subtotal, RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7186getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 390, 0, 130552);
                TextKt.m2803Text4IGK_g(Util.toPrecio$default(Util.INSTANCE, TotalCard$lambda$132(animateFloatAsState), null, 1, null), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, 196992, 0, 130520);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
            } else {
                str = "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo";
                str2 = "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh";
                str3 = "C101@5232L9:Row.kt#2w3rfo";
                composer2 = startRestartGroup;
                z = true;
                composer2.startReplaceGroup(1844913051);
            }
            composer2.endReplaceGroup();
            float f5 = 8;
            Modifier m1044padding3ABfNKs3 = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f5));
            String str15 = str;
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str15);
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            String str16 = str2;
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str16);
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs3);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor4);
            } else {
                composer2.useNode();
            }
            Composer m3792constructorimpl4 = Updater.m3792constructorimpl(composer2);
            Updater.m3799setimpl(m3792constructorimpl4, rowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl4.getInserting() || !Intrinsics.areEqual(m3792constructorimpl4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                m3792constructorimpl4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                m3792constructorimpl4.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.m3799setimpl(m3792constructorimpl4, materializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, str3);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            Composer composer4 = composer2;
            TextKt.m2803Text4IGK_g(Strings.lb_total, RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7186getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 3462, 0, 130544);
            TextKt.m2803Text4IGK_g(Util.toPrecio$default(Util.INSTANCE, TotalCard$lambda$133(animateFloatAsState2), null, 1, null), RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer4, 200064, 0, 130512);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier m1044padding3ABfNKs4 = PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f5));
            ComposerKt.sourceInformationMarkerStart(composer2, 693286680, str15);
            MeasurePolicy rowMeasurePolicy4 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, str16);
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer2, m1044padding3ABfNKs4);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor5);
            } else {
                composer2.useNode();
            }
            Composer m3792constructorimpl5 = Updater.m3792constructorimpl(composer2);
            Updater.m3799setimpl(m3792constructorimpl5, rowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl5.getInserting() || !Intrinsics.areEqual(m3792constructorimpl5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                m3792constructorimpl5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                m3792constructorimpl5.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.m3799setimpl(m3792constructorimpl5, materializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, -407735110, str3);
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ImageVector delete = DeleteKt.getDelete(Icons.INSTANCE.getDefault());
            Modifier weight$default = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            long m8380getGray30d7_KjU = ColorsApp.INSTANCE.m8380getGray30d7_KjU();
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean z3 = (i3 & 112) == 32 ? z : false;
            Object rememberedValue3 = composer2.rememberedValue();
            if (z3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TotalCard$lambda$146$lambda$145$lambda$142$lambda$141;
                        TotalCard$lambda$146$lambda$145$lambda$142$lambda$141 = ComponentsKt.TotalCard$lambda$146$lambda$145$lambda$142$lambda$141(Function0.this);
                        return TotalCard$lambda$146$lambda$145$lambda$142$lambda$141;
                    }
                };
                composer2.updateRememberedValue(rememberedValue3);
            }
            boolean z4 = false;
            m8431ButtonAppQPuc2h0(Strings.accion_vaciar_bolsa, delete, null, true, false, weight$default, m8380getGray30d7_KjU, m8385getWhite0d7_KjU, 0, 0, (Function0) rememberedValue3, composer2, 14158854, 0, 788);
            SpacerKt.Spacer(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f5)), composer2, 6);
            Modifier weight$default2 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            long m8373getBlackPrimary0d7_KjU = ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU();
            long m8385getWhite0d7_KjU2 = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            if ((i3 & 896) == 256) {
                z4 = z;
            }
            Object rememberedValue4 = composer2.rememberedValue();
            if (z4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda59
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit TotalCard$lambda$146$lambda$145$lambda$144$lambda$143;
                        TotalCard$lambda$146$lambda$145$lambda$144$lambda$143 = ComponentsKt.TotalCard$lambda$146$lambda$145$lambda$144$lambda$143(Function0.this);
                        return TotalCard$lambda$146$lambda$145$lambda$144$lambda$143;
                    }
                };
                composer2.updateRememberedValue(rememberedValue4);
            }
            m8431ButtonAppQPuc2h0(Strings.accion_pagar, null, null, false, false, weight$default2, m8373getBlackPrimary0d7_KjU, m8385getWhite0d7_KjU2, 0, 0, (Function0) rememberedValue4, composer2, 14155782, 0, 798);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TotalCard$lambda$147;
                    TotalCard$lambda$147 = ComponentsKt.TotalCard$lambda$147(d, onVaciar, onPagar, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TotalCard$lambda$147;
                }
            });
        }
    }

    private static final double TotalCard$lambda$135(MutableState<Double> mutableState) {
        return mutableState.getValue().doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TotalCard$lambda$136(MutableState<Double> mutableState, double d) {
        mutableState.setValue(Double.valueOf(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalCard$lambda$146$lambda$145$lambda$142$lambda$141(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TotalCard$lambda$146$lambda$145$lambda$144$lambda$143(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v3 */
    public static final void RatingStars(final int i, final Function1<? super Integer, Unit> onRatingSelected, Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(onRatingSelected, "onRatingSelected");
        Composer startRestartGroup = composer.startRestartGroup(1760581667);
        if ((i2 & 6) == 0) {
            i3 = (startRestartGroup.changed(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= startRestartGroup.changedInstance(onRatingSelected) ? 32 : 16;
        }
        int i4 = i3;
        boolean z = 0;
        if (!startRestartGroup.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1760581667, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.RatingStars (Components.kt:1032)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(i), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, centerVertically, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            startRestartGroup.startReplaceGroup(-1263462846);
            final int i5 = 1;
            while (i5 < 6) {
                Painter painterResource = ImageResourcesKt.painterResource(i5 <= RatingStars$lambda$149(mutableState) ? Drawable0_commonMainKt.getIcon_star_filled(Res.drawable.INSTANCE) : Drawable0_commonMainKt.getIcon_star(Res.drawable.INSTANCE), startRestartGroup, z);
                Util util = Util.INSTANCE;
                Modifier m1044padding3ABfNKs = PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(40)), Dp.m7297constructorimpl(4));
                boolean changed = startRestartGroup.changed(i5) | ((i4 & 112) == 32 ? true : z);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit RatingStars$lambda$153$lambda$152$lambda$151;
                            RatingStars$lambda$153$lambda$152$lambda$151 = ComponentsKt.RatingStars$lambda$153$lambda$152$lambda$151(i5, onRatingSelected, mutableState);
                            return RatingStars$lambda$153$lambda$152$lambda$151;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                IconKt.m2259Iconww6aTOc(painterResource, (String) null, util.onClick(m1044padding3ABfNKs, null, (Function0) rememberedValue2, startRestartGroup, 3078, 1), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), startRestartGroup, 3120, 0);
                i5++;
                z = z;
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit RatingStars$lambda$154;
                    RatingStars$lambda$154 = ComponentsKt.RatingStars$lambda$154(i, onRatingSelected, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return RatingStars$lambda$154;
                }
            });
        }
    }

    private static final int RatingStars$lambda$149(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    private static final void RatingStars$lambda$150(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RatingStars$lambda$153$lambda$152$lambda$151(int i, Function1 function1, MutableState mutableState) {
        RatingStars$lambda$150(mutableState, i);
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void LoadImage(final String url, int i, Function0<Unit> function0, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        Function0<Unit> function02;
        int i7;
        final Function0<Unit> function03;
        ScopeUpdateScope endRestartGroup;
        boolean z;
        Modifier m1091size3ABfNKs;
        Modifier modifier;
        Intrinsics.checkNotNullParameter(url, "url");
        Composer startRestartGroup = composer.startRestartGroup(417151258);
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(url) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i8 = i3 & 2;
        if (i8 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 = i;
            i4 |= startRestartGroup.changed(i5) ? 32 : 16;
            i6 = i3 & 4;
            if (i6 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                function02 = function0;
                i4 |= startRestartGroup.changedInstance(function02) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    i7 = i5;
                    function03 = function02;
                } else {
                    int i9 = i8 != 0 ? 0 : i5;
                    Function0<Unit> function04 = i6 != 0 ? null : function02;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(417151258, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.LoadImage (Components.kt:1061)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object consume = startRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    final Function0<Unit> function05 = function04;
                    int i10 = i9;
                    boolean z2 = false;
                    AsyncImagePainter m8028rememberAsyncImagePainterMqRF_0 = SingletonAsyncImagePainterKt.m8028rememberAsyncImagePainterMqRF_0(ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume).data(url), true).build(), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_loading(Res.drawable.INSTANCE), startRestartGroup, 0), ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_warning(Res.drawable.INSTANCE), startRestartGroup, 0), null, null, null, null, null, 0, startRestartGroup, 0, 504);
                    ContentScale fillBounds = ContentScale.INSTANCE.getFillBounds();
                    startRestartGroup.startReplaceGroup(1450421499);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    i7 = i10;
                    if (i7 == 0) {
                        z = true;
                        m1091size3ABfNKs = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                    } else {
                        z = true;
                        m1091size3ABfNKs = SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(i7));
                    }
                    Modifier then = companion.then(m1091size3ABfNKs);
                    if (function05 != null) {
                        startRestartGroup.startReplaceGroup(235058934);
                        Util util = Util.INSTANCE;
                        if ((i4 & 896) == 256) {
                            z2 = z;
                        }
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (z2 || rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit LoadImage$lambda$157$lambda$156$lambda$155;
                                    LoadImage$lambda$157$lambda$156$lambda$155 = ComponentsKt.LoadImage$lambda$157$lambda$156$lambda$155(Function0.this);
                                    return LoadImage$lambda$157$lambda$156$lambda$155;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        Modifier onClick = util.onClick(then, null, (Function0) rememberedValue, startRestartGroup, 3072, 1);
                        startRestartGroup.endReplaceGroup();
                        modifier = onClick;
                    } else {
                        startRestartGroup.startReplaceGroup(235133644);
                        startRestartGroup.endReplaceGroup();
                        modifier = then;
                    }
                    startRestartGroup.endReplaceGroup();
                    function03 = function05;
                    ImageKt.Image(m8028rememberAsyncImagePainterMqRF_0, (String) null, modifier, (Alignment) null, fillBounds, 0.0f, (ColorFilter) null, startRestartGroup, 24624, LocationRequestCompat.QUALITY_LOW_POWER);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final int i11 = i7;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit LoadImage$lambda$158;
                            LoadImage$lambda$158 = ComponentsKt.LoadImage$lambda$158(url, i11, function03, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return LoadImage$lambda$158;
                        }
                    });
                    return;
                }
                return;
            }
            function02 = function0;
            if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        i5 = i;
        i6 = i3 & 4;
        if (i6 == 0) {
        }
        function02 = function0;
        if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadImage$lambda$157$lambda$156$lambda$155(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProgressBarSendFree(final double d, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        Composer startRestartGroup = composer.startRestartGroup(-80014481);
        if ((i & 6) == 0) {
            i3 = i | (startRestartGroup.changed(d) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-80014481, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProgressBarSendFree (Components.kt:1089)");
                }
                Modifier m1077height3ABfNKs = SizeKt.m1077height3ABfNKs(modifier4, Dp.m7297constructorimpl(24));
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1077height3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                boolean z = (i3 & 14) == 4;
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float ProgressBarSendFree$lambda$163$lambda$160$lambda$159;
                            ProgressBarSendFree$lambda$163$lambda$160$lambda$159 = ComponentsKt.ProgressBarSendFree$lambda$163$lambda$160$lambda$159(d);
                            return Float.valueOf(ProgressBarSendFree$lambda$163$lambda$160$lambda$159);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                Function0 function0 = (Function0) rememberedValue;
                Modifier clip = ClipKt.clip(SizeKt.m1077height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(16)), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(4)));
                long m8381getGreen0d7_KjU = ColorsApp.INSTANCE.m8381getGreen0d7_KjU();
                long m4349copywmQWz5c$default = Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8381getGreen0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null);
                float m7297constructorimpl = Dp.m7297constructorimpl(0);
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit ProgressBarSendFree$lambda$163$lambda$162$lambda$161;
                            ProgressBarSendFree$lambda$163$lambda$162$lambda$161 = ComponentsKt.ProgressBarSendFree$lambda$163$lambda$162$lambda$161((DrawScope) obj);
                            return ProgressBarSendFree$lambda$163$lambda$162$lambda$161;
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                Modifier modifier5 = modifier4;
                ProgressIndicatorKt.m2481LinearProgressIndicatorGJbTh5U(function0, clip, m8381getGreen0d7_KjU, m4349copywmQWz5c$default, 0, m7297constructorimpl, (Function1) rememberedValue2, startRestartGroup, 1772928, 16);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                startRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ProgressBarSendFree$lambda$164;
                        ProgressBarSendFree$lambda$164 = ComponentsKt.ProgressBarSendFree$lambda$164(d, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ProgressBarSendFree$lambda$164;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ProgressBarSendFree$lambda$163$lambda$160$lambda$159(double d) {
        return (float) RangesKt.coerceIn(d, AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressBarSendFree$lambda$163$lambda$162$lambda$161(DrawScope LinearProgressIndicator) {
        Intrinsics.checkNotNullParameter(LinearProgressIndicator, "$this$LinearProgressIndicator");
        return Unit.INSTANCE;
    }

    public static final void AnimatedTypingDots(final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer startRestartGroup = composer.startRestartGroup(-1020766389);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (startRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1020766389, i2, -1, "com.grupopakar.zapateriaspakarapp.ui.components.AnimatedTypingDots (Components.kt:1106)");
            }
            if (z) {
                startRestartGroup.startReplaceGroup(-1282940623);
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                MutableState mutableState = (MutableState) rememberedValue;
                List listOf = CollectionsKt.listOf((Object[]) new String[]{".", "..", "...", ""});
                Unit unit = Unit.INSTANCE;
                ComponentsKt$AnimatedTypingDots$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = new ComponentsKt$AnimatedTypingDots$1$1(listOf, mutableState, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                TextKt.m2803Text4IGK_g(Strings.lb_escribiendo + AnimatedTypingDots$lambda$166(mutableState), PaddingKt.m1046paddingVpY3zN4$default(SizeKt.wrapContentHeight$default(Modifier.INSTANCE, null, false, 3, null), Dp.m7297constructorimpl(8), 0.0f, 2, null), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, 3504, 0, 130544);
                startRestartGroup.endReplaceGroup();
                composer2 = startRestartGroup;
            } else {
                composer2 = startRestartGroup;
                composer2.startReplaceGroup(-1320182473);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda80
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit AnimatedTypingDots$lambda$169;
                    AnimatedTypingDots$lambda$169 = ComponentsKt.AnimatedTypingDots$lambda$169(z, i, (Composer) obj, ((Integer) obj2).intValue());
                    return AnimatedTypingDots$lambda$169;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String AnimatedTypingDots$lambda$166(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ProgressBar(final Modifier modifier, String str, int i, Composer composer, final int i2, final int i3) {
        int i4;
        String str2;
        int i5;
        int i6;
        String str3;
        final int i7;
        ScopeUpdateScope endRestartGroup;
        int i8;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(598661138);
        if ((i2 & 6) == 0) {
            i4 = (startRestartGroup.changed(modifier) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= startRestartGroup.changed(str2) ? 32 : 16;
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else if ((i2 & 384) == 0) {
                i6 = i;
                i4 |= startRestartGroup.changed(i6) ? 256 : 128;
                if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    i7 = i6;
                } else {
                    str3 = i9 != 0 ? "" : str2;
                    int i10 = i5 != 0 ? 40 : i6;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(598661138, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ProgressBar (Components.kt:1131)");
                    }
                    Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
                    MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxWidth$default);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                    Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                    CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, companion);
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor2);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
                    Updater.m3799setimpl(m3792constructorimpl2, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                        m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                        m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
                    }
                    Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -384672921, "C89@4556L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    ProgressIndicatorKt.m2477CircularProgressIndicatorLxG7B9w(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(i10)), ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), Dp.m7297constructorimpl(3), 0L, StrokeCap.INSTANCE.m4705getRoundKaPHkGw(), startRestartGroup, 432, 8);
                    if (str3.length() <= 0) {
                        i8 = i10;
                        startRestartGroup.startReplaceGroup(121858516);
                    } else {
                        startRestartGroup.startReplaceGroup(160185459);
                        i8 = i10;
                        TextKt.m2803Text4IGK_g(str3, (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, startRestartGroup, ((i4 >> 3) & 14) | 3072, 0, 130550);
                    }
                    startRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i7 = i8;
                }
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final String str4 = str3;
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit ProgressBar$lambda$172;
                            ProgressBar$lambda$172 = ComponentsKt.ProgressBar$lambda$172(Modifier.this, str4, i7, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            return ProgressBar$lambda$172;
                        }
                    });
                    return;
                }
                return;
            }
            i6 = i;
            if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        str2 = str;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        i6 = i;
        if (!startRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0065  */
    /* renamed from: ButtonBack-3IgeMak, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m8432ButtonBack3IgeMak(Modifier modifier, long j, final Function0<Unit> action, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        long j2;
        final Modifier modifier3;
        final long j3;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(action, "action");
        Composer startRestartGroup = composer.startRestartGroup(-1153239468);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (startRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            j2 = j;
            i3 |= startRestartGroup.changed(j2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(action) ? 256 : 128;
            }
            if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                j3 = j2;
            } else {
                Modifier modifier4 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                final long m8373getBlackPrimary0d7_KjU = i5 != 0 ? ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU() : j2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1153239468, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ButtonBack (Components.kt:1152)");
                }
                IconButtonKt.IconButton(action, PaddingKt.m1044padding3ABfNKs(modifier4, Dp.m7297constructorimpl(8)), false, null, null, ComposableLambdaKt.rememberComposableLambda(-676162191, true, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda61
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ButtonBack_3IgeMak$lambda$173;
                        ButtonBack_3IgeMak$lambda$173 = ComponentsKt.ButtonBack_3IgeMak$lambda$173(m8373getBlackPrimary0d7_KjU, (Composer) obj, ((Integer) obj2).intValue());
                        return ButtonBack_3IgeMak$lambda$173;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
                j3 = m8373getBlackPrimary0d7_KjU;
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ButtonBack_3IgeMak$lambda$174;
                        ButtonBack_3IgeMak$lambda$174 = ComponentsKt.ButtonBack_3IgeMak$lambda$174(Modifier.this, j3, action, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ButtonBack_3IgeMak$lambda$174;
                    }
                });
                return;
            }
            return;
        }
        j2 = j;
        if ((i & 384) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ButtonBack_3IgeMak$lambda$173(long j, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-676162191, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ButtonBack.<anonymous> (Components.kt:1157)");
            }
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_back(Res.drawable.INSTANCE), composer, 0), (String) null, (Modifier) null, j, composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void SearchbarAutoScroll(final List<String> texts, Modifier modifier, long j, final Function0<Unit> navigateSearch, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        int i5;
        Composer composer2;
        final Modifier modifier3;
        final long j2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(texts, "texts");
        Intrinsics.checkNotNullParameter(navigateSearch, "navigateSearch");
        Composer startRestartGroup = composer.startRestartGroup(-1210891145);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(texts) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(j) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changedInstance(navigateSearch) ? 2048 : 1024;
                }
                i5 = i3;
                if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
                    composer2 = startRestartGroup;
                    composer2.skipToGroupEnd();
                    modifier3 = modifier2;
                    j2 = j;
                } else {
                    Modifier modifier4 = i6 != 0 ? Modifier.INSTANCE : modifier2;
                    long j3 = i4 != 0 ? 2500L : j;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1210891145, i5, -1, "com.grupopakar.zapateriaspakarapp.ui.components.SearchbarAutoScroll (Components.kt:1171)");
                    }
                    Object rememberedValue = startRestartGroup.rememberedValue();
                    if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                        rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                        startRestartGroup.updateRememberedValue(rememberedValue);
                    }
                    MutableState mutableState = (MutableState) rememberedValue;
                    Unit unit = Unit.INSTANCE;
                    boolean changedInstance = ((i5 & 896) == 256) | startRestartGroup.changedInstance(texts);
                    ComponentsKt$SearchbarAutoScroll$1$1 rememberedValue2 = startRestartGroup.rememberedValue();
                    if (changedInstance || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue2 = new ComponentsKt$SearchbarAutoScroll$1$1(j3, texts, mutableState, null);
                        startRestartGroup.updateRememberedValue(rememberedValue2);
                    }
                    EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue2, startRestartGroup, 6);
                    Util util = Util.INSTANCE;
                    Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(modifier4, ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(16)));
                    boolean z = (i5 & 7168) == 2048;
                    Object rememberedValue3 = startRestartGroup.rememberedValue();
                    if (z || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda51
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Unit SearchbarAutoScroll$lambda$180$lambda$179;
                                SearchbarAutoScroll$lambda$180$lambda$179 = ComponentsKt.SearchbarAutoScroll$lambda$180$lambda$179(Function0.this);
                                return SearchbarAutoScroll$lambda$180$lambda$179;
                            }
                        };
                        startRestartGroup.updateRememberedValue(rememberedValue3);
                    }
                    Function0<Unit> function0 = (Function0) rememberedValue3;
                    Modifier modifier5 = modifier4;
                    composer2 = startRestartGroup;
                    Modifier onClick = util.onClick(m552backgroundbw27NRU, null, function0, startRestartGroup, 3072, 1);
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                    int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer2, onClick);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer m3792constructorimpl = Updater.m3792constructorimpl(composer2);
                    Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                        m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                        m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                    }
                    Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    IconKt.m2260Iconww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(4)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), composer2, 3504, 0);
                    String str = texts.get(SearchbarAutoScroll$lambda$176(mutableState));
                    Object rememberedValue4 = composer2.rememberedValue();
                    if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        rememberedValue4 = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda52
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                ContentTransform SearchbarAutoScroll$lambda$185$lambda$184$lambda$183;
                                SearchbarAutoScroll$lambda$185$lambda$184$lambda$183 = ComponentsKt.SearchbarAutoScroll$lambda$185$lambda$184$lambda$183((AnimatedContentTransitionScope) obj);
                                return SearchbarAutoScroll$lambda$185$lambda$184$lambda$183;
                            }
                        };
                        composer2.updateRememberedValue(rememberedValue4);
                    }
                    AnimatedContentKt.AnimatedContent(str, null, (Function1) rememberedValue4, null, "", null, ComposableSingletons$ComponentsKt.INSTANCE.m8441getLambda$1875848023$composeApp_release(), composer2, 1597824, 42);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    modifier3 = modifier5;
                    j2 = j3;
                }
                endRestartGroup = composer2.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda53
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit SearchbarAutoScroll$lambda$186;
                            SearchbarAutoScroll$lambda$186 = ComponentsKt.SearchbarAutoScroll$lambda$186(texts, modifier3, j2, navigateSearch, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return SearchbarAutoScroll$lambda$186;
                        }
                    });
                    return;
                }
                return;
            }
            if ((i & 3072) == 0) {
            }
            i5 = i3;
            if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        if ((i & 3072) == 0) {
        }
        i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 1171) != 1170, i5 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int SearchbarAutoScroll$lambda$176(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SearchbarAutoScroll$lambda$177(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SearchbarAutoScroll$lambda$180$lambda$179(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ContentTransform SearchbarAutoScroll$lambda$185$lambda$184$lambda$183(AnimatedContentTransitionScope AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.slideInVertically$default(null, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$181;
                SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$181 = ComponentsKt.SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$181(((Integer) obj).intValue());
                return Integer.valueOf(SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$181);
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null)), EnterExitTransitionKt.slideOutVertically$default(null, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$182;
                SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$182 = ComponentsKt.SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$182(((Integer) obj).intValue());
                return Integer.valueOf(SearchbarAutoScroll$lambda$185$lambda$184$lambda$183$lambda$182);
            }
        }, 1, null).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ContainerUrlWV(final String text, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        Composer composer2;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(-1175329794);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                Modifier modifier3 = i4 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1175329794, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ContainerUrlWV (Components.kt:1217)");
                }
                float f = 16;
                Modifier m552backgroundbw27NRU = BackgroundKt.m552backgroundbw27NRU(PaddingKt.m1048paddingqDBjuR0$default(modifier3, 0.0f, 0.0f, Dp.m7297constructorimpl(f), 0.0f, 11, null), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), RoundedCornerShapeKt.m1338RoundedCornerShape0680j_4(Dp.m7297constructorimpl(f)));
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
                CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m552backgroundbw27NRU);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
                if (!(startRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                startRestartGroup.startReusableNode();
                if (startRestartGroup.getInserting()) {
                    startRestartGroup.createNode(constructor);
                } else {
                    startRestartGroup.useNode();
                }
                Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
                Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                float f2 = 4;
                IconKt.m2260Iconww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), StringsKt.startsWith$default(text, ProxyConfig.MATCH_HTTPS, false, 2, (Object) null) ? ColorsApp.INSTANCE.m8381getGreen0d7_KjU() : ColorsApp.INSTANCE.m8378getGray10d7_KjU(), startRestartGroup, 432, 0);
                String str = text;
                if (str.length() == 0) {
                    str = Strings.lb_cargando_url;
                }
                composer2 = startRestartGroup;
                TextKt.m2803Text4IGK_g(str, PaddingKt.m1045paddingVpY3zN4(Modifier.INSTANCE, Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7233getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer2, 384, 1575984, 55288);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier2 = modifier3;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ContainerUrlWV$lambda$189;
                        ContainerUrlWV$lambda$189 = ComponentsKt.ContainerUrlWV$lambda$189(text, modifier2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ContainerUrlWV$lambda$189;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if (startRestartGroup.shouldExecute((i3 & 19) == 18, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final float ButtonRounted_nBX6wN0$lambda$3(State<Dp> state) {
        return state.getValue().m7311unboximpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocationBar$lambda$39(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String LocationBar$lambda$40(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CalendarField$lambda$109(final Function1 function1, final DatePickerState datePickerState, Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1506774764, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.CalendarField.<anonymous> (Components.kt:775)");
            }
            boolean changed = composer.changed(function1) | composer.changed(datePickerState);
            Object rememberedValue = composer.rememberedValue();
            if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit CalendarField$lambda$109$lambda$108$lambda$107;
                        CalendarField$lambda$109$lambda$108$lambda$107 = ComponentsKt.CalendarField$lambda$109$lambda$108$lambda$107(Function1.this, datePickerState);
                        return CalendarField$lambda$109$lambda$108$lambda$107;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ButtonKt.TextButton((Function0) rememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$ComponentsKt.INSTANCE.getLambda$2086361079$composeApp_release(), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final float TotalCard$lambda$132(State<Float> state) {
        return state.getValue().floatValue();
    }

    private static final float TotalCard$lambda$133(State<Float> state) {
        return state.getValue().floatValue();
    }
}
