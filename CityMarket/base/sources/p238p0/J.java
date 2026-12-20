package p238p0;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: RemoteInput.java */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f34219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence[] f34220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f34223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<String> f34224g;

    /* JADX INFO: compiled from: RemoteInput.java */
    public static class a {
        private a() {
        }

        public static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static Bundle b(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    public static class b {
        private b() {
        }

        public static void a(J j10, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(J.a(j10), intent, map);
        }

        public static Set<String> b(Object obj) {
            return ((RemoteInput) obj).getAllowedDataTypes();
        }

        public static Map<String, Uri> c(Intent intent, String str) {
            return RemoteInput.getDataResultsFromIntent(intent, str);
        }

        public static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    public static class c {
        private c() {
        }

        public static int a(Object obj) {
            return ((RemoteInput) obj).getEditChoicesBeforeSending();
        }

        public static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    /* JADX INFO: compiled from: RemoteInput.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34225a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f34228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public CharSequence[] f34229e;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f34226b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bundle f34227c = new Bundle();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f34230f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f34231g = 0;

        public d(@NonNull String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f34225a = str;
        }
    }

    public J(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f34218a = str;
        this.f34219b = charSequence;
        this.f34220c = charSequenceArr;
        this.f34221d = z10;
        this.f34222e = i10;
        this.f34223f = bundle;
        this.f34224g = set;
        if (i10 == 2 && !z10) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static RemoteInput a(J j10) {
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(j10.f34218a).setLabel(j10.f34219b).setChoices(j10.f34220c).setAllowFreeFormInput(j10.f34221d).addExtras(j10.f34223f);
        Set<String> set = j10.f34224g;
        if (set != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                b.d(builderAddExtras, it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            c.b(builderAddExtras, j10.f34222e);
        }
        return builderAddExtras.build();
    }
}
