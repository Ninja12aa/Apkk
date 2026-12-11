package expo.modules.filesystem;

import expo.modules.kotlin.types.Enumerable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FileSystemWatcher.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lexpo/modules/filesystem/WatchEventType;", "Lexpo/modules/kotlin/types/Enumerable;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", DebugCoroutineInfoImplKt.CREATED, "MODIFIED", "DELETED", "RENAMED", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class WatchEventType implements Enumerable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ WatchEventType[] $VALUES;
    private final String value;
    public static final WatchEventType CREATED = new WatchEventType(DebugCoroutineInfoImplKt.CREATED, 0, "created");
    public static final WatchEventType MODIFIED = new WatchEventType("MODIFIED", 1, "modified");
    public static final WatchEventType DELETED = new WatchEventType("DELETED", 2, "deleted");
    public static final WatchEventType RENAMED = new WatchEventType("RENAMED", 3, "renamed");

    private static final /* synthetic */ WatchEventType[] $values() {
        return new WatchEventType[]{CREATED, MODIFIED, DELETED, RENAMED};
    }

    public static EnumEntries<WatchEventType> getEntries() {
        return $ENTRIES;
    }

    private WatchEventType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        WatchEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static WatchEventType valueOf(String str) {
        return (WatchEventType) Enum.valueOf(WatchEventType.class, str);
    }

    public static WatchEventType[] values() {
        return (WatchEventType[]) $VALUES.clone();
    }
}
