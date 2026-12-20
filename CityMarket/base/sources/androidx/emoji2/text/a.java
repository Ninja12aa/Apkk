package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultEmojiCompatConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.emoji2.text.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultEmojiCompatConfig.java */
    public static class C0189a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f14840a;

        public C0189a(b bVar) {
            this.f14840a = bVar == null ? Build.VERSION.SDK_INT >= 28 ? new d() : new c() : bVar;
        }
    }

    /* JADX INFO: compiled from: DefaultEmojiCompatConfig.java */
    public static class b {
        public ProviderInfo a(@NonNull ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        @NonNull
        public Signature[] b(@NonNull PackageManager packageManager, @NonNull String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @NonNull
        public List c(@NonNull PackageManager packageManager, @NonNull Intent intent) {
            return Collections.emptyList();
        }
    }

    /* JADX INFO: compiled from: DefaultEmojiCompatConfig.java */
    public static class c extends b {
        @Override // androidx.emoji2.text.a.b
        public final ProviderInfo a(@NonNull ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.a.b
        @NonNull
        public final List c(@NonNull PackageManager packageManager, @NonNull Intent intent) {
            return packageManager.queryIntentContentProviders(intent, 0);
        }
    }

    /* JADX INFO: compiled from: DefaultEmojiCompatConfig.java */
    public static class d extends c {
        @Override // androidx.emoji2.text.a.b
        @NonNull
        public final Signature[] b(@NonNull PackageManager packageManager, @NonNull String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    private a() {
    }

    public static g a(@NonNull Context context) {
        ProviderInfo providerInfoA;
        B0.e eVar;
        ApplicationInfo applicationInfo;
        C0189a c0189a = new C0189a(null);
        PackageManager packageManager = context.getPackageManager();
        D0.f.f(packageManager, "Package manager required to locate emoji font provider");
        Intent intent = new Intent("androidx.content.action.LOAD_EMOJI_FONT");
        b bVar = c0189a.f14840a;
        Iterator it = bVar.c(packageManager, intent).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfoA = null;
                break;
            }
            providerInfoA = bVar.a((ResolveInfo) it.next());
            if (providerInfoA != null && (applicationInfo = providerInfoA.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfoA == null) {
            eVar = null;
        } else {
            try {
                String str = providerInfoA.authority;
                String str2 = providerInfoA.packageName;
                Signature[] signatureArrB = bVar.b(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrB) {
                    arrayList.add(signature.toByteArray());
                }
                eVar = new B0.e(str, str2, "emojicompat-emoji-font", (List<List<byte[]>>) Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e10);
                eVar = null;
            }
        }
        if (eVar == null) {
            return null;
        }
        return new g(context, eVar);
    }
}
