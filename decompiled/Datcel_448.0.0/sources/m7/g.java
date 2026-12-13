package m7;

import a1.C0355g;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import androidx.lifecycle.G;
import e7.C0699k;
import e7.w;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import l0.AbstractActivityC0918A;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class g implements Z6.t, Z6.v {

    /* renamed from: a, reason: collision with root package name */
    public final String f14284a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractActivityC0918A f14285b;

    /* renamed from: c, reason: collision with root package name */
    public final C0995a f14286c;

    /* renamed from: d, reason: collision with root package name */
    public final C0995a f14287d;

    /* renamed from: e, reason: collision with root package name */
    public final G f14288e;

    /* renamed from: f, reason: collision with root package name */
    public final C0699k f14289f;

    /* renamed from: t, reason: collision with root package name */
    public final C0355g f14290t;

    /* renamed from: u, reason: collision with root package name */
    public final ExecutorService f14291u;

    /* renamed from: v, reason: collision with root package name */
    public int f14292v;

    /* renamed from: w, reason: collision with root package name */
    public Uri f14293w;

    /* renamed from: x, reason: collision with root package name */
    public p2.b f14294x;

    /* renamed from: y, reason: collision with root package name */
    public final Object f14295y;

    public g(AbstractActivityC0918A abstractActivityC0918A, C0995a c0995a, C0995a c0995a2) {
        G g2 = new G(abstractActivityC0918A, 20);
        C0699k c0699k = new C0699k();
        c0699k.f11800a = abstractActivityC0918A;
        C0355g c0355g = new C0355g(27);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        this.f14295y = new Object();
        this.f14285b = abstractActivityC0918A;
        this.f14286c = c0995a;
        this.f14284a = abstractActivityC0918A.getPackageName() + ".flutter.image_provider";
        this.f14288e = g2;
        this.f14289f = c0699k;
        this.f14290t = c0355g;
        this.f14287d = c0995a2;
        this.f14291u = newSingleThreadExecutor;
    }

    public static void a(w wVar) {
        wVar.d(new m("already_active", "Image picker is already active"));
    }

    public final void b(String str, String str2) {
        w wVar;
        synchronized (this.f14295y) {
            p2.b bVar = this.f14294x;
            wVar = bVar != null ? (w) bVar.f14914d : null;
            this.f14294x = null;
        }
        if (wVar == null) {
            this.f14287d.c(null, str, str2);
        } else {
            wVar.d(new m(str, str2));
        }
    }

    public final void c(ArrayList arrayList) {
        w wVar;
        synchronized (this.f14295y) {
            p2.b bVar = this.f14294x;
            wVar = bVar != null ? (w) bVar.f14914d : null;
            this.f14294x = null;
        }
        if (wVar == null) {
            this.f14287d.c(arrayList, null, null);
        } else {
            wVar.g(arrayList);
        }
    }

    public final void d(String str) {
        w wVar;
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            arrayList.add(str);
        }
        synchronized (this.f14295y) {
            p2.b bVar = this.f14294x;
            wVar = bVar != null ? (w) bVar.f14914d : null;
            this.f14294x = null;
        }
        if (wVar != null) {
            wVar.g(arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            this.f14287d.c(arrayList, null, null);
        }
    }

    public final ArrayList e(Intent intent, boolean z8) {
        ArrayList arrayList = new ArrayList();
        Uri data = intent.getData();
        C0355g c0355g = this.f14290t;
        AbstractActivityC0918A abstractActivityC0918A = this.f14285b;
        if (data != null) {
            c0355g.getClass();
            String f9 = C0355g.f(abstractActivityC0918A, data);
            if (f9 != null) {
                arrayList.add(new C1000f(f9, null));
                return arrayList;
            }
        } else if (intent.getClipData() != null) {
            for (int i9 = 0; i9 < intent.getClipData().getItemCount(); i9++) {
                Uri uri = intent.getClipData().getItemAt(i9).getUri();
                if (uri != null) {
                    c0355g.getClass();
                    String f10 = C0355g.f(abstractActivityC0918A, uri);
                    if (f10 != null) {
                        arrayList.add(new C1000f(f10, z8 ? abstractActivityC0918A.getContentResolver().getType(uri) : null));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public final void f(Intent intent, Uri uri) {
        List<ResolveInfo> queryIntentActivities;
        PackageManager.ResolveInfoFlags of;
        AbstractActivityC0918A abstractActivityC0918A = this.f14285b;
        PackageManager packageManager = abstractActivityC0918A.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            of = PackageManager.ResolveInfoFlags.of(65536L);
            queryIntentActivities = packageManager.queryIntentActivities(intent, of);
        } else {
            queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        }
        Iterator<ResolveInfo> it = queryIntentActivities.iterator();
        while (it.hasNext()) {
            abstractActivityC0918A.grantUriPermission(it.next().activityInfo.packageName, uri, 3);
        }
    }

    public final void g(ArrayList arrayList) {
        p pVar;
        synchronized (this.f14295y) {
            p2.b bVar = this.f14294x;
            pVar = bVar != null ? (p) bVar.f14912b : null;
        }
        ArrayList arrayList2 = new ArrayList();
        int i9 = 0;
        if (pVar == null) {
            while (i9 < arrayList.size()) {
                arrayList2.add(((C1000f) arrayList.get(i9)).f14282a);
                i9++;
            }
            c(arrayList2);
            return;
        }
        while (i9 < arrayList.size()) {
            C1000f c1000f = (C1000f) arrayList.get(i9);
            String str = c1000f.f14282a;
            String str2 = c1000f.f14283b;
            if (str2 == null || !str2.startsWith("video/")) {
                str = this.f14286c.a(c1000f.f14282a, pVar.f14315a, pVar.f14316b, pVar.f14317c.intValue());
            }
            arrayList2.add(str);
            i9++;
        }
        c(arrayList2);
    }

    public final void h() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (this.f14292v == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
        }
        String uuid = UUID.randomUUID().toString();
        AbstractActivityC0918A abstractActivityC0918A = this.f14285b;
        File cacheDir = abstractActivityC0918A.getCacheDir();
        try {
            cacheDir.mkdirs();
            File createTempFile = File.createTempFile(uuid, ".jpg", cacheDir);
            this.f14293w = Uri.parse("file:" + createTempFile.getAbsolutePath());
            Uri d4 = FileProvider.d(this.f14289f.f11800a, this.f14284a, createTempFile);
            intent.putExtra("output", d4);
            f(intent, d4);
            try {
                try {
                    abstractActivityC0918A.startActivityForResult(intent, 2343);
                } catch (ActivityNotFoundException unused) {
                    createTempFile.delete();
                    b("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e9) {
                e9.printStackTrace();
                b("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final void i() {
        v vVar;
        Long l;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        synchronized (this.f14295y) {
            p2.b bVar = this.f14294x;
            vVar = bVar != null ? (v) bVar.f14913c : null;
        }
        if (vVar != null && (l = vVar.f14326a) != null) {
            intent.putExtra("android.intent.extra.durationLimit", l.intValue());
        }
        if (this.f14292v == 2) {
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.intent.extra.USE_FRONT_CAMERA", true);
            }
        }
        String uuid = UUID.randomUUID().toString();
        File cacheDir = this.f14285b.getCacheDir();
        try {
            cacheDir.mkdirs();
            File createTempFile = File.createTempFile(uuid, ".mp4", cacheDir);
            this.f14293w = Uri.parse("file:" + createTempFile.getAbsolutePath());
            Uri d4 = FileProvider.d(this.f14289f.f11800a, this.f14284a, createTempFile);
            intent.putExtra("output", d4);
            f(intent, d4);
            try {
                try {
                    this.f14285b.startActivityForResult(intent, 2353);
                } catch (ActivityNotFoundException unused) {
                    createTempFile.delete();
                    b("no_available_camera", "No cameras available for taking pictures.");
                }
            } catch (SecurityException e9) {
                e9.printStackTrace();
                b("no_available_camera", "No cameras available for taking pictures.");
            }
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final boolean j() {
        PackageInfo packageInfo;
        PackageManager.PackageInfoFlags of;
        G g2 = this.f14288e;
        if (g2 == null) {
            return false;
        }
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) g2.f9048b;
        try {
            PackageManager packageManager = abstractActivityC0918A.getPackageManager();
            if (Build.VERSION.SDK_INT >= 33) {
                String packageName = abstractActivityC0918A.getPackageName();
                of = PackageManager.PackageInfoFlags.of(4096L);
                packageInfo = packageManager.getPackageInfo(packageName, of);
            } else {
                packageInfo = packageManager.getPackageInfo(abstractActivityC0918A.getPackageName(), 4096);
            }
            return Arrays.asList(packageInfo.requestedPermissions).contains("android.permission.CAMERA");
        } catch (PackageManager.NameNotFoundException e9) {
            e9.printStackTrace();
            return false;
        }
    }

    public final boolean k(p pVar, v vVar, w wVar) {
        synchronized (this.f14295y) {
            try {
                if (this.f14294x != null) {
                    return false;
                }
                this.f14294x = new p2.b(pVar, vVar, wVar, 29);
                this.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).edit().clear().apply();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // Z6.t
    public final boolean onActivityResult(int i9, final int i10, final Intent intent) {
        Runnable runnable;
        if (i9 == 2342) {
            final int i11 = 0;
            runnable = new Runnable(this) { // from class: m7.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f14273b;

                {
                    this.f14273b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i11) {
                        case 0:
                            g gVar = this.f14273b;
                            gVar.getClass();
                            if (i10 == -1 && (intent2 = intent) != null) {
                                ArrayList e9 = gVar.e(intent2, false);
                                if (e9 != null) {
                                    gVar.g(e9);
                                    break;
                                } else {
                                    gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                                    break;
                                }
                            } else {
                                gVar.d(null);
                                break;
                            }
                            break;
                        case 1:
                            g gVar2 = this.f14273b;
                            gVar2.getClass();
                            if (i10 == -1 && (intent3 = intent) != null) {
                                ArrayList e10 = gVar2.e(intent3, false);
                                if (e10 != null) {
                                    gVar2.g(e10);
                                    break;
                                } else {
                                    gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                    break;
                                }
                            } else {
                                gVar2.d(null);
                                break;
                            }
                        case 2:
                            g gVar3 = this.f14273b;
                            gVar3.getClass();
                            if (i10 == -1 && (intent4 = intent) != null) {
                                ArrayList e11 = gVar3.e(intent4, false);
                                if (e11 != null) {
                                    gVar3.g(e11);
                                    break;
                                } else {
                                    gVar3.b("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                    break;
                                }
                            } else {
                                gVar3.d(null);
                                break;
                            }
                            break;
                        case 3:
                            g gVar4 = this.f14273b;
                            gVar4.getClass();
                            if (i10 == -1 && (intent5 = intent) != null) {
                                ArrayList e12 = gVar4.e(intent5, true);
                                if (e12 != null) {
                                    gVar4.g(e12);
                                    break;
                                } else {
                                    gVar4.b("no_valid_media_uri", "Cannot find the selected media.");
                                    break;
                                }
                            } else {
                                gVar4.d(null);
                                break;
                            }
                            break;
                        default:
                            g gVar5 = this.f14273b;
                            gVar5.getClass();
                            if (i10 == -1 && (intent6 = intent) != null) {
                                ArrayList e13 = gVar5.e(intent6, false);
                                if (e13 != null && e13.size() >= 1) {
                                    gVar5.d(((C1000f) e13.get(0)).f14282a);
                                    break;
                                } else {
                                    gVar5.b("no_valid_video_uri", "Cannot find the selected video.");
                                    break;
                                }
                            } else {
                                gVar5.d(null);
                                break;
                            }
                            break;
                    }
                }
            };
        } else if (i9 == 2343) {
            final int i12 = 0;
            runnable = new Runnable(this) { // from class: m7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f14277b;

                {
                    this.f14277b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i12) {
                        case 0:
                            int i13 = i10;
                            g gVar = this.f14277b;
                            if (i13 != -1) {
                                gVar.d(null);
                                break;
                            } else {
                                Uri uri = gVar.f14293w;
                                String str = StringUtils.EMPTY;
                                if (uri == null) {
                                    uri = Uri.parse(gVar.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", StringUtils.EMPTY));
                                }
                                final C0998d c0998d = new C0998d(gVar, 0);
                                C0699k c0699k = gVar.f14289f;
                                c0699k.getClass();
                                if (uri != null) {
                                    str = uri.getPath();
                                }
                                MediaScannerConnection.scanFile(c0699k.f11800a, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: m7.e
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str2, Uri uri2) {
                                        p pVar;
                                        C0998d c0998d2 = C0998d.this;
                                        int i14 = c0998d2.f14279a;
                                        g gVar2 = c0998d2.f14280b;
                                        switch (i14) {
                                            case 0:
                                                synchronized (gVar2.f14295y) {
                                                    p2.b bVar = gVar2.f14294x;
                                                    pVar = bVar != null ? (p) bVar.f14912b : null;
                                                }
                                                if (pVar == null) {
                                                    gVar2.d(str2);
                                                    return;
                                                }
                                                String a2 = gVar2.f14286c.a(str2, pVar.f14315a, pVar.f14316b, pVar.f14317c.intValue());
                                                if (a2 != null && !a2.equals(str2)) {
                                                    new File(str2).delete();
                                                }
                                                gVar2.d(a2);
                                                return;
                                            default:
                                                gVar2.d(str2);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                        default:
                            int i14 = i10;
                            g gVar2 = this.f14277b;
                            if (i14 != -1) {
                                gVar2.d(null);
                                break;
                            } else {
                                Uri uri2 = gVar2.f14293w;
                                String str2 = StringUtils.EMPTY;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(gVar2.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", StringUtils.EMPTY));
                                }
                                final C0998d c0998d2 = new C0998d(gVar2, 1);
                                C0699k c0699k2 = gVar2.f14289f;
                                c0699k2.getClass();
                                if (uri2 != null) {
                                    str2 = uri2.getPath();
                                }
                                MediaScannerConnection.scanFile(c0699k2.f11800a, new String[]{str2}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: m7.e
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str22, Uri uri22) {
                                        p pVar;
                                        C0998d c0998d22 = C0998d.this;
                                        int i142 = c0998d22.f14279a;
                                        g gVar22 = c0998d22.f14280b;
                                        switch (i142) {
                                            case 0:
                                                synchronized (gVar22.f14295y) {
                                                    p2.b bVar = gVar22.f14294x;
                                                    pVar = bVar != null ? (p) bVar.f14912b : null;
                                                }
                                                if (pVar == null) {
                                                    gVar22.d(str22);
                                                    return;
                                                }
                                                String a2 = gVar22.f14286c.a(str22, pVar.f14315a, pVar.f14316b, pVar.f14317c.intValue());
                                                if (a2 != null && !a2.equals(str22)) {
                                                    new File(str22).delete();
                                                }
                                                gVar22.d(a2);
                                                return;
                                            default:
                                                gVar22.d(str22);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                    }
                }
            };
        } else if (i9 == 2352) {
            final int i13 = 4;
            runnable = new Runnable(this) { // from class: m7.b

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f14273b;

                {
                    this.f14273b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    Intent intent6;
                    switch (i13) {
                        case 0:
                            g gVar = this.f14273b;
                            gVar.getClass();
                            if (i10 == -1 && (intent2 = intent) != null) {
                                ArrayList e9 = gVar.e(intent2, false);
                                if (e9 != null) {
                                    gVar.g(e9);
                                    break;
                                } else {
                                    gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                                    break;
                                }
                            } else {
                                gVar.d(null);
                                break;
                            }
                            break;
                        case 1:
                            g gVar2 = this.f14273b;
                            gVar2.getClass();
                            if (i10 == -1 && (intent3 = intent) != null) {
                                ArrayList e10 = gVar2.e(intent3, false);
                                if (e10 != null) {
                                    gVar2.g(e10);
                                    break;
                                } else {
                                    gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                    break;
                                }
                            } else {
                                gVar2.d(null);
                                break;
                            }
                        case 2:
                            g gVar3 = this.f14273b;
                            gVar3.getClass();
                            if (i10 == -1 && (intent4 = intent) != null) {
                                ArrayList e11 = gVar3.e(intent4, false);
                                if (e11 != null) {
                                    gVar3.g(e11);
                                    break;
                                } else {
                                    gVar3.b("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                    break;
                                }
                            } else {
                                gVar3.d(null);
                                break;
                            }
                            break;
                        case 3:
                            g gVar4 = this.f14273b;
                            gVar4.getClass();
                            if (i10 == -1 && (intent5 = intent) != null) {
                                ArrayList e12 = gVar4.e(intent5, true);
                                if (e12 != null) {
                                    gVar4.g(e12);
                                    break;
                                } else {
                                    gVar4.b("no_valid_media_uri", "Cannot find the selected media.");
                                    break;
                                }
                            } else {
                                gVar4.d(null);
                                break;
                            }
                            break;
                        default:
                            g gVar5 = this.f14273b;
                            gVar5.getClass();
                            if (i10 == -1 && (intent6 = intent) != null) {
                                ArrayList e13 = gVar5.e(intent6, false);
                                if (e13 != null && e13.size() >= 1) {
                                    gVar5.d(((C1000f) e13.get(0)).f14282a);
                                    break;
                                } else {
                                    gVar5.b("no_valid_video_uri", "Cannot find the selected video.");
                                    break;
                                }
                            } else {
                                gVar5.d(null);
                                break;
                            }
                            break;
                    }
                }
            };
        } else if (i9 != 2353) {
            switch (i9) {
                case 2346:
                    final int i14 = 1;
                    runnable = new Runnable(this) { // from class: m7.b

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ g f14273b;

                        {
                            this.f14273b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i14) {
                                case 0:
                                    g gVar = this.f14273b;
                                    gVar.getClass();
                                    if (i10 == -1 && (intent2 = intent) != null) {
                                        ArrayList e9 = gVar.e(intent2, false);
                                        if (e9 != null) {
                                            gVar.g(e9);
                                            break;
                                        } else {
                                            gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        gVar.d(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    g gVar2 = this.f14273b;
                                    gVar2.getClass();
                                    if (i10 == -1 && (intent3 = intent) != null) {
                                        ArrayList e10 = gVar2.e(intent3, false);
                                        if (e10 != null) {
                                            gVar2.g(e10);
                                            break;
                                        } else {
                                            gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        gVar2.d(null);
                                        break;
                                    }
                                case 2:
                                    g gVar3 = this.f14273b;
                                    gVar3.getClass();
                                    if (i10 == -1 && (intent4 = intent) != null) {
                                        ArrayList e11 = gVar3.e(intent4, false);
                                        if (e11 != null) {
                                            gVar3.g(e11);
                                            break;
                                        } else {
                                            gVar3.b("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        gVar3.d(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g gVar4 = this.f14273b;
                                    gVar4.getClass();
                                    if (i10 == -1 && (intent5 = intent) != null) {
                                        ArrayList e12 = gVar4.e(intent5, true);
                                        if (e12 != null) {
                                            gVar4.g(e12);
                                            break;
                                        } else {
                                            gVar4.b("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        gVar4.d(null);
                                        break;
                                    }
                                    break;
                                default:
                                    g gVar5 = this.f14273b;
                                    gVar5.getClass();
                                    if (i10 == -1 && (intent6 = intent) != null) {
                                        ArrayList e13 = gVar5.e(intent6, false);
                                        if (e13 != null && e13.size() >= 1) {
                                            gVar5.d(((C1000f) e13.get(0)).f14282a);
                                            break;
                                        } else {
                                            gVar5.b("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        gVar5.d(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2347:
                    final int i15 = 3;
                    runnable = new Runnable(this) { // from class: m7.b

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ g f14273b;

                        {
                            this.f14273b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i15) {
                                case 0:
                                    g gVar = this.f14273b;
                                    gVar.getClass();
                                    if (i10 == -1 && (intent2 = intent) != null) {
                                        ArrayList e9 = gVar.e(intent2, false);
                                        if (e9 != null) {
                                            gVar.g(e9);
                                            break;
                                        } else {
                                            gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        gVar.d(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    g gVar2 = this.f14273b;
                                    gVar2.getClass();
                                    if (i10 == -1 && (intent3 = intent) != null) {
                                        ArrayList e10 = gVar2.e(intent3, false);
                                        if (e10 != null) {
                                            gVar2.g(e10);
                                            break;
                                        } else {
                                            gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        gVar2.d(null);
                                        break;
                                    }
                                case 2:
                                    g gVar3 = this.f14273b;
                                    gVar3.getClass();
                                    if (i10 == -1 && (intent4 = intent) != null) {
                                        ArrayList e11 = gVar3.e(intent4, false);
                                        if (e11 != null) {
                                            gVar3.g(e11);
                                            break;
                                        } else {
                                            gVar3.b("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        gVar3.d(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g gVar4 = this.f14273b;
                                    gVar4.getClass();
                                    if (i10 == -1 && (intent5 = intent) != null) {
                                        ArrayList e12 = gVar4.e(intent5, true);
                                        if (e12 != null) {
                                            gVar4.g(e12);
                                            break;
                                        } else {
                                            gVar4.b("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        gVar4.d(null);
                                        break;
                                    }
                                    break;
                                default:
                                    g gVar5 = this.f14273b;
                                    gVar5.getClass();
                                    if (i10 == -1 && (intent6 = intent) != null) {
                                        ArrayList e13 = gVar5.e(intent6, false);
                                        if (e13 != null && e13.size() >= 1) {
                                            gVar5.d(((C1000f) e13.get(0)).f14282a);
                                            break;
                                        } else {
                                            gVar5.b("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        gVar5.d(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                case 2348:
                    final int i16 = 2;
                    runnable = new Runnable(this) { // from class: m7.b

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ g f14273b;

                        {
                            this.f14273b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            Intent intent2;
                            Intent intent3;
                            Intent intent4;
                            Intent intent5;
                            Intent intent6;
                            switch (i16) {
                                case 0:
                                    g gVar = this.f14273b;
                                    gVar.getClass();
                                    if (i10 == -1 && (intent2 = intent) != null) {
                                        ArrayList e9 = gVar.e(intent2, false);
                                        if (e9 != null) {
                                            gVar.g(e9);
                                            break;
                                        } else {
                                            gVar.b("no_valid_image_uri", "Cannot find the selected image.");
                                            break;
                                        }
                                    } else {
                                        gVar.d(null);
                                        break;
                                    }
                                    break;
                                case 1:
                                    g gVar2 = this.f14273b;
                                    gVar2.getClass();
                                    if (i10 == -1 && (intent3 = intent) != null) {
                                        ArrayList e10 = gVar2.e(intent3, false);
                                        if (e10 != null) {
                                            gVar2.g(e10);
                                            break;
                                        } else {
                                            gVar2.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                                            break;
                                        }
                                    } else {
                                        gVar2.d(null);
                                        break;
                                    }
                                case 2:
                                    g gVar3 = this.f14273b;
                                    gVar3.getClass();
                                    if (i10 == -1 && (intent4 = intent) != null) {
                                        ArrayList e11 = gVar3.e(intent4, false);
                                        if (e11 != null) {
                                            gVar3.g(e11);
                                            break;
                                        } else {
                                            gVar3.b("missing_valid_video_uri", "Cannot find at least one of the selected videos.");
                                            break;
                                        }
                                    } else {
                                        gVar3.d(null);
                                        break;
                                    }
                                    break;
                                case 3:
                                    g gVar4 = this.f14273b;
                                    gVar4.getClass();
                                    if (i10 == -1 && (intent5 = intent) != null) {
                                        ArrayList e12 = gVar4.e(intent5, true);
                                        if (e12 != null) {
                                            gVar4.g(e12);
                                            break;
                                        } else {
                                            gVar4.b("no_valid_media_uri", "Cannot find the selected media.");
                                            break;
                                        }
                                    } else {
                                        gVar4.d(null);
                                        break;
                                    }
                                    break;
                                default:
                                    g gVar5 = this.f14273b;
                                    gVar5.getClass();
                                    if (i10 == -1 && (intent6 = intent) != null) {
                                        ArrayList e13 = gVar5.e(intent6, false);
                                        if (e13 != null && e13.size() >= 1) {
                                            gVar5.d(((C1000f) e13.get(0)).f14282a);
                                            break;
                                        } else {
                                            gVar5.b("no_valid_video_uri", "Cannot find the selected video.");
                                            break;
                                        }
                                    } else {
                                        gVar5.d(null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    break;
                default:
                    return false;
            }
        } else {
            final int i17 = 1;
            runnable = new Runnable(this) { // from class: m7.c

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ g f14277b;

                {
                    this.f14277b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i17) {
                        case 0:
                            int i132 = i10;
                            g gVar = this.f14277b;
                            if (i132 != -1) {
                                gVar.d(null);
                                break;
                            } else {
                                Uri uri = gVar.f14293w;
                                String str = StringUtils.EMPTY;
                                if (uri == null) {
                                    uri = Uri.parse(gVar.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", StringUtils.EMPTY));
                                }
                                final C0998d c0998d = new C0998d(gVar, 0);
                                C0699k c0699k = gVar.f14289f;
                                c0699k.getClass();
                                if (uri != null) {
                                    str = uri.getPath();
                                }
                                MediaScannerConnection.scanFile(c0699k.f11800a, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: m7.e
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str22, Uri uri22) {
                                        p pVar;
                                        C0998d c0998d22 = C0998d.this;
                                        int i142 = c0998d22.f14279a;
                                        g gVar22 = c0998d22.f14280b;
                                        switch (i142) {
                                            case 0:
                                                synchronized (gVar22.f14295y) {
                                                    p2.b bVar = gVar22.f14294x;
                                                    pVar = bVar != null ? (p) bVar.f14912b : null;
                                                }
                                                if (pVar == null) {
                                                    gVar22.d(str22);
                                                    return;
                                                }
                                                String a2 = gVar22.f14286c.a(str22, pVar.f14315a, pVar.f14316b, pVar.f14317c.intValue());
                                                if (a2 != null && !a2.equals(str22)) {
                                                    new File(str22).delete();
                                                }
                                                gVar22.d(a2);
                                                return;
                                            default:
                                                gVar22.d(str22);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                        default:
                            int i142 = i10;
                            g gVar2 = this.f14277b;
                            if (i142 != -1) {
                                gVar2.d(null);
                                break;
                            } else {
                                Uri uri2 = gVar2.f14293w;
                                String str2 = StringUtils.EMPTY;
                                if (uri2 == null) {
                                    uri2 = Uri.parse(gVar2.f14287d.f14271a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", StringUtils.EMPTY));
                                }
                                final C0998d c0998d2 = new C0998d(gVar2, 1);
                                C0699k c0699k2 = gVar2.f14289f;
                                c0699k2.getClass();
                                if (uri2 != null) {
                                    str2 = uri2.getPath();
                                }
                                MediaScannerConnection.scanFile(c0699k2.f11800a, new String[]{str2}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: m7.e
                                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                                    public final void onScanCompleted(String str22, Uri uri22) {
                                        p pVar;
                                        C0998d c0998d22 = C0998d.this;
                                        int i1422 = c0998d22.f14279a;
                                        g gVar22 = c0998d22.f14280b;
                                        switch (i1422) {
                                            case 0:
                                                synchronized (gVar22.f14295y) {
                                                    p2.b bVar = gVar22.f14294x;
                                                    pVar = bVar != null ? (p) bVar.f14912b : null;
                                                }
                                                if (pVar == null) {
                                                    gVar22.d(str22);
                                                    return;
                                                }
                                                String a2 = gVar22.f14286c.a(str22, pVar.f14315a, pVar.f14316b, pVar.f14317c.intValue());
                                                if (a2 != null && !a2.equals(str22)) {
                                                    new File(str22).delete();
                                                }
                                                gVar22.d(a2);
                                                return;
                                            default:
                                                gVar22.d(str22);
                                                return;
                                        }
                                    }
                                });
                                break;
                            }
                    }
                }
            };
        }
        this.f14291u.execute(runnable);
        return true;
    }

    @Override // Z6.v
    public final boolean onRequestPermissionsResult(int i9, String[] strArr, int[] iArr) {
        boolean z8 = iArr.length > 0 && iArr[0] == 0;
        if (i9 != 2345) {
            if (i9 != 2355) {
                return false;
            }
            if (z8) {
                i();
            }
        } else if (z8) {
            h();
        }
        if (!z8 && (i9 == 2345 || i9 == 2355)) {
            b("camera_access_denied", "The user did not allow camera access.");
        }
        return true;
    }
}
