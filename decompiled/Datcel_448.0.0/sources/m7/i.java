package m7;

import I.AbstractC0053b;
import J5.B;
import R2.C;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import androidx.lifecycle.AbstractC0404o;
import androidx.lifecycle.G;
import e7.w;
import i.C0788a;
import i.C0789b;
import i.C0790c;
import i.C0791d;
import i.C0792e;
import i.C0794g;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import l0.AbstractActivityC0918A;
import o4.AbstractC1032b;
import org.apache.tika.utils.StringUtils;
import q.f1;
import z5.C1563d;

/* loaded from: classes.dex */
public class i implements V6.b, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public V6.a f14298a;

    /* renamed from: b, reason: collision with root package name */
    public f1 f14299b;

    public static void b(Z6.f fVar, final i iVar) {
        C1563d h9 = fVar.h();
        r rVar = r.f14319d;
        B b9 = new B((Object) fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", (Object) rVar, (Object) h9, 16);
        if (iVar != null) {
            final int i9 = 0;
            b9.F(new Z6.b(iVar) { // from class: m7.o

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f14314b;

                {
                    this.f14314b = iVar;
                }

                /* JADX WARN: Code restructure failed: missing block: B:109:0x0230, code lost:
                
                    if (r3 >= 2) goto L114;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:115:0x024b, code lost:
                
                    if (r2 >= 2) goto L122;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:162:0x0332, code lost:
                
                    if (r3 >= 2) goto L165;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:168:0x034d, code lost:
                
                    if (r2 >= 2) goto L173;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:187:0x03a4, code lost:
                
                    if (r3 >= 2) goto L191;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:193:0x03bf, code lost:
                
                    if (r2 >= 2) goto L199;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
                
                    if (r10 >= 2) goto L33;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
                
                    if (r2 >= 2) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
                
                    if (r10 >= 2) goto L48;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
                
                    if (r3 >= 2) goto L55;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x01be, code lost:
                
                    if (r3 >= 2) goto L88;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01d9, code lost:
                
                    if (r2 >= 2) goto L96;
                 */
                /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
                /* JADX WARN: Removed duplicated region for block: B:166:0x0346  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x03b8  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x01d2  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    Intent intent;
                    int pickImagesMaxLimit;
                    int extensionVersion;
                    int extensionVersion2;
                    Intent intent2;
                    int pickImagesMaxLimit2;
                    int extensionVersion3;
                    int extensionVersion4;
                    Intent intent3;
                    int pickImagesMaxLimit3;
                    int extensionVersion5;
                    int extensionVersion6;
                    Intent intent4;
                    int pickImagesMaxLimit4;
                    int extensionVersion7;
                    int extensionVersion8;
                    Intent intent5;
                    int extensionVersion9;
                    int extensionVersion10;
                    int extensionVersion11;
                    int extensionVersion12;
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            t tVar = (t) arrayList2.get(0);
                            p pVar = (p) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            w wVar = new w(arrayList, c3, 24);
                            f1 f1Var = this.f14314b.f14299b;
                            g gVar = (f1Var == null || ((AbstractActivityC0918A) f1Var.f15289b) == null) ? null : (g) f1Var.f15290c;
                            if (gVar != null) {
                                s sVar = tVar.f14323b;
                                if (sVar != null) {
                                    gVar.f14292v = sVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue = nVar.f14310a.booleanValue();
                                C0791d c0791d = C0791d.f12415a;
                                C0789b c0789b = C0789b.f12413a;
                                C0790c c0790c = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A = gVar.f14285b;
                                if (!booleanValue) {
                                    int ordinal = tVar.f14322a.ordinal();
                                    if (ordinal == 0) {
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (gVar.j()) {
                                                G g2 = gVar.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g2.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g2.f9048b, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            gVar.h();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean booleanValue2 = nVar.f14311b.booleanValue();
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (booleanValue2) {
                                                C0794g c0794g = new C0794g(0);
                                                int i10 = Build.VERSION.SDK_INT;
                                                if (i10 < 33) {
                                                    if (i10 >= 30) {
                                                        extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar = new h.j();
                                                    jVar.f12325a = c0790c;
                                                    if (i10 < 33) {
                                                        if (i10 >= 30) {
                                                            extensionVersion = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar.f12325a = c0791d;
                                                        jVar.f12326b = pickImagesMaxLimit;
                                                        jVar.f12327c = c0789b;
                                                        intent = c0794g.G(abstractActivityC0918A, jVar);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar.f12325a = c0791d;
                                                    jVar.f12326b = pickImagesMaxLimit;
                                                    jVar.f12327c = c0789b;
                                                    intent = c0794g.G(abstractActivityC0918A, jVar);
                                                }
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar2 = new h.j();
                                                jVar2.f12325a = c0790c;
                                                if (i10 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar2.f12325a = c0791d;
                                                jVar2.f12326b = pickImagesMaxLimit;
                                                jVar2.f12327c = c0789b;
                                                intent = c0794g.G(abstractActivityC0918A, jVar2);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0918A.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int p9 = android.support.v4.media.session.b.p(nVar);
                                    boolean booleanValue3 = nVar.f14311b.booleanValue();
                                    if (!gVar.k(pVar, null, wVar)) {
                                        g.a(wVar);
                                        break;
                                    } else {
                                        if (booleanValue3) {
                                            C0788a c0788a = new C0788a(p9);
                                            int i11 = Build.VERSION.SDK_INT;
                                            if (i11 < 33) {
                                                if (i11 >= 30) {
                                                    extensionVersion4 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit2 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar3 = new h.j();
                                                jVar3.f12325a = c0790c;
                                                if (i11 < 33) {
                                                    if (i11 >= 30) {
                                                        extensionVersion3 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar3.f12325a = c0791d;
                                                    jVar3.f12326b = pickImagesMaxLimit2;
                                                    jVar3.f12327c = c0789b;
                                                    intent2 = c0788a.g(abstractActivityC0918A, jVar3);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar3.f12325a = c0791d;
                                                jVar3.f12326b = pickImagesMaxLimit2;
                                                jVar3.f12327c = c0789b;
                                                intent2 = c0788a.g(abstractActivityC0918A, jVar3);
                                            }
                                            pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar32 = new h.j();
                                            jVar32.f12325a = c0790c;
                                            if (i11 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar32.f12325a = c0791d;
                                            jVar32.f12326b = pickImagesMaxLimit2;
                                            jVar32.f12327c = c0789b;
                                            intent2 = c0788a.g(abstractActivityC0918A, jVar32);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                wVar.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            t tVar2 = (t) arrayList4.get(0);
                            v vVar = (v) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            w wVar2 = new w(arrayList3, c3, 25);
                            f1 f1Var2 = this.f14314b.f14299b;
                            g gVar2 = (f1Var2 == null || ((AbstractActivityC0918A) f1Var2.f15289b) == null) ? null : (g) f1Var2.f15290c;
                            if (gVar2 != null) {
                                s sVar2 = tVar2.f14323b;
                                if (sVar2 != null) {
                                    gVar2.f14292v = sVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue4 = nVar2.f14310a.booleanValue();
                                C0792e c0792e = C0792e.f12416a;
                                C0789b c0789b2 = C0789b.f12413a;
                                C0790c c0790c2 = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A2 = gVar2.f14285b;
                                if (!booleanValue4) {
                                    int ordinal2 = tVar2.f14322a.ordinal();
                                    if (ordinal2 == 0) {
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (gVar2.j()) {
                                                G g9 = gVar2.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g9.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g9.f9048b, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            gVar2.i();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean booleanValue5 = nVar2.f14311b.booleanValue();
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (booleanValue5) {
                                                C0794g c0794g2 = new C0794g(0);
                                                int i12 = Build.VERSION.SDK_INT;
                                                if (i12 < 33) {
                                                    if (i12 >= 30) {
                                                        extensionVersion6 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit3 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar4 = new h.j();
                                                    jVar4.f12325a = c0790c2;
                                                    if (i12 < 33) {
                                                        if (i12 >= 30) {
                                                            extensionVersion5 = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar4.f12325a = c0792e;
                                                        jVar4.f12326b = pickImagesMaxLimit3;
                                                        jVar4.f12327c = c0789b2;
                                                        intent3 = c0794g2.G(abstractActivityC0918A2, jVar4);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar4.f12325a = c0792e;
                                                    jVar4.f12326b = pickImagesMaxLimit3;
                                                    jVar4.f12327c = c0789b2;
                                                    intent3 = c0794g2.G(abstractActivityC0918A2, jVar4);
                                                }
                                                pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar42 = new h.j();
                                                jVar42.f12325a = c0790c2;
                                                if (i12 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar42.f12325a = c0792e;
                                                jVar42.f12326b = pickImagesMaxLimit3;
                                                jVar42.f12327c = c0789b2;
                                                intent3 = c0794g2.G(abstractActivityC0918A2, jVar42);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0918A2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int p10 = android.support.v4.media.session.b.p(nVar2);
                                    boolean booleanValue6 = nVar2.f14311b.booleanValue();
                                    if (!gVar2.k(null, vVar, wVar2)) {
                                        g.a(wVar2);
                                        break;
                                    } else {
                                        if (booleanValue6) {
                                            C0788a c0788a2 = new C0788a(p10);
                                            int i13 = Build.VERSION.SDK_INT;
                                            if (i13 < 33) {
                                                if (i13 >= 30) {
                                                    extensionVersion8 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit4 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar5 = new h.j();
                                                jVar5.f12325a = c0790c2;
                                                if (i13 < 33) {
                                                    if (i13 >= 30) {
                                                        extensionVersion7 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar5.f12325a = c0792e;
                                                    jVar5.f12326b = pickImagesMaxLimit4;
                                                    jVar5.f12327c = c0789b2;
                                                    intent4 = c0788a2.g(abstractActivityC0918A2, jVar5);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar5.f12325a = c0792e;
                                                jVar5.f12326b = pickImagesMaxLimit4;
                                                jVar5.f12327c = c0789b2;
                                                intent4 = c0788a2.g(abstractActivityC0918A2, jVar5);
                                            }
                                            pickImagesMaxLimit4 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar52 = new h.j();
                                            jVar52.f12325a = c0790c2;
                                            if (i13 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar52.f12325a = c0792e;
                                            jVar52.f12326b = pickImagesMaxLimit4;
                                            jVar52.f12327c = c0789b2;
                                            intent4 = c0788a2.g(abstractActivityC0918A2, jVar52);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                wVar2.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            q qVar = (q) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            w wVar3 = new w(arrayList5, c3, 26);
                            f1 f1Var3 = this.f14314b.f14299b;
                            g gVar3 = (f1Var3 == null || ((AbstractActivityC0918A) f1Var3.f15289b) == null) ? null : (g) f1Var3.f15290c;
                            if (gVar3 != null) {
                                if (!gVar3.k(qVar.f14318a, null, wVar3)) {
                                    g.a(wVar3);
                                    break;
                                } else {
                                    boolean booleanValue7 = nVar3.f14311b.booleanValue();
                                    AbstractActivityC0918A abstractActivityC0918A3 = gVar3.f14285b;
                                    if (booleanValue7) {
                                        boolean booleanValue8 = nVar3.f14310a.booleanValue();
                                        C0789b c0789b3 = C0789b.f12413a;
                                        C0790c c0790c3 = C0790c.f12414a;
                                        int i14 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                        if (booleanValue8) {
                                            C0788a c0788a3 = new C0788a(android.support.v4.media.session.b.p(nVar3));
                                            int i15 = Build.VERSION.SDK_INT;
                                            if (i15 < 33) {
                                                if (i15 >= 30) {
                                                    extensionVersion12 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar6 = new h.j();
                                                jVar6.f12325a = c0790c3;
                                                if (i15 < 33) {
                                                    if (i15 >= 30) {
                                                        extensionVersion11 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar6.f12325a = c0790c3;
                                                    jVar6.f12326b = i14;
                                                    jVar6.f12327c = c0789b3;
                                                    intent5 = c0788a3.g(abstractActivityC0918A3, jVar6);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar6.f12325a = c0790c3;
                                                jVar6.f12326b = i14;
                                                jVar6.f12327c = c0789b3;
                                                intent5 = c0788a3.g(abstractActivityC0918A3, jVar6);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar62 = new h.j();
                                            jVar62.f12325a = c0790c3;
                                            if (i15 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar62.f12325a = c0790c3;
                                            jVar62.f12326b = i14;
                                            jVar62.f12327c = c0789b3;
                                            intent5 = c0788a3.g(abstractActivityC0918A3, jVar62);
                                        } else {
                                            C0794g c0794g3 = new C0794g(0);
                                            int i16 = Build.VERSION.SDK_INT;
                                            if (i16 < 33) {
                                                if (i16 >= 30) {
                                                    extensionVersion10 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar7 = new h.j();
                                                jVar7.f12325a = c0790c3;
                                                if (i16 < 33) {
                                                    if (i16 >= 30) {
                                                        extensionVersion9 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar7.f12325a = c0790c3;
                                                    jVar7.f12326b = i14;
                                                    jVar7.f12327c = c0789b3;
                                                    intent5 = c0794g3.G(abstractActivityC0918A3, jVar7);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar7.f12325a = c0790c3;
                                                jVar7.f12326b = i14;
                                                jVar7.f12327c = c0789b3;
                                                intent5 = c0794g3.G(abstractActivityC0918A3, jVar7);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar72 = new h.j();
                                            jVar72.f12325a = c0790c3;
                                            if (i16 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar72.f12325a = c0790c3;
                                            jVar72.f12326b = i14;
                                            jVar72.f12327c = c0789b3;
                                            intent5 = c0794g3.G(abstractActivityC0918A3, jVar72);
                                        }
                                    } else {
                                        intent5 = new Intent("android.intent.action.GET_CONTENT");
                                        intent5.setType("*/*");
                                        intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f14310a);
                                    }
                                    abstractActivityC0918A3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                wVar3.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            i iVar2 = this.f14314b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.a());
                            } catch (Throwable th) {
                                arrayList7 = AbstractC1032b.Z(th);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        B b10 = new B((Object) fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", (Object) rVar, (Object) h9, 16);
        if (iVar != null) {
            final int i10 = 1;
            b10.F(new Z6.b(iVar) { // from class: m7.o

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f14314b;

                {
                    this.f14314b = iVar;
                }

                /* JADX WARN: Code restructure failed: missing block: B:109:0x0230, code lost:
                
                    if (r3 >= 2) goto L114;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:115:0x024b, code lost:
                
                    if (r2 >= 2) goto L122;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:162:0x0332, code lost:
                
                    if (r3 >= 2) goto L165;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:168:0x034d, code lost:
                
                    if (r2 >= 2) goto L173;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:187:0x03a4, code lost:
                
                    if (r3 >= 2) goto L191;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:193:0x03bf, code lost:
                
                    if (r2 >= 2) goto L199;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
                
                    if (r10 >= 2) goto L33;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
                
                    if (r2 >= 2) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
                
                    if (r10 >= 2) goto L48;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
                
                    if (r3 >= 2) goto L55;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x01be, code lost:
                
                    if (r3 >= 2) goto L88;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01d9, code lost:
                
                    if (r2 >= 2) goto L96;
                 */
                /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
                /* JADX WARN: Removed duplicated region for block: B:166:0x0346  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x03b8  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x01d2  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    Intent intent;
                    int pickImagesMaxLimit;
                    int extensionVersion;
                    int extensionVersion2;
                    Intent intent2;
                    int pickImagesMaxLimit2;
                    int extensionVersion3;
                    int extensionVersion4;
                    Intent intent3;
                    int pickImagesMaxLimit3;
                    int extensionVersion5;
                    int extensionVersion6;
                    Intent intent4;
                    int pickImagesMaxLimit4;
                    int extensionVersion7;
                    int extensionVersion8;
                    Intent intent5;
                    int extensionVersion9;
                    int extensionVersion10;
                    int extensionVersion11;
                    int extensionVersion12;
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            t tVar = (t) arrayList2.get(0);
                            p pVar = (p) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            w wVar = new w(arrayList, c3, 24);
                            f1 f1Var = this.f14314b.f14299b;
                            g gVar = (f1Var == null || ((AbstractActivityC0918A) f1Var.f15289b) == null) ? null : (g) f1Var.f15290c;
                            if (gVar != null) {
                                s sVar = tVar.f14323b;
                                if (sVar != null) {
                                    gVar.f14292v = sVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue = nVar.f14310a.booleanValue();
                                C0791d c0791d = C0791d.f12415a;
                                C0789b c0789b = C0789b.f12413a;
                                C0790c c0790c = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A = gVar.f14285b;
                                if (!booleanValue) {
                                    int ordinal = tVar.f14322a.ordinal();
                                    if (ordinal == 0) {
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (gVar.j()) {
                                                G g2 = gVar.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g2.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g2.f9048b, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            gVar.h();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean booleanValue2 = nVar.f14311b.booleanValue();
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (booleanValue2) {
                                                C0794g c0794g = new C0794g(0);
                                                int i102 = Build.VERSION.SDK_INT;
                                                if (i102 < 33) {
                                                    if (i102 >= 30) {
                                                        extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar2 = new h.j();
                                                    jVar2.f12325a = c0790c;
                                                    if (i102 < 33) {
                                                        if (i102 >= 30) {
                                                            extensionVersion = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar2.f12325a = c0791d;
                                                        jVar2.f12326b = pickImagesMaxLimit;
                                                        jVar2.f12327c = c0789b;
                                                        intent = c0794g.G(abstractActivityC0918A, jVar2);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar2.f12325a = c0791d;
                                                    jVar2.f12326b = pickImagesMaxLimit;
                                                    jVar2.f12327c = c0789b;
                                                    intent = c0794g.G(abstractActivityC0918A, jVar2);
                                                }
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar22 = new h.j();
                                                jVar22.f12325a = c0790c;
                                                if (i102 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar22.f12325a = c0791d;
                                                jVar22.f12326b = pickImagesMaxLimit;
                                                jVar22.f12327c = c0789b;
                                                intent = c0794g.G(abstractActivityC0918A, jVar22);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0918A.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int p9 = android.support.v4.media.session.b.p(nVar);
                                    boolean booleanValue3 = nVar.f14311b.booleanValue();
                                    if (!gVar.k(pVar, null, wVar)) {
                                        g.a(wVar);
                                        break;
                                    } else {
                                        if (booleanValue3) {
                                            C0788a c0788a = new C0788a(p9);
                                            int i11 = Build.VERSION.SDK_INT;
                                            if (i11 < 33) {
                                                if (i11 >= 30) {
                                                    extensionVersion4 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit2 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar32 = new h.j();
                                                jVar32.f12325a = c0790c;
                                                if (i11 < 33) {
                                                    if (i11 >= 30) {
                                                        extensionVersion3 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar32.f12325a = c0791d;
                                                    jVar32.f12326b = pickImagesMaxLimit2;
                                                    jVar32.f12327c = c0789b;
                                                    intent2 = c0788a.g(abstractActivityC0918A, jVar32);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar32.f12325a = c0791d;
                                                jVar32.f12326b = pickImagesMaxLimit2;
                                                jVar32.f12327c = c0789b;
                                                intent2 = c0788a.g(abstractActivityC0918A, jVar32);
                                            }
                                            pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar322 = new h.j();
                                            jVar322.f12325a = c0790c;
                                            if (i11 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar322.f12325a = c0791d;
                                            jVar322.f12326b = pickImagesMaxLimit2;
                                            jVar322.f12327c = c0789b;
                                            intent2 = c0788a.g(abstractActivityC0918A, jVar322);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                wVar.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            t tVar2 = (t) arrayList4.get(0);
                            v vVar = (v) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            w wVar2 = new w(arrayList3, c3, 25);
                            f1 f1Var2 = this.f14314b.f14299b;
                            g gVar2 = (f1Var2 == null || ((AbstractActivityC0918A) f1Var2.f15289b) == null) ? null : (g) f1Var2.f15290c;
                            if (gVar2 != null) {
                                s sVar2 = tVar2.f14323b;
                                if (sVar2 != null) {
                                    gVar2.f14292v = sVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue4 = nVar2.f14310a.booleanValue();
                                C0792e c0792e = C0792e.f12416a;
                                C0789b c0789b2 = C0789b.f12413a;
                                C0790c c0790c2 = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A2 = gVar2.f14285b;
                                if (!booleanValue4) {
                                    int ordinal2 = tVar2.f14322a.ordinal();
                                    if (ordinal2 == 0) {
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (gVar2.j()) {
                                                G g9 = gVar2.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g9.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g9.f9048b, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            gVar2.i();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean booleanValue5 = nVar2.f14311b.booleanValue();
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (booleanValue5) {
                                                C0794g c0794g2 = new C0794g(0);
                                                int i12 = Build.VERSION.SDK_INT;
                                                if (i12 < 33) {
                                                    if (i12 >= 30) {
                                                        extensionVersion6 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit3 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar42 = new h.j();
                                                    jVar42.f12325a = c0790c2;
                                                    if (i12 < 33) {
                                                        if (i12 >= 30) {
                                                            extensionVersion5 = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar42.f12325a = c0792e;
                                                        jVar42.f12326b = pickImagesMaxLimit3;
                                                        jVar42.f12327c = c0789b2;
                                                        intent3 = c0794g2.G(abstractActivityC0918A2, jVar42);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar42.f12325a = c0792e;
                                                    jVar42.f12326b = pickImagesMaxLimit3;
                                                    jVar42.f12327c = c0789b2;
                                                    intent3 = c0794g2.G(abstractActivityC0918A2, jVar42);
                                                }
                                                pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar422 = new h.j();
                                                jVar422.f12325a = c0790c2;
                                                if (i12 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar422.f12325a = c0792e;
                                                jVar422.f12326b = pickImagesMaxLimit3;
                                                jVar422.f12327c = c0789b2;
                                                intent3 = c0794g2.G(abstractActivityC0918A2, jVar422);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0918A2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int p10 = android.support.v4.media.session.b.p(nVar2);
                                    boolean booleanValue6 = nVar2.f14311b.booleanValue();
                                    if (!gVar2.k(null, vVar, wVar2)) {
                                        g.a(wVar2);
                                        break;
                                    } else {
                                        if (booleanValue6) {
                                            C0788a c0788a2 = new C0788a(p10);
                                            int i13 = Build.VERSION.SDK_INT;
                                            if (i13 < 33) {
                                                if (i13 >= 30) {
                                                    extensionVersion8 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit4 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar52 = new h.j();
                                                jVar52.f12325a = c0790c2;
                                                if (i13 < 33) {
                                                    if (i13 >= 30) {
                                                        extensionVersion7 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar52.f12325a = c0792e;
                                                    jVar52.f12326b = pickImagesMaxLimit4;
                                                    jVar52.f12327c = c0789b2;
                                                    intent4 = c0788a2.g(abstractActivityC0918A2, jVar52);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar52.f12325a = c0792e;
                                                jVar52.f12326b = pickImagesMaxLimit4;
                                                jVar52.f12327c = c0789b2;
                                                intent4 = c0788a2.g(abstractActivityC0918A2, jVar52);
                                            }
                                            pickImagesMaxLimit4 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar522 = new h.j();
                                            jVar522.f12325a = c0790c2;
                                            if (i13 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar522.f12325a = c0792e;
                                            jVar522.f12326b = pickImagesMaxLimit4;
                                            jVar522.f12327c = c0789b2;
                                            intent4 = c0788a2.g(abstractActivityC0918A2, jVar522);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                wVar2.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            q qVar = (q) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            w wVar3 = new w(arrayList5, c3, 26);
                            f1 f1Var3 = this.f14314b.f14299b;
                            g gVar3 = (f1Var3 == null || ((AbstractActivityC0918A) f1Var3.f15289b) == null) ? null : (g) f1Var3.f15290c;
                            if (gVar3 != null) {
                                if (!gVar3.k(qVar.f14318a, null, wVar3)) {
                                    g.a(wVar3);
                                    break;
                                } else {
                                    boolean booleanValue7 = nVar3.f14311b.booleanValue();
                                    AbstractActivityC0918A abstractActivityC0918A3 = gVar3.f14285b;
                                    if (booleanValue7) {
                                        boolean booleanValue8 = nVar3.f14310a.booleanValue();
                                        C0789b c0789b3 = C0789b.f12413a;
                                        C0790c c0790c3 = C0790c.f12414a;
                                        int i14 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                        if (booleanValue8) {
                                            C0788a c0788a3 = new C0788a(android.support.v4.media.session.b.p(nVar3));
                                            int i15 = Build.VERSION.SDK_INT;
                                            if (i15 < 33) {
                                                if (i15 >= 30) {
                                                    extensionVersion12 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar62 = new h.j();
                                                jVar62.f12325a = c0790c3;
                                                if (i15 < 33) {
                                                    if (i15 >= 30) {
                                                        extensionVersion11 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar62.f12325a = c0790c3;
                                                    jVar62.f12326b = i14;
                                                    jVar62.f12327c = c0789b3;
                                                    intent5 = c0788a3.g(abstractActivityC0918A3, jVar62);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar62.f12325a = c0790c3;
                                                jVar62.f12326b = i14;
                                                jVar62.f12327c = c0789b3;
                                                intent5 = c0788a3.g(abstractActivityC0918A3, jVar62);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar622 = new h.j();
                                            jVar622.f12325a = c0790c3;
                                            if (i15 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar622.f12325a = c0790c3;
                                            jVar622.f12326b = i14;
                                            jVar622.f12327c = c0789b3;
                                            intent5 = c0788a3.g(abstractActivityC0918A3, jVar622);
                                        } else {
                                            C0794g c0794g3 = new C0794g(0);
                                            int i16 = Build.VERSION.SDK_INT;
                                            if (i16 < 33) {
                                                if (i16 >= 30) {
                                                    extensionVersion10 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar72 = new h.j();
                                                jVar72.f12325a = c0790c3;
                                                if (i16 < 33) {
                                                    if (i16 >= 30) {
                                                        extensionVersion9 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar72.f12325a = c0790c3;
                                                    jVar72.f12326b = i14;
                                                    jVar72.f12327c = c0789b3;
                                                    intent5 = c0794g3.G(abstractActivityC0918A3, jVar72);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar72.f12325a = c0790c3;
                                                jVar72.f12326b = i14;
                                                jVar72.f12327c = c0789b3;
                                                intent5 = c0794g3.G(abstractActivityC0918A3, jVar72);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar722 = new h.j();
                                            jVar722.f12325a = c0790c3;
                                            if (i16 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar722.f12325a = c0790c3;
                                            jVar722.f12326b = i14;
                                            jVar722.f12327c = c0789b3;
                                            intent5 = c0794g3.G(abstractActivityC0918A3, jVar722);
                                        }
                                    } else {
                                        intent5 = new Intent("android.intent.action.GET_CONTENT");
                                        intent5.setType("*/*");
                                        intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f14310a);
                                    }
                                    abstractActivityC0918A3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                wVar3.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            i iVar2 = this.f14314b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.a());
                            } catch (Throwable th) {
                                arrayList7 = AbstractC1032b.Z(th);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b10.F(null);
        }
        B b11 = new B((Object) fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", (Object) rVar, (Object) null, 16);
        if (iVar != null) {
            final int i11 = 2;
            b11.F(new Z6.b(iVar) { // from class: m7.o

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f14314b;

                {
                    this.f14314b = iVar;
                }

                /* JADX WARN: Code restructure failed: missing block: B:109:0x0230, code lost:
                
                    if (r3 >= 2) goto L114;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:115:0x024b, code lost:
                
                    if (r2 >= 2) goto L122;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:162:0x0332, code lost:
                
                    if (r3 >= 2) goto L165;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:168:0x034d, code lost:
                
                    if (r2 >= 2) goto L173;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:187:0x03a4, code lost:
                
                    if (r3 >= 2) goto L191;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:193:0x03bf, code lost:
                
                    if (r2 >= 2) goto L199;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
                
                    if (r10 >= 2) goto L33;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
                
                    if (r2 >= 2) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
                
                    if (r10 >= 2) goto L48;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
                
                    if (r3 >= 2) goto L55;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x01be, code lost:
                
                    if (r3 >= 2) goto L88;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01d9, code lost:
                
                    if (r2 >= 2) goto L96;
                 */
                /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
                /* JADX WARN: Removed duplicated region for block: B:166:0x0346  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x03b8  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x01d2  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    Intent intent;
                    int pickImagesMaxLimit;
                    int extensionVersion;
                    int extensionVersion2;
                    Intent intent2;
                    int pickImagesMaxLimit2;
                    int extensionVersion3;
                    int extensionVersion4;
                    Intent intent3;
                    int pickImagesMaxLimit3;
                    int extensionVersion5;
                    int extensionVersion6;
                    Intent intent4;
                    int pickImagesMaxLimit4;
                    int extensionVersion7;
                    int extensionVersion8;
                    Intent intent5;
                    int extensionVersion9;
                    int extensionVersion10;
                    int extensionVersion11;
                    int extensionVersion12;
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            t tVar = (t) arrayList2.get(0);
                            p pVar = (p) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            w wVar = new w(arrayList, c3, 24);
                            f1 f1Var = this.f14314b.f14299b;
                            g gVar = (f1Var == null || ((AbstractActivityC0918A) f1Var.f15289b) == null) ? null : (g) f1Var.f15290c;
                            if (gVar != null) {
                                s sVar = tVar.f14323b;
                                if (sVar != null) {
                                    gVar.f14292v = sVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue = nVar.f14310a.booleanValue();
                                C0791d c0791d = C0791d.f12415a;
                                C0789b c0789b = C0789b.f12413a;
                                C0790c c0790c = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A = gVar.f14285b;
                                if (!booleanValue) {
                                    int ordinal = tVar.f14322a.ordinal();
                                    if (ordinal == 0) {
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (gVar.j()) {
                                                G g2 = gVar.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g2.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g2.f9048b, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            gVar.h();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean booleanValue2 = nVar.f14311b.booleanValue();
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (booleanValue2) {
                                                C0794g c0794g = new C0794g(0);
                                                int i102 = Build.VERSION.SDK_INT;
                                                if (i102 < 33) {
                                                    if (i102 >= 30) {
                                                        extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar22 = new h.j();
                                                    jVar22.f12325a = c0790c;
                                                    if (i102 < 33) {
                                                        if (i102 >= 30) {
                                                            extensionVersion = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar22.f12325a = c0791d;
                                                        jVar22.f12326b = pickImagesMaxLimit;
                                                        jVar22.f12327c = c0789b;
                                                        intent = c0794g.G(abstractActivityC0918A, jVar22);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar22.f12325a = c0791d;
                                                    jVar22.f12326b = pickImagesMaxLimit;
                                                    jVar22.f12327c = c0789b;
                                                    intent = c0794g.G(abstractActivityC0918A, jVar22);
                                                }
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar222 = new h.j();
                                                jVar222.f12325a = c0790c;
                                                if (i102 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar222.f12325a = c0791d;
                                                jVar222.f12326b = pickImagesMaxLimit;
                                                jVar222.f12327c = c0789b;
                                                intent = c0794g.G(abstractActivityC0918A, jVar222);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0918A.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int p9 = android.support.v4.media.session.b.p(nVar);
                                    boolean booleanValue3 = nVar.f14311b.booleanValue();
                                    if (!gVar.k(pVar, null, wVar)) {
                                        g.a(wVar);
                                        break;
                                    } else {
                                        if (booleanValue3) {
                                            C0788a c0788a = new C0788a(p9);
                                            int i112 = Build.VERSION.SDK_INT;
                                            if (i112 < 33) {
                                                if (i112 >= 30) {
                                                    extensionVersion4 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit2 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar322 = new h.j();
                                                jVar322.f12325a = c0790c;
                                                if (i112 < 33) {
                                                    if (i112 >= 30) {
                                                        extensionVersion3 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar322.f12325a = c0791d;
                                                    jVar322.f12326b = pickImagesMaxLimit2;
                                                    jVar322.f12327c = c0789b;
                                                    intent2 = c0788a.g(abstractActivityC0918A, jVar322);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar322.f12325a = c0791d;
                                                jVar322.f12326b = pickImagesMaxLimit2;
                                                jVar322.f12327c = c0789b;
                                                intent2 = c0788a.g(abstractActivityC0918A, jVar322);
                                            }
                                            pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar3222 = new h.j();
                                            jVar3222.f12325a = c0790c;
                                            if (i112 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar3222.f12325a = c0791d;
                                            jVar3222.f12326b = pickImagesMaxLimit2;
                                            jVar3222.f12327c = c0789b;
                                            intent2 = c0788a.g(abstractActivityC0918A, jVar3222);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                wVar.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            t tVar2 = (t) arrayList4.get(0);
                            v vVar = (v) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            w wVar2 = new w(arrayList3, c3, 25);
                            f1 f1Var2 = this.f14314b.f14299b;
                            g gVar2 = (f1Var2 == null || ((AbstractActivityC0918A) f1Var2.f15289b) == null) ? null : (g) f1Var2.f15290c;
                            if (gVar2 != null) {
                                s sVar2 = tVar2.f14323b;
                                if (sVar2 != null) {
                                    gVar2.f14292v = sVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue4 = nVar2.f14310a.booleanValue();
                                C0792e c0792e = C0792e.f12416a;
                                C0789b c0789b2 = C0789b.f12413a;
                                C0790c c0790c2 = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A2 = gVar2.f14285b;
                                if (!booleanValue4) {
                                    int ordinal2 = tVar2.f14322a.ordinal();
                                    if (ordinal2 == 0) {
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (gVar2.j()) {
                                                G g9 = gVar2.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g9.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g9.f9048b, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            gVar2.i();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean booleanValue5 = nVar2.f14311b.booleanValue();
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (booleanValue5) {
                                                C0794g c0794g2 = new C0794g(0);
                                                int i12 = Build.VERSION.SDK_INT;
                                                if (i12 < 33) {
                                                    if (i12 >= 30) {
                                                        extensionVersion6 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit3 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar422 = new h.j();
                                                    jVar422.f12325a = c0790c2;
                                                    if (i12 < 33) {
                                                        if (i12 >= 30) {
                                                            extensionVersion5 = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar422.f12325a = c0792e;
                                                        jVar422.f12326b = pickImagesMaxLimit3;
                                                        jVar422.f12327c = c0789b2;
                                                        intent3 = c0794g2.G(abstractActivityC0918A2, jVar422);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar422.f12325a = c0792e;
                                                    jVar422.f12326b = pickImagesMaxLimit3;
                                                    jVar422.f12327c = c0789b2;
                                                    intent3 = c0794g2.G(abstractActivityC0918A2, jVar422);
                                                }
                                                pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar4222 = new h.j();
                                                jVar4222.f12325a = c0790c2;
                                                if (i12 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar4222.f12325a = c0792e;
                                                jVar4222.f12326b = pickImagesMaxLimit3;
                                                jVar4222.f12327c = c0789b2;
                                                intent3 = c0794g2.G(abstractActivityC0918A2, jVar4222);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0918A2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int p10 = android.support.v4.media.session.b.p(nVar2);
                                    boolean booleanValue6 = nVar2.f14311b.booleanValue();
                                    if (!gVar2.k(null, vVar, wVar2)) {
                                        g.a(wVar2);
                                        break;
                                    } else {
                                        if (booleanValue6) {
                                            C0788a c0788a2 = new C0788a(p10);
                                            int i13 = Build.VERSION.SDK_INT;
                                            if (i13 < 33) {
                                                if (i13 >= 30) {
                                                    extensionVersion8 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit4 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar522 = new h.j();
                                                jVar522.f12325a = c0790c2;
                                                if (i13 < 33) {
                                                    if (i13 >= 30) {
                                                        extensionVersion7 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar522.f12325a = c0792e;
                                                    jVar522.f12326b = pickImagesMaxLimit4;
                                                    jVar522.f12327c = c0789b2;
                                                    intent4 = c0788a2.g(abstractActivityC0918A2, jVar522);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar522.f12325a = c0792e;
                                                jVar522.f12326b = pickImagesMaxLimit4;
                                                jVar522.f12327c = c0789b2;
                                                intent4 = c0788a2.g(abstractActivityC0918A2, jVar522);
                                            }
                                            pickImagesMaxLimit4 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar5222 = new h.j();
                                            jVar5222.f12325a = c0790c2;
                                            if (i13 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar5222.f12325a = c0792e;
                                            jVar5222.f12326b = pickImagesMaxLimit4;
                                            jVar5222.f12327c = c0789b2;
                                            intent4 = c0788a2.g(abstractActivityC0918A2, jVar5222);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                wVar2.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            q qVar = (q) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            w wVar3 = new w(arrayList5, c3, 26);
                            f1 f1Var3 = this.f14314b.f14299b;
                            g gVar3 = (f1Var3 == null || ((AbstractActivityC0918A) f1Var3.f15289b) == null) ? null : (g) f1Var3.f15290c;
                            if (gVar3 != null) {
                                if (!gVar3.k(qVar.f14318a, null, wVar3)) {
                                    g.a(wVar3);
                                    break;
                                } else {
                                    boolean booleanValue7 = nVar3.f14311b.booleanValue();
                                    AbstractActivityC0918A abstractActivityC0918A3 = gVar3.f14285b;
                                    if (booleanValue7) {
                                        boolean booleanValue8 = nVar3.f14310a.booleanValue();
                                        C0789b c0789b3 = C0789b.f12413a;
                                        C0790c c0790c3 = C0790c.f12414a;
                                        int i14 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                        if (booleanValue8) {
                                            C0788a c0788a3 = new C0788a(android.support.v4.media.session.b.p(nVar3));
                                            int i15 = Build.VERSION.SDK_INT;
                                            if (i15 < 33) {
                                                if (i15 >= 30) {
                                                    extensionVersion12 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar622 = new h.j();
                                                jVar622.f12325a = c0790c3;
                                                if (i15 < 33) {
                                                    if (i15 >= 30) {
                                                        extensionVersion11 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar622.f12325a = c0790c3;
                                                    jVar622.f12326b = i14;
                                                    jVar622.f12327c = c0789b3;
                                                    intent5 = c0788a3.g(abstractActivityC0918A3, jVar622);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar622.f12325a = c0790c3;
                                                jVar622.f12326b = i14;
                                                jVar622.f12327c = c0789b3;
                                                intent5 = c0788a3.g(abstractActivityC0918A3, jVar622);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar6222 = new h.j();
                                            jVar6222.f12325a = c0790c3;
                                            if (i15 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar6222.f12325a = c0790c3;
                                            jVar6222.f12326b = i14;
                                            jVar6222.f12327c = c0789b3;
                                            intent5 = c0788a3.g(abstractActivityC0918A3, jVar6222);
                                        } else {
                                            C0794g c0794g3 = new C0794g(0);
                                            int i16 = Build.VERSION.SDK_INT;
                                            if (i16 < 33) {
                                                if (i16 >= 30) {
                                                    extensionVersion10 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar722 = new h.j();
                                                jVar722.f12325a = c0790c3;
                                                if (i16 < 33) {
                                                    if (i16 >= 30) {
                                                        extensionVersion9 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar722.f12325a = c0790c3;
                                                    jVar722.f12326b = i14;
                                                    jVar722.f12327c = c0789b3;
                                                    intent5 = c0794g3.G(abstractActivityC0918A3, jVar722);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar722.f12325a = c0790c3;
                                                jVar722.f12326b = i14;
                                                jVar722.f12327c = c0789b3;
                                                intent5 = c0794g3.G(abstractActivityC0918A3, jVar722);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar7222 = new h.j();
                                            jVar7222.f12325a = c0790c3;
                                            if (i16 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar7222.f12325a = c0790c3;
                                            jVar7222.f12326b = i14;
                                            jVar7222.f12327c = c0789b3;
                                            intent5 = c0794g3.G(abstractActivityC0918A3, jVar7222);
                                        }
                                    } else {
                                        intent5 = new Intent("android.intent.action.GET_CONTENT");
                                        intent5.setType("*/*");
                                        intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f14310a);
                                    }
                                    abstractActivityC0918A3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                wVar3.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            i iVar2 = this.f14314b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.a());
                            } catch (Throwable th) {
                                arrayList7 = AbstractC1032b.Z(th);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        } else {
            b11.F(null);
        }
        B b12 = new B((Object) fVar, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", (Object) rVar, (Object) h9, 16);
        if (iVar == null) {
            b12.F(null);
        } else {
            final int i12 = 3;
            b12.F(new Z6.b(iVar) { // from class: m7.o

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f14314b;

                {
                    this.f14314b = iVar;
                }

                /* JADX WARN: Code restructure failed: missing block: B:109:0x0230, code lost:
                
                    if (r3 >= 2) goto L114;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:115:0x024b, code lost:
                
                    if (r2 >= 2) goto L122;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:162:0x0332, code lost:
                
                    if (r3 >= 2) goto L165;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:168:0x034d, code lost:
                
                    if (r2 >= 2) goto L173;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:187:0x03a4, code lost:
                
                    if (r3 >= 2) goto L191;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:193:0x03bf, code lost:
                
                    if (r2 >= 2) goto L199;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:32:0x00a3, code lost:
                
                    if (r10 >= 2) goto L33;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
                
                    if (r2 >= 2) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:47:0x00da, code lost:
                
                    if (r10 >= 2) goto L48;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:52:0x00f0, code lost:
                
                    if (r3 >= 2) goto L55;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:84:0x01be, code lost:
                
                    if (r3 >= 2) goto L88;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:90:0x01d9, code lost:
                
                    if (r2 >= 2) goto L96;
                 */
                /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
                /* JADX WARN: Removed duplicated region for block: B:166:0x0346  */
                /* JADX WARN: Removed duplicated region for block: B:191:0x03b8  */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00ea  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x01d2  */
                @Override // Z6.b
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void t(Object obj, C c3) {
                    Intent intent;
                    int pickImagesMaxLimit;
                    int extensionVersion;
                    int extensionVersion2;
                    Intent intent2;
                    int pickImagesMaxLimit2;
                    int extensionVersion3;
                    int extensionVersion4;
                    Intent intent3;
                    int pickImagesMaxLimit3;
                    int extensionVersion5;
                    int extensionVersion6;
                    Intent intent4;
                    int pickImagesMaxLimit4;
                    int extensionVersion7;
                    int extensionVersion8;
                    Intent intent5;
                    int extensionVersion9;
                    int extensionVersion10;
                    int extensionVersion11;
                    int extensionVersion12;
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj;
                            t tVar = (t) arrayList2.get(0);
                            p pVar = (p) arrayList2.get(1);
                            n nVar = (n) arrayList2.get(2);
                            w wVar = new w(arrayList, c3, 24);
                            f1 f1Var = this.f14314b.f14299b;
                            g gVar = (f1Var == null || ((AbstractActivityC0918A) f1Var.f15289b) == null) ? null : (g) f1Var.f15290c;
                            if (gVar != null) {
                                s sVar = tVar.f14323b;
                                if (sVar != null) {
                                    gVar.f14292v = sVar.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue = nVar.f14310a.booleanValue();
                                C0791d c0791d = C0791d.f12415a;
                                C0789b c0789b = C0789b.f12413a;
                                C0790c c0790c = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A = gVar.f14285b;
                                if (!booleanValue) {
                                    int ordinal = tVar.f14322a.ordinal();
                                    if (ordinal == 0) {
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (gVar.j()) {
                                                G g2 = gVar.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g2.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g2.f9048b, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            gVar.h();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean booleanValue2 = nVar.f14311b.booleanValue();
                                        if (!gVar.k(pVar, null, wVar)) {
                                            g.a(wVar);
                                            break;
                                        } else {
                                            if (booleanValue2) {
                                                C0794g c0794g = new C0794g(0);
                                                int i102 = Build.VERSION.SDK_INT;
                                                if (i102 < 33) {
                                                    if (i102 >= 30) {
                                                        extensionVersion2 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar222 = new h.j();
                                                    jVar222.f12325a = c0790c;
                                                    if (i102 < 33) {
                                                        if (i102 >= 30) {
                                                            extensionVersion = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar222.f12325a = c0791d;
                                                        jVar222.f12326b = pickImagesMaxLimit;
                                                        jVar222.f12327c = c0789b;
                                                        intent = c0794g.G(abstractActivityC0918A, jVar222);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar222.f12325a = c0791d;
                                                    jVar222.f12326b = pickImagesMaxLimit;
                                                    jVar222.f12327c = c0789b;
                                                    intent = c0794g.G(abstractActivityC0918A, jVar222);
                                                }
                                                pickImagesMaxLimit = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar2222 = new h.j();
                                                jVar2222.f12325a = c0790c;
                                                if (i102 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar2222.f12325a = c0791d;
                                                jVar2222.f12326b = pickImagesMaxLimit;
                                                jVar2222.f12327c = c0789b;
                                                intent = c0794g.G(abstractActivityC0918A, jVar2222);
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            abstractActivityC0918A.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int p9 = android.support.v4.media.session.b.p(nVar);
                                    boolean booleanValue3 = nVar.f14311b.booleanValue();
                                    if (!gVar.k(pVar, null, wVar)) {
                                        g.a(wVar);
                                        break;
                                    } else {
                                        if (booleanValue3) {
                                            C0788a c0788a = new C0788a(p9);
                                            int i112 = Build.VERSION.SDK_INT;
                                            if (i112 < 33) {
                                                if (i112 >= 30) {
                                                    extensionVersion4 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit2 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar3222 = new h.j();
                                                jVar3222.f12325a = c0790c;
                                                if (i112 < 33) {
                                                    if (i112 >= 30) {
                                                        extensionVersion3 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar3222.f12325a = c0791d;
                                                    jVar3222.f12326b = pickImagesMaxLimit2;
                                                    jVar3222.f12327c = c0789b;
                                                    intent2 = c0788a.g(abstractActivityC0918A, jVar3222);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar3222.f12325a = c0791d;
                                                jVar3222.f12326b = pickImagesMaxLimit2;
                                                jVar3222.f12327c = c0789b;
                                                intent2 = c0788a.g(abstractActivityC0918A, jVar3222);
                                            }
                                            pickImagesMaxLimit2 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar32222 = new h.j();
                                            jVar32222.f12325a = c0790c;
                                            if (i112 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar32222.f12325a = c0791d;
                                            jVar32222.f12326b = pickImagesMaxLimit2;
                                            jVar32222.f12327c = c0789b;
                                            intent2 = c0788a.g(abstractActivityC0918A, jVar32222);
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                wVar.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj;
                            t tVar2 = (t) arrayList4.get(0);
                            v vVar = (v) arrayList4.get(1);
                            n nVar2 = (n) arrayList4.get(2);
                            w wVar2 = new w(arrayList3, c3, 25);
                            f1 f1Var2 = this.f14314b.f14299b;
                            g gVar2 = (f1Var2 == null || ((AbstractActivityC0918A) f1Var2.f15289b) == null) ? null : (g) f1Var2.f15290c;
                            if (gVar2 != null) {
                                s sVar2 = tVar2.f14323b;
                                if (sVar2 != null) {
                                    gVar2.f14292v = sVar2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean booleanValue4 = nVar2.f14310a.booleanValue();
                                C0792e c0792e = C0792e.f12416a;
                                C0789b c0789b2 = C0789b.f12413a;
                                C0790c c0790c2 = C0790c.f12414a;
                                AbstractActivityC0918A abstractActivityC0918A2 = gVar2.f14285b;
                                if (!booleanValue4) {
                                    int ordinal2 = tVar2.f14322a.ordinal();
                                    if (ordinal2 == 0) {
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (gVar2.j()) {
                                                G g9 = gVar2.f14288e;
                                                if (J.d.a((AbstractActivityC0918A) g9.f9048b, "android.permission.CAMERA") != 0) {
                                                    AbstractC0053b.e((AbstractActivityC0918A) g9.f9048b, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            gVar2.i();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean booleanValue5 = nVar2.f14311b.booleanValue();
                                        if (!gVar2.k(null, vVar, wVar2)) {
                                            g.a(wVar2);
                                            break;
                                        } else {
                                            if (booleanValue5) {
                                                C0794g c0794g2 = new C0794g(0);
                                                int i122 = Build.VERSION.SDK_INT;
                                                if (i122 < 33) {
                                                    if (i122 >= 30) {
                                                        extensionVersion6 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    pickImagesMaxLimit3 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                    h.j jVar4222 = new h.j();
                                                    jVar4222.f12325a = c0790c2;
                                                    if (i122 < 33) {
                                                        if (i122 >= 30) {
                                                            extensionVersion5 = SdkExtensions.getExtensionVersion(30);
                                                            break;
                                                        }
                                                        jVar4222.f12325a = c0792e;
                                                        jVar4222.f12326b = pickImagesMaxLimit3;
                                                        jVar4222.f12327c = c0789b2;
                                                        intent3 = c0794g2.G(abstractActivityC0918A2, jVar4222);
                                                    }
                                                    MediaStore.getPickImagesMaxLimit();
                                                    jVar4222.f12325a = c0792e;
                                                    jVar4222.f12326b = pickImagesMaxLimit3;
                                                    jVar4222.f12327c = c0789b2;
                                                    intent3 = c0794g2.G(abstractActivityC0918A2, jVar4222);
                                                }
                                                pickImagesMaxLimit3 = MediaStore.getPickImagesMaxLimit();
                                                h.j jVar42222 = new h.j();
                                                jVar42222.f12325a = c0790c2;
                                                if (i122 < 33) {
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar42222.f12325a = c0792e;
                                                jVar42222.f12326b = pickImagesMaxLimit3;
                                                jVar42222.f12327c = c0789b2;
                                                intent3 = c0794g2.G(abstractActivityC0918A2, jVar42222);
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            abstractActivityC0918A2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int p10 = android.support.v4.media.session.b.p(nVar2);
                                    boolean booleanValue6 = nVar2.f14311b.booleanValue();
                                    if (!gVar2.k(null, vVar, wVar2)) {
                                        g.a(wVar2);
                                        break;
                                    } else {
                                        if (booleanValue6) {
                                            C0788a c0788a2 = new C0788a(p10);
                                            int i13 = Build.VERSION.SDK_INT;
                                            if (i13 < 33) {
                                                if (i13 >= 30) {
                                                    extensionVersion8 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                pickImagesMaxLimit4 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                                h.j jVar5222 = new h.j();
                                                jVar5222.f12325a = c0790c2;
                                                if (i13 < 33) {
                                                    if (i13 >= 30) {
                                                        extensionVersion7 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar5222.f12325a = c0792e;
                                                    jVar5222.f12326b = pickImagesMaxLimit4;
                                                    jVar5222.f12327c = c0789b2;
                                                    intent4 = c0788a2.g(abstractActivityC0918A2, jVar5222);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar5222.f12325a = c0792e;
                                                jVar5222.f12326b = pickImagesMaxLimit4;
                                                jVar5222.f12327c = c0789b2;
                                                intent4 = c0788a2.g(abstractActivityC0918A2, jVar5222);
                                            }
                                            pickImagesMaxLimit4 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar52222 = new h.j();
                                            jVar52222.f12325a = c0790c2;
                                            if (i13 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar52222.f12325a = c0792e;
                                            jVar52222.f12326b = pickImagesMaxLimit4;
                                            jVar52222.f12327c = c0789b2;
                                            intent4 = c0788a2.g(abstractActivityC0918A2, jVar52222);
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        abstractActivityC0918A2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                wVar2.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            ArrayList arrayList5 = new ArrayList();
                            ArrayList arrayList6 = (ArrayList) obj;
                            q qVar = (q) arrayList6.get(0);
                            n nVar3 = (n) arrayList6.get(1);
                            w wVar3 = new w(arrayList5, c3, 26);
                            f1 f1Var3 = this.f14314b.f14299b;
                            g gVar3 = (f1Var3 == null || ((AbstractActivityC0918A) f1Var3.f15289b) == null) ? null : (g) f1Var3.f15290c;
                            if (gVar3 != null) {
                                if (!gVar3.k(qVar.f14318a, null, wVar3)) {
                                    g.a(wVar3);
                                    break;
                                } else {
                                    boolean booleanValue7 = nVar3.f14311b.booleanValue();
                                    AbstractActivityC0918A abstractActivityC0918A3 = gVar3.f14285b;
                                    if (booleanValue7) {
                                        boolean booleanValue8 = nVar3.f14310a.booleanValue();
                                        C0789b c0789b3 = C0789b.f12413a;
                                        C0790c c0790c3 = C0790c.f12414a;
                                        int i14 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                                        if (booleanValue8) {
                                            C0788a c0788a3 = new C0788a(android.support.v4.media.session.b.p(nVar3));
                                            int i15 = Build.VERSION.SDK_INT;
                                            if (i15 < 33) {
                                                if (i15 >= 30) {
                                                    extensionVersion12 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar6222 = new h.j();
                                                jVar6222.f12325a = c0790c3;
                                                if (i15 < 33) {
                                                    if (i15 >= 30) {
                                                        extensionVersion11 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar6222.f12325a = c0790c3;
                                                    jVar6222.f12326b = i14;
                                                    jVar6222.f12327c = c0789b3;
                                                    intent5 = c0788a3.g(abstractActivityC0918A3, jVar6222);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar6222.f12325a = c0790c3;
                                                jVar6222.f12326b = i14;
                                                jVar6222.f12327c = c0789b3;
                                                intent5 = c0788a3.g(abstractActivityC0918A3, jVar6222);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar62222 = new h.j();
                                            jVar62222.f12325a = c0790c3;
                                            if (i15 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar62222.f12325a = c0790c3;
                                            jVar62222.f12326b = i14;
                                            jVar62222.f12327c = c0789b3;
                                            intent5 = c0788a3.g(abstractActivityC0918A3, jVar62222);
                                        } else {
                                            C0794g c0794g3 = new C0794g(0);
                                            int i16 = Build.VERSION.SDK_INT;
                                            if (i16 < 33) {
                                                if (i16 >= 30) {
                                                    extensionVersion10 = SdkExtensions.getExtensionVersion(30);
                                                    break;
                                                }
                                                h.j jVar7222 = new h.j();
                                                jVar7222.f12325a = c0790c3;
                                                if (i16 < 33) {
                                                    if (i16 >= 30) {
                                                        extensionVersion9 = SdkExtensions.getExtensionVersion(30);
                                                        break;
                                                    }
                                                    jVar7222.f12325a = c0790c3;
                                                    jVar7222.f12326b = i14;
                                                    jVar7222.f12327c = c0789b3;
                                                    intent5 = c0794g3.G(abstractActivityC0918A3, jVar7222);
                                                }
                                                MediaStore.getPickImagesMaxLimit();
                                                jVar7222.f12325a = c0790c3;
                                                jVar7222.f12326b = i14;
                                                jVar7222.f12327c = c0789b3;
                                                intent5 = c0794g3.G(abstractActivityC0918A3, jVar7222);
                                            }
                                            i14 = MediaStore.getPickImagesMaxLimit();
                                            h.j jVar72222 = new h.j();
                                            jVar72222.f12325a = c0790c3;
                                            if (i16 < 33) {
                                            }
                                            MediaStore.getPickImagesMaxLimit();
                                            jVar72222.f12325a = c0790c3;
                                            jVar72222.f12326b = i14;
                                            jVar72222.f12327c = c0789b3;
                                            intent5 = c0794g3.G(abstractActivityC0918A3, jVar72222);
                                        }
                                    } else {
                                        intent5 = new Intent("android.intent.action.GET_CONTENT");
                                        intent5.setType("*/*");
                                        intent5.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent5.putExtra("android.intent.extra.ALLOW_MULTIPLE", nVar3.f14310a);
                                    }
                                    abstractActivityC0918A3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                wVar3.d(new m("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            i iVar2 = this.f14314b;
                            ArrayList arrayList7 = new ArrayList();
                            try {
                                arrayList7.add(0, iVar2.a());
                            } catch (Throwable th) {
                                arrayList7 = AbstractC1032b.Z(th);
                            }
                            c3.h(arrayList7);
                            break;
                    }
                }
            });
        }
    }

    public final k a() {
        boolean z8;
        Object obj;
        ArrayList arrayList;
        Set<String> stringSet;
        f1 f1Var = this.f14299b;
        g gVar = (f1Var == null || ((AbstractActivityC0918A) f1Var.f15289b) == null) ? null : (g) f1Var.f15290c;
        if (gVar == null) {
            throw new m("no_activity", "image_picker plugin requires a foreground activity.");
        }
        C0995a c0995a = gVar.f14287d;
        c0995a.getClass();
        HashMap hashMap = new HashMap();
        Activity activity = c0995a.f14271a;
        int i9 = 0;
        SharedPreferences sharedPreferences = activity.getSharedPreferences("flutter_image_picker_shared_preference", 0);
        boolean z9 = true;
        if (!sharedPreferences.contains("flutter_image_picker_image_path") || (stringSet = sharedPreferences.getStringSet("flutter_image_picker_image_path", null)) == null) {
            z8 = false;
        } else {
            hashMap.put("pathList", new ArrayList(stringSet));
            z8 = true;
        }
        if (sharedPreferences.contains("flutter_image_picker_error_code")) {
            String string = sharedPreferences.getString("flutter_image_picker_error_code", StringUtils.EMPTY);
            String string2 = sharedPreferences.contains("flutter_image_picker_error_message") ? sharedPreferences.getString("flutter_image_picker_error_message", StringUtils.EMPTY) : null;
            j jVar = new j();
            if (string == null) {
                throw new IllegalStateException("Nonnull field \"code\" is null.");
            }
            jVar.f14300a = string;
            jVar.f14301b = string2;
            hashMap.put("error", jVar);
        } else {
            z9 = z8;
        }
        if (z9) {
            if (sharedPreferences.contains("flutter_image_picker_type")) {
                hashMap.put("type", sharedPreferences.getString("flutter_image_picker_type", StringUtils.EMPTY).equals("video") ? l.VIDEO : l.IMAGE);
            }
            obj = "pathList";
            if (sharedPreferences.contains("flutter_image_picker_max_width")) {
                hashMap.put("maxWidth", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_width", 0L))));
            }
            if (sharedPreferences.contains("flutter_image_picker_max_height")) {
                hashMap.put("maxHeight", Double.valueOf(Double.longBitsToDouble(sharedPreferences.getLong("flutter_image_picker_max_height", 0L))));
            }
            hashMap.put("imageQuality", Integer.valueOf(sharedPreferences.getInt("flutter_image_picker_image_quality", 100)));
        } else {
            obj = "pathList";
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        l lVar = (l) hashMap.get("type");
        if (lVar == null) {
            lVar = null;
        }
        j jVar2 = (j) hashMap.get("error");
        ArrayList arrayList2 = (ArrayList) hashMap.get(obj);
        if (arrayList2 != null) {
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Double d4 = (Double) hashMap.get("maxWidth");
                Double d7 = (Double) hashMap.get("maxHeight");
                Integer num = (Integer) hashMap.get("imageQuality");
                arrayList.add(gVar.f14286c.a(str, d4, d7, num == null ? 100 : num.intValue()));
                i9 = 0;
            }
        } else {
            arrayList = null;
        }
        activity.getSharedPreferences("flutter_image_picker_shared_preference", i9).edit().clear().apply();
        k kVar = new k();
        if (lVar == null) {
            throw new IllegalStateException("Nonnull field \"type\" is null.");
        }
        kVar.f14302a = lVar;
        kVar.f14303b = jVar2;
        if (arrayList == null) {
            throw new IllegalStateException("Nonnull field \"paths\" is null.");
        }
        kVar.f14304c = arrayList;
        return kVar;
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b bVar) {
        V6.a aVar = this.f14298a;
        Z6.f fVar = aVar.f7108c;
        Application application = (Application) aVar.f7106a;
        f1 f1Var = (f1) bVar;
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) f1Var.f15288a;
        f1 f1Var2 = new f1();
        f1Var2.f15288a = application;
        f1Var2.f15289b = abstractActivityC0918A;
        f1Var2.f15292e = bVar;
        f1Var2.f15293f = fVar;
        f1Var2.f15290c = new g(abstractActivityC0918A, new C0995a(abstractActivityC0918A, new Y7.b(27)), new C0995a(abstractActivityC0918A));
        b(fVar, this);
        f1Var2.f15291d = new h(this, abstractActivityC0918A);
        f1Var.a((g) f1Var2.f15290c);
        f1Var.b((g) f1Var2.f15290c);
        AbstractC0404o lifecycle = ((HiddenLifecycleReference) f1Var.f15289b).getLifecycle();
        f1Var2.f15294t = lifecycle;
        lifecycle.a((h) f1Var2.f15291d);
        this.f14299b = f1Var2;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a aVar) {
        this.f14298a = aVar;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        f1 f1Var = this.f14299b;
        if (f1Var != null) {
            W6.b bVar = (W6.b) f1Var.f15292e;
            if (bVar != null) {
                ((f1) bVar).i((g) f1Var.f15290c);
                W6.b bVar2 = (W6.b) f1Var.f15292e;
                ((HashSet) ((f1) bVar2).f15290c).remove((g) f1Var.f15290c);
                f1Var.f15292e = null;
            }
            AbstractC0404o abstractC0404o = (AbstractC0404o) f1Var.f15294t;
            if (abstractC0404o != null) {
                abstractC0404o.b((h) f1Var.f15291d);
                f1Var.f15294t = null;
            }
            b((Z6.f) f1Var.f15293f, null);
            Application application = (Application) f1Var.f15288a;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks((h) f1Var.f15291d);
                f1Var.f15288a = null;
            }
            f1Var.f15289b = null;
            f1Var.f15291d = null;
            f1Var.f15290c = null;
            this.f14299b = null;
        }
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a aVar) {
        this.f14298a = null;
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b bVar) {
        onAttachedToActivity(bVar);
    }
}
