package com.google.firebase.encoders;

/* loaded from: classes.dex */
public interface ValueEncoderContext {
    ValueEncoderContext add(double d4);

    ValueEncoderContext add(float f6);

    ValueEncoderContext add(int i5);

    ValueEncoderContext add(long j);

    ValueEncoderContext add(String str);

    ValueEncoderContext add(boolean z2);

    ValueEncoderContext add(byte[] bArr);
}
