package io.flutter.plugins.pathprovider;

import F3.f;
import O2.Q6;
import O3.y;
import android.content.Context;
import android.util.Log;
import c5.InterfaceC0783a;
import g5.InterfaceC1008b;
import g5.InterfaceC1012f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.io.File;
import java.util.ArrayList;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class e implements InterfaceC0783a {

    /* renamed from: H, reason: collision with root package name */
    public Context f8352H;

    public static void b(InterfaceC1012f interfaceC1012f, final e eVar) {
        f e5 = interfaceC1012f.e();
        b bVar = b.f8350d;
        y yVar = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i6 = 0;
            yVar.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i6) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar.J(null);
        }
        y yVar2 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i7 = 1;
            yVar2.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i7) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar2.J(null);
        }
        y yVar3 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i8 = 2;
            yVar3.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i8) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar3.J(null);
        }
        y yVar4 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i9 = 3;
            yVar4.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i9) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar4.J(null);
        }
        y yVar5 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i10 = 4;
            yVar5.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i10) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar5.J(null);
        }
        y yVar6 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i11 = 5;
            yVar6.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i11) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar6.J(null);
        }
        y yVar7 = new y((Object) interfaceC1012f, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", (Object) bVar, (Object) e5);
        if (eVar != null) {
            final int i12 = 6;
            yVar7.J(new InterfaceC1008b(eVar) { // from class: io.flutter.plugins.pathprovider.a

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ e f8349L;

                {
                    this.f8349L = eVar;
                }

                @Override // g5.InterfaceC1008b
                public final void K(Object obj, V0.a aVar) {
                    switch (i12) {
                        case 0:
                            e eVar2 = this.f8349L;
                            ArrayList arrayList = new ArrayList();
                            try {
                                arrayList.add(0, eVar2.f8352H.getCacheDir().getPath());
                            } catch (Throwable th) {
                                arrayList = Q6.a(th);
                            }
                            aVar.K(arrayList);
                            return;
                        case 1:
                            e eVar3 = this.f8349L;
                            ArrayList arrayList2 = new ArrayList();
                            try {
                                Context context = eVar3.f8352H;
                                File filesDir = context.getFilesDir();
                                if (filesDir == null) {
                                    filesDir = new File(context.getDataDir().getPath(), "files");
                                }
                                arrayList2.add(0, filesDir.getPath());
                            } catch (Throwable th2) {
                                arrayList2 = Q6.a(th2);
                            }
                            aVar.K(arrayList2);
                            return;
                        case 2:
                            e eVar4 = this.f8349L;
                            ArrayList arrayList3 = new ArrayList();
                            try {
                                Context context2 = eVar4.f8352H;
                                File dir = context2.getDir("flutter", 0);
                                if (dir == null) {
                                    dir = new File(context2.getDataDir().getPath(), "app_flutter");
                                }
                                arrayList3.add(0, dir.getPath());
                            } catch (Throwable th3) {
                                arrayList3 = Q6.a(th3);
                            }
                            aVar.K(arrayList3);
                            return;
                        case 3:
                            e eVar5 = this.f8349L;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                arrayList4.add(0, eVar5.f8352H.getCacheDir().getPath());
                            } catch (Throwable th4) {
                                arrayList4 = Q6.a(th4);
                            }
                            aVar.K(arrayList4);
                            return;
                        case 4:
                            e eVar6 = this.f8349L;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                String str = null;
                                File externalFilesDir = eVar6.f8352H.getExternalFilesDir(null);
                                if (externalFilesDir != null) {
                                    str = externalFilesDir.getAbsolutePath();
                                }
                                arrayList5.add(0, str);
                            } catch (Throwable th5) {
                                arrayList5 = Q6.a(th5);
                            }
                            aVar.K(arrayList5);
                            return;
                        case 5:
                            e eVar7 = this.f8349L;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                eVar7.getClass();
                                ArrayList arrayList7 = new ArrayList();
                                for (File file : eVar7.f8352H.getExternalCacheDirs()) {
                                    if (file != null) {
                                        arrayList7.add(file.getAbsolutePath());
                                    }
                                }
                                arrayList6.add(0, arrayList7);
                            } catch (Throwable th6) {
                                arrayList6 = Q6.a(th6);
                            }
                            aVar.K(arrayList6);
                            return;
                        default:
                            e eVar8 = this.f8349L;
                            ArrayList arrayList8 = new ArrayList();
                            try {
                                arrayList8.add(0, eVar8.a((c) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList8 = Q6.a(th7);
                            }
                            aVar.K(arrayList8);
                            return;
                    }
                }
            });
        } else {
            yVar7.J(null);
        }
    }

    public final ArrayList a(c cVar) {
        String str;
        ArrayList arrayList = new ArrayList();
        Context context = this.f8352H;
        switch (d.f8351a[cVar.ordinal()]) {
            case 1:
                str = null;
                break;
            case 2:
                str = "music";
                break;
            case 3:
                str = "podcasts";
                break;
            case 4:
                str = "ringtones";
                break;
            case 5:
                str = "alarms";
                break;
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                str = "notifications";
                break;
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "pictures";
                break;
            case 8:
                str = "movies";
                break;
            case 9:
                str = "downloads";
                break;
            case 10:
                str = "dcim";
                break;
            case 11:
                str = "documents";
                break;
            default:
                throw new RuntimeException("Unrecognized directory: " + cVar);
        }
        for (File file : context.getExternalFilesDirs(str)) {
            if (file != null) {
                arrayList.add(file.getAbsolutePath());
            }
        }
        return arrayList;
    }

    @Override // c5.InterfaceC0783a
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        InterfaceC1012f interfaceC1012f = flutterPlugin$FlutterPluginBinding.f7746b;
        Context context = flutterPlugin$FlutterPluginBinding.f7745a;
        try {
            b(interfaceC1012f, this);
        } catch (Exception e5) {
            Log.e("PathProviderPlugin", "Received exception while setting up PathProviderPlugin", e5);
        }
        this.f8352H = context;
    }

    @Override // c5.InterfaceC0783a
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        b(flutterPlugin$FlutterPluginBinding.f7746b, null);
    }
}
