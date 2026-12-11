package io.sentry.android.core.internal.threaddump;

import io.sentry.SentryLevel;
import io.sentry.SentryLockReason;
import io.sentry.SentryOptions;
import io.sentry.SentryStackTraceFactory;
import io.sentry.android.core.internal.util.NativeEventUtils;
import io.sentry.protocol.ArtContext;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.SentryStackFrame;
import io.sentry.protocol.SentryStackTrace;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class ThreadDumpParser {
    private final boolean isBackground;
    private final SentryOptions options;
    private Long processId;
    private final SentryStackTraceFactory stackTraceFactory;
    private static final Pattern BEGIN_MANAGED_THREAD_RE = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");
    private static final Pattern BEGIN_UNMANAGED_NATIVE_THREAD_RE = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");
    private static final Pattern PID_RE = Pattern.compile("----- pid (\\d+) at .*");
    private static final Pattern SYS_TID_RE = Pattern.compile("\\s*\\|\\s*sysTid=(\\d+).*");
    private static final Pattern NATIVE_RE = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");
    private static final Pattern JAVA_RE = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
    private static final Pattern JNI_RE = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");
    private static final Pattern LOCKED_RE = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern SLEEPING_ON_RE = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern WAITING_ON_RE = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern WAITING_TO_LOCK_RE = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");
    private static final Pattern WAITING_TO_LOCK_HELD_RE = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");
    private static final Pattern WAITING_TO_LOCK_UNKNOWN_RE = Pattern.compile(" *- waiting to lock an unknown object");
    private static final Pattern BLANK_RE = Pattern.compile("\\s+");
    private final ArtContextParser artContextParser = new ArtContextParser();
    private final Map<String, DebugImage> debugImages = new HashMap();
    private final List<SentryThread> threads = new ArrayList();

    public ThreadDumpParser(SentryOptions sentryOptions, boolean z) {
        this.options = sentryOptions;
        this.isBackground = z;
        this.stackTraceFactory = new SentryStackTraceFactory(sentryOptions);
    }

    public List<DebugImage> getDebugImages() {
        return new ArrayList(this.debugImages.values());
    }

    public List<SentryThread> getThreads() {
        return this.threads;
    }

    public ArtContext getArtContext() {
        return this.artContextParser.getArtContext();
    }

    public void parse(Lines lines) {
        Matcher matcher = BEGIN_MANAGED_THREAD_RE.matcher("");
        Matcher matcher2 = BEGIN_UNMANAGED_NATIVE_THREAD_RE.matcher("");
        Matcher matcher3 = PID_RE.matcher("");
        while (lines.hasNext()) {
            Line next = lines.next();
            if (next == null) {
                this.options.getLogger().log(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                return;
            }
            String str = next.text;
            if (matches(matcher, str) || matches(matcher2, str)) {
                lines.rewind();
                SentryThread parseThread = parseThread(lines);
                if (parseThread != null) {
                    this.threads.add(parseThread);
                }
            } else if (matches(matcher3, str)) {
                this.processId = getLong(matcher3, 1, null);
            } else {
                this.artContextParser.parseLine(str);
            }
        }
        markThreads();
    }

    private SentryThread parseThread(Lines lines) {
        SentryThread sentryThread = new SentryThread();
        Matcher matcher = BEGIN_MANAGED_THREAD_RE.matcher("");
        Matcher matcher2 = BEGIN_UNMANAGED_NATIVE_THREAD_RE.matcher("");
        if (!lines.hasNext()) {
            return null;
        }
        Line next = lines.next();
        if (next == null) {
            this.options.getLogger().log(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
            return null;
        }
        if (matches(matcher, next.text)) {
            Long l = getLong(matcher, 4, null);
            if (l == null) {
                this.options.getLogger().log(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.setId(l);
            String group = matcher.group(1);
            sentryThread.setName(group);
            if (SentryThread.JsonKeys.MAIN.equals(group)) {
                sentryThread.setMain(true);
            }
            String group2 = matcher.group(5);
            if (group2 != null) {
                if (group2.contains(" ")) {
                    sentryThread.setState(group2.substring(0, group2.indexOf(32)));
                } else {
                    sentryThread.setState(group2);
                }
            }
        } else if (matches(matcher2, next.text)) {
            Long l2 = getLong(matcher2, 3, null);
            if (l2 == null) {
                this.options.getLogger().log(SentryLevel.DEBUG, "No thread id in the dump, skipping thread.", new Object[0]);
                return null;
            }
            sentryThread.setId(l2);
            sentryThread.setName(matcher2.group(1));
            if (l2.equals(this.processId)) {
                sentryThread.setMain(true);
            }
        }
        SentryStackTrace parseStacktrace = parseStacktrace(lines, sentryThread);
        List<SentryStackFrame> frames = parseStacktrace.getFrames();
        if (frames == null || frames.isEmpty()) {
            return null;
        }
        sentryThread.setStacktrace(parseStacktrace);
        return sentryThread;
    }

    private SentryStackTrace parseStacktrace(Lines lines, SentryThread sentryThread) {
        Matcher matcher;
        Matcher matcher2;
        Matcher matcher3;
        Matcher matcher4;
        ArrayList arrayList = new ArrayList();
        Matcher matcher5 = NATIVE_RE.matcher("");
        Matcher matcher6 = JAVA_RE.matcher("");
        Matcher matcher7 = JNI_RE.matcher("");
        Matcher matcher8 = LOCKED_RE.matcher("");
        Matcher matcher9 = WAITING_ON_RE.matcher("");
        Matcher matcher10 = SLEEPING_ON_RE.matcher("");
        Matcher matcher11 = WAITING_TO_LOCK_HELD_RE.matcher("");
        Matcher matcher12 = WAITING_TO_LOCK_RE.matcher("");
        Matcher matcher13 = WAITING_TO_LOCK_UNKNOWN_RE.matcher("");
        Matcher matcher14 = BLANK_RE.matcher("");
        Matcher matcher15 = SYS_TID_RE.matcher("");
        SentryStackFrame sentryStackFrame = null;
        while (true) {
            if (!lines.hasNext()) {
                break;
            }
            Line next = lines.next();
            if (next == null) {
                this.options.getLogger().log(SentryLevel.WARNING, "Internal error while parsing thread dump.", new Object[0]);
                break;
            }
            String str = next.text;
            if (matches(matcher15, str)) {
                matcher = matcher13;
                matcher2 = matcher14;
                Long l = getLong(matcher15, 1, null);
                if (l != null && l.equals(this.processId)) {
                    sentryThread.setMain(true);
                }
            } else {
                matcher = matcher13;
                matcher2 = matcher14;
                if (matches(matcher6, str)) {
                    sentryStackFrame = new SentryStackFrame();
                    String moduleName = toModuleName(matcher6.group(1), matcher6.group(2));
                    sentryStackFrame.setModule(moduleName);
                    sentryStackFrame.setFunction(matcher6.group(3));
                    sentryStackFrame.setFilename(matcher6.group(4));
                    sentryStackFrame.setLineno(getUInteger(matcher6, 5, null));
                    sentryStackFrame.setInApp(this.stackTraceFactory.isInApp(moduleName));
                    arrayList.add(sentryStackFrame);
                } else {
                    if (matches(matcher5, str)) {
                        SentryStackFrame sentryStackFrame2 = new SentryStackFrame();
                        sentryStackFrame2.setPackage(matcher5.group(3));
                        sentryStackFrame2.setFunction(matcher5.group(6));
                        sentryStackFrame2.setLineno(getInteger(matcher5, 7, null));
                        sentryStackFrame2.setInstructionAddr("0x" + matcher5.group(2));
                        sentryStackFrame2.setPlatform("native");
                        String group = matcher5.group(8);
                        String buildIdToDebugId = group == null ? null : NativeEventUtils.buildIdToDebugId(group);
                        if (buildIdToDebugId != null) {
                            if (this.debugImages.containsKey(buildIdToDebugId)) {
                                matcher3 = matcher15;
                            } else {
                                DebugImage debugImage = new DebugImage();
                                debugImage.setDebugId(buildIdToDebugId);
                                matcher3 = matcher15;
                                debugImage.setType("elf");
                                debugImage.setCodeFile(matcher5.group(4));
                                debugImage.setCodeId(group);
                                this.debugImages.put(buildIdToDebugId, debugImage);
                            }
                            sentryStackFrame2.setAddrMode("rel:" + buildIdToDebugId);
                        } else {
                            matcher3 = matcher15;
                        }
                        arrayList.add(sentryStackFrame2);
                        matcher14 = matcher2;
                        matcher4 = matcher;
                        sentryStackFrame = null;
                    } else {
                        matcher3 = matcher15;
                        if (matches(matcher7, str)) {
                            sentryStackFrame = new SentryStackFrame();
                            String moduleName2 = toModuleName(matcher7.group(1), matcher7.group(2));
                            sentryStackFrame.setModule(moduleName2);
                            sentryStackFrame.setFunction(matcher7.group(3));
                            sentryStackFrame.setInApp(this.stackTraceFactory.isInApp(moduleName2));
                            sentryStackFrame.setNative(true);
                            arrayList.add(sentryStackFrame);
                        } else if (matches(matcher8, str)) {
                            if (sentryStackFrame != null) {
                                SentryLockReason sentryLockReason = new SentryLockReason();
                                sentryLockReason.setType(1);
                                sentryLockReason.setAddress(matcher8.group(1));
                                sentryLockReason.setPackageName(matcher8.group(2));
                                sentryLockReason.setClassName(matcher8.group(3));
                                sentryStackFrame.setLock(sentryLockReason);
                                combineThreadLocks(sentryThread, sentryLockReason);
                            }
                        } else if (matches(matcher9, str)) {
                            if (sentryStackFrame != null) {
                                SentryLockReason sentryLockReason2 = new SentryLockReason();
                                sentryLockReason2.setType(2);
                                sentryLockReason2.setAddress(matcher9.group(1));
                                sentryLockReason2.setPackageName(matcher9.group(2));
                                sentryLockReason2.setClassName(matcher9.group(3));
                                sentryStackFrame.setLock(sentryLockReason2);
                                combineThreadLocks(sentryThread, sentryLockReason2);
                            }
                        } else if (!matches(matcher10, str)) {
                            if (!matches(matcher11, str)) {
                                if (!matches(matcher12, str)) {
                                    matcher4 = matcher;
                                    if (!matches(matcher4, str)) {
                                        if (str.length() == 0) {
                                            break;
                                        }
                                        matcher14 = matcher2;
                                        if (matches(matcher14, str)) {
                                            break;
                                        }
                                    } else {
                                        if (sentryStackFrame != null) {
                                            SentryLockReason sentryLockReason3 = new SentryLockReason();
                                            sentryLockReason3.setType(8);
                                            sentryStackFrame.setLock(sentryLockReason3);
                                            combineThreadLocks(sentryThread, sentryLockReason3);
                                        }
                                        matcher14 = matcher2;
                                    }
                                } else if (sentryStackFrame != null) {
                                    SentryLockReason sentryLockReason4 = new SentryLockReason();
                                    sentryLockReason4.setType(8);
                                    sentryLockReason4.setAddress(matcher12.group(1));
                                    sentryLockReason4.setPackageName(matcher12.group(2));
                                    sentryLockReason4.setClassName(matcher12.group(3));
                                    sentryStackFrame.setLock(sentryLockReason4);
                                    combineThreadLocks(sentryThread, sentryLockReason4);
                                }
                            } else if (sentryStackFrame != null) {
                                SentryLockReason sentryLockReason5 = new SentryLockReason();
                                sentryLockReason5.setType(8);
                                sentryLockReason5.setAddress(matcher11.group(1));
                                sentryLockReason5.setPackageName(matcher11.group(2));
                                sentryLockReason5.setClassName(matcher11.group(3));
                                sentryLockReason5.setThreadId(getLong(matcher11, 4, null));
                                sentryStackFrame.setLock(sentryLockReason5);
                                combineThreadLocks(sentryThread, sentryLockReason5);
                            }
                            matcher14 = matcher2;
                            matcher4 = matcher;
                        } else if (sentryStackFrame != null) {
                            SentryLockReason sentryLockReason6 = new SentryLockReason();
                            sentryLockReason6.setType(4);
                            sentryLockReason6.setAddress(matcher10.group(1));
                            sentryLockReason6.setPackageName(matcher10.group(2));
                            sentryLockReason6.setClassName(matcher10.group(3));
                            sentryStackFrame.setLock(sentryLockReason6);
                            combineThreadLocks(sentryThread, sentryLockReason6);
                        }
                        matcher14 = matcher2;
                        matcher4 = matcher;
                    }
                    matcher13 = matcher4;
                    matcher15 = matcher3;
                }
            }
            matcher3 = matcher15;
            matcher14 = matcher2;
            matcher4 = matcher;
            matcher13 = matcher4;
            matcher15 = matcher3;
        }
        Collections.reverse(arrayList);
        SentryStackTrace sentryStackTrace = new SentryStackTrace(arrayList);
        sentryStackTrace.setSnapshot(true);
        return sentryStackTrace;
    }

    private String toModuleName(String str, String str2) {
        return (str == null || str.isEmpty()) ? str2 : str + "." + str2;
    }

    private void markThreads() {
        for (SentryThread sentryThread : this.threads) {
            if (Boolean.TRUE.equals(sentryThread.isMain())) {
                sentryThread.setName(SentryThread.JsonKeys.MAIN);
                sentryThread.setCrashed(true);
                sentryThread.setCurrent(Boolean.valueOf(true ^ this.isBackground));
            } else {
                sentryThread.setCrashed(false);
                sentryThread.setCurrent(false);
                sentryThread.setMain(false);
            }
        }
    }

    private boolean matches(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    private void combineThreadLocks(SentryThread sentryThread, SentryLockReason sentryLockReason) {
        Map<String, SentryLockReason> heldLocks = sentryThread.getHeldLocks();
        if (heldLocks == null) {
            heldLocks = new HashMap<>();
        }
        SentryLockReason sentryLockReason2 = heldLocks.get(sentryLockReason.getAddress());
        if (sentryLockReason2 != null) {
            sentryLockReason2.setType(Math.max(sentryLockReason2.getType(), sentryLockReason.getType()));
        } else {
            heldLocks.put(sentryLockReason.getAddress(), new SentryLockReason(sentryLockReason));
        }
        sentryThread.setHeldLocks(heldLocks);
    }

    private Long getLong(Matcher matcher, int i, Long l) {
        String group = matcher.group(i);
        return (group == null || group.length() == 0) ? l : Long.valueOf(Long.parseLong(group));
    }

    private Integer getInteger(Matcher matcher, int i, Integer num) {
        String group = matcher.group(i);
        return (group == null || group.length() == 0) ? num : Integer.valueOf(Integer.parseInt(group));
    }

    private Integer getUInteger(Matcher matcher, int i, Integer num) {
        String group = matcher.group(i);
        if (group != null && group.length() != 0) {
            Integer valueOf = Integer.valueOf(Integer.parseInt(group));
            if (valueOf.intValue() >= 0) {
                return valueOf;
            }
        }
        return num;
    }
}
