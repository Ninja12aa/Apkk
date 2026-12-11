package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
final class ManifestMetadataReader {
    static final String ANR_ATTACH_THREAD_DUMPS = "io.sentry.anr.attach-thread-dumps";
    static final String ANR_ENABLE = "io.sentry.anr.enable";
    static final String ANR_PROFILING_SAMPLE_RATE = "io.sentry.anr.profiling.sample-rate";
    static final String ANR_REPORT_DEBUG = "io.sentry.anr.report-debug";
    static final String ANR_REPORT_HISTORICAL = "io.sentry.anr.report-historical";
    static final String ANR_TIMEOUT_INTERVAL_MILLIS = "io.sentry.anr.timeout-interval-millis";
    static final String ATTACH_SCREENSHOT = "io.sentry.attach-screenshot";
    static final String ATTACH_THREADS = "io.sentry.attach-threads";
    static final String ATTACH_VIEW_HIERARCHY = "io.sentry.attach-view-hierarchy";
    static final String AUTO_INIT = "io.sentry.auto-init";
    static final String AUTO_SESSION_TRACKING_ENABLE = "io.sentry.auto-session-tracking.enable";
    static final String BREADCRUMBS_ACTIVITY_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.activity-lifecycle";
    static final String BREADCRUMBS_APP_COMPONENTS_ENABLE = "io.sentry.breadcrumbs.app-components";
    static final String BREADCRUMBS_APP_LIFECYCLE_ENABLE = "io.sentry.breadcrumbs.app-lifecycle";
    static final String BREADCRUMBS_NETWORK_EVENTS_ENABLE = "io.sentry.breadcrumbs.network-events";
    static final String BREADCRUMBS_SYSTEM_EVENTS_ENABLE = "io.sentry.breadcrumbs.system-events";
    static final String BREADCRUMBS_USER_INTERACTION_ENABLE = "io.sentry.breadcrumbs.user-interaction";
    static final String CLIENT_REPORTS_ENABLE = "io.sentry.send-client-reports";
    static final String COLLECT_ADDITIONAL_CONTEXT = "io.sentry.additional-context";
    static final String COLLECT_EXTERNAL_STORAGE_CONTEXT = "io.sentry.external-storage-context";
    static final String DEADLINE_TIMEOUT = "io.sentry.traces.deadline-timeout";
    static final String DEBUG = "io.sentry.debug";
    static final String DEBUG_LEVEL = "io.sentry.debug.level";
    static final String DIST = "io.sentry.dist";
    static final String DSN = "io.sentry.dsn";
    static final String ENABLE_ANR_FINGERPRINTING = "io.sentry.anr.enable-fingerprinting";
    static final String ENABLE_APP_START_PROFILING = "io.sentry.profiling.enable-app-start";
    static final String ENABLE_AUTO_TRACE_ID_GENERATION = "io.sentry.traces.enable-auto-id-generation";
    static final String ENABLE_LEGACY_PROFILING = "io.sentry.profiling.enable-legacy-profiling";
    static final String ENABLE_LOGS = "io.sentry.logs.enabled";
    static final String ENABLE_METRICS = "io.sentry.metrics.enabled";
    static final String ENABLE_PERFORMANCE_V2 = "io.sentry.performance-v2.enable";
    static final String ENABLE_ROOT_CHECK = "io.sentry.enable-root-check";
    static final String ENABLE_SCOPE_PERSISTENCE = "io.sentry.enable-scope-persistence";
    static final String ENABLE_SENTRY = "io.sentry.enabled";
    static final String ENABLE_STANDALONE_APP_START_TRACING = "io.sentry.standalone-app-start-tracing.enable";
    static final String ENVIRONMENT = "io.sentry.environment";
    static final String FEEDBACK_EMAIL_REQUIRED = "io.sentry.feedback.is-email-required";
    static final String FEEDBACK_ENABLE_ATTACH_SCREENSHOT = "io.sentry.feedback.enable-attach-screenshot";
    static final String FEEDBACK_NAME_REQUIRED = "io.sentry.feedback.is-name-required";
    static final String FEEDBACK_SHOW_BRANDING = "io.sentry.feedback.show-branding";
    static final String FEEDBACK_SHOW_EMAIL = "io.sentry.feedback.show-email";
    static final String FEEDBACK_SHOW_NAME = "io.sentry.feedback.show-name";
    static final String FEEDBACK_USE_SENTRY_USER = "io.sentry.feedback.use-sentry-user";
    static final String FEEDBACK_USE_SHAKE_GESTURE = "io.sentry.feedback.use-shake-gesture";
    static final String FORCE_INIT = "io.sentry.force-init";
    static final String IDLE_TIMEOUT = "io.sentry.traces.idle-timeout";
    static final String IGNORED_ERRORS = "io.sentry.ignored-errors";
    static final String IN_APP_EXCLUDES = "io.sentry.in-app-excludes";
    static final String IN_APP_INCLUDES = "io.sentry.in-app-includes";
    static final String MAX_BREADCRUMBS = "io.sentry.max-breadcrumbs";
    static final String NDK_APP_HANG_TIMEOUT_INTERVAL_MILLIS = "io.sentry.ndk.app-hang.timeout-interval-millis";
    static final String NDK_APP_HANG_TRACKING_ENABLE = "io.sentry.ndk.app-hang.enable";
    static final String NDK_ENABLE = "io.sentry.ndk.enable";
    static final String NDK_SCOPE_SYNC_ENABLE = "io.sentry.ndk.scope-sync.enable";
    static final String NDK_SDK_NAME = "io.sentry.ndk.sdk-name";
    static final String ORG_ID = "io.sentry.org-id";
    static final String PERFORM_FRAMES_TRACKING = "io.sentry.traces.frames-tracking";
    static final String PROFILER_START_ON_APP_START = "io.sentry.traces.profiling.start-on-app-start";
    static final String PROFILES_SAMPLE_RATE = "io.sentry.traces.profiling.sample-rate";
    static final String PROFILE_LIFECYCLE = "io.sentry.traces.profiling.lifecycle";
    static final String PROFILE_SESSION_SAMPLE_RATE = "io.sentry.traces.profiling.session-sample-rate";
    static final String PROGUARD_UUID = "io.sentry.proguard-uuid";
    static final String RELEASE = "io.sentry.release";
    static final String REPLAYS_CAPTURE_SURFACE_VIEWS = "io.sentry.session-replay.capture-surface-views";
    static final String REPLAYS_DEBUG = "io.sentry.session-replay.debug";
    static final String REPLAYS_ERROR_SAMPLE_RATE = "io.sentry.session-replay.on-error-sample-rate";
    static final String REPLAYS_MASK_ALL_IMAGES = "io.sentry.session-replay.mask-all-images";
    static final String REPLAYS_MASK_ALL_TEXT = "io.sentry.session-replay.mask-all-text";
    static final String REPLAYS_NETWORK_CAPTURE_BODIES = "io.sentry.session-replay.network-capture-bodies";
    static final String REPLAYS_NETWORK_DETAIL_ALLOW_URLS = "io.sentry.session-replay.network-detail-allow-urls";
    static final String REPLAYS_NETWORK_DETAIL_DENY_URLS = "io.sentry.session-replay.network-detail-deny-urls";
    static final String REPLAYS_NETWORK_REQUEST_HEADERS = "io.sentry.session-replay.network-request-headers";
    static final String REPLAYS_NETWORK_RESPONSE_HEADERS = "io.sentry.session-replay.network-response-headers";
    static final String REPLAYS_SCREENSHOT_STRATEGY = "io.sentry.session-replay.screenshot-strategy";
    static final String REPLAYS_SESSION_SAMPLE_RATE = "io.sentry.session-replay.session-sample-rate";
    static final String SAMPLE_RATE = "io.sentry.sample-rate";
    static final String SCREENSHOT_MASK_ALL_IMAGES = "io.sentry.screenshot.mask-all-images";
    static final String SCREENSHOT_MASK_ALL_TEXT = "io.sentry.screenshot.mask-all-text";
    static final String SDK_NAME = "io.sentry.sdk.name";
    static final String SDK_VERSION = "io.sentry.sdk.version";
    static final String SEND_DEFAULT_PII = "io.sentry.send-default-pii";
    static final String SEND_MODULES = "io.sentry.send-modules";
    static final String SENTRY_GRADLE_PLUGIN_INTEGRATIONS = "io.sentry.gradle-plugin-integrations";
    static final String SESSION_TRACKING_TIMEOUT_INTERVAL_MILLIS = "io.sentry.session-tracking.timeout-interval-millis";
    static final String SPOTLIGHT_CONNECTION_URL = "io.sentry.spotlight.url";
    static final String SPOTLIGHT_ENABLE = "io.sentry.spotlight.enable";
    static final String STRICT_TRACE_CONTINUATION = "io.sentry.strict-trace-continuation.enabled";
    static final String TOMBSTONE_ATTACH_RAW = "io.sentry.tombstone.attach-raw";
    static final String TOMBSTONE_ENABLE = "io.sentry.tombstone.enable";
    static final String TOMBSTONE_REPORT_HISTORICAL = "io.sentry.tombstone.report-historical";
    static final String TRACES_ACTIVITY_AUTO_FINISH_ENABLE = "io.sentry.traces.activity.auto-finish.enable";
    static final String TRACES_ACTIVITY_ENABLE = "io.sentry.traces.activity.enable";
    static final String TRACES_SAMPLE_RATE = "io.sentry.traces.sample-rate";
    static final String TRACES_UI_ENABLE = "io.sentry.traces.user-interaction.enable";
    static final String TRACE_PROPAGATION_TARGETS = "io.sentry.traces.trace-propagation-targets";
    static final String TRACE_SAMPLING = "io.sentry.traces.trace-sampling";
    static final String TTFD_ENABLE = "io.sentry.traces.time-to-full-display.enable";
    static final String UNCAUGHT_EXCEPTION_HANDLER_ENABLE = "io.sentry.uncaught-exception-handler.enable";
    static Map<String, Object> manifestMetadata;

    private ManifestMetadataReader() {
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x054a A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0564 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x05ad A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x05c7 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0601 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x061b A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0643 A[Catch: all -> 0x0781, LOOP:5: B:163:0x063d->B:165:0x0643, LOOP_END, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0665 A[Catch: all -> 0x0781, LOOP:6: B:172:0x065f->B:174:0x0665, LOOP_END, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x071a A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0732 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0755 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x034c A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0163 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0241 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0273 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02b1 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02c8 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02ef A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x032f A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x036b A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03a2 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0439 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0458 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x049d A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04fe A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0518 A[Catch: all -> 0x0781, TryCatch #0 {all -> 0x0781, blocks: (B:3:0x000e, B:5:0x001d, B:7:0x0030, B:9:0x0046, B:10:0x0053, B:12:0x009c, B:14:0x00a6, B:15:0x00ad, B:18:0x0113, B:22:0x011c, B:23:0x0137, B:25:0x0163, B:26:0x0166, B:28:0x0241, B:29:0x0246, B:31:0x0273, B:33:0x027d, B:34:0x0284, B:36:0x02b1, B:38:0x02bb, B:39:0x02c2, B:41:0x02c8, B:43:0x02d2, B:44:0x02d9, B:46:0x02ef, B:47:0x02fc, B:49:0x032f, B:50:0x0336, B:53:0x0342, B:54:0x034f, B:56:0x036b, B:57:0x0370, B:59:0x03a2, B:60:0x03a6, B:62:0x03ac, B:64:0x03ba, B:66:0x0439, B:68:0x0443, B:69:0x044e, B:71:0x0458, B:73:0x0462, B:74:0x046d, B:76:0x049d, B:78:0x04ab, B:79:0x04b5, B:80:0x04be, B:82:0x04e1, B:84:0x04e9, B:86:0x04ef, B:87:0x04f8, B:89:0x04fe, B:92:0x050e, B:97:0x0512, B:99:0x0518, B:100:0x051f, B:102:0x052d, B:104:0x0535, B:106:0x053b, B:107:0x0544, B:109:0x054a, B:112:0x055a, B:117:0x055e, B:119:0x0564, B:120:0x056b, B:122:0x0596, B:124:0x059e, B:125:0x05a7, B:127:0x05ad, B:130:0x05bd, B:135:0x05c1, B:137:0x05c7, B:138:0x05ce, B:140:0x05e4, B:142:0x05ec, B:144:0x05f2, B:145:0x05fb, B:147:0x0601, B:150:0x0611, B:155:0x0615, B:157:0x061b, B:158:0x0622, B:160:0x0633, B:162:0x0639, B:163:0x063d, B:165:0x0643, B:167:0x064d, B:169:0x0655, B:171:0x065b, B:172:0x065f, B:174:0x0665, B:176:0x066f, B:178:0x071a, B:179:0x071d, B:181:0x0732, B:182:0x0735, B:184:0x0755, B:186:0x075f, B:187:0x0766, B:189:0x034c, B:190:0x012a, B:191:0x0773), top: B:2:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void applyMetadata(android.content.Context r11, io.sentry.android.core.SentryAndroidOptions r12, io.sentry.android.core.BuildInfoProvider r13) {
        /*
            Method dump skipped, instructions count: 1934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ManifestMetadataReader.applyMetadata(android.content.Context, io.sentry.android.core.SentryAndroidOptions, io.sentry.android.core.BuildInfoProvider):void");
    }

    private static boolean readBool(Object obj, ILogger iLogger, String str, boolean z) {
        boolean z2;
        if (obj instanceof Bundle) {
            z2 = ((Bundle) obj).getBoolean(str, z);
        } else {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 instanceof Boolean) {
                z = ((Boolean) obj2).booleanValue();
            }
            z2 = z;
        }
        if (iLogger.isEnabled(SentryLevel.DEBUG)) {
            iLogger.log(SentryLevel.DEBUG, str + " read: " + z2, new Object[0]);
        }
        return z2;
    }

    private static String readString(Object obj, ILogger iLogger, String str, String str2) {
        String str3;
        if (obj instanceof Bundle) {
            str3 = ((Bundle) obj).getString(str, str2);
        } else {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            }
            str3 = str2;
        }
        if (iLogger.isEnabled(SentryLevel.DEBUG)) {
            iLogger.log(SentryLevel.DEBUG, str + " read: " + str3, new Object[0]);
        }
        return str3;
    }

    private static String readStringNotNull(Object obj, ILogger iLogger, String str, String str2) {
        String str3;
        if (obj instanceof Bundle) {
            str3 = ((Bundle) obj).getString(str, str2);
        } else {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 instanceof String) {
                str2 = (String) obj2;
            }
            str3 = str2;
        }
        if (iLogger.isEnabled(SentryLevel.DEBUG)) {
            iLogger.log(SentryLevel.DEBUG, str + " read: " + str3, new Object[0]);
        }
        return str3;
    }

    private static List<String> readList(Object obj, ILogger iLogger, String str) {
        String str2;
        if (obj instanceof Bundle) {
            str2 = ((Bundle) obj).getString(str);
        } else {
            Object obj2 = ((Map) obj).get(str);
            str2 = obj2 instanceof String ? (String) obj2 : null;
        }
        if (iLogger.isEnabled(SentryLevel.DEBUG)) {
            iLogger.log(SentryLevel.DEBUG, str + " read: " + str2, new Object[0]);
        }
        if (str2 != null) {
            return Arrays.asList(str2.split(",", -1));
        }
        return null;
    }

    private static double readDouble(Object obj, ILogger iLogger, String str) {
        double d;
        double d2 = -1.0d;
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            d = Float.valueOf(bundle.getFloat(str, -1.0f)).doubleValue();
            if (d == -1.0d) {
                d = Integer.valueOf(bundle.getInt(str, -1)).doubleValue();
            }
        } else {
            Object obj2 = ((Map) obj).get(str);
            if (obj2 instanceof Float) {
                d2 = ((Float) obj2).doubleValue();
            } else if (obj2 instanceof Integer) {
                d2 = ((Integer) obj2).doubleValue();
            }
            d = d2;
        }
        if (iLogger.isEnabled(SentryLevel.DEBUG)) {
            iLogger.log(SentryLevel.DEBUG, str + " read: " + d, new Object[0]);
        }
        return d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static long readLong(java.lang.Object r1, io.sentry.ILogger r2, java.lang.String r3, long r4) {
        /*
            boolean r0 = r1 instanceof android.os.Bundle
            if (r0 == 0) goto Ld
            android.os.Bundle r1 = (android.os.Bundle) r1
            int r4 = (int) r4
            int r1 = r1.getInt(r3, r4)
        Lb:
            long r4 = (long) r1
            goto L1e
        Ld:
            java.util.Map r1 = (java.util.Map) r1
            java.lang.Object r1 = r1.get(r3)
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L1e
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            goto Lb
        L1e:
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.DEBUG
            boolean r1 = r2.isEnabled(r1)
            if (r1 == 0) goto L45
            io.sentry.SentryLevel r1 = io.sentry.SentryLevel.DEBUG
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r0 = " read: "
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.log(r1, r3, r0)
        L45:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.ManifestMetadataReader.readLong(java.lang.Object, io.sentry.ILogger, java.lang.String, long):long");
    }

    static boolean isAutoInit(Context context, ILogger iLogger) {
        Objects.requireNonNull(context, "The application context is required.");
        try {
            Object metadata = getMetadata(context, iLogger, null);
            if (metadata != null) {
                return readBool(metadata, iLogger, AUTO_INIT, true);
            }
            return true;
        } catch (Throwable th) {
            iLogger.log(SentryLevel.ERROR, "Failed to read auto-init from android manifest metadata.", th);
            return true;
        }
    }

    private static Object getMetadata(Context context, ILogger iLogger, BuildInfoProvider buildInfoProvider) {
        Map<String, Object> map = manifestMetadata;
        if (map != null) {
            return map;
        }
        if (buildInfoProvider == null) {
            buildInfoProvider = new BuildInfoProvider(iLogger);
        }
        ApplicationInfo applicationInfo = ContextUtils.getApplicationInfo(context, buildInfoProvider);
        if (applicationInfo != null) {
            return applicationInfo.metaData;
        }
        return null;
    }

    private static boolean containsKey(Object obj, String str) {
        if (obj instanceof Bundle) {
            return ((Bundle) obj).containsKey(str);
        }
        return ((Map) obj).containsKey(str);
    }
}
