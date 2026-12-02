package k0;

import H.C0097r0;
import O2.AbstractC0379w5;
import Y.j;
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
import e0.AbstractC0916b;
import f0.AbstractC0932e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final j f11388a = new j(2);

    /* renamed from: b, reason: collision with root package name */
    public static final C0097r0 f11389b = new C0097r0(7);

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, D3.b] */
    public static D3.b a(Context context, List list) {
        String str;
        Typeface c6;
        Trace.beginSection(AbstractC0379w5.d("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < list.size(); i6++) {
                c cVar = (c) list.get(i6);
                if (Build.VERSION.SDK_INT >= 31 && (c6 = AbstractC0932e.c((str = cVar.f11394e))) != null && AbstractC0932e.d(c6) != null) {
                    arrayList.add(new g[]{new g(str, cVar.f11395f)});
                } else {
                    ProviderInfo b6 = b(context.getPackageManager(), cVar, context.getResources());
                    if (b6 == null) {
                        return new D3.b(8, (byte) 0);
                    }
                    arrayList.add(c(context, cVar, b6.authority));
                }
            }
            ?? obj = new Object();
            obj.f747a = 0;
            obj.f748b = arrayList;
            return obj;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [k0.a, java.lang.Object] */
    public static ProviderInfo b(PackageManager packageManager, c cVar, Resources resources) {
        C0097r0 c0097r0 = f11389b;
        j jVar = f11388a;
        Trace.beginSection(AbstractC0379w5.d("FontProvider.getProvider"));
        try {
            List list = cVar.f11393d;
            String str = cVar.f11390a;
            String str2 = cVar.f11391b;
            if (list == null) {
                list = AbstractC0916b.e(resources, 0);
            }
            ?? obj = new Object();
            obj.f11385a = str;
            obj.f11386b = str2;
            obj.f11387c = list;
            ProviderInfo providerInfo = (ProviderInfo) jVar.a(obj);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider != null) {
                if (resolveContentProvider.packageName.equals(str2)) {
                    Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                    ArrayList arrayList = new ArrayList();
                    for (Signature signature : signatureArr) {
                        arrayList.add(signature.toByteArray());
                    }
                    Collections.sort(arrayList, c0097r0);
                    for (int i6 = 0; i6 < list.size(); i6++) {
                        ArrayList arrayList2 = new ArrayList((Collection) list.get(i6));
                        Collections.sort(arrayList2, c0097r0);
                        if (arrayList.size() == arrayList2.size()) {
                            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                if (!Arrays.equals((byte[]) arrayList.get(i7), (byte[]) arrayList2.get(i7))) {
                                    break;
                                }
                            }
                            jVar.b(obj, resolveContentProvider);
                            return resolveContentProvider;
                        }
                    }
                    Trace.endSection();
                    return null;
                }
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
        } finally {
            Trace.endSection();
        }
    }

    public static g[] c(Context context, c cVar, String str) {
        int i6;
        int i7;
        Uri withAppendedId;
        int i8;
        boolean z3;
        Trace.beginSection(AbstractC0379w5.d("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection(AbstractC0379w5.d("ContentQueryWrapper.query"));
                try {
                    String[] strArr2 = {cVar.f11392c};
                    if (acquireUnstableContentProviderClient != null) {
                        try {
                            cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                        } catch (RemoteException e5) {
                            Log.w("FontsProvider", "Unable to query the content provider", e5);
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
                            if (columnIndex != -1) {
                                i6 = cursor.getInt(columnIndex);
                            } else {
                                i6 = 0;
                            }
                            if (columnIndex4 != -1) {
                                i7 = cursor.getInt(columnIndex4);
                            } else {
                                i7 = 0;
                            }
                            if (columnIndex3 == -1) {
                                withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                            } else {
                                withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                            }
                            Uri uri = withAppendedId;
                            if (columnIndex5 != -1) {
                                i8 = cursor.getInt(columnIndex5);
                            } else {
                                i8 = 400;
                            }
                            if (columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            arrayList2.add(new g(uri, i7, i8, z3, i6));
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
