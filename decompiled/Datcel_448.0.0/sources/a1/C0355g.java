package a1;

import X4.AbstractC0315o;
import Y4.C0329g;
import a1.C0355g;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.util.Base64;
import android.util.Log;
import android.webkit.MimeTypeMap;
import b6.C0446a;
import b6.C0447b;
import com.google.firebase.auth.FirebaseAuth;
import h3.InterfaceC0781a;
import i0.C0796b;
import j5.InterfaceC0872j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentSkipListMap;
import l0.AbstractActivityC0918A;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import q6.C1172f;
import q6.EnumC1170d;
import s6.AbstractC1242b;
import s6.C1241a;

/* renamed from: a1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0355g implements InterfaceC0357i, s, com.google.android.gms.common.internal.r, com.google.gson.internal.k, InterfaceC0872j, InterfaceC0781a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8339a;

    public /* synthetic */ C0355g(int i9) {
        this.f8339a = i9;
    }

    public static String e(AbstractActivityC0918A abstractActivityC0918A, Uri uri) {
        try {
            String extensionFromMimeType = uri.getScheme().equals("content") ? MimeTypeMap.getSingleton().getExtensionFromMimeType(abstractActivityC0918A.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            if (extensionFromMimeType == null || extensionFromMimeType.isEmpty()) {
                return null;
            }
            return "." + o(extensionFromMimeType);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0061, code lost:
    
        r14.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006b A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:5:0x000d, B:54:0x004f, B:11:0x0065, B:13:0x006b, B:16:0x0084, B:17:0x00a7, B:26:0x00d3, B:40:0x00e5, B:39:0x00e2, B:42:0x008b, B:45:0x009d, B:46:0x0099, B:9:0x0061, B:65:0x005e, B:64:0x005b, B:34:0x00dc, B:48:0x0039, B:50:0x003f, B:53:0x0047, B:59:0x0055, B:20:0x00bf, B:21:0x00c1, B:23:0x00c8, B:25:0x00cc), top: B:4:0x000d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8 A[Catch: all -> 0x00da, LOOP:0: B:21:0x00c1->B:23:0x00c8, LOOP_END, TryCatch #4 {all -> 0x00da, blocks: (B:20:0x00bf, B:21:0x00c1, B:23:0x00c8, B:25:0x00cc), top: B:19:0x00bf, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String f(AbstractActivityC0918A abstractActivityC0918A, Uri uri) {
        String o8;
        FileOutputStream fileOutputStream;
        byte[] bArr;
        int read;
        try {
            InputStream openInputStream = abstractActivityC0918A.getContentResolver().openInputStream(uri);
            try {
                File file = new File(abstractActivityC0918A.getCacheDir(), UUID.randomUUID().toString());
                file.mkdir();
                file.deleteOnExit();
                Cursor query = abstractActivityC0918A.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                try {
                    if (query != null) {
                        try {
                            if (query.moveToFirst() && query.getColumnCount() >= 1) {
                                o8 = o(query.getString(0));
                                query.close();
                                String e9 = e(abstractActivityC0918A, uri);
                                if (o8 != null) {
                                    Log.w("FileUtils", "Cannot get file name for " + uri);
                                    if (e9 == null) {
                                        e9 = ".jpg";
                                    }
                                    o8 = "image_picker".concat(e9);
                                } else if (e9 != null) {
                                    StringBuilder sb = new StringBuilder();
                                    int lastIndexOf = o8.lastIndexOf(46);
                                    if (lastIndexOf >= 0) {
                                        o8 = o8.substring(0, lastIndexOf);
                                    }
                                    sb.append(o8);
                                    sb.append(e9);
                                    o8 = sb.toString();
                                }
                                File n2 = n(new File(file, o8).getPath(), file.getCanonicalPath());
                                fileOutputStream = new FileOutputStream(n2);
                                bArr = new byte[4096];
                                while (true) {
                                    read = openInputStream.read(bArr);
                                    if (read != -1) {
                                        fileOutputStream.flush();
                                        String path = n2.getPath();
                                        fileOutputStream.close();
                                        openInputStream.close();
                                        return path;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                            }
                        } finally {
                        }
                    }
                    bArr = new byte[4096];
                    while (true) {
                        read = openInputStream.read(bArr);
                        if (read != -1) {
                        }
                        fileOutputStream.write(bArr, 0, read);
                    }
                } finally {
                }
                o8 = null;
                String e92 = e(abstractActivityC0918A, uri);
                if (o8 != null) {
                }
                File n22 = n(new File(file, o8).getPath(), file.getCanonicalPath());
                fileOutputStream = new FileOutputStream(n22);
            } finally {
            }
        } catch (IOException | IllegalArgumentException | SecurityException unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0045, code lost:
    
        if (java.lang.Character.isHighSurrogate(r5) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0082, code lost:
    
        if (java.lang.Character.isLowSurrogate(r5) != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0075, code lost:
    
        if (r11 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00a2, code lost:
    
        if (r10 != (-1)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean l(C0796b c0796b, Editable editable, int i9, int i10, boolean z8) {
        int min;
        if (editable != null && i9 >= 0 && i10 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z8) {
                    int max = Math.max(i9, 0);
                    int length = editable.length();
                    if (selectionStart >= 0 && length >= selectionStart && max >= 0) {
                        loop0: while (true) {
                            boolean z9 = false;
                            while (true) {
                                if (max == 0) {
                                    break loop0;
                                }
                                selectionStart--;
                                if (selectionStart >= 0) {
                                    char charAt = editable.charAt(selectionStart);
                                    if (z9) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt)) {
                                        max--;
                                    } else {
                                        if (Character.isHighSurrogate(charAt)) {
                                            break loop0;
                                        }
                                        z9 = true;
                                    }
                                } else if (!z9) {
                                    selectionStart = 0;
                                }
                            }
                            max--;
                        }
                    }
                    selectionStart = -1;
                    int max2 = Math.max(i10, 0);
                    min = editable.length();
                    if (selectionEnd >= 0 && min >= selectionEnd && max2 >= 0) {
                        loop2: while (true) {
                            boolean z10 = false;
                            while (true) {
                                if (max2 == 0) {
                                    min = selectionEnd;
                                    break loop2;
                                }
                                if (selectionEnd < min) {
                                    char charAt2 = editable.charAt(selectionEnd);
                                    if (z10) {
                                        break;
                                    }
                                    if (!Character.isSurrogate(charAt2)) {
                                        max2--;
                                        selectionEnd++;
                                    } else {
                                        if (Character.isLowSurrogate(charAt2)) {
                                            break loop2;
                                        }
                                        selectionEnd++;
                                        z10 = true;
                                    }
                                }
                            }
                            max2--;
                            selectionEnd++;
                        }
                    }
                    min = -1;
                    if (selectionStart != -1) {
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i9, 0);
                    min = Math.min(selectionEnd + i10, editable.length());
                }
                g0.v[] vVarArr = (g0.v[]) editable.getSpans(selectionStart, min, g0.v.class);
                if (vVarArr != null && vVarArr.length > 0) {
                    for (g0.v vVar : vVarArr) {
                        int spanStart = editable.getSpanStart(vVar);
                        int spanEnd = editable.getSpanEnd(vVar);
                        selectionStart = Math.min(spanStart, selectionStart);
                        min = Math.max(spanEnd, min);
                    }
                    int max3 = Math.max(selectionStart, 0);
                    int min2 = Math.min(min, editable.length());
                    c0796b.beginBatchEdit();
                    editable.delete(max3, min2);
                    c0796b.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    public static File n(String str, String str2) {
        File file = new File(str);
        if (file.getCanonicalPath().startsWith(str2)) {
            return file;
        }
        throw new IllegalArgumentException("Trying to open path outside of the expected directory. File: " + file.getCanonicalPath() + " was expected to be within directory: " + str2 + ".");
    }

    public static String o(String str) {
        if (str == null) {
            return null;
        }
        String[] strArr = {"..", "/"};
        String str2 = str.split("/")[r4.length - 1];
        for (int i9 = 0; i9 < 2; i9++) {
            str2 = str2.replace(strArr[i9], "_");
        }
        return str2;
    }

    public static void p(Z6.f fVar, final C0355g c0355g) {
        Object obj = null;
        J5.B b9 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpSecretHostApi.generateQrCodeUrl", (Object) new Z6.w(), obj, 16);
        if (c0355g != null) {
            final int i9 = 0;
            b9.F(new Z6.b(c0355g) { // from class: e7.y

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0355g f11830b;

                {
                    this.f11830b = c0355g;
                }

                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    switch (i9) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            String str2 = (String) arrayList2.get(1);
                            String str3 = (String) arrayList2.get(2);
                            this.f11830b.getClass();
                            Y4.E e9 = (Y4.E) C0701m.f11805a.get(str);
                            if (str2 != null && str3 != null) {
                                arrayList.add(0, e9.a(str2, str3));
                                c3.h(arrayList);
                                break;
                            } else {
                                FirebaseAuth firebaseAuth = e9.f7906g;
                                AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
                                com.google.android.gms.common.internal.D.h(abstractC0315o, "Current user cannot be null, since user is required to be logged in to enroll for TOTP MFA.");
                                String str4 = ((C0329g) abstractC0315o).f7966b.f7957f;
                                com.google.android.gms.common.internal.D.e(str4, "Email cannot be empty, since verified email is required to use MFA.");
                                Q4.i iVar = firebaseAuth.f10922a;
                                iVar.b();
                                arrayList.add(0, e9.a(str4, iVar.f5449b));
                                c3.h(arrayList);
                                break;
                            }
                        default:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            String str5 = (String) arrayList4.get(0);
                            String str6 = (String) arrayList4.get(1);
                            this.f11830b.getClass();
                            Y4.E e10 = (Y4.E) C0701m.f11805a.get(str5);
                            e10.getClass();
                            com.google.android.gms.common.internal.D.e(str6, "qrCodeUrl cannot be empty.");
                            try {
                                Q4.i iVar2 = e10.f7906g.f10922a;
                                iVar2.b();
                                iVar2.f5448a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str6)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Q4.i iVar3 = e10.f7906g.f10922a;
                                iVar3.b();
                                iVar3.f5448a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=otpauth&c=apps")).addFlags(268435456));
                            }
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            break;
                    }
                }
            });
        } else {
            b9.F(null);
        }
        J5.B b10 = new J5.B((Object) fVar, "dev.flutter.pigeon.firebase_auth_platform_interface.MultiFactorTotpSecretHostApi.openInOtpApp", (Object) new Z6.w(), obj, 16);
        if (c0355g == null) {
            b10.F(null);
        } else {
            final int i10 = 1;
            b10.F(new Z6.b(c0355g) { // from class: e7.y

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ C0355g f11830b;

                {
                    this.f11830b = c0355g;
                }

                @Override // Z6.b
                public final void t(Object obj2, R2.C c3) {
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            String str2 = (String) arrayList2.get(1);
                            String str3 = (String) arrayList2.get(2);
                            this.f11830b.getClass();
                            Y4.E e9 = (Y4.E) C0701m.f11805a.get(str);
                            if (str2 != null && str3 != null) {
                                arrayList.add(0, e9.a(str2, str3));
                                c3.h(arrayList);
                                break;
                            } else {
                                FirebaseAuth firebaseAuth = e9.f7906g;
                                AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
                                com.google.android.gms.common.internal.D.h(abstractC0315o, "Current user cannot be null, since user is required to be logged in to enroll for TOTP MFA.");
                                String str4 = ((C0329g) abstractC0315o).f7966b.f7957f;
                                com.google.android.gms.common.internal.D.e(str4, "Email cannot be empty, since verified email is required to use MFA.");
                                Q4.i iVar = firebaseAuth.f10922a;
                                iVar.b();
                                arrayList.add(0, e9.a(str4, iVar.f5449b));
                                c3.h(arrayList);
                                break;
                            }
                        default:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            String str5 = (String) arrayList4.get(0);
                            String str6 = (String) arrayList4.get(1);
                            this.f11830b.getClass();
                            Y4.E e10 = (Y4.E) C0701m.f11805a.get(str5);
                            e10.getClass();
                            com.google.android.gms.common.internal.D.e(str6, "qrCodeUrl cannot be empty.");
                            try {
                                Q4.i iVar2 = e10.f7906g.f10922a;
                                iVar2.b();
                                iVar2.f5448a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str6)).addFlags(268435456));
                            } catch (ActivityNotFoundException unused) {
                                Q4.i iVar3 = e10.f7906g.f10922a;
                                iVar3.b();
                                iVar3.f5448a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=otpauth&c=apps")).addFlags(268435456));
                            }
                            arrayList3.add(0, null);
                            c3.h(arrayList3);
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:350:0x078d, code lost:
    
        if (r7 != false) goto L394;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0617 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0184 A[LOOP:1: B:63:0x0156->B:70:0x0184, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0358 A[LOOP:3: B:95:0x0356->B:96:0x0358, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0364  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Z5.b b(String str, V5.a aVar, EnumMap enumMap) {
        int i9;
        boolean equals;
        EnumC1170d enumC1170d;
        byte[] bytes;
        int i10;
        int length;
        int i11;
        EnumC1170d enumC1170d2;
        Z5.a aVar2;
        V5.d dVar;
        int i12;
        int ordinal;
        int i13;
        V5.d dVar2;
        C1172f c1172f;
        int i14;
        int i15;
        int g2;
        int i16;
        int i17;
        int i18;
        byte[][] bArr;
        int i19;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        char c3;
        int i20;
        int i21;
        int i22;
        Z5.c cVar;
        int i23;
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        V5.d dVar3 = V5.d.f7068a;
        if (enumMap.containsKey(dVar3)) {
            String obj = enumMap.get(dVar3).toString();
            if (obj == null) {
                throw new NullPointerException("Name is null");
            }
            if (!obj.equals("L")) {
                if (obj.equals("M")) {
                    i9 = 2;
                } else if (obj.equals("Q")) {
                    i9 = 3;
                } else {
                    if (!obj.equals("H")) {
                        throw new IllegalArgumentException("No enum constant com.google.zxing.qrcode.decoder.ErrorCorrectionLevel.".concat(obj));
                    }
                    i9 = 4;
                }
                V5.d dVar4 = V5.d.f7070c;
                int parseInt = !enumMap.containsKey(dVar4) ? Integer.parseInt(enumMap.get(dVar4).toString()) : 4;
                V5.d dVar5 = V5.d.f7069b;
                boolean containsKey = enumMap.containsKey(dVar5);
                String obj2 = !containsKey ? enumMap.get(dVar5).toString() : "ISO-8859-1";
                equals = "Shift_JIS".equals(obj2);
                enumC1170d = EnumC1170d.BYTE;
                int[] iArr = AbstractC1242b.f16040a;
                if (equals) {
                    try {
                        bytes = str.getBytes("Shift_JIS");
                        i10 = 0;
                        length = bytes.length;
                    } catch (UnsupportedEncodingException unused) {
                    }
                    if (length % 2 == 0) {
                        for (0; i11 < length; i11 + 2) {
                            int i24 = bytes[i11] & ForkServer.ERROR;
                            i11 = ((i24 >= 129 && i24 <= 159) || (i24 >= 224 && i24 <= 235)) ? i11 + 2 : 0;
                        }
                        enumC1170d2 = EnumC1170d.KANJI;
                        aVar2 = new Z5.a();
                        int i25 = 8;
                        if (enumC1170d2 == enumC1170d && containsKey && (cVar = (Z5.c) Z5.c.f8182d.get(obj2)) != null) {
                            aVar2.b(7, 4);
                            aVar2.b(cVar.f8184a[i10], 8);
                        }
                        dVar = V5.d.f7072e;
                        if (enumMap.containsKey(dVar) || !Boolean.valueOf(enumMap.get(dVar).toString()).booleanValue()) {
                            i12 = 4;
                        } else {
                            i12 = 4;
                            aVar2.b(5, 4);
                        }
                        aVar2.b(enumC1170d2.f15627b, i12);
                        Z5.a aVar3 = new Z5.a();
                        ordinal = enumC1170d2.ordinal();
                        int i26 = 10;
                        if (ordinal == 1) {
                            if (ordinal == 2) {
                                int length2 = str.length();
                                int i27 = i10;
                                while (i27 < length2) {
                                    char charAt = str.charAt(i27);
                                    int i28 = charAt < '`' ? iArr[charAt] : -1;
                                    if (i28 == -1) {
                                        throw new V5.p();
                                    }
                                    int i29 = i25;
                                    int i30 = i27 + 1;
                                    if (i30 < length2) {
                                        char charAt2 = str.charAt(i30);
                                        int i31 = charAt2 < '`' ? iArr[charAt2] : -1;
                                        if (i31 == -1) {
                                            throw new V5.p();
                                        }
                                        aVar3.b((i28 * 45) + i31, 11);
                                        i27 += 2;
                                    } else {
                                        aVar3.b(i28, 6);
                                        i27 = i30;
                                    }
                                    i25 = i29;
                                }
                            } else if (ordinal == 4) {
                                try {
                                    byte[] bytes2 = str.getBytes(obj2);
                                    int length3 = bytes2.length;
                                    for (int i32 = i10; i32 < length3; i32++) {
                                        aVar3.b(bytes2[i32], 8);
                                    }
                                } catch (UnsupportedEncodingException e9) {
                                    throw new V5.p(e9);
                                }
                            } else {
                                if (ordinal != 6) {
                                    throw new V5.p("Invalid mode: ".concat(String.valueOf(enumC1170d2)));
                                }
                                try {
                                    byte[] bytes3 = str.getBytes("Shift_JIS");
                                    int length4 = bytes3.length;
                                    for (int i33 = i10; i33 < length4; i33 += 2) {
                                        int i34 = ((bytes3[i33] & ForkServer.ERROR) << 8) | (bytes3[i33 + 1] & ForkServer.ERROR);
                                        int i35 = 33088;
                                        if (i34 < 33088 || i34 > 40956) {
                                            if (i34 < 57408 || i34 > 60351) {
                                                i21 = -1;
                                                i22 = -1;
                                                if (i22 != i21) {
                                                    throw new V5.p("Invalid byte sequence");
                                                }
                                                aVar3.b(((i22 >> 8) * 192) + (i22 & 255), 13);
                                            } else {
                                                i35 = 49472;
                                            }
                                        }
                                        i22 = i34 - i35;
                                        i21 = -1;
                                        if (i22 != i21) {
                                        }
                                    }
                                } catch (UnsupportedEncodingException e10) {
                                    throw new V5.p(e10);
                                }
                            }
                            i13 = i25;
                        } else {
                            i13 = 8;
                            int length5 = str.length();
                            int i36 = i10;
                            while (i36 < length5) {
                                int charAt3 = str.charAt(i36) - '0';
                                int i37 = i36 + 2;
                                if (i37 < length5) {
                                    aVar3.b(((str.charAt(i36 + 1) - '0') * 10) + (charAt3 * 100) + (str.charAt(i37) - '0'), i26);
                                    i36 += 3;
                                } else {
                                    i36++;
                                    if (i36 < length5) {
                                        aVar3.b((charAt3 * 10) + (str.charAt(i36) - '0'), 7);
                                        i36 = i37;
                                    } else {
                                        aVar3.b(charAt3, 4);
                                    }
                                }
                                i26 = 10;
                            }
                        }
                        dVar2 = V5.d.f7071d;
                        if (enumMap.containsKey(dVar2)) {
                            int a2 = enumC1170d2.a(C1172f.c(1)) + aVar2.f8176b + aVar3.f8176b;
                            int i38 = 1;
                            while (i38 <= 40) {
                                C1172f c9 = C1172f.c(i38);
                                int i39 = c9.f15633d;
                                L0.w wVar = c9.f15632c[B.j.d(i9)];
                                D0.j[] jVarArr = (D0.j[]) wVar.f4274b;
                                int length6 = jVarArr.length;
                                int i40 = i10;
                                int i41 = i40;
                                while (i40 < length6) {
                                    i41 += jVarArr[i40].f1282b;
                                    i40++;
                                }
                                if (i39 - (i41 * wVar.f4273a) >= (a2 + 7) / 8) {
                                    int a4 = enumC1170d2.a(c9) + aVar2.f8176b + aVar3.f8176b;
                                    int i42 = 1;
                                    while (i42 <= 40) {
                                        C1172f c10 = C1172f.c(i42);
                                        int i43 = c10.f15633d;
                                        L0.w wVar2 = c10.f15632c[B.j.d(i9)];
                                        D0.j[] jVarArr2 = (D0.j[]) wVar2.f4274b;
                                        int length7 = jVarArr2.length;
                                        int i44 = i10;
                                        int i45 = i44;
                                        while (i44 < length7) {
                                            i45 += jVarArr2[i44].f1282b;
                                            i44++;
                                        }
                                        if (i43 - (i45 * wVar2.f4273a) >= (a4 + 7) / 8) {
                                            c1172f = c10;
                                        } else {
                                            i42++;
                                            i10 = 0;
                                            i13 = 8;
                                        }
                                    }
                                    throw new V5.p("Data too big");
                                }
                                i38++;
                                i10 = 0;
                                i13 = 8;
                            }
                            throw new V5.p("Data too big");
                        }
                        c1172f = C1172f.c(Integer.parseInt(enumMap.get(dVar2).toString()));
                        int a6 = enumC1170d2.a(c1172f) + aVar2.f8176b + aVar3.f8176b;
                        L0.w wVar3 = c1172f.f15632c[B.j.d(i9)];
                        D0.j[] jVarArr3 = (D0.j[]) wVar3.f4274b;
                        int length8 = jVarArr3.length;
                        int i46 = i10;
                        int i47 = i46;
                        while (i46 < length8) {
                            i47 += jVarArr3[i46].f1282b;
                            i46++;
                        }
                        if ((c1172f.f15633d - (i47 * wVar3.f4273a) >= (a6 + 7) / 8 ? 1 : i10) == 0) {
                            throw new V5.p("Data too big for requested version");
                        }
                        Z5.a aVar4 = new Z5.a();
                        i14 = aVar2.f8176b;
                        aVar4.c(i14);
                        for (i15 = i10; i15 < i14; i15++) {
                            aVar4.a(aVar2.d(i15));
                        }
                        g2 = enumC1170d2 != enumC1170d ? aVar3.g() : str.length();
                        int a9 = enumC1170d2.a(c1172f);
                        i16 = 1 << a9;
                        if (g2 < i16) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(g2);
                            sb.append(" is bigger than ");
                            sb.append(i16 - 1);
                            throw new V5.p(sb.toString());
                        }
                        aVar4.b(g2, a9);
                        int i48 = aVar3.f8176b;
                        aVar4.c(aVar4.f8176b + i48);
                        for (int i49 = i10; i49 < i48; i49++) {
                            aVar4.a(aVar3.d(i49));
                        }
                        L0.w wVar4 = c1172f.f15632c[B.j.d(i9)];
                        D0.j[] jVarArr4 = (D0.j[]) wVar4.f4274b;
                        int length9 = jVarArr4.length;
                        int i50 = i10;
                        int i51 = i50;
                        while (i50 < length9) {
                            i51 += jVarArr4[i50].f1282b;
                            i50++;
                        }
                        int i52 = i51 * wVar4.f4273a;
                        int i53 = c1172f.f15633d;
                        int i54 = i53 - i52;
                        int i55 = i54 << 3;
                        if (aVar4.f8176b > i55) {
                            throw new V5.p("data bits cannot fit in the QR Code" + aVar4.f8176b + " > " + i55);
                        }
                        int i56 = i10;
                        while (i56 < 4 && aVar4.f8176b < i55) {
                            aVar4.a(i10);
                            i56++;
                            i10 = 0;
                        }
                        int i57 = aVar4.f8176b & 7;
                        if (i57 > 0) {
                            for (int i58 = i13; i57 < i58; i58 = 8) {
                                aVar4.a(false);
                                i57++;
                            }
                        }
                        int g9 = i54 - aVar4.g();
                        for (int i59 = 0; i59 < g9; i59++) {
                            aVar4.b((i59 & 1) == 0 ? 236 : 17, 8);
                        }
                        if (aVar4.f8176b != i55) {
                            throw new V5.p("Bits size does not equal capacity");
                        }
                        int i60 = 0;
                        for (D0.j jVar : (D0.j[]) wVar4.f4274b) {
                            i60 += jVar.f1282b;
                        }
                        if (aVar4.g() != i54) {
                            throw new V5.p("Number of bits and data bytes does not match");
                        }
                        ArrayList arrayList = new ArrayList(i60);
                        int i61 = 0;
                        int i62 = 0;
                        int i63 = 0;
                        int i64 = 0;
                        Z5.a aVar5 = aVar4;
                        while (i61 < i60) {
                            int[] iArr2 = new int[1];
                            int[] iArr3 = new int[1];
                            if (i61 >= i60) {
                                throw new V5.p("Block ID too large");
                            }
                            int i65 = i53 % i60;
                            int i66 = i60 - i65;
                            int i67 = i53 / i60;
                            int i68 = i54 / i60;
                            int i69 = i68 + 1;
                            int i70 = parseInt;
                            int i71 = i67 - i68;
                            int i72 = (i67 + 1) - i69;
                            if (i71 != i72) {
                                throw new V5.p("EC bytes mismatch");
                            }
                            if (i60 != i66 + i65) {
                                throw new V5.p("RS blocks mismatch");
                            }
                            if (i53 != ((i69 + i72) * i65) + ((i68 + i71) * i66)) {
                                throw new V5.p("Total bytes mismatch");
                            }
                            if (i61 < i66) {
                                c3 = 0;
                                iArr2[0] = i68;
                                iArr3[0] = i71;
                            } else {
                                c3 = 0;
                                iArr2[0] = i69;
                                iArr3[0] = i72;
                            }
                            int i73 = iArr2[c3];
                            byte[] bArr2 = new byte[i73];
                            int i74 = i62 << 3;
                            int i75 = 0;
                            while (i75 < i73) {
                                int i76 = i61;
                                int i77 = i60;
                                int i78 = i75;
                                int i79 = i74;
                                int i80 = 0;
                                for (int i81 = 0; i81 < 8; i81++) {
                                    if (aVar5.d(i79)) {
                                        i80 |= 1 << (7 - i81);
                                    }
                                    i79++;
                                }
                                bArr2[i78] = (byte) i80;
                                i75 = i78 + 1;
                                i74 = i79;
                                i61 = i76;
                                i60 = i77;
                            }
                            int i82 = i61;
                            int i83 = i60;
                            int i84 = iArr3[0];
                            int[] iArr4 = new int[i73 + i84];
                            for (int i85 = 0; i85 < i73; i85++) {
                                iArr4[i85] = bArr2[i85] & ForkServer.ERROR;
                            }
                            b5.m mVar = new b5.m(C0446a.l);
                            if (i84 == 0) {
                                throw new IllegalArgumentException("No error correction bytes");
                            }
                            int length10 = iArr4.length - i84;
                            if (length10 <= 0) {
                                throw new IllegalArgumentException("No data bytes provided");
                            }
                            ArrayList arrayList2 = (ArrayList) mVar.f9452c;
                            Z5.a aVar6 = aVar5;
                            int size = arrayList2.size();
                            int i86 = i9;
                            C0446a c0446a = (C0446a) mVar.f9451b;
                            if (i84 >= size) {
                                C0447b c0447b = (C0447b) arrayList2.get(arrayList2.size() - 1);
                                int size2 = arrayList2.size();
                                while (size2 <= i84) {
                                    int i87 = size2;
                                    c0447b = c0447b.g(new C0447b(c0446a, new int[]{1, c0446a.f9464a[(i87 - 1) + c0446a.f9470g]}));
                                    arrayList2.add(c0447b);
                                    size2 = i87 + 1;
                                    i53 = i53;
                                    c1172f = c1172f;
                                }
                            }
                            C1172f c1172f2 = c1172f;
                            int i88 = i53;
                            C0447b c0447b2 = (C0447b) arrayList2.get(i84);
                            int[] iArr5 = new int[length10];
                            int i89 = 0;
                            System.arraycopy(iArr4, 0, iArr5, 0, length10);
                            if (length10 == 0) {
                                throw new IllegalArgumentException();
                            }
                            if (length10 > 1 && iArr5[0] == 0) {
                                int i90 = 1;
                                while (i90 < length10 && iArr5[i90] == 0) {
                                    i90++;
                                }
                                if (i90 == length10) {
                                    iArr5 = new int[]{0};
                                } else {
                                    int i91 = length10 - i90;
                                    i20 = length10;
                                    int[] iArr6 = new int[i91];
                                    System.arraycopy(iArr5, i90, iArr6, 0, i91);
                                    iArr5 = iArr6;
                                    if (i84 >= 0) {
                                        throw new IllegalArgumentException();
                                    }
                                    int length11 = iArr5.length;
                                    int[] iArr7 = new int[length11 + i84];
                                    int i92 = 0;
                                    while (i92 < length11) {
                                        iArr7[i92] = c0446a.c(iArr5[i92], 1);
                                        i92++;
                                        i89 = i89;
                                        iArr5 = iArr5;
                                    }
                                    int i93 = i89;
                                    C0447b c0447b3 = new C0447b(c0446a, iArr7);
                                    if (!c0446a.equals(c0447b2.f9471a)) {
                                        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
                                    }
                                    if (c0447b2.e()) {
                                        throw new IllegalArgumentException("Divide by 0");
                                    }
                                    int b9 = c0446a.b(c0447b2.c(c0447b2.d()));
                                    C0447b c0447b4 = c0446a.f9466c;
                                    while (c0447b3.d() >= c0447b2.d() && !c0447b3.e()) {
                                        int d4 = c0447b3.d() - c0447b2.d();
                                        int c11 = c0446a.c(c0447b3.c(c0447b3.d()), b9);
                                        int i94 = b9;
                                        C0447b h9 = c0447b2.h(d4, c11);
                                        c0447b4 = c0447b4.a(c0446a.a(d4, c11));
                                        c0447b3 = c0447b3.a(h9);
                                        b9 = i94;
                                    }
                                    int[] iArr8 = new C0447b[]{c0447b4, c0447b3}[1].f9472b;
                                    int length12 = i84 - iArr8.length;
                                    for (int i95 = i93; i95 < length12; i95++) {
                                        iArr4[i20 + i95] = i93;
                                    }
                                    System.arraycopy(iArr8, i93, iArr4, i20 + length12, iArr8.length);
                                    byte[] bArr3 = new byte[i84];
                                    for (int i96 = 0; i96 < i84; i96++) {
                                        bArr3[i96] = (byte) iArr4[i73 + i96];
                                    }
                                    arrayList.add(new C1241a(bArr2, bArr3));
                                    i63 = Math.max(i63, i73);
                                    i64 = Math.max(i64, i84);
                                    i62 += iArr2[0];
                                    i61 = i82 + 1;
                                    i60 = i83;
                                    aVar5 = aVar6;
                                    i9 = i86;
                                    parseInt = i70;
                                    i53 = i88;
                                    c1172f = c1172f2;
                                }
                            }
                            i20 = length10;
                            if (i84 >= 0) {
                            }
                        }
                        C1172f c1172f3 = c1172f;
                        int i97 = i9;
                        int i98 = parseInt;
                        int i99 = i53;
                        if (i54 != i62) {
                            throw new V5.p("Data bytes does not match offset");
                        }
                        Z5.a aVar7 = new Z5.a();
                        for (int i100 = 0; i100 < i63; i100++) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                byte[] bArr4 = ((C1241a) it.next()).f16038a;
                                if (i100 < bArr4.length) {
                                    aVar7.b(bArr4[i100], 8);
                                }
                            }
                        }
                        for (int i101 = 0; i101 < i64; i101++) {
                            Iterator it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                byte[] bArr5 = ((C1241a) it2.next()).f16039b;
                                if (i101 < bArr5.length) {
                                    aVar7.b(bArr5[i101], 8);
                                }
                            }
                        }
                        if (i99 != aVar7.g()) {
                            StringBuilder k2 = U4.e.k("Interleaving error: ", i99, " and ");
                            k2.append(aVar7.g());
                            k2.append(" differ.");
                            throw new V5.p(k2.toString());
                        }
                        int i102 = (c1172f3.f15630a * 4) + 17;
                        E.g gVar = new E.g(i102, i102);
                        int i103 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
                        int i104 = 0;
                        int i105 = -1;
                        while (true) {
                            i17 = gVar.f1682b;
                            i18 = gVar.f1683c;
                            if (i104 >= 8) {
                                break;
                            }
                            int i106 = i97;
                            AbstractC1242b.b(aVar7, i106, c1172f3, i104, gVar);
                            int a10 = AbstractC1242b.a(gVar, false) + AbstractC1242b.a(gVar, true);
                            int i107 = 0;
                            int i108 = 0;
                            while (true) {
                                int i109 = i18 - 1;
                                bArr = (byte[][]) gVar.f1684d;
                                if (i107 >= i109) {
                                    break;
                                }
                                byte[] bArr6 = bArr[i107];
                                int i110 = i108;
                                int i111 = 0;
                                while (i111 < i17 - 1) {
                                    byte b10 = bArr6[i111];
                                    int i112 = i111 + 1;
                                    int i113 = i107;
                                    if (b10 == bArr6[i112]) {
                                        byte[] bArr7 = bArr[i113 + 1];
                                        if (b10 == bArr7[i111] && b10 == bArr7[i112]) {
                                            i110++;
                                        }
                                    }
                                    i111 = i112;
                                    i107 = i113;
                                }
                                i107++;
                                i108 = i110;
                            }
                            int i114 = (i108 * 3) + a10;
                            int i115 = 0;
                            int i116 = 0;
                            while (i115 < i18) {
                                int i117 = i116;
                                int i118 = 0;
                                while (i118 < i17) {
                                    byte[] bArr8 = bArr[i115];
                                    int i119 = i118 + 6;
                                    int i120 = i114;
                                    if (i119 < i17) {
                                        i19 = i104;
                                        byte b11 = 1;
                                        if (bArr8[i118] == 1 && bArr8[i118 + 1] == 0 && bArr8[i118 + 2] == 1 && bArr8[i118 + 3] == 1 && bArr8[i118 + 4] == 1 && bArr8[i118 + 5] == 0 && bArr8[i119] == 1) {
                                            int max = Math.max(i118 - 4, 0);
                                            int min = Math.min(i118, bArr8.length);
                                            while (true) {
                                                if (max >= min) {
                                                    z10 = true;
                                                    break;
                                                }
                                                int i121 = max;
                                                if (bArr8[i121] == b11) {
                                                    z10 = false;
                                                    break;
                                                }
                                                max = i121 + 1;
                                                b11 = 1;
                                            }
                                            if (!z10) {
                                                int max2 = Math.max(i118 + 7, 0);
                                                int min2 = Math.min(i118 + 11, bArr8.length);
                                                while (true) {
                                                    if (max2 >= min2) {
                                                        z11 = true;
                                                        break;
                                                    }
                                                    int i122 = max2;
                                                    if (bArr8[max2] == 1) {
                                                        z11 = false;
                                                        break;
                                                    }
                                                    max2 = i122 + 1;
                                                }
                                            }
                                            i117++;
                                        }
                                    } else {
                                        i19 = i104;
                                    }
                                    int i123 = i115 + 6;
                                    if (i123 < i18) {
                                        byte b12 = 1;
                                        if (bArr[i115][i118] == 1 && bArr[i115 + 1][i118] == 0 && bArr[i115 + 2][i118] == 1 && bArr[i115 + 3][i118] == 1 && bArr[i115 + 4][i118] == 1 && bArr[i115 + 5][i118] == 0 && bArr[i123][i118] == 1) {
                                            int max3 = Math.max(i115 - 4, 0);
                                            int min3 = Math.min(i115, bArr.length);
                                            while (true) {
                                                if (max3 >= min3) {
                                                    z8 = true;
                                                    break;
                                                }
                                                if (bArr[max3][i118] == b12) {
                                                    z8 = false;
                                                    break;
                                                }
                                                max3++;
                                                b12 = 1;
                                            }
                                            if (!z8) {
                                                int max4 = Math.max(i115 + 7, 0);
                                                int min4 = Math.min(i115 + 11, bArr.length);
                                                while (true) {
                                                    if (max4 >= min4) {
                                                        z9 = true;
                                                        break;
                                                    }
                                                    if (bArr[max4][i118] == 1) {
                                                        z9 = false;
                                                        break;
                                                    }
                                                    max4++;
                                                }
                                                if (!z9) {
                                                }
                                            }
                                            i117++;
                                        }
                                    }
                                    i118++;
                                    i114 = i120;
                                    i104 = i19;
                                }
                                i115++;
                                i116 = i117;
                            }
                            int i124 = i104;
                            int i125 = (i116 * 40) + i114;
                            int i126 = 0;
                            for (int i127 = 0; i127 < i18; i127++) {
                                byte[] bArr9 = bArr[i127];
                                for (int i128 = 0; i128 < i17; i128++) {
                                    if (bArr9[i128] == 1) {
                                        i126++;
                                    }
                                }
                            }
                            int i129 = i18 * i17;
                            int abs = (((Math.abs((i126 << 1) - i129) * 10) / i129) * 10) + i125;
                            if (abs < i103) {
                                i103 = abs;
                                i105 = i124;
                            }
                            i104 = i124 + 1;
                            i97 = i106;
                        }
                        AbstractC1242b.b(aVar7, i97, c1172f3, i105, gVar);
                        int i130 = i98 << 1;
                        int i131 = i17 + i130;
                        int i132 = i130 + i18;
                        int max5 = Math.max(200, i131);
                        int max6 = Math.max(200, i132);
                        int min5 = Math.min(max5 / i131, max6 / i132);
                        int i133 = (max5 - (i17 * min5)) / 2;
                        int i134 = (max6 - (i18 * min5)) / 2;
                        Z5.b bVar = new Z5.b(max5, max6);
                        int i135 = 0;
                        while (i135 < i18) {
                            int i136 = i133;
                            int i137 = 0;
                            while (i137 < i17) {
                                if (gVar.e(i137, i135) == 1) {
                                    bVar.g(i136, i134, min5, min5);
                                }
                                i137++;
                                i136 += min5;
                            }
                            i135++;
                            i134 += min5;
                        }
                        return bVar;
                    }
                    i23 = i10;
                    int i138 = i23;
                    int i139 = i138;
                    while (true) {
                        if (i23 < str.length()) {
                            char charAt4 = str.charAt(i23);
                            if (charAt4 < '0' || charAt4 > '9') {
                                if ((charAt4 < '`' ? iArr[charAt4] : -1) == -1) {
                                    break;
                                }
                                i138 = 1;
                            } else {
                                i139 = 1;
                            }
                            i23++;
                        } else if (i138 != 0) {
                            enumC1170d2 = EnumC1170d.ALPHANUMERIC;
                        } else if (i139 != 0) {
                            enumC1170d2 = EnumC1170d.NUMERIC;
                        }
                    }
                    enumC1170d2 = enumC1170d;
                    aVar2 = new Z5.a();
                    int i252 = 8;
                    if (enumC1170d2 == enumC1170d) {
                        aVar2.b(7, 4);
                        aVar2.b(cVar.f8184a[i10], 8);
                    }
                    dVar = V5.d.f7072e;
                    if (enumMap.containsKey(dVar)) {
                    }
                    i12 = 4;
                    aVar2.b(enumC1170d2.f15627b, i12);
                    Z5.a aVar32 = new Z5.a();
                    ordinal = enumC1170d2.ordinal();
                    int i262 = 10;
                    if (ordinal == 1) {
                    }
                    dVar2 = V5.d.f7071d;
                    if (enumMap.containsKey(dVar2)) {
                    }
                    Z5.a aVar42 = new Z5.a();
                    i14 = aVar2.f8176b;
                    aVar42.c(i14);
                    while (i15 < i14) {
                    }
                    if (enumC1170d2 != enumC1170d) {
                    }
                    int a92 = enumC1170d2.a(c1172f);
                    i16 = 1 << a92;
                    if (g2 < i16) {
                    }
                }
                i10 = 0;
                i23 = i10;
                int i1382 = i23;
                int i1392 = i1382;
                while (true) {
                    if (i23 < str.length()) {
                    }
                    i23++;
                }
                enumC1170d2 = enumC1170d;
                aVar2 = new Z5.a();
                int i2522 = 8;
                if (enumC1170d2 == enumC1170d) {
                }
                dVar = V5.d.f7072e;
                if (enumMap.containsKey(dVar)) {
                }
                i12 = 4;
                aVar2.b(enumC1170d2.f15627b, i12);
                Z5.a aVar322 = new Z5.a();
                ordinal = enumC1170d2.ordinal();
                int i2622 = 10;
                if (ordinal == 1) {
                }
                dVar2 = V5.d.f7071d;
                if (enumMap.containsKey(dVar2)) {
                }
                Z5.a aVar422 = new Z5.a();
                i14 = aVar2.f8176b;
                aVar422.c(i14);
                while (i15 < i14) {
                }
                if (enumC1170d2 != enumC1170d) {
                }
                int a922 = enumC1170d2.a(c1172f);
                i16 = 1 << a922;
                if (g2 < i16) {
                }
            }
        }
        i9 = 1;
        V5.d dVar42 = V5.d.f7070c;
        if (!enumMap.containsKey(dVar42)) {
        }
        V5.d dVar52 = V5.d.f7069b;
        boolean containsKey2 = enumMap.containsKey(dVar52);
        if (!containsKey2) {
        }
        equals = "Shift_JIS".equals(obj2);
        enumC1170d = EnumC1170d.BYTE;
        int[] iArr9 = AbstractC1242b.f16040a;
        if (equals) {
        }
        i10 = 0;
        i23 = i10;
        int i13822 = i23;
        int i13922 = i13822;
        while (true) {
            if (i23 < str.length()) {
            }
            i23++;
        }
        enumC1170d2 = enumC1170d;
        aVar2 = new Z5.a();
        int i25222 = 8;
        if (enumC1170d2 == enumC1170d) {
        }
        dVar = V5.d.f7072e;
        if (enumMap.containsKey(dVar)) {
        }
        i12 = 4;
        aVar2.b(enumC1170d2.f15627b, i12);
        Z5.a aVar3222 = new Z5.a();
        ordinal = enumC1170d2.ordinal();
        int i26222 = 10;
        if (ordinal == 1) {
        }
        dVar2 = V5.d.f7071d;
        if (enumMap.containsKey(dVar2)) {
        }
        Z5.a aVar4222 = new Z5.a();
        i14 = aVar2.f8176b;
        aVar4222.c(i14);
        while (i15 < i14) {
        }
        if (enumC1170d2 != enumC1170d) {
        }
        int a9222 = enumC1170d2.a(c1172f);
        i16 = 1 << a9222;
        if (g2 < i16) {
        }
    }

    public String c(List list) {
        kotlin.jvm.internal.k.f(list, "list");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(list);
        objectOutputStream.flush();
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        kotlin.jvm.internal.k.e(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    @Override // h3.InterfaceC0781a
    public long d() {
        return SystemClock.elapsedRealtime();
    }

    @Override // j5.InterfaceC0872j
    public boolean g(Object obj) {
        switch (this.f8339a) {
            case 16:
                return ((g5.H) obj).f12151e;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
            case 18:
            default:
                return true;
            case 19:
                return !((Boolean) obj).booleanValue();
            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                i5.d dVar = (i5.d) ((Map) obj).get(l5.h.f14180i);
                return dVar != null && dVar.f12568d;
            case 21:
                return !((i5.d) obj).f12569e;
        }
    }

    @Override // com.google.android.gms.common.internal.r
    public /* bridge */ /* synthetic */ Object i(com.google.android.gms.common.api.s sVar) {
        return null;
    }

    @Override // com.google.gson.internal.k
    public Object k() {
        switch (this.f8339a) {
            case 7:
                return new TreeSet();
            case 8:
                return new ArrayDeque();
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                return new ConcurrentSkipListMap();
            case 10:
                return new TreeMap();
            default:
                return new com.google.gson.internal.j(true);
        }
    }

    public boolean m(CharSequence charSequence) {
        return charSequence instanceof S.e;
    }

    @Override // a1.s
    public I w(int i9, int i10) {
        return new p();
    }

    @Override // a1.s
    public void j() {
    }

    @Override // a1.InterfaceC0357i
    public long a(long j9) {
        return j9;
    }

    @Override // a1.s
    public void h(C c3) {
    }
}
