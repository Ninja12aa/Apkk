package expo.modules.filesystem;

import android.net.Uri;
import android.os.FileObserver;
import androidx.core.app.NotificationCompat;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.share.internal.ShareConstants;
import com.onesignal.session.internal.outcomes.impl.OutcomeConstants;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.sharedobjects.SharedObject;
import io.sentry.protocol.FeatureFlag;
import io.sentry.protocol.FeatureFlags;
import io.sentry.protocol.SentryStackFrame;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: FileSystemWatcher.kt */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001:\u0006DEFGHIB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0010\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020#H\u0002J*\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*2\u001a\u0010,\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0*0-H\u0002J$\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020!0*2\f\u00101\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u001e\u00102\u001a\u00020#2\f\u00101\u001a\b\u0012\u0004\u0012\u00020+0*2\u0006\u00103\u001a\u00020/H\u0002JG\u00104\u001a\u00020#2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u001c2\u0006\u00108\u001a\u00020\u00132\u0006\u00109\u001a\u00020:2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u001cH\u0002J!\u0010A\u001a\u00020:*\b\u0012\u0004\u0012\u00020+0*2\u0006\u00107\u001a\u00020\u001cH\u0002¢\u0006\u0004\bB\u0010CR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R:\u0010\u001a\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001bj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d`\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "appContext", "Lexpo/modules/kotlin/AppContext;", ShareConstants.MEDIA_URI, "Landroid/net/Uri;", "options", "Lexpo/modules/filesystem/WatchOptions;", "<init>", "(Lexpo/modules/kotlin/AppContext;Landroid/net/Uri;Lexpo/modules/filesystem/WatchOptions;)V", "backgroundCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "watchedFile", "Ljava/io/File;", "watchedUri", "debounceDuration", "Lkotlin/time/Duration;", "J", "isWatchingDirectory", "", SentryStackFrame.JsonKeys.LOCK, "", "observer", "Landroid/os/FileObserver;", "debounceJob", "Lkotlinx/coroutines/Job;", "pendingEvents", "Ljava/util/LinkedHashMap;", "", "", "Lexpo/modules/filesystem/FileSystemWatcher$PendingEvent;", "Lkotlin/collections/LinkedHashMap;", "pendingMoveFrom", "Lexpo/modules/filesystem/FileSystemWatcher$PendingMove;", "start", "", "stop", "handleEvent", NotificationCompat.CATEGORY_EVENT, "Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;", "flushPendingEvents", "mergeEvents", "", "Lexpo/modules/filesystem/FileSystemWatcher$MergedEvent;", "eventsSnapshot", "", "emitPairedMoveEvents", "Lexpo/modules/filesystem/FileSystemWatcher$PairedMoves;", "moveFromEvents", "mergedEvents", "emitUnpairedEvents", "pairedMoves", "emitEvent", "type", "Lexpo/modules/filesystem/WatchEventType;", "path", "isDirectory", FeatureFlags.TYPE, "Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "newPath", "newPathIsDirectory", "emitEvent-ZsM1Sv4", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)V", "childUri", "changedPath", "flagsFor", "flagsFor-PQnVR-E", "(Ljava/util/List;Ljava/lang/String;)I", "PendingEvent", "PendingMove", "MergedEvent", "PairedMoves", "RawWatchEvent", "WatchEventFlags", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSystemWatcher extends SharedObject {
    private final CoroutineScope backgroundCoroutineScope;
    private final long debounceDuration;
    private Job debounceJob;
    private final boolean isWatchingDirectory;
    private final Object lock;
    private FileObserver observer;
    private final LinkedHashMap<String, List<PendingEvent>> pendingEvents;
    private final List<PendingMove> pendingMoveFrom;
    private final File watchedFile;
    private final Uri watchedUri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemWatcher(AppContext appContext, Uri uri, WatchOptions watchOptions) {
        super(appContext);
        long j;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.backgroundCoroutineScope = appContext.getBackgroundCoroutineScope();
        if (watchOptions == null) {
            j = FileSystemWatcherKt.DEFAULT_DEBOUNCE;
        } else {
            long debounce = watchOptions.getDebounce();
            Duration.Companion companion = Duration.INSTANCE;
            j = DurationKt.toDuration(debounce, DurationUnit.MILLISECONDS);
        }
        this.debounceDuration = j;
        this.lock = new Object();
        this.pendingEvents = new LinkedHashMap<>();
        this.pendingMoveFrom = new ArrayList();
        if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            throw new WatcherUnsupportedPathException(uri2);
        }
        String path = uri.getPath();
        if (path == null) {
            String uri3 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
            throw new WatcherSetupException(uri3);
        }
        File file = new File(path);
        this.watchedFile = file;
        if (!file.exists()) {
            throw new WatcherPathNotFoundException(path);
        }
        if (!file.canRead()) {
            throw new WatcherPermissionException(path);
        }
        this.watchedUri = Uri.fromFile(file);
        this.isWatchingDirectory = file.isDirectory();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [expo.modules.filesystem.FileSystemWatcher$start$1] */
    public final void start() {
        if (this.observer != null) {
            return;
        }
        final String path = this.watchedFile.getPath();
        ?? r1 = new FileObserver(path) { // from class: expo.modules.filesystem.FileSystemWatcher$start$1
            @Override // android.os.FileObserver
            public void onEvent(int event, String path2) {
                FileSystemWatcher.this.handleEvent(new FileSystemWatcher.RawWatchEvent(FileSystemWatcher.WatchEventFlags.m1550constructorimpl(event), path2, null));
            }
        };
        r1.startWatching();
        this.observer = (FileObserver) r1;
    }

    public final void stop() {
        FileObserver fileObserver = this.observer;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        this.observer = null;
        synchronized (this.lock) {
            Job job = this.debounceJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.debounceJob = null;
            this.pendingEvents.clear();
            this.pendingMoveFrom.clear();
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleEvent(RawWatchEvent event) {
        Job launch$default;
        if (event.isEmpty()) {
            return;
        }
        if (event.isSelfEvent()) {
            WatchEventType selfEventType = event.getSelfEventType();
            String uri = this.watchedUri.toString();
            Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
            m1538emitEventZsM1Sv4$default(this, selfEventType, uri, this.isWatchingDirectory, event.m1548getFlagsocRs8C0(), null, null, 48, null);
            stop();
            return;
        }
        boolean resolveIsDirectory = event.resolveIsDirectory(this.watchedFile, this.isWatchingDirectory);
        synchronized (this.lock) {
            if (WatchEventFlags.m1557isMoveFromimpl(event.m1548getFlagsocRs8C0()) && event.getChangedPath() != null) {
                this.pendingMoveFrom.add(new PendingMove(event.getChangedPath(), resolveIsDirectory));
            }
            LinkedHashMap<String, List<PendingEvent>> linkedHashMap = this.pendingEvents;
            String changedPath = event.getChangedPath();
            ArrayList arrayList = linkedHashMap.get(changedPath);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(changedPath, arrayList);
            }
            arrayList.add(new PendingEvent(event, resolveIsDirectory));
            Job job = this.debounceJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            launch$default = BuildersKt__Builders_commonKt.launch$default(this.backgroundCoroutineScope, null, null, new FileSystemWatcher$handleEvent$1$2(this, null), 3, null);
            this.debounceJob = launch$default;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.Map] */
    public final void flushPendingEvents() {
        List<PendingMove> list;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (this.lock) {
            LinkedHashMap<String, List<PendingEvent>> linkedHashMap = this.pendingEvents;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Object obj : linkedHashMap.entrySet()) {
                linkedHashMap2.put(((Map.Entry) obj).getKey(), CollectionsKt.toList((Iterable) ((Map.Entry) obj).getValue()));
            }
            objectRef.element = linkedHashMap2;
            list = CollectionsKt.toList(this.pendingMoveFrom);
            this.pendingEvents.clear();
            this.pendingMoveFrom.clear();
            this.debounceJob = null;
            Unit unit = Unit.INSTANCE;
        }
        List<MergedEvent> mergeEvents = mergeEvents((Map) objectRef.element);
        emitUnpairedEvents(mergeEvents, emitPairedMoveEvents(list, mergeEvents));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [expo.modules.filesystem.FileSystemWatcher$PendingMove] */
    /* JADX WARN: Type inference failed for: r4v4 */
    private final PairedMoves emitPairedMoveEvents(List<PendingMove> moveFromEvents, List<MergedEvent> mergedEvents) {
        ?? r4;
        ArrayList arrayList = new ArrayList();
        Iterator it = mergedEvents.iterator();
        while (true) {
            r4 = 0;
            r4 = 0;
            if (!it.hasNext()) {
                break;
            }
            MergedEvent mergedEvent = (MergedEvent) it.next();
            String changedPath = mergedEvent.getChangedPath();
            if (changedPath != null) {
                if (!WatchEventFlags.m1558isMoveToimpl(mergedEvent.m1543getFlagsocRs8C0())) {
                    changedPath = null;
                }
                if (changedPath != null) {
                    r4 = new PendingMove(changedPath, mergedEvent.isDirectory());
                }
            }
            if (r4 != 0) {
                arrayList.add(r4);
            }
        }
        ArrayList arrayList2 = arrayList;
        PairedMoves pairedMoves = new PairedMoves(r4, r4, 3, r4);
        int min = Math.min(moveFromEvents.size(), arrayList2.size());
        for (int i = 0; i < min; i++) {
            PendingMove pendingMove = moveFromEvents.get(i);
            PendingMove pendingMove2 = (PendingMove) arrayList2.get(i);
            m1537emitEventZsM1Sv4(WatchEventType.RENAMED, childUri(pendingMove.getPath()), pendingMove.isDirectory(), WatchEventFlags.m1562orM3vCxXk(m1539flagsForPQnVRE(mergedEvents, pendingMove.getPath()), m1539flagsForPQnVRE(mergedEvents, pendingMove2.getPath())), childUri(pendingMove2.getPath()), Boolean.valueOf(pendingMove2.isDirectory()));
            pairedMoves.getSources().add(pendingMove.getPath());
            pairedMoves.getDestinations().add(pendingMove2.getPath());
        }
        return pairedMoves;
    }

    private final void emitUnpairedEvents(List<MergedEvent> mergedEvents, PairedMoves pairedMoves) {
        for (MergedEvent mergedEvent : mergedEvents) {
            if (!mergedEvent.isPairedMove(pairedMoves)) {
                Iterator<WatchEventType> it = WatchEventFlags.m1564toUnifiedTypesimpl(mergedEvent.m1543getFlagsocRs8C0()).iterator();
                while (it.hasNext()) {
                    m1538emitEventZsM1Sv4$default(this, it.next(), childUri(mergedEvent.getChangedPath()), mergedEvent.isDirectory(), mergedEvent.m1543getFlagsocRs8C0(), null, null, 48, null);
                }
            }
        }
    }

    /* renamed from: emitEvent-ZsM1Sv4$default, reason: not valid java name */
    static /* synthetic */ void m1538emitEventZsM1Sv4$default(FileSystemWatcher fileSystemWatcher, WatchEventType watchEventType, String str, boolean z, int i, String str2, Boolean bool, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        if ((i2 & 32) != 0) {
            bool = null;
        }
        fileSystemWatcher.m1537emitEventZsM1Sv4(watchEventType, str, z, i, str2, bool);
    }

    /* renamed from: emitEvent-ZsM1Sv4, reason: not valid java name */
    private final void m1537emitEventZsM1Sv4(WatchEventType type, String path, boolean isDirectory, int flags, String newPath, Boolean newPathIsDirectory) {
        Boolean bool;
        if (newPath != null) {
            bool = Boolean.valueOf(newPathIsDirectory != null ? newPathIsDirectory.booleanValue() : isDirectory);
        } else {
            bool = null;
        }
        emit("change", new WatchEventPayload(type, path, isDirectory, flags, newPath, bool));
    }

    private final String childUri(String changedPath) {
        if (changedPath == null) {
            String uri = this.watchedUri.toString();
            Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
            return uri;
        }
        String uri2 = Uri.fromFile(new File(this.watchedFile, changedPath)).toString();
        Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
        return uri2;
    }

    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$PendingEvent;", "", NotificationCompat.CATEGORY_EVENT, "Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;", "isDirectory", "", "<init>", "(Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;Z)V", "getEvent", "()Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;", "()Z", FeatureFlags.TYPE, "Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "getFlags-ocRs8C0", "()I", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class PendingEvent {
        private final RawWatchEvent event;
        private final boolean isDirectory;

        public static /* synthetic */ PendingEvent copy$default(PendingEvent pendingEvent, RawWatchEvent rawWatchEvent, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                rawWatchEvent = pendingEvent.event;
            }
            if ((i & 2) != 0) {
                z = pendingEvent.isDirectory;
            }
            return pendingEvent.copy(rawWatchEvent, z);
        }

        /* renamed from: component1, reason: from getter */
        public final RawWatchEvent getEvent() {
            return this.event;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        public final PendingEvent copy(RawWatchEvent event, boolean isDirectory) {
            Intrinsics.checkNotNullParameter(event, "event");
            return new PendingEvent(event, isDirectory);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingEvent)) {
                return false;
            }
            PendingEvent pendingEvent = (PendingEvent) other;
            return Intrinsics.areEqual(this.event, pendingEvent.event) && this.isDirectory == pendingEvent.isDirectory;
        }

        public int hashCode() {
            return (this.event.hashCode() * 31) + Boolean.hashCode(this.isDirectory);
        }

        public String toString() {
            return "PendingEvent(event=" + this.event + ", isDirectory=" + this.isDirectory + ")";
        }

        public PendingEvent(RawWatchEvent event, boolean z) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.event = event;
            this.isDirectory = z;
        }

        public final RawWatchEvent getEvent() {
            return this.event;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }

        /* renamed from: getFlags-ocRs8C0, reason: not valid java name */
        public final int m1544getFlagsocRs8C0() {
            return this.event.m1548getFlagsocRs8C0();
        }
    }

    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0013"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$PendingMove;", "", "path", "", "isDirectory", "", "<init>", "(Ljava/lang/String;Z)V", "getPath", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class PendingMove {
        private final boolean isDirectory;
        private final String path;

        public static /* synthetic */ PendingMove copy$default(PendingMove pendingMove, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = pendingMove.path;
            }
            if ((i & 2) != 0) {
                z = pendingMove.isDirectory;
            }
            return pendingMove.copy(str, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        public final PendingMove copy(String path, boolean isDirectory) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new PendingMove(path, isDirectory);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingMove)) {
                return false;
            }
            PendingMove pendingMove = (PendingMove) other;
            return Intrinsics.areEqual(this.path, pendingMove.path) && this.isDirectory == pendingMove.isDirectory;
        }

        public int hashCode() {
            return (this.path.hashCode() * 31) + Boolean.hashCode(this.isDirectory);
        }

        public String toString() {
            return "PendingMove(path=" + this.path + ", isDirectory=" + this.isDirectory + ")";
        }

        public PendingMove(String path, boolean z) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.isDirectory = z;
        }

        public final String getPath() {
            return this.path;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }
    }

    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J0\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000f¨\u0006\u001f"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$MergedEvent;", "", "changedPath", "", FeatureFlags.TYPE, "Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "isDirectory", "", "<init>", "(Ljava/lang/String;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getChangedPath", "()Ljava/lang/String;", "getFlags-ocRs8C0", "()I", "I", "()Z", "isPairedMove", "pairedMoves", "Lexpo/modules/filesystem/FileSystemWatcher$PairedMoves;", "component1", "component2", "component2-ocRs8C0", "component3", "copy", "copy-yAwzcwU", "(Ljava/lang/String;IZ)Lexpo/modules/filesystem/FileSystemWatcher$MergedEvent;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class MergedEvent {
        private final String changedPath;
        private final int flags;
        private final boolean isDirectory;

        public /* synthetic */ MergedEvent(String str, int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i, z);
        }

        /* renamed from: copy-yAwzcwU$default, reason: not valid java name */
        public static /* synthetic */ MergedEvent m1540copyyAwzcwU$default(MergedEvent mergedEvent, String str, int i, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = mergedEvent.changedPath;
            }
            if ((i2 & 2) != 0) {
                i = mergedEvent.flags;
            }
            if ((i2 & 4) != 0) {
                z = mergedEvent.isDirectory;
            }
            return mergedEvent.m1542copyyAwzcwU(str, i, z);
        }

        /* renamed from: component1, reason: from getter */
        public final String getChangedPath() {
            return this.changedPath;
        }

        /* renamed from: component2-ocRs8C0, reason: not valid java name and from getter */
        public final int getFlags() {
            return this.flags;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        /* renamed from: copy-yAwzcwU, reason: not valid java name */
        public final MergedEvent m1542copyyAwzcwU(String changedPath, int flags, boolean isDirectory) {
            return new MergedEvent(changedPath, flags, isDirectory, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MergedEvent)) {
                return false;
            }
            MergedEvent mergedEvent = (MergedEvent) other;
            return Intrinsics.areEqual(this.changedPath, mergedEvent.changedPath) && WatchEventFlags.m1553equalsimpl0(this.flags, mergedEvent.flags) && this.isDirectory == mergedEvent.isDirectory;
        }

        public int hashCode() {
            String str = this.changedPath;
            return ((((str == null ? 0 : str.hashCode()) * 31) + WatchEventFlags.m1554hashCodeimpl(this.flags)) * 31) + Boolean.hashCode(this.isDirectory);
        }

        public String toString() {
            return "MergedEvent(changedPath=" + this.changedPath + ", flags=" + WatchEventFlags.m1563toStringimpl(this.flags) + ", isDirectory=" + this.isDirectory + ")";
        }

        private MergedEvent(String str, int i, boolean z) {
            this.changedPath = str;
            this.flags = i;
            this.isDirectory = z;
        }

        public final String getChangedPath() {
            return this.changedPath;
        }

        /* renamed from: getFlags-ocRs8C0, reason: not valid java name */
        public final int m1543getFlagsocRs8C0() {
            return this.flags;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }

        public final boolean isPairedMove(PairedMoves pairedMoves) {
            Intrinsics.checkNotNullParameter(pairedMoves, "pairedMoves");
            if (this.changedPath != null) {
                return pairedMoves.getSources().contains(this.changedPath) || pairedMoves.getDestinations().contains(this.changedPath);
            }
            return false;
        }
    }

    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$PairedMoves;", "", OutcomeConstants.OUTCOME_SOURCES, "", "", "destinations", "<init>", "(Ljava/util/Set;Ljava/util/Set;)V", "getSources", "()Ljava/util/Set;", "getDestinations", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class PairedMoves {
        private final Set<String> destinations;
        private final Set<String> sources;

        /* JADX WARN: Multi-variable type inference failed */
        public PairedMoves() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PairedMoves copy$default(PairedMoves pairedMoves, Set set, Set set2, int i, Object obj) {
            if ((i & 1) != 0) {
                set = pairedMoves.sources;
            }
            if ((i & 2) != 0) {
                set2 = pairedMoves.destinations;
            }
            return pairedMoves.copy(set, set2);
        }

        public final Set<String> component1() {
            return this.sources;
        }

        public final Set<String> component2() {
            return this.destinations;
        }

        public final PairedMoves copy(Set<String> sources, Set<String> destinations) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            return new PairedMoves(sources, destinations);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairedMoves)) {
                return false;
            }
            PairedMoves pairedMoves = (PairedMoves) other;
            return Intrinsics.areEqual(this.sources, pairedMoves.sources) && Intrinsics.areEqual(this.destinations, pairedMoves.destinations);
        }

        public int hashCode() {
            return (this.sources.hashCode() * 31) + this.destinations.hashCode();
        }

        public String toString() {
            return "PairedMoves(sources=" + this.sources + ", destinations=" + this.destinations + ")";
        }

        public PairedMoves(Set<String> sources, Set<String> destinations) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            this.sources = sources;
            this.destinations = destinations;
        }

        public /* synthetic */ PairedMoves(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new LinkedHashSet() : linkedHashSet, (i & 2) != 0 ? new LinkedHashSet() : linkedHashSet2);
        }

        public final Set<String> getSources() {
            return this.sources;
        }

        public final Set<String> getDestinations() {
            return this.destinations;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000eJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\tJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;", "", FeatureFlags.TYPE, "Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "changedPath", "", "<init>", "(ILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getFlags-ocRs8C0", "()I", "I", "getChangedPath", "()Ljava/lang/String;", "isEmpty", "", "()Z", "isSelfEvent", "selfEventType", "Lexpo/modules/filesystem/WatchEventType;", "getSelfEventType", "()Lexpo/modules/filesystem/WatchEventType;", "resolveIsDirectory", "watchedFile", "Ljava/io/File;", "defaultValue", "component1", "component1-ocRs8C0", "component2", "copy", "copy-_42QVCs", "(ILjava/lang/String;)Lexpo/modules/filesystem/FileSystemWatcher$RawWatchEvent;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class RawWatchEvent {
        private final String changedPath;
        private final int flags;

        public /* synthetic */ RawWatchEvent(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str);
        }

        /* renamed from: copy-_42QVCs$default, reason: not valid java name */
        public static /* synthetic */ RawWatchEvent m1545copy_42QVCs$default(RawWatchEvent rawWatchEvent, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = rawWatchEvent.flags;
            }
            if ((i2 & 2) != 0) {
                str = rawWatchEvent.changedPath;
            }
            return rawWatchEvent.m1547copy_42QVCs(i, str);
        }

        /* renamed from: component1-ocRs8C0, reason: not valid java name and from getter */
        public final int getFlags() {
            return this.flags;
        }

        /* renamed from: component2, reason: from getter */
        public final String getChangedPath() {
            return this.changedPath;
        }

        /* renamed from: copy-_42QVCs, reason: not valid java name */
        public final RawWatchEvent m1547copy_42QVCs(int flags, String changedPath) {
            return new RawWatchEvent(flags, changedPath, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawWatchEvent)) {
                return false;
            }
            RawWatchEvent rawWatchEvent = (RawWatchEvent) other;
            return WatchEventFlags.m1553equalsimpl0(this.flags, rawWatchEvent.flags) && Intrinsics.areEqual(this.changedPath, rawWatchEvent.changedPath);
        }

        public int hashCode() {
            int m1554hashCodeimpl = WatchEventFlags.m1554hashCodeimpl(this.flags) * 31;
            String str = this.changedPath;
            return m1554hashCodeimpl + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RawWatchEvent(flags=" + WatchEventFlags.m1563toStringimpl(this.flags) + ", changedPath=" + this.changedPath + ")";
        }

        private RawWatchEvent(int i, String str) {
            this.flags = i;
            this.changedPath = str;
        }

        public final String getChangedPath() {
            return this.changedPath;
        }

        /* renamed from: getFlags-ocRs8C0, reason: not valid java name */
        public final int m1548getFlagsocRs8C0() {
            return this.flags;
        }

        public final boolean isEmpty() {
            return WatchEventFlags.m1556isEmptyimpl(this.flags);
        }

        public final boolean isSelfEvent() {
            return WatchEventFlags.m1560isSelfEventimpl(this.flags);
        }

        public final WatchEventType getSelfEventType() {
            return WatchEventFlags.m1559isSelfDeleteimpl(this.flags) ? WatchEventType.DELETED : WatchEventType.RENAMED;
        }

        public final boolean resolveIsDirectory(File watchedFile, boolean defaultValue) {
            Intrinsics.checkNotNullParameter(watchedFile, "watchedFile");
            if (WatchEventFlags.m1555isDirectoryimpl(this.flags)) {
                return true;
            }
            return this.changedPath != null ? new File(watchedFile, this.changedPath).isDirectory() : defaultValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FileSystemWatcher.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0083@\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b)\u0010\u0005J\u0010\u0010*\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0011\u0010\u0012\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000bR\u0011\u0010\u0014\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000b\u0088\u0001\u0002¨\u0006/"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "", "rawValue", "", "constructor-impl", "(I)I", "getRawValue", "()I", "isEmpty", "", "isEmpty-impl", "(I)Z", "isDirectory", "isDirectory-impl", "isMoveFrom", "isMoveFrom-impl", "isMoveTo", "isMoveTo-impl", "isSelfDelete", "isSelfDelete-impl", "isSelfMove", "isSelfMove-impl", "isSelfEvent", "isSelfEvent-impl", "contains", FeatureFlag.JsonKeys.FLAG, "contains-impl", "(II)Z", "or", "other", "or-M3vCxXk", "(II)I", "toUnifiedTypes", "", "Lexpo/modules/filesystem/WatchEventType;", "toUnifiedTypes-impl", "(I)Ljava/util/List;", "equals", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", InAppPurchaseConstants.METHOD_TO_STRING, "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    static final class WatchEventFlags {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final int NONE = m1550constructorimpl(0);
        private final int rawValue;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ WatchEventFlags m1549boximpl(int i) {
            return new WatchEventFlags(i);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static int m1550constructorimpl(int i) {
            return i;
        }

        /* renamed from: contains-impl, reason: not valid java name */
        public static final boolean m1551containsimpl(int i, int i2) {
            return (i & i2) != 0;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m1552equalsimpl(int i, Object obj) {
            return (obj instanceof WatchEventFlags) && i == ((WatchEventFlags) obj).m1565unboximpl();
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m1553equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m1554hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        /* renamed from: isEmpty-impl, reason: not valid java name */
        public static final boolean m1556isEmptyimpl(int i) {
            return i == 0;
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m1563toStringimpl(int i) {
            return "WatchEventFlags(rawValue=" + i + ")";
        }

        public boolean equals(Object obj) {
            return m1552equalsimpl(this.rawValue, obj);
        }

        public int hashCode() {
            return m1554hashCodeimpl(this.rawValue);
        }

        public String toString() {
            return m1563toStringimpl(this.rawValue);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m1565unboximpl() {
            return this.rawValue;
        }

        private /* synthetic */ WatchEventFlags(int i) {
            this.rawValue = i;
        }

        public final int getRawValue() {
            return this.rawValue;
        }

        /* renamed from: isDirectory-impl, reason: not valid java name */
        public static final boolean m1555isDirectoryimpl(int i) {
            return m1551containsimpl(i, 1073741824);
        }

        /* renamed from: isMoveFrom-impl, reason: not valid java name */
        public static final boolean m1557isMoveFromimpl(int i) {
            return m1551containsimpl(i, 64);
        }

        /* renamed from: isMoveTo-impl, reason: not valid java name */
        public static final boolean m1558isMoveToimpl(int i) {
            return m1551containsimpl(i, 128);
        }

        /* renamed from: isSelfDelete-impl, reason: not valid java name */
        public static final boolean m1559isSelfDeleteimpl(int i) {
            return m1551containsimpl(i, 1024);
        }

        /* renamed from: isSelfMove-impl, reason: not valid java name */
        public static final boolean m1561isSelfMoveimpl(int i) {
            return m1551containsimpl(i, 2048);
        }

        /* renamed from: isSelfEvent-impl, reason: not valid java name */
        public static final boolean m1560isSelfEventimpl(int i) {
            return m1559isSelfDeleteimpl(i) || m1561isSelfMoveimpl(i);
        }

        /* renamed from: or-M3vCxXk, reason: not valid java name */
        public static final int m1562orM3vCxXk(int i, int i2) {
            return m1550constructorimpl(i | i2);
        }

        /* renamed from: toUnifiedTypes-impl, reason: not valid java name */
        public static final List<WatchEventType> m1564toUnifiedTypesimpl(int i) {
            ArrayList arrayList = new ArrayList();
            if (m1551containsimpl(i, 256)) {
                arrayList.add(WatchEventType.CREATED);
            }
            if (m1551containsimpl(i, 2)) {
                arrayList.add(WatchEventType.MODIFIED);
            }
            if (m1551containsimpl(i, 512)) {
                arrayList.add(WatchEventType.DELETED);
            }
            if (m1557isMoveFromimpl(i) || m1558isMoveToimpl(i)) {
                arrayList.add(WatchEventType.RENAMED);
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2.isEmpty()) {
                arrayList2 = CollectionsKt.listOf(WatchEventType.MODIFIED);
            }
            return arrayList2;
        }

        /* compiled from: FileSystemWatcher.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags$Companion;", "", "<init>", "()V", "NONE", "Lexpo/modules/filesystem/FileSystemWatcher$WatchEventFlags;", "getNONE-ocRs8C0", "()I", "I", "expo-file-system_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* renamed from: getNONE-ocRs8C0, reason: not valid java name */
            public final int m1566getNONEocRs8C0() {
                return WatchEventFlags.NONE;
            }
        }
    }

    /* renamed from: flagsFor-PQnVR-E, reason: not valid java name */
    private final int m1539flagsForPQnVRE(List<MergedEvent> list, String str) {
        Object obj;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((MergedEvent) obj).getChangedPath(), str)) {
                break;
            }
        }
        MergedEvent mergedEvent = (MergedEvent) obj;
        return mergedEvent != null ? mergedEvent.m1543getFlagsocRs8C0() : WatchEventFlags.INSTANCE.m1566getNONEocRs8C0();
    }

    private final List<MergedEvent> mergeEvents(Map<String, ? extends List<PendingEvent>> eventsSnapshot) {
        ArrayList arrayList = new ArrayList(eventsSnapshot.size());
        for (Map.Entry<String, ? extends List<PendingEvent>> entry : eventsSnapshot.entrySet()) {
            String key = entry.getKey();
            List<PendingEvent> value = entry.getValue();
            int m1566getNONEocRs8C0 = WatchEventFlags.INSTANCE.m1566getNONEocRs8C0();
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                m1566getNONEocRs8C0 = WatchEventFlags.m1562orM3vCxXk(m1566getNONEocRs8C0, ((PendingEvent) it.next()).m1544getFlagsocRs8C0());
            }
            boolean z = false;
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it2 = value.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((PendingEvent) it2.next()).isDirectory()) {
                        z = true;
                        break;
                    }
                }
            }
            arrayList.add(new MergedEvent(key, m1566getNONEocRs8C0, z, null));
        }
        return arrayList;
    }
}
