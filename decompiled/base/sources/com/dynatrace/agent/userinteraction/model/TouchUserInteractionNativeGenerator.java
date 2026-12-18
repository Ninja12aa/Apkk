package com.dynatrace.agent.userinteraction.model;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.dynatrace.agent.userinteraction.model.UiElement;
import com.dynatrace.agent.userinteraction.util.UserInteractionMaskingValidator;
import com.dynatrace.agent.userinteraction.util.UserInteractionUtilKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TouchUserInteractionNativeGenerator.kt */
/* loaded from: classes.dex */
public final class TouchUserInteractionNativeGenerator {
    private static final Companion Companion = new Companion(null);
    private final UserInteractionMaskingValidator maskingValidator;

    public TouchUserInteractionNativeGenerator(UserInteractionMaskingValidator maskingValidator) {
        Intrinsics.checkNotNullParameter(maskingValidator, "maskingValidator");
        this.maskingValidator = maskingValidator;
    }

    public final TouchUserInteraction generate$com_dynatrace_agent_release(List touchList, ViewGroup rootView, View view) {
        Intrinsics.checkNotNullParameter(touchList, "touchList");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        TouchEvent touchEvent = (TouchEvent) CollectionsKt.lastOrNull(touchList);
        if (touchEvent == null) {
            return null;
        }
        View findTopView = UserInteractionUtilKt.findTopView(rootView, (int) touchEvent.getX(), (int) touchEvent.getY());
        ArrayList arrayList = new ArrayList();
        for (Object obj : touchList) {
            if (((TouchEvent) obj).getAction() == TouchAction.MOVE) {
                arrayList.add(obj);
            }
        }
        List filterDistantTouches$default = TouchEventKt.filterDistantTouches$default(arrayList, 0, 1, null);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : touchList) {
            TouchEvent touchEvent2 = (TouchEvent) obj2;
            if (touchEvent2.getAction() != TouchAction.MOVE || filterDistantTouches$default.contains(touchEvent2)) {
                arrayList2.add(obj2);
            }
        }
        return new TouchUserInteraction(arrayList2, getUiElement(findTopView), view != null ? getUiElement(view) : null);
    }

    private final UiElement getUiElement(View view) {
        return new UiElement(getViewName(view), CollectionsKt.listOf(getClassName(view)), getUIElementId(view));
    }

    private final String getUIElementId(View view) {
        String hierarchyPath = getHierarchyPath(view);
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        Integer valueOf = viewGroup != null ? Integer.valueOf(viewGroup.indexOfChild(view)) : null;
        String viewId = getViewId(view);
        if (viewId.length() == 0 || valueOf == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(hierarchyPath);
            sb.append('/');
            sb.append(getClassName(view));
            sb.append('[');
            sb.append(valueOf != null ? valueOf.intValue() : 0);
            sb.append(']');
            return sb.toString();
        }
        return StringsKt.substringBeforeLast$default(hierarchyPath, "/", null, 2, null) + '/' + viewId + '[' + valueOf + ']';
    }

    private final String getViewId(View view) {
        try {
            String resourceName = view.getResources().getResourceName(view.getId());
            Intrinsics.checkNotNull(resourceName);
            return StringsKt.contains$default((CharSequence) resourceName, (CharSequence) ":id/", false, 2, (Object) null) ? StringsKt.substringAfter$default(resourceName, ":id/", (String) null, 2, (Object) null) : resourceName;
        } catch (Resources.NotFoundException unused) {
            if (view.getContentDescription() != null) {
                return view.getContentDescription().toString();
            }
            if (view.getTag() != null && !this.maskingValidator.isMaskedByTag(view)) {
                return view.getTag().toString();
            }
            return this.getClassName(view);
        }
    }

    private final String getHierarchyPath(View view) {
        if (view.getParent() == null || !(view.getParent() instanceof ViewGroup)) {
            return getClassName(view);
        }
        String viewId = getViewId(view);
        if (viewId.length() == 0) {
            Object parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            return getHierarchyPath((View) parent);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(viewId);
        sb.append('[');
        ViewParent parent2 = view.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        sb.append(((ViewGroup) parent2).indexOfChild(view));
        sb.append(']');
        String sb2 = sb.toString();
        StringBuilder sb3 = new StringBuilder();
        Object parent3 = view.getParent();
        Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type android.view.View");
        sb3.append(getHierarchyPath((View) parent3));
        sb3.append('/');
        sb3.append(sb2);
        return sb3.toString();
    }

    private final UiElement.Name getViewName(View view) {
        TextView textView;
        CharSequence text;
        if (this.maskingValidator.isViewMasked(view)) {
            return new UiElement.Name("***", UiElement.Name.Origin.MASKED);
        }
        if ((view instanceof TextView) && (text = (textView = (TextView) view).getText()) != null && !StringsKt.isBlank(text)) {
            return new UiElement.Name(textView.getText().toString(), UiElement.Name.Origin.TEXT);
        }
        return new UiElement.Name(getClassName(view), UiElement.Name.Origin.COMPONENT);
    }

    private final String getClassName(View view) {
        String simpleName = view.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* compiled from: TouchUserInteractionNativeGenerator.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
