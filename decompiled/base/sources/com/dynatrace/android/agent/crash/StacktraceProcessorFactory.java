package com.dynatrace.android.agent.crash;

import com.dynatrace.agent.common.InstrumentationFlavor;

/* loaded from: classes.dex */
public class StacktraceProcessorFactory {
    public StacktraceProcessor determineCrashProcessor(Throwable th, InstrumentationFlavor instrumentationFlavor) {
        String convertToXamarinOrNull;
        if ((instrumentationFlavor == InstrumentationFlavor.XAMARIN || instrumentationFlavor == InstrumentationFlavor.MAUI) && (convertToXamarinOrNull = XamarinStacktraceProcessor.convertToXamarinOrNull(th)) != null) {
            return new SafeXamarinStacktraceProcessor(th, convertToXamarinOrNull, Integer.MAX_VALUE);
        }
        return new JavaStacktraceProcessor(th, Integer.MAX_VALUE);
    }
}
