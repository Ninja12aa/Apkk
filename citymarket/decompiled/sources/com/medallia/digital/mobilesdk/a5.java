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
import androidx.appcompat.app.c;
import com.medallia.digital.mobilesdk.w3;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
class a5 {

    /* renamed from: e, reason: collision with root package name */
    private static final int f23001e = 7;

    /* renamed from: f, reason: collision with root package name */
    private static final int f23002f = 2;

    /* renamed from: g, reason: collision with root package name */
    private static final int f23003g = 3;

    /* renamed from: h, reason: collision with root package name */
    private static final String f23004h = "/media";

    /* renamed from: i, reason: collision with root package name */
    private static final String f23005i = "video/*";

    /* renamed from: j, reason: collision with root package name */
    private static final int f23006j = 1048576;

    /* renamed from: k, reason: collision with root package name */
    private static final int f23007k = 5;

    /* renamed from: l, reason: collision with root package name */
    private static a5 f23008l;

    /* renamed from: a, reason: collision with root package name */
    private MediaRecorder f23009a;

    /* renamed from: c, reason: collision with root package name */
    private ProgressDialog f23011c;

    /* renamed from: b, reason: collision with root package name */
    private e5 f23010b = null;

    /* renamed from: d, reason: collision with root package name */
    private final List<String> f23012d = new ArrayList();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23013a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f23014b;

        static {
            int[] iArr = new int[x4.values().length];
            f23014b = iArr;
            try {
                iArr[x4.select.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23014b[x4.delete.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23014b[x4.replace.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23014b[x4.permission.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23014b[x4.videoTimeLimitation.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[h5.values().length];
            f23013a = iArr2;
            try {
                iArr2[h5.video.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f23013a[h5.audio.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f23013a[h5.upload.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    class b implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ y4 f23015a;

        b(y4 y4Var) {
            this.f23015a = y4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f23015a.a(x4.ok);
        }
    }

    class c implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ y4 f23017a;

        c(y4 y4Var) {
            this.f23017a = y4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f23017a.a(x4.delete);
        }
    }

    class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    class e implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ y4 f23020a;

        e(y4 y4Var) {
            this.f23020a = y4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f23020a.a(x4.replace);
        }
    }

    class f implements DialogInterface.OnClickListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    class g implements DialogInterface.OnClickListener {
        g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    class h implements DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ y4 f23024a;

        h(y4 y4Var) {
            this.f23024a = y4Var;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
            this.f23024a.a(x4.ok);
        }
    }

    class i extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f23026a;

        i(c.a aVar) {
            this.f23026a = aVar;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            androidx.appcompat.app.c create = this.f23026a.create();
            if (create != null) {
                create.show();
            }
        }
    }

    class j extends t4 {
        j() {
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            Context b10 = g4.c().b();
            a5.this.f23011c = new ProgressDialog(g4.c().d());
            a5.this.f23011c.setTitle(b10.getString(R.string.progress_dialog_title));
            a5.this.f23011c.setMessage(b10.getString(R.string.progress_dialog_body));
            a5.this.f23011c.setProgressStyle(0);
            a5.this.f23011c.setIndeterminate(false);
            a5.this.f23011c.setCancelable(false);
            a5.this.f23011c.show();
        }
    }

    public enum k {
        denyPermission(0),
        allowAudioPermission(1),
        stopAudioRecording(2),
        finishMediaRecording(3),
        unSupportedMediaFormat(4);


        /* renamed from: a, reason: collision with root package name */
        private final int f23035a;

        k(int i10) {
            this.f23035a = i10;
        }

        public int a() {
            return this.f23035a;
        }
    }

    a5() {
    }

    protected static a5 b() {
        if (f23008l == null) {
            f23008l = new a5();
        }
        return f23008l;
    }

    protected void c() {
        try {
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new j());
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void d() {
        try {
            MediaRecorder mediaRecorder = this.f23009a;
            if (mediaRecorder != null) {
                mediaRecorder.stop();
                this.f23009a.release();
                this.f23009a = null;
                z3.e("Audio recording was finished");
            }
        } catch (Exception e10) {
            z3.c("Audio Recorder doesn't exist " + e10.getMessage());
            throw new Exception();
        }
    }

    public String b(Uri uri, String str, String str2) {
        File a10 = a(str, str2);
        try {
            FileInputStream createInputStream = g4.c().b().getContentResolver().openAssetFileDescriptor(uri, "r").createInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(a10);
            byte[] bArr = new byte[f23006j];
            while (true) {
                int read = createInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, read);
                fileOutputStream.flush();
            }
            createInputStream.close();
            fileOutputStream.close();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return a10.getAbsolutePath();
    }

    protected c5 a(e5 e5Var, h2 h2Var, boolean z10) {
        Activity activity = (Activity) g4.c().d().getBaseContext();
        this.f23010b = e5Var;
        ArrayList arrayList = new ArrayList();
        String d10 = e5Var.d();
        if (Build.VERSION.SDK_INT >= 23) {
            if (d10 != null && !d10.isEmpty()) {
                int i10 = a.f23013a[h5.a(d10).ordinal()];
                if (i10 == 1) {
                    int checkSelfPermission = androidx.core.content.a.checkSelfPermission(activity, "android.permission.CAMERA");
                    if (checkSelfPermission == 0 || this.f23012d.isEmpty() || !this.f23012d.contains("android.permission.CAMERA")) {
                        if (checkSelfPermission != 0) {
                            arrayList.add("android.permission.CAMERA");
                        } else {
                            a(activity, e5Var.e());
                        }
                    }
                    a(x4.permission, (y4<x4>) null, h2Var, z10);
                    return null;
                }
                if (i10 == 2) {
                    int checkSelfPermission2 = androidx.core.content.a.checkSelfPermission(activity, "android.permission.RECORD_AUDIO");
                    if (checkSelfPermission2 == 0 || this.f23012d.isEmpty() || !this.f23012d.contains("android.permission.RECORD_AUDIO")) {
                        if (checkSelfPermission2 == 0) {
                            return a(d10, h2Var.getFormId(), h2Var.b(), e5Var.c());
                        }
                        arrayList.add("android.permission.RECORD_AUDIO");
                    }
                    a(x4.permission, (y4<x4>) null, h2Var, z10);
                    return null;
                }
                if (i10 == 3) {
                    a(activity);
                }
            }
            if (!arrayList.isEmpty()) {
                androidx.core.app.b.g(activity, (String[]) arrayList.toArray(new String[0]), 7);
            }
        }
        return null;
    }

    protected void b(String str) {
        if (str == null || this.f23012d.contains(str)) {
            return;
        }
        this.f23012d.add(str);
    }

    protected c5 a(String str, String str2, String str3, String str4) {
        File file = new File(e2.f(f23004h));
        String uuid = UUID.randomUUID().toString();
        String str5 = file + o2.f23978c + uuid + h5.c(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        MediaRecorder mediaRecorder = new MediaRecorder();
        this.f23009a = mediaRecorder;
        mediaRecorder.setAudioSource(1);
        this.f23009a.setOutputFormat(1);
        this.f23009a.setAudioEncoder(4);
        this.f23009a.setOutputFile(str5);
        try {
            this.f23009a.prepare();
            this.f23009a.start();
            z3.b("Start record audio was call");
            return new c5(uuid, null, str5, str2, str3, h5.b(str), System.currentTimeMillis(), str4, 0);
        } catch (Exception e10) {
            z3.e("Cannot record audio media " + e10.getMessage());
            return null;
        }
    }

    protected File a(String str, String str2) {
        File file = new File(e2.d(), f23004h);
        if (!file.exists()) {
            file.mkdir();
        }
        return new File(file, str + h5.c(str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009f A[Catch: Exception -> 0x009b, TRY_LEAVE, TryCatch #3 {Exception -> 0x009b, blocks: (B:34:0x0097, B:27:0x009f), top: B:33:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected String a(Uri uri, String str, String str2) {
        FileChannel fileChannel;
        File a10 = a(str, str2);
        FileChannel fileChannel2 = null;
        try {
            try {
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        } catch (Exception e11) {
            e = e11;
            fileChannel = null;
        } catch (Throwable th) {
            th = th;
            fileChannel = null;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return b(uri, str, str2);
        }
        FileChannel channel = new FileInputStream(g4.c().b().getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor()).getChannel();
        try {
            fileChannel2 = new FileOutputStream(a10).getChannel();
            channel.transferTo(0L, channel.size(), fileChannel2);
            channel.close();
            channel.close();
            if (fileChannel2 != null) {
                fileChannel2.close();
            }
        } catch (Exception e12) {
            e = e12;
            FileChannel fileChannel3 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel3;
            try {
                z3.c("Can not create the media file + " + e.getMessage());
                if (fileChannel2 != null) {
                    fileChannel2.close();
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                z3.b("File Saved to internal storage");
                return a10.getAbsolutePath();
            } catch (Throwable th2) {
                th = th2;
                if (fileChannel2 != null) {
                    try {
                        fileChannel2.close();
                    } catch (Exception e13) {
                        z3.c(e13.getMessage());
                        throw th;
                    }
                }
                if (fileChannel != null) {
                    fileChannel.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            FileChannel fileChannel4 = fileChannel2;
            fileChannel2 = channel;
            fileChannel = fileChannel4;
            if (fileChannel2 != null) {
            }
            if (fileChannel != null) {
            }
            throw th;
        }
        z3.b("File Saved to internal storage");
        return a10.getAbsolutePath();
    }

    protected void a() {
        ProgressDialog progressDialog = this.f23011c;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f23011c = null;
        }
    }

    protected void a(Activity activity) {
        try {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setDataAndType(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, f23005i);
            activity.startActivityForResult(intent, 3);
        } catch (Exception e10) {
            z3.c("Upload Media from gallery Error + " + e10.getMessage());
        }
    }

    protected void a(Activity activity, int i10) {
        try {
            Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
            intent.putExtra("android.intent.extra.durationLimit", i10);
            activity.startActivityForResult(intent, 2);
        } catch (Exception e10) {
            z3.c("Capture Video Error + " + e10.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void a(x4 x4Var, y4<x4> y4Var, h2 h2Var, boolean z10) {
        String string;
        String string2;
        String string3;
        DialogInterface.OnClickListener bVar;
        DialogInterface.OnClickListener onClickListener;
        String str;
        String str2;
        String str3;
        DialogInterface.OnClickListener onClickListener2;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        x3 localization = t0.c().a().getLocalization();
        String localUrl = localization != null ? localization.f().getLocalUrl() : "";
        Context b10 = g4.c().b();
        int i10 = a.f23014b[x4Var.ordinal()];
        try {
            if (i10 != 1) {
                if (i10 == 2) {
                    String string4 = b10.getString(R.string.delete_capture_media_title);
                    String string5 = b10.getString(R.string.delete);
                    String string6 = b10.getString(R.string.cancel);
                    if (h2Var != null) {
                        String a10 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.ALERT_TITLE_DELETE_MEDIA_CAPTURE);
                        String a11 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.DELETE);
                        str5 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.CANCEL);
                        string4 = a10;
                        str6 = a11;
                    } else {
                        str5 = string6;
                        str6 = string5;
                    }
                    c cVar = new c(y4Var);
                    onClickListener2 = new d();
                    str3 = str5;
                    str = str6;
                    str2 = string4;
                    str4 = null;
                    onClickListener = cVar;
                } else if (i10 == 3) {
                    String string7 = b10.getString(R.string.replace_capture_media_title);
                    String string8 = b10.getString(R.string.replace_capture_media_body);
                    String string9 = b10.getString(R.string.replace);
                    String string10 = b10.getString(R.string.cancel);
                    if (h2Var != null) {
                        String a12 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.ALERT_TITLE_REPLACE_MEDIA_CAPTURE);
                        String a13 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.ALERT_BODY_REPLACE_MEDIA_CAPTURE);
                        str8 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.REPLACE);
                        string10 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.CANCEL);
                        str7 = a13;
                        string7 = a12;
                    } else {
                        str7 = string8;
                        str8 = string9;
                    }
                    e eVar = new e(y4Var);
                    onClickListener2 = new f();
                    str4 = str7;
                    str3 = string10;
                    str2 = string7;
                    str = str8;
                    onClickListener = eVar;
                } else if (i10 == 4) {
                    String string11 = b10.getString(R.string.permission_deny_title);
                    String string12 = b10.getString(R.string.permission_deny_body);
                    string3 = b10.getString(R.string.got_it);
                    if (h2Var != null) {
                        string = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.PERMISSION_DENY_TITLE);
                        string2 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.PERMISSION_DENY_BODY);
                        string3 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.GOT_IT);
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
                    onClickListener2 = null;
                } else {
                    string = b10.getString(R.string.record_limitation_title);
                    string2 = String.format(b10.getString(R.string.record_limitation_body), Integer.valueOf(this.f23010b.e()));
                    string3 = b10.getString(R.string.got_it);
                    if (h2Var != null) {
                        string = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.VIDEO_LIMITATION_ALERT_TITLE);
                        string2 = String.format(w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.VIDEO_LIMITATION_ALERT_BODY), Integer.valueOf(this.f23010b.e()));
                        string3 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.GOT_IT);
                    }
                    bVar = new h(y4Var);
                }
                ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new i(u7.c().a(h2Var == null && h2Var.isDarkModeEnabled(), str, str3, null, str2, str4, onClickListener, onClickListener2, null, null, h2Var == null && h2Var.d() != null, h2Var != null ? h2Var.d() : null)));
                return;
            }
            string = b10.getString(R.string.wifi_warning_capture_media_title);
            string2 = b10.getString(R.string.wifi_warning_capture_media_body);
            string3 = b10.getString(R.string.got_it);
            if (h2Var != null) {
                String a14 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.WIFI_ALERT_TITLE);
                string2 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.WIFI_ALERT_BODY);
                string = a14;
                string3 = w3.d().a(localUrl, h2Var.getFormLanguage(), (w3.c) null, w3.a.GOT_IT);
            }
            bVar = new b(y4Var);
            ((Activity) g4.c().d().getBaseContext()).runOnUiThread(new i(u7.c().a(h2Var == null && h2Var.isDarkModeEnabled(), str, str3, null, str2, str4, onClickListener, onClickListener2, null, null, h2Var == null && h2Var.d() != null, h2Var != null ? h2Var.d() : null)));
            return;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return;
        }
        onClickListener = bVar;
        str = string3;
        str2 = string;
        str3 = null;
        onClickListener2 = null;
        str4 = string2;
    }

    public void a(String str) {
        try {
            e2.c(str);
            d();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected boolean a(Uri uri, int i10) {
        try {
            g5 g5Var = new g5();
            try {
                g5Var.setDataSource(g4.c().b(), uri);
                r0 = ((int) TimeUnit.MILLISECONDS.toSeconds(Long.parseLong(g5Var.extractMetadata(9)))) + (-5) > i10;
                g5Var.close();
            } finally {
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
        return r0;
    }

    protected boolean a(Uri uri, ArrayList<String> arrayList) {
        ContentResolver contentResolver = g4.c().b().getContentResolver();
        if (arrayList != null) {
            try {
            } catch (Exception unused) {
                z3.e("Validate video format failed.");
            }
            if (!arrayList.isEmpty()) {
                FileDescriptor fileDescriptor = contentResolver.openFileDescriptor(uri, "r").getFileDescriptor();
                MediaExtractor mediaExtractor = new MediaExtractor();
                mediaExtractor.setDataSource(fileDescriptor);
                int trackCount = mediaExtractor.getTrackCount();
                for (int i10 = 0; i10 < trackCount; i10++) {
                    if (arrayList.contains(mediaExtractor.getTrackFormat(i10).getString("mime"))) {
                        z3.e("video format doesn't support");
                        return false;
                    }
                }
                return true;
            }
        }
        z3.e("unSupportedVideoFormats list is null");
        return true;
    }
}
