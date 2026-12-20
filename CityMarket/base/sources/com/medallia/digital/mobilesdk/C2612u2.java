package com.medallia.digital.mobilesdk;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaExtractor;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.view.Window;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p238p0.C3144a;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2612u2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f25325e = 7;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f25326f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f25327g = 3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f25328h = "/media";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f25329i = "video/*";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f25330j = 1048576;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f25331k = 5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static C2612u2 f25332l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MediaRecorder f25333a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ProgressDialog f25335c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2632y2 f25334b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<String> f25336d = new ArrayList();

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f25337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f25338b;

        static {
            int[] iArr = new int[EnumC2597r2.values().length];
            f25338b = iArr;
            try {
                iArr[EnumC2597r2.select.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25338b[EnumC2597r2.delete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25338b[EnumC2597r2.replace.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f25338b[EnumC2597r2.permission.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f25338b[EnumC2597r2.videoTimeLimitation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[B2.values().length];
            f25337a = iArr2;
            try {
                iArr2[B2.video.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f25337a[B2.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f25337a[B2.upload.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$b */
    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2602s2 f25339a;

        public b(InterfaceC2602s2 interfaceC2602s2) {
            this.f25339a = interfaceC2602s2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f25339a.onSuccess(EnumC2597r2.ok);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$c */
    public class c implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2602s2 f25341a;

        public c(InterfaceC2602s2 interfaceC2602s2) {
            this.f25341a = interfaceC2602s2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f25341a.onSuccess(EnumC2597r2.delete);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$d */
    public class d implements DialogInterface.OnClickListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$e */
    public class e implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2602s2 f25344a;

        public e(InterfaceC2602s2 interfaceC2602s2) {
            this.f25344a = interfaceC2602s2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f25344a.onSuccess(EnumC2597r2.replace);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$f */
    public class f implements DialogInterface.OnClickListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$g */
    public class g implements DialogInterface.OnClickListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$h */
    public class h implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2602s2 f25348a;

        public h(InterfaceC2602s2 interfaceC2602s2) {
            this.f25348a = interfaceC2602s2;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f25348a.onSuccess(EnumC2597r2.ok);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$i */
    public class i extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.appcompat.app.e.a f25350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ O0 f25351b;

        public i(androidx.appcompat.app.e.a aVar, O0 o10) {
            this.f25350a = aVar;
            this.f25351b = o10;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            androidx.appcompat.app.e eVarCreate = this.f25350a.create();
            try {
                Window window = eVarCreate.getWindow();
                if (window != null) {
                    O0 o10 = this.f25351b;
                    if (o10 == null || !o10.isRtl()) {
                        window.getDecorView().setLayoutDirection(0);
                        window.getDecorView().setTextDirection(3);
                        J1.e("Dialog direction set to LTR");
                    } else {
                        window.getDecorView().setLayoutDirection(1);
                        window.getDecorView().setTextDirection(4);
                        J1.e("Dialog direction set to RTL");
                    }
                }
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
            eVarCreate.show();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$j */
    public class j extends RunnableC2573n2 {
        public j() {
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            Context contextB = S1.c().b();
            C2612u2.this.f25335c = new ProgressDialog(S1.c().d());
            C2612u2.this.f25335c.setTitle(contextB.getString(R.string.progress_dialog_title));
            C2612u2.this.f25335c.setMessage(contextB.getString(R.string.progress_dialog_body));
            C2612u2.this.f25335c.setProgressStyle(0);
            C2612u2.this.f25335c.setIndeterminate(false);
            C2612u2.this.f25335c.setCancelable(false);
            C2612u2.this.f25335c.show();
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u2$k */
    public enum k {
        denyPermission(0),
        allowAudioPermission(1),
        stopAudioRecording(2),
        finishMediaRecording(3),
        unSupportedMediaFormat(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f25360a;

        k(int i10) {
            this.f25360a = i10;
        }

        public int b() {
            return this.f25360a;
        }
    }

    public static C2612u2 b() {
        if (f25332l == null) {
            f25332l = new C2612u2();
        }
        return f25332l;
    }

    public C2622w2 a(C2632y2 c2632y2, O0 o10, boolean z10) {
        Activity activity = (Activity) S1.c().d().getBaseContext();
        this.f25334b = c2632y2;
        ArrayList arrayList = new ArrayList();
        String strD = c2632y2.d();
        if (strD != null && !strD.isEmpty()) {
            int i10 = a.f25337a[B2.a(strD).ordinal()];
            if (i10 == 1) {
                int iA = p270r0.a.a(activity, "android.permission.CAMERA");
                if (iA != 0 && !this.f25336d.isEmpty() && this.f25336d.contains("android.permission.CAMERA")) {
                    a(EnumC2597r2.permission, (InterfaceC2602s2<EnumC2597r2>) null, o10, z10);
                    return null;
                }
                if (iA != 0) {
                    arrayList.add("android.permission.CAMERA");
                } else {
                    a(activity, c2632y2.e());
                }
            } else if (i10 == 2) {
                int iA2 = p270r0.a.a(activity, "android.permission.RECORD_AUDIO");
                if (iA2 != 0 && !this.f25336d.isEmpty() && this.f25336d.contains("android.permission.RECORD_AUDIO")) {
                    a(EnumC2597r2.permission, (InterfaceC2602s2<EnumC2597r2>) null, o10, z10);
                    return null;
                }
                if (iA2 == 0) {
                    return a(strD, o10.getFormId(), o10.b(), c2632y2.c());
                }
                arrayList.add("android.permission.RECORD_AUDIO");
            } else if (i10 == 3) {
                a(activity);
            }
        }
        if (!arrayList.isEmpty()) {
            C3144a.e(activity, (String[]) arrayList.toArray(new String[0]), 7);
        }
        return null;
    }

    public C2622w2 a(String str, String str2, String str3, String str4) {
        File file = new File(L0.f(f25328h));
        String string = UUID.randomUUID().toString();
        String str5 = file + W0.f24417c + string + B2.c(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.f25333a = mediaRecorder;
        mediaRecorder.setAudioSource(1);
        this.f25333a.setOutputFormat(1);
        this.f25333a.setAudioEncoder(4);
        this.f25333a.setOutputFile(str5);
        try {
            this.f25333a.prepare();
            this.f25333a.start();
            J1.b("Start record audio was call");
            return new C2622w2(string, null, str5, str2, str3, B2.b(str), System.currentTimeMillis(), str4, 0);
        } catch (Exception e10) {
            J1.e(android.support.v4.media.session.c.i(e10, new StringBuilder("Cannot record audio media ")));
            return null;
        }
    }

    public File a(String str, String str2) {
        File file = new File(L0.d(), f25328h);
        if (!file.exists()) {
            file.mkdir();
        }
        StringBuilder sbN = android.support.v4.media.session.c.n(str);
        sbN.append(B2.c(str2));
        return new File(file, sbN.toString());
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087 A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #4 {Exception -> 0x0083, blocks: (B:25:0x007f, B:29:0x0087), top: B:48:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7 A[Catch: Exception -> 0x00a3, TRY_LEAVE, TryCatch #5 {Exception -> 0x00a3, blocks: (B:36:0x009f, B:40:0x00a7), top: B:50:0x009f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x009f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public String a(Uri uri, String str, String str2) {
        FileChannel fileChannel;
        File fileA = a(str, str2);
        FileChannel channel = null;
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return b(uri, str, str2);
            }
            FileChannel channel2 = new FileInputStream(S1.c().b().getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()).getChannel();
            try {
                channel = new FileOutputStream(fileA).getChannel();
                channel2.transferTo(0L, channel2.size(), channel);
                channel2.close();
                try {
                    channel2.close();
                    if (channel != null) {
                        channel.close();
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            } catch (Exception e11) {
                e = e11;
                FileChannel fileChannel2 = channel;
                channel = channel2;
                fileChannel = fileChannel2;
                try {
                    J1.c("Can not create the media file + " + e.getMessage());
                    if (channel != null) {
                        try {
                            channel.close();
                            if (fileChannel != null) {
                                fileChannel.close();
                            }
                        } catch (Exception e12) {
                            J1.c(e12.getMessage());
                        }
                    } else if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (channel != null) {
                        try {
                            channel.close();
                            if (fileChannel != null) {
                                fileChannel.close();
                            }
                        } catch (Exception e13) {
                            J1.c(e13.getMessage());
                            throw th;
                        }
                    } else if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                FileChannel fileChannel3 = channel;
                channel = channel2;
                fileChannel = fileChannel3;
                if (channel != null) {
                    channel.close();
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } else if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
            J1.b("File Saved to internal storage");
            return fileA.getAbsolutePath();
        } catch (Exception e14) {
            e = e14;
            fileChannel = null;
        } catch (Throwable th3) {
            th = th3;
            fileChannel = null;
        }
    }

    public void a() {
        ProgressDialog progressDialog = this.f25335c;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f25335c = null;
        }
    }

    public void a(Activity activity) {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, f25329i);
            activity.startActivityForResult(intent, 3);
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Upload Media from gallery Error + ")));
        }
    }

    public void a(Activity activity, int i10) {
        try {
            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
            intent.putExtra("android.intent.extra.durationLimit", i10);
            activity.startActivityForResult(intent, 2);
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Capture Video Error + ")));
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0223  */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0233  */
    public void a(EnumC2597r2 enumC2597r2, InterfaceC2602s2<EnumC2597r2> interfaceC2602s2, O0 o10, boolean z10) {
        String string;
        String string2;
        String string3;
        DialogInterface.OnClickListener bVar;
        DialogInterface.OnClickListener onClickListener;
        String str;
        String str2;
        String str3;
        DialogInterface.OnClickListener dVar;
        String str4;
        boolean z11;
        boolean z12;
        String strA;
        String str5;
        String strA2;
        String str6;
        H1 localization = V.c().a().getLocalization();
        String localUrl = localization != null ? localization.f().getLocalUrl() : "";
        Context contextB = S1.c().b();
        int i10 = a.f25338b[enumC2597r2.ordinal()];
        try {
            if (i10 != 1) {
                if (i10 == 2) {
                    String string4 = contextB.getString(R.string.delete_capture_media_title);
                    String string5 = contextB.getString(R.string.delete);
                    String string6 = contextB.getString(R.string.cancel);
                    if (o10 != null) {
                        String strA3 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.ALERT_TITLE_DELETE_MEDIA_CAPTURE);
                        String strA4 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.DELETE);
                        strA = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.CANCEL);
                        string4 = strA3;
                        str5 = strA4;
                    } else {
                        strA = string6;
                        str5 = string5;
                    }
                    c cVar = new c(interfaceC2602s2);
                    dVar = new d();
                    str3 = strA;
                    str = str5;
                    str2 = string4;
                    str4 = null;
                    onClickListener = cVar;
                } else if (i10 == 3) {
                    String string7 = contextB.getString(R.string.replace_capture_media_title);
                    String string8 = contextB.getString(R.string.replace_capture_media_body);
                    String string9 = contextB.getString(R.string.replace);
                    String string10 = contextB.getString(R.string.cancel);
                    if (o10 != null) {
                        String strA5 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.ALERT_TITLE_REPLACE_MEDIA_CAPTURE);
                        String strA6 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.ALERT_BODY_REPLACE_MEDIA_CAPTURE);
                        String strA7 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.REPLACE);
                        strA2 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.CANCEL);
                        string7 = strA5;
                        str6 = strA7;
                        string8 = strA6;
                    } else {
                        strA2 = string10;
                        str6 = string9;
                    }
                    e eVar = new e(interfaceC2602s2);
                    dVar = new f();
                    str3 = strA2;
                    str = str6;
                    str2 = string7;
                    str4 = string8;
                    onClickListener = eVar;
                } else if (i10 == 4) {
                    String string11 = contextB.getString(R.string.permission_deny_title);
                    String string12 = contextB.getString(R.string.permission_deny_body);
                    string3 = contextB.getString(R.string.got_it);
                    if (o10 != null) {
                        string = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.PERMISSION_DENY_TITLE);
                        string2 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.PERMISSION_DENY_BODY);
                        string3 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.GOT_IT);
                    } else {
                        string2 = string12;
                        string = string11;
                    }
                    bVar = new g();
                } else if (i10 != 5) {
                    str = null;
                    str3 = null;
                    str2 = null;
                    str4 = null;
                    onClickListener = null;
                    dVar = null;
                } else {
                    string = contextB.getString(R.string.record_limitation_title);
                    string2 = String.format(contextB.getString(R.string.record_limitation_body), Integer.valueOf(this.f25334b.e()));
                    string3 = contextB.getString(R.string.got_it);
                    if (o10 != null) {
                        string = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.VIDEO_LIMITATION_ALERT_TITLE);
                        string2 = String.format(G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.VIDEO_LIMITATION_ALERT_BODY), Integer.valueOf(this.f25334b.e()));
                        string3 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.GOT_IT);
                    }
                    bVar = new h(interfaceC2602s2);
                }
                R3 r3C = R3.c();
                if (o10 == null && o10.isDarkModeEnabled()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (o10 != null || o10.d() == null) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new i(r3C.a(z11, str, str3, null, str2, str4, onClickListener, dVar, null, null, z12, o10 != null ? o10.d() : null), o10));
                return;
            }
            string = contextB.getString(R.string.wifi_warning_capture_media_title);
            string2 = contextB.getString(R.string.wifi_warning_capture_media_body);
            string3 = contextB.getString(R.string.got_it);
            if (o10 != null) {
                String strA8 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.WIFI_ALERT_TITLE);
                string2 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.WIFI_ALERT_BODY);
                string = strA8;
                string3 = G1.e().a(localUrl, o10.getFormLanguage(), (G1.c) null, G1.a.GOT_IT);
            }
            bVar = new b(interfaceC2602s2);
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new i(r3C.a(z11, str, str3, null, str2, str4, onClickListener, dVar, null, null, z12, o10 != null ? o10.d() : null), o10));
            return;
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return;
        }
        onClickListener = bVar;
        str = string3;
        str2 = string;
        str3 = null;
        dVar = null;
        str4 = string2;
        R3 r3C2 = R3.c();
        if (o10 == null) {
            z11 = false;
        } else {
            z11 = false;
        }
        if (o10 != null) {
            z12 = false;
        } else {
            z12 = false;
        }
    }

    public void a(String str) {
        try {
            L0.c(str);
            d();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public boolean a(Uri uri, int i10) {
        try {
            A2 a10 = new A2();
            try {
                a10.setDataSource(S1.c().b(), uri);
                boolean z10 = ((int) TimeUnit.MILLISECONDS.toSeconds(Long.parseLong(a10.extractMetadata(9)))) + (-5) > i10;
                a10.close();
                return z10;
            } catch (Throwable th) {
                try {
                    a10.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return true;
        }
    }

    public boolean a(Uri uri, ArrayList<String> arrayList) {
        ContentResolver contentResolver = S1.c().b().getContentResolver();
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    FileDescriptor fileDescriptor = contentResolver.openFileDescriptor(uri, "r").getFileDescriptor();
                    MediaExtractor mediaExtractor = new MediaExtractor();
                    mediaExtractor.setDataSource(fileDescriptor);
                    int trackCount = mediaExtractor.getTrackCount();
                    for (int i10 = 0; i10 < trackCount; i10++) {
                        if (arrayList.contains(mediaExtractor.getTrackFormat(i10).getString("mime"))) {
                            J1.e("video format doesn't support");
                            return false;
                        }
                    }
                    return true;
                }
            } catch (Exception unused) {
                J1.e("Validate video format failed.");
            }
        }
        J1.e("unSupportedVideoFormats list is null");
        return true;
    }

    public String b(Uri uri, String str, String str2) {
        File fileA = a(str, str2);
        try {
            FileInputStream fileInputStreamCreateInputStream = S1.c().b().getContentResolver().openAssetFileDescriptor(uri, "r").createInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(fileA);
            byte[] bArr = new byte[f25330j];
            while (true) {
                int i10 = fileInputStreamCreateInputStream.read(bArr);
                if (i10 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i10);
                fileOutputStream.flush();
            }
            fileInputStreamCreateInputStream.close();
            fileOutputStream.close();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
        return fileA.getAbsolutePath();
    }

    public void b(String str) {
        if (str == null || this.f25336d.contains(str)) {
            return;
        }
        this.f25336d.add(str);
    }

    public void c() {
        try {
            ((Activity) S1.c().d().getBaseContext()).runOnUiThread(new j());
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public void d() {
        try {
            MediaRecorder mediaRecorder = this.f25333a;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
                this.f25333a.release();
                this.f25333a = null;
                J1.e("Audio recording was finished");
            }
        } catch (Exception e10) {
            J1.c(android.support.v4.media.session.c.i(e10, new StringBuilder("Audio Recorder doesn't exist ")));
            throw new Exception();
        }
    }
}
