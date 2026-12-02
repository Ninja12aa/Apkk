package f5;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0993p {
    STANDARD(null),
    LIGHT_IMPACT("HapticFeedbackType.lightImpact"),
    MEDIUM_IMPACT("HapticFeedbackType.mediumImpact"),
    HEAVY_IMPACT("HapticFeedbackType.heavyImpact"),
    SELECTION_CLICK("HapticFeedbackType.selectionClick"),
    SUCCESS_NOTIFICATION("HapticFeedbackType.successNotification"),
    WARNING_NOTIFICATION("HapticFeedbackType.warningNotification"),
    ERROR_NOTIFICATION("HapticFeedbackType.errorNotification");

    private final String encodedName;

    EnumC0993p(String str) {
        this.encodedName = str;
    }

    public static EnumC0993p a(String str) {
        for (EnumC0993p enumC0993p : values()) {
            String str2 = enumC0993p.encodedName;
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return enumC0993p;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such HapticFeedbackType: ", str));
    }
}
