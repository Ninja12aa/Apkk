package Y;

import V.C0207x;
import a0.AbstractC0599a;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import androidx.camera.video.internal.compat.quirk.AudioTimestampFramePositionIncorrectQuirk;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class h implements f {

    /* renamed from: m, reason: collision with root package name */
    public static final long f4077m = TimeUnit.MILLISECONDS.toNanos(500);

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f4078n = 0;

    /* renamed from: a, reason: collision with root package name */
    public AudioRecord f4079a;

    /* renamed from: b, reason: collision with root package name */
    public final i f4080b;

    /* renamed from: f, reason: collision with root package name */
    public final int f4084f;

    /* renamed from: g, reason: collision with root package name */
    public final int f4085g;

    /* renamed from: h, reason: collision with root package name */
    public C0207x f4086h;

    /* renamed from: i, reason: collision with root package name */
    public G.k f4087i;
    public long j;

    /* renamed from: k, reason: collision with root package name */
    public g f4088k;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f4081c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f4082d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final AtomicReference f4083e = new AtomicReference(null);

    /* renamed from: l, reason: collision with root package name */
    public boolean f4089l = false;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h(Y.i r10, android.content.Context r11) {
        /*
            r9 = this;
            r9.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r9.f4081c = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r0.<init>(r1)
            r9.f4082d = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r2 = 0
            r0.<init>(r2)
            r9.f4083e = r0
            r9.f4089l = r1
            int r0 = r10.f4092b
            r3 = 12
            r4 = 16
            r5 = 1
            int r6 = r10.f4093c
            int r7 = r10.f4094d
            if (r0 <= 0) goto L39
            if (r6 > 0) goto L2c
            goto L39
        L2c:
            if (r6 != r5) goto L30
            r8 = r4
            goto L31
        L30:
            r8 = r3
        L31:
            int r0 = android.media.AudioRecord.getMinBufferSize(r0, r8, r7)
            if (r0 <= 0) goto L39
            r0 = r5
            goto L3a
        L39:
            r0 = r1
        L3a:
            int r8 = r10.f4092b
            if (r0 == 0) goto L6f
            r9.f4080b = r10
            int r0 = r10.a()
            r9.f4085g = r0
            if (r6 != r5) goto L49
            r3 = r4
        L49:
            int r0 = android.media.AudioRecord.getMinBufferSize(r8, r3, r7)
            if (r0 <= 0) goto L50
            r1 = r5
        L50:
            v0.e.g(r1, r2)
            int r0 = r0 * 2
            r9.f4084f = r0
            android.media.AudioRecord r10 = b(r0, r10, r11)
            r9.f4079a = r10
            int r11 = r10.getState()
            if (r11 != r5) goto L64
            return
        L64:
            r10.release()
            Y.e r10 = new Y.e
            java.lang.String r11 = "Unable to initialize AudioRecord"
            r10.<init>(r11)
            throw r10
        L6f:
            java.lang.UnsupportedOperationException r10 = new java.lang.UnsupportedOperationException
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r11 = new java.lang.Object[]{r11, r0, r1}
            java.lang.String r0 = "The combination of sample rate %d, channel count %d and audio format %d is not supported."
            java.lang.String r11 = java.lang.String.format(r0, r11)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.h.<init>(Y.i, android.content.Context):void");
    }

    public static AudioRecord b(int i5, i iVar, Context context) {
        int i6 = Build.VERSION.SDK_INT;
        AudioFormat build = new AudioFormat.Builder().setSampleRate(iVar.f4092b).setChannelMask(iVar.f4093c == 1 ? 16 : 12).setEncoding(iVar.f4094d).build();
        AudioRecord.Builder builder = new AudioRecord.Builder();
        if (i6 >= 31 && context != null) {
            E.a.f(builder, context);
        }
        builder.setAudioSource(iVar.f4091a);
        builder.setAudioFormat(build);
        builder.setBufferSizeInBytes(i5);
        return builder.build();
    }

    public final void a() {
        v0.e.g(!this.f4081c.get(), "AudioStream has been released.");
    }

    public final void c(boolean z2) {
        G.k kVar = this.f4087i;
        C0207x c0207x = this.f4086h;
        if (kVar == null || c0207x == null || Objects.equals(this.f4083e.getAndSet(Boolean.valueOf(z2)), Boolean.valueOf(z2))) {
            return;
        }
        kVar.execute(new A.d(c0207x, z2, 2));
    }

    public final void d() {
        a();
        AtomicBoolean atomicBoolean = this.f4082d;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        if (AbstractC0599a.f5117a.c(AudioTimestampFramePositionIncorrectQuirk.class) != null) {
            AudioRecord audioRecord = this.f4079a;
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                throw new e("Unable to initialize AudioRecord");
            }
        }
        this.f4079a.startRecording();
        boolean z2 = false;
        if (this.f4079a.getRecordingState() != 3) {
            atomicBoolean.set(false);
            throw new e("Unable to start AudioRecord with state: " + this.f4079a.getRecordingState());
        }
        this.j = 0L;
        this.f4089l = false;
        this.f4083e.set(null);
        if (Build.VERSION.SDK_INT >= 29) {
            AudioRecordingConfiguration a3 = Z.a.a(this.f4079a);
            z2 = a3 != null && Z.a.c(a3);
        }
        c(z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    @Override // Y.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Y.j read(java.nio.ByteBuffer r14) {
        /*
            r13 = this;
            r13.a()
            java.util.concurrent.atomic.AtomicBoolean r0 = r13.f4082d
            boolean r0 = r0.get()
            java.lang.String r1 = "AudioStream has not been started."
            v0.e.g(r0, r1)
            android.media.AudioRecord r0 = r13.f4079a
            int r1 = r13.f4084f
            int r0 = r0.read(r14, r1)
            r1 = 0
            if (r0 <= 0) goto L8e
            r14.limit(r0)
            boolean r14 = r13.f4089l
            r3 = -1
            if (r14 != 0) goto L79
            android.media.AudioTimestamp r14 = new android.media.AudioTimestamp
            r14.<init>()
            android.media.AudioRecord r5 = r13.f4079a
            r6 = 0
            int r5 = r5.getTimestamp(r14, r6)
            if (r5 != 0) goto L72
            Y.i r5 = r13.f4080b
            int r5 = r5.f4092b
            long r7 = r13.j
            long r9 = (long) r5
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r10 = 1
            if (r9 <= 0) goto L3f
            r9 = r10
            goto L40
        L3f:
            r9 = r6
        L40:
            java.lang.String r11 = "sampleRate must be greater than 0."
            v0.e.b(r9, r11)
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 < 0) goto L4a
            r6 = r10
        L4a:
            java.lang.String r9 = "framePosition must be no less than 0."
            v0.e.b(r6, r9)
            long r11 = r14.framePosition
            long r7 = r7 - r11
            long r5 = X2.AbstractC0339v3.a(r5, r7)
            long r7 = r14.nanoTime
            long r7 = r7 + r5
            int r14 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r14 >= 0) goto L5e
            goto L5f
        L5e:
            r1 = r7
        L5f:
            long r5 = java.lang.System.nanoTime()
            long r5 = r1 - r5
            long r5 = java.lang.Math.abs(r5)
            long r7 = Y.h.f4077m
            int r14 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r14 <= 0) goto L7a
            r13.f4089l = r10
            goto L79
        L72:
            java.lang.String r14 = "AudioStreamImpl"
            java.lang.String r1 = "Unable to get audio timestamp"
            B5.a.h(r14, r1)
        L79:
            r1 = r3
        L7a:
            int r14 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r14 != 0) goto L82
            long r1 = java.lang.System.nanoTime()
        L82:
            long r3 = r13.j
            long r5 = (long) r0
            int r14 = r13.f4085g
            long r5 = X2.AbstractC0339v3.b(r14, r5)
            long r5 = r5 + r3
            r13.j = r5
        L8e:
            Y.j r14 = new Y.j
            r14.<init>(r0, r1)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.h.read(java.nio.ByteBuffer):Y.j");
    }
}
