package t0;

import D.C0109u0;
import X2.AbstractC0239e4;
import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import h0.C1438i;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import n0.AbstractC1623b;

/* renamed from: t0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1739b {

    /* renamed from: a, reason: collision with root package name */
    public static final C1438i f11782a = new C1438i(2);

    /* renamed from: b, reason: collision with root package name */
    public static final C0109u0 f11783b = new C0109u0(6);

    public static c4.a a(Context context, List list) {
        String str;
        Typeface c6;
        Trace.beginSection(AbstractC0239e4.d("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            for (int i5 = 0; i5 < list.size(); i5++) {
                c cVar = (c) list.get(i5);
                if (Build.VERSION.SDK_INT < 31 || (c6 = o0.c.c((str = cVar.f11788e))) == null || o0.c.d(c6) == null) {
                    ProviderInfo b2 = b(context.getPackageManager(), cVar, context.getResources());
                    if (b2 == null) {
                        return new c4.a((char) 0, 6);
                    }
                    arrayList.add(c(context, cVar, b2.authority));
                } else {
                    arrayList.add(new g[]{new g(str, cVar.f11789f)});
                }
            }
            return new c4.a(arrayList);
        } finally {
            Trace.endSection();
        }
    }

    public static ProviderInfo b(PackageManager packageManager, c cVar, Resources resources) {
        Trace.beginSection(AbstractC0239e4.d("FontProvider.getProvider"));
        try {
            List list = cVar.f11787d;
            String str = cVar.f11784a;
            String str2 = cVar.f11785b;
            if (list == null) {
                list = AbstractC1623b.e(resources, 0);
            }
            C1738a c1738a = new C1738a();
            c1738a.f11779a = str;
            c1738a.f11780b = str2;
            c1738a.f11781c = list;
            C1438i c1438i = f11782a;
            ProviderInfo providerInfo = (ProviderInfo) c1438i.b(c1738a);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!resolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            C0109u0 c0109u0 = f11783b;
            Collections.sort(arrayList, c0109u0);
            for (int i5 = 0; i5 < list.size(); i5++) {
                ArrayList arrayList2 = new ArrayList((Collection) list.get(i5));
                Collections.sort(arrayList2, c0109u0);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i6), (byte[]) arrayList2.get(i6))) {
                            break;
                        }
                    }
                    c1438i.c(c1738a, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            Trace.endSection();
            return null;
        } finally {
            Trace.endSection();
        }
    }

    public static g[] c(Context context, c cVar, String str) {
        Trace.beginSection(AbstractC0239e4.d("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).build();
            Uri build2 = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).appendPath(Constants.FILE).build();
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection(AbstractC0239e4.d("ContentQueryWrapper.query"));
                try {
                    String[] strArr2 = {cVar.f11786c};
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e6) {
                            Log.w("FontsProvider", "Unable to query the content provider", e6);
                        }
                    }
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i5 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            arrayList2.add(new g(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, cVar.f11789f, i5));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (acquireUnstableContentProviderClient != null) {
                        acquireUnstableContentProviderClient.close();
                    }
                    return (g[]) arrayList.toArray(new g[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                if (acquireUnstableContentProviderClient != null) {
                    acquireUnstableContentProviderClient.close();
                }
                throw th;
            }
        } finally {
        }
    }
}
