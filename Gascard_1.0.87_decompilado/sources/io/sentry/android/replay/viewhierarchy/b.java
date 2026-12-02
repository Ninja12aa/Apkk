package io.sentry.android.replay.viewhierarchy;

import G5.i;
import O2.I7;
import android.view.View;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnit;
import io.sentry.ILogger;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.android.replay.v;
import io.sentry.k1;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import s5.EnumC1676d;
import t5.AbstractC1729h;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f9757a = I7.a(EnumC1676d.NONE, a.f9756H);

    /* renamed from: b, reason: collision with root package name */
    public static boolean f9758b;

    /* renamed from: c, reason: collision with root package name */
    public static WeakReference f9759c;

    public static h a(LayoutNode layoutNode, h hVar, boolean z3, k1 k1Var, ILogger iLogger) {
        LayoutCoordinates layoutCoordinates;
        boolean z4;
        boolean z6;
        boolean z7;
        boolean z8;
        Color color;
        TextUnit textUnit;
        io.sentry.android.replay.util.b bVar;
        TextLayoutInput layoutInput;
        TextStyle style;
        TextLayoutInput layoutInput2;
        TextStyle style2;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        Integer num = null;
        if (!layoutNode.isPlaced() || !layoutNode.isAttached()) {
            return null;
        }
        if (z3) {
            f9759c = new WeakReference(LayoutCoordinatesKt.findRootCoordinates(layoutNode.getCoordinates()));
        }
        LayoutCoordinates coordinates = layoutNode.getCoordinates();
        WeakReference weakReference = f9759c;
        if (weakReference != null) {
            layoutCoordinates = (LayoutCoordinates) weakReference.get();
        } else {
            layoutCoordinates = null;
        }
        Rect a6 = io.sentry.android.replay.util.h.a(coordinates, layoutCoordinates);
        boolean z9 = false;
        boolean z10 = true;
        try {
            SemanticsConfiguration d6 = d(layoutNode);
            if (!c.c(layoutNode) && ((d6 == null || !d6.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && a6.getBottom() - a6.getTop() > 0.0f && a6.getRight() - a6.getLeft() > 0.0f)) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((d6 != null && d6.contains(SemanticsActions.INSTANCE.getSetText())) || (d6 != null && d6.contains(SemanticsProperties.INSTANCE.getEditableText()))) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((d6 != null && d6.contains(SemanticsProperties.INSTANCE.getText())) || z6) {
                if (z4 && e(d6, false, k1Var)) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                ArrayList arrayList = new ArrayList();
                if (d6 != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(d6, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
                TextLayoutResult textLayoutResult = (TextLayoutResult) AbstractC1729h.o(arrayList);
                if (textLayoutResult != null && (layoutInput2 = textLayoutResult.getLayoutInput()) != null && (style2 = layoutInput2.getStyle()) != null) {
                    color = Color.box-impl(style2.getColor-0d7_KjU());
                } else {
                    color = null;
                }
                if (color != null && color.unbox-impl() == 16) {
                    color = io.sentry.android.replay.util.h.c(layoutNode);
                }
                if (textLayoutResult != null && (layoutInput = textLayoutResult.getLayoutInput()) != null && (style = layoutInput.getStyle()) != null) {
                    textUnit = TextUnit.box-impl(style.getFontSize-XSAIIZE());
                } else {
                    textUnit = null;
                }
                long j = TextUnit.Companion.getUnspecified-XSAIIZE();
                if (textUnit != null) {
                    z9 = TextUnit.equals-impl0(textUnit.unbox-impl(), j);
                }
                if (textLayoutResult != null && !z6 && !z9) {
                    bVar = new io.sentry.android.replay.util.b(textLayoutResult);
                } else {
                    bVar = null;
                }
                if (color != null) {
                    num = Integer.valueOf(ColorKt.toArgb-8_81llA(color.unbox-impl()) | (-16777216));
                }
                a6.getLeft();
                a6.getTop();
                return new g(bVar, num, 0, 0, layoutNode.getWidth(), layoutNode.getHeight(), hVar.f9768c, hVar, z8, z4, io.sentry.android.replay.util.h.d(a6));
            }
            Painter b6 = io.sentry.android.replay.util.h.b(layoutNode);
            if (b6 != null) {
                if (z4 && e(d6, true, k1Var)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                a6.getLeft();
                a6.getTop();
                int width = layoutNode.getWidth();
                int height = layoutNode.getHeight();
                float f2 = hVar.f9768c;
                if (z7) {
                    String name = b6.getClass().getName();
                    if (!O5.h.h(name, "Vector", false) && !O5.h.h(name, "Color", false) && !O5.h.h(name, "Brush", false)) {
                        z9 = true;
                    }
                }
                return new h(width, height, f2, hVar, z9, z4, io.sentry.android.replay.util.h.d(a6));
            }
            if (z4 && e(d6, false, k1Var)) {
                z9 = true;
            }
            a6.getLeft();
            a6.getTop();
            return new h(layoutNode.getWidth(), layoutNode.getHeight(), hVar.f9768c, hVar, z9, z4, io.sentry.android.replay.util.h.d(a6));
        } catch (Throwable th) {
            if (!f9758b) {
                f9758b = true;
                iLogger.C(SentryLevel.ERROR, th, "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.10.2.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it.", new Object[0]);
            }
            if (!"true".equalsIgnoreCase(System.getProperty("io.sentry.replay.compose.fail-fast"))) {
                a6.getLeft();
                a6.getTop();
                int width2 = layoutNode.getWidth();
                int height2 = layoutNode.getHeight();
                float f6 = hVar.f9768c;
                if (c.c(layoutNode) || a6.getBottom() - a6.getTop() <= 0.0f || a6.getRight() - a6.getLeft() <= 0.0f) {
                    z10 = false;
                }
                return new h(width2, height2, f6, hVar, true, z10, io.sentry.android.replay.util.h.d(a6));
            }
            throw th;
        }
    }

    public static boolean b(View view, h hVar, k1 k1Var, ILogger iLogger) {
        i.f(RRWebOptionsEvent.EVENT_TAG, k1Var);
        i.f(SentryEvent.JsonKeys.LOGGER, iLogger);
        O5.h.h(view.getClass().getName(), "AndroidComposeView", false);
        return false;
    }

    public static String c(boolean z3, SemanticsConfiguration semanticsConfiguration) {
        if (z3) {
            return k1.IMAGE_VIEW_CLASS_NAME;
        }
        if (semanticsConfiguration != null) {
            if (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getText()) || semanticsConfiguration.contains(SemanticsActions.INSTANCE.getSetText()) || semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getEditableText())) {
                return k1.TEXT_VIEW_CLASS_NAME;
            }
            return "android.view.View";
        }
        return "android.view.View";
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.Lazy] */
    public static final SemanticsConfiguration d(LayoutNode layoutNode) {
        i.f("node", layoutNode);
        try {
            return layoutNode.getSemanticsConfiguration();
        } catch (Throwable th) {
            ?? r12 = f9757a;
            if (((Method) r12.getValue()) != null) {
                Method method = (Method) r12.getValue();
                i.c(method);
                return (SemanticsConfiguration) method.invoke(layoutNode, null);
            }
            throw th;
        }
    }

    public static boolean e(SemanticsConfiguration semanticsConfiguration, boolean z3, k1 k1Var) {
        String str;
        if (semanticsConfiguration != null) {
            str = (String) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, v.f9734a);
        } else {
            str = null;
        }
        if (i.a(str, "unmask")) {
            k1Var.trackCustomMasking();
            return false;
        }
        if (i.a(str, "mask")) {
            k1Var.trackCustomMasking();
            return true;
        }
        String c6 = c(z3, semanticsConfiguration);
        if (k1Var.getUnmaskViewClasses().contains(c6)) {
            return false;
        }
        return k1Var.getMaskViewClasses().contains(c6);
    }

    public static void f(LayoutNode layoutNode, h hVar, boolean z3, k1 k1Var, ILogger iLogger) {
        List a6 = c.a(layoutNode);
        if (a6.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(a6.size());
        int size = a6.size();
        for (int i6 = 0; i6 < size; i6++) {
            LayoutNode layoutNode2 = (LayoutNode) a6.get(i6);
            h a7 = a(layoutNode2, hVar, z3, k1Var, iLogger);
            if (a7 != null) {
                arrayList.add(a7);
                f(layoutNode2, a7, false, k1Var, iLogger);
            }
        }
        hVar.f9772g = arrayList;
    }
}
