package expo.modules.kotlin.types;

import com.onesignal.notifications.internal.badges.impl.shortcutbadger.impl.NewHtcHomeBadger;
import expo.modules.kotlin.exception.CodedException;
import kotlin.Metadata;

/* compiled from: ColorTypeConverter.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lexpo/modules/kotlin/types/InvalidColorComponentsException;", "Lexpo/modules/kotlin/exception/CodedException;", NewHtcHomeBadger.COUNT, "", "<init>", "(I)V", "expo-modules-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class InvalidColorComponentsException extends CodedException {
    public InvalidColorComponentsException(int i) {
        super("Color components array must contain at least 3 values (red, green, blue), but got " + i, null, 2, null);
    }
}
