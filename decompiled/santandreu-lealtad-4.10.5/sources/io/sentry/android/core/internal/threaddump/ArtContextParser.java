package io.sentry.android.core.internal.threaddump;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.brentvatne.exoplayer.ReactExoplayerView;
import com.facebook.appevents.AppEventsConstants;
import io.sentry.protocol.ArtContext;

/* loaded from: classes4.dex */
final class ArtContextParser {
    private static final String FREE_MEMORY_PREFIX = "Free memory ";
    private static final String FREE_MEMORY_UNTIL_GC_PREFIX = "Free memory until GC ";
    private static final String FREE_MEMORY_UNTIL_OOME_PREFIX = "Free memory until OOME ";
    private static final long GB = 1073741824;
    private static final long KB = 1024;
    private static final String MAX_MEMORY_PREFIX = "Max memory ";
    private static final long MB = 1048576;
    private static final String TOTAL_BLOCKING_GC_COUNT_PREFIX = "Total blocking GC count: ";
    private static final String TOTAL_BLOCKING_GC_TIME_PREFIX = "Total blocking GC time: ";
    private static final String TOTAL_GC_COUNT_PREFIX = "Total GC count: ";
    private static final String TOTAL_GC_TIME_PREFIX = "Total GC time: ";
    private static final String TOTAL_MEMORY_PREFIX = "Total memory ";
    private static final String TOTAL_PRE_OOME_GC_COUNT_PREFIX = "Total pre-OOME GC count: ";
    private static final String TOTAL_TIME_WAITING_FOR_GC_PREFIX = "Total time waiting for GC to complete: ";
    private ArtContext artContext;

    ArtContextParser() {
    }

    ArtContext getArtContext() {
        return this.artContext;
    }

    void parseLine(String str) {
        if (str.startsWith(FREE_MEMORY_UNTIL_OOME_PREFIX)) {
            getOrCreateArtContext().setFreeMemoryUntilOome(parsePrettySize(str.substring(FREE_MEMORY_UNTIL_OOME_PREFIX.length())));
            return;
        }
        if (str.startsWith(FREE_MEMORY_UNTIL_GC_PREFIX)) {
            getOrCreateArtContext().setFreeMemoryUntilGc(parsePrettySize(str.substring(FREE_MEMORY_UNTIL_GC_PREFIX.length())));
            return;
        }
        if (str.startsWith(FREE_MEMORY_PREFIX)) {
            getOrCreateArtContext().setFreeMemory(parsePrettySize(str.substring(FREE_MEMORY_PREFIX.length())));
            return;
        }
        if (str.startsWith(TOTAL_MEMORY_PREFIX)) {
            getOrCreateArtContext().setTotalMemory(parsePrettySize(str.substring(TOTAL_MEMORY_PREFIX.length())));
            return;
        }
        if (str.startsWith(MAX_MEMORY_PREFIX)) {
            getOrCreateArtContext().setMaxMemory(parsePrettySize(str.substring(MAX_MEMORY_PREFIX.length())));
            return;
        }
        if (str.startsWith(TOTAL_TIME_WAITING_FOR_GC_PREFIX)) {
            getOrCreateArtContext().setGcWaitingTime(parseTimeMs(str.substring(TOTAL_TIME_WAITING_FOR_GC_PREFIX.length())));
            return;
        }
        if (str.startsWith(TOTAL_GC_TIME_PREFIX)) {
            getOrCreateArtContext().setGcTotalTime(parseTimeMs(str.substring(TOTAL_GC_TIME_PREFIX.length())));
            return;
        }
        if (str.startsWith(TOTAL_GC_COUNT_PREFIX)) {
            getOrCreateArtContext().setGcTotalCount(parseLongOrNull(str.substring(TOTAL_GC_COUNT_PREFIX.length())));
            return;
        }
        if (str.startsWith(TOTAL_BLOCKING_GC_TIME_PREFIX)) {
            getOrCreateArtContext().setGcBlockingTime(parseTimeMs(str.substring(TOTAL_BLOCKING_GC_TIME_PREFIX.length())));
        } else if (str.startsWith(TOTAL_BLOCKING_GC_COUNT_PREFIX)) {
            getOrCreateArtContext().setGcBlockingCount(parseLongOrNull(str.substring(TOTAL_BLOCKING_GC_COUNT_PREFIX.length())));
        } else if (str.startsWith(TOTAL_PRE_OOME_GC_COUNT_PREFIX)) {
            getOrCreateArtContext().setGcPreOomeCount(parseLongOrNull(str.substring(TOTAL_PRE_OOME_GC_COUNT_PREFIX.length())));
        }
    }

    private ArtContext getOrCreateArtContext() {
        if (this.artContext == null) {
            this.artContext = new ArtContext();
        }
        return this.artContext;
    }

    private Long parsePrettySize(String str) {
        String trim = str.trim();
        if (trim.endsWith("GB")) {
            return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1073741824);
        }
        if (trim.endsWith("MB")) {
            return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1048576);
        }
        if (trim.endsWith("KB")) {
            return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 2)) * 1024);
        }
        if (trim.endsWith("B")) {
            return Long.valueOf(Long.parseLong(trim.substring(0, trim.length() - 1)));
        }
        return null;
    }

    private static Double parseTimeMs(String str) {
        String trim = str.trim();
        if (trim.equals(AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            return Double.valueOf(ReactExoplayerView.DEFAULT_MIN_BUFFER_MEMORY_RESERVE);
        }
        if (trim.endsWith("ms")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)));
        }
        if (trim.endsWith("ns")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000000.0d);
        }
        if (trim.endsWith("us")) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 2)) / 1000.0d);
        }
        if (trim.endsWith(CmcdData.STREAMING_FORMAT_SS)) {
            return Double.valueOf(Double.parseDouble(trim.substring(0, trim.length() - 1)) * 1000.0d);
        }
        return null;
    }

    private static Long parseLongOrNull(String str) {
        try {
            return Long.valueOf(Long.parseLong(str.trim()));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
