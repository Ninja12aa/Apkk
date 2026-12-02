package com.drew.metadata;

import com.drew.lang.RandomAccessReader;

/* loaded from: classes.dex */
public interface MetadataReader {
    void extract(RandomAccessReader randomAccessReader, Metadata metadata);
}
