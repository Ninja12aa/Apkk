package dev.steenbakker.mobile_scanner.objects;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: DetectionSpeed.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Ldev/steenbakker/mobile_scanner/objects/DetectionSpeed;", "", "intValue", "", "<init>", "(Ljava/lang/String;II)V", "getIntValue", "()I", "NO_DUPLICATES", "NORMAL", "UNRESTRICTED", "mobile_scanner_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum DetectionSpeed {
    NO_DUPLICATES(0),
    NORMAL(1),
    UNRESTRICTED(2);

    private static final /* synthetic */ a $ENTRIES = b.a(values());
    private final int intValue;

    DetectionSpeed(int i10) {
        this.intValue = i10;
    }

    @NotNull
    public static a<DetectionSpeed> getEntries() {
        return $ENTRIES;
    }

    public final int getIntValue() {
        return this.intValue;
    }
}
