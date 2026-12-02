package okhttp3.internal.cache;

import com.onesignal.outcomes.OSOutcomeConstants;
import g5.d;
import g5.r;
import java.io.Closeable;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.j;
import okio.j0;
import okio.l;
import okio.n;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class DiskLruCache implements Closeable, Flushable, Lockable {
    private final int appVersion;
    private boolean civilizedFileSystem;

    @NotNull
    private final TaskQueue cleanupQueue;

    @NotNull
    private final DiskLruCache$cleanupTask$1 cleanupTask;
    private boolean closed;

    @NotNull
    private final o0 directory;

    @NotNull
    private final j fileSystem;
    private boolean hasJournalErrors;
    private boolean initialized;

    @NotNull
    private final o0 journalFile;

    @NotNull
    private final o0 journalFileBackup;

    @NotNull
    private final o0 journalFileTmp;

    @Nullable
    private BufferedSink journalWriter;

    @NotNull
    private final LinkedHashMap<String, Entry> lruEntries;
    private long maxSize;
    private boolean mostRecentRebuildFailed;
    private boolean mostRecentTrimFailed;
    private long nextSequenceNumber;
    private int redundantOpCount;
    private long size;
    private final int valueCount;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE = "journal";

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE_TEMP = "journal.tmp";

    @JvmField
    @NotNull
    public static final String JOURNAL_FILE_BACKUP = "journal.bkp";

    @JvmField
    @NotNull
    public static final String MAGIC = "libcore.io.DiskLruCache";

    @JvmField
    @NotNull
    public static final String VERSION_1 = "1";

    @JvmField
    public static final long ANY_SEQUENCE_NUMBER = -1;

    @JvmField
    @NotNull
    public static final kotlin.text.j LEGAL_KEY_PATTERN = new kotlin.text.j("[a-z0-9_-]{1,120}");

    @JvmField
    @NotNull
    public static final String CLEAN = "CLEAN";

    @JvmField
    @NotNull
    public static final String DIRTY = "DIRTY";

    @JvmField
    @NotNull
    public static final String REMOVE = "REMOVE";

    @JvmField
    @NotNull
    public static final String READ = "READ";

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public final class Editor {
        private boolean done;

        @NotNull
        private final Entry entry;
        final /* synthetic */ DiskLruCache this$0;

        @Nullable
        private final boolean[] written;

        public Editor(@NotNull DiskLruCache diskLruCache, Entry entry) {
            boolean[] zArr;
            h.f(entry, "entry");
            this.this$0 = diskLruCache;
            this.entry = entry;
            if (entry.getReadable$okhttp()) {
                zArr = null;
            } else {
                zArr = new boolean[diskLruCache.getValueCount$okhttp()];
            }
            this.written = zArr;
        }

        public static final r newSink$lambda$0$0(DiskLruCache diskLruCache, Editor editor, IOException iOException) {
            h.f(iOException, "it");
            synchronized (diskLruCache) {
                editor.detach$okhttp();
            }
            return r.f11914a;
        }

        public final void abort() {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (!this.done) {
                        if (h.a(this.entry.getCurrentEditor$okhttp(), this)) {
                            diskLruCache.completeEdit$okhttp(this, false);
                        }
                        this.done = true;
                        r rVar = r.f11914a;
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void commit() {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                try {
                    if (!this.done) {
                        if (h.a(this.entry.getCurrentEditor$okhttp(), this)) {
                            diskLruCache.completeEdit$okhttp(this, true);
                        }
                        this.done = true;
                        r rVar = r.f11914a;
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void detach$okhttp() {
            if (h.a(this.entry.getCurrentEditor$okhttp(), this)) {
                if (this.this$0.civilizedFileSystem) {
                    this.this$0.completeEdit$okhttp(this, false);
                } else {
                    this.entry.setZombie$okhttp(true);
                }
            }
        }

        @NotNull
        public final Entry getEntry$okhttp() {
            return this.entry;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.written;
        }

        @NotNull
        public final Sink newSink(int i6) {
            final DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                if (!this.done) {
                    if (!h.a(this.entry.getCurrentEditor$okhttp(), this)) {
                        return j0.a();
                    }
                    if (!this.entry.getReadable$okhttp()) {
                        boolean[] zArr = this.written;
                        h.c(zArr);
                        zArr[i6] = true;
                    }
                    try {
                        return new FaultHidingSink(diskLruCache.getFileSystem$okhttp().sink(this.entry.getDirtyFiles$okhttp().get(i6)), new Function1() { // from class: okhttp3.internal.cache.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                r newSink$lambda$0$0;
                                newSink$lambda$0$0 = DiskLruCache.Editor.newSink$lambda$0$0(DiskLruCache.this, this, (IOException) obj);
                                return newSink$lambda$0$0;
                            }
                        });
                    } catch (FileNotFoundException unused) {
                        return j0.a();
                    }
                }
                throw new IllegalStateException("Check failed.");
            }
        }

        @Nullable
        public final Source newSource(int i6) {
            DiskLruCache diskLruCache = this.this$0;
            synchronized (diskLruCache) {
                if (!this.done) {
                    Source source = null;
                    if (!this.entry.getReadable$okhttp() || !h.a(this.entry.getCurrentEditor$okhttp(), this) || this.entry.getZombie$okhttp()) {
                        return null;
                    }
                    try {
                        source = diskLruCache.getFileSystem$okhttp().source(this.entry.getCleanFiles$okhttp().get(i6));
                    } catch (FileNotFoundException unused) {
                    }
                    return source;
                }
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class Entry {

        @NotNull
        private final List<o0> cleanFiles;

        @Nullable
        private Editor currentEditor;

        @NotNull
        private final List<o0> dirtyFiles;

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private int lockingSourceCount;
        private boolean readable;
        private long sequenceNumber;
        final /* synthetic */ DiskLruCache this$0;
        private boolean zombie;

        public Entry(@NotNull DiskLruCache diskLruCache, String str) {
            h.f(str, "key");
            this.this$0 = diskLruCache;
            this.key = str;
            this.lengths = new long[diskLruCache.getValueCount$okhttp()];
            this.cleanFiles = new ArrayList();
            this.dirtyFiles = new ArrayList();
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            int valueCount$okhttp = diskLruCache.getValueCount$okhttp();
            for (int i6 = 0; i6 < valueCount$okhttp; i6++) {
                sb.append(i6);
                List<o0> list = this.cleanFiles;
                o0 directory = this.this$0.getDirectory();
                String sb2 = sb.toString();
                h.e(sb2, "toString(...)");
                list.add(directory.i(sb2));
                sb.append(".tmp");
                List<o0> list2 = this.dirtyFiles;
                o0 directory2 = this.this$0.getDirectory();
                String sb3 = sb.toString();
                h.e(sb3, "toString(...)");
                list2.add(directory2.i(sb3));
                sb.setLength(length);
            }
        }

        private final Void invalidLengths(List<String> list) {
            throw new IOException("unexpected journal line: " + list);
        }

        private final Source newSource(int i6) {
            Source source = this.this$0.getFileSystem$okhttp().source(this.cleanFiles.get(i6));
            if (this.this$0.civilizedFileSystem) {
                return source;
            }
            this.lockingSourceCount++;
            final DiskLruCache diskLruCache = this.this$0;
            return new n(source) { // from class: okhttp3.internal.cache.DiskLruCache$Entry$newSource$1
                private boolean closed;

                @Override // okio.n, okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                    super.close();
                    if (!this.closed) {
                        this.closed = true;
                        DiskLruCache diskLruCache2 = diskLruCache;
                        DiskLruCache.Entry entry = this;
                        synchronized (diskLruCache2) {
                            try {
                                entry.setLockingSourceCount$okhttp(entry.getLockingSourceCount$okhttp() - 1);
                                if (entry.getLockingSourceCount$okhttp() == 0 && entry.getZombie$okhttp()) {
                                    diskLruCache2.removeEntry$okhttp(entry);
                                }
                                r rVar = r.f11914a;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            };
        }

        @NotNull
        public final List<o0> getCleanFiles$okhttp() {
            return this.cleanFiles;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.currentEditor;
        }

        @NotNull
        public final List<o0> getDirtyFiles$okhttp() {
            return this.dirtyFiles;
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.key;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.lengths;
        }

        public final int getLockingSourceCount$okhttp() {
            return this.lockingSourceCount;
        }

        public final boolean getReadable$okhttp() {
            return this.readable;
        }

        public final long getSequenceNumber$okhttp() {
            return this.sequenceNumber;
        }

        public final boolean getZombie$okhttp() {
            return this.zombie;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor editor) {
            this.currentEditor = editor;
        }

        public final void setLengths$okhttp(@NotNull List<String> list) {
            h.f(list, "strings");
            if (list.size() == this.this$0.getValueCount$okhttp()) {
                try {
                    int size = list.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        this.lengths[i6] = Long.parseLong(list.get(i6));
                    }
                    return;
                } catch (NumberFormatException unused) {
                    invalidLengths(list);
                    throw new d();
                }
            }
            invalidLengths(list);
            throw new d();
        }

        public final void setLockingSourceCount$okhttp(int i6) {
            this.lockingSourceCount = i6;
        }

        public final void setReadable$okhttp(boolean z6) {
            this.readable = z6;
        }

        public final void setSequenceNumber$okhttp(long j6) {
            this.sequenceNumber = j6;
        }

        public final void setZombie$okhttp(boolean z6) {
            this.zombie = z6;
        }

        @Nullable
        public final Snapshot snapshot$okhttp() {
            DiskLruCache diskLruCache = this.this$0;
            if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(diskLruCache)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
            }
            if (!this.readable) {
                return null;
            }
            if (!this.this$0.civilizedFileSystem && (this.currentEditor != null || this.zombie)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.lengths.clone();
            int i6 = 0;
            try {
                int valueCount$okhttp = this.this$0.getValueCount$okhttp();
                for (int i7 = 0; i7 < valueCount$okhttp; i7++) {
                    arrayList.add(newSource(i7));
                }
                return new Snapshot(this.this$0, this.key, this.sequenceNumber, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    _UtilCommonKt.closeQuietly((Source) obj);
                }
                try {
                    this.this$0.removeEntry$okhttp(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void writeLengths$okhttp(@NotNull BufferedSink bufferedSink) {
            h.f(bufferedSink, "writer");
            for (long j6 : this.lengths) {
                bufferedSink.writeByte(32).o0(j6);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public final class Snapshot implements Closeable {

        @NotNull
        private final String key;

        @NotNull
        private final long[] lengths;
        private final long sequenceNumber;

        @NotNull
        private final List<Source> sources;
        final /* synthetic */ DiskLruCache this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public Snapshot(@NotNull DiskLruCache diskLruCache, String str, @NotNull long j6, @NotNull List<? extends Source> list, long[] jArr) {
            h.f(str, "key");
            h.f(list, OSOutcomeConstants.OUTCOME_SOURCES);
            h.f(jArr, "lengths");
            this.this$0 = diskLruCache;
            this.key = str;
            this.sequenceNumber = j6;
            this.sources = list;
            this.lengths = jArr;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator<Source> it = this.sources.iterator();
            while (it.hasNext()) {
                _UtilCommonKt.closeQuietly(it.next());
            }
        }

        @Nullable
        public final Editor edit() {
            return this.this$0.edit(this.key, this.sequenceNumber);
        }

        public final long getLength(int i6) {
            return this.lengths[i6];
        }

        @NotNull
        public final Source getSource(int i6) {
            return this.sources.get(i6);
        }

        @NotNull
        public final String key() {
            return this.key;
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [okhttp3.internal.cache.DiskLruCache$cleanupTask$1] */
    public DiskLruCache(@NotNull j jVar, @NotNull o0 o0Var, int i6, int i7, long j6, @NotNull TaskRunner taskRunner) {
        h.f(jVar, "fileSystem");
        h.f(o0Var, "directory");
        h.f(taskRunner, "taskRunner");
        this.directory = o0Var;
        this.appVersion = i6;
        this.valueCount = i7;
        this.fileSystem = new l(jVar) { // from class: okhttp3.internal.cache.DiskLruCache$fileSystem$1
            @Override // okio.l, okio.j
            public Sink sink(o0 o0Var2, boolean z6) {
                h.f(o0Var2, "file");
                o0 g6 = o0Var2.g();
                if (g6 != null) {
                    createDirectories(g6);
                }
                return super.sink(o0Var2, z6);
            }
        };
        this.maxSize = j6;
        this.lruEntries = new LinkedHashMap<>(0, 0.75f, true);
        this.cleanupQueue = taskRunner.newQueue();
        this.cleanupTask = new Task(_UtilJvmKt.okHttpName + " Cache") { // from class: okhttp3.internal.cache.DiskLruCache$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                boolean z6;
                BufferedSink bufferedSink;
                boolean journalRebuildRequired;
                DiskLruCache diskLruCache = DiskLruCache.this;
                synchronized (diskLruCache) {
                    z6 = diskLruCache.initialized;
                    if (!z6 || diskLruCache.getClosed$okhttp()) {
                        return -1L;
                    }
                    try {
                        diskLruCache.trimToSize();
                    } catch (IOException unused) {
                        diskLruCache.mostRecentTrimFailed = true;
                    }
                    try {
                        journalRebuildRequired = diskLruCache.journalRebuildRequired();
                        if (journalRebuildRequired) {
                            diskLruCache.rebuildJournal$okhttp();
                            diskLruCache.redundantOpCount = 0;
                        }
                    } catch (IOException unused2) {
                        diskLruCache.mostRecentRebuildFailed = true;
                        bufferedSink = diskLruCache.journalWriter;
                        if (bufferedSink != null) {
                            _UtilCommonKt.closeQuietly(bufferedSink);
                        }
                        diskLruCache.journalWriter = j0.b(j0.a());
                    }
                    return -1L;
                }
            }
        };
        if (j6 > 0) {
            if (i7 > 0) {
                this.journalFile = o0Var.i(JOURNAL_FILE);
                this.journalFileTmp = o0Var.i(JOURNAL_FILE_TEMP);
                this.journalFileBackup = o0Var.i(JOURNAL_FILE_BACKUP);
                return;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private final synchronized void checkNotClosed() {
        if (this.closed) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache diskLruCache, String str, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = ANY_SEQUENCE_NUMBER;
        }
        return diskLruCache.edit(str, j6);
    }

    public final boolean journalRebuildRequired() {
        int i6 = this.redundantOpCount;
        if (i6 >= 2000 && i6 >= this.lruEntries.size()) {
            return true;
        }
        return false;
    }

    private final BufferedSink newJournalWriter() {
        return j0.b(new FaultHidingSink(this.fileSystem.appendingSink(this.journalFile), new Function1() { // from class: okhttp3.internal.cache.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                r newJournalWriter$lambda$0;
                newJournalWriter$lambda$0 = DiskLruCache.newJournalWriter$lambda$0(DiskLruCache.this, (IOException) obj);
                return newJournalWriter$lambda$0;
            }
        }));
    }

    public static final r newJournalWriter$lambda$0(DiskLruCache diskLruCache, IOException iOException) {
        h.f(iOException, "it");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(diskLruCache)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + diskLruCache);
        }
        diskLruCache.hasJournalErrors = true;
        return r.f11914a;
    }

    private final void processJournal() {
        _UtilCommonKt.deleteIfExists(this.fileSystem, this.journalFileTmp);
        Iterator<Entry> it = this.lruEntries.values().iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            h.e(next, "next(...)");
            Entry entry = next;
            int i6 = 0;
            if (entry.getCurrentEditor$okhttp() == null) {
                int i7 = this.valueCount;
                while (i6 < i7) {
                    this.size += entry.getLengths$okhttp()[i6];
                    i6++;
                }
            } else {
                entry.setCurrentEditor$okhttp(null);
                int i8 = this.valueCount;
                while (i6 < i8) {
                    _UtilCommonKt.deleteIfExists(this.fileSystem, entry.getCleanFiles$okhttp().get(i6));
                    _UtilCommonKt.deleteIfExists(this.fileSystem, entry.getDirtyFiles$okhttp().get(i6));
                    i6++;
                }
                it.remove();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void readJournal() {
        BufferedSource c7 = j0.c(this.fileSystem.source(this.journalFile));
        try {
            String X = c7.X();
            String X2 = c7.X();
            String X3 = c7.X();
            String X4 = c7.X();
            String X5 = c7.X();
            if (h.a(MAGIC, X) && h.a(VERSION_1, X2) && h.a(String.valueOf(this.appVersion), X3) && h.a(String.valueOf(this.valueCount), X4) && X5.length() <= 0) {
                int i6 = 0;
                while (true) {
                    try {
                        readJournalLine(c7.X());
                        i6++;
                    } catch (EOFException unused) {
                        this.redundantOpCount = i6 - this.lruEntries.size();
                        if (!c7.u()) {
                            rebuildJournal$okhttp();
                        } else {
                            BufferedSink bufferedSink = this.journalWriter;
                            if (bufferedSink != null) {
                                _UtilCommonKt.closeQuietly(bufferedSink);
                            }
                            this.journalWriter = newJournalWriter();
                        }
                        r rVar = r.f11914a;
                        if (c7 != null) {
                            try {
                                c7.close();
                            } catch (Throwable th) {
                                th = th;
                                if (th == null) {
                                    return;
                                } else {
                                    throw th;
                                }
                            }
                        }
                        th = null;
                        if (th == null) {
                        }
                    }
                }
            } else {
                throw new IOException("unexpected journal header: [" + X + ", " + X2 + ", " + X4 + ", " + X5 + ']');
            }
        } catch (Throwable th2) {
            th = th2;
            if (c7 != null) {
                try {
                    c7.close();
                } catch (Throwable th3) {
                    g5.b.a(th, th3);
                }
            }
            if (th == null) {
            }
        }
    }

    private final void readJournalLine(String str) {
        String substring;
        int R = kotlin.text.l.R(str, ' ', 0, false, 6, null);
        if (R != -1) {
            int i6 = R + 1;
            int R2 = kotlin.text.l.R(str, ' ', i6, false, 4, null);
            if (R2 == -1) {
                substring = str.substring(i6);
                h.e(substring, "substring(...)");
                String str2 = REMOVE;
                if (R == str2.length() && kotlin.text.l.C(str, str2, false, 2, null)) {
                    this.lruEntries.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i6, R2);
                h.e(substring, "substring(...)");
            }
            Entry entry = this.lruEntries.get(substring);
            if (entry == null) {
                entry = new Entry(this, substring);
                this.lruEntries.put(substring, entry);
            }
            if (R2 != -1) {
                String str3 = CLEAN;
                if (R == str3.length() && kotlin.text.l.C(str, str3, false, 2, null)) {
                    String substring2 = str.substring(R2 + 1);
                    h.e(substring2, "substring(...)");
                    List<String> p02 = kotlin.text.l.p0(substring2, new char[]{' '}, false, 0, 6, null);
                    entry.setReadable$okhttp(true);
                    entry.setCurrentEditor$okhttp(null);
                    entry.setLengths$okhttp(p02);
                    return;
                }
            }
            if (R2 == -1) {
                String str4 = DIRTY;
                if (R == str4.length() && kotlin.text.l.C(str, str4, false, 2, null)) {
                    entry.setCurrentEditor$okhttp(new Editor(this, entry));
                    return;
                }
            }
            if (R2 == -1) {
                String str5 = READ;
                if (R == str5.length() && kotlin.text.l.C(str, str5, false, 2, null)) {
                    return;
                }
            }
            throw new IOException("unexpected journal line: " + str);
        }
        throw new IOException("unexpected journal line: " + str);
    }

    private final boolean removeOldestEntry() {
        for (Entry entry : this.lruEntries.values()) {
            h.e(entry, "next(...)");
            Entry entry2 = entry;
            if (!entry2.getZombie$okhttp()) {
                removeEntry$okhttp(entry2);
                return true;
            }
        }
        return false;
    }

    private final void validateKey(String str) {
        if (LEGAL_KEY_PATTERN.b(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        Editor currentEditor$okhttp;
        try {
            if (this.initialized && !this.closed) {
                Collection<Entry> values = this.lruEntries.values();
                h.e(values, "<get-values>(...)");
                for (Entry entry : (Entry[]) values.toArray(new Entry[0])) {
                    h.c(entry);
                    if (entry.getCurrentEditor$okhttp() != null && (currentEditor$okhttp = entry.getCurrentEditor$okhttp()) != null) {
                        currentEditor$okhttp.detach$okhttp();
                    }
                }
                trimToSize();
                BufferedSink bufferedSink = this.journalWriter;
                if (bufferedSink != null) {
                    _UtilCommonKt.closeQuietly(bufferedSink);
                }
                this.journalWriter = null;
                this.closed = true;
                return;
            }
            this.closed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void completeEdit$okhttp(@NotNull Editor editor, boolean z6) {
        long j6;
        h.f(editor, "editor");
        Entry entry$okhttp = editor.getEntry$okhttp();
        if (h.a(entry$okhttp.getCurrentEditor$okhttp(), editor)) {
            if (z6 && !entry$okhttp.getReadable$okhttp()) {
                int i6 = this.valueCount;
                for (int i7 = 0; i7 < i6; i7++) {
                    boolean[] written$okhttp = editor.getWritten$okhttp();
                    h.c(written$okhttp);
                    if (written$okhttp[i7]) {
                        if (!this.fileSystem.exists(entry$okhttp.getDirtyFiles$okhttp().get(i7))) {
                            editor.abort();
                            return;
                        }
                    } else {
                        editor.abort();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                    }
                }
            }
            int i8 = this.valueCount;
            for (int i9 = 0; i9 < i8; i9++) {
                o0 o0Var = entry$okhttp.getDirtyFiles$okhttp().get(i9);
                if (z6 && !entry$okhttp.getZombie$okhttp()) {
                    if (this.fileSystem.exists(o0Var)) {
                        o0 o0Var2 = entry$okhttp.getCleanFiles$okhttp().get(i9);
                        this.fileSystem.atomicMove(o0Var, o0Var2);
                        long j7 = entry$okhttp.getLengths$okhttp()[i9];
                        Long c7 = this.fileSystem.metadata(o0Var2).c();
                        if (c7 != null) {
                            j6 = c7.longValue();
                        } else {
                            j6 = 0;
                        }
                        entry$okhttp.getLengths$okhttp()[i9] = j6;
                        this.size = (this.size - j7) + j6;
                    }
                } else {
                    _UtilCommonKt.deleteIfExists(this.fileSystem, o0Var);
                }
            }
            entry$okhttp.setCurrentEditor$okhttp(null);
            if (entry$okhttp.getZombie$okhttp()) {
                removeEntry$okhttp(entry$okhttp);
                return;
            }
            this.redundantOpCount++;
            BufferedSink bufferedSink = this.journalWriter;
            h.c(bufferedSink);
            if (!entry$okhttp.getReadable$okhttp() && !z6) {
                this.lruEntries.remove(entry$okhttp.getKey$okhttp());
                bufferedSink.H(REMOVE).writeByte(32);
                bufferedSink.H(entry$okhttp.getKey$okhttp());
                bufferedSink.writeByte(10);
                bufferedSink.flush();
                if (this.size <= this.maxSize || journalRebuildRequired()) {
                    TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
                }
                return;
            }
            entry$okhttp.setReadable$okhttp(true);
            bufferedSink.H(CLEAN).writeByte(32);
            bufferedSink.H(entry$okhttp.getKey$okhttp());
            entry$okhttp.writeLengths$okhttp(bufferedSink);
            bufferedSink.writeByte(10);
            if (z6) {
                long j8 = this.nextSequenceNumber;
                this.nextSequenceNumber = 1 + j8;
                entry$okhttp.setSequenceNumber$okhttp(j8);
            }
            bufferedSink.flush();
            if (this.size <= this.maxSize) {
            }
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void delete() {
        close();
        _UtilCommonKt.deleteContents(this.fileSystem, this.directory);
    }

    @JvmOverloads
    @Nullable
    public final Editor edit(@NotNull String str) {
        h.f(str, "key");
        return edit$default(this, str, 0L, 2, null);
    }

    public final synchronized void evictAll() {
        try {
            initialize();
            Collection<Entry> values = this.lruEntries.values();
            h.e(values, "<get-values>(...)");
            for (Entry entry : (Entry[]) values.toArray(new Entry[0])) {
                h.c(entry);
                removeEntry$okhttp(entry);
            }
            this.mostRecentTrimFailed = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (!this.initialized) {
            return;
        }
        checkNotClosed();
        trimToSize();
        BufferedSink bufferedSink = this.journalWriter;
        h.c(bufferedSink);
        bufferedSink.flush();
    }

    @Nullable
    public final synchronized Snapshot get(@NotNull String str) {
        h.f(str, "key");
        initialize();
        checkNotClosed();
        validateKey(str);
        Entry entry = this.lruEntries.get(str);
        if (entry == null) {
            return null;
        }
        Snapshot snapshot$okhttp = entry.snapshot$okhttp();
        if (snapshot$okhttp == null) {
            return null;
        }
        this.redundantOpCount++;
        BufferedSink bufferedSink = this.journalWriter;
        h.c(bufferedSink);
        bufferedSink.H(READ).writeByte(32).H(str).writeByte(10);
        if (journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return snapshot$okhttp;
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    @NotNull
    public final o0 getDirectory() {
        return this.directory;
    }

    @NotNull
    public final j getFileSystem$okhttp() {
        return this.fileSystem;
    }

    @NotNull
    public final LinkedHashMap<String, Entry> getLruEntries$okhttp() {
        return this.lruEntries;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    public final int getValueCount$okhttp() {
        return this.valueCount;
    }

    public final synchronized void initialize() {
        try {
            if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
            if (this.initialized) {
                return;
            }
            if (this.fileSystem.exists(this.journalFileBackup)) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.delete(this.journalFileBackup);
                } else {
                    this.fileSystem.atomicMove(this.journalFileBackup, this.journalFile);
                }
            }
            this.civilizedFileSystem = _UtilCommonKt.isCivilized(this.fileSystem, this.journalFileBackup);
            if (this.fileSystem.exists(this.journalFile)) {
                try {
                    readJournal();
                    processJournal();
                    this.initialized = true;
                    return;
                } catch (IOException e6) {
                    Platform.Companion.get().log("DiskLruCache " + this.directory + " is corrupt: " + e6.getMessage() + ", removing", 5, e6);
                    try {
                        delete();
                        this.closed = false;
                    } catch (Throwable th) {
                        this.closed = false;
                        throw th;
                    }
                }
            }
            rebuildJournal$okhttp();
            this.initialized = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean isClosed() {
        return this.closed;
    }

    public final synchronized void rebuildJournal$okhttp() {
        Throwable th;
        try {
            BufferedSink bufferedSink = this.journalWriter;
            if (bufferedSink != null) {
                bufferedSink.close();
            }
            BufferedSink b7 = j0.b(this.fileSystem.sink(this.journalFileTmp, false));
            try {
                b7.H(MAGIC).writeByte(10);
                b7.H(VERSION_1).writeByte(10);
                b7.o0(this.appVersion).writeByte(10);
                b7.o0(this.valueCount).writeByte(10);
                b7.writeByte(10);
                for (Entry entry : this.lruEntries.values()) {
                    h.e(entry, "next(...)");
                    Entry entry2 = entry;
                    if (entry2.getCurrentEditor$okhttp() != null) {
                        b7.H(DIRTY).writeByte(32);
                        b7.H(entry2.getKey$okhttp());
                        b7.writeByte(10);
                    } else {
                        b7.H(CLEAN).writeByte(32);
                        b7.H(entry2.getKey$okhttp());
                        entry2.writeLengths$okhttp(b7);
                        b7.writeByte(10);
                    }
                }
                r rVar = r.f11914a;
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                th = null;
            } catch (Throwable th3) {
                if (b7 != null) {
                    try {
                        b7.close();
                    } catch (Throwable th4) {
                        g5.b.a(th3, th4);
                    }
                }
                th = th3;
            }
            if (th == null) {
                if (this.fileSystem.exists(this.journalFile)) {
                    this.fileSystem.atomicMove(this.journalFile, this.journalFileBackup);
                    this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                    _UtilCommonKt.deleteIfExists(this.fileSystem, this.journalFileBackup);
                } else {
                    this.fileSystem.atomicMove(this.journalFileTmp, this.journalFile);
                }
                BufferedSink bufferedSink2 = this.journalWriter;
                if (bufferedSink2 != null) {
                    _UtilCommonKt.closeQuietly(bufferedSink2);
                }
                this.journalWriter = newJournalWriter();
                this.hasJournalErrors = false;
                this.mostRecentRebuildFailed = false;
            } else {
                throw th;
            }
        } catch (Throwable th5) {
            throw th5;
        }
    }

    public final synchronized boolean remove(@NotNull String str) {
        h.f(str, "key");
        initialize();
        checkNotClosed();
        validateKey(str);
        Entry entry = this.lruEntries.get(str);
        if (entry == null) {
            return false;
        }
        boolean removeEntry$okhttp = removeEntry$okhttp(entry);
        if (removeEntry$okhttp && this.size <= this.maxSize) {
            this.mostRecentTrimFailed = false;
        }
        return removeEntry$okhttp;
    }

    public final boolean removeEntry$okhttp(@NotNull Entry entry) {
        BufferedSink bufferedSink;
        h.f(entry, "entry");
        if (!this.civilizedFileSystem) {
            if (entry.getLockingSourceCount$okhttp() > 0 && (bufferedSink = this.journalWriter) != null) {
                bufferedSink.H(DIRTY);
                bufferedSink.writeByte(32);
                bufferedSink.H(entry.getKey$okhttp());
                bufferedSink.writeByte(10);
                bufferedSink.flush();
            }
            if (entry.getLockingSourceCount$okhttp() > 0 || entry.getCurrentEditor$okhttp() != null) {
                entry.setZombie$okhttp(true);
                return true;
            }
        }
        Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
        if (currentEditor$okhttp != null) {
            currentEditor$okhttp.detach$okhttp();
        }
        int i6 = this.valueCount;
        for (int i7 = 0; i7 < i6; i7++) {
            _UtilCommonKt.deleteIfExists(this.fileSystem, entry.getCleanFiles$okhttp().get(i7));
            this.size -= entry.getLengths$okhttp()[i7];
            entry.getLengths$okhttp()[i7] = 0;
        }
        this.redundantOpCount++;
        BufferedSink bufferedSink2 = this.journalWriter;
        if (bufferedSink2 != null) {
            bufferedSink2.H(REMOVE);
            bufferedSink2.writeByte(32);
            bufferedSink2.H(entry.getKey$okhttp());
            bufferedSink2.writeByte(10);
        }
        this.lruEntries.remove(entry.getKey$okhttp());
        if (journalRebuildRequired()) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
        return true;
    }

    public final void setClosed$okhttp(boolean z6) {
        this.closed = z6;
    }

    public final synchronized void setMaxSize(long j6) {
        this.maxSize = j6;
        if (this.initialized) {
            TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        }
    }

    public final synchronized long size() {
        initialize();
        return this.size;
    }

    @NotNull
    public final synchronized Iterator<Snapshot> snapshots() {
        initialize();
        return new DiskLruCache$snapshots$1(this);
    }

    public final void trimToSize() {
        while (this.size > this.maxSize) {
            if (!removeOldestEntry()) {
                return;
            }
        }
        this.mostRecentTrimFailed = false;
    }

    @JvmOverloads
    @Nullable
    public final synchronized Editor edit(@NotNull String str, long j6) {
        h.f(str, "key");
        initialize();
        checkNotClosed();
        validateKey(str);
        Entry entry = this.lruEntries.get(str);
        if (j6 != ANY_SEQUENCE_NUMBER && (entry == null || entry.getSequenceNumber$okhttp() != j6)) {
            return null;
        }
        if ((entry != null ? entry.getCurrentEditor$okhttp() : null) != null) {
            return null;
        }
        if (entry != null && entry.getLockingSourceCount$okhttp() != 0) {
            return null;
        }
        if (!this.mostRecentTrimFailed && !this.mostRecentRebuildFailed) {
            BufferedSink bufferedSink = this.journalWriter;
            h.c(bufferedSink);
            bufferedSink.H(DIRTY).writeByte(32).H(str).writeByte(10);
            bufferedSink.flush();
            if (this.hasJournalErrors) {
                return null;
            }
            if (entry == null) {
                entry = new Entry(this, str);
                this.lruEntries.put(str, entry);
            }
            Editor editor = new Editor(this, entry);
            entry.setCurrentEditor$okhttp(editor);
            return editor;
        }
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
        return null;
    }
}
