package o7;

import J5.B;
import R2.C;
import Z6.f;
import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.ArrayList;
import org.apache.tika.fork.ContentHandlerProxy;
import s8.k;
import z5.C1563d;

/* renamed from: o7.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1048d implements V6.b {

    /* renamed from: a, reason: collision with root package name */
    public Context f14713a;

    public static void b(f fVar, final C1048d c1048d) {
        C1563d h9 = fVar.h();
        C1046b c1046b = C1046b.f14710d;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i9) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i10 = 1;
            b10.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i10) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i11 = 2;
            b11.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i11) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i12 = 3;
            b12.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i12) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b12.F(null);
        }
        B b13 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i13 = 4;
            b13.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i13) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b13.F(null);
        }
        B b14 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", (Object) c1046b, (Object) h9, 16);
        if (c1048d != null) {
            final int i14 = 5;
            b14.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i14) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        } else {
            b14.F(null);
        }
        B b15 = new B((Object) fVar, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", (Object) c1046b, (Object) h9, 16);
        if (c1048d == null) {
            b15.F(null);
        } else {
            final int i15 = 6;
            b15.F(new Z6.b(c1048d) { // from class: o7.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C1048d f14709b;

                {
                    this.f14709b = c1048d;
                }

                @Override // Z6.b
                public final void t(Object obj, C c3) {
                    switch (i15) {
                        case 0:
                            C1048d c1048d2 = this.f14709b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, c1048d2.f14713a.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = k.y(th);
                            }
                            c3.h(arrayList);
                            break;
                        case 1:
                            C1048d c1048d3 = this.f14709b;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = c1048d3.f14713a;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = k.y(th2);
                            }
                            c3.h(arrayList2);
                            break;
                        case 2:
                            C1048d c1048d4 = this.f14709b;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = c1048d4.f14713a;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = k.y(th3);
                            }
                            c3.h(arrayList3);
                            break;
                        case 3:
                            C1048d c1048d5 = this.f14709b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, c1048d5.f14713a.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = k.y(th4);
                            }
                            c3.h(arrayList4);
                            break;
                        case 4:
                            C1048d c1048d6 = this.f14709b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = c1048d6.f14713a.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = k.y(th5);
                            }
                            c3.h(arrayList5);
                            break;
                        case 5:
                            C1048d c1048d7 = this.f14709b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                c1048d7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : c1048d7.f14713a.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = k.y(th6);
                            }
                            c3.h(arrayList6);
                            break;
                        default:
                            C1048d c1048d8 = this.f14709b;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, c1048d8.a((EnumC1047c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = k.y(th7);
                            }
                            c3.h(arrayList8);
                            break;
                    }
                }
            });
        }
    }

    public final ArrayList a(EnumC1047c enumC1047c) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f14713a;
        switch (enumC1047c.ordinal()) {
            case 0:
                str = null;
                break;
            case 1:
                str = "music";
                break;
            case 2:
                str = "podcasts";
                break;
            case 3:
                str = "ringtones";
                break;
            case 4:
                str = "alarms";
                break;
            case 5:
                str = "notifications";
                break;
            case 6:
                str = "pictures";
                break;
            case 7:
                str = "movies";
                break;
            case 8:
                str = "downloads";
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                str = "dcim";
                break;
            case 10:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + enumC1047c);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        try {
            b(aVar.f7108c, this);
        } catch (Exception e9) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e9);
        }
        this.f14713a = aVar.f7106a;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        b(aVar.f7108c, null);
    }
}
