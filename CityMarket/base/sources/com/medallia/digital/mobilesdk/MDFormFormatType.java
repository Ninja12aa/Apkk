package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public enum MDFormFormatType {
    STARS,
    EMOTICONS,
    GRADING_SLIDER,
    NUMBERS_SQUARE,
    GRADING_DROPDOWN,
    NUMBERS,
    UNKNOWN;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ p092fd.a f24002b = p092fd.b.a(a());

    @NotNull
    public static final a Companion = new a(null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @NotNull
        public final MDFormFormatType a(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -2000515510:
                    if (value.equals("numbers")) {
                        return MDFormFormatType.NUMBERS;
                    }
                    break;
                case -1973077803:
                    if (value.equals("gradingSlider")) {
                        return MDFormFormatType.GRADING_SLIDER;
                    }
                    break;
                case -1206659323:
                    if (value.equals("gradingDropdown")) {
                        return MDFormFormatType.GRADING_DROPDOWN;
                    }
                    break;
                case 46035975:
                    if (value.equals("numbersSquare")) {
                        return MDFormFormatType.NUMBERS_SQUARE;
                    }
                    break;
                case 109757537:
                    if (value.equals("stars")) {
                        return MDFormFormatType.STARS;
                    }
                    break;
                case 1973162669:
                    if (value.equals("emoticons")) {
                        return MDFormFormatType.EMOTICONS;
                    }
                    break;
            }
            return MDFormFormatType.UNKNOWN;
        }
    }

    @NotNull
    public static p092fd.a<MDFormFormatType> getEntries() {
        return f24002b;
    }
}
