package com.usdk.android;

import com.citymarket.nuevaapp.R;
import org.emvco.threeds.core.Warning;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SW01' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
final class Warnings {
    private static final /* synthetic */ Warnings[] $VALUES;
    public static final Warnings SW01;
    public static final Warnings SW02;
    public static final Warnings SW03;
    public static final Warnings SW04;
    public static final Warnings SW05;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    String f26121id;
    int messageId;
    Warning.Severity severity;

    private static /* synthetic */ Warnings[] $values() {
        return new Warnings[]{SW01, SW02, SW03, SW04, SW05};
    }

    static {
        Warning.Severity severity = Warning.Severity.HIGH;
        SW01 = new Warnings("SW01", 0, "SW01", R.string.threeds_device_jailbroken_warning, severity);
        SW02 = new Warnings("SW02", 1, "SW02", R.string.threeds_sdk_integrity_tampered_warning, severity);
        SW03 = new Warnings("SW03", 2, "SW03", R.string.threeds_emulator_used_warning, severity);
        SW04 = new Warnings("SW04", 3, "SW04", R.string.threeds_debugger_attached_warning, Warning.Severity.MEDIUM);
        SW05 = new Warnings("SW05", 4, "SW05", R.string.threeds_os_not_supported_warning, severity);
        $VALUES = $values();
    }

    private Warnings(String str, int i10, String str2, int i11, Warning.Severity severity) {
        super(str, i10);
        this.f26121id = str2;
        this.messageId = i11;
        this.severity = severity;
    }

    public static Warnings valueOf(String str) {
        return (Warnings) Enum.valueOf(Warnings.class, str);
    }

    public static Warnings[] values() {
        return (Warnings[]) $VALUES.clone();
    }

    public String getId() {
        return this.f26121id;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public Warning.Severity getSeverity() {
        return this.severity;
    }
}
