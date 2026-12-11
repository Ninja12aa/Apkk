package com.abovevacant.epitaph.core;

/* loaded from: classes2.dex */
public enum Architecture {
    ARM32(0),
    ARM64(1),
    X86(2),
    X86_64(3),
    RISCV64(4),
    NONE(5);

    private final int value;

    Architecture(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static Architecture fromValue(int value) {
        for (Architecture architecture : values()) {
            if (architecture.value == value) {
                return architecture;
            }
        }
        return NONE;
    }
}
