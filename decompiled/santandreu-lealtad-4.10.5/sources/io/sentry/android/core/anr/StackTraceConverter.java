package io.sentry.android.core.anr;

import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.profiling.SentryProfile;
import io.sentry.protocol.profiling.SentrySample;
import io.sentry.protocol.profiling.SentryThreadMetadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class StackTraceConverter {
    private static final String MAIN_THREAD_ID = "0";
    private static final String MAIN_THREAD_NAME = "main";
    private static final double SYNTHETIC_SAMPLE_OFFSET_SECONDS = 0.033d;

    public static SentryProfile convert(AnrProfile anrProfile) {
        List<AnrStackTrace> list = anrProfile.stacks;
        SentryProfile sentryProfile = new SentryProfile();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap2 = new HashMap();
        Iterator<AnrStackTrace> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            StackTraceElement[] stackTraceElementArr = it.next().stack;
            ArrayList arrayList3 = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                String createFrameSignature = createFrameSignature(stackTraceElement);
                Integer num = (Integer) hashMap.get(createFrameSignature);
                if (num == null) {
                    num = Integer.valueOf(arrayList.size());
                    arrayList.add(createSentryStackFrame(stackTraceElement));
                    hashMap.put(createFrameSignature, num);
                }
                arrayList3.add(num);
            }
            String createStackSignature = createStackSignature(arrayList3);
            Integer num2 = (Integer) hashMap2.get(createStackSignature);
            if (num2 == null) {
                num2 = Integer.valueOf(arrayList2.size());
                arrayList2.add(new ArrayList(arrayList3));
                hashMap2.put(createStackSignature, num2);
            }
            SentrySample sentrySample = new SentrySample();
            sentrySample.setTimestamp(r5.timestampMs / 1000.0d);
            sentrySample.setStackId(num2.intValue());
            sentrySample.setThreadId("0");
            sentryProfile.getSamples().add(sentrySample);
        }
        if (sentryProfile.getSamples().size() == 1) {
            sentryProfile.getSamples().add(createSyntheticSample(sentryProfile.getSamples().get(0)));
        }
        sentryProfile.setFrames(arrayList);
        sentryProfile.setStacks(arrayList2);
        SentryThreadMetadata sentryThreadMetadata = new SentryThreadMetadata();
        sentryThreadMetadata.setName("main");
        sentryThreadMetadata.setPriority(5);
        sentryProfile.setThreadMetadata(Collections.singletonMap("0", sentryThreadMetadata));
        return sentryProfile;
    }

    private static String createFrameSignature(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName() + "#" + stackTraceElement.getMethodName() + "#" + stackTraceElement.getFileName() + "#" + stackTraceElement.getLineNumber();
    }

    private static String createStackSignature(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        for (Integer num : list) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(num);
        }
        return sb.toString();
    }

    private static SentryStackFrame createSentryStackFrame(StackTraceElement stackTraceElement) {
        SentryStackFrame sentryStackFrame = new SentryStackFrame();
        sentryStackFrame.setFilename(stackTraceElement.getFileName());
        sentryStackFrame.setFunction(stackTraceElement.getMethodName());
        sentryStackFrame.setModule(stackTraceElement.getClassName());
        sentryStackFrame.setLineno(stackTraceElement.getLineNumber() > 0 ? Integer.valueOf(stackTraceElement.getLineNumber()) : null);
        if (stackTraceElement.isNativeMethod()) {
            sentryStackFrame.setNative(true);
        }
        return sentryStackFrame;
    }

    private static SentrySample createSyntheticSample(SentrySample sentrySample) {
        SentrySample sentrySample2 = new SentrySample(sentrySample);
        sentrySample2.setTimestamp(sentrySample.getTimestamp() + SYNTHETIC_SAMPLE_OFFSET_SECONDS);
        return sentrySample2;
    }
}
