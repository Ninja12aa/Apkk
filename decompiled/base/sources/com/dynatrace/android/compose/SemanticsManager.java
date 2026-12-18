package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.AnnotatedString;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.api.compose.SemanticsExtensionKt;
import java.util.Iterator;
import java.util.List;

/* compiled from: SemanticsManager.kt */
/* loaded from: classes.dex */
public final class SemanticsManager {
    private static SemanticsConfiguration configuration;
    public static final SemanticsManager INSTANCE = new SemanticsManager();
    private static final String TAG = Global.LOG_PREFIX + "SemanticsManager";
    public static final int $stable = 8;

    private SemanticsManager() {
    }

    public final Object fetchRole() {
        SemanticsConfiguration semanticsConfiguration = configuration;
        if (semanticsConfiguration != null) {
            return (Role) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getRole());
        }
        return null;
    }

    public final String fetchNameAndClear() {
        String str;
        if (Global.DEBUG) {
            if (configuration == null) {
                str = "onUA: no SemanticsConfiguration value available";
            } else {
                str = "onUA: " + configuration;
            }
            Utility.zlogD(TAG, str);
        }
        SemanticsConfiguration semanticsConfiguration = configuration;
        String fetchSemanticsName = semanticsConfiguration != null ? INSTANCE.fetchSemanticsName(semanticsConfiguration) : null;
        configuration = null;
        return fetchSemanticsName;
    }

    private final String fetchSemanticsName(SemanticsConfiguration semanticsConfiguration) {
        if (semanticsConfiguration.contains(SemanticsExtensionKt.getDtActionName())) {
            return fetchNameForDtProperty(semanticsConfiguration);
        }
        if (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getContentDescription())) {
            return fetchNameForDescriptionProperty(semanticsConfiguration);
        }
        if (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getText())) {
            return fetchNameForTextProperty(semanticsConfiguration);
        }
        return null;
    }

    private final String fetchNameForDtProperty(SemanticsConfiguration semanticsConfiguration) {
        String str = (String) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsExtensionKt.getDtActionName());
        if (str != null) {
            if (str.length() == 0) {
                str = INSTANCE.fetchNameForDescriptionProperty(semanticsConfiguration);
            }
            if (str != null) {
                return str;
            }
        }
        return fetchNameForDescriptionProperty(semanticsConfiguration);
    }

    private final String fetchNameForDescriptionProperty(SemanticsConfiguration semanticsConfiguration) {
        Object obj;
        List list = (List) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getContentDescription());
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((String) obj).length() > 0) {
                    break;
                }
            }
            String str = (String) obj;
            if (str == null) {
                str = INSTANCE.fetchNameForTextProperty(semanticsConfiguration);
            }
            if (str != null) {
                return str;
            }
        }
        return fetchNameForTextProperty(semanticsConfiguration);
    }

    private final String fetchNameForTextProperty(SemanticsConfiguration semanticsConfiguration) {
        Object obj;
        List list = (List) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.INSTANCE.getText());
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((AnnotatedString) obj).getText().length() > 0) {
                    break;
                }
            }
            AnnotatedString annotatedString = (AnnotatedString) obj;
            if (annotatedString != null) {
                return annotatedString.getText();
            }
        }
        return null;
    }
}
