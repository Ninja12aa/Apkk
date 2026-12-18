package com.twilio.voice;

import android.content.Context;
import com.twilio.voice.AudioOptions;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class LocalAudioTrack extends AudioTrack {
    private static final Logger logger = Logger.getLogger(LocalAudioTrack.class);
    private final MediaFactory mediaFactory;
    private long nativeLocalAudioTrackHandle;
    private final String trackId;

    private native void nativeEnable(long j, boolean z);

    private native boolean nativeIsEnabled(long j);

    private native void nativeRelease(long j);

    public static LocalAudioTrack create(Context context, boolean z) {
        return create(context, z, new AudioOptions.Builder().build(), null);
    }

    public static LocalAudioTrack create(Context context, boolean z, AudioOptions audioOptions) {
        return create(context, z, audioOptions, null);
    }

    public static LocalAudioTrack create(Context context, boolean z, String str) {
        return create(context, z, new AudioOptions.Builder().build(), str);
    }

    public static LocalAudioTrack create(Context context, boolean z, AudioOptions audioOptions, String str) {
        Preconditions.checkNotNull(context, "context must not be null");
        Preconditions.checkNotNull(audioOptions, "audioOptions must not be null.");
        Preconditions.checkState(Utils.permissionGranted(context, "android.permission.RECORD_AUDIO"), "RECORD_AUDIO permission must be granted to create audio track");
        Object obj = new Object();
        MediaFactory instance = MediaFactory.instance(obj, context.getApplicationContext());
        LocalAudioTrack createAudioTrack = instance.createAudioTrack(context.getApplicationContext(), z, audioOptions, str);
        if (createAudioTrack == null) {
            logger.e("Failed to create local audio track");
        }
        instance.release(obj);
        return createAudioTrack;
    }

    @Override // com.twilio.voice.AudioTrack, com.twilio.voice.Track
    public synchronized boolean isEnabled() {
        if (!isReleased()) {
            return nativeIsEnabled(this.nativeLocalAudioTrackHandle);
        }
        logger.w("Local audio track is not enabled because it has been released");
        return false;
    }

    @Override // com.twilio.voice.AudioTrack, com.twilio.voice.Track
    public String getName() {
        return super.getName();
    }

    public String getTrackId() {
        return this.trackId;
    }

    public synchronized void enable(boolean z) {
        if (!isReleased()) {
            nativeEnable(this.nativeLocalAudioTrackHandle, z);
        } else {
            logger.e("Cannot enable a local audio track that has been removed");
        }
    }

    public synchronized void release() {
        if (!isReleased()) {
            nativeRelease(this.nativeLocalAudioTrackHandle);
            this.nativeLocalAudioTrackHandle = 0L;
            this.mediaFactory.release(this);
        }
    }

    LocalAudioTrack(long j, String str, String str2, boolean z, Context context) {
        super(z, str2);
        Preconditions.checkApplicationContext(context, "must create local audio track with application context");
        this.trackId = str;
        this.nativeLocalAudioTrackHandle = j;
        this.mediaFactory = MediaFactory.instance(this, context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isReleased() {
        return this.nativeLocalAudioTrackHandle == 0;
    }

    synchronized long getNativeHandle() {
        return this.nativeLocalAudioTrackHandle;
    }
}
