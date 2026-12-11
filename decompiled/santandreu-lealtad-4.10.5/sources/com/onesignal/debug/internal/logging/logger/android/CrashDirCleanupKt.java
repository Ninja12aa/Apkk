package com.onesignal.debug.internal.logging.logger.android;

import com.google.firebase.messaging.Constants;
import com.onesignal.core.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: CrashDirCleanup.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a@\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\u001a\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\u001a6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"CRASH_OWNED_SUFFIX", "", "formatCrashDirInventory", Constants.ScionAnalytics.PARAM_LABEL, "path", "entries", "", "Lcom/onesignal/debug/internal/logging/logger/android/CrashDirEntry;", "nowMs", "", "maxSample", "", "ownedSuffix", "isOwnedCrashFile", "", "name", "selectUnrecognizedEntries", "minAgeMillis", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CrashDirCleanupKt {
    public static final String CRASH_OWNED_SUFFIX = ".otlp";

    public static /* synthetic */ boolean isOwnedCrashFile$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = CRASH_OWNED_SUFFIX;
        }
        return isOwnedCrashFile(str, str2);
    }

    public static final boolean isOwnedCrashFile(String name, String ownedSuffix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(ownedSuffix, "ownedSuffix");
        return StringsKt.endsWith$default(name, ownedSuffix, false, 2, (Object) null);
    }

    public static /* synthetic */ List selectUnrecognizedEntries$default(List list, long j, long j2, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = CRASH_OWNED_SUFFIX;
        }
        return selectUnrecognizedEntries(list, j, j2, str);
    }

    public static final List<CrashDirEntry> selectUnrecognizedEntries(List<CrashDirEntry> entries, long j, long j2, String ownedSuffix) {
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(ownedSuffix, "ownedSuffix");
        ArrayList arrayList = new ArrayList();
        for (Object obj : entries) {
            CrashDirEntry crashDirEntry = (CrashDirEntry) obj;
            if (!isOwnedCrashFile(crashDirEntry.getName(), ownedSuffix) && j - crashDirEntry.getLastModifiedMs() >= j2) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ String formatCrashDirInventory$default(String str, String str2, List list, long j, int i, String str3, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str3 = CRASH_OWNED_SUFFIX;
        }
        return formatCrashDirInventory(str, str2, list, j, i, str3);
    }

    public static final String formatCrashDirInventory(String label, String path, List<CrashDirEntry> entries, final long j, int i, String ownedSuffix) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(entries, "entries");
        Intrinsics.checkNotNullParameter(ownedSuffix, "ownedSuffix");
        if (entries.isEmpty()) {
            return "OneSignal: Crash storage inventory [" + label + "] (" + path + "): empty";
        }
        List<CrashDirEntry> list = entries;
        int i2 = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (isOwnedCrashFile(((CrashDirEntry) it.next()).getName(), ownedSuffix) && (i2 = i2 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return "OneSignal: Crash storage inventory [" + label + "] (" + path + "): total=" + entries.size() + " otlp=" + i2 + " legacy=" + (entries.size() - i2) + " [" + CollectionsKt.joinToString$default(CollectionsKt.take(list, i), "; ", null, null, 0, null, new Function1<CrashDirEntry, CharSequence>() { // from class: com.onesignal.debug.internal.logging.logger.android.CrashDirCleanupKt$formatCrashDirInventory$summary$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(CrashDirEntry entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                return "name=" + entry.getName() + " bytes=" + entry.getLengthBytes() + " ageMs=" + (j - entry.getLastModifiedMs());
            }
        }, 30, null) + AbstractJsonLexerKt.END_LIST + (entries.size() > i ? " …(+" + (entries.size() - i) + " more)" : "");
    }
}
