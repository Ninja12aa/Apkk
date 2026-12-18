package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ClassBasedActionNameGenerator.kt */
/* loaded from: classes.dex */
public final class ClassBasedActionNameGeneratorKt {
    public static final String generateActionName(ClickableInfo clickableInfo, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(clickableInfo, "<this>");
        Role m186getRoleRLKlGQI = clickableInfo.m186getRoleRLKlGQI();
        if (m186getRoleRLKlGQI == null || (str2 = Role.toString-impl(m186getRoleRLKlGQI.unbox-impl())) == null) {
            str2 = "component";
        }
        if (str != null) {
            return "Touch on " + str;
        }
        return "Touch on " + str2 + " with function " + classNameWithoutPackage(clickableInfo.getFunction().getClass());
    }

    public static final String generateActionName(ToggleableInfo toggleableInfo, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(toggleableInfo, "<this>");
        Role m187getRoleRLKlGQI = toggleableInfo.m187getRoleRLKlGQI();
        if (m187getRoleRLKlGQI == null || (str2 = Role.toString-impl(m187getRoleRLKlGQI.unbox-impl())) == null) {
            str2 = "component";
        }
        if (str != null) {
            return "Touch on " + str;
        }
        return "Touch on " + str2 + " with function " + classNameWithoutPackage(toggleableInfo.getSourceName());
    }

    private static final String classNameWithoutPackage(String str) {
        return StringsKt.substringAfterLast$default(str, '.', null, 2, null);
    }

    private static final String classNameWithoutPackage(Class cls) {
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return classNameWithoutPackage(name);
    }
}
