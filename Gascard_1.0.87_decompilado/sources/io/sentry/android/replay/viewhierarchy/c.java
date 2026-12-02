package io.sentry.android.replay.viewhierarchy;

import G5.i;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import java.lang.reflect.Method;
import java.util.List;
import s5.C1677e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f9760a;

    /* renamed from: b, reason: collision with root package name */
    public static V0.a f9761b;

    public static List a(LayoutNode layoutNode) {
        Boolean bool = f9760a;
        Boolean bool2 = Boolean.FALSE;
        if (i.a(bool, bool2)) {
            return layoutNode.getChildren$ui();
        }
        if (i.a(bool, Boolean.TRUE)) {
            Method method = (Method) b().f4558L;
            i.c(method);
            Object invoke = method.invoke(layoutNode, null);
            i.d("null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>", invoke);
            return (List) invoke;
        }
        if (bool == null) {
            try {
                List children$ui = layoutNode.getChildren$ui();
                f9760a = bool2;
                return children$ui;
            } catch (NoSuchMethodError unused) {
                f9760a = Boolean.TRUE;
                Method method2 = (Method) b().f4558L;
                i.c(method2);
                Object invoke2 = method2.invoke(layoutNode, null);
                i.d("null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>", invoke2);
                return (List) invoke2;
            }
        }
        throw new C1677e();
    }

    public static V0.a b() {
        Method method;
        V0.a aVar = f9761b;
        if (aVar != null) {
            return aVar;
        }
        Method method2 = null;
        try {
            method = LayoutNode.class.getDeclaredMethod("getChildren$ui_release", null);
            method.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            method = null;
        }
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getOuterCoordinator$ui_release", null);
            declaredMethod.setAccessible(true);
            method2 = declaredMethod;
        } catch (NoSuchMethodException unused2) {
        }
        V0.a aVar2 = new V0.a(method, 28, method2);
        f9761b = aVar2;
        return aVar2;
    }

    public static boolean c(LayoutNode layoutNode) {
        i.f("node", layoutNode);
        Boolean bool = f9760a;
        Boolean bool2 = Boolean.FALSE;
        if (i.a(bool, bool2)) {
            return layoutNode.getOuterCoordinator$ui().isTransparent();
        }
        if (i.a(bool, Boolean.TRUE)) {
            Method method = (Method) b().f4559M;
            i.c(method);
            Object invoke = method.invoke(layoutNode, null);
            i.d("null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator", invoke);
            return ((NodeCoordinator) invoke).isTransparent();
        }
        if (bool == null) {
            try {
                boolean isTransparent = layoutNode.getOuterCoordinator$ui().isTransparent();
                f9760a = bool2;
                return isTransparent;
            } catch (NoSuchMethodError unused) {
                f9760a = Boolean.TRUE;
                Method method2 = (Method) b().f4559M;
                i.c(method2);
                Object invoke2 = method2.invoke(layoutNode, null);
                i.d("null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator", invoke2);
                return ((NodeCoordinator) invoke2).isTransparent();
            }
        }
        throw new C1677e();
    }
}
