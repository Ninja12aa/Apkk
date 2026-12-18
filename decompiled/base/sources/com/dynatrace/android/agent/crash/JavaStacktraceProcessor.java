package com.dynatrace.android.agent.crash;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.dynatrace.android.agent.util.Utility;

/* loaded from: classes.dex */
public class JavaStacktraceProcessor implements StacktraceProcessor {
    private final int maxLength;
    private final int maxLines;
    private final int maxReasonLength;
    private final int maxStacktraceLength;
    private final Throwable throwable;

    public JavaStacktraceProcessor(Throwable th, int i) {
        this(th, i, 128000, 1000, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
    }

    JavaStacktraceProcessor(Throwable th, int i, int i2, int i3, int i4) {
        this.throwable = th;
        this.maxLines = i;
        this.maxStacktraceLength = i2;
        this.maxReasonLength = i3;
        this.maxLength = i4;
    }

    @Override // com.dynatrace.android.agent.crash.StacktraceProcessor
    public StacktraceData process() {
        return new StacktraceData(Utility.truncateString(this.throwable.getClass().getName(), this.maxLength), Utility.truncateString(this.throwable.toString(), this.maxReasonLength), generateStackTrace(), PlatformType.JAVA);
    }

    private String generateStackTrace() {
        StringBuilder sb = new StringBuilder();
        Throwable th = this.throwable;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (th == null || i >= this.maxLines || i2 > this.maxStacktraceLength) {
                break;
            }
            if (i > 0) {
                sb.append("\nCaused by: ");
                i2 += 12;
            }
            String trimStackTraceReason = trimStackTraceReason(th.toString(), i3, i > 0);
            String[] split = trimStackTraceReason.split("\n");
            if (split.length > this.maxLines - i) {
                int i4 = 0;
                while (i < this.maxLines) {
                    if (i4 > 0) {
                        sb.append("\n");
                    }
                    sb.append(split[i4]);
                    i2 = sb.length();
                    i++;
                    i4++;
                }
            } else {
                sb.append(trimStackTraceReason);
                int length = sb.length();
                i += split.length;
                int length2 = sb.length();
                StackTraceElement[] stackTrace = th.getStackTrace();
                if (stackTrace != null) {
                    int min = Math.min(stackTrace.length, this.maxLines - i);
                    i3 = length;
                    i2 = length2;
                    int i5 = 0;
                    while (i5 < min && i2 < this.maxStacktraceLength) {
                        sb.append("\n");
                        sb.append("\tat ");
                        sb.append(stackTrace[i5]);
                        i++;
                        i5++;
                        i3 = i2;
                        i2 = sb.length();
                    }
                } else {
                    i3 = length;
                    i2 = length2;
                }
                th = th.getCause();
            }
        }
        if (i2 > this.maxStacktraceLength) {
            return sb.substring(0, i3).trim();
        }
        return sb.toString().trim();
    }

    private String trimStackTraceReason(String str, int i, boolean z) {
        if (str == null) {
            return "";
        }
        int min = Math.min(Math.max(0, (this.maxStacktraceLength - i) - (z ? 12 : 0)), this.maxReasonLength);
        return str.length() > min ? str.substring(0, min) : str;
    }
}
